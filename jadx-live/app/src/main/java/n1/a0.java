package n1;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    public static volatile o e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w1.a f2666a;
    public final w1.a b;
    public final s1.c c;
    public final t1.j d;

    public a0(w1.a aVar, w1.a aVar2, s1.c cVar, t1.j jVar, t1.l lVar) {
        this.f2666a = aVar;
        this.b = aVar2;
        this.c = cVar;
        this.d = jVar;
        lVar.f3656a.execute(new q.a(lVar, 3));
    }

    public static a0 a() {
        o oVar = e;
        if (oVar != null) {
            return (a0) oVar.f2688s.get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (a0.class) {
                try {
                    if (e == null) {
                        n nVar = new n();
                        context.getClass();
                        nVar.k = context;
                        e = nVar.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final y c(p pVar) {
        byte[] bytes;
        Set setUnmodifiableSet = pVar != null ? Collections.unmodifiableSet(l1.a.d) : Collections.singleton(new k1.c("proto"));
        l lVar = new l();
        lVar.c = k1.f.f2449j;
        pVar.getClass();
        lVar.f2682a = "cct";
        l1.a aVar = (l1.a) pVar;
        String str = aVar.f2545a;
        String str2 = aVar.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        lVar.b = bytes;
        return new y(setUnmodifiableSet, lVar.a(), this);
    }
}
