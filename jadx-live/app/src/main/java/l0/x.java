package l0;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class x implements Iterable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f2533j;

    public x(ArrayList arrayList) {
        this.f2533j = arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2533j.iterator();
    }
}
