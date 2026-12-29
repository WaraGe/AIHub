package com.ukbuild.aihub;

final class ProjectKeys {
    static String replyLabel(String name) {
        if(!name.contains("·") && !name.contains("「") && !name.contains("」"))return name;
        return "「"+name.replace("「","「「").replace("」","」」")+"」";
    }
    static boolean validName(String name,String projects) {
        if(name.trim().isEmpty() || name.length()>40 || name.equalsIgnoreCase("Default")
            || name.contains("/") || java.util.Arrays.asList(projects.split("\n")).contains(name))return false;
        boolean visible=false;
        for(int i=0;i<name.length();){
            int c=name.codePointAt(i);
            i+=Character.charCount(c);
            if(Character.isISOControl(c)||c=='\u2028'||c=='\u2029')return false;
            if(!Character.isSpaceChar(c)&&!Character.isWhitespace(c)&&Character.getType(c)!=Character.FORMAT)visible=true;
        }
        return visible;
    }
    static boolean scoped(String key) {
        return key.equals("mode") || key.equals("task") || key.equals("auto")
            || key.startsWith("rule/") || key.matches("(role|sel)[0-9]+");
    }
    static String prefix(String project) { return "pr/"+project+"/"; }
    static String map(String project,String key) {
        return scoped(key) ? prefix(project)+key : key;
    }
}
