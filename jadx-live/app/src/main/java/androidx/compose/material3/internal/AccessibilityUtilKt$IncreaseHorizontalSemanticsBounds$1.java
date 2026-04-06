package androidx.compose.material3.internal;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1 extends t implements f {
    public static final AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1 INSTANCE = new AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1();

    /* JADX INFO: renamed from: androidx.compose.material3.internal.AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ int $paddingPx;
        final /* synthetic */ Placeable $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Placeable placeable, int i10) {
            super(1);
            this.$placeable = placeable;
            this.$paddingPx = i10;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope.place$default(placementScope, this.$placeable, -this.$paddingPx, 0, 0.0f, 4, null);
        }
    }

    public AccessibilityUtilKt$IncreaseHorizontalSemanticsBounds$1() {
        super(3);
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m2658invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final MeasureResult m2658invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iMo368roundToPx0680j_4 = measureScope.mo368roundToPx0680j_4(AccessibilityUtilKt.getHorizontalSemanticsBoundsPadding());
        int i10 = iMo368roundToPx0680j_4 * 2;
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(ConstraintsKt.m6811offsetNN6EwU(j10, i10, 0));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth() - i10, placeableMo5543measureBRTryo0.getHeight(), null, new AnonymousClass1(placeableMo5543measureBRTryo0, iMo368roundToPx0680j_4), 4, null);
    }
}
