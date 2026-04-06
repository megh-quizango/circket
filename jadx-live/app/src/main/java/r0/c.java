package r0;

import androidx.annotation.NonNull;
import f1.h;
import l0.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c implements i0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3042j;

    public c(@NonNull Object obj) {
        h.c(obj, "Argument must not be null");
        this.f3042j = obj;
    }

    @Override // l0.i0
    public final Class a() {
        return this.f3042j.getClass();
    }

    @Override // l0.i0
    public final Object get() {
        return this.f3042j;
    }

    @Override // l0.i0
    public final int getSize() {
        return 1;
    }

    @Override // l0.i0
    public final void recycle() {
    }
}
