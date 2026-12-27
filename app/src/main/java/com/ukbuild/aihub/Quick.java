package com.ukbuild.aihub;
import android.app.PendingIntent;
import android.content.*;
import android.appwidget.*;
import android.widget.RemoteViews;
import android.service.quicksettings.TileService;

public class Quick extends AppWidgetProvider {
    static Intent intent(Context c){
        return new Intent(c,MainActivity.class).setAction("com.ukbuild.aihub.OPEN").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TOP);
    }
    static PendingIntent pending(Context c){
        return PendingIntent.getActivity(c,42,intent(c),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
    }
    public void onUpdate(Context c,AppWidgetManager m,int[] ids){
        for(int id:ids){
            RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.quick);
            v.setOnClickPendingIntent(R.id.quick,pending(c));m.updateAppWidget(id,v);
        }
    }
    public static class Tile extends TileService {
        public void onClick(){
            if(android.os.Build.VERSION.SDK_INT>=34)startActivityAndCollapse(pending(this));
            else startActivityAndCollapse(intent(this));
        }
    }
}
