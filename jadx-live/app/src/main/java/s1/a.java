package s1;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import javax.inject.Inject;
import n1.a0;
import t1.n;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class a implements c {
    public static final Logger f = Logger.getLogger(a0.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f3167a;
    public final Executor b;
    public final o1.e c;
    public final u1.d d;
    public final v1.c e;

    @Inject
    public a(Executor executor, o1.e eVar, n nVar, u1.d dVar, v1.c cVar) {
        this.b = executor;
        this.c = eVar;
        this.f3167a = nVar;
        this.d = dVar;
        this.e = cVar;
    }
}
