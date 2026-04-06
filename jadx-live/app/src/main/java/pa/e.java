package pa;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import ba.a0;
import f9.c;
import g8.l;
import g8.r;
import java.lang.annotation.Annotation;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import o8.o;
import p3.k2;
import p3.p0;
import p3.q0;
import p3.s0;
import ra.p;
import ra.q;
import ra.t;
import ra.u;
import ra.v;
import ra.w;
import ra.x;
import ta.a1;
import ta.b1;
import ta.u0;
import u3.f0;
import u3.y;
import u3.z;
import va.j0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f2896a = true;

    public static Drawable B(Context context, Context context2, int i10, Resources.Theme theme) {
        try {
            if (f2896a) {
                return G(context2, i10, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return ContextCompat.getDrawable(context2, i10);
        } catch (NoClassDefFoundError unused2) {
            f2896a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return ResourcesCompat.getDrawable(context2.getResources(), i10, theme);
    }

    public static final Class C(z9.c cVar) {
        s.g(cVar, "<this>");
        Class clsA = ((kotlin.jvm.internal.i) cVar).a();
        s.e(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        return clsA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class D(z9.c cVar) {
        s.g(cVar, "<this>");
        Class clsA = ((kotlin.jvm.internal.i) cVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals(TypedValues.Custom.S_BOOLEAN)) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals(TypedValues.Custom.S_FLOAT)) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static String E(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String strConcat = "TRuntime.".concat(str);
        return strConcat.length() > 23 ? strConcat.substring(0, 23) : strConcat;
    }

    public static int F(long j10) {
        return (int) (j10 ^ (j10 >>> 32));
    }

    public static Drawable G(Context context, int i10, Resources.Theme theme) {
        if (theme != null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, theme);
            contextThemeWrapper.applyOverrideConfiguration(theme.getResources().getConfiguration());
            context = contextThemeWrapper;
        }
        return AppCompatResources.getDrawable(context, i10);
    }

    public static int H(int i10) {
        RoundingMode roundingMode = RoundingMode.UNNECESSARY;
        if (i10 <= 0) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.p(i10, "x (", ") must be > 0"));
        }
        switch (r3.c.f3073a[roundingMode.ordinal()]) {
            case 1:
                l((i10 > 0) & (((i10 + (-1)) & i10) == 0));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i10 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10);
                return (31 - iNumberOfLeadingZeros) + ((~(~(((-1257966797) >>> iNumberOfLeadingZeros) - i10))) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static void K(Class cls) {
        String name = cls.getName();
        com.bumptech.glide.d.d0(new j8.e(androidx.compose.ui.graphics.vector.a.l("It is not allowed to subscribe with a(n) ", name, " multiple times. Please create a fresh instance of ", name, " and subscribe that to the target source instead.")));
    }

    public static void L(l lVar, r rVar) {
        Object objPoll;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        o8.h hVar = new o8.h(linkedBlockingQueue);
        rVar.onSubscribe(hVar);
        lVar.subscribe(hVar);
        do {
            Object obj = hVar.get();
            l8.c cVar = l8.c.f2560j;
            if (obj == cVar) {
                return;
            }
            objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e) {
                    hVar.dispose();
                    rVar.onError(e);
                    return;
                }
            }
            if (hVar.get() == cVar || objPoll == o8.h.k) {
                return;
            }
        } while (!x8.l.a(rVar, objPoll));
    }

    public static void M(l lVar, k8.f fVar, k8.f fVar2, k8.a aVar) {
        m8.i.b(fVar, "onNext is null");
        m8.i.b(fVar2, "onError is null");
        m8.i.b(aVar, "onComplete is null");
        L(lVar, new o(fVar, fVar2, aVar, m8.i.d));
    }

    public static final j0 N(p desc, ua.b bVar) {
        s.g(bVar, "<this>");
        s.g(desc, "desc");
        u kind = desc.getKind();
        if (kind instanceof ra.e) {
            return j0.o;
        }
        if (s.b(kind, w.f3135a)) {
            return j0.m;
        }
        if (!s.b(kind, x.f3136a)) {
            return j0.l;
        }
        p pVarF = f(desc.g(0), bVar.b);
        u kind2 = pVarF.getKind();
        if ((kind2 instanceof ra.o) || s.b(kind2, t.f3133a)) {
            return j0.n;
        }
        if (bVar.f3798a.d) {
            return j0.m;
        }
        throw p9.a.c(pVarF);
    }

    public static final String O(byte b) {
        return b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == 127 ? "invalid token" : "valid token";
    }

    public static o3.x P(Iterable iterable) {
        Object objG;
        q0 q0Var = s0.k;
        iterable.getClass();
        if (iterable instanceof Collection) {
            objG = s0.j((Collection) iterable);
        } else {
            Iterator it = iterable.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    p0 p0Var = new p0();
                    p0Var.c(next);
                    while (it.hasNext()) {
                        p0Var.c(it.next());
                    }
                    objG = p0Var.g();
                } else {
                    objG = s0.n(next);
                }
            } else {
                objG = k2.n;
            }
        }
        return new o3.x(objG, 10);
    }

    public static final a1 a(String str, ra.o kind) {
        s.g(kind, "kind");
        if (a0.C(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        Object it = ((f9.f) b1.f3668a.values()).iterator();
        while (((c.d) it).hasNext()) {
            b bVar = (b) ((c.f) it).next();
            if (str.equals(bVar.getDescriptor().h())) {
                StringBuilder sbU = a5.a.u("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbU.append(m0.a(bVar.getClass()).c());
                sbU.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                throw new IllegalArgumentException(ba.r.b(sbU.toString()));
            }
        }
        return new a1(str, kind);
    }

    public static final ra.a0 b(String str, p original) {
        s.g(original, "original");
        if (a0.C(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (original.getKind() instanceof ra.o) {
            throw new IllegalArgumentException("For primitive descriptors please use 'PrimitiveSerialDescriptor' instead");
        }
        if (!str.equals(original.h())) {
            return new ra.a0(str, original);
        }
        StringBuilder sbU = a5.a.u("The name of the wrapped descriptor (", str, ") cannot be the same as the name of the original descriptor (");
        sbU.append(original.h());
        sbU.append(')');
        throw new IllegalArgumentException(sbU.toString().toString());
    }

    public static void c(f0 f0Var, y yVar, Executor executor) {
        f0Var.addListener(new z(f0Var, yVar), executor);
    }

    public static q d(String str, p[] pVarArr) {
        if (a0.C(str)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        ra.a aVar = new ra.a(str);
        return new q(str, v.f3134a, aVar.c.size(), e9.a0.K(pVarArr), aVar);
    }

    public static final q e(String serialName, u kind, p[] pVarArr, s9.c cVar) {
        s.g(serialName, "serialName");
        s.g(kind, "kind");
        if (a0.C(serialName)) {
            throw new IllegalArgumentException("Blank serial names are prohibited");
        }
        if (kind.equals(v.f3134a)) {
            throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
        }
        ra.a aVar = new ra.a(serialName);
        cVar.invoke(aVar);
        return new q(serialName, kind, aVar.c.size(), e9.a0.K(pVarArr), aVar);
    }

    public static final p f(p pVar, wa.d module) {
        p pVarF;
        b bVarB;
        s.g(pVar, "<this>");
        s.g(module, "module");
        if (!s.b(pVar.getKind(), ra.s.f3132a)) {
            return pVar.isInline() ? f(pVar.g(0), module) : pVar;
        }
        z9.c cVarT = p9.a.t(pVar);
        p descriptor = null;
        if (cVarT != null && (bVarB = module.b(cVarT, e9.p0.f1915j)) != null) {
            descriptor = bVarB.getDescriptor();
        }
        return (descriptor == null || (pVarF = f(descriptor, module)) == null) ? pVar : pVarF;
    }

    public static final byte j(char c) {
        if (c < '~') {
            return va.f.b[c];
        }
        return (byte) 0;
    }

    public static void k(long j10, String str) {
        if (j10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " (" + j10 + ") must be >= 0");
    }

    public static void l(boolean z10) {
        if (!z10) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }

    public static boolean m(boolean z10, boolean z11, r rVar, n8.e eVar, i8.b bVar, o8.p pVar) {
        if (pVar.m) {
            eVar.clear();
            bVar.dispose();
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th = pVar.o;
        if (th != null) {
            eVar.clear();
            if (bVar != null) {
                bVar.dispose();
            }
            rVar.onError(th);
            return true;
        }
        if (!z11) {
            return false;
        }
        if (bVar != null) {
            bVar.dispose();
        }
        rVar.onComplete();
        return true;
    }

    public static int n(int i10, int i11) {
        long j10 = ((long) i10) + ((long) i11);
        int i12 = (int) j10;
        if (j10 == ((long) i12)) {
            return i12;
        }
        throw new ArithmeticException(androidx.compose.foundation.b.o(i10, i11, "overflow: checkedAdd(", ", ", ")"));
    }

    public static final String o(p pVar, ua.b json) {
        s.g(pVar, "<this>");
        s.g(json, "json");
        for (Annotation annotation : pVar.getAnnotations()) {
            if (annotation instanceof ua.f) {
                return ((ua.f) annotation).discriminator();
            }
        }
        return json.f3798a.f3804j;
    }

    public static long[] p(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i10 = (int) length;
        com.bumptech.glide.d.p(length == ((long) i10), "the total number of elements (%s) in the arrays must fit in an int", length);
        long[] jArr3 = new long[i10];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    public static void q(String str, String str2, Object obj) {
        String strE = E(str);
        if (Log.isLoggable(strE, 3)) {
            Log.d(strE, String.format(str2, obj));
        }
    }

    public static void r(String str, String str2, Object... objArr) {
        String strE = E(str);
        if (Log.isLoggable(strE, 3)) {
            Log.d(strE, String.format(str2, objArr));
        }
    }

    public static float s(float f, float f8, float f10, float f11) {
        return (float) Math.hypot(f10 - f, f11 - f8);
    }

    public static float t(float f, float f8, float f10, float f11) {
        float fS = s(f, f8, 0.0f, 0.0f);
        float fS2 = s(f, f8, f10, 0.0f);
        float fS3 = s(f, f8, f10, f11);
        float fS4 = s(f, f8, 0.0f, f11);
        return (fS <= fS2 || fS <= fS3 || fS <= fS4) ? (fS2 <= fS3 || fS2 <= fS4) ? fS3 > fS4 ? fS3 : fS4 : fS2 : fS;
    }

    public static int u(int i10, int i11) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i11 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i12 = i10 / i11;
        int i13 = i10 - (i11 * i12);
        if (i13 == 0) {
            return i12;
        }
        int i14 = ((i10 ^ i11) >> 31) | 1;
        switch (r3.c.f3073a[roundingMode.ordinal()]) {
            case 1:
                l(i13 == 0);
                return i12;
            case 2:
                return i12;
            case 3:
                if (i14 >= 0) {
                    return i12;
                }
                break;
            case 4:
                break;
            case 5:
                if (i14 <= 0) {
                    return i12;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i13);
                int iAbs2 = iAbs - (Math.abs(i11) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i12;
                }
                if (iAbs2 <= 0) {
                    return i12;
                }
                break;
            default:
                throw new AssertionError();
        }
        return i12 + i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        r1 = r7.f2764j.addAndGet(-r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
    
        if (r1 != 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void v(n8.e r8, g8.r r9, i8.b r10, o8.p r11) {
        /*
            r0 = 1
            r1 = r0
        L2:
            boolean r2 = r11.n
            boolean r3 = r8.isEmpty()
            r5 = r8
            r4 = r9
            r6 = r10
            r7 = r11
            boolean r8 = m(r2, r3, r4, r5, r6, r7)
            if (r8 == 0) goto L13
            goto L32
        L13:
            boolean r2 = r7.n
            java.lang.Object r8 = r5.poll()
            if (r8 != 0) goto L1d
            r3 = r0
            goto L1f
        L1d:
            r9 = 0
            r3 = r9
        L1f:
            boolean r9 = m(r2, r3, r4, r5, r6, r7)
            r10 = r3
            if (r9 == 0) goto L27
            goto L32
        L27:
            if (r10 == 0) goto L38
            int r8 = -r1
            java.util.concurrent.atomic.AtomicInteger r9 = r7.f2764j
            int r1 = r9.addAndGet(r8)
            if (r1 != 0) goto L33
        L32:
            return
        L33:
            r9 = r4
            r8 = r5
            r10 = r6
            r11 = r7
            goto L2
        L38:
            r7.l0(r4, r8)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: pa.e.v(n8.e, g8.r, i8.b, o8.p):void");
    }

    public static void w(String str, String str2, Exception exc) {
        String strE = E(str);
        if (Log.isLoggable(strE, 6)) {
            Log.e(strE, str2, exc);
        }
    }

    public static final a x(ta.b bVar, sa.c cVar, String str) {
        s.g(bVar, "<this>");
        a aVarA = bVar.a(cVar, str);
        if (aVarA != null) {
            return aVarA;
        }
        u0.f(str, bVar.c());
        throw null;
    }

    public static final i y(ta.b bVar, sa.b bVar2, Object value) {
        s.g(bVar, "<this>");
        s.g(value, "value");
        i iVarB = bVar.b(bVar2, value);
        if (iVarB != null) {
            return iVarB;
        }
        kotlin.jvm.internal.j jVarA = m0.a(value.getClass());
        z9.c baseClass = bVar.c();
        s.g(baseClass, "baseClass");
        String strC = jVarA.c();
        if (strC == null) {
            strC = String.valueOf(jVarA);
        }
        u0.f(strC, baseClass);
        throw null;
    }

    public abstract u3.o A(u3.p pVar);

    public abstract void I(u3.o oVar, u3.o oVar2);

    public abstract void J(u3.o oVar, Thread thread);

    public abstract boolean g(u3.p pVar, u3.d dVar, u3.d dVar2);

    public abstract boolean h(u3.p pVar, Object obj, Object obj2);

    public abstract boolean i(u3.p pVar, u3.o oVar, u3.o oVar2);

    public abstract u3.d z(u3.p pVar);
}
