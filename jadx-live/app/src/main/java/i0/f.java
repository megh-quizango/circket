package i0;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import m0.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class f implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2309a;
    public final int[] b;
    public final a c;
    public ByteBuffer d;
    public byte[] e;
    public short[] f;
    public byte[] g;
    public byte[] h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f2310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f2311j;
    public int k;
    public d l;
    public Bitmap m;
    public final boolean n;
    public int o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f2314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bitmap.Config f2315t;

    public f(@NonNull a aVar, d dVar, ByteBuffer byteBuffer) {
        this(aVar, dVar, byteBuffer, 1);
    }

    public final Bitmap a() {
        Boolean bool = this.f2314s;
        Bitmap bitmapA = ((w0.b) this.c).f3939a.a(this.f2313r, this.f2312q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f2315t);
        bitmapA.setHasAlpha(true);
        return bitmapA;
    }

    public final synchronized Bitmap b() {
        try {
            if (this.l.c <= 0 || this.k < 0) {
                if (Log.isLoggable("f", 3)) {
                    Log.d("f", "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.k);
                }
                this.o = 1;
            }
            int i10 = this.o;
            if (i10 != 1 && i10 != 2) {
                this.o = 0;
                if (this.e == null) {
                    m0.b bVar = ((w0.b) this.c).b;
                    this.e = bVar == null ? new byte[255] : (byte[]) ((k) bVar).c(byte[].class, 255);
                }
                c cVar = (c) this.l.e.get(this.k);
                int i11 = this.k - 1;
                c cVar2 = i11 >= 0 ? (c) this.l.e.get(i11) : null;
                int[] iArr = cVar.k;
                if (iArr == null) {
                    iArr = this.l.f2305a;
                }
                this.f2309a = iArr;
                if (iArr == null) {
                    if (Log.isLoggable("f", 3)) {
                        Log.d("f", "No valid color table found for frame #" + this.k);
                    }
                    this.o = 1;
                    return null;
                }
                if (cVar.f) {
                    System.arraycopy(iArr, 0, this.b, 0, iArr.length);
                    int[] iArr2 = this.b;
                    this.f2309a = iArr2;
                    iArr2[cVar.h] = 0;
                    if (cVar.g == 2 && this.k == 0) {
                        this.f2314s = Boolean.TRUE;
                    }
                }
                return d(cVar, cVar2);
            }
            if (Log.isLoggable("f", 3)) {
                Log.d("f", "Unable to decode frame, status=" + this.o);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void c(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f2315t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01df A[PHI: r5
  0x01df: PHI (r5v44 int) = (r5v38 int), (r5v46 int), (r5v46 int) binds: [B:93:0x01cb, B:95:0x01d6, B:96:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v31, types: [short] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap d(i0.c r36, i0.c r37) {
        /*
            Method dump skipped, instruction units count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.f.d(i0.c, i0.c):android.graphics.Bitmap");
    }

    public f(@NonNull a aVar, d dVar, ByteBuffer byteBuffer, int i10) {
        this(aVar);
        synchronized (this) {
            try {
                if (i10 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
                }
                int iHighestOneBit = Integer.highestOneBit(i10);
                int i11 = 0;
                this.o = 0;
                this.l = dVar;
                this.k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.d.order(ByteOrder.LITTLE_ENDIAN);
                this.n = false;
                ArrayList arrayList = dVar.e;
                int size = arrayList.size();
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i11);
                    i11++;
                    if (((c) obj).g == 3) {
                        this.n = true;
                        break;
                    }
                }
                this.p = iHighestOneBit;
                int i12 = dVar.f;
                this.f2313r = i12 / iHighestOneBit;
                int i13 = dVar.g;
                this.f2312q = i13 / iHighestOneBit;
                int i14 = i12 * i13;
                m0.b bVar = ((w0.b) this.c).b;
                this.f2310i = bVar == null ? new byte[i14] : (byte[]) ((k) bVar).c(byte[].class, i14);
                a aVar2 = this.c;
                int i15 = this.f2313r * this.f2312q;
                m0.b bVar2 = ((w0.b) aVar2).b;
                this.f2311j = bVar2 == null ? new int[i15] : (int[]) ((k) bVar2).c(int[].class, i15);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public f(@NonNull a aVar) {
        this.b = new int[256];
        this.f2315t = Bitmap.Config.ARGB_8888;
        this.c = aVar;
        this.l = new d();
    }
}
