package android.support.customtabs;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface h extends IInterface {
    public static final String b = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    Bundle extraCommand(String str, Bundle bundle);

    boolean isEngagementSignalsApiAvailable(d dVar, Bundle bundle);

    boolean mayLaunchUrl(d dVar, Uri uri, Bundle bundle, List list);

    boolean newSession(d dVar);

    boolean newSessionWithExtras(d dVar, Bundle bundle);

    int postMessage(d dVar, String str, Bundle bundle);

    boolean receiveFile(d dVar, Uri uri, int i10, Bundle bundle);

    boolean requestPostMessageChannel(d dVar, Uri uri);

    boolean requestPostMessageChannelWithExtras(d dVar, Uri uri, Bundle bundle);

    boolean setEngagementSignalsCallback(d dVar, IBinder iBinder, Bundle bundle);

    boolean updateVisuals(d dVar, Bundle bundle);

    boolean validateRelationship(d dVar, int i10, Uri uri, Bundle bundle);

    boolean warmup(long j10);
}
