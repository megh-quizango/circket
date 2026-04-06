package androidx.compose.ui.input.pointer;

import a5.a;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class PointerInputEventData {
    public static final int $stable = 8;
    private final boolean activeHover;
    private final boolean down;
    private final List<HistoricalChange> historical;
    private final long id;
    private final long originalEventPosition;
    private final long position;
    private final long positionOnScreen;
    private final float pressure;
    private final long scrollDelta;
    private final int type;
    private final long uptime;

    public /* synthetic */ PointerInputEventData(long j10, long j11, long j12, long j13, boolean z10, float f, int i10, boolean z11, List list, long j14, long j15, k kVar) {
        this(j10, j11, j12, j13, z10, f, i10, z11, list, j14, j15);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-rc8HELY$default, reason: not valid java name */
    public static /* synthetic */ PointerInputEventData m5421copyrc8HELY$default(PointerInputEventData pointerInputEventData, long j10, long j11, long j12, long j13, boolean z10, float f, int i10, boolean z11, List list, long j14, long j15, int i11, Object obj) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20 = (i11 & 1) != 0 ? pointerInputEventData.id : j10;
        long j21 = (i11 & 2) != 0 ? pointerInputEventData.uptime : j11;
        long j22 = (i11 & 4) != 0 ? pointerInputEventData.positionOnScreen : j12;
        long j23 = (i11 & 8) != 0 ? pointerInputEventData.position : j13;
        boolean z12 = (i11 & 16) != 0 ? pointerInputEventData.down : z10;
        float f8 = (i11 & 32) != 0 ? pointerInputEventData.pressure : f;
        int i12 = (i11 & 64) != 0 ? pointerInputEventData.type : i10;
        boolean z13 = (i11 & 128) != 0 ? pointerInputEventData.activeHover : z11;
        List list2 = (i11 & 256) != 0 ? pointerInputEventData.historical : list;
        if ((i11 & 512) != 0) {
            j16 = j20;
            j17 = pointerInputEventData.scrollDelta;
        } else {
            j16 = j20;
            j17 = j14;
        }
        if ((i11 & 1024) != 0) {
            j19 = j17;
            j18 = pointerInputEventData.originalEventPosition;
        } else {
            j18 = j15;
            j19 = j17;
        }
        return pointerInputEventData.m5428copyrc8HELY(j16, j21, j22, j23, z12, f8, i12, z13, list2, j19, j18);
    }

    /* JADX INFO: renamed from: component1-J3iCeTQ, reason: not valid java name */
    public final long m5422component1J3iCeTQ() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10-F1C5BW0, reason: not valid java name */
    public final long m5423component10F1C5BW0() {
        return this.scrollDelta;
    }

    /* JADX INFO: renamed from: component11-F1C5BW0, reason: not valid java name */
    public final long m5424component11F1C5BW0() {
        return this.originalEventPosition;
    }

    public final long component2() {
        return this.uptime;
    }

    /* JADX INFO: renamed from: component3-F1C5BW0, reason: not valid java name */
    public final long m5425component3F1C5BW0() {
        return this.positionOnScreen;
    }

    /* JADX INFO: renamed from: component4-F1C5BW0, reason: not valid java name */
    public final long m5426component4F1C5BW0() {
        return this.position;
    }

    public final boolean component5() {
        return this.down;
    }

    public final float component6() {
        return this.pressure;
    }

    /* JADX INFO: renamed from: component7-T8wyACA, reason: not valid java name */
    public final int m5427component7T8wyACA() {
        return this.type;
    }

    public final boolean component8() {
        return this.activeHover;
    }

    public final List<HistoricalChange> component9() {
        return this.historical;
    }

    /* JADX INFO: renamed from: copy-rc8HELY, reason: not valid java name */
    public final PointerInputEventData m5428copyrc8HELY(long j10, long j11, long j12, long j13, boolean z10, float f, int i10, boolean z11, List<HistoricalChange> list, long j14, long j15) {
        return new PointerInputEventData(j10, j11, j12, j13, z10, f, i10, z11, list, j14, j15, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PointerInputEventData)) {
            return false;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
        return PointerId.m5397equalsimpl0(this.id, pointerInputEventData.id) && this.uptime == pointerInputEventData.uptime && Offset.m3885equalsimpl0(this.positionOnScreen, pointerInputEventData.positionOnScreen) && Offset.m3885equalsimpl0(this.position, pointerInputEventData.position) && this.down == pointerInputEventData.down && Float.compare(this.pressure, pointerInputEventData.pressure) == 0 && PointerType.m5486equalsimpl0(this.type, pointerInputEventData.type) && this.activeHover == pointerInputEventData.activeHover && s.b(this.historical, pointerInputEventData.historical) && Offset.m3885equalsimpl0(this.scrollDelta, pointerInputEventData.scrollDelta) && Offset.m3885equalsimpl0(this.originalEventPosition, pointerInputEventData.originalEventPosition);
    }

    public final boolean getActiveHover() {
        return this.activeHover;
    }

    public final boolean getDown() {
        return this.down;
    }

    public final List<HistoricalChange> getHistorical() {
        return this.historical;
    }

    /* JADX INFO: renamed from: getId-J3iCeTQ, reason: not valid java name */
    public final long m5429getIdJ3iCeTQ() {
        return this.id;
    }

    /* JADX INFO: renamed from: getOriginalEventPosition-F1C5BW0, reason: not valid java name */
    public final long m5430getOriginalEventPositionF1C5BW0() {
        return this.originalEventPosition;
    }

    /* JADX INFO: renamed from: getPosition-F1C5BW0, reason: not valid java name */
    public final long m5431getPositionF1C5BW0() {
        return this.position;
    }

    /* JADX INFO: renamed from: getPositionOnScreen-F1C5BW0, reason: not valid java name */
    public final long m5432getPositionOnScreenF1C5BW0() {
        return this.positionOnScreen;
    }

    public final float getPressure() {
        return this.pressure;
    }

    /* JADX INFO: renamed from: getScrollDelta-F1C5BW0, reason: not valid java name */
    public final long m5433getScrollDeltaF1C5BW0() {
        return this.scrollDelta;
    }

    /* JADX INFO: renamed from: getType-T8wyACA, reason: not valid java name */
    public final int m5434getTypeT8wyACA() {
        return this.type;
    }

    public final long getUptime() {
        return this.uptime;
    }

    public int hashCode() {
        return Offset.m3890hashCodeimpl(this.originalEventPosition) + ((Offset.m3890hashCodeimpl(this.scrollDelta) + ((this.historical.hashCode() + a.d((PointerType.m5487hashCodeimpl(this.type) + a.b(this.pressure, a.d((Offset.m3890hashCodeimpl(this.position) + ((Offset.m3890hashCodeimpl(this.positionOnScreen) + ((Long.hashCode(this.uptime) + (PointerId.m5398hashCodeimpl(this.id) * 31)) * 31)) * 31)) * 31, 31, this.down), 31)) * 31, 31, this.activeHover)) * 31)) * 31);
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) PointerId.m5399toStringimpl(this.id)) + ", uptime=" + this.uptime + ", positionOnScreen=" + ((Object) Offset.m3896toStringimpl(this.positionOnScreen)) + ", position=" + ((Object) Offset.m3896toStringimpl(this.position)) + ", down=" + this.down + ", pressure=" + this.pressure + ", type=" + ((Object) PointerType.m5488toStringimpl(this.type)) + ", activeHover=" + this.activeHover + ", historical=" + this.historical + ", scrollDelta=" + ((Object) Offset.m3896toStringimpl(this.scrollDelta)) + ", originalEventPosition=" + ((Object) Offset.m3896toStringimpl(this.originalEventPosition)) + ')';
    }

    private PointerInputEventData(long j10, long j11, long j12, long j13, boolean z10, float f, int i10, boolean z11, List<HistoricalChange> list, long j14, long j15) {
        this.id = j10;
        this.uptime = j11;
        this.positionOnScreen = j12;
        this.position = j13;
        this.down = z10;
        this.pressure = f;
        this.type = i10;
        this.activeHover = z11;
        this.historical = list;
        this.scrollDelta = j14;
        this.originalEventPosition = j15;
    }

    public /* synthetic */ PointerInputEventData(long j10, long j11, long j12, long j13, boolean z10, float f, int i10, boolean z11, List list, long j14, long j15, int i11, k kVar) {
        this(j10, j11, j12, j13, z10, f, i10, (i11 & 128) != 0 ? false : z11, (i11 & 256) != 0 ? new ArrayList() : list, (i11 & 512) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j14, (i11 & 1024) != 0 ? Offset.Companion.m3904getZeroF1C5BW0() : j15, null);
    }
}
