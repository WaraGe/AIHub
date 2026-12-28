package com.ukbuild.testreceiver;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class Receiver extends Activity {
    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        Button button=new Button(this);
        String message=getIntent().getStringExtra(Intent.EXTRA_TEXT);
        button.setText(message==null?"Launch OK":message.contains("AIHubTest42")?"Request arrived":"Wrong content");
        button.setAllCaps(false);
        button.setOnClickListener(v->startActivity(new Intent(Intent.ACTION_SEND).setType("text/plain")
            .setPackage("com.ukbuild.aihub").putExtra(Intent.EXTRA_TEXT,"ExampleReply42")));
        if(getIntent().getBooleanExtra("otherCopy",false)){
            button.setText("Foreign copy");
            button.setOnClickListener(v->{
                getSystemService(android.content.ClipboardManager.class).setPrimaryClip(android.content.ClipData.newPlainText("Receiver","Foreign42"));
                finish();
            });
        }
        String mime=getIntent().getType();
        if("image/png".equals(mime)||"application/pdf".equals(mime)){
            android.net.Uri file=getIntent().getParcelableExtra(Intent.EXTRA_STREAM);
            boolean valid=false;
            try(java.io.InputStream stream=getContentResolver().openInputStream(file)){
                int first=stream.read();
                valid=("image/png".equals(mime)?first==137:first==37)
                    &&message!=null&&message.contains("OtherDraft25")
                    &&(getIntent().getFlags()&Intent.FLAG_GRANT_WRITE_URI_PERMISSION)==0;
            }catch(Exception ignored){}
            button.setText(valid?"Attachment received "+mime:"Invalid attachment");
            button.setOnClickListener(v->finish());
        }
        setContentView(button);
    }
}
