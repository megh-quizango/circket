package androidx.core.graphics.drawable;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ NotificationChannel c(int i10, String str, String str2) {
        return new NotificationChannel(str, str2, i10);
    }

    public static /* synthetic */ AudioFocusRequest.Builder g(int i10) {
        return new AudioFocusRequest.Builder(i10);
    }

    public static /* bridge */ /* synthetic */ AudioFocusRequest l(Object obj) {
        return (AudioFocusRequest) obj;
    }

    public static /* synthetic */ void v() {
    }
}
