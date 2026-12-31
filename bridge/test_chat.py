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
