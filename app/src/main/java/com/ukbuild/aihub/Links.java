package com.ukbuild.aihub;
import java.net.URI;

final class Links {
    static boolean valid(String s){
        try{
            URI u=new URI(s);
            return "https".equals(u.getScheme())&&u.getHost()!=null
                    &&u.getRawUserInfo()==null&&u.getRawQuery()==null
                    &&u.getFragment()==null&&u.getPort()<=65535&&u.getPort()!=0;
        }catch(Exception e){return false;}
    }
}
