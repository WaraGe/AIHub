set -eu
trap 'adb logcat -d -b crash > crash.txt' EXIT
adb install app/build/outputs/apk/debug/app-debug.apk
adb shell wm size 1600x2400
adb shell wm density 320
adb shell am start -W -n com.ukbuild.aihub.preview/com.ukbuild.aihub.Icon0
sleep 3
adb exec-out screencap -p > home.png
adb shell uiautomator dump /sdcard/window.xml
adb exec-out cat /sdcard/window.xml > home.xml
python3 - <<'PY'
import re,subprocess,xml.etree.ElementTree as ET
root=ET.parse("home.xml")
button=next(n for n in root.iter("node") if n.get("text")=="Connect PC")
a,b,c,d=map(int,re.findall(r"\d+",button.get("bounds")))
subprocess.run(["adb","shell","input","tap",str((a+c)//2),str((b+d)//2)],check=True)
PY
sleep 1
adb exec-out screencap -p > setup.png
adb shell uiautomator dump /sdcard/window.xml
adb exec-out cat /sdcard/window.xml | grep -qi 'Find models'

adb shell input keyevent 4
sleep 1
python3 - <<'PY'
import re,subprocess,xml.etree.ElementTree as ET
root=ET.parse("home.xml")
button=next(n for n in root.iter("node") if n.get("text")=="Direct connection")
a,b,c,d=map(int,re.findall(r"\d+",button.get("bounds")))
subprocess.run(["adb","shell","input","tap",str((a+c)//2),str((b+d)//2)],check=True)
PY
sleep 1
adb shell uiautomator dump /sdcard/window.xml
adb exec-out cat /sdcard/window.xml > direct.xml
grep -q 'OpenRouter' direct.xml
grep -q 'Include paid.*checked="false"' direct.xml
