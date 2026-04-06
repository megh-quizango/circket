package androidx.compose.ui.graphics;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import ba.o;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class Float16 implements Comparable<Float16> {
    public static final int MaxExponent = 15;
    public static final int MinExponent = -14;
    public static final int Size = 16;
    private final short halfValue;
    public static final Companion Companion = new Companion(null);
    private static final short Epsilon = m4241constructorimpl((short) 5120);
    private static final short LowestValue = m4241constructorimpl((short) -1025);
    private static final short MaxValue = m4241constructorimpl((short) 31743);
    private static final short MinNormal = m4241constructorimpl(SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL);
    private static final short MinValue = m4241constructorimpl((short) 1);
    private static final short NaN = m4241constructorimpl((short) 32256);
    private static final short NegativeInfinity = m4241constructorimpl((short) -1024);
    private static final short NegativeZero = m4241constructorimpl(Short.MIN_VALUE);
    private static final short PositiveInfinity = m4241constructorimpl((short) 31744);
    private static final short PositiveZero = m4241constructorimpl((short) 0);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getEpsilon-slo4al4, reason: not valid java name */
        public final short m4268getEpsilonslo4al4() {
            return Float16.Epsilon;
        }

        /* JADX INFO: renamed from: getLowestValue-slo4al4, reason: not valid java name */
        public final short m4269getLowestValueslo4al4() {
            return Float16.LowestValue;
        }

        /* JADX INFO: renamed from: getMaxValue-slo4al4, reason: not valid java name */
        public final short m4270getMaxValueslo4al4() {
            return Float16.MaxValue;
        }

        /* JADX INFO: renamed from: getMinNormal-slo4al4, reason: not valid java name */
        public final short m4271getMinNormalslo4al4() {
            return Float16.MinNormal;
        }

        /* JADX INFO: renamed from: getMinValue-slo4al4, reason: not valid java name */
        public final short m4272getMinValueslo4al4() {
            return Float16.MinValue;
        }

        /* JADX INFO: renamed from: getNaN-slo4al4, reason: not valid java name */
        public final short m4273getNaNslo4al4() {
            return Float16.NaN;
        }

        /* JADX INFO: renamed from: getNegativeInfinity-slo4al4, reason: not valid java name */
        public final short m4274getNegativeInfinityslo4al4() {
            return Float16.NegativeInfinity;
        }

        /* JADX INFO: renamed from: getNegativeZero-slo4al4, reason: not valid java name */
        public final short m4275getNegativeZeroslo4al4() {
            return Float16.NegativeZero;
        }

        /* JADX INFO: renamed from: getPositiveInfinity-slo4al4, reason: not valid java name */
        public final short m4276getPositiveInfinityslo4al4() {
            return Float16.PositiveInfinity;
        }

        /* JADX INFO: renamed from: getPositiveZero-slo4al4, reason: not valid java name */
        public final short m4277getPositiveZeroslo4al4() {
            return Float16.PositiveZero;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Float16(short s10) {
        this.halfValue = s10;
    }

    /* JADX INFO: renamed from: absoluteValue-slo4al4, reason: not valid java name */
    public static final short m4235absoluteValueslo4al4(short s10) {
        return m4241constructorimpl((short) (s10 & Short.MAX_VALUE));
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Float16 m4236boximpl(short s10) {
        return new Float16(s10);
    }

    /* JADX INFO: renamed from: ceil-slo4al4, reason: not valid java name */
    public static final short m4237ceilslo4al4(short s10) {
        int i10 = 65535 & s10;
        int i11 = s10 & Short.MAX_VALUE;
        if (i11 < 15360) {
            i10 = ((-((~(i10 >> 15)) & (i11 == 0 ? 0 : 1))) & 15360) | (s10 & Short.MIN_VALUE);
        } else if (i11 < 25600) {
            int i12 = (1 << (25 - (i11 >> 10))) - 1;
            i10 = (i10 + (((i10 >> 15) - 1) & i12)) & (~i12);
        }
        return m4241constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m4241constructorimpl(short s10) {
        return s10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4242equalsimpl(short s10, Object obj) {
        return (obj instanceof Float16) && s10 == ((Float16) obj).m4267unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4243equalsimpl0(short s10, short s11) {
        return s10 == s11;
    }

    /* JADX INFO: renamed from: floor-slo4al4, reason: not valid java name */
    public static final short m4244floorslo4al4(short s10) {
        int i10 = s10 & 65535;
        int i11 = s10 & Short.MAX_VALUE;
        if (i11 < 15360) {
            i10 = (s10 & Short.MIN_VALUE) | ((i10 <= 32768 ? 0 : 65535) & 15360);
        } else if (i11 < 25600) {
            int i12 = (1 << (25 - (i11 >> 10))) - 1;
            i10 = (i10 + ((-(i10 >> 15)) & i12)) & (~i12);
        }
        return m4241constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: getExponent-impl, reason: not valid java name */
    public static final int m4245getExponentimpl(short s10) {
        return ((s10 >>> 10) & 31) - 15;
    }

    /* JADX INFO: renamed from: getSign-slo4al4, reason: not valid java name */
    public static final short m4246getSignslo4al4(short s10) {
        int i10 = s10 & Short.MAX_VALUE;
        if (!((i10 > 31744) | (i10 == 0))) {
            i10 = (s10 & Short.MIN_VALUE) | 15360;
        }
        return m4241constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: getSignificand-impl, reason: not valid java name */
    public static final int m4247getSignificandimpl(short s10) {
        return s10 & 1023;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4248hashCodeimpl(short s10) {
        return Short.hashCode(s10);
    }

    /* JADX INFO: renamed from: isFinite-impl, reason: not valid java name */
    public static final boolean m4249isFiniteimpl(short s10) {
        return (s10 & Short.MAX_VALUE) != 31744;
    }

    /* JADX INFO: renamed from: isInfinite-impl, reason: not valid java name */
    public static final boolean m4250isInfiniteimpl(short s10) {
        return (s10 & Short.MAX_VALUE) == 31744;
    }

    /* JADX INFO: renamed from: isNaN-impl, reason: not valid java name */
    public static final boolean m4251isNaNimpl(short s10) {
        return (s10 & Short.MAX_VALUE) > 31744;
    }

    /* JADX INFO: renamed from: isNormalized-impl, reason: not valid java name */
    public static final boolean m4252isNormalizedimpl(short s10) {
        int i10 = s10 & 31744;
        return (i10 != 0) & (i10 != 31744);
    }

    /* JADX INFO: renamed from: round-slo4al4, reason: not valid java name */
    public static final short m4253roundslo4al4(short s10) {
        int i10 = s10 & 65535;
        int i11 = s10 & Short.MAX_VALUE;
        if (i11 < 15360) {
            i10 = (s10 & Short.MIN_VALUE) | ((i11 < 14336 ? 0 : 65535) & 15360);
        } else if (i11 < 25600) {
            int i12 = i11 >> 10;
            i10 = (i10 + (1 << (24 - i12))) & (~((1 << (25 - i12)) - 1));
        }
        return m4241constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: toBits-impl, reason: not valid java name */
    public static final int m4254toBitsimpl(short s10) {
        if (m4251isNaNimpl(s10)) {
            return 32256;
        }
        return s10 & 65535;
    }

    /* JADX INFO: renamed from: toByte-impl, reason: not valid java name */
    public static final byte m4255toByteimpl(short s10) {
        return (byte) m4257toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toDouble-impl, reason: not valid java name */
    public static final double m4256toDoubleimpl(short s10) {
        return m4257toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toFloat-impl, reason: not valid java name */
    public static final float m4257toFloatimpl(short s10) {
        int i10;
        int i11;
        int i12;
        int i13 = Short.MIN_VALUE & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 != 0) {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        } else {
            if (i15 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - Float16Kt.Fp32DenormalFloat;
                return i13 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    /* JADX INFO: renamed from: toHexString-impl, reason: not valid java name */
    public static final String m4258toHexStringimpl(short s10) {
        StringBuilder sb = new StringBuilder();
        int i10 = 65535 & s10;
        int i11 = i10 >>> 15;
        int i12 = (i10 >>> 10) & 31;
        int i13 = s10 & 1023;
        if (i12 != 31) {
            if (i11 == 1) {
                sb.append('-');
            }
            if (i12 != 0) {
                sb.append("0x1.");
                ba.a.a(16);
                String string = Integer.toString(i13, 16);
                s.f(string, "toString(...)");
                String strReplaceFirst = new o("0{2,}$").f916j.matcher(string).replaceFirst("");
                s.f(strReplaceFirst, "replaceFirst(...)");
                sb.append(strReplaceFirst);
                sb.append('p');
                sb.append(String.valueOf(i12 - 15));
            } else if (i13 == 0) {
                sb.append("0x0.0p0");
            } else {
                sb.append("0x0.");
                ba.a.a(16);
                String string2 = Integer.toString(i13, 16);
                s.f(string2, "toString(...)");
                String strReplaceFirst2 = new o("0{2,}$").f916j.matcher(string2).replaceFirst("");
                s.f(strReplaceFirst2, "replaceFirst(...)");
                sb.append(strReplaceFirst2);
                sb.append("p-14");
            }
        } else if (i13 == 0) {
            if (i11 != 0) {
                sb.append('-');
            }
            sb.append("Infinity");
        } else {
            sb.append("NaN");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: toInt-impl, reason: not valid java name */
    public static final int m4259toIntimpl(short s10) {
        return (int) m4257toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toLong-impl, reason: not valid java name */
    public static final long m4260toLongimpl(short s10) {
        return (long) m4257toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toRawBits-impl, reason: not valid java name */
    public static final int m4261toRawBitsimpl(short s10) {
        return s10 & 65535;
    }

    /* JADX INFO: renamed from: toShort-impl, reason: not valid java name */
    public static final short m4262toShortimpl(short s10) {
        return (short) m4257toFloatimpl(s10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4263toStringimpl(short s10) {
        return String.valueOf(m4257toFloatimpl(s10));
    }

    /* JADX INFO: renamed from: trunc-slo4al4, reason: not valid java name */
    public static final short m4264truncslo4al4(short s10) {
        int i10 = 65535 & s10;
        int i11 = s10 & Short.MAX_VALUE;
        if (i11 < 15360) {
            i10 = Short.MIN_VALUE & s10;
        } else if (i11 < 25600) {
            i10 &= ~((1 << (25 - (i11 >> 10))) - 1);
        }
        return m4241constructorimpl((short) i10);
    }

    /* JADX INFO: renamed from: withSign-qCeQghg, reason: not valid java name */
    public static final short m4265withSignqCeQghg(short s10, short s11) {
        return m4241constructorimpl((short) ((s10 & Short.MAX_VALUE) | (s11 & Short.MIN_VALUE)));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Float16 float16) {
        return m4266compareTo41bOqos(float16.m4267unboximpl());
    }

    /* JADX INFO: renamed from: compareTo-41bOqos, reason: not valid java name */
    public int m4266compareTo41bOqos(short s10) {
        return m4238compareTo41bOqos(this.halfValue, s10);
    }

    public boolean equals(Object obj) {
        return m4242equalsimpl(this.halfValue, obj);
    }

    public final short getHalfValue() {
        return this.halfValue;
    }

    public int hashCode() {
        return m4248hashCodeimpl(this.halfValue);
    }

    public String toString() {
        return m4263toStringimpl(this.halfValue);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short m4267unboximpl() {
        return this.halfValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: compareTo-41bOqos, reason: not valid java name */
    public static int m4238compareTo41bOqos(short s10, short s11) {
        if (m4251isNaNimpl(s10)) {
            return !m4251isNaNimpl(s11) ? 1 : 0;
        }
        if (m4251isNaNimpl(s11)) {
            return -1;
        }
        return s.i((s10 & Short.MIN_VALUE) != 0 ? 32768 - (s10 & 65535) : s10 & 65535, (s11 & Short.MIN_VALUE) != 0 ? 32768 - (s11 & 65535) : s11 & 65535);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m4239constructorimpl(double d) {
        return m4240constructorimpl((float) d);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short m4240constructorimpl(float f) {
        int i10;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f);
        int i11 = iFloatToRawIntBits >>> 31;
        int i12 = (iFloatToRawIntBits >>> 23) & 255;
        int i13 = 8388607 & iFloatToRawIntBits;
        int i14 = 31;
        int i15 = 0;
        if (i12 != 255) {
            int i16 = i12 - 112;
            if (i16 >= 31) {
                i14 = 49;
            } else if (i16 > 0) {
                i15 = i13 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i10 = (((i16 << 10) | i15) + 1) | (i11 << 15);
                    return m4241constructorimpl((short) i10);
                }
                i14 = i16;
            } else if (i16 >= -10) {
                int i17 = (8388608 | i13) >> (1 - i16);
                if ((i17 & 4096) != 0) {
                    i17 += 8192;
                }
                i14 = 0;
                i15 = i17 >> 13;
            } else {
                i14 = 0;
            }
        } else if (i13 != 0) {
            i15 = 512;
        }
        i10 = (i11 << 15) | (i14 << 10) | i15;
        return m4241constructorimpl((short) i10);
    }
}
