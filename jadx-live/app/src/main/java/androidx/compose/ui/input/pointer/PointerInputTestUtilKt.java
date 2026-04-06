package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import e9.a0;
import e9.c0;
import e9.d0;
import java.util.List;
import kotlin.jvm.internal.k;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class PointerInputTestUtilKt {
    public static final PointerInputChange down(long j10, long j11, float f, float f8, List<HistoricalChange> list) {
        PointerInputChange pointerInputChange = new PointerInputChange(PointerId.m5395constructorimpl(j10), j11, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), true, 1.0f, j11, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), false, false, 0, 0L, 1536, (k) null);
        return (list == null || list.isEmpty()) ? pointerInputChange : PointerInputChange.m5404copyOHpmEuE$default(pointerInputChange, 0L, 0L, 0L, false, 0L, 0L, false, 0, list, 0L, 767, null);
    }

    public static /* synthetic */ PointerInputChange down$default(long j10, long j11, float f, float f8, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j11 = 0;
        }
        long j12 = j11;
        float f10 = (i10 & 4) != 0 ? 0.0f : f;
        float f11 = (i10 & 8) != 0 ? 0.0f : f8;
        if ((i10 & 16) != 0) {
            list = null;
        }
        return down(j10, j12, f10, f11, list);
    }

    /* JADX INFO: renamed from: invokeOverAllPasses-H0pRuoY, reason: not valid java name */
    public static final void m5465invokeOverAllPassesH0pRuoY(f fVar, PointerEvent pointerEvent, long j10) {
        m5469invokeOverPasseshUlJWOE(fVar, pointerEvent, (List<? extends PointerEventPass>) d0.i(PointerEventPass.Initial, PointerEventPass.Main, PointerEventPass.Final), j10);
    }

    /* JADX INFO: renamed from: invokeOverAllPasses-H0pRuoY$default, reason: not valid java name */
    public static /* synthetic */ void m5466invokeOverAllPassesH0pRuoY$default(f fVar, PointerEvent pointerEvent, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = IntSize.m7005constructorimpl((j11 & 4294967295L) | (j11 << 32));
        }
        m5465invokeOverAllPassesH0pRuoY(fVar, pointerEvent, j10);
    }

    /* JADX INFO: renamed from: invokeOverPass-hUlJWOE, reason: not valid java name */
    public static final void m5467invokeOverPasshUlJWOE(f fVar, PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j10) {
        m5469invokeOverPasseshUlJWOE(fVar, pointerEvent, (List<? extends PointerEventPass>) c0.c(pointerEventPass), j10);
    }

    /* JADX INFO: renamed from: invokeOverPass-hUlJWOE$default, reason: not valid java name */
    public static /* synthetic */ void m5468invokeOverPasshUlJWOE$default(f fVar, PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = IntSize.m7005constructorimpl((j11 & 4294967295L) | (j11 << 32));
        }
        m5467invokeOverPasshUlJWOE(fVar, pointerEvent, pointerEventPass, j10);
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE, reason: not valid java name */
    public static final void m5470invokeOverPasseshUlJWOE(f fVar, PointerEvent pointerEvent, PointerEventPass[] pointerEventPassArr, long j10) {
        m5469invokeOverPasseshUlJWOE(fVar, pointerEvent, (List<? extends PointerEventPass>) a0.K(pointerEventPassArr), j10);
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE$default, reason: not valid java name */
    public static /* synthetic */ void m5472invokeOverPasseshUlJWOE$default(f fVar, PointerEvent pointerEvent, PointerEventPass[] pointerEventPassArr, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = IntSize.m7005constructorimpl((j11 & 4294967295L) | (j11 << 32));
        }
        m5470invokeOverPasseshUlJWOE(fVar, pointerEvent, pointerEventPassArr, j10);
    }

    public static final PointerInputChange moveBy(PointerInputChange pointerInputChange, long j10, float f, float f8) {
        long jM5413getIdJ3iCeTQ = pointerInputChange.m5413getIdJ3iCeTQ();
        long uptimeMillis = pointerInputChange.getUptimeMillis();
        boolean pressed = pointerInputChange.getPressed();
        long jM5415getPositionF1C5BW0 = pointerInputChange.m5415getPositionF1C5BW0();
        long uptimeMillis2 = pointerInputChange.getUptimeMillis() + j10;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (pointerInputChange.m5415getPositionF1C5BW0() >> 32)) + f;
        return new PointerInputChange(jM5413getIdJ3iCeTQ, uptimeMillis2, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (pointerInputChange.m5415getPositionF1C5BW0() & 4294967295L)) + f8)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), true, 1.0f, uptimeMillis, jM5415getPositionF1C5BW0, pressed, false, 0, 0L, 1536, (k) null);
    }

    public static /* synthetic */ PointerInputChange moveBy$default(PointerInputChange pointerInputChange, long j10, float f, float f8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f8 = 0.0f;
        }
        return moveBy(pointerInputChange, j10, f, f8);
    }

    public static final PointerInputChange moveTo(PointerInputChange pointerInputChange, long j10, float f, float f8) {
        long jM5413getIdJ3iCeTQ = pointerInputChange.m5413getIdJ3iCeTQ();
        long uptimeMillis = pointerInputChange.getUptimeMillis();
        boolean pressed = pointerInputChange.getPressed();
        return new PointerInputChange(jM5413getIdJ3iCeTQ, j10, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), true, 1.0f, uptimeMillis, pointerInputChange.m5415getPositionF1C5BW0(), pressed, false, 0, 0L, 1536, (k) null);
    }

    public static /* synthetic */ PointerInputChange moveTo$default(PointerInputChange pointerInputChange, long j10, float f, float f8, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f8 = 0.0f;
        }
        return moveTo(pointerInputChange, j10, f, f8);
    }

    public static final PointerInputChange up(PointerInputChange pointerInputChange, long j10) {
        long jM5413getIdJ3iCeTQ = pointerInputChange.m5413getIdJ3iCeTQ();
        long uptimeMillis = pointerInputChange.getUptimeMillis();
        boolean pressed = pointerInputChange.getPressed();
        return new PointerInputChange(jM5413getIdJ3iCeTQ, j10, pointerInputChange.m5415getPositionF1C5BW0(), false, 1.0f, uptimeMillis, pointerInputChange.m5415getPositionF1C5BW0(), pressed, false, 0, 0L, 1536, (k) null);
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE, reason: not valid java name */
    public static final void m5469invokeOverPasseshUlJWOE(f fVar, PointerEvent pointerEvent, List<? extends PointerEventPass> list, long j10) {
        if (pointerEvent.getChanges().isEmpty()) {
            throw new IllegalArgumentException("invokeOverPasses called with no changes");
        }
        if (list.isEmpty()) {
            throw new IllegalArgumentException("invokeOverPasses called with no passes");
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            fVar.invoke(pointerEvent, list.get(i10), IntSize.m7002boximpl(j10));
        }
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE$default, reason: not valid java name */
    public static /* synthetic */ void m5471invokeOverPasseshUlJWOE$default(f fVar, PointerEvent pointerEvent, List list, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            long j11 = Integer.MAX_VALUE;
            j10 = IntSize.m7005constructorimpl((j11 & 4294967295L) | (j11 << 32));
        }
        m5469invokeOverPasseshUlJWOE(fVar, pointerEvent, (List<? extends PointerEventPass>) list, j10);
    }
}
