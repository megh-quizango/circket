package com.instagram.common.viewpoint.core;

import androidx.media3.container.Mp4Box;
import androidx.media3.extractor.mp4.Sniffer;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets.dex
  assets/audience_network/classes2.dex
 */
/* JADX INFO: loaded from: assets.dex */
@MetaExoPlayerCustomization(type = {"INCREASE_VISIBILITY"}, value = "To support OculusMp4Extractor")
public abstract class JM {
    public static String[] A00 = {"FTgkNuEfB21sdffM4MB", "AHdMCcfHPrYhHZuJq7ar8kaDD0", "m1AQBHavwMcQPTMSh8yPHqRX8TIuxSKu", "w1PNvsr2QHXMQttzrVJcJFpvqWAZZ2ue", "3yahnNe", "CLySAaMkPHNUkUwJF2Q2hF0h64PJDpTx", "AMIcFao4vlNbyapwbaOz2OEX2RJAnqn2", "UMo3DITmDXTtEPejAH8oJ9deLVPgGECA"};
    public static final int[] A01 = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, Mp4Box.TYPE_avc1, Mp4Box.TYPE_hvc1, Mp4Box.TYPE_hev1, Mp4Box.TYPE_av01, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, Sniffer.BRAND_QUICKTIME, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean A00(int i10, boolean z10) {
        if ((i10 >>> 8) == 3368816) {
            return true;
        }
        if (A00[1].length() == 5) {
            throw new RuntimeException();
        }
        A00[1] = "W7vtI7n9AGcg3kiZwr1R4Wd";
        if (i10 == 1751476579 && z10) {
            return true;
        }
        int[] iArr = A01;
        if (A00[1].length() == 5) {
            throw new RuntimeException();
        }
        String[] strArr = A00;
        strArr[6] = "p6Add4WRgBlZ7U9sigG7YhPBNKEcLx90";
        strArr[7] = "5Tff00eh7q1qfGppTlmWVovL6e7TawLb";
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static boolean A01(InterfaceC2341ms interfaceC2341ms) throws IOException {
        return A03(interfaceC2341ms, true, false);
    }

    public static boolean A02(InterfaceC2341ms interfaceC2341ms, boolean z10) throws IOException {
        return A03(interfaceC2341ms, false, z10);
    }

    public static boolean A03(InterfaceC2341ms interfaceC2341ms, boolean z10, boolean z11) throws IOException {
        long jA8O = interfaceC2341ms.A8O();
        long inputLength = 4096;
        if (jA8O != -1 && jA8O <= 4096) {
            inputLength = jA8O;
        }
        int i10 = (int) inputLength;
        C07974v c07974v = new C07974v(64);
        int i11 = 0;
        boolean z12 = false;
        boolean z13 = false;
        while (i11 < i10) {
            int i12 = 8;
            c07974v.A0d(8);
            if (!interfaceC2341ms.AGu(c07974v.A0l(), 0, 8, true)) {
                break;
            }
            long jA0Q = c07974v.A0Q();
            int headerSize = c07974v.A0C();
            if (jA0Q == 1) {
                i12 = 16;
                interfaceC2341ms.AGt(c07974v.A0l(), 8, 8);
                c07974v.A0e(16);
                jA0Q = c07974v.A0P();
            } else if (jA0Q == 0) {
                long jA8O2 = interfaceC2341ms.A8O();
                if (jA8O2 != -1) {
                    jA0Q = (jA8O2 - interfaceC2341ms.A8i()) + ((long) 8);
                }
            }
            if (jA0Q < i12) {
                return false;
            }
            i11 += i12;
            if (headerSize == 1836019574) {
                int i13 = (int) jA0Q;
                String[] strArr = A00;
                if (strArr[2].charAt(21) == strArr[5].charAt(21)) {
                    throw new RuntimeException();
                }
                A00[1] = "1NOCBl6uYr6a5zcz7K9cJi9";
                i10 += i13;
                if (jA8O != -1 && i10 > jA8O) {
                    i10 = (int) jA8O;
                }
            } else {
                if (headerSize == 1836019558 || headerSize == 1836475768) {
                    z13 = true;
                    break;
                }
                if ((((long) i11) + jA0Q) - ((long) i12) >= i10) {
                    break;
                }
                int atomDataSize = (int) (jA0Q - ((long) i12));
                i11 += atomDataSize;
                if (headerSize == 1718909296) {
                    if (atomDataSize >= 8) {
                        c07974v.A0d(atomDataSize);
                        interfaceC2341ms.AGt(c07974v.A0l(), 0, atomDataSize);
                        int atomDataSize2 = atomDataSize / 4;
                        int brandsCount = 0;
                        while (true) {
                            if (brandsCount >= atomDataSize2) {
                                break;
                            }
                            if (brandsCount == 1) {
                                c07974v.A0g(4);
                            } else if (A00(c07974v.A0C(), z11)) {
                                z12 = true;
                                break;
                            }
                            brandsCount++;
                        }
                        if (!z12) {
                            return false;
                        }
                    } else {
                        return false;
                    }
                } else if (atomDataSize != 0) {
                    interfaceC2341ms.A47(atomDataSize);
                }
            }
        }
        return z12 && z10 == z13;
    }
}
