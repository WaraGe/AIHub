package com.ukbuild.aihub;

import java.util.*;
import java.util.regex.*;

final class ReplyDiff {
    static final Pattern boundaries=Pattern.compile("[\\n。！？!?]+|[.]+(?=\\s|$)");
    static final class Piece {
        final int from,to;
        final String key;
        Piece(int f,int t,String k){from=f;to=t;key=k;}
    }
    static List<Piece> parts(String text){
        ArrayList<Piece> result=new ArrayList<>();
        Matcher m=boundaries.matcher(text);
        int start=0;
        do{
            boolean match=m.find();
            int end=match?m.end():text.length();
            String phrase=text.substring(start,end).trim().replaceAll("\\s+"," ");
            if(!phrase.isEmpty())result.add(new Piece(start,end,phrase));
            if(!match)break;
            start=end;
        }while(start<text.length());
        return result;
    }
    static Set<String> common(List<String> answers){
        HashSet<String> all=null;
        for(String answer:answers){
            HashSet<String> phrases=new HashSet<>();
            for(Piece p:parts(answer))phrases.add(p.key);
            if(all==null)all=phrases;else all.retainAll(phrases);
            if(all.isEmpty())break;
        }
        return all==null?Collections.emptySet():all;
    }
}
