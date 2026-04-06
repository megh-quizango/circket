package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSizeKt;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TimePickerKt$ClockText$1$1 extends t implements s9.c {
    final /* synthetic */ MutableState<Offset> $center$delegate;
    final /* synthetic */ MutableState<IntOffset> $parentCenter$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerKt$ClockText$1$1(MutableState<IntOffset> mutableState, MutableState<Offset> mutableState2) {
        super(1);
        this.$parentCenter$delegate = mutableState;
        this.$center$delegate = mutableState2;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((LayoutCoordinates) obj);
        return r0.f1833a;
    }

    public final void invoke(LayoutCoordinates layoutCoordinates) {
        MutableState<IntOffset> mutableState = this.$parentCenter$delegate;
        LayoutCoordinates parentCoordinates = layoutCoordinates.getParentCoordinates();
        TimePickerKt.ClockText$lambda$33(mutableState, parentCoordinates != null ? IntSizeKt.m7016getCenterozmzZPI(parentCoordinates.mo5551getSizeYbymL2g()) : IntOffset.Companion.m6978getZeronOccac());
        TimePickerKt.ClockText$lambda$30(this.$center$delegate, LayoutCoordinatesKt.boundsInParent(layoutCoordinates).m3918getCenterF1C5BW0());
    }
}
