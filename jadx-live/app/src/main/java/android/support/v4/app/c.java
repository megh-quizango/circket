package android.support.v4.app;

import android.app.Notification;
import android.os.IInterface;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface c extends IInterface {
    public static final String g = "android$support$v4$app$INotificationSideChannel".replace('$', '.');

    void cancel(String str, int i10, String str2);

    void cancelAll(String str);

    void notify(String str, int i10, String str2, Notification notification);
}
