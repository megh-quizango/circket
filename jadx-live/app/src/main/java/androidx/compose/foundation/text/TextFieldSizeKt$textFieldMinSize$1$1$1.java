package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;
import s9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSizeKt$textFieldMinSize$1$1$1 extends t implements f {
    final /* synthetic */ TextFieldSize $minSizeState;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements c {
        final /* synthetic */ Placeable $measured;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Placeable placeable) {
            super(1);
            this.$measured = placeable;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope.placeRelative$default(placementScope, this.$measured, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSizeKt$textFieldMinSize$1$1$1(TextFieldSize textFieldSize) {
        super(3);
        this.$minSizeState = textFieldSize;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m1113invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final MeasureResult m1113invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        long jM1112getMinSizeYbymL2g = this.$minSizeState.m1112getMinSizeYbymL2g();
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, h.c(IntSize.m7010getWidthimpl(jM1112getMinSizeYbymL2g), Constraints.m6794getMinWidthimpl(j10), Constraints.m6792getMaxWidthimpl(j10)), 0, h.c(IntSize.m7009getHeightimpl(jM1112getMinSizeYbymL2g), Constraints.m6793getMinHeightimpl(j10), Constraints.m6791getMaxHeightimpl(j10)), 0, 10, null));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new AnonymousClass1(placeableMo5543measureBRTryo0), 4, null);
    }
}
