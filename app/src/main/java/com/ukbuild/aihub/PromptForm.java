package com.ukbuild.aihub;
import java.util.*;
import java.util.regex.*;

final class PromptForm {
    private static final Pattern FIELD=Pattern.compile("\\{\\{([^{}\\r\\n]{1,40})\\}\\}");
    static List<String> fields(String source){
        Matcher m=FIELD.matcher(source);
        LinkedHashSet<String> names=new LinkedHashSet<>();
        while(m.find()){
            String name=m.group(1).trim();
            if(name.isEmpty())throw new IllegalArgumentException();
            if(!name.equals("draft"))names.add(name);
            if(names.size()>8)throw new IllegalArgumentException();
        }
        String rest=m.replaceAll("");
        if(rest.contains("{{")||rest.contains("}}"))throw new IllegalArgumentException();
        return new ArrayList<>(names);
    }
    static String render(String source,String draft,Map<String,String> values){
        Matcher m=FIELD.matcher(source);
        boolean inserted=false;
        StringBuffer result=new StringBuffer();
        while(m.find()){
            String key=m.group(1).trim();
            boolean body=key.equals("draft");
            inserted|=body;
            String value=body?draft:values.get(key);
            if(value==null||(!body&&value.trim().isEmpty())||result.length()+value.length()>50000)
                throw new IllegalArgumentException();
            m.appendReplacement(result,Matcher.quoteReplacement(value));
        }
        m.appendTail(result);
        if(!inserted&&!draft.isEmpty())result.append("\n\n").append(draft);
        if(result.length()>50000||result.toString().trim().isEmpty())throw new IllegalArgumentException();
        return result.toString();
    }
}
