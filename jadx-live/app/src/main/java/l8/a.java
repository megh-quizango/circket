package l8;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicReferenceArray implements i8.b {
    public a(int i10) {
        super(i10);
    }

    public final boolean a(int i10, i8.b bVar) {
        i8.b bVar2;
        do {
            bVar2 = (i8.b) get(i10);
            if (bVar2 == c.f2560j) {
                bVar.dispose();
                return false;
            }
        } while (!compareAndSet(i10, bVar2, bVar));
        if (bVar2 == null) {
            return true;
        }
        bVar2.dispose();
        return true;
    }

    @Override // i8.b
    public final void dispose() {
        i8.b bVar;
        Object obj = get(0);
        c cVar = c.f2560j;
        if (obj != cVar) {
            int length = length();
            for (int i10 = 0; i10 < length; i10++) {
                if (((i8.b) get(i10)) != cVar && (bVar = (i8.b) getAndSet(i10, cVar)) != cVar && bVar != null) {
                    bVar.dispose();
                }
            }
        }
    }
}
