package com.ukbuild.testreceiver;
import android.app.Activity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class Receiver extends Activity {
    @Override public void onCreate(Bundle b){
        super.onCreate(b);
        Button button=new Button(this);
        boolean multi=Intent.ACTION_SEND_MULTIPLE.equals(getIntent().getAction());
        String message=multi?null:getIntent().getStringExtra(Intent.EXTRA_TEXT);
        button.setText(message==null?"Launch OK":message.contains("AIHubTest42")?"Request arrived":"Wrong content");
        button.setAllCaps(false);
        button.setOnClickListener(v->startActivity(new Intent(Intent.ACTION_SEND).setType("text/plain")
            .setPackage("com.ukbuild.aihub").putExtra(Intent.EXTRA_TEXT,"ExampleReply42")));
        if(getIntent().getBooleanExtra("largeCopy",false)){
            button.setText("Copy oversized reply");
            button.setOnClickListener(v->{
                String value=new String(new char[50000]).replace((char)0,'x')+"Z";
                android.content.ClipboardManager manager=getSystemService(android.content.ClipboardManager.class);
                manager.setPrimaryClip(android.content.ClipData.newPlainText("Oversize",value));
                // An unchanged editor alone cannot distinguish rejection from a missing paste.
                android.content.ClipData copy=manager.getPrimaryClip();
                if(copy==null||copy.getItemCount()!=1||!value.equals(String.valueOf(copy.getItemAt(0).getText()))){
                    button.setText("Oversize clipboard mismatch");
                    button.setEnabled(false);
                    return;
                }
                finish();
            });
        }
        if(getIntent().getBooleanExtra("blankCopy",false)){
            button.setText("Copy whitespace");
            button.setOnClickListener(v->{
                getSystemService(android.content.ClipboardManager.class).setPrimaryClip(
                    android.content.ClipData.newPlainText("Whitespace","\u3000\u00a0"));
                finish();
            });
        }
        if(getIntent().getBooleanExtra("otherCopy",false)){
            button.setText("Foreign copy");
            button.setOnClickListener(v->{
                getSystemService(android.content.ClipboardManager.class).setPrimaryClip(android.content.ClipData.newPlainText("Receiver","Foreign42"));
                finish();
            });
        }
        if(getIntent().getBooleanExtra("reuseClip",false)){
            button.setText("Extend copy");
            button.setOnClickListener(v->{
                android.content.ClipboardManager manager=getSystemService(android.content.ClipboardManager.class);
                android.content.ClipData copy=manager.getPrimaryClip();
                if(copy==null||copy.getDescription().getExtras()==null){button.setText("Missing copy");return;}
                copy.addItem(new android.content.ClipData.Item("SecondClip49"));
                manager.setPrimaryClip(copy);
                finish();
            });
        }
        String mime=getIntent().getType();
        if("text/plain".equals(mime)&&message!=null&&message.contains("ChatGPT40.")){
            StringBuilder expected=new StringBuilder("— ChatGPT —\n    ChatGPT40.");
            for(int i=0;i<190;i++)expected.append("LongSentenceForTesting.");
            button.setText(Intent.ACTION_SEND.equals(getIntent().getAction())&&message.equals(expected.append("\n").toString())
                ?"Accepted reply only":"Unexpected decision payload");
            button.setOnClickListener(v->finish());
        }
        if(multi){
            java.util.ArrayList<android.net.Uri> files=getIntent().getParcelableArrayListExtra(Intent.EXTRA_STREAM);
            java.util.ArrayList<CharSequence> captions=getIntent().getCharSequenceArrayListExtra(Intent.EXTRA_TEXT);
            boolean ok=files!=null&&files.size()==2&&!files.get(0).equals(files.get(1))&&captions!=null&&captions.size()==2
                &&captions.get(0).toString().contains("OtherDraft25")&&captions.get(1).length()==0
                &&(getIntent().getFlags()&Intent.FLAG_GRANT_WRITE_URI_PERMISSION)==0;
            if(ok)for(android.net.Uri u:files){
                try(java.io.InputStream stream=getContentResolver().openInputStream(u)){
                    if(stream.read()!=137)ok=false;
                }catch(Exception error){ok=false;}
            }
            button.setText(ok?"Two images received":"Failed multi share");
            button.setOnClickListener(v->finish());
        }else if("image/png".equals(mime)||"application/pdf".equals(mime)){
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
        if(getIntent().getBooleanExtra("batchTest",false)){
            button.setText("Share two texts");
            button.setOnClickListener(v->{
                java.util.ArrayList<CharSequence> texts=new java.util.ArrayList<>();
                texts.add("BatchFirst48");texts.add("BatchSecond48");
                startActivity(new Intent(Intent.ACTION_SEND_MULTIPLE).setType("text/plain")
                    .setPackage("com.ukbuild.aihub").putCharSequenceArrayListExtra(Intent.EXTRA_TEXT,texts));
                finish();
            });
        }
        if(getIntent().getBooleanExtra("clipFallback",false)){
            button.setText("Send clip fallback");
            button.setOnClickListener(v->{
                Intent share=new Intent(Intent.ACTION_SEND).setType("text/plain")
                    .setPackage("com.ukbuild.aihub").putExtra(Intent.EXTRA_TEXT,"\u202f");
                share.setClipData(android.content.ClipData.newPlainText("Reply","ClipReply75"));
                startActivity(share);
                finish();
            });
        }
        if(getIntent().getBooleanExtra("partialBatch",false)){
            boolean mismatch=getIntent().getBooleanExtra("misaligned",false);
            button.setText(mismatch?"Send conflicting batch":"Send partial batch");
            button.setOnClickListener(v->{
                java.util.ArrayList<CharSequence> values=new java.util.ArrayList<>();
                values.add(mismatch?"Rejected86":"First78");values.add("\u00a0\u3000");
                android.content.ClipData clip=android.content.ClipData.newPlainText("Replies",mismatch?"Conflict86":"First78");
                clip.addItem(new android.content.ClipData.Item(mismatch?"Hidden86":"Second78"));
                Intent share=new Intent(Intent.ACTION_SEND_MULTIPLE).setType("text/plain")
                    .setPackage("com.ukbuild.aihub").putCharSequenceArrayListExtra(Intent.EXTRA_TEXT,values);
                share.setClipData(clip);
                startActivity(share);
                finish();
            });
        }
        if(getIntent().getBooleanExtra("shareOnly",false)){
            setLauncher(false);
            finish();
            return;
        }
        if("AIHub 연결 테스트".equals(message)){
            button.setText("Sample received");
            button.setOnClickListener(v->{setLauncher(true);finish();});
        }
        setContentView(button);
    }
    private void setLauncher(boolean enabled){
        getPackageManager().setComponentEnabledSetting(
            new android.content.ComponentName(this,getPackageName()+".Launch"),
            enabled?android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_DEFAULT:
                android.content.pm.PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            android.content.pm.PackageManager.DONT_KILL_APP);
    }
}
