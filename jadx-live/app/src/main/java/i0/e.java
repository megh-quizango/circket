package i0;

import android.util.Log;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    public ByteBuffer b;
    public d c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2308a = new byte[256];
    public int d = 0;

    public final boolean a() {
        return this.c.b != 0;
    }

    public final d b() {
        byte[] bArr;
        if (this.b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.c;
        }
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb.append((char) c());
        }
        if (sb.toString().startsWith("GIF")) {
            this.c.f = this.b.getShort();
            this.c.g = this.b.getShort();
            int iC = c();
            d dVar = this.c;
            dVar.h = (iC & 128) != 0;
            dVar.f2306i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.c.f2307j = c();
            d dVar2 = this.c;
            c();
            dVar2.getClass();
            if (this.c.h && !a()) {
                d dVar3 = this.c;
                dVar3.f2305a = e(dVar3.f2306i);
                d dVar4 = this.c;
                dVar4.k = dVar4.f2305a[dVar4.f2307j];
            }
        } else {
            this.c.b = 1;
        }
        if (!a()) {
            boolean z10 = false;
            while (!z10 && !a() && this.c.c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.c.d = new c();
                        c();
                        int iC4 = c();
                        c cVar = this.c.d;
                        int i11 = (iC4 & 28) >> 2;
                        cVar.g = i11;
                        if (i11 == 0) {
                            cVar.g = 1;
                        }
                        cVar.f = (iC4 & 1) != 0;
                        short s10 = this.b.getShort();
                        if (s10 < 2) {
                            s10 = 10;
                        }
                        c cVar2 = this.c.d;
                        cVar2.f2303i = s10 * 10;
                        cVar2.h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb2 = new StringBuilder();
                        int i12 = 0;
                        while (true) {
                            bArr = this.f2308a;
                            if (i12 >= 11) {
                                break;
                            }
                            sb2.append((char) bArr[i12]);
                            i12++;
                        }
                        if (sb2.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b = bArr[1];
                                    byte b5 = bArr[2];
                                    this.c.getClass();
                                }
                                if (this.d > 0) {
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    d dVar5 = this.c;
                    if (dVar5.d == null) {
                        dVar5.d = new c();
                    }
                    dVar5.d.f2302a = this.b.getShort();
                    this.c.d.b = this.b.getShort();
                    this.c.d.c = this.b.getShort();
                    this.c.d.d = this.b.getShort();
                    int iC5 = c();
                    boolean z11 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    c cVar3 = this.c.d;
                    cVar3.e = (iC5 & 64) != 0;
                    if (z11) {
                        cVar3.k = e(iPow);
                    } else {
                        cVar3.k = null;
                    }
                    this.c.d.f2304j = this.b.position();
                    c();
                    f();
                    if (!a()) {
                        d dVar6 = this.c;
                        dVar6.c++;
                        dVar6.e.add(dVar6.d);
                    }
                } else if (iC2 != 59) {
                    this.c.b = 1;
                } else {
                    z10 = true;
                }
            }
            d dVar7 = this.c;
            if (dVar7.c < 0) {
                dVar7.b = 1;
            }
        }
        return this.c;
    }

    public final int c() {
        try {
            return this.b.get() & 255;
        } catch (Exception unused) {
            this.c.b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.d = iC;
        if (iC <= 0) {
            return;
        }
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                i11 = this.d;
                if (i10 >= i11) {
                    return;
                }
                i11 -= i10;
                this.b.get(this.f2308a, i10, i11);
                i10 += i11;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    StringBuilder sbO = a5.a.o(i10, i11, "Error Reading Block n: ", " count: ", " blockSize: ");
                    sbO.append(this.d);
                    Log.d("GifHeaderParser", sbO.toString(), e);
                }
                this.c.b = 1;
                return;
            }
        }
    }

    public final int[] e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | ViewCompat.MEASURED_STATE_MASK | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.c.b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.b.position(Math.min(this.b.position() + iC, this.b.limit()));
        } while (iC > 0);
    }
}
