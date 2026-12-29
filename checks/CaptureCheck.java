import java.io.*;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

class CaptureCheck {
    // Inspect only the center of the full-screen emulator, excluding system bars.
    static boolean readable(BufferedImage image) {
        int w=image.getWidth(), h=image.getHeight(), low=255, high=0;
        if(w<100 || h<100)throw new IllegalArgumentException("invalid screenshot");
        for(int y=h/4;y<h*3/4;y++)for(int x=w/5;x<w*4/5;x++){
            int c=image.getRGB(x,y);
            int l=((c>>16&255)+(c>>8&255)+(c&255))/3;
            low=Math.min(low,l); high=Math.max(high,l);
        }
        return high-low>32;
    }
    public static void main(String[] args)throws IOException{
        if(args.length==0)throw new IllegalArgumentException();
        for(String name:args){
            boolean visible=readable(ImageIO.read(new File(name)));
            if(visible!=new File(name).getName().startsWith("visible-"))
                throw new AssertionError("Unexpected screen contrast: "+new File(name).getName());
        }
        System.out.println("PASS "+args.length+" screen contrast checks");
    }
}
