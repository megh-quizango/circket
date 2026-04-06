package com.google.android.material.bottomsheet;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.BackEventCompat;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import b3.i;
import b3.n;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import s2.o0;
import u2.g;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements u2.b {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f1142q0 = R$style.Widget_Design_BottomSheet_Modal;
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public int E;
    public int F;
    public final boolean G;
    public final n H;
    public boolean I;
    public final c3.d J;
    public final ValueAnimator K;
    public final int L;
    public int M;
    public int N;
    public final float O;
    public int P;
    public final float Q;
    public boolean R;
    public boolean S;
    public final boolean T;
    public final boolean U;
    public boolean V;
    public int W;
    public ViewDragHelper X;
    public boolean Y;
    public int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f1143a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f1144b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f1145c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f1146d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f1147e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public WeakReference f1148f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public WeakReference f1149g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final ArrayList f1150h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public VelocityTracker f1151i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1152j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public g f1153j0;
    public boolean k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f1154k0;
    public final float l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f1155l0;
    public final int m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f1156m0;
    public int n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public HashMap f1157n0;
    public boolean o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final SparseIntArray f1158o0;
    public int p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final e2.c f1159p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1160q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final i f1161r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ColorStateList f1162s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f1163t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f1164u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1165v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1166w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1167x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f1168y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f1169z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class a {
        public void a(View view) {
        }

        public abstract void b(View view);

        public abstract void c(View view, int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class b extends AbsSavedState {
        public static final Parcelable.Creator<b> CREATOR = new com.google.android.material.bottomsheet.a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f1170j;
        public final int k;
        public final boolean l;
        public final boolean m;
        public final boolean n;

        public b(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1170j);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l ? 1 : 0);
            parcel.writeInt(this.m ? 1 : 0);
            parcel.writeInt(this.n ? 1 : 0);
        }

        public b(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1170j = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt() == 1;
            this.m = parcel.readInt() == 1;
            this.n = parcel.readInt() == 1;
        }

        public b(Parcelable parcelable, @NonNull BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.f1170j = bottomSheetBehavior.W;
            this.k = bottomSheetBehavior.n;
            this.l = bottomSheetBehavior.k;
            this.m = bottomSheetBehavior.R;
            this.n = bottomSheetBehavior.S;
        }

        @Deprecated
        public b(Parcelable parcelable, int i10) {
            super(parcelable);
            this.f1170j = i10;
        }
    }

    public BottomSheetBehavior() {
        this.f1152j = 0;
        this.k = true;
        this.f1163t = -1;
        this.f1164u = -1;
        this.J = new c3.d(this);
        this.O = 0.5f;
        this.Q = -1.0f;
        this.T = true;
        this.U = true;
        this.W = 4;
        this.f1144b0 = 0.1f;
        this.f1150h0 = new ArrayList();
        this.f1155l0 = -1;
        this.f1158o0 = new SparseIntArray();
        this.f1159p0 = new e2.c(this);
    }

    public static View i(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewI = i(viewGroup.getChildAt(i10));
            if (viewI != null) {
                return viewI;
            }
        }
        return null;
    }

    public static BottomSheetBehavior j(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.LayoutParams)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    public static int k(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    @Override // u2.b
    public final void a() {
        g gVar = this.f1153j0;
        if (gVar == null || gVar.a() == null) {
            return;
        }
        AnimatorSet animatorSetB = gVar.b();
        animatorSetB.setDuration(gVar.e);
        animatorSetB.start();
    }

    @Override // u2.b
    public final void b(BackEventCompat backEventCompat) {
        g gVar = this.f1153j0;
        if (gVar == null) {
            return;
        }
        gVar.f = backEventCompat;
    }

    @Override // u2.b
    public final void c(BackEventCompat backEventCompat) {
        g gVar = this.f1153j0;
        if (gVar == null) {
            return;
        }
        if (gVar.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = gVar.f;
        gVar.f = backEventCompat;
        if (backEventCompat2 == null) {
            return;
        }
        gVar.c(backEventCompat.getProgress());
    }

    @Override // u2.b
    public final void d() {
        g gVar = this.f1153j0;
        if (gVar == null) {
            return;
        }
        int i10 = gVar.d;
        int i11 = gVar.c;
        BackEventCompat backEventCompat = gVar.f;
        gVar.f = null;
        if (backEventCompat == null || Build.VERSION.SDK_INT < 34) {
            q(this.R ? 5 : 4);
            return;
        }
        if (!this.R) {
            AnimatorSet animatorSetB = gVar.b();
            animatorSetB.setDuration(y1.a.c(i11, i10, backEventCompat.getProgress()));
            animatorSetB.start();
            q(4);
            return;
        }
        b2.c cVar = new b2.c(this, 3);
        View view = gVar.b;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
        objectAnimatorOfFloat.setInterpolator(new FastOutSlowInInterpolator());
        objectAnimatorOfFloat.setDuration(y1.a.c(i11, i10, backEventCompat.getProgress()));
        objectAnimatorOfFloat.addListener(new b2.c(gVar, 7));
        objectAnimatorOfFloat.addListener(cVar);
        objectAnimatorOfFloat.start();
    }

    public final void e() {
        int iG = g();
        if (this.k) {
            this.P = Math.max(this.f1147e0 - iG, this.M);
        } else {
            this.P = this.f1147e0 - iG;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float f() {
        /*
            r5 = this;
            b3.i r0 = r5.f1161r
            r1 = 0
            if (r0 == 0) goto L77
            java.lang.ref.WeakReference r0 = r5.f1148f0
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L77
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L77
            java.lang.ref.WeakReference r0 = r5.f1148f0
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.n()
            if (r2 == 0) goto L77
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L77
            b3.i r2 = r5.f1161r
            float r2 = r2.l()
            android.view.RoundedCorner r3 = androidx.media3.ui.k.k(r0)
            if (r3 == 0) goto L44
            int r3 = androidx.media3.ui.k.b(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            float r3 = r3 / r2
            goto L45
        L44:
            r3 = r1
        L45:
            b3.i r2 = r5.f1161r
            float[] r4 = r2.L
            if (r4 == 0) goto L4f
            r2 = 0
            r2 = r4[r2]
            goto L5d
        L4f:
            b3.i$a r4 = r2.k
            b3.n r4 = r4.f861a
            b3.d r4 = r4.f
            android.graphics.RectF r2 = r2.h()
            float r2 = r4.a(r2)
        L5d:
            android.view.RoundedCorner r0 = androidx.media3.ui.k.v(r0)
            if (r0 == 0) goto L72
            int r0 = androidx.media3.ui.k.b(r0)
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L72
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L72
            float r1 = r0 / r2
        L72:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.f():float");
    }

    public final int g() {
        int i10;
        return this.o ? Math.min(Math.max(this.p, this.f1147e0 - ((this.f1146d0 * 9) / 16)), this.f1145c0) + this.E : (this.f1166w || this.f1167x || (i10 = this.f1165v) <= 0) ? this.n + this.E : Math.max(this.n, i10 + this.f1160q);
    }

    public final void h(int i10) {
        View view = (View) this.f1148f0.get();
        if (view != null) {
            ArrayList arrayList = this.f1150h0;
            if (arrayList.isEmpty()) {
                return;
            }
            int i11 = this.P;
            if (i10 <= i11 && i11 != l()) {
                l();
            }
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                ((a) arrayList.get(i12)).b(view);
            }
        }
    }

    public final int l() {
        if (this.k) {
            return this.M;
        }
        return Math.max(this.L, this.A ? 0 : this.F);
    }

    public final int m(int i10) {
        if (i10 == 3) {
            return l();
        }
        if (i10 == 4) {
            return this.P;
        }
        if (i10 == 5) {
            return this.f1147e0;
        }
        if (i10 == 6) {
            return this.N;
        }
        throw new IllegalArgumentException(a5.a.h(i10, "Invalid state to get top offset: "));
    }

    public final boolean n() {
        WeakReference weakReference = this.f1148f0;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f1148f0.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    public final void o(boolean z10) {
        if (this.R != z10) {
            this.R = z10;
            if (!z10 && this.W == 5) {
                q(4);
            }
            u();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.f1148f0 = null;
        this.X = null;
        this.f1153j0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f1148f0 = null;
        this.X = null;
        this.f1153j0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i10;
        ViewDragHelper viewDragHelper;
        if (!view.isShown() || !this.T) {
            this.Y = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1154k0 = -1;
            this.f1155l0 = -1;
            VelocityTracker velocityTracker = this.f1151i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1151i0 = null;
            }
        }
        if (this.f1151i0 == null) {
            this.f1151i0 = VelocityTracker.obtain();
        }
        this.f1151i0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x3 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            this.f1155l0 = y3;
            if (this.W != 2) {
                WeakReference weakReference = this.f1149g0;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.isPointInChildBounds(view2, x3, y3)) {
                    this.f1154k0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f1156m0 = true;
                }
            }
            this.Y = this.f1154k0 == -1 && !coordinatorLayout.isPointInChildBounds(view, x3, this.f1155l0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f1156m0 = false;
            this.f1154k0 = -1;
            if (this.Y) {
                this.Y = false;
                return false;
            }
        }
        if (this.Y || (viewDragHelper = this.X) == null || !viewDragHelper.shouldInterceptTouchEvent(motionEvent)) {
            WeakReference weakReference2 = this.f1149g0;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.Y || this.W == 1 || coordinatorLayout.isPointInChildBounds(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.X == null || (i10 = this.f1155l0) == -1 || Math.abs(i10 - motionEvent.getY()) <= this.X.getTouchSlop()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int i11 = 0;
        if (this.f1148f0 == null) {
            this.p = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            boolean z10 = (Build.VERSION.SDK_INT < 29 || this.f1166w || this.o) ? false : true;
            if (this.f1167x || this.f1168y || this.f1169z || this.B || this.C || this.D || z10) {
                o0.b(view, new e2.b(this, z10));
            }
            ViewCompat.setWindowInsetsAnimationCallback(view, new e2.g(view));
            this.f1148f0 = new WeakReference(view);
            this.f1153j0 = new g(view);
            i iVar = this.f1161r;
            if (iVar != null) {
                view.setBackground(iVar);
                float elevation = this.Q;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                this.f1161r.q(elevation);
            } else {
                ColorStateList colorStateList = this.f1162s;
                if (colorStateList != null) {
                    ViewCompat.setBackgroundTintList(view, colorStateList);
                }
            }
            u();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.X == null) {
            this.X = ViewDragHelper.create(coordinatorLayout, this.f1159p0);
        }
        int top = view.getTop();
        coordinatorLayout.onLayoutChild(view, i10);
        this.f1146d0 = coordinatorLayout.getWidth();
        this.f1147e0 = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f1145c0 = height;
        int iMin = this.f1147e0;
        int i12 = iMin - height;
        int i13 = this.F;
        if (i12 < i13) {
            if (this.A) {
                int i14 = this.f1164u;
                if (i14 != -1) {
                    iMin = Math.min(iMin, i14);
                }
                this.f1145c0 = iMin;
            } else {
                int iMin2 = iMin - i13;
                int i15 = this.f1164u;
                if (i15 != -1) {
                    iMin2 = Math.min(iMin2, i15);
                }
                this.f1145c0 = iMin2;
            }
        }
        this.M = Math.max(0, this.f1147e0 - this.f1145c0);
        this.N = (int) ((1.0f - this.O) * this.f1147e0);
        e();
        int i16 = this.W;
        if (i16 == 3) {
            ViewCompat.offsetTopAndBottom(view, l());
        } else if (i16 == 6) {
            ViewCompat.offsetTopAndBottom(view, this.N);
        } else if (this.R && i16 == 5) {
            ViewCompat.offsetTopAndBottom(view, this.f1147e0);
        } else if (i16 == 4) {
            ViewCompat.offsetTopAndBottom(view, this.P);
        } else if (i16 == 1 || i16 == 2) {
            ViewCompat.offsetTopAndBottom(view, top - view.getTop());
        }
        v(this.W, false);
        this.f1149g0 = new WeakReference(i(view));
        while (true) {
            ArrayList arrayList = this.f1150h0;
            if (i11 >= arrayList.size()) {
                return true;
            }
            ((a) arrayList.get(i11)).a(view);
            i11++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(k(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f1163t, marginLayoutParams.width), k(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, this.f1164u, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f8) {
        WeakReference weakReference = this.f1149g0;
        if (weakReference == null || view2 != weakReference.get()) {
            return false;
        }
        return !(this.W == 3 || this.V) || super.onNestedPreFling(coordinatorLayout, view, view2, f, f8);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 1) {
            return;
        }
        WeakReference weakReference = this.f1149g0;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != view3) {
            return;
        }
        int top = view.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (!this.f1143a0 && !this.U && view2 == view3 && view2.canScrollVertically(1)) {
                this.V = true;
                return;
            }
            if (i13 < l()) {
                int iL = top - l();
                iArr[1] = iL;
                ViewCompat.offsetTopAndBottom(view, -iL);
                r(3);
            } else {
                if (!this.T) {
                    return;
                }
                iArr[1] = i11;
                ViewCompat.offsetTopAndBottom(view, -i11);
                r(1);
            }
        } else if (i11 < 0) {
            boolean zCanScrollVertically = view2.canScrollVertically(-1);
            if (!this.f1143a0 && !this.U && view2 == view3 && zCanScrollVertically) {
                this.V = true;
                return;
            }
            if (!zCanScrollVertically) {
                int i14 = this.P;
                if (i13 > i14 && !this.R) {
                    int i15 = top - i14;
                    iArr[1] = i15;
                    ViewCompat.offsetTopAndBottom(view, -i15);
                    r(4);
                } else {
                    if (!this.T) {
                        return;
                    }
                    iArr[1] = i11;
                    ViewCompat.offsetTopAndBottom(view, -i11);
                    r(1);
                }
            }
        }
        h(view.getTop());
        this.Z = i11;
        this.f1143a0 = true;
        this.V = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, view, bVar.getSuperState());
        int i10 = this.f1152j;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.n = bVar.k;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.k = bVar.l;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.R = bVar.m;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.S = bVar.n;
            }
        }
        int i11 = bVar.f1170j;
        if (i11 == 1 || i11 == 2) {
            this.W = 4;
        } else {
            this.W = i11;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        return new b(super.onSaveInstanceState(coordinatorLayout, view), (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        this.Z = 0;
        this.f1143a0 = false;
        return (i10 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.l()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.r(r0)
            return
        Lf:
            java.lang.ref.WeakReference r3 = r2.f1149g0
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto Lb5
            boolean r3 = r2.f1143a0
            if (r3 != 0) goto L1f
            goto Lb5
        L1f:
            int r3 = r2.Z
            r5 = 6
            if (r3 <= 0) goto L34
            boolean r3 = r2.k
            if (r3 == 0) goto L2a
            goto Laf
        L2a:
            int r3 = r4.getTop()
            int r6 = r2.N
            if (r3 <= r6) goto Laf
            goto Lae
        L34:
            boolean r3 = r2.R
            if (r3 == 0) goto L55
            android.view.VelocityTracker r3 = r2.f1151i0
            if (r3 != 0) goto L3e
            r3 = 0
            goto L4d
        L3e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.l
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f1151i0
            int r6 = r2.f1154k0
            float r3 = r3.getYVelocity(r6)
        L4d:
            boolean r3 = r2.s(r4, r3)
            if (r3 == 0) goto L55
            r0 = 5
            goto Laf
        L55:
            int r3 = r2.Z
            r6 = 4
            if (r3 != 0) goto L93
            int r3 = r4.getTop()
            boolean r1 = r2.k
            if (r1 == 0) goto L74
            int r5 = r2.M
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.P
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L97
            goto Laf
        L74:
            int r1 = r2.N
            if (r3 >= r1) goto L83
            int r6 = r2.P
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Lae
            goto Laf
        L83:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.P
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
            goto Lae
        L93:
            boolean r3 = r2.k
            if (r3 == 0) goto L99
        L97:
            r0 = r6
            goto Laf
        L99:
            int r3 = r4.getTop()
            int r0 = r2.N
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.P
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
        Lae:
            r0 = r5
        Laf:
            r3 = 0
            r2.t(r4, r0, r3)
            r2.f1143a0 = r3
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.W;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        ViewDragHelper viewDragHelper = this.X;
        if (viewDragHelper != null && (this.T || i10 == 1)) {
            viewDragHelper.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            this.f1154k0 = -1;
            this.f1155l0 = -1;
            VelocityTracker velocityTracker = this.f1151i0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f1151i0 = null;
            }
        }
        if (this.f1151i0 == null) {
            this.f1151i0 = VelocityTracker.obtain();
        }
        this.f1151i0.addMovement(motionEvent);
        if (this.X != null && ((this.T || this.W == 1) && actionMasked == 2 && !this.Y && Math.abs(this.f1155l0 - motionEvent.getY()) > this.X.getTouchSlop())) {
            this.X.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.Y;
    }

    public final void p(int i10) {
        if (i10 == -1) {
            if (this.o) {
                return;
            } else {
                this.o = true;
            }
        } else {
            if (!this.o && this.n == i10) {
                return;
            }
            this.o = false;
            this.n = Math.max(0, i10);
        }
        x();
    }

    public final void q(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.w(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (!this.R && i10 == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
            return;
        }
        int i11 = (i10 == 6 && this.k && m(i10) <= this.M) ? 3 : i10;
        WeakReference weakReference = this.f1148f0;
        if (weakReference == null || weakReference.get() == null) {
            r(i10);
            return;
        }
        View view = (View) this.f1148f0.get();
        e2.a aVar = new e2.a(this, view, i11);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(aVar);
        } else {
            aVar.run();
        }
    }

    public final void r(int i10) {
        View view;
        if (this.W == i10) {
            return;
        }
        this.W = i10;
        if (i10 != 4 && i10 != 3 && i10 != 6) {
            boolean z10 = this.R;
        }
        WeakReference weakReference = this.f1148f0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            w(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            w(false);
        }
        v(i10, true);
        while (true) {
            ArrayList arrayList = this.f1150h0;
            if (i11 >= arrayList.size()) {
                u();
                return;
            } else {
                ((a) arrayList.get(i11)).c(view, i10);
                i11++;
            }
        }
    }

    public final boolean s(View view, float f) {
        if (this.S) {
            return true;
        }
        if (view.getTop() < this.P) {
            return false;
        }
        return Math.abs(((f * this.f1144b0) + ((float) view.getTop())) - ((float) this.P)) / ((float) g()) > 0.5f;
    }

    public final void t(View view, int i10, boolean z10) {
        int iM = m(i10);
        ViewDragHelper viewDragHelper = this.X;
        if (viewDragHelper == null || (!z10 ? viewDragHelper.smoothSlideViewTo(view, view.getLeft(), iM) : viewDragHelper.settleCapturedViewAt(view.getLeft(), iM))) {
            r(i10);
            return;
        }
        r(2);
        v(i10, true);
        this.J.a(i10);
    }

    public final void u() {
        View view;
        WeakReference weakReference = this.f1148f0;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.removeAccessibilityAction(view, 524288);
        ViewCompat.removeAccessibilityAction(view, 262144);
        ViewCompat.removeAccessibilityAction(view, 1048576);
        SparseIntArray sparseIntArray = this.f1158o0;
        int i10 = sparseIntArray.get(0, -1);
        if (i10 != -1) {
            ViewCompat.removeAccessibilityAction(view, i10);
            sparseIntArray.delete(0);
        }
        if (!this.k && this.W != 6) {
            sparseIntArray.put(0, ViewCompat.addAccessibilityAction(view, view.getResources().getString(R$string.bottomsheet_action_expand_halfway), new e2.d(this, 6)));
        }
        if (this.R && this.W != 5) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, null, new e2.d(this, 5));
        }
        int i11 = this.W;
        if (i11 == 3) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, null, new e2.d(this, this.k ? 4 : 6));
            return;
        }
        if (i11 == 4) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, null, new e2.d(this, this.k ? 3 : 6));
        } else {
            if (i11 != 6) {
                return;
            }
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_COLLAPSE, null, new e2.d(this, 4));
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, null, new e2.d(this, 3));
        }
    }

    public final void v(int i10, boolean z10) {
        i iVar;
        if (i10 == 2) {
            return;
        }
        boolean z11 = this.W == 3 && (this.G || n());
        if (this.I == z11 || (iVar = this.f1161r) == null) {
            return;
        }
        this.I = z11;
        ValueAnimator valueAnimator = this.K;
        if (!z10 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            iVar.s(this.I ? f() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(iVar.k.f863j, z11 ? f() : 1.0f);
            valueAnimator.start();
        }
    }

    public final void w(boolean z10) {
        WeakReference weakReference = this.f1148f0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.f1157n0 != null) {
                    return;
                } else {
                    this.f1157n0 = new HashMap(childCount);
                }
            }
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if (childAt != this.f1148f0.get() && z10) {
                    this.f1157n0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z10) {
                return;
            }
            this.f1157n0 = null;
        }
    }

    public final void x() {
        View view;
        if (this.f1148f0 != null) {
            e();
            if (this.W != 4 || (view = (View) this.f1148f0.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    public BottomSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i10;
        super(context, attributeSet);
        this.f1152j = 0;
        this.k = true;
        this.f1163t = -1;
        this.f1164u = -1;
        this.J = new c3.d(this);
        this.O = 0.5f;
        this.Q = -1.0f;
        this.T = true;
        this.U = true;
        this.W = 4;
        this.f1144b0 = 0.1f;
        this.f1150h0 = new ArrayList();
        this.f1155l0 = -1;
        this.f1158o0 = new SparseIntArray();
        this.f1159p0 = new e2.c(this);
        this.f1160q = context.getResources().getDimensionPixelSize(R$dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_backgroundTint)) {
            this.f1162s = x2.d.a(context, typedArrayObtainStyledAttributes, R$styleable.BottomSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.H = n.c(context, attributeSet, R$attr.bottomSheetStyle, f1142q0).a();
        }
        n nVar = this.H;
        if (nVar != null) {
            i iVar = new i(nVar);
            this.f1161r = iVar;
            iVar.n(context);
            ColorStateList colorStateList = this.f1162s;
            if (colorStateList != null) {
                this.f1161r.r(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.f1161r.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f(), 1.0f);
        this.K = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.K.addUpdateListener(new com.facebook.shimmer.e(this, 1));
        this.Q = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            this.f1163t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxWidth, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
            this.f1164u = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_android_maxHeight, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue != null && (i10 = typedValuePeekValue.data) == -1) {
            p(i10);
        } else {
            p(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        }
        o(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        this.f1166w = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true);
        if (this.k != z10) {
            this.k = z10;
            if (this.f1148f0 != null) {
                e();
            }
            r((this.k && this.W == 6) ? 3 : this.W);
            v(this.W, true);
            u();
        }
        this.S = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false);
        this.T = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true);
        this.U = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggableOnNestedScroll, true);
        this.f1152j = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0);
        float f = typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f);
        if (f > 0.0f && f < 1.0f) {
            this.O = f;
            if (this.f1148f0 != null) {
                this.N = (int) ((1.0f - f) * this.f1147e0);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i11 = typedValuePeekValue2.data;
                if (i11 >= 0) {
                    this.L = i11;
                    v(this.W, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0);
                if (dimensionPixelOffset >= 0) {
                    this.L = dimensionPixelOffset;
                    v(this.W, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.m = typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500);
            this.f1167x = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
            this.f1168y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
            this.f1169z = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
            this.A = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
            this.B = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
            this.C = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
            this.D = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
            this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
            typedArrayObtainStyledAttributes.recycle();
            this.l = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }
}
