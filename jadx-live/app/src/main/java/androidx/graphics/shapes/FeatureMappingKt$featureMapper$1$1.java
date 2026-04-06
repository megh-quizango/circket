package androidx.graphics.shapes;

import d9.q;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FeatureMappingKt$featureMapper$1$1 extends t implements c {
    public static final FeatureMappingKt$featureMapper$1$1 INSTANCE = new FeatureMappingKt$featureMapper$1$1();

    public FeatureMappingKt$featureMapper$1$1() {
        super(1);
    }

    @Override // s9.c
    public final CharSequence invoke(q it) {
        s.g(it, "it");
        return ((Number) it.f1832j).floatValue() + " -> " + ((Number) it.k).floatValue();
    }
}
