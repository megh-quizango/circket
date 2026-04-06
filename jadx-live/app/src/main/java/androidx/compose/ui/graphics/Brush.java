package androidx.compose.ui.graphics;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import d9.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public abstract class Brush {
    public static final Companion Companion = new Companion(null);
    private final long intrinsicSize;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ Brush m4080horizontalGradient8A3gB4$default(Companion companion, List list, float f, float f8, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f8 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4091horizontalGradient8A3gB4((List<Color>) list, f, f8, i10);
        }

        /* JADX INFO: renamed from: linearGradient-mHitzGk$default, reason: not valid java name */
        public static /* synthetic */ Brush m4083linearGradientmHitzGk$default(Companion companion, q[] qVarArr, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = Offset.Companion.m3904getZeroF1C5BW0();
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                j11 = Offset.Companion.m3902getInfiniteF1C5BW0();
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4094linearGradientmHitzGk(qVarArr, j12, j13, i10);
        }

        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks$default, reason: not valid java name */
        public static /* synthetic */ Brush m4085radialGradientP_VxKs$default(Companion companion, q[] qVarArr, long j10, float f, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = Offset.Companion.m3903getUnspecifiedF1C5BW0();
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f = Float.POSITIVE_INFINITY;
            }
            float f8 = f;
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4096radialGradientP_VxKs(qVarArr, j11, f8, i10);
        }

        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA$default, reason: not valid java name */
        public static /* synthetic */ Brush m4087sweepGradientUv8p0NA$default(Companion companion, q[] qVarArr, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j10 = Offset.Companion.m3903getUnspecifiedF1C5BW0();
            }
            return companion.m4098sweepGradientUv8p0NA(qVarArr, j10);
        }

        /* JADX INFO: renamed from: verticalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ Brush m4088verticalGradient8A3gB4$default(Companion companion, List list, float f, float f8, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f8 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4099verticalGradient8A3gB4((List<Color>) list, f, f8, i10);
        }

        @Stable
        /* JADX INFO: renamed from: composite-7EN7VTw, reason: not valid java name */
        public final Brush m4090composite7EN7VTw(Brush brush, Brush brush2, int i10) {
            return new CompositeShaderBrush(BrushKt.toShaderBrush(brush), BrushKt.toShaderBrush(brush2), i10, null);
        }

        @Stable
        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m4092horizontalGradient8A3gB4(q[] qVarArr, float f, float f8, int i10) {
            return m4094linearGradientmHitzGk((q[]) Arrays.copyOf(qVarArr, qVarArr.length), Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), i10);
        }

        @Stable
        /* JADX INFO: renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final Brush m4094linearGradientmHitzGk(q[] qVarArr, long j10, long j11, int i10) {
            ArrayList arrayList = new ArrayList(qVarArr.length);
            for (q qVar : qVarArr) {
                arrayList.add(Color.m4122boximpl(((Color) qVar.k).m4142unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(qVarArr.length);
            for (q qVar2 : qVarArr) {
                arrayList2.add(Float.valueOf(((Number) qVar2.f1832j).floatValue()));
            }
            return new LinearGradient(arrayList, arrayList2, j10, j11, i10, null);
        }

        @Stable
        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final Brush m4096radialGradientP_VxKs(q[] qVarArr, long j10, float f, int i10) {
            ArrayList arrayList = new ArrayList(qVarArr.length);
            for (q qVar : qVarArr) {
                arrayList.add(Color.m4122boximpl(((Color) qVar.k).m4142unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(qVarArr.length);
            for (q qVar2 : qVarArr) {
                arrayList2.add(Float.valueOf(((Number) qVar2.f1832j).floatValue()));
            }
            return new RadialGradient(arrayList, arrayList2, j10, f, i10, null);
        }

        @Stable
        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final Brush m4098sweepGradientUv8p0NA(q[] qVarArr, long j10) {
            ArrayList arrayList = new ArrayList(qVarArr.length);
            for (q qVar : qVarArr) {
                arrayList.add(Color.m4122boximpl(((Color) qVar.k).m4142unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(qVarArr.length);
            for (q qVar2 : qVarArr) {
                arrayList2.add(Float.valueOf(((Number) qVar2.f1832j).floatValue()));
            }
            return new SweepGradient(j10, arrayList, arrayList2, null);
        }

        @Stable
        /* JADX INFO: renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m4100verticalGradient8A3gB4(q[] qVarArr, float f, float f8, int i10) {
            return m4094linearGradientmHitzGk((q[]) Arrays.copyOf(qVarArr, qVarArr.length), Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)), Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), i10);
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ Brush m4081horizontalGradient8A3gB4$default(Companion companion, q[] qVarArr, float f, float f8, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f8 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4092horizontalGradient8A3gB4(qVarArr, f, f8, i10);
        }

        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA$default, reason: not valid java name */
        public static /* synthetic */ Brush m4086sweepGradientUv8p0NA$default(Companion companion, List list, long j10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                j10 = Offset.Companion.m3903getUnspecifiedF1C5BW0();
            }
            return companion.m4097sweepGradientUv8p0NA((List<Color>) list, j10);
        }

        /* JADX INFO: renamed from: verticalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ Brush m4089verticalGradient8A3gB4$default(Companion companion, q[] qVarArr, float f, float f8, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                f = 0.0f;
            }
            if ((i11 & 4) != 0) {
                f8 = Float.POSITIVE_INFINITY;
            }
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4100verticalGradient8A3gB4(qVarArr, f, f8, i10);
        }

        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks$default, reason: not valid java name */
        public static /* synthetic */ Brush m4084radialGradientP_VxKs$default(Companion companion, List list, long j10, float f, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = Offset.Companion.m3903getUnspecifiedF1C5BW0();
            }
            long j11 = j10;
            if ((i11 & 4) != 0) {
                f = Float.POSITIVE_INFINITY;
            }
            float f8 = f;
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4095radialGradientP_VxKs((List<Color>) list, j11, f8, i10);
        }

        /* JADX INFO: renamed from: linearGradient-mHitzGk$default, reason: not valid java name */
        public static /* synthetic */ Brush m4082linearGradientmHitzGk$default(Companion companion, List list, long j10, long j11, int i10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                j10 = Offset.Companion.m3904getZeroF1C5BW0();
            }
            long j12 = j10;
            if ((i11 & 4) != 0) {
                j11 = Offset.Companion.m3902getInfiniteF1C5BW0();
            }
            long j13 = j11;
            if ((i11 & 8) != 0) {
                i10 = TileMode.Companion.m4521getClamp3opZhB0();
            }
            return companion.m4093linearGradientmHitzGk((List<Color>) list, j12, j13, i10);
        }

        @Stable
        /* JADX INFO: renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final Brush m4093linearGradientmHitzGk(List<Color> list, long j10, long j11, int i10) {
            return new LinearGradient(list, null, j10, j11, i10, null);
        }

        @Stable
        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final Brush m4095radialGradientP_VxKs(List<Color> list, long j10, float f, int i10) {
            return new RadialGradient(list, null, j10, f, i10, null);
        }

        @Stable
        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final Brush m4097sweepGradientUv8p0NA(List<Color> list, long j10) {
            return new SweepGradient(j10, list, null, null);
        }

        @Stable
        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m4091horizontalGradient8A3gB4(List<Color> list, float f, float f8, int i10) {
            return m4093linearGradientmHitzGk(list, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), i10);
        }

        @Stable
        /* JADX INFO: renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final Brush m4099verticalGradient8A3gB4(List<Color> list, float f, float f8, int i10) {
            return m4093linearGradientmHitzGk(list, Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)), Offset.m3880constructorimpl((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)), i10);
        }
    }

    public /* synthetic */ Brush(k kVar) {
        this();
    }

    /* JADX INFO: renamed from: applyTo-Pq9zytI, reason: not valid java name */
    public abstract void mo4078applyToPq9zytI(long j10, Paint paint, float f);

    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo4079getIntrinsicSizeNHjbRc() {
        return this.intrinsicSize;
    }

    private Brush() {
        this.intrinsicSize = Size.Companion.m3965getUnspecifiedNHjbRc();
    }
}
