package p3;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends c {
    public final transient int p;

    public s() {
        super(a0.b(12));
        v.c(3, "expectedValuesPerKey");
        this.p = 3;
    }

    @Override // p3.c
    public final Collection j() {
        return new ArrayList(this.p);
    }
}
