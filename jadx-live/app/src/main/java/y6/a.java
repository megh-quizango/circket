package y6;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import com.google.firebase.messaging.CommonNotificationBuilder;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ NotificationChannel a() {
        return new NotificationChannel("restored_OS_notifications", "Restored", 2);
    }

    public static /* synthetic */ NotificationChannelGroup b(String str, String str2) {
        return new NotificationChannelGroup(str, str2);
    }

    public static /* synthetic */ NotificationChannel l() {
        return new NotificationChannel(CommonNotificationBuilder.FCM_FALLBACK_NOTIFICATION_CHANNEL, "Miscellaneous", 3);
    }
}
