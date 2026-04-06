package m9;

import e9.p0;
import e9.t;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b {
    public void a(Throwable cause, Throwable exception) {
        s.g(cause, "cause");
        s.g(exception, "exception");
        Method method = a.f2650a;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    public List b(Throwable th) {
        Object objInvoke;
        Method method = a.b;
        return (method == null || (objInvoke = method.invoke(th, null)) == null) ? p0.f1915j : t.d((Throwable[]) objInvoke);
    }
}
