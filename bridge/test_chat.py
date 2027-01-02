import unittest
from unittest.mock import patch
import bridge


class ChatTest(unittest.TestCase):
    def test_turn(self):
        def fake(path, data=None):
            if path == "tags":
                return {"models": [{"name": n} for n in ["a","b","c","d:cloud"]]}
            messages = data["messages"]
            if messages[0]["role"] == "system":
                self.assertIn("answer b", messages[1]["content"])
                return {"message":{"content":"summary"}, "done":True}
            if data["model"] == "a":
                self.assertEqual(messages[1]["content"], "first")
            else:
                self.assertEqual(len(messages), 1)
            if data["model"] == "c":
                raise OSError()
            return {"message":{"content":"answer " + data["model"]}, "done":True}
        with patch.object(bridge,"ollama",fake):
            result = bridge.turn(dict(question="next",models=["a","b","c"],
                history=[dict(question="before",answers={"a":"first"})]))
            self.assertEqual(result["summary"],"summary")
            self.assertEqual(result["failed"],["c"])
            self.assertEqual(len(result["answers"]),2)
            with self.assertRaises(ValueError):
                bridge.turn(dict(question="test",models=["d:cloud"],history=[]))

    def test_summary_failure(self):
        with patch.object(bridge,"models",return_value=["x"]), patch.object(bridge,"ask",side_effect=["reply",OSError()]):
            result = bridge.turn(dict(question="hello",models=["x"],history=[]))
            self.assertEqual(result["answers"],{"x":"reply"})
            self.assertEqual(result["summary"],"")

class CloudTest(unittest.TestCase):
    def test_cloud(self):
        ids = {"Copilot / " + x:x for x in ["gpt-a","claude-b","gemini-c"]}
        calls=[]
        def run(args, **opts):
            calls.append(args[1])
            self.assertNotIn("private", str(args))
            self.assertIn(b"private",opts["input"])
            self.assertFalse(opts.get("shell"))
            self.assertEqual(opts["env"]["COPILOT_ALLOW_ALL"],"false")
            if args[1]=="--model=claude-b":
                raise bridge.subprocess.TimeoutExpired("copilot",110)
            return bridge.subprocess.CompletedProcess(args,0,stdout=args[1].encode())
        with patch.object(bridge,"cloud",ids), patch.object(bridge,"cli","test"), patch.object(bridge.subprocess,"run",run):
            data=dict(question="private",models=list(ids),history=[])
            result=bridge.turn(data)
            self.assertEqual(result["failed"],["Copilot / claude-b"])
            self.assertEqual(len(result["answers"]),2)
            self.assertEqual(result["summary"],"--model=gpt-a")
            self.assertEqual(len(calls),4)
            with self.assertRaises(ValueError):
                bridge.turn(dict(data,models=["other"]))
