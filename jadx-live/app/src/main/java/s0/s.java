package s0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class s {
    public static final j0.i f = j0.i.a(j0.b.l, "com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat");
    public static final j0.i g = new j0.i("com.bumptech.glide.load.resource.bitmap.Downsampler.PreferredColorSpace", null, j0.i.e);
    public static final j0.i h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final j0.i f3162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set f3163j;
    public static final b4.c k;
    public static final Set l;
    public static final ArrayDeque m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0.d f3164a;
    public final DisplayMetrics b;
    public final m0.b c;
    public final List d;
    public final b0 e = b0.a();

    static {
        p pVar = q.f3161a;
        Boolean bool = Boolean.FALSE;
        h = j0.i.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize");
        f3162i = j0.i.a(bool, "com.bumptech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode");
        f3163j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));
        k = new b4.c(29);
        l = Collections.unmodifiableSet(EnumSet.of(ImageHeaderParser$ImageType.JPEG, ImageHeaderParser$ImageType.PNG_A, ImageHeaderParser$ImageType.PNG));
        char[] cArr = f1.q.f1996a;
        m = new ArrayDeque(0);
    }

    public s(List<j0.f> list, DisplayMetrics displayMetrics, m0.d dVar, m0.b bVar) {
        this.d = list;
        f1.h.c(displayMetrics, "Argument must not be null");
        this.b = displayMetrics;
        f1.h.c(dVar, "Argument must not be null");
        this.f3164a = dVar;
        f1.h.c(bVar, "Argument must not be null");
        this.c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        throw r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap c(l0.h r9, android.graphics.BitmapFactory.Options r10, s0.r r11, m0.d r12) {
        /*
            java.lang.String r0 = "Downsampler"
            boolean r1 = r10.inJustDecodeBounds
            if (r1 != 0) goto L20
            r11.e()
            int r1 = r9.f2498j
            switch(r1) {
                case 14: goto L20;
                case 15: goto Lf;
                default: goto Le;
            }
        Le:
            goto L20
        Lf:
            java.lang.Object r1 = r9.k
            com.bumptech.glide.load.data.o r1 = (com.bumptech.glide.load.data.o) r1
            s0.f0 r1 = r1.f1018j
            monitor-enter(r1)
            byte[] r2 = r1.f3149j     // Catch: java.lang.Throwable -> L1d
            int r2 = r2.length     // Catch: java.lang.Throwable -> L1d
            r1.l = r2     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r1)
            goto L20
        L1d:
            r9 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L1d
            throw r9
        L20:
            int r1 = r10.outWidth
            int r2 = r10.outHeight
            java.lang.String r3 = r10.outMimeType
            java.util.concurrent.locks.Lock r4 = s0.j0.b
            r4.lock()
            android.graphics.Bitmap r9 = r9.c(r10)     // Catch: java.lang.IllegalArgumentException -> L33 java.lang.Throwable -> L7a
            r4.unlock()
            return r9
        L33:
            r4 = move-exception
            java.io.IOException r5 = new java.io.IOException     // Catch: java.lang.Throwable -> L7a
            java.lang.String r6 = "Exception decoding bitmap, outWidth: "
            java.lang.String r7 = ", outHeight: "
            java.lang.String r8 = ", outMimeType: "
            java.lang.StringBuilder r1 = a5.a.o(r1, r2, r6, r7, r8)     // Catch: java.lang.Throwable -> L7a
            r1.append(r3)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = ", inBitmap: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L7a
            android.graphics.Bitmap r2 = r10.inBitmap     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = d(r2)     // Catch: java.lang.Throwable -> L7a
            r1.append(r2)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L7a
            r5.<init>(r1, r4)     // Catch: java.lang.Throwable -> L7a
            r1 = 3
            boolean r1 = android.util.Log.isLoggable(r0, r1)     // Catch: java.lang.Throwable -> L7a
            if (r1 == 0) goto L64
            java.lang.String r1 = "Failed to decode with inBitmap, trying again without Bitmap re-use"
            android.util.Log.d(r0, r1, r5)     // Catch: java.lang.Throwable -> L7a
        L64:
            android.graphics.Bitmap r0 = r10.inBitmap     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L79
            r12.b(r0)     // Catch: java.io.IOException -> L78 java.lang.Throwable -> L7a
            r0 = 0
            r10.inBitmap = r0     // Catch: java.io.IOException -> L78 java.lang.Throwable -> L7a
            android.graphics.Bitmap r9 = c(r9, r10, r11, r12)     // Catch: java.io.IOException -> L78 java.lang.Throwable -> L7a
            java.util.concurrent.locks.Lock r10 = s0.j0.b
            r10.unlock()
            return r9
        L78:
            throw r5     // Catch: java.lang.Throwable -> L7a
        L79:
            throw r5     // Catch: java.lang.Throwable -> L7a
        L7a:
            r9 = move-exception
            java.util.concurrent.locks.Lock r10 = s0.j0.b
            r10.unlock()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.s.c(l0.h, android.graphics.BitmapFactory$Options, s0.r, m0.d):android.graphics.Bitmap");
    }

    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig() + (" (" + bitmap.getAllocationByteCount() + ")");
    }

    public static void e(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = null;
            options.outColorSpace = null;
            options.outConfig = null;
        }
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public final f a(l0.h hVar, int i10, int i11, j0.j jVar, r rVar) {
        ArrayDeque arrayDeque;
        BitmapFactory.Options options;
        byte[] bArr = (byte[]) ((m0.k) this.c).c(byte[].class, 65536);
        synchronized (s.class) {
            arrayDeque = m;
            synchronized (arrayDeque) {
                options = (BitmapFactory.Options) arrayDeque.poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                e(options);
            }
        }
        options.inTempStorage = bArr;
        j0.b bVar = (j0.b) jVar.c(f);
        j0.k kVar = (j0.k) jVar.c(g);
        q qVar = (q) jVar.c(q.f);
        boolean zBooleanValue = ((Boolean) jVar.c(h)).booleanValue();
        j0.i iVar = f3162i;
        try {
            f fVarB = f.b(b(hVar, options, qVar, bVar, kVar, jVar.c(iVar) != null && ((Boolean) jVar.c(iVar)).booleanValue(), i10, i11, zBooleanValue, rVar), this.f3164a);
            e(options);
            synchronized (arrayDeque) {
                arrayDeque.offer(options);
            }
            ((m0.k) this.c).g(bArr);
            return fVarB;
        } catch (Throwable th) {
            e(options);
            ArrayDeque arrayDeque2 = m;
            synchronized (arrayDeque2) {
                arrayDeque2.offer(options);
                ((m0.k) this.c).g(bArr);
                throw th;
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0290 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03db A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x045e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0153 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0155  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Bitmap b(l0.h r43, android.graphics.BitmapFactory.Options r44, s0.q r45, j0.b r46, j0.k r47, boolean r48, int r49, int r50, boolean r51, s0.r r52) {
        /*
            Method dump skipped, instruction units count: 1560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s0.s.b(l0.h, android.graphics.BitmapFactory$Options, s0.q, j0.b, j0.k, boolean, int, int, boolean, s0.r):android.graphics.Bitmap");
    }
}
