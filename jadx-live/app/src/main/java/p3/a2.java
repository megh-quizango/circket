package p3;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class a2 implements o3.a0, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f2827j;

    public a2() {
        v.c(2, "expectedValuesPerKey");
        this.f2827j = 2;
    }

    @Override // o3.a0
    public final Object get() {
        return new ArrayList(this.f2827j);
    }
}
