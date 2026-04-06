package com.personal.sdk.BrowserCustomTab;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class RedirectActivity extends Activity {
    public static final String CUSTOM_TAB_REDIRECT_ACTION = "RedirectActivity.action_customTabRedirect";
    private static final int CUSTOM_TAB_REDIRECT_REQUEST_CODE = 2;
    public static final String DESTROY_ACTION = "RedirectActivity.action_destroy";
    private BroadcastReceiver closeReceiver;

    @Override // android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i11 == 0) {
            try {
                LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(CUSTOM_TAB_REDIRECT_ACTION));
                this.closeReceiver = new BroadcastReceiver() { // from class: com.personal.sdk.BrowserCustomTab.RedirectActivity.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent2) {
                        RedirectActivity.this.finish();
                    }
                };
                LocalBroadcastManager.getInstance(this).registerReceiver(this.closeReceiver, new IntentFilter(DESTROY_ACTION));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            Intent intent = new Intent(this, (Class<?>) CustomTabActivity.class);
            intent.setAction(CUSTOM_TAB_REDIRECT_ACTION);
            intent.addFlags(603979776);
            startActivityForResult(intent, 2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            LocalBroadcastManager.getInstance(this).unregisterReceiver(this.closeReceiver);
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroy();
    }
}
