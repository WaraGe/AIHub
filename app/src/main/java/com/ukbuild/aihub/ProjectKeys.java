package com.ukbuild.aihub;

final class ProjectKeys {
    static boolean scoped(String key) {
        return key.equals("mode") || key.equals("task") || key.equals("auto")
            || key.startsWith("rule/") || key.matches("(role|sel)[0-9]+");
    }
    static String prefix(String project) { return "pr/"+project+"/"; }
    static String map(String project,String key) {
        return scoped(key) ? prefix(project)+key : key;
    }
}
