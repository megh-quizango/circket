package r;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.Choreographer;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class w extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final boolean f3022d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final List f3023e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final ThreadPoolExecutor f3024f0;
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public f0 G;
    public boolean H;
    public final Matrix I;
    public Bitmap J;
    public Canvas K;
    public Rect L;
    public RectF M;
    public s.a N;
    public Rect O;
    public Rect P;
    public RectF Q;
    public RectF R;
    public Matrix S;
    public final float[] T;
    public Matrix U;
    public boolean V;
    public a W;
    public final Semaphore X;
    public Handler Y;
    public s Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final s f3025a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f3026b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3027c0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f3028j;
    public final e0.g k;
    public final boolean l;
    public boolean m;
    public boolean n;
    public final ArrayList o;
    public w.b p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f3029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public w.a f3030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map f3031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f3032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f3033u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public h0 f3034v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final o3.x f3035w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3036x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3037y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public a0.b f3038z;

    static {
        f3022d0 = Build.VERSION.SDK_INT <= 25;
        f3023e0 = Arrays.asList("reduced motion", "reduced_motion", "reduced-motion", "reducedmotion");
        f3024f0 = new ThreadPoolExecutor(0, 2, 35L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new e0.f());
    }

    public w() {
        e0.g gVar = new e0.g();
        this.k = gVar;
        this.l = true;
        this.m = false;
        this.n = false;
        this.f3027c0 = 1;
        this.o = new ArrayList();
        this.f3035w = new o3.x();
        this.f3036x = false;
        this.f3037y = true;
        this.A = 255;
        this.F = false;
        this.G = f0.f3004j;
        this.H = false;
        this.I = new Matrix();
        this.T = new float[9];
        this.V = false;
        com.onesignal.inAppMessages.internal.display.impl.j jVar = new com.onesignal.inAppMessages.internal.display.impl.j(this, 3);
        this.X = new Semaphore(1);
        this.f3025a0 = new s(this, 1);
        this.f3026b0 = -3.4028235E38f;
        gVar.addUpdateListener(jVar);
    }

    public static void f(Rect rect, RectF rectF) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    public static boolean j(float f) {
        return (Float.isNaN(f) || Float.isInfinite(f)) ? false : true;
    }

    public final void a(final x.f fVar, final Object obj, final f0.c cVar) {
        a0.b bVar = this.f3038z;
        if (bVar == null) {
            this.o.add(new u() { // from class: r.p
                @Override // r.u
                public final void run() {
                    boolean z10 = w.f3022d0;
                    this.f3017a.a(fVar, obj, cVar);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (fVar == x.f.c) {
            bVar.e(cVar, obj);
        } else {
            x.g gVar = fVar.b;
            if (gVar != null) {
                gVar.e(cVar, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                this.f3038z.d(fVar, 0, arrayList, new x.f(new String[0]));
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    ((x.f) arrayList.get(i10)).b.e(cVar, obj);
                }
                zIsEmpty = true ^ arrayList.isEmpty();
            }
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (obj == a0.C) {
                u(this.k.c());
            }
        }
    }

    public final boolean b(Context context) {
        if (this.m) {
            return true;
        }
        if (!this.l) {
            return false;
        }
        d.c.getClass();
        if (context == null) {
            return true;
        }
        Matrix matrix = e0.l.f1881a;
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
    }

    public final void c() {
        i iVar = this.f3028j;
        if (iVar == null) {
            return;
        }
        d0.c cVar = c0.s.f942a;
        Rect rect = iVar.k;
        List list = Collections.EMPTY_LIST;
        a0.b bVar = new a0.b(this, new a0.f(list, iVar, "__container", -1L, a0.d.f74j, -1L, null, list, new y.n(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, list, a0.e.f75j, null, false, null, null, z.h.f4042j), iVar.f3010j, iVar);
        this.f3038z = bVar;
        if (this.C) {
            bVar.p(true);
        }
        this.f3038z.L = this.f3037y;
    }

    public final void d() {
        e0.g gVar = this.k;
        if (gVar.f1862v) {
            gVar.cancel();
            if (!isVisible()) {
                this.f3027c0 = 1;
            }
        }
        this.f3028j = null;
        this.f3038z = null;
        this.p = null;
        this.f3026b0 = -3.4028235E38f;
        gVar.f1861u = null;
        gVar.f1859s = -2.14748365E9f;
        gVar.f1860t = 2.14748365E9f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        i iVar;
        s sVar = this.f3025a0;
        ThreadPoolExecutor threadPoolExecutor = f3024f0;
        Semaphore semaphore = this.X;
        e0.g gVar = this.k;
        a0.b bVar = this.f3038z;
        if (bVar == null) {
            return;
        }
        a aVar = this.W;
        if (aVar == null) {
            b0.g gVar2 = d.f3000a;
            aVar = a.f2984j;
        }
        boolean z10 = aVar == a.k;
        if (z10) {
            try {
                semaphore.acquire();
            } catch (InterruptedException unused) {
                b0.g gVar3 = d.f3000a;
                if (!z10) {
                    return;
                }
                semaphore.release();
                if (bVar.K == gVar.c()) {
                    return;
                }
            } catch (Throwable th) {
                b0.g gVar4 = d.f3000a;
                if (z10) {
                    semaphore.release();
                    if (bVar.K != gVar.c()) {
                        threadPoolExecutor.execute(sVar);
                    }
                }
                throw th;
            }
        }
        b0.g gVar5 = d.f3000a;
        if (z10 && (iVar = this.f3028j) != null) {
            float f = this.f3026b0;
            float fC = gVar.c();
            this.f3026b0 = fC;
            if (Math.abs(fC - f) * iVar.b() >= 50.0f) {
                u(gVar.c());
            }
        }
        if (this.n) {
            try {
                if (this.H) {
                    m(canvas, bVar);
                } else {
                    g(canvas);
                }
            } catch (Throwable unused2) {
                e0.e.f1855a.getClass();
                b0.g gVar6 = d.f3000a;
            }
        } else if (this.H) {
            m(canvas, bVar);
        } else {
            g(canvas);
        }
        this.V = false;
        if (z10) {
            semaphore.release();
            if (bVar.K == gVar.c()) {
                return;
            }
            threadPoolExecutor.execute(sVar);
        }
    }

    public final void e() {
        i iVar = this.f3028j;
        if (iVar == null) {
            return;
        }
        f0 f0Var = this.G;
        int i10 = Build.VERSION.SDK_INT;
        boolean z10 = iVar.o;
        int i11 = iVar.p;
        int iOrdinal = f0Var.ordinal();
        boolean z11 = false;
        if (iOrdinal != 1 && (iOrdinal == 2 || ((z10 && i10 < 28) || i11 > 4 || i10 <= 25))) {
            z11 = true;
        }
        this.H = z11;
    }

    public final void g(Canvas canvas) {
        a0.b bVar = this.f3038z;
        i iVar = this.f3028j;
        if (bVar == null || iVar == null) {
            return;
        }
        Matrix matrix = this.I;
        matrix.reset();
        if (!getBounds().isEmpty()) {
            matrix.preTranslate(r3.left, r3.top);
            matrix.preScale(r3.width() / iVar.k.width(), r3.height() / iVar.k.height());
        }
        bVar.c(canvas, matrix, this.A, null);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        i iVar = this.f3028j;
        if (iVar == null) {
            return -1;
        }
        return iVar.k.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        i iVar = this.f3028j;
        if (iVar == null) {
            return -1;
        }
        return iVar.k.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public final Context h() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    public final w.a i() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f3030r == null) {
            w.a aVar = new w.a(getCallback(), this.f3033u);
            this.f3030r = aVar;
            String str = this.f3032t;
            if (str != null) {
                aVar.e = str;
            }
        }
        return this.f3030r;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable.Callback callback;
        if (this.V) {
            return;
        }
        this.V = true;
        if ((!f3022d0 || Looper.getMainLooper() == Looper.myLooper()) && (callback = getCallback()) != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        e0.g gVar = this.k;
        if (gVar == null) {
            return false;
        }
        return gVar.f1862v;
    }

    public final void k() {
        this.o.clear();
        e0.g gVar = this.k;
        gVar.g(true);
        Iterator it = gVar.l.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorPauseListener) it.next()).onAnimationPause(gVar);
        }
        if (isVisible()) {
            return;
        }
        this.f3027c0 = 1;
    }

    public final void l() {
        if (this.f3038z == null) {
            this.o.add(new t(this, 1));
            return;
        }
        e();
        boolean zB = b(h());
        e0.g gVar = this.k;
        if (zB || gVar.getRepeatCount() == 0) {
            if (isVisible()) {
                gVar.f1862v = true;
                boolean zF = gVar.f();
                for (Animator.AnimatorListener animatorListener : gVar.k) {
                    if (Build.VERSION.SDK_INT >= 26) {
                        animatorListener.onAnimationStart(gVar, zF);
                    } else {
                        animatorListener.onAnimationStart(gVar);
                    }
                }
                gVar.h((int) (gVar.f() ? gVar.d() : gVar.e()));
                gVar.o = 0L;
                gVar.f1858r = 0;
                if (gVar.f1862v) {
                    gVar.g(false);
                    Choreographer.getInstance().postFrameCallback(gVar);
                }
                this.f3027c0 = 1;
            } else {
                this.f3027c0 = 2;
            }
        }
        if (b(h())) {
            return;
        }
        Iterator it = f3023e0.iterator();
        x.i iVarD = null;
        while (it.hasNext()) {
            iVarD = this.f3028j.d((String) it.next());
            if (iVarD != null) {
                break;
            }
        }
        if (iVarD != null) {
            o((int) iVarD.b);
        } else {
            o((int) (gVar.m < 0.0f ? gVar.e() : gVar.d()));
        }
        gVar.g(true);
        gVar.a(gVar.f());
        if (isVisible()) {
            return;
        }
        this.f3027c0 = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(android.graphics.Canvas r12, a0.b r13) {
        /*
            Method dump skipped, instruction units count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.w.m(android.graphics.Canvas, a0.b):void");
    }

    public final void n() {
        if (this.f3038z == null) {
            this.o.add(new t(this, 0));
            return;
        }
        e();
        boolean zB = b(h());
        e0.g gVar = this.k;
        if (zB || gVar.getRepeatCount() == 0) {
            if (isVisible()) {
                gVar.f1862v = true;
                gVar.g(false);
                Choreographer.getInstance().postFrameCallback(gVar);
                gVar.o = 0L;
                if (gVar.f() && gVar.f1857q == gVar.e()) {
                    gVar.h(gVar.d());
                } else if (!gVar.f() && gVar.f1857q == gVar.d()) {
                    gVar.h(gVar.e());
                }
                Iterator it = gVar.l.iterator();
                while (it.hasNext()) {
                    ((Animator.AnimatorPauseListener) it.next()).onAnimationResume(gVar);
                }
                this.f3027c0 = 1;
            } else {
                this.f3027c0 = 3;
            }
        }
        if (b(h())) {
            return;
        }
        o((int) (gVar.m < 0.0f ? gVar.e() : gVar.d()));
        gVar.g(true);
        gVar.a(gVar.f());
        if (isVisible()) {
            return;
        }
        this.f3027c0 = 1;
    }

    public final void o(int i10) {
        if (this.f3028j != null) {
            this.k.h(i10);
        } else {
            this.o.add(new o(this, i10, 2));
        }
    }

    public final void p(int i10) {
        if (this.f3028j == null) {
            this.o.add(new o(this, i10, 0));
        } else {
            e0.g gVar = this.k;
            gVar.i(gVar.f1859s, i10 + 0.99f);
        }
    }

    public final void q(String str) {
        i iVar = this.f3028j;
        if (iVar == null) {
            this.o.add(new n(this, str, 1));
        } else {
            x.i iVarD = iVar.d(str);
            if (iVarD == null) {
                throw new IllegalArgumentException(a5.a.k("Cannot find marker with name ", str, "."));
            }
            p((int) (iVarD.b + iVarD.c));
        }
    }

    public final void r(String str) {
        i iVar = this.f3028j;
        ArrayList arrayList = this.o;
        if (iVar == null) {
            arrayList.add(new n(this, str, 0));
            return;
        }
        x.i iVarD = iVar.d(str);
        if (iVarD == null) {
            throw new IllegalArgumentException(a5.a.k("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) iVarD.b;
        int i11 = ((int) iVarD.c) + i10;
        if (this.f3028j == null) {
            arrayList.add(new r(this, i10, i11));
        } else {
            this.k.i(i10, i11 + 0.99f);
        }
    }

    public final void s(int i10) {
        if (this.f3028j == null) {
            this.o.add(new o(this, i10, 1));
        } else {
            this.k.i(i10, (int) r0.f1860t);
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.A = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        e0.e.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z10, z11);
        if (z10) {
            int i10 = this.f3027c0;
            if (i10 == 2) {
                l();
                return visible;
            }
            if (i10 == 3) {
                n();
                return visible;
            }
        } else {
            if (this.k.f1862v) {
                k();
                this.f3027c0 = 3;
                return visible;
            }
            if (zIsVisible) {
                this.f3027c0 = 1;
            }
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        l();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.o.clear();
        e0.g gVar = this.k;
        gVar.g(true);
        gVar.a(gVar.f());
        if (isVisible()) {
            return;
        }
        this.f3027c0 = 1;
    }

    public final void t(String str) {
        i iVar = this.f3028j;
        if (iVar == null) {
            this.o.add(new n(this, str, 2));
        } else {
            x.i iVarD = iVar.d(str);
            if (iVarD == null) {
                throw new IllegalArgumentException(a5.a.k("Cannot find marker with name ", str, "."));
            }
            s((int) iVarD.b);
        }
    }

    public final void u(float f) {
        i iVar = this.f3028j;
        if (iVar == null) {
            this.o.add(new q(this, f, 2));
        } else {
            b0.g gVar = d.f3000a;
            this.k.h(e0.i.f(iVar.l, iVar.m, f));
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }
}
