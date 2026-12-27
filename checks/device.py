from pathlib import Path
import subprocess as sp,re,time,xml.etree.ElementTree as ET
output=Path("evidence")
output.mkdir(exist_ok=True)
pkg="com.ukbuild.aihub"
def adb(*args):
    return sp.check_output(["adb",*map(str,args)]).decode(errors="replace")
def shell(*args):
    return adb("shell",*args)
def shot(name):
    (output/(name+".png")).write_bytes(sp.check_output(["adb","exec-out","screencap","-p"]))
def click(text,tap=True):
    for _ in range(4):
        time.sleep(.6)
        shell("uiautomator","dump","/sdcard/test.xml")
        page=shell("cat","/sdcard/test.xml")
        (output/"last.xml").write_text(page)
        for node in ET.fromstring(page).iter("node"):
            if text in node.get("text",""):
                x,y,r,b=map(int,re.findall(r"\d+",node.get("bounds")))
                if tap:shell("input","tap",(x+r)//2,(y+b)//2)
                print("PASS",text,flush=True)
                return
    raise AssertionError(text)
try:
    apks=sorted(Path("dist").glob("*.apk"),key=lambda p:list(map(int,re.findall(r"\d+",p.name))))
    for apk in [apks[0],apks[-1]]:
        print(adb("install","-r",apk))
    shell("wm","density","260")
    shell("wm","size","1280x1920")
    shell("am","start","-W","-n",pkg+"/.Icon0")
    click("Workspace",False)
    shot("tablet")
    click("Services")
    click("Add AI",False)
    click("Library")
    click("Favorites",False)
    click("Settings")
    click("Check for updates",False)
    shot("settings")
    click("Theme   ·")
    click("Dark")
    click("Theme   ·   Dark",False)
    click("Work")
    click("Workspace",False)
    shot("dark")
    shell("am","force-stop",pkg)
    shell("wm","size","900x1800")
    shell("am","start","-W","-n",pkg+"/.Icon0")
    click("AIHub",False)
    shot("phone")
finally:
    shot("last")
    (output/"crash.txt").write_text(adb("logcat","-b","crash","-d"))
