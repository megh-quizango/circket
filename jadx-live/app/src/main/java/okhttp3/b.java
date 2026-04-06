package okhttp3;

import android.app.NotificationChannel;
import java.lang.invoke.MethodHandles;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class b {
    public static /* synthetic */ NotificationChannel c() {
        return new NotificationChannel("default_channel_id", "Default channel", 3);
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return MethodHandles.Lookup.class;
    }

    public static /* bridge */ /* synthetic */ MethodHandles.Lookup k(Object obj) {
        return (MethodHandles.Lookup) obj;
    }
}
