package m0;

import f1.q;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c implements y.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2580a = 0;
    public final Object b;

    public c() {
        char[] cArr = q.f1996a;
        this.b = new ArrayDeque(20);
    }

    @Override // y.o
    public List b() {
        return (List) this.b;
    }

    @Override // y.o
    public boolean c() {
        List list = (List) this.b;
        return list.isEmpty() || (list.size() == 1 && ((f0.a) list.get(0)).c());
    }

    public void d(m mVar) {
        ArrayDeque arrayDeque = (ArrayDeque) this.b;
        if (arrayDeque.size() < 20) {
            arrayDeque.offer(mVar);
        }
    }

    public String toString() {
        switch (this.f2580a) {
            case 1:
                StringBuilder sb = new StringBuilder();
                List list = (List) this.b;
                if (!list.isEmpty()) {
                    sb.append("values=");
                    sb.append(Arrays.toString(list.toArray()));
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public c(List list) {
        this.b = list;
    }
}
