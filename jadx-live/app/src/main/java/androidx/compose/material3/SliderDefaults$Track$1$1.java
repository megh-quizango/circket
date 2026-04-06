package androidx.compose.material3;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.PointMode;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SliderDefaults$Track$1$1 extends t implements s9.c {
    final /* synthetic */ long $activeTickColor;
    final /* synthetic */ long $activeTrackColor;
    final /* synthetic */ long $inactiveTickColor;
    final /* synthetic */ long $inactiveTrackColor;
    final /* synthetic */ SliderPositions $sliderPositions;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SliderDefaults$Track$1$1(long j10, SliderPositions sliderPositions, long j11, long j12, long j13) {
        super(1);
        this.$inactiveTrackColor = j10;
        this.$sliderPositions = sliderPositions;
        this.$activeTrackColor = j11;
        this.$inactiveTickColor = j12;
        this.$activeTickColor = j13;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DrawScope) obj);
        return r0.f1833a;
    }

    public final void invoke(DrawScope drawScope) {
        long j10;
        long j11;
        boolean z10 = drawScope.getLayoutDirection() == LayoutDirection.Rtl;
        long jOffset = OffsetKt.Offset(0.0f, Offset.m3889getYimpl(drawScope.mo4699getCenterF1C5BW0()));
        long jOffset2 = OffsetKt.Offset(Size.m3957getWidthimpl(drawScope.mo4700getSizeNHjbRc()), Offset.m3889getYimpl(drawScope.mo4699getCenterF1C5BW0()));
        long j12 = jOffset;
        long j13 = z10 ? jOffset2 : j12;
        if (!z10) {
            j12 = jOffset2;
        }
        float fMo374toPx0680j_4 = drawScope.mo374toPx0680j_4(SliderDefaults.INSTANCE.m2255getTickSizeD9Ej5fM());
        float fMo374toPx0680j_42 = drawScope.mo374toPx0680j_4(SliderKt.getTrackHeight());
        long j14 = this.$inactiveTrackColor;
        StrokeCap.Companion companion = StrokeCap.Companion;
        DrawScope.m4686drawLineNGM6Ib0$default(drawScope, j14, j13, j12, fMo374toPx0680j_42, companion.m4502getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        long j15 = j13;
        long j16 = j12;
        DrawScope.m4686drawLineNGM6Ib0$default(drawScope, this.$activeTrackColor, OffsetKt.Offset((Float.valueOf(((y9.a) this.$sliderPositions.getActiveRange()).f4029j).floatValue() * (Offset.m3888getXimpl(j12) - Offset.m3888getXimpl(j13))) + Offset.m3888getXimpl(j13), Offset.m3889getYimpl(drawScope.mo4699getCenterF1C5BW0())), OffsetKt.Offset((Float.valueOf(((y9.a) this.$sliderPositions.getActiveRange()).k).floatValue() * (Offset.m3888getXimpl(j12) - Offset.m3888getXimpl(j13))) + Offset.m3888getXimpl(j13), Offset.m3889getYimpl(drawScope.mo4699getCenterF1C5BW0())), fMo374toPx0680j_42, companion.m4502getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
        float[] tickFractions = this.$sliderPositions.getTickFractions();
        SliderPositions sliderPositions = this.$sliderPositions;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = tickFractions.length;
        for (int i10 = 0; i10 < length; i10++) {
            float f = tickFractions[i10];
            Boolean boolValueOf = Boolean.valueOf(f > Float.valueOf(((y9.a) sliderPositions.getActiveRange()).k).floatValue() || f < Float.valueOf(((y9.a) sliderPositions.getActiveRange()).f4029j).floatValue());
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(Float.valueOf(f));
        }
        long j17 = this.$inactiveTickColor;
        long j18 = this.$activeTickColor;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
            List list = (List) entry.getValue();
            long j19 = j18;
            ArrayList arrayList2 = new ArrayList(list.size());
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Offset.m3877boximpl(OffsetKt.Offset(Offset.m3888getXimpl(OffsetKt.m3911lerpWko1d7g(j15, j16, ((Number) list.get(i11)).floatValue())), Offset.m3889getYimpl(drawScope.mo4699getCenterF1C5BW0()))));
            }
            long j20 = j15;
            long j21 = j16;
            int iM4449getPointsr_lszbg = PointMode.Companion.m4449getPointsr_lszbg();
            if (zBooleanValue) {
                j11 = j19;
                j10 = j17;
            } else {
                j10 = j19;
                j11 = j10;
            }
            DrawScope.m4691drawPointsF8ZwMP8$default(drawScope, arrayList2, iM4449getPointsr_lszbg, j10, fMo374toPx0680j_4, StrokeCap.Companion.m4502getRoundKaPHkGw(), null, 0.0f, null, 0, 480, null);
            j16 = j21;
            j18 = j11;
            j15 = j20;
        }
    }
}
