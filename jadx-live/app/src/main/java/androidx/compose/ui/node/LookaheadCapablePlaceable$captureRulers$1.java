package androidx.compose.ui.node;

import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class LookaheadCapablePlaceable$captureRulers$1 extends t implements s9.a {
    final /* synthetic */ PlaceableResult $placeableResult;
    final /* synthetic */ long $positionOnScreen;
    final /* synthetic */ long $size;
    final /* synthetic */ LookaheadCapablePlaceable this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LookaheadCapablePlaceable$captureRulers$1(LookaheadCapablePlaceable lookaheadCapablePlaceable, long j10, long j11, PlaceableResult placeableResult) {
        super(0);
        this.this$0 = lookaheadCapablePlaceable;
        this.$positionOnScreen = j10;
        this.$size = j11;
        this.$placeableResult = placeableResult;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m5778invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m5778invoke() {
        this.this$0.getRulerScope().setCoordinatesAccessed(false);
        this.this$0.getRulerScope().m5776setPositionOnScreengyyYBs(this.$positionOnScreen);
        this.this$0.getRulerScope().m5777setSizeozmzZPI(this.$size);
        c rulers = this.$placeableResult.getResult().getRulers();
        if (rulers != null) {
            rulers.invoke(this.this$0.getRulerScope());
        }
    }
}
