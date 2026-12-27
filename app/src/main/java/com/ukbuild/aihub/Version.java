package com.ukbuild.aihub;

final class Version {
    static int compare(String left,String right){
        String[] a=parts(left),b=parts(right);
        for(int i=0;i<3;i++){
            int c=Integer.compare(Integer.parseInt(a[i]),Integer.parseInt(b[i]));
            if(c!=0)return c;
        }
        return 0;
    }
    private static String[] parts(String v){
        if(!v.matches("v?[0-9]{1,6}([.][0-9]{1,6}){2}"))throw new IllegalArgumentException();
        return v.replaceFirst("^v","").split("[.]");
    }
}
