package androidx.compose.material3;

import k9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SliderKt", f = "Slider.kt", l = {1426}, m = "awaitSlop-8vUncbI")
public final class SliderKt$awaitSlop$1 extends k9.c {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public SliderKt$awaitSlop$1(i9.e<? super SliderKt$awaitSlop$1> eVar) {
        super(eVar);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SliderKt.m2263awaitSlop8vUncbI(null, 0L, 0, this);
    }
}
