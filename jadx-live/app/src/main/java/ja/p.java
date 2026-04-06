package ja;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fa.d f2435a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        String property;
        Object next;
        int i10 = y.f2441a;
        String str = null;
        Object[] objArr = 0;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new fa.a()).iterator();
            kotlin.jvm.internal.s.g(it, "<this>");
            Iterator it2 = aa.t.c(new aa.a(new aa.p(it))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((o) next).getClass();
                    do {
                        ((o) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            if (((o) next) == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == null) {
                throw new IllegalStateException("The main looper is not available");
            }
            f2435a = new fa.d(fa.f.a(mainLooper), str, 2, objArr == true ? 1 : 0);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
