package e0;

import android.util.Log;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f1855a = new d();

    public static void a() {
        f1855a.getClass();
        b0.g gVar = r.d.f3000a;
    }

    public static void b(String str) {
        f1855a.getClass();
        HashSet hashSet = d.f1854a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, null);
        hashSet.add(str);
    }

    public static void c(String str, Throwable th) {
        f1855a.getClass();
        HashSet hashSet = d.f1854a;
        if (hashSet.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        hashSet.add(str);
    }
}
