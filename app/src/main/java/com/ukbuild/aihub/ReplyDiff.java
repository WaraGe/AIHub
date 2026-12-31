package com.ukbuild.aihub;

import java.util.*;
import java.util.regex.*;

final class ReplyDiff {
    // Try each run of dots only once, even when no sentence break follows.
    static final Pattern boundaries=Pattern.compile("[\\n。！？!?]+|(?<![.])[.]++(?=\\s|$)");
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

    // Row prefixes are kept separate from user text. Bound the LCS table for large pastes.
    static List<String> changes(String saved,String current){
        if(saved.equals(current))return Collections.emptyList();
        String[] a=saved.split("\n",402),b=current.split("\n",402);
        if(a.length>400||b.length>400)return null;
        int[][] keep=new int[a.length+1][b.length+1];
        for(int i=a.length-1;i>=0;i--)for(int j=b.length-1;j>=0;j--)
            keep[i][j]=a[i].equals(b[j])?1+keep[i+1][j+1]:Math.max(keep[i+1][j],keep[i][j+1]);
        List<String> rows=new ArrayList<>();
        for(int i=0,j=0;i<a.length||j<b.length;){
            if(i<a.length&&j<b.length&&a[i].equals(b[j])){rows.add("  "+a[i++]);j++;}
            else if(j==b.length||(i<a.length&&keep[i+1][j]>=keep[i][j+1]))rows.add("- "+a[i++]);
            else rows.add("+ "+b[j++]);
        }
        return rows;
    }
}
