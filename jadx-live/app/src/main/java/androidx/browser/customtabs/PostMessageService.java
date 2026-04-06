package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.customtabs.d;
import android.support.customtabs.m;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {
    private m mBinder = new m() { // from class: androidx.browser.customtabs.PostMessageService.1
        @Override // android.support.customtabs.n
        public void onMessageChannelReady(@NonNull d dVar, @Nullable Bundle bundle) throws RemoteException {
            dVar.onMessageChannelReady(bundle);
        }

        @Override // android.support.customtabs.n
        public void onPostMessage(@NonNull d dVar, @NonNull String str, @Nullable Bundle bundle) throws RemoteException {
            dVar.onPostMessage(str, bundle);
        }
    };

    @Override // android.app.Service
    @NonNull
    public IBinder onBind(@Nullable Intent intent) {
        return this.mBinder;
    }
}
