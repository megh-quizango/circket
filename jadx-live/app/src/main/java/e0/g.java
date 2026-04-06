package e0;

import android.animation.Animator;
import android.graphics.PointF;
import android.view.Choreographer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class g extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public r.i f1861u;
    public float m = 1.0f;
    public boolean n = false;
    public long o = 0;
    public float p = 0.0f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f1857q = 0.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1858r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1859s = -2.14748365E9f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1860t = 2.14748365E9f;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1862v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1863w = false;

    public final float c() {
        r.i iVar = this.f1861u;
        if (iVar == null) {
            return 0.0f;
        }
        float f = this.f1857q;
        float f8 = iVar.l;
        return (f - f8) / (iVar.m - f8);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final void cancel() {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationCancel(this);
        }
        a(f());
        g(true);
    }

    public final float d() {
        r.i iVar = this.f1861u;
        if (iVar == null) {
            return 0.0f;
        }
        float f = this.f1860t;
        return f == 2.14748365E9f ? iVar.m : f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        boolean z10 = false;
        if (this.f1862v) {
            g(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
        r.i iVar = this.f1861u;
        if (iVar == null || !this.f1862v) {
            return;
        }
        b0.g gVar = r.d.f3000a;
        float fAbs = (this.o != 0 ? j10 - r2 : 0L) / ((1.0E9f / iVar.n) / Math.abs(this.m));
        float f = this.p;
        if (f()) {
            fAbs = -fAbs;
        }
        float f8 = f + fAbs;
        float fE = e();
        float fD = d();
        PointF pointF = i.f1865a;
        if (f8 >= fE && f8 <= fD) {
            z10 = true;
        }
        float f10 = this.p;
        float fB = i.b(f8, e(), d());
        this.p = fB;
        if (this.f1863w) {
            fB = (float) Math.floor(fB);
        }
        this.f1857q = fB;
        this.o = j10;
        if (z10) {
            if (!this.f1863w || this.p != f10) {
                b();
            }
        } else if (getRepeatCount() == -1 || this.f1858r < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.n = !this.n;
                this.m = -this.m;
            } else {
                float fD2 = f() ? d() : e();
                this.p = fD2;
                this.f1857q = fD2;
            }
            this.o = j10;
            if (!this.f1863w || this.p != f10) {
                b();
            }
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationRepeat(this);
            }
            this.f1858r++;
        } else {
            float fE2 = this.m < 0.0f ? e() : d();
            this.p = fE2;
            this.f1857q = fE2;
            g(true);
            if (!this.f1863w || this.p != f10) {
                b();
            }
            a(f());
        }
        if (this.f1861u != null) {
            float f11 = this.f1857q;
            if (f11 < this.f1859s || f11 > this.f1860t) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f1859s), Float.valueOf(this.f1860t), Float.valueOf(this.f1857q)));
            }
        }
        b0.g gVar2 = r.d.f3000a;
    }

    public final float e() {
        r.i iVar = this.f1861u;
        if (iVar == null) {
            return 0.0f;
        }
        float f = this.f1859s;
        return f == -2.14748365E9f ? iVar.l : f;
    }

    public final boolean f() {
        return this.m < 0.0f;
    }

    public final void g(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f1862v = false;
        }
    }

    @Override // android.animation.ValueAnimator
    public final float getAnimatedFraction() {
        float fE;
        float fD;
        float fE2;
        if (this.f1861u == null) {
            return 0.0f;
        }
        if (f()) {
            fE = d() - this.f1857q;
            fD = d();
            fE2 = e();
        } else {
            fE = this.f1857q - e();
            fD = d();
            fE2 = e();
        }
        return fE / (fD - fE2);
    }

    @Override // android.animation.ValueAnimator
    public final Object getAnimatedValue() {
        return Float.valueOf(c());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final long getDuration() {
        r.i iVar = this.f1861u;
        if (iVar == null) {
            return 0L;
        }
        return (long) iVar.b();
    }

    public final void h(float f) {
        if (this.p == f) {
            return;
        }
        float fB = i.b(f, e(), d());
        this.p = fB;
        if (this.f1863w) {
            fB = (float) Math.floor(fB);
        }
        this.f1857q = fB;
        this.o = 0L;
        b();
    }

    public final void i(float f, float f8) {
        if (f > f8) {
            throw new IllegalArgumentException("minFrame (" + f + ") must be <= maxFrame (" + f8 + ")");
        }
        r.i iVar = this.f1861u;
        float f10 = iVar == null ? -3.4028235E38f : iVar.l;
        float f11 = iVar == null ? Float.MAX_VALUE : iVar.m;
        float fB = i.b(f, f10, f11);
        float fB2 = i.b(f8, f10, f11);
        if (fB == this.f1859s && fB2 == this.f1860t) {
            return;
        }
        this.f1859s = fB;
        this.f1860t = fB2;
        h((int) i.b(this.f1857q, fB, fB2));
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public final boolean isRunning() {
        return this.f1862v;
    }

    @Override // android.animation.ValueAnimator
    public final void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.n) {
            return;
        }
        this.n = false;
        this.m = -this.m;
    }
}
