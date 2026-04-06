package ea;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.media3.common.PlaybackException;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f0 {
    public static ImageHeaderParser$ImageType B(List list, InputStream inputStream, m0.b bVar) throws IOException {
        if (inputStream == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new s0.f0(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeF = ((j0.f) list.get(i10)).f(inputStream);
                inputStream.reset();
                if (imageHeaderParser$ImageTypeF != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeF;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static ImageHeaderParser$ImageType C(List list, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = ((j0.f) list.get(i10)).c(byteBuffer);
                AtomicReference atomicReference = f1.c.f1983a;
                if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                    return imageHeaderParser$ImageTypeC;
                }
            } catch (Throwable th) {
                AtomicReference atomicReference2 = f1.c.f1983a;
                throw th;
            }
        }
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    public static final void F(i9.j jVar, Throwable th) {
        try {
            a0 a0Var = (a0) jVar.get(z.f1973j);
            if (a0Var != null) {
                a0Var.handleException(jVar, th);
            } else {
                com.bumptech.glide.d.T(jVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                d9.g.a(runtimeException, th);
                th = runtimeException;
            }
            com.bumptech.glide.d.T(jVar, th);
        }
    }

    public static final r0 G(i1 i1Var, boolean z10, m1 m1Var) {
        return i1Var instanceof n1 ? ((n1) i1Var).K(z10, m1Var) : i1Var.i(m1Var.i(), z10, new l1(1, m1Var, m1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0));
    }

    public static final boolean H(i9.j jVar) {
        i1 i1Var = (i1) jVar.get(h1.f1945j);
        if (i1Var != null) {
            return i1Var.isActive();
        }
        return true;
    }

    public static boolean I(char c) {
        return c >= 'A' && c <= 'Z';
    }

    public static a2 J(c0 c0Var, i9.j jVar, s9.e eVar, int i10) {
        d0 d0Var = d0.m;
        if ((i10 & 1) != 0) {
            jVar = i9.k.f2339j;
        }
        if ((i10 & 2) != 0) {
            d0Var = d0.f1934j;
        }
        i9.j jVarB = x.b(c0Var, jVar);
        a2 q1Var = d0Var == d0.k ? new q1(jVarB, eVar) : new a2(jVarB, true);
        q1Var.c0(d0Var, q1Var, eVar);
        return q1Var;
    }

    public static String K(String str, Object... objArr) {
        int iIndexOf;
        String string;
        String strValueOf = String.valueOf(str);
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e);
                    StringBuilder sbU = a5.a.u("<", str2, " threw ");
                    sbU.append(e.getClass().getName());
                    sbU.append(">");
                    string = sbU.toString();
                }
            }
            objArr[i11] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + strValueOf.length());
        int i12 = 0;
        while (i10 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i12)) != -1) {
            sb.append((CharSequence) strValueOf, i12, iIndexOf);
            sb.append(objArr[i10]);
            i12 = iIndexOf + 2;
            i10++;
        }
        sb.append((CharSequence) strValueOf, i12, strValueOf.length());
        if (i10 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb.append(", ");
                sb.append(objArr[i13]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final a1 L(final String str) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        return new a1(Executors.newScheduledThreadPool(1, new ThreadFactory(str, atomicInteger) { // from class: ea.e2

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final /* synthetic */ String f1938j;

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, this.f1938j);
                thread.setDaemon(true);
                return thread;
            }
        }));
    }

    public static y.a M(d0.e eVar, r.i iVar) {
        return new y.a(c0.r.a(eVar, iVar, 1.0f, c0.f.b, false));
    }

    public static y.b N(d0.d dVar, r.i iVar, boolean z10) {
        return new y.b(c0.r.a(dVar, iVar, z10 ? e0.l.c() : 1.0f, c0.f.c, false));
    }

    public static y.d O(d0.d dVar, r.i iVar) {
        return new y.d(c0.r.a(dVar, iVar, 1.0f, c0.f.d, false));
    }

    public static final long P(String str) {
        char cCharAt;
        int length = str.length();
        int i10 = (length <= 0 || !ba.a0.u("+-", str.charAt(0))) ? 0 : 1;
        if (length - i10 > 16) {
            int i11 = i10;
            while (true) {
                if (i10 < length) {
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 == '0') {
                        if (i11 == i10) {
                            i11++;
                        }
                    } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                        break;
                    }
                    i10++;
                } else if (length - i11 > 16) {
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
            }
        }
        return (!ba.y.s(str, "+", false) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(ba.c0.T(1, str));
    }

    public static y.f Q(d0.e eVar, r.i iVar) {
        return new y.f(c0.r.a(eVar, iVar, e0.l.c(), c0.f.f, true));
    }

    public static final Object R(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final byte[] S(InputStream inputStream) throws IOException {
        kotlin.jvm.internal.s.g(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        byte[] bArr = new byte[8192];
        int i10 = inputStream.read(bArr);
        while (i10 >= 0) {
            byteArrayOutputStream.write(bArr, 0, i10);
            i10 = inputStream.read(bArr);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.s.f(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static void T(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = DrawableCompat.wrap(drawable).mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static final Object U(i9.j jVar, s9.e eVar) throws Throwable {
        v0 v0VarA;
        i9.j jVarA;
        Thread threadCurrentThread = Thread.currentThread();
        i9.i iVar = i9.f.f2338j;
        i9.g gVar = (i9.g) jVar.get(iVar);
        i9.k kVar = i9.k.f2339j;
        if (gVar == null) {
            v0VarA = d2.a();
            jVarA = x.a(kVar, jVar.plus(v0VarA), true);
            la.d dVar = p0.f1961a;
            if (jVarA != dVar && jVarA.get(iVar) == null) {
                jVarA = jVarA.plus(dVar);
            }
        } else {
            if (gVar instanceof v0) {
            }
            v0VarA = (v0) d2.f1935a.get();
            jVarA = x.a(kVar, jVar, true);
            la.d dVar2 = p0.f1961a;
            if (jVarA != dVar2 && jVarA.get(iVar) == null) {
                jVarA = jVarA.plus(dVar2);
            }
        }
        d dVar3 = new d(jVarA, threadCurrentThread, v0VarA);
        dVar3.c0(d0.f1934j, dVar3, eVar);
        v0 v0Var = dVar3.n;
        if (v0Var != null) {
            int i10 = v0.m;
            v0Var.k(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jL = v0Var != null ? v0Var.l() : Long.MAX_VALUE;
                if (dVar3.L()) {
                    if (v0Var != null) {
                        int i11 = v0.m;
                        v0Var.g(false);
                    }
                    Object objA = p1.a(n1.f1955j.get(dVar3));
                    v vVar = objA instanceof v ? (v) objA : null;
                    if (vVar == null) {
                        return objA;
                    }
                    throw vVar.f1969a;
                }
                LockSupport.parkNanos(dVar3, jL);
            } catch (Throwable th) {
                if (v0Var != null) {
                    int i12 = v0.m;
                    v0Var.g(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        dVar3.v(interruptedException);
        throw interruptedException;
    }

    public static void W(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z10 = onLongClickListener != null;
        boolean z11 = zHasOnClickListeners || z10;
        checkableImageButton.setFocusable(z11);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z10);
        checkableImageButton.setImportantForAccessibility(z11 ? 1 : 2);
    }

    public static final Object X(ja.u uVar, ja.u uVar2, s9.e eVar) throws Throwable {
        Object vVar;
        Object objO;
        try {
            if (eVar instanceof k9.a) {
                kotlin.jvm.internal.p0.d(2, eVar);
                vVar = eVar.invoke(uVar2, uVar);
            } else {
                vVar = j9.f.c(uVar, eVar, uVar2);
            }
        } catch (Throwable th) {
            vVar = new v(th, false, 2, null);
        }
        j9.a aVar = j9.a.f2417j;
        if (vVar == aVar || (objO = uVar.O(vVar)) == p1.b) {
            return aVar;
        }
        if (objO instanceof v) {
            throw ((v) objO).f1969a;
        }
        return p1.a(objO);
    }

    public static final long Y(long j10, long j11, long j12, String str) {
        String property;
        int i10 = ja.y.f2441a;
        try {
            property = System.getProperty(str);
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            return j10;
        }
        Long lG = ba.x.g(property);
        if (lG == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + property + '\'').toString());
        }
        long jLongValue = lG.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        StringBuilder sb = new StringBuilder("System property '");
        sb.append(str);
        sb.append("' should be in range ");
        sb.append(j11);
        androidx.compose.foundation.b.C(sb, "..", j12, ", but is '");
        sb.append(jLongValue);
        sb.append('\'');
        throw new IllegalStateException(sb.toString().toString());
    }

    public static int Z(int i10, int i11, String str) {
        return (int) Y(i10, 1, (i11 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    public static final CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static void a0(String str, int i10, s9.a aVar, int i11) {
        if ((i11 & 8) != 0) {
            str = null;
        }
        if ((i11 & 16) != 0) {
            i10 = -1;
        }
        h9.a aVar2 = new h9.a(aVar);
        if (i10 > 0) {
            aVar2.setPriority(i10);
        }
        if (str != null) {
            aVar2.setName(str);
        }
        aVar2.start();
    }

    public static s b() {
        return new s(null);
    }

    public static void b0(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }

    public static k1 c() {
        return new k1(null);
    }

    public static final String c0(i9.e eVar) {
        Object objD;
        if (eVar instanceof ja.f) {
            return ((ja.f) eVar).toString();
        }
        try {
            int i10 = d9.u.f1836j;
            objD = eVar + '@' + w(eVar);
        } catch (Throwable th) {
            int i11 = d9.u.f1836j;
            objD = com.bumptech.glide.d.D(th);
        }
        if (d9.u.a(objD) != null) {
            objD = eVar.getClass().getName() + '@' + w(eVar);
        }
        return (String) objD;
    }

    public static final boolean d(String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (kotlin.jvm.internal.s.i(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }

    public static final long d0(int i10, ca.d unit) {
        kotlin.jvm.internal.s.g(unit, "unit");
        return unit.compareTo(ca.d.m) <= 0 ? r(ca.e.b(i10, unit, ca.d.k)) : e0(i10, unit);
    }

    public static final long e(String str) {
        ca.d dVar;
        char cCharAt;
        int length = str.length();
        if (length == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        ca.b.k.getClass();
        char cCharAt2 = str.charAt(0);
        int i10 = (cCharAt2 == '+' || cCharAt2 == '-') ? 1 : 0;
        boolean z10 = i10 > 0 && ba.a0.O(str, '-');
        if (length <= i10) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i10) != 'P') {
            throw new IllegalArgumentException();
        }
        int i11 = i10 + 1;
        if (i11 == length) {
            throw new IllegalArgumentException();
        }
        ca.d dVar2 = null;
        long jF = 0;
        boolean z11 = false;
        while (i11 < length) {
            if (str.charAt(i11) != 'T') {
                int i12 = i11;
                while (i12 < str.length() && (('0' <= (cCharAt = str.charAt(i12)) && cCharAt < ':') || ba.a0.u("+-.", cCharAt))) {
                    i12++;
                }
                String strSubstring = str.substring(i11, i12);
                kotlin.jvm.internal.s.f(strSubstring, "substring(...)");
                if (strSubstring.length() == 0) {
                    throw new IllegalArgumentException();
                }
                int length2 = strSubstring.length() + i11;
                if (length2 < 0 || length2 >= str.length()) {
                    throw new IllegalArgumentException("Missing unit for value ".concat(strSubstring));
                }
                char cCharAt3 = str.charAt(length2);
                int i13 = length2 + 1;
                if (z11) {
                    if (cCharAt3 == 'H') {
                        dVar = ca.d.o;
                    } else if (cCharAt3 == 'M') {
                        dVar = ca.d.n;
                    } else {
                        if (cCharAt3 != 'S') {
                            throw new IllegalArgumentException("Invalid duration ISO time unit: " + cCharAt3);
                        }
                        dVar = ca.d.m;
                    }
                } else {
                    if (cCharAt3 != 'D') {
                        throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + cCharAt3);
                    }
                    dVar = ca.d.p;
                }
                if (dVar2 != null && dVar2.compareTo(dVar) <= 0) {
                    throw new IllegalArgumentException("Unexpected order of duration components");
                }
                int iZ = ba.a0.z(strSubstring, '.', 0, 6);
                if (dVar != ca.d.m || iZ <= 0) {
                    jF = ca.b.f(jF, e0(P(strSubstring), dVar));
                } else {
                    String strSubstring2 = strSubstring.substring(0, iZ);
                    kotlin.jvm.internal.s.f(strSubstring2, "substring(...)");
                    long jF2 = ca.b.f(jF, e0(P(strSubstring2), dVar));
                    String strSubstring3 = strSubstring.substring(iZ);
                    kotlin.jvm.internal.s.f(strSubstring3, "substring(...)");
                    double d = Double.parseDouble(strSubstring3);
                    double dA = ca.e.a(d, dVar, ca.d.k);
                    if (Double.isNaN(dA)) {
                        throw new IllegalArgumentException("Duration value cannot be NaN.");
                    }
                    long jC = u9.c.c(dA);
                    jF = ca.b.f(jF2, (-4611686018426999999L > jC || jC >= 4611686018427000000L) ? q(u9.c.c(ca.e.a(d, dVar, ca.d.l))) : r(jC));
                }
                dVar2 = dVar;
                i11 = i13;
            } else {
                if (z11 || (i11 = i11 + 1) == length) {
                    throw new IllegalArgumentException();
                }
                z11 = true;
            }
        }
        if (!z10) {
            return jF;
        }
        long j10 = ((-(jF >> 1)) << 1) + ((long) (((int) jF) & 1));
        int i14 = ca.c.f975a;
        return j10;
    }

    public static final long e0(long j10, ca.d unit) {
        kotlin.jvm.internal.s.g(unit, "unit");
        ca.d dVar = ca.d.k;
        long jB = ca.e.b(4611686018426999999L, dVar, unit);
        if ((-jB) <= j10 && j10 <= jB) {
            return r(ca.e.b(j10, unit, dVar));
        }
        ca.d targetUnit = ca.d.l;
        kotlin.jvm.internal.s.g(targetUnit, "targetUnit");
        return p(y9.h.d(targetUnit.f977j.convert(j10, unit.f977j), -4611686018427387903L, 4611686018427387903L));
    }

    public static void f(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static String f0(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (I(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c = charArray[i10];
                    if (I(c)) {
                        charArray[i10] = (char) (c ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static j0 g(c0 c0Var, i9.j jVar, s9.e eVar, int i10) {
        if ((i10 & 1) != 0) {
            jVar = i9.k.f2339j;
        }
        d0 d0Var = d0.f1934j;
        i9.j jVarB = x.b(c0Var, jVar);
        d0 d0Var2 = d0.f1934j;
        j0 j0Var = new j0(jVarB, true);
        j0Var.c0(d0Var, j0Var, eVar);
        return j0Var;
    }

    public static String g0(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c = charArray[i10];
                    if (c >= 'a' && c <= 'z') {
                        charArray[i10] = (char) (c ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(k9.c r4) {
        /*
            boolean r0 = r4 instanceof ea.l0
            if (r0 == 0) goto L13
            r0 = r4
            ea.l0 r0 = (ea.l0) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            ea.l0 r0 = new ea.l0
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f1953j
            j9.a r1 = j9.a.f2417j
            int r2 = r0.k
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            com.bumptech.glide.d.p0(r4)
            goto L47
        L2f:
            com.bumptech.glide.d.p0(r4)
            r0.k = r3
            ea.k r4 = new ea.k
            i9.e r0 = j9.f.b(r0)
            r4.<init>(r0, r3)
            r4.u()
            java.lang.Object r4 = r4.t()
            if (r4 != r1) goto L47
            return
        L47:
            d9.i r4 = new d9.i
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.f0.h(k9.c):void");
    }

    public static final void h0(ga.z zVar, Object obj) {
        Object objH = zVar.h(obj);
        if (objH instanceof ga.m) {
            Object obj2 = ((ga.n) U(i9.k.f2339j, new ga.p(zVar, obj, (i9.e) null))).f2205a;
        } else {
            ga.n.b.getClass();
        }
    }

    public static final void i(s9.c cVar, Object obj, i9.j jVar) {
        ja.d0 d0VarJ = j(cVar, obj, null);
        if (d0VarJ != null) {
            F(jVar, d0VarJ);
        }
    }

    public static final double i0(long j10) {
        return ((j10 >>> 11) * ((double) 2048)) + (j10 & 2047);
    }

    public static final ja.d0 j(s9.c cVar, Object obj, ja.d0 d0Var) {
        try {
            cVar.invoke(obj);
            return d0Var;
        } catch (Throwable th) {
            if (d0Var != null && d0Var.getCause() != th) {
                d9.g.a(d0Var, th);
                return d0Var;
            }
            return new ja.d0("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static final Object j0(i9.j jVar, s9.e eVar, i9.e eVar2) {
        Object objA;
        i9.j context = eVar2.getContext();
        i9.j jVarPlus = !((Boolean) jVar.fold(Boolean.FALSE, new androidx.compose.ui.text.e(26))).booleanValue() ? context.plus(jVar) : x.a(context, jVar, false);
        s(jVarPlus);
        if (jVarPlus == context) {
            ja.u uVar = new ja.u(jVarPlus, eVar2);
            objA = X(uVar, uVar, eVar);
        } else {
            i9.f fVar = i9.f.f2338j;
            if (kotlin.jvm.internal.s.b(jVarPlus.get(fVar), context.get(fVar))) {
                j2 j2Var = new j2(jVarPlus, eVar2);
                i9.j jVar2 = j2Var.l;
                Object objC = ja.z.c(jVar2, null);
                try {
                    Object objX = X(j2Var, j2Var, eVar);
                    ja.z.a(jVar2, objC);
                    objA = objX;
                } catch (Throwable th) {
                    ja.z.a(jVar2, objC);
                    throw th;
                }
            } else {
                m0 m0Var = new m0(jVarPlus, eVar2);
                com.bumptech.glide.d.o0(eVar, m0Var, m0Var);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = m0.n;
                while (true) {
                    int i10 = atomicIntegerFieldUpdater.get(m0Var);
                    if (i10 != 0) {
                        if (i10 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objA = p1.a(n1.f1955j.get(m0Var));
                        if (objA instanceof v) {
                            throw ((v) objA).f1969a;
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(m0Var, 0, 1)) {
                        objA = j9.a.f2417j;
                        break;
                    }
                }
            }
        }
        j9.a aVar = j9.a.f2417j;
        return objA;
    }

    public static final void k(i9.j jVar, CancellationException cancellationException) {
        i1 i1Var = (i1) jVar.get(h1.f1945j);
        if (i1Var != null) {
            i1Var.cancel(cancellationException);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object k0(k9.c r7) {
        /*
            i9.j r0 = r7.getContext()
            s(r0)
            i9.e r7 = j9.f.b(r7)
            boolean r1 = r7 instanceof ja.f
            if (r1 == 0) goto L12
            ja.f r7 = (ja.f) r7
            goto L13
        L12:
            r7 = 0
        L13:
            d9.r0 r1 = d9.r0.f1833a
            if (r7 != 0) goto L1a
        L17:
            r7 = r1
            goto L88
        L1a:
            ea.y r2 = r7.m
            boolean r3 = r2.isDispatchNeeded(r0)
            r4 = 1
            if (r3 == 0) goto L2b
            r7.o = r1
            r7.l = r4
            r2.dispatchYield(r0, r7)
            goto L86
        L2b:
            ea.m2 r3 = new ea.m2
            r3.<init>()
            i9.j r0 = r0.plus(r3)
            r7.o = r1
            r7.l = r4
            r2.dispatchYield(r0, r7)
            boolean r0 = r3.f1954j
            if (r0 == 0) goto L86
            ja.x r0 = ja.g.f2428a
            ea.v0 r0 = ea.d2.a()
            e9.q r2 = r0.l
            if (r2 == 0) goto L4e
            boolean r2 = r2.isEmpty()
            goto L4f
        L4e:
            r2 = r4
        L4f:
            if (r2 == 0) goto L52
            goto L17
        L52:
            long r2 = r0.f1970j
            r5 = 4294967296(0x100000000, double:2.121995791E-314)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 < 0) goto L5f
            r2 = r4
            goto L60
        L5f:
            r2 = 0
        L60:
            if (r2 == 0) goto L6c
            r7.o = r1
            r7.l = r4
            r0.h(r7)
            j9.a r7 = j9.a.f2417j
            goto L88
        L6c:
            r0.k(r4)
            r7.run()     // Catch: java.lang.Throwable -> L7c
        L72:
            boolean r2 = r0.m()     // Catch: java.lang.Throwable -> L7c
            if (r2 != 0) goto L72
        L78:
            r0.g(r4)
            goto L17
        L7c:
            r2 = move-exception
            r7.f(r2)     // Catch: java.lang.Throwable -> L81
            goto L78
        L81:
            r7 = move-exception
            r0.g(r4)
            throw r7
        L86:
            j9.a r7 = j9.a.f2417j
        L88:
            j9.a r0 = j9.a.f2417j
            if (r7 != r0) goto L8d
            return r7
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ea.f0.k0(k9.c):java.lang.Object");
    }

    public static final Object l(i1 i1Var, k9.j jVar) {
        i1Var.cancel(null);
        Object objJ = i1Var.j(jVar);
        return objJ == j9.a.f2417j ? objJ : d9.r0.f1833a;
    }

    public static ImageView.ScaleType m(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 5 ? i10 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_END : ImageView.ScaleType.FIT_CENTER : ImageView.ScaleType.FIT_START : ImageView.ScaleType.FIT_XY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet n(k2.h hVar, float f, float f8, float f10) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(hVar, k2.e.f2453a, k2.d.b, new k2.g(f, f8, f10));
        k2.g revealInfo = hVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) hVar, (int) f, (int) f8, revealInfo.c, f10);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static final Object o(long j10, i9.e eVar) {
        if (j10 > 0) {
            k kVar = new k(j9.f.b(eVar), 1);
            kVar.u();
            if (j10 < Long.MAX_VALUE) {
                v(kVar.n).e(j10, kVar);
            }
            Object objT = kVar.t();
            if (objT == j9.a.f2417j) {
                return objT;
            }
        }
        return d9.r0.f1833a;
    }

    public static final long p(long j10) {
        long j11 = (j10 << 1) + 1;
        ca.a aVar = ca.b.k;
        int i10 = ca.c.f975a;
        return j11;
    }

    public static final long q(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? p(y9.h.d(j10, -4611686018427387903L, 4611686018427387903L)) : r(j10 * ((long) PlaybackException.CUSTOM_ERROR_CODE_BASE));
    }

    public static final long r(long j10) {
        long j11 = j10 << 1;
        ca.a aVar = ca.b.k;
        int i10 = ca.c.f975a;
        return j11;
    }

    public static final void s(i9.j jVar) {
        i1 i1Var = (i1) jVar.get(h1.f1945j);
        if (i1Var != null && !i1Var.isActive()) {
            throw i1Var.d();
        }
    }

    public static boolean t(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static boolean u(String str, String str2) {
        char c;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i10 = 0; i10 < length; i10++) {
                if (str.charAt(i10) == str2.charAt(i10) || ((c = (char) ((r3 | ' ') - 97)) < 26 && c == ((char) ((r4 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    public static final k0 v(i9.j jVar) {
        i9.h hVar = jVar.get(i9.f.f2338j);
        k0 k0Var = hVar instanceof k0 ? (k0) hVar : null;
        return k0Var == null ? h0.f1944a : k0Var;
    }

    public static final String w(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final i1 x(i9.j jVar) {
        i1 i1Var = (i1) jVar.get(h1.f1945j);
        if (i1Var != null) {
            return i1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + jVar).toString());
    }

    public static int y(List list, InputStream inputStream, m0.b bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new s0.f0(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            try {
                int iE = ((j0.f) list.get(i10)).e(inputStream, bVar);
                if (iE != -1) {
                    return iE;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    public static final int z(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i19 + i11;
            }
        }
        return i11;
    }

    public abstract int A(View view, ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int D();

    public abstract ViewPropertyAnimator E(View view, int i10);
}
