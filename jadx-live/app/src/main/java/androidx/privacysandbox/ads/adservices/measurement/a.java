package androidx.privacysandbox.ads.adservices.measurement;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ NotificationChannel c(int i10) {
        return new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", i10);
    }

    public static /* synthetic */ NotificationChannel e(String str) {
        return new NotificationChannel("com.google.android.gms.availability", str, 4);
    }

    public static /* synthetic */ AudioFocusRequest.Builder h() {
        return new AudioFocusRequest.Builder(1);
    }

    public static /* synthetic */ void o() {
    }
}
