package androidx.compose.material3;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AppBarKt$rememberBottomAppBarState$1$1 extends t implements s9.a {
    final /* synthetic */ float $initialContentOffset;
    final /* synthetic */ float $initialHeightOffset;
    final /* synthetic */ float $initialHeightOffsetLimit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBarKt$rememberBottomAppBarState$1$1(float f, float f8, float f10) {
        super(0);
        this.$initialHeightOffsetLimit = f;
        this.$initialHeightOffset = f8;
        this.$initialContentOffset = f10;
    }

    @Override // s9.a
    public final BottomAppBarState invoke() {
        return AppBarKt.BottomAppBarState(this.$initialHeightOffsetLimit, this.$initialHeightOffset, this.$initialContentOffset);
    }
}
