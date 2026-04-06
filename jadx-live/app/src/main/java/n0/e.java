package n0;

import f1.q;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f2657a;

    public e(int i10) {
        switch (i10) {
            case 1:
                char[] cArr = q.f1996a;
                this.f2657a = new ArrayDeque(0);
                break;
            default:
                this.f2657a = new ArrayDeque();
                break;
        }
    }

    public synchronized void a(i0.e eVar) {
        eVar.b = null;
        eVar.c = null;
        this.f2657a.offer(eVar);
    }
}
