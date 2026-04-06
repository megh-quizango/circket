package androidx.compose.material3;

import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SliderKt$RangeSlider$10$1 extends t implements s9.c {
    final /* synthetic */ s9.c $onValueChange;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$10$1(s9.c cVar) {
        super(1);
        this.$onValueChange = cVar;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m2267invokeIf1S1O4(((SliderRange) obj).m2281unboximpl());
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-If1S1O4, reason: not valid java name */
    public final void m2267invokeIf1S1O4(long j10) {
        this.$onValueChange.invoke(new y9.a(SliderRange.m2278getStartimpl(j10), SliderRange.m2277getEndInclusiveimpl(j10)));
    }
}
