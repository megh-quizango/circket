package androidx.compose.ui.unit;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class TextUnit {
    public static final Companion Companion = new Companion(null);
    private static final TextUnitType[] TextUnitTypes;
    private static final long Unspecified;
    private final long packedValue;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        @Stable
        /* JADX INFO: renamed from: getUnspecified-XSAIIZE$annotations, reason: not valid java name */
        public static /* synthetic */ void m7043getUnspecifiedXSAIIZE$annotations() {
        }

        public final TextUnitType[] getTextUnitTypes$ui_unit() {
            return TextUnit.TextUnitTypes;
        }

        /* JADX INFO: renamed from: getUnspecified-XSAIIZE, reason: not valid java name */
        public final long m7044getUnspecifiedXSAIIZE() {
            return TextUnit.Unspecified;
        }

        private Companion() {
        }
    }

    static {
        TextUnitType.Companion companion = TextUnitType.Companion;
        TextUnitTypes = new TextUnitType[]{TextUnitType.m7058boximpl(companion.m7067getUnspecifiedUIouoOA()), TextUnitType.m7058boximpl(companion.m7066getSpUIouoOA()), TextUnitType.m7058boximpl(companion.m7065getEmUIouoOA())};
        Unspecified = TextUnitKt.pack(0L, Float.NaN);
    }

    private /* synthetic */ TextUnit(long j10) {
        this.packedValue = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ TextUnit m7023boximpl(long j10) {
        return new TextUnit(j10);
    }

    /* JADX INFO: renamed from: compareTo--R2X_6o, reason: not valid java name */
    public static final int m7024compareToR2X_6o(long j10, long j11) {
        TextUnitKt.m7047checkArithmeticNB67dxo(j10, j11);
        return Float.compare(m7033getValueimpl(j10), m7033getValueimpl(j11));
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m7025constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m7027divkPz2Gy4(long j10, float f) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), m7033getValueimpl(j10) / f);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m7029equalsimpl(long j10, Object obj) {
        return (obj instanceof TextUnit) && j10 == ((TextUnit) obj).m7042unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m7030equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getRawType$annotations() {
    }

    /* JADX INFO: renamed from: getRawType-impl, reason: not valid java name */
    public static final long m7031getRawTypeimpl(long j10) {
        return j10 & 1095216660480L;
    }

    /* JADX INFO: renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m7032getTypeUIouoOA(long j10) {
        return TextUnitTypes[(int) (m7031getRawTypeimpl(j10) >>> 32)].m7064unboximpl();
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m7033getValueimpl(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m7034hashCodeimpl(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m7035isEmimpl(long j10) {
        return m7031getRawTypeimpl(j10) == 8589934592L;
    }

    /* JADX INFO: renamed from: isSp-impl, reason: not valid java name */
    public static final boolean m7036isSpimpl(long j10) {
        return m7031getRawTypeimpl(j10) == 4294967296L;
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m7038timeskPz2Gy4(long j10, float f) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), m7033getValueimpl(j10) * f);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m7040toStringimpl(long j10) {
        long jM7032getTypeUIouoOA = m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7067getUnspecifiedUIouoOA())) {
            return "Unspecified";
        }
        if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
            return m7033getValueimpl(j10) + ".sp";
        }
        if (!TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
            return "Invalid";
        }
        return m7033getValueimpl(j10) + ".em";
    }

    /* JADX INFO: renamed from: unaryMinus-XSAIIZE, reason: not valid java name */
    public static final long m7041unaryMinusXSAIIZE(long j10) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), -m7033getValueimpl(j10));
    }

    public boolean equals(Object obj) {
        return m7029equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m7034hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m7040toStringimpl(this.packedValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m7042unboximpl() {
        return this.packedValue;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m7026divkPz2Gy4(long j10, double d) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), (float) (((double) m7033getValueimpl(j10)) / d));
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m7037timeskPz2Gy4(long j10, double d) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), (float) (((double) m7033getValueimpl(j10)) * d));
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m7028divkPz2Gy4(long j10, int i10) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), m7033getValueimpl(j10) / i10);
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m7039timeskPz2Gy4(long j10, int i10) {
        TextUnitKt.m7046checkArithmeticR2X_6o(j10);
        return TextUnitKt.pack(m7031getRawTypeimpl(j10), m7033getValueimpl(j10) * i10);
    }
}
