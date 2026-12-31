package com.ukbuild.aihub;
public class Checks {
    static int checks;
    static void check(boolean ok){checks++;if(!ok)throw new AssertionError();}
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
        java.util.Map<String,String> vars=new java.util.HashMap<>();
        vars.put("대상","$1");
        check(PromptForm.fields("{{대상}} {{대상}} {{draft}}").size()==1);
        check(PromptForm.render("{{대상}}: {{draft}}","{{x}}",vars).equals("$1: {{x}}"));
        check(PromptForm.render("Hi","text",vars).equals("Hi\n\ntext"));
        for(String bad:new String[]{"{{}}","{{ }}","{{x","{{a}}{{b}}{{c}}{{d}}{{e}}{{f}}{{g}}{{h}}{{i}}"}){
            try{PromptForm.fields(bad);throw new AssertionError();}catch(IllegalArgumentException expected){}
        }
        try{PromptForm.render("{{need}}","",vars);throw new AssertionError();}catch(IllegalArgumentException expected){}
        try{PromptForm.render("Hi","a".repeat(50000),vars);throw new AssertionError();}catch(IllegalArgumentException expected){}
        for(String k:new String[]{"mode","task","auto","role0","sel35","rule/코딩"}){
            check(!ProjectKeys.map("기본",k).equals(ProjectKeys.map("B",k)));
        }
        for(String k:new String[]{"tasks","url1","pkg2","language","projects","pr/project/draft","project","theme"}){
            check(ProjectKeys.map("B",k).equals(k));
        }
        for(String invalid:new String[]{"A\nB","A\rB","A\tB","A/B","A\u2028B","A\u2029B","기본","B","default","  ","\u3000","\u00a0","\u200b\u200d","A".repeat(41)})
            check(!ProjectKeys.validName(invalid,"기본\nB"));
        for(String valid:new String[]{"A","실험 2","A".repeat(40),"AI 🧪","팀 👩‍💻"})
            check(ProjectKeys.validName(valid,"기본\nB"));
        java.util.Set<String> labels=new java.util.HashSet<>();
        for(String n:new String[]{"A","A · 현재","A · 최근 요청","A · Current","A · Last request","「A · 현재」","A」","「A","Pickle","Pickle · 최근 요청","기본"})
            for(String suffix:new String[]{""," · 현재"," · 최근 요청"," · 현재 · 최근 요청"," · Current"," · Last request"," · Current · Last request"})
                check(labels.add(ProjectKeys.replyLabel(n)+suffix));
        check(!ProjectKeys.prefix("ABC").startsWith(ProjectKeys.prefix("A")));
        java.util.Set<String> common=ReplyDiff.common(java.util.Arrays.asList("공통 문장. 가격 1.5", "공통  문장. 가격 1.6"));
        check(common.contains("공통 문장."));
        check(common.size()==1);
        check(ReplyDiff.parts("v0.2.8 update. OK!").size()==2);
        check(ReplyDiff.common(java.util.Arrays.asList("A","a")).isEmpty());
        check(ReplyDiff.parts("你好。再见！").size()==2);
        check(ReplyDiff.common(java.util.Arrays.asList("A","A","B")).isEmpty());
        check(ReplyDiff.changes("same","same").isEmpty());
        check(ReplyDiff.changes("A\nB","A\nC").equals(java.util.Arrays.asList("  A","- B","+ C")));
        check(ReplyDiff.changes("A\nA","A").equals(java.util.Arrays.asList("  A","- A")));
        check(ReplyDiff.changes("A","A\n").equals(java.util.Arrays.asList("  A","+ ")));
        check(ReplyDiff.changes("a\n".repeat(400),"b")==null);
        check(ReplyDiff.changes("a\n".repeat(399),"b")!=null);
        String dots=".".repeat(49999);
        java.util.List<ReplyDiff.Piece> longRun=ReplyDiff.parts(dots+"X");
        check(longRun.size()==1 && longRun.get(0).key.equals(dots+"X"));
        check(ReplyDiff.parts(dots+" ").get(0).to==49999);
        java.util.List<ReplyDiff.Piece> mixed=ReplyDiff.parts("v1.0...beta... 다음。끝!");
        check(mixed.size()==3 && mixed.get(0).key.equals("v1.0...beta..."));
        check(mixed.get(0).to==14 && mixed.get(1).from==14 && mixed.get(1).to==18);
        check(ReplyDiff.common(java.util.Arrays.asList("A... B","A... C")).equals(java.util.Collections.singleton("A...")));
        System.out.println(checks+" checks passed");
    }
}
