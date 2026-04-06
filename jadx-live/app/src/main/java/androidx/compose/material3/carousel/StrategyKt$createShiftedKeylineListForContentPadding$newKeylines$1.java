package androidx.compose.material3.carousel;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class StrategyKt$createShiftedKeylineListForContentPadding$newKeylines$1 extends t implements c {
    final /* synthetic */ KeylineList $from;
    final /* synthetic */ float $sizeReduction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrategyKt$createShiftedKeylineListForContentPadding$newKeylines$1(KeylineList keylineList, float f) {
        super(1);
        this.$from = keylineList;
        this.$sizeReduction = f;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((KeylineListScope) obj);
        return r0.f1833a;
    }

    public final void invoke(KeylineListScope keylineListScope) {
        KeylineList keylineList = this.$from;
        float f = this.$sizeReduction;
        int size = keylineList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Keyline keyline = keylineList.get(i10);
            keylineListScope.add(keyline.getSize() - Math.abs(f), keyline.isAnchor());
        }
    }
}
