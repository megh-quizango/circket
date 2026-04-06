package p9;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import androidx.collection.SieveCacheKt;
import androidx.compose.foundation.b;
import androidx.core.graphics.PathParser;
import com.bumptech.glide.d;
import d9.g;
import ea.f0;
import g8.j;
import g8.p;
import g8.r;
import g8.w;
import g8.y;
import java.io.Closeable;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import k8.n;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import m8.i;
import s8.j7;
import sa.e;
import sa.f;
import ta.d1;
import ua.m;
import ua.t;
import va.q;
import va.x;
import x8.c;
import x8.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final CharSequence A(CharSequence charSequence, int i10) {
        s.g(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                String str = i11 <= 0 ? "" : ".....";
                String str2 = i12 >= charSequence.length() ? "" : ".....";
                StringBuilder sbY = b.y(str);
                if (i11 < 0) {
                    i11 = 0;
                }
                int length = charSequence.length();
                if (i12 > length) {
                    i12 = length;
                }
                sbY.append(charSequence.subSequence(i11, i12).toString());
                sbY.append(str2);
                return sbY.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static void B(r rVar, AtomicInteger atomicInteger, c cVar) {
        if (atomicInteger.getAndIncrement() == 0) {
            cVar.getClass();
            Throwable thB = h.b(cVar);
            if (thB != null) {
                rVar.onError(thB);
            } else {
                rVar.onComplete();
            }
        }
    }

    public static void C(r rVar, Throwable th, AtomicInteger atomicInteger, c cVar) {
        cVar.getClass();
        if (!h.a(cVar, th)) {
            d.d0(th);
        } else if (atomicInteger.getAndIncrement() == 0) {
            rVar.onError(h.b(cVar));
        }
    }

    public static void D(r rVar, Object obj, AtomicInteger atomicInteger, c cVar) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            rVar.onNext(obj);
            if (atomicInteger.decrementAndGet() != 0) {
                cVar.getClass();
                Throwable thB = h.b(cVar);
                if (thB != null) {
                    rVar.onError(thB);
                } else {
                    rVar.onComplete();
                }
            }
        }
    }

    public static void E(AtomicLong atomicLong, long j10) {
        long j11;
        long j12;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return;
            }
            j12 = j11 - j10;
            if (j12 < 0) {
                d.d0(new IllegalStateException(b.q(j12, "More produced than requested: ")));
                j12 = 0;
            }
        } while (!atomicLong.compareAndSet(j11, j12));
    }

    public static final Object F(ua.b bVar, String discriminator, t tVar, pa.a aVar) {
        s.g(bVar, "<this>");
        s.g(discriminator, "discriminator");
        return new x(bVar, tVar, discriminator, aVar.getDescriptor()).decodeSerializableValue(aVar);
    }

    public static int G(Context context, int i10, int i11) {
        TypedValue typedValueA = x2.c.a(context, i10);
        return (typedValueA == null || typedValueA.type != 16) ? i11 : typedValueA.data;
    }

    public static TimeInterpolator H(Context context, int i10, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!z(strValueOf, "cubic-bezier") && !z(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (!z(strValueOf, "cubic-bezier")) {
            if (z(strValueOf, "path")) {
                return new PathInterpolator(PathParser.createPathFromPathData(strValueOf.substring(5, strValueOf.length() - 1)));
            }
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
        if (strArrSplit.length == 4) {
            return new PathInterpolator(u(strArrSplit, 0), u(strArrSplit, 1), u(strArrSplit, 2), u(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static int I(long j10) {
        if (j10 > SieveCacheKt.NodeLinkMask) {
            return Integer.MAX_VALUE;
        }
        if (j10 < SieveCacheKt.NodeMetaAndPreviousMask) {
            return Integer.MIN_VALUE;
        }
        return (int) j10;
    }

    public static long J(long j10, long j11) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j11) + Long.numberOfLeadingZeros(j11) + Long.numberOfLeadingZeros(~j10) + Long.numberOfLeadingZeros(j10);
        if (iNumberOfLeadingZeros > 65) {
            return j10 * j11;
        }
        long j12 = ((j10 ^ j11) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j11 == Long.MIN_VALUE) & (j10 < 0)))) {
            long j13 = j10 * j11;
            if (j10 == 0 || j13 / j10 == j11) {
                return j13;
            }
        }
        return j12;
    }

    public static final void K(va.a aVar, Number number) {
        s.g(aVar, "<this>");
        va.a.n(aVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
        throw null;
    }

    public static int[] L(Collection collection) {
        if (collection instanceof t3.b) {
            t3.b bVar = (t3.b) collection;
            return Arrays.copyOfRange(bVar.f3659j, bVar.k, bVar.l);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = array[i10];
            obj.getClass();
            iArr[i10] = ((Number) obj).intValue();
        }
        return iArr;
    }

    public static boolean M(Object obj, n nVar, g8.c cVar) {
        g8.d dVar;
        l8.d dVar2 = l8.d.f2561j;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            if (objCall != null) {
                Object objApply = nVar.apply(objCall);
                i.b(objApply, "The mapper returned a null CompletableSource");
                dVar = (g8.d) objApply;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                ((g8.b) dVar).b(cVar);
                return true;
            }
            cVar.onSubscribe(dVar2);
            cVar.onComplete();
            return true;
        } catch (Throwable th) {
            f0.b0(th);
            cVar.onSubscribe(dVar2);
            cVar.onError(th);
            return true;
        }
    }

    public static boolean N(Object obj, n nVar, r rVar) {
        j jVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            if (objCall != null) {
                Object objApply = nVar.apply(objCall);
                i.b(objApply, "The mapper returned a null MaybeSource");
                jVar = (j) objApply;
            } else {
                jVar = null;
            }
            if (jVar == null) {
                l8.d.a(rVar);
                return true;
            }
            ((g8.h) jVar).b(new q8.a(rVar, 0));
            return true;
        } catch (Throwable th) {
            f0.b0(th);
            l8.d.c(th, rVar);
            return true;
        }
    }

    public static boolean O(Object obj, n nVar, r rVar) {
        y yVar;
        if (!(obj instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) obj).call();
            if (objCall != null) {
                Object objApply = nVar.apply(objCall);
                i.b(objApply, "The mapper returned a null SingleSource");
                yVar = (y) objApply;
            } else {
                yVar = null;
            }
            if (yVar == null) {
                l8.d.a(rVar);
                return true;
            }
            ((w) yVar).b(new q8.a(rVar, 1));
            return true;
        } catch (Throwable th) {
            f0.b0(th);
            l8.d.c(th, rVar);
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Integer P(java.lang.String r19) {
        /*
            r0 = r19
            r0.getClass()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L10
        Lb:
            r0 = 0
            r16 = 0
            goto L86
        L10:
            r1 = 0
            char r3 = r0.charAt(r1)
            r4 = 45
            if (r3 != r4) goto L1a
            r1 = 1
        L1a:
            int r3 = r0.length()
            if (r1 != r3) goto L21
            goto Lb
        L21:
            int r3 = r1 + 1
            char r4 = r0.charAt(r1)
            r5 = -1
            r6 = 128(0x80, float:1.794E-43)
            if (r4 >= r6) goto L31
            byte[] r7 = t3.c.f3660a
            r4 = r7[r4]
            goto L34
        L31:
            byte[] r4 = t3.c.f3660a
            r4 = r5
        L34:
            if (r4 < 0) goto L60
            r7 = 10
            if (r4 < r7) goto L3b
            goto L60
        L3b:
            int r4 = -r4
            long r8 = (long) r4
            long r10 = (long) r7
            r12 = -9223372036854775808
            long r14 = r12 / r10
        L42:
            int r4 = r0.length()
            if (r3 >= r4) goto L73
            int r4 = r3 + 1
            char r3 = r0.charAt(r3)
            if (r3 >= r6) goto L55
            byte[] r16 = t3.c.f3660a
            r3 = r16[r3]
            goto L58
        L55:
            byte[] r3 = t3.c.f3660a
            r3 = r5
        L58:
            if (r3 < 0) goto L60
            if (r3 >= r7) goto L60
            int r16 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r16 >= 0) goto L63
        L60:
            r16 = 0
            goto L6d
        L63:
            long r8 = r8 * r10
            r16 = 0
            long r2 = (long) r3
            long r17 = r2 + r12
            int r17 = (r8 > r17 ? 1 : (r8 == r17 ? 0 : -1))
            if (r17 >= 0) goto L70
        L6d:
            r0 = r16
            goto L86
        L70:
            long r8 = r8 - r2
            r3 = r4
            goto L42
        L73:
            r16 = 0
            if (r1 == 0) goto L7c
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            goto L86
        L7c:
            int r0 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r0 != 0) goto L81
            goto L6d
        L81:
            long r0 = -r8
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L86:
            if (r0 == 0) goto L9f
            long r1 = r0.longValue()
            int r3 = r0.intValue()
            long r3 = (long) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 == 0) goto L96
            goto L9f
        L96:
            int r0 = r0.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L9f:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: p9.a.P(java.lang.String):java.lang.Integer");
    }

    public static boolean Q(p pVar, r rVar, n nVar) {
        if (!(pVar instanceof Callable)) {
            return false;
        }
        try {
            Object objCall = ((Callable) pVar).call();
            if (objCall == null) {
                l8.d.a(rVar);
                return true;
            }
            try {
                Object objApply = nVar.apply(objCall);
                i.b(objApply, "The mapper returned a null ObservableSource");
                p pVar2 = (p) objApply;
                if (!(pVar2 instanceof Callable)) {
                    pVar2.subscribe(rVar);
                    return true;
                }
                try {
                    Object objCall2 = ((Callable) pVar2).call();
                    if (objCall2 == null) {
                        l8.d.a(rVar);
                        return true;
                    }
                    j7 j7Var = new j7(rVar, objCall2);
                    rVar.onSubscribe(j7Var);
                    j7Var.run();
                    return true;
                } catch (Throwable th) {
                    f0.b0(th);
                    l8.d.c(th, rVar);
                    return true;
                }
            } catch (Throwable th2) {
                f0.b0(th2);
                l8.d.c(th2, rVar);
                return true;
            }
        } catch (Throwable th3) {
            f0.b0(th3);
            l8.d.c(th3, rVar);
            return true;
        }
    }

    public static final va.n a(Number number, String key, String output) {
        s.g(key, "key");
        s.g(output, "output");
        return d(-1, "Unexpected special floating-point value " + number + " with key " + key + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) A(output, -1)));
    }

    public static final q b(String output, Number number) {
        s.g(output, "output");
        return new q("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) A(output, -1)));
    }

    public static final q c(ra.p pVar) {
        return new q("Value of type '" + pVar.h() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + pVar.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final va.n d(int i10, String message) {
        s.g(message, "message");
        if (i10 >= 0) {
            message = "Unexpected JSON token at offset " + i10 + ": " + message;
        }
        return new va.n(message);
    }

    public static final va.n e(String message, CharSequence input, int i10) {
        s.g(message, "message");
        s.g(input, "input");
        return d(i10, message + "\nJSON input: " + ((Object) A(input, i10)));
    }

    public static final void f(f fVar) {
        s.g(fVar, "<this>");
        if ((fVar instanceof m ? (m) fVar : null) != null) {
            return;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + m0.a(fVar.getClass()));
    }

    public static void g(AtomicLong atomicLong, long j10) {
        long j11;
        long j12;
        do {
            j11 = atomicLong.get();
            if (j11 == Long.MAX_VALUE) {
                return;
            } else {
                j12 = j11 + j10;
            }
        } while (!atomicLong.compareAndSet(j11, j12 >= 0 ? j12 : Long.MAX_VALUE));
    }

    public static final ua.h h(e eVar) {
        s.g(eVar, "<this>");
        ua.h hVar = eVar instanceof ua.h ? (ua.h) eVar : null;
        if (hVar != null) {
            return hVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + m0.a(eVar.getClass()));
    }

    public static List i(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new t3.b(iArr, 0, iArr.length);
    }

    public static void j(float f, float[] fArr) {
        if (f <= 0.5f) {
            fArr[0] = 1.0f - (f * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f * 2.0f) - 1.0f;
        }
    }

    public static long k(long j10, long j11) {
        long j12 = j10 + j11;
        if (((j10 ^ j11) < 0) || ((j10 ^ j12) >= 0)) {
            return j12;
        }
        throw new ArithmeticException(androidx.compose.ui.graphics.vector.a.i(j11, ")", b.x(j10, "overflow: checkedAdd(", ", ")));
    }

    public static byte l(long j10) {
        d.p((j10 >> 8) == 0, "out of range: %s", j10);
        return (byte) j10;
    }

    public static int m(long j10) {
        int i10 = (int) j10;
        d.p(((long) i10) == j10, "Out of range: %s", j10);
        return i10;
    }

    public static final void n(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                g.a(th, th2);
            }
        }
    }

    public static final void o(AutoCloseable autoCloseable, Throwable th) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable != null) {
            if (th != null) {
                try {
                    androidx.compose.ui.graphics.vector.a.x(autoCloseable);
                    return;
                } catch (Throwable th2) {
                    g.a(th, th2);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) autoCloseable).release();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z10 = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z10) {
                        executorService.shutdownNow();
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long q(long j10, long j11, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j12 = j10 / j11;
        long j13 = j10 - (j11 * j12);
        if (j13 == 0) {
            return j12;
        }
        int i10 = ((int) ((j10 ^ j11) >> 63)) | 1;
        switch (r3.d.f3074a[roundingMode.ordinal()]) {
            case 1:
                pa.e.l(j13 == 0);
                return j12;
            case 2:
                return j12;
            case 3:
                if (i10 >= 0) {
                    return j12;
                }
                return j12 + ((long) i10);
            case 4:
                return j12 + ((long) i10);
            case 5:
                if (i10 <= 0) {
                    return j12;
                }
                return j12 + ((long) i10);
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j13);
                long jAbs2 = jAbs - (Math.abs(j11) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j12) == 0)) {
                        return j12;
                    }
                } else if (jAbs2 <= 0) {
                    return j12;
                }
                return j12 + ((long) i10);
            default:
                throw new AssertionError();
        }
    }

    public static int r(byte b, byte b5, byte b10, byte b11) {
        return (b << 24) | ((b5 & 255) << 16) | ((b10 & 255) << 8) | (b11 & 255);
    }

    public static long s(long j10, long j11) {
        pa.e.k(j10, "a");
        pa.e.k(j11, "b");
        if (j10 == 0) {
            return j11;
        }
        if (j11 == 0) {
            return j10;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j10);
        long jNumberOfTrailingZeros = j10 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j11);
        long j12 = j11 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j12) {
            long j13 = jNumberOfTrailingZeros - j12;
            long j14 = (j13 >> 63) & j13;
            long j15 = (j13 - j14) - j14;
            j12 += j14;
            jNumberOfTrailingZeros = j15 >> Long.numberOfTrailingZeros(j15);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static final z9.c t(ra.p pVar) {
        s.g(pVar, "<this>");
        if (pVar instanceof ra.b) {
            return ((ra.b) pVar).b;
        }
        if (pVar instanceof d1) {
            return t(((d1) pVar).f3670a);
        }
        return null;
    }

    public static float u(String[] strArr, int i10) {
        float f = Float.parseFloat(strArr[i10]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f);
    }

    public static long v(double d) {
        d.n(y(d), "not a normal value");
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static int w(int[] iArr, int i10, int i11, int i12) {
        while (i11 < i12) {
            if (iArr[i11] == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public static final void x(va.a aVar, String str) {
        s.g(aVar, "<this>");
        aVar.m(aVar.f3910a - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static boolean y(double d) {
        return Math.getExponent(d) <= 1023;
    }

    public static boolean z(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public abstract int p(u3.w wVar);
}
