package ca;

import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.upstream.CmcdData;
import ba.a0;
import ea.f0;
import kotlin.jvm.internal.s;
import okhttp3.internal.http2.Http2Connection;
import y9.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Comparable {
    public static final a k = new a(null);
    public static final long l;
    public static final long m;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f974j;

    static {
        int i10 = c.f975a;
        l = f0.p(4611686018427387903L);
        m = f0.p(-4611686018427387903L);
    }

    public static final long a(long j10, long j11) {
        long j12 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
        long j13 = j11 / j12;
        long j14 = j10 + j13;
        if (-4611686018426L > j14 || j14 >= 4611686018427L) {
            return f0.p(h.d(j14, -4611686018427387903L, 4611686018427387903L));
        }
        return f0.r((j14 * j12) + (j11 - (j13 * j12)));
    }

    public static final void b(StringBuilder sb, int i10, int i11, int i12, String str, boolean z10) {
        sb.append(i10);
        if (i11 != 0) {
            sb.append('.');
            String strF = a0.F(i12, String.valueOf(i11));
            int i13 = -1;
            int length = strF.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strF.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb.append((CharSequence) strF, 0, ((i13 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strF, 0, i15);
            }
        }
        sb.append(str);
    }

    public static int c(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return s.j(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return j10 < 0 ? -i10 : i10;
    }

    public static final int d(long j10) {
        if (e(j10)) {
            return 0;
        }
        return (int) ((((int) j10) & 1) == 1 ? ((j10 >> 1) % ((long) 1000)) * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE) : (j10 >> 1) % ((long) Http2Connection.DEGRADED_PONG_TIMEOUT_NS));
    }

    public static final boolean e(long j10) {
        return j10 == l || j10 == m;
    }

    public static final long f(long j10, long j11) {
        if (e(j10)) {
            if (!e(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (e(j11)) {
            return j11;
        }
        int i10 = ((int) j10) & 1;
        if (i10 != (((int) j11) & 1)) {
            return i10 == 1 ? a(j10 >> 1, j11 >> 1) : a(j11 >> 1, j10 >> 1);
        }
        long j12 = (j10 >> 1) + (j11 >> 1);
        return i10 == 0 ? (-4611686018426999999L > j12 || j12 >= 4611686018427000000L) ? f0.p(j12 / ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE)) : f0.r(j12) : f0.q(j12);
    }

    public static final long g(long j10, d unit) {
        s.g(unit, "unit");
        if (j10 == l) {
            return Long.MAX_VALUE;
        }
        if (j10 == m) {
            return Long.MIN_VALUE;
        }
        long j11 = j10 >> 1;
        d sourceUnit = (((int) j10) & 1) == 0 ? d.k : d.l;
        s.g(sourceUnit, "sourceUnit");
        return unit.f977j.convert(j11, sourceUnit.f977j);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.f974j, ((b) obj).f974j);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f974j == ((b) obj).f974j;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f974j);
    }

    public final String toString() {
        long j10;
        int iG;
        long j11 = this.f974j;
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == l) {
            return "Infinity";
        }
        if (j11 == m) {
            return "-Infinity";
        }
        int i10 = 0;
        boolean z10 = j11 < 0;
        StringBuilder sb = new StringBuilder();
        if (z10) {
            sb.append('-');
        }
        if (j11 < 0) {
            j11 = ((long) (((int) j11) & 1)) + ((-(j11 >> 1)) << 1);
            int i11 = c.f975a;
        }
        long jG = g(j11, d.p);
        int iG2 = e(j11) ? 0 : (int) (g(j11, d.o) % ((long) 24));
        if (e(j11)) {
            j10 = 0;
            iG = 0;
        } else {
            j10 = 0;
            iG = (int) (g(j11, d.n) % ((long) 60));
        }
        int iG3 = e(j11) ? 0 : (int) (g(j11, d.m) % ((long) 60));
        int iD = d(j11);
        boolean z11 = jG != j10;
        boolean z12 = iG2 != 0;
        boolean z13 = iG != 0;
        boolean z14 = (iG3 == 0 && iD == 0) ? false : true;
        if (z11) {
            sb.append(jG);
            sb.append('d');
            i10 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb.append(' ');
            }
            sb.append(iG2);
            sb.append('h');
            i10 = i12;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb.append(' ');
            }
            sb.append(iG);
            sb.append('m');
            i10 = i13;
        }
        if (z14) {
            int i14 = i10 + 1;
            if (i10 > 0) {
                sb.append(' ');
            }
            if (iG3 != 0 || z11 || z12 || z13) {
                b(sb, iG3, iD, 9, CmcdData.STREAMING_FORMAT_SS, false);
            } else if (iD >= 1000000) {
                b(sb, iD / PlaybackException.CUSTOM_ERROR_CODE_BASE, iD % PlaybackException.CUSTOM_ERROR_CODE_BASE, 6, "ms", false);
            } else if (iD >= 1000) {
                b(sb, iD / 1000, iD % 1000, 3, "us", false);
            } else {
                sb.append(iD);
                sb.append("ns");
            }
            i10 = i14;
        }
        if (z10 && i10 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
