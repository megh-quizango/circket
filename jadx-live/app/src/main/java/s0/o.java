package s0;

import android.util.Log;
import androidx.core.view.InputDeviceCompat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements j0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f3159a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final byte[] b = "MPF".getBytes(Charset.forName("UTF-8"));
    public static final int[] c = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int g(n nVar, m0.b bVar) {
        try {
            int iB = nVar.b();
            if ((iB & 65496) == 65496 || iB == 19789 || iB == 18761) {
                int iK = k(nVar, 225);
                if (iK != -1) {
                    m0.k kVar = (m0.k) bVar;
                    byte[] bArr = (byte[]) kVar.c(byte[].class, iK);
                    try {
                        return l(nVar, bArr, iK);
                    } finally {
                        kVar.g(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iB);
                return -1;
            }
        } catch (m unused) {
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType h(n nVar) {
        try {
            int iB = nVar.b();
            if (iB == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iF = (iB << 8) | nVar.f();
            if (iF == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iF2 = (iF << 8) | nVar.f();
            if (iF2 == -1991225785) {
                nVar.skip(21L);
                try {
                    return nVar.f() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (m unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iF2 == 1380533830) {
                nVar.skip(4L);
                if (((nVar.b() << 16) | nVar.b()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int iB2 = (nVar.b() << 16) | nVar.b();
                if ((iB2 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i10 = iB2 & 255;
                if (i10 == 88) {
                    nVar.skip(4L);
                    short sF = nVar.f();
                    return (sF & 2) != 0 ? ImageHeaderParser$ImageType.ANIMATED_WEBP : (sF & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                if (i10 != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                nVar.skip(4L);
                return (nVar.f() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((nVar.b() << 16) | nVar.b()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iB3 = (nVar.b() << 16) | nVar.b();
            if (iB3 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i11 = 0;
            boolean z10 = iB3 == 1635150182;
            nVar.skip(4L);
            int i12 = iF2 - 16;
            if (i12 % 4 == 0) {
                while (i11 < 5 && i12 > 0) {
                    int iB4 = (nVar.b() << 16) | nVar.b();
                    if (iB4 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (iB4 == 1635150182) {
                        z10 = true;
                    }
                    i11++;
                    i12 -= 4;
                }
            }
            return z10 ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (m unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static boolean i(n nVar, m0.b bVar) {
        boolean zJ;
        if (h(nVar) == ImageHeaderParser$ImageType.JPEG) {
            int iK = k(nVar, 226);
            while (iK > 0) {
                m0.k kVar = (m0.k) bVar;
                byte[] bArr = (byte[]) kVar.c(byte[].class, iK);
                try {
                    int iE = nVar.e(bArr, iK);
                    if (iE != iK) {
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Unable to read APP2 segment data, length: " + iK + ", actually read: " + iE);
                        }
                        zJ = false;
                    } else {
                        zJ = j(bArr, iK, b);
                    }
                    if (zJ) {
                        kVar.g(bArr);
                        return true;
                    }
                    kVar.g(bArr);
                    iK = k(nVar, 226);
                } catch (Throwable th) {
                    kVar.g(bArr);
                    throw th;
                }
            }
            if (Log.isLoggable("DfltImageHeaderParser", 2)) {
                Log.v("DfltImageHeaderParser", "hasMpf: Failed to parse APP2 segment length, or no APP2 segment with MPF metadata not found");
            }
        }
        return false;
    }

    public static boolean j(byte[] bArr, int i10, byte[] bArr2) {
        boolean z10 = (bArr == null || bArr2 == null || i10 <= bArr2.length) ? false : true;
        if (z10) {
            for (int i11 = 0; i11 < bArr2.length; i11++) {
                if (bArr[i11] != bArr2[i11]) {
                    return false;
                }
            }
        }
        return z10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int k(s0.n r9, int r10) {
        /*
        L0:
            short r0 = r9.f()
            r1 = 255(0xff, float:3.57E-43)
            r2 = 3
            r3 = -1
            java.lang.String r4 = "DfltImageHeaderParser"
            if (r0 == r1) goto L24
            boolean r9 = android.util.Log.isLoggable(r4, r2)
            if (r9 == 0) goto L79
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Unknown segmentId="
            r9.<init>(r10)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
            return r3
        L24:
            short r0 = r9.f()
            r1 = 218(0xda, float:3.05E-43)
            if (r0 != r1) goto L2d
            goto L79
        L2d:
            r1 = 217(0xd9, float:3.04E-43)
            if (r0 != r1) goto L4e
            boolean r9 = android.util.Log.isLoggable(r4, r2)
            if (r9 == 0) goto L79
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "Found MARKER_EOI in "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r10 = " segment"
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
            return r3
        L4e:
            int r1 = r9.b()
            int r1 = r1 + (-2)
            if (r0 == r10) goto L7a
            long r5 = (long) r1
            long r7 = r9.skip(r5)
            int r5 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r5 == 0) goto L0
            boolean r9 = android.util.Log.isLoggable(r4, r2)
            if (r9 == 0) goto L79
            java.lang.String r9 = ", wanted to skip: "
            java.lang.String r10 = ", but actually skipped: "
            java.lang.String r2 = "Unable to skip enough data, type: "
            java.lang.StringBuilder r9 = a5.a.o(r0, r1, r2, r9, r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            android.util.Log.d(r4, r9)
        L79:
            return r3
        L7a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.o.k(s0.n, int):int");
    }

    public static int l(n nVar, byte[] bArr, int i10) {
        ByteOrder byteOrder;
        int iE = nVar.e(bArr, i10);
        if (iE != i10) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i10 + ", actually read: " + iE);
                return -1;
            }
        } else if (j(bArr, i10, f3159a)) {
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i10);
            short s10 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
            if (s10 != 18761) {
                if (s10 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) s10));
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            int i11 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
            int i12 = i11 + 6;
            short s11 = byteBuffer.remaining() - i12 >= 2 ? byteBuffer.getShort(i12) : (short) -1;
            for (int i13 = 0; i13 < s11; i13++) {
                int i14 = (i13 * 12) + i11 + 8;
                short s12 = byteBuffer.remaining() - i14 >= 2 ? byteBuffer.getShort(i14) : (short) -1;
                if (s12 == 274) {
                    int i15 = i14 + 2;
                    short s13 = byteBuffer.remaining() - i15 >= 2 ? byteBuffer.getShort(i15) : (short) -1;
                    if (s13 >= 1 && s13 <= 12) {
                        int i16 = i14 + 4;
                        int i17 = byteBuffer.remaining() - i16 >= 4 ? byteBuffer.getInt(i16) : -1;
                        if (i17 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder sbO = a5.a.o(i13, s12, "Got tagIndex=", " tagType=", " formatCode=");
                                sbO.append((int) s13);
                                sbO.append(" componentCount=");
                                sbO.append(i17);
                                Log.d("DfltImageHeaderParser", sbO.toString());
                            }
                            int i18 = i17 + c[s13];
                            if (i18 <= 4) {
                                int i19 = i14 + 8;
                                if (i19 >= 0 && i19 <= byteBuffer.remaining()) {
                                    if (i18 >= 0 && i18 + i19 <= byteBuffer.remaining()) {
                                        if (byteBuffer.remaining() - i19 >= 2) {
                                            return byteBuffer.getShort(i19);
                                        }
                                        return -1;
                                    }
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) s12));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i19 + " tagType=" + ((int) s12));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) s13));
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) s13));
                    }
                }
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    @Override // j0.f
    public final int a(ByteBuffer byteBuffer, m0.b bVar) {
        l lVar = new l(byteBuffer);
        f1.h.c(bVar, "Argument must not be null");
        return g(lVar, bVar);
    }

    @Override // j0.f
    public final boolean b(ByteBuffer byteBuffer, m0.b bVar) {
        l lVar = new l(byteBuffer);
        f1.h.c(bVar, "Argument must not be null");
        return i(lVar, bVar);
    }

    @Override // j0.f
    public final ImageHeaderParser$ImageType c(ByteBuffer byteBuffer) {
        f1.h.c(byteBuffer, "Argument must not be null");
        return h(new l(byteBuffer));
    }

    @Override // j0.f
    public final boolean d(InputStream inputStream, m0.b bVar) {
        f1.h.c(inputStream, "Argument must not be null");
        o3.x xVar = new o3.x(inputStream, 5);
        f1.h.c(bVar, "Argument must not be null");
        return i(xVar, bVar);
    }

    @Override // j0.f
    public final int e(InputStream inputStream, m0.b bVar) {
        o3.x xVar = new o3.x(inputStream, 5);
        f1.h.c(bVar, "Argument must not be null");
        return g(xVar, bVar);
    }

    @Override // j0.f
    public final ImageHeaderParser$ImageType f(InputStream inputStream) {
        return h(new o3.x(inputStream, 5));
    }
}
