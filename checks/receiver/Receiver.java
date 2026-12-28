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
        setContentView(button);
    }
}
