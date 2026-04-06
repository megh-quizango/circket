package ba;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class z implements aa.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CharSequence f918a;

    public z(CharSequence charSequence) {
        this.f918a = charSequence;
    }

    @Override // aa.h
    public final Iterator iterator() {
        return new i(this.f918a);
    }
}
