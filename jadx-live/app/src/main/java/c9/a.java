package c9;

import g8.r;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicBoolean implements i8.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r f966j;
    public final b k;

    public a(r rVar, b bVar) {
        this.f966j = rVar;
        this.k = bVar;
    }

    @Override // i8.b
    public final void dispose() {
        if (compareAndSet(false, true)) {
            this.k.d(this);
        }
    }
}
