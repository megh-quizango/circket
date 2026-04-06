package okhttp3.internal;

import ba.a0;
import ba.o;
import ba.y;
import e9.t;
import java.io.EOFException;
import kotlin.jvm.internal.s;
import okhttp3.internal.idn.IdnaMappingTableInstanceKt;
import okhttp3.internal.idn.Punycode;
import okio.Buffer;
import y9.f;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class _HostnamesCommonKt {
    private static final o VERIFY_AS_IP_ADDRESS = new o("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static final boolean canParseAsIpAddress(String str) {
        s.g(str, "<this>");
        return VERIFY_AS_IP_ADDRESS.c(str);
    }

    public static final byte[] canonicalizeInetAddress(byte[] address) {
        s.g(address, "address");
        if (!isMappedIpv4Address(address)) {
            return address;
        }
        f indices = h.h(12, 16);
        s.g(indices, "indices");
        return indices.isEmpty() ? new byte[0] : t.p(address, indices.f4030j, indices.k + 1);
    }

    public static final boolean containsInvalidHostnameAsciiCodes(String str) {
        s.g(str, "<this>");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (s.i(cCharAt, 31) <= 0 || s.i(cCharAt, 127) >= 0 || a0.z(" #%/:?@[\\]", cCharAt, 0, 6) != -1) {
                return true;
            }
        }
        return false;
    }

    public static final boolean containsInvalidLabelLengths(String str) {
        s.g(str, "<this>");
        int length = str.length();
        if (1 <= length && length < 254) {
            int i10 = 0;
            while (true) {
                int iZ = a0.z(str, '.', i10, 4);
                int length2 = iZ == -1 ? str.length() - i10 : iZ - i10;
                if (1 > length2 || length2 >= 64) {
                    break;
                }
                if (iZ == -1 || iZ == str.length() - 1) {
                    break;
                }
                i10 = iZ + 1;
            }
            return false;
        }
        return true;
    }

    public static final boolean decodeIpv4Suffix(String input, int i10, int i11, byte[] address, int i12) {
        s.g(input, "input");
        s.g(address, "address");
        int i13 = i12;
        while (i10 < i11) {
            if (i13 == address.length) {
                return false;
            }
            if (i13 != i12) {
                if (input.charAt(i10) != '.') {
                    return false;
                }
                i10++;
            }
            int i14 = i10;
            int i15 = 0;
            while (i14 < i11) {
                char cCharAt = input.charAt(i14);
                if (s.i(cCharAt, 48) < 0 || s.i(cCharAt, 57) > 0) {
                    break;
                }
                if ((i15 == 0 && i10 != i14) || (i15 = ((i15 * 10) + cCharAt) - 48) > 255) {
                    return false;
                }
                i14++;
            }
            if (i14 - i10 == 0) {
                return false;
            }
            address[i13] = (byte) i15;
            i13++;
            i10 = i14;
        }
        return i13 == i12 + 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
    
        if (r4 == 16) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        if (r5 != (-1)) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0081, code lost:
    
        e9.t.e(16 - (r4 - r5), r5, r4, r1, r1);
        java.util.Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return null;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final byte[] decodeIpv6(java.lang.String r10, int r11, int r12) {
        /*
            java.lang.String r0 = "input"
            kotlin.jvm.internal.s.g(r10, r0)
            r0 = 16
            byte[] r1 = new byte[r0]
            r2 = 0
            r3 = -1
            r4 = r2
            r5 = r3
            r6 = r5
        Le:
            if (r11 >= r12) goto L7b
            if (r4 != r0) goto L14
            goto L7f
        L14:
            int r7 = r11 + 2
            if (r7 > r12) goto L2c
            java.lang.String r8 = "::"
            boolean r8 = ba.y.r(r10, r8, r11, r2)
            if (r8 == 0) goto L2c
            if (r5 == r3) goto L24
            goto L7f
        L24:
            int r4 = r4 + 2
            r5 = r4
            if (r7 != r12) goto L2a
            goto L7b
        L2a:
            r6 = r7
            goto L4e
        L2c:
            if (r4 == 0) goto L38
            java.lang.String r7 = ":"
            boolean r7 = ba.y.r(r10, r7, r11, r2)
            if (r7 == 0) goto L3a
            int r11 = r11 + 1
        L38:
            r6 = r11
            goto L4e
        L3a:
            java.lang.String r7 = "."
            boolean r11 = ba.y.r(r10, r7, r11, r2)
            if (r11 == 0) goto L7f
            int r11 = r4 + (-2)
            boolean r10 = decodeIpv4Suffix(r10, r6, r12, r1, r11)
            if (r10 != 0) goto L4b
            goto L7f
        L4b:
            int r4 = r4 + 2
            goto L7b
        L4e:
            r7 = r2
            r11 = r6
        L50:
            if (r11 >= r12) goto L62
            char r8 = r10.charAt(r11)
            int r8 = okhttp3.internal._UtilCommonKt.parseHexDigit(r8)
            if (r8 == r3) goto L62
            int r7 = r7 << 4
            int r7 = r7 + r8
            int r11 = r11 + 1
            goto L50
        L62:
            int r8 = r11 - r6
            if (r8 == 0) goto L7f
            r9 = 4
            if (r8 <= r9) goto L6a
            goto L7f
        L6a:
            int r8 = r4 + 1
            int r9 = r7 >>> 8
            r9 = r9 & 255(0xff, float:3.57E-43)
            byte r9 = (byte) r9
            r1[r4] = r9
            int r4 = r4 + 2
            r7 = r7 & 255(0xff, float:3.57E-43)
            byte r7 = (byte) r7
            r1[r8] = r7
            goto Le
        L7b:
            if (r4 == r0) goto L8d
            if (r5 != r3) goto L81
        L7f:
            r10 = 0
            return r10
        L81:
            int r10 = r4 - r5
            int r10 = 16 - r10
            e9.t.e(r10, r5, r4, r1, r1)
            int r0 = r0 - r4
            int r0 = r0 + r5
            java.util.Arrays.fill(r1, r5, r0, r2)
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal._HostnamesCommonKt.decodeIpv6(java.lang.String, int, int):byte[]");
    }

    public static final String idnToAscii(String host) throws EOFException {
        s.g(host, "host");
        Buffer bufferWriteUtf8 = new Buffer().writeUtf8(host);
        Buffer buffer = new Buffer();
        while (!bufferWriteUtf8.exhausted()) {
            if (!IdnaMappingTableInstanceKt.getIDNA_MAPPING_TABLE().map(bufferWriteUtf8.readUtf8CodePoint(), buffer)) {
                return null;
            }
        }
        bufferWriteUtf8.writeUtf8(_NormalizeJvmKt.normalizeNfc(buffer.readUtf8()));
        Punycode punycode = Punycode.INSTANCE;
        String strDecode = punycode.decode(bufferWriteUtf8.readUtf8());
        if (strDecode != null && strDecode.equals(_NormalizeJvmKt.normalizeNfc(strDecode))) {
            return punycode.encode(strDecode);
        }
        return null;
    }

    public static final String inet4AddressToAscii(byte[] address) {
        s.g(address, "address");
        if (address.length == 4) {
            return new Buffer().writeDecimalLong(_UtilCommonKt.and(address[0], 255)).writeByte(46).writeDecimalLong(_UtilCommonKt.and(address[1], 255)).writeByte(46).writeDecimalLong(_UtilCommonKt.and(address[2], 255)).writeByte(46).writeDecimalLong(_UtilCommonKt.and(address[3], 255)).readUtf8();
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static final String inet6AddressToAscii(byte[] address) {
        s.g(address, "address");
        int i10 = -1;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < address.length) {
            int i14 = i12;
            while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                i14 += 2;
            }
            int i15 = i14 - i12;
            if (i15 > i13 && i15 >= 4) {
                i10 = i12;
                i13 = i15;
            }
            i12 = i14 + 2;
        }
        Buffer buffer = new Buffer();
        while (i11 < address.length) {
            if (i11 == i10) {
                buffer.writeByte(58);
                i11 += i13;
                if (i11 == 16) {
                    buffer.writeByte(58);
                }
            } else {
                if (i11 > 0) {
                    buffer.writeByte(58);
                }
                buffer.writeHexadecimalUnsignedLong((_UtilCommonKt.and(address[i11], 255) << 8) | _UtilCommonKt.and(address[i11 + 1], 255));
                i11 += 2;
            }
        }
        return buffer.readUtf8();
    }

    private static final boolean isMappedIpv4Address(byte[] bArr) {
        if (bArr.length != 16) {
            return false;
        }
        for (int i10 = 0; i10 < 10; i10++) {
            if (bArr[i10] != 0) {
                return false;
            }
        }
        return bArr[10] == -1 && bArr[11] == -1;
    }

    public static final String toCanonicalHost(String str) {
        s.g(str, "<this>");
        if (a0.t(str, ":", false)) {
            byte[] bArrDecodeIpv6 = (y.s(str, "[", false) && y.k(str, "]", false)) ? decodeIpv6(str, 1, str.length() - 1) : decodeIpv6(str, 0, str.length());
            if (bArrDecodeIpv6 != null) {
                byte[] bArrCanonicalizeInetAddress = canonicalizeInetAddress(bArrDecodeIpv6);
                if (bArrCanonicalizeInetAddress.length == 16) {
                    return inet6AddressToAscii(bArrCanonicalizeInetAddress);
                }
                if (bArrCanonicalizeInetAddress.length == 4) {
                    return inet4AddressToAscii(bArrCanonicalizeInetAddress);
                }
                throw new AssertionError(androidx.compose.ui.graphics.vector.a.h('\'', "Invalid IPv6 address: '", str));
            }
        } else {
            String strIdnToAscii = idnToAscii(str);
            if (strIdnToAscii != null && strIdnToAscii.length() != 0 && !containsInvalidHostnameAsciiCodes(strIdnToAscii) && !containsInvalidLabelLengths(strIdnToAscii)) {
                return strIdnToAscii;
            }
        }
        return null;
    }
}
