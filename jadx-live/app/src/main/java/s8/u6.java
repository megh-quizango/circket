package s8;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class u6 extends ArrayList implements n6 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile int f3489j;

    @Override // s8.n6
    public final void a(j6 j6Var) {
        if (j6Var.getAndIncrement() != 0) {
            return;
        }
        g8.r rVar = j6Var.k;
        int iAddAndGet = 1;
        while (!j6Var.m) {
            int i10 = this.f3489j;
            Integer num = (Integer) j6Var.l;
            int iIntValue = num != null ? num.intValue() : 0;
            while (iIntValue < i10) {
                Object obj = get(iIntValue);
                if (obj == x8.l.f3995j) {
                    rVar.onComplete();
                    return;
                } else {
                    if (obj instanceof x8.k) {
                        rVar.onError(((x8.k) obj).f3994j);
                        return;
                    }
                    rVar.onNext(obj);
                    if (j6Var.m) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
            }
            j6Var.l = Integer.valueOf(iIntValue);
            iAddAndGet = j6Var.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // s8.n6
    public final void b(Throwable th) {
        add(new x8.k(th));
        this.f3489j++;
    }

    @Override // s8.n6
    public final void c(Object obj) {
        add(obj);
        this.f3489j++;
    }

    @Override // s8.n6
    public final void complete() {
        add(x8.l.f3995j);
        this.f3489j++;
    }
}
