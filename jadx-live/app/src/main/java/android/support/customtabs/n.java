package android.support.customtabs;

import android.os.Bundle;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface n extends IInterface {
    public static final String d = "android$support$customtabs$IPostMessageService".replace('$', '.');

    void onMessageChannelReady(d dVar, Bundle bundle);

    void onPostMessage(d dVar, String str, Bundle bundle);
}
