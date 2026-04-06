package w0;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import ea.f0;
import java.nio.ByteBuffer;
import java.util.List;
import s0.m0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class a implements j0.l {
    public static final m0 f = new m0(7);
    public static final n0.e g = new n0.e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3938a;
    public final List b;
    public final n0.e c;
    public final m0 d;
    public final b e;

    public a(Context context) {
        this(context, com.bumptech.glide.c.a(context).l.a().e(), com.bumptech.glide.c.a(context).f995j, com.bumptech.glide.c.a(context).m);
    }

    public static int d(i0.d dVar, int i10, int i11) {
        int iMin = Math.min(dVar.g / i11, dVar.f / i10);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            StringBuilder sbO = a5.a.o(iMax, i10, "Downsampling GIF, sampleSize: ", ", target dimens: [", "x");
            sbO.append(i11);
            sbO.append("], actual dimens: [");
            sbO.append(dVar.f);
            sbO.append("x");
            sbO.append(dVar.g);
            sbO.append("]");
            Log.v("BufferGifDecoder", sbO.toString());
        }
        return iMax;
    }

    @Override // j0.l
    public final boolean a(Object obj, j0.j jVar) {
        return !((Boolean) jVar.c(k.b)).booleanValue() && f0.C(this.b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:25:0x0059
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1182)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // j0.l
    public final l0.i0 b(java.lang.Object r8, int r9, int r10, j0.j r11) {
        /*
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            n0.e r8 = r7.c
            monitor-enter(r8)
            java.util.ArrayDeque r0 = r8.f2657a     // Catch: java.lang.Throwable -> L54
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L54
            i0.e r0 = (i0.e) r0     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L15
            i0.e r0 = new i0.e     // Catch: java.lang.Throwable -> L17
            r0.<init>()     // Catch: java.lang.Throwable -> L17
        L15:
            r5 = r0
            goto L1b
        L17:
            r0 = move-exception
            r9 = r0
            r1 = r7
            goto L57
        L1b:
            r0 = 0
            r5.b = r0     // Catch: java.lang.Throwable -> L54
            byte[] r0 = r5.f2308a     // Catch: java.lang.Throwable -> L54
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L54
            i0.d r0 = new i0.d     // Catch: java.lang.Throwable -> L54
            r0.<init>()     // Catch: java.lang.Throwable -> L54
            r5.c = r0     // Catch: java.lang.Throwable -> L54
            r5.d = r1     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L54
            r5.b = r0     // Catch: java.lang.Throwable -> L54
            r0.position(r1)     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r0 = r5.b     // Catch: java.lang.Throwable -> L54
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L54
            r0.order(r1)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            w0.e r8 = r1.c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
            n0.e r9 = r1.c
            r9.a(r5)
            return r8
        L4c:
            r0 = move-exception
            r8 = r0
            n0.e r9 = r1.c
            r9.a(r5)
            throw r8
        L54:
            r0 = move-exception
            r1 = r7
        L56:
            r9 = r0
        L57:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L59
            throw r9
        L59:
            r0 = move-exception
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.a.b(java.lang.Object, int, int, j0.j):l0.i0");
    }

    public final e c(ByteBuffer byteBuffer, int i10, int i11, i0.e eVar, j0.j jVar) {
        StringBuilder sb;
        int i12 = f1.k.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            i0.d dVarB = eVar.b();
            if (dVarB.c > 0 && dVarB.b == 0) {
                Bitmap.Config config = jVar.c(k.f3949a) == j0.b.k ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(dVarB, i10, i11);
                m0 m0Var = this.d;
                b bVar = this.e;
                m0Var.getClass();
                i0.f fVar = new i0.f(bVar, dVarB, byteBuffer, iD);
                fVar.c(config);
                fVar.k = (fVar.k + 1) % fVar.l.c;
                Bitmap bitmapB = fVar.b();
                if (bitmapB == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        sb = new StringBuilder("Decoded GIF from stream in ");
                        sb.append(f1.k.a(jElapsedRealtimeNanos));
                        Log.v("BufferGifDecoder", sb.toString());
                        return null;
                    }
                    return null;
                }
                e eVar2 = new e(new c(this.f3938a, fVar, r0.d.b, i10, i11, bitmapB));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f1.k.a(jElapsedRealtimeNanos));
                }
                return eVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                sb = new StringBuilder("Decoded GIF from stream in ");
                sb.append(f1.k.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sb.toString());
                return null;
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + f1.k.a(jElapsedRealtimeNanos));
            }
            throw th;
        }
    }

    public a(Context context, List<j0.f> list, m0.d dVar, m0.b bVar) {
        this.f3938a = context.getApplicationContext();
        this.b = list;
        this.d = f;
        this.e = new b(dVar, bVar);
        this.c = g;
    }
}
