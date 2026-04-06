package okhttp3.internal.idn;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import ba.a0;
import ba.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.s;
import okio.Buffer;
import okio.ByteString;
import y9.d;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class Punycode {
    private static final int BASE = 36;
    private static final int DAMP = 700;
    private static final int INITIAL_BIAS = 72;
    private static final int INITIAL_N = 128;
    private static final int SKEW = 38;
    private static final int TMAX = 26;
    private static final int TMIN = 1;
    public static final Punycode INSTANCE = new Punycode();
    private static final String PREFIX_STRING = "xn--";
    private static final ByteString PREFIX = ByteString.Companion.encodeUtf8("xn--");

    private Punycode() {
    }

    private final int adapt(int i10, int i11, boolean z10) {
        int i12 = z10 ? i10 / 700 : i10 / 2;
        int i13 = (i12 / i11) + i12;
        int i14 = 0;
        while (i13 > 455) {
            i13 /= 35;
            i14 += 36;
        }
        return ((i13 * 36) / (i13 + 38)) + i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [char] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [int] */
    private final List<Integer> codePoints(String str, int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        while (i10 < i11) {
            int iCharAt = str.charAt(i10);
            if (55296 <= iCharAt && iCharAt < 57344) {
                int i12 = i10 + 1;
                char cCharAt = i12 < i11 ? str.charAt(i12) : (char) 0;
                if (Character.isLowSurrogate(iCharAt) || !Character.isLowSurrogate(cCharAt)) {
                    iCharAt = 63;
                } else {
                    iCharAt = 65536 + (((iCharAt & AnalyticsListener.EVENT_DRM_KEYS_LOADED) << 10) | (cCharAt & 1023));
                    i10 = i12;
                }
            }
            arrayList.add(Integer.valueOf(iCharAt));
            i10++;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean decodeLabel(String str, int i10, int i11, Buffer buffer) {
        int i12;
        int i13;
        int i14 = 1;
        if (!y.n(str, i10, true, PREFIX_STRING, 0, 4)) {
            buffer.writeUtf8(str, i10, i11);
            return true;
        }
        int i15 = i10 + 4;
        ArrayList arrayList = new ArrayList();
        int iE = a0.E(str, '-', i11, 4);
        char c = '0';
        char c10 = '[';
        char c11 = '{';
        if (iE >= i15) {
            while (i15 < iE) {
                int i16 = i15 + 1;
                char cCharAt = str.charAt(i15);
                if (('a' > cCharAt || cCharAt >= '{') && (('A' > cCharAt || cCharAt >= '[') && (('0' > cCharAt || cCharAt >= ':') && cCharAt != '-'))) {
                    return false;
                }
                arrayList.add(Integer.valueOf(cCharAt));
                i15 = i16;
            }
            i15++;
        }
        int i17 = 128;
        int iAdapt = INITIAL_BIAS;
        int i18 = 0;
        loop1: while (i15 < i11) {
            int i19 = i14;
            d dVarG = h.g(h.h(36, Integer.MAX_VALUE), 36);
            int i20 = dVarG.f4030j;
            int i21 = dVarG.k;
            int i22 = dVarG.l;
            if ((i22 > 0 && i20 <= i21) || (i22 < 0 && i21 <= i20)) {
                i12 = i18;
                int i23 = i19;
                while (i15 != i11) {
                    int i24 = i15 + 1;
                    char cCharAt2 = str.charAt(i15);
                    if ('a' <= cCharAt2 && cCharAt2 < c11) {
                        i13 = cCharAt2 - 'a';
                    } else if ('A' <= cCharAt2 && cCharAt2 < c10) {
                        i13 = cCharAt2 - 'A';
                    } else {
                        if (c > cCharAt2 || cCharAt2 >= ':') {
                            break loop1;
                        }
                        i13 = cCharAt2 - 22;
                    }
                    int i25 = i23;
                    int i26 = i13 * i25;
                    int i27 = i12;
                    if (i27 > Integer.MAX_VALUE - i26) {
                        break loop1;
                    }
                    i12 = i27 + i26;
                    int i28 = i20 <= iAdapt ? i19 : i20 >= iAdapt + 26 ? 26 : i20 - iAdapt;
                    if (i13 >= i28) {
                        int i29 = 36 - i28;
                        if (i25 > Integer.MAX_VALUE / i29) {
                            break loop1;
                        }
                        i23 = i25 * i29;
                        if (i20 != i21) {
                            i20 += i22;
                            i15 = i24;
                            c = '0';
                            c10 = '[';
                            c11 = '{';
                        }
                    }
                    i15 = i24;
                }
                return false;
            }
            i12 = i18;
            iAdapt = adapt(i12 - i18, arrayList.size() + 1, i18 == 0 ? i19 : false);
            int size = i12 / (arrayList.size() + 1);
            if (i17 > Integer.MAX_VALUE - size) {
                return false;
            }
            i17 += size;
            int size2 = i12 % (arrayList.size() + 1);
            if (i17 > 1114111) {
                return false;
            }
            arrayList.add(size2, Integer.valueOf(i17));
            i18 = size2 + 1;
            i14 = i19;
            c = '0';
            c10 = '[';
            c11 = '{';
        }
        boolean z10 = i14;
        int size3 = arrayList.size();
        int i30 = 0;
        while (i30 < size3) {
            Object obj = arrayList.get(i30);
            i30++;
            buffer.writeUtf8CodePoint(((Number) obj).intValue());
        }
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean encodeLabel(String str, int i10, int i11, Buffer buffer) {
        int i12;
        int i13;
        int i14;
        int i15 = 1;
        if (!requiresEncode(str, i10, i11)) {
            buffer.writeUtf8(str, i10, i11);
            return true;
        }
        buffer.write(PREFIX);
        List<Integer> listCodePoints = codePoints(str, i10, i11);
        Iterator<Integer> it = listCodePoints.iterator();
        int i16 = 0;
        while (true) {
            i12 = 128;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = it.next().intValue();
            if (iIntValue < 128) {
                buffer.writeByte(iIntValue);
                i16++;
            }
        }
        if (i16 > 0) {
            buffer.writeByte(45);
        }
        int iAdapt = INITIAL_BIAS;
        int i17 = 0;
        int i18 = i16;
        while (i18 < listCodePoints.size()) {
            Iterator<T> it2 = listCodePoints.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it2.next();
            if (it2.hasNext()) {
                int iIntValue2 = ((Number) next).intValue();
                if (iIntValue2 < i12) {
                    iIntValue2 = Integer.MAX_VALUE;
                }
                do {
                    Object next2 = it2.next();
                    int iIntValue3 = ((Number) next2).intValue();
                    if (iIntValue3 < i12) {
                        iIntValue3 = Integer.MAX_VALUE;
                    }
                    if (iIntValue2 > iIntValue3) {
                        next = next2;
                        iIntValue2 = iIntValue3;
                    }
                } while (it2.hasNext());
            }
            int iIntValue4 = ((Number) next).intValue();
            int i19 = (i18 + 1) * (iIntValue4 - i12);
            if (i17 <= Integer.MAX_VALUE - i19) {
                int i20 = i17 + i19;
                Iterator<Integer> it3 = listCodePoints.iterator();
                while (it3.hasNext()) {
                    int iIntValue5 = it3.next().intValue();
                    if (iIntValue5 < iIntValue4) {
                        if (i20 != Integer.MAX_VALUE) {
                            i20++;
                        }
                    } else if (iIntValue5 == iIntValue4) {
                        d dVarG = h.g(h.h(36, Integer.MAX_VALUE), 36);
                        int i21 = dVarG.f4030j;
                        int i22 = dVarG.k;
                        int i23 = dVarG.l;
                        if ((i23 > 0 && i21 <= i22) || (i23 < 0 && i22 <= i21)) {
                            i14 = i20;
                            while (true) {
                                if (i21 <= iAdapt) {
                                    i13 = i15;
                                } else {
                                    i13 = i15;
                                    i15 = i21 >= iAdapt + 26 ? 26 : i21 - iAdapt;
                                }
                                if (i14 < i15) {
                                    break;
                                }
                                int i24 = i14 - i15;
                                int i25 = 36 - i15;
                                buffer.writeByte(getPunycodeDigit((i24 % i25) + i15));
                                i14 = i24 / i25;
                                if (i21 == i22) {
                                    break;
                                }
                                i21 += i23;
                                i15 = i13;
                            }
                        } else {
                            i13 = i15;
                            i14 = i20;
                        }
                        buffer.writeByte(getPunycodeDigit(i14));
                        int i26 = i18 + 1;
                        iAdapt = adapt(i20, i26, i18 == i16 ? i13 : false);
                        i18 = i26;
                        i20 = 0;
                        i15 = i13;
                    }
                }
                i17 = i20 + 1;
                i12 = iIntValue4 + 1;
            }
            return false;
        }
        return i15;
    }

    private final int getPunycodeDigit(int i10) {
        if (i10 < 26) {
            return i10 + 97;
        }
        if (i10 < 36) {
            return i10 + 22;
        }
        throw new IllegalStateException(("unexpected digit: " + i10).toString());
    }

    private final boolean requiresEncode(String str, int i10, int i11) {
        while (i10 < i11) {
            if (str.charAt(i10) >= 128) {
                return true;
            }
            i10++;
        }
        return false;
    }

    public final String decode(String string) {
        int iZ;
        s.g(string, "string");
        int length = string.length();
        Buffer buffer = new Buffer();
        for (int i10 = 0; i10 < length; i10 = iZ + 1) {
            iZ = a0.z(string, '.', i10, 4);
            if (iZ == -1) {
                iZ = length;
            }
            if (!decodeLabel(string, i10, iZ, buffer)) {
                return null;
            }
            if (iZ >= length) {
                break;
            }
            buffer.writeByte(46);
        }
        return buffer.readUtf8();
    }

    public final String encode(String string) {
        int iZ;
        s.g(string, "string");
        int length = string.length();
        Buffer buffer = new Buffer();
        for (int i10 = 0; i10 < length; i10 = iZ + 1) {
            iZ = a0.z(string, '.', i10, 4);
            if (iZ == -1) {
                iZ = length;
            }
            if (!encodeLabel(string, i10, iZ, buffer)) {
                return null;
            }
            if (iZ >= length) {
                break;
            }
            buffer.writeByte(46);
        }
        return buffer.readUtf8();
    }

    public final ByteString getPREFIX() {
        return PREFIX;
    }

    public final String getPREFIX_STRING() {
        return PREFIX_STRING;
    }
}
