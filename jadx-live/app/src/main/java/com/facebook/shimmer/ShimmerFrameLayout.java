package com.facebook.shimmer;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class ShimmerFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f1046j;
    public final f k;
    public final boolean l;

    public ShimmerFrameLayout(Context context) {
        super(context);
        this.f1046j = new Paint();
        this.k = new f();
        this.l = true;
        a(context, null);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        setWillNotDraw(false);
        this.k.setCallback(this);
        if (attributeSet == null) {
            b(new a().a());
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ShimmerFrameLayout, 0, 0);
        try {
            b(((typedArrayObtainStyledAttributes.hasValue(R$styleable.ShimmerFrameLayout_shimmer_colored) && typedArrayObtainStyledAttributes.getBoolean(R$styleable.ShimmerFrameLayout_shimmer_colored, false)) ? new c() : new a()).b(typedArrayObtainStyledAttributes).a());
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(d dVar) {
        boolean zIsStarted;
        f fVar = this.k;
        fVar.f = dVar;
        if (dVar != null) {
            fVar.b.setXfermode(new PorterDuffXfermode(fVar.f.p ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        fVar.b();
        if (fVar.f != null) {
            ValueAnimator valueAnimator = fVar.e;
            if (valueAnimator != null) {
                zIsStarted = valueAnimator.isStarted();
                fVar.e.cancel();
                fVar.e.removeAllUpdateListeners();
            } else {
                zIsStarted = false;
            }
            d dVar2 = fVar.f;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (dVar2.f1054t / dVar2.f1053s) + 1.0f);
            fVar.e = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setRepeatMode(fVar.f.f1052r);
            fVar.e.setRepeatCount(fVar.f.f1051q);
            ValueAnimator valueAnimator2 = fVar.e;
            d dVar3 = fVar.f;
            valueAnimator2.setDuration(dVar3.f1053s + dVar3.f1054t);
            fVar.e.addUpdateListener(fVar.f1056a);
            if (zIsStarted) {
                fVar.e.start();
            }
        }
        fVar.invalidateSelf();
        if (dVar == null || !dVar.n) {
            setLayerType(0, null);
        } else {
            setLayerType(2, this.f1046j);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.l) {
            this.k.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.k.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.k;
        ValueAnimator valueAnimator = fVar.e;
        if (valueAnimator == null || !valueAnimator.isStarted()) {
            return;
        }
        fVar.e.cancel();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        this.k.setBounds(0, 0, getWidth(), getHeight());
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.k;
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1046j = new Paint();
        this.k = new f();
        this.l = true;
        a(context, attributeSet);
    }

    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1046j = new Paint();
        this.k = new f();
        this.l = true;
        a(context, attributeSet);
    }

    @TargetApi(21)
    public ShimmerFrameLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f1046j = new Paint();
        this.k = new f();
        this.l = true;
        a(context, attributeSet);
    }
}
