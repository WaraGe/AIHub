package com.ukbuild.aihub;
public class Checks {
    static void check(boolean ok){if(!ok)throw new AssertionError();}
    public static void main(String[] args){
        check(Version.compare("v0.2.0","0.1.9")>0);
        check(Version.compare("v0.1.9","0.1.9")==0);
        check(Version.compare("v0.1.8","0.1.9")<0);
        check(Version.compare("v0.10.0","0.2.0")>0);
        for(String s:new String[]{"v1.0","v0.2.0-beta","1.0.1/","v1.1.12345678"}){
            try{Version.compare(s,"0.1.9");throw new AssertionError();}catch(IllegalArgumentException expected){}
        }
        check(Links.valid("https://chatgpt.com/"));
        check(Links.valid("https://gemini.google.com/app"));
        for(String s:new String[]{"http://example.org","file:///x","intent://abc","javascript:alert(1)","https://u:p@example.org","https://a.b?token=1","https://a.b#key","https:///abc","https://host:70000","https://host/ a"}){
            check(!Links.valid(s));
        }
        System.out.println("20 checks passed");
    }
}
