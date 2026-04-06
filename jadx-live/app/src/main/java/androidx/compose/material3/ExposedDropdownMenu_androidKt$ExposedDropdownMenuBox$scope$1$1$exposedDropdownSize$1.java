package androidx.compose.material3;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1 extends t implements f {
    final /* synthetic */ MutableIntState $anchorWidth$delegate;
    final /* synthetic */ boolean $matchTextFieldWidth;
    final /* synthetic */ MutableIntState $menuMaxHeight$delegate;

    /* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ Placeable $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Placeable placeable) {
            super(1);
            this.$placeable = placeable;
        }

        @Override // s9.c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Placeable.PlacementScope) obj);
            return r0.f1833a;
        }

        public final void invoke(Placeable.PlacementScope placementScope) {
            Placeable.PlacementScope.place$default(placementScope, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$exposedDropdownSize$1(boolean z10, MutableIntState mutableIntState, MutableIntState mutableIntState2) {
        super(3);
        this.$matchTextFieldWidth = z10;
        this.$anchorWidth$delegate = mutableIntState;
        this.$menuMaxHeight$delegate = mutableIntState2;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m1844invoke3p2s80s((MeasureScope) obj, (Measurable) obj2, ((Constraints) obj3).m6798unboximpl());
    }

    /* JADX INFO: renamed from: invoke-3p2s80s, reason: not valid java name */
    public final MeasureResult m1844invoke3p2s80s(MeasureScope measureScope, Measurable measurable, long j10) {
        int iM6809constrainWidthK40F9xA = ConstraintsKt.m6809constrainWidthK40F9xA(j10, this.$anchorWidth$delegate.getIntValue());
        int iM6808constrainHeightK40F9xA = ConstraintsKt.m6808constrainHeightK40F9xA(j10, this.$menuMaxHeight$delegate.getIntValue());
        int iM6794getMinWidthimpl = this.$matchTextFieldWidth ? iM6809constrainWidthK40F9xA : Constraints.m6794getMinWidthimpl(j10);
        if (!this.$matchTextFieldWidth) {
            iM6809constrainWidthK40F9xA = Constraints.m6792getMaxWidthimpl(j10);
        }
        Placeable placeableMo5543measureBRTryo0 = measurable.mo5543measureBRTryo0(Constraints.m6782copyZbe2FdA$default(j10, iM6794getMinWidthimpl, iM6809constrainWidthK40F9xA, 0, iM6808constrainHeightK40F9xA, 4, null));
        return MeasureScope.layout$default(measureScope, placeableMo5543measureBRTryo0.getWidth(), placeableMo5543measureBRTryo0.getHeight(), null, new AnonymousClass1(placeableMo5543measureBRTryo0), 4, null);
    }
}
