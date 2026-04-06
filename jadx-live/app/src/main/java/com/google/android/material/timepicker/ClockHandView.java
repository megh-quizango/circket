package com.google.android.material.timepicker;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.ArrayList;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
class ClockHandView extends View {
    public static final /* synthetic */ int E = 0;
    public m A;
    public double B;
    public int C;
    public int D;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1420j;
    public final TimeInterpolator k;
    public final ValueAnimator l;
    public boolean m;
    public float n;
    public float o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1421q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1422r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f1423s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1424t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f1425u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f1426v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f1427w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f1428x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1429y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1430z;

    public ClockHandView(Context context) {
        this(context, null);
    }

    public final int a(float f, float f8) {
        int degrees = (int) Math.toDegrees(Math.atan2(f8 - (getHeight() / 2), f - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    public final int b(int i10) {
        return i10 == 2 ? Math.round(this.C * 0.66f) : this.C;
    }

    public final void c(float f, boolean z10) {
        ValueAnimator valueAnimator = this.l;
        valueAnimator.cancel();
        if (!z10) {
            d(f, false);
            return;
        }
        float f8 = this.f1429y;
        if (Math.abs(f8 - f) > 180.0f) {
            if (f8 > 180.0f && f < 180.0f) {
                f += 360.0f;
            }
            if (f8 < 180.0f && f > 180.0f) {
                f8 += 360.0f;
            }
        }
        Pair pair = new Pair(Float.valueOf(f8), Float.valueOf(f));
        valueAnimator.setFloatValues(((Float) pair.first).floatValue(), ((Float) pair.second).floatValue());
        valueAnimator.setDuration(this.f1420j);
        valueAnimator.setInterpolator(this.k);
        valueAnimator.start();
    }

    public final void d(float f, boolean z10) {
        float f8 = f % 360.0f;
        this.f1429y = f8;
        this.B = Math.toRadians(f8 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fB = b(this.D);
        float fCos = (((float) Math.cos(this.B)) * fB) + width;
        float fSin = (fB * ((float) Math.sin(this.B))) + height;
        float f10 = this.f1424t;
        this.f1427w.set(fCos - f10, fSin - f10, fCos + f10, fSin + f10);
        ArrayList arrayList = this.f1423s;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ((f) obj).a(f8, z10);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float f = width;
        float fB = b(this.D);
        float fCos = (((float) Math.cos(this.B)) * fB) + f;
        float f8 = height;
        float fSin = (fB * ((float) Math.sin(this.B))) + f8;
        Paint paint = this.f1426v;
        paint.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f1424t, paint);
        double dSin = Math.sin(this.B);
        paint.setStrokeWidth(this.f1428x);
        canvas.drawLine(f, f8, width + ((int) (Math.cos(this.B) * d)), height + ((int) (d * dSin)), paint);
        canvas.drawCircle(f, f8, this.f1425u, paint);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.l.isRunning()) {
            return;
        }
        c(this.f1429y, false);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        m mVar;
        int actionMasked = motionEvent.getActionMasked();
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i10 = (int) (x3 - this.n);
                int i11 = (int) (y3 - this.o);
                this.p = (i11 * i11) + (i10 * i10) > this.f1421q;
                z12 = this.f1430z;
                z11 = actionMasked == 1;
                if (this.f1422r) {
                    this.D = pa.e.s((float) (getWidth() / 2), (float) (getHeight() / 2), x3, y3) > ((float) b(2)) + o0.c(getContext(), 12) ? 1 : 2;
                }
                z10 = false;
            } else {
                z11 = false;
                z10 = false;
                z12 = false;
            }
        } else {
            this.n = x3;
            this.o = y3;
            this.p = true;
            this.f1430z = false;
            z10 = true;
            z11 = false;
            z12 = false;
        }
        boolean z14 = this.f1430z;
        float fA = a(x3, y3);
        boolean z15 = this.f1429y != fA;
        if (z10 && z15) {
            z13 = true;
        } else if (z15 || z12) {
            c(fA, z11 && this.m);
            z13 = true;
        } else {
            z13 = false;
        }
        boolean z16 = z13 | z14;
        this.f1430z = z16;
        if (z16 && z11 && (mVar = this.A) != null) {
            k kVar = mVar.k;
            TimePickerView timePickerView = mVar.f1455j;
            float fA2 = a(x3, y3);
            boolean z17 = this.p;
            mVar.n = true;
            int i12 = kVar.n;
            int i13 = kVar.m;
            if (kVar.o == 10) {
                timePickerView.l.c(mVar.m, false);
                AccessibilityManager accessibilityManager = (AccessibilityManager) ContextCompat.getSystemService(timePickerView.getContext(), AccessibilityManager.class);
                if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                    mVar.b(12, true);
                }
            } else {
                int iRound = Math.round(fA2);
                if (!z17) {
                    kVar.n = (((iRound + 15) / 30) * 5) % 60;
                    mVar.l = r12 * 6;
                }
                timePickerView.l.c(mVar.l, z17);
            }
            mVar.n = false;
            mVar.c();
            if (kVar.n != i12 || kVar.m != i13) {
                timePickerView.performHapticFeedback(4);
            }
        }
        return true;
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }

    public ClockHandView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ValueAnimator valueAnimator = new ValueAnimator();
        this.l = valueAnimator;
        this.f1423s = new ArrayList();
        Paint paint = new Paint();
        this.f1426v = paint;
        this.f1427w = new RectF();
        this.D = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i10, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.f1420j = p9.a.G(context, R$attr.motionDurationLong2, 200);
        this.k = p9.a.H(context, R$attr.motionEasingEmphasizedInterpolator, y1.a.b);
        this.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f1424t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        this.f1428x = getResources().getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.f1425u = r8.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        c(0.0f, false);
        this.f1421q = ViewConfiguration.get(context).getScaledTouchSlop();
        setImportantForAccessibility(2);
        typedArrayObtainStyledAttributes.recycle();
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.d
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i11 = ClockHandView.E;
                ClockHandView clockHandView = this.f1448a;
                clockHandView.getClass();
                clockHandView.d(((Float) valueAnimator2.getAnimatedValue()).floatValue(), true);
            }
        });
        valueAnimator.addListener(new e());
    }
}
