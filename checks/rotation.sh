set -eu
pkg=com.ukbuild.aihub.preview
adb install -r rotation.apk
adb shell am force-stop "$pkg"
adb shell run-as "$pkg" mkdir -p shared_prefs
echo '<?xml version="1.0" encoding="utf-8" standalone="yes" ?><map><string name="pr/기본/chatHost">pc.example.ts.net</string><string name="pr/기본/chatModels">["test"]</string><string name="pr/기본/draft">rotation</string></map>' | adb shell -T run-as "$pkg" sh -c "'cat > shared_prefs/hub.xml'"
adb shell settings put system accelerometer_rotation 0
adb shell settings put system user_rotation 0
adb shell am start -W -n "$pkg/com.ukbuild.aihub.Icon0"
sleep 2
adb shell uiautomator dump /sdcard/window.xml
adb exec-out cat /sdcard/window.xml > rotation.xml
python3 - <<'PY'
import re,subprocess,xml.etree.ElementTree as ET
root=ET.parse("rotation.xml")
assert any(n.get('text')=='rotation' for n in root.iter('node'))
button=next(n for n in root.iter("node") if n.get("content-desc")=="Send")
a,b,c,d=map(int,re.findall(r"\d+",button.get("bounds")))
subprocess.run(["adb","shell","input","tap",str((a+c)//2),str((b+d)//2)],check=True)
PY
sleep 1
adb shell settings put system user_rotation 1
sleep 9
adb exec-out screencap -p > rotated.png
adb shell uiautomator dump /sdcard/window.xml
adb exec-out cat /sdcard/window.xml > result.xml
grep -q 'RotationOK-1' result.xml
test "$(adb logcat -d -s AIHubProbe:I | grep -c 'sent-once')" = 1
