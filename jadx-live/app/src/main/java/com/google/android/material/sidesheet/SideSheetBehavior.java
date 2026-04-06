package com.google.android.material.sidesheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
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
import b3.i;
import b3.n;
import c3.c;
import c3.e;
import com.bumptech.glide.d;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import u2.b;
import u2.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements b {
    public static final int G = R$string.side_sheet_accessibility_pane_title;
    public static final int H = R$style.Widget_Material3_SideSheet;
    public final int A;
    public VelocityTracker B;
    public k C;
    public int D;
    public final LinkedHashSet E;
    public final c F;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f1324j;
    public final i k;
    public final ColorStateList l;
    public final n m;
    public final c3.d n;
    public final float o;
    public final boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ViewDragHelper f1326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1327s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f1328t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1329u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1330v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f1331w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1332x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public WeakReference f1333y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public WeakReference f1334z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AbsSavedState {
        public static final Parcelable.Creator<a> CREATOR = new com.google.android.material.sidesheet.a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f1335j;

        public a(@NonNull Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1335j);
        }

        public a(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1335j = parcel.readInt();
        }

        public a(Parcelable parcelable, @NonNull SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.f1335j = sideSheetBehavior.f1325q;
        }
    }

    public SideSheetBehavior() {
        this.n = new c3.d(this);
        this.p = true;
        this.f1325q = 5;
        this.f1328t = 0.1f;
        this.A = -1;
        this.E = new LinkedHashSet();
        this.F = new c(this);
    }

    @Override // u2.b
    public final void a() {
        k kVar = this.C;
        if (kVar == null) {
            return;
        }
        kVar.b();
    }

    @Override // u2.b
    public final void b(BackEventCompat backEventCompat) {
        k kVar = this.C;
        if (kVar == null) {
            return;
        }
        kVar.f = backEventCompat;
    }

    @Override // u2.b
    public final void c(BackEventCompat backEventCompat) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        k kVar = this.C;
        if (kVar == null) {
            return;
        }
        d dVar = this.f1324j;
        int i10 = (dVar == null || dVar.S() == 0) ? 5 : 3;
        if (kVar.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = kVar.f;
        kVar.f = backEventCompat;
        if (backEventCompat2 != null) {
            kVar.d(i10, backEventCompat.getProgress(), backEventCompat.getSwipeEdge() == 0);
        }
        WeakReference weakReference = this.f1333y;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f1333y.get();
        WeakReference weakReference2 = this.f1334z;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.f1324j.u0(marginLayoutParams, (int) ((view.getScaleX() * this.f1329u) + this.f1332x));
        view2.requestLayout();
    }

    @Override // u2.b
    public final void d() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        k kVar = this.C;
        if (kVar == null) {
            return;
        }
        BackEventCompat backEventCompat = kVar.f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        kVar.f = null;
        int i10 = 5;
        if (backEventCompat == null || Build.VERSION.SDK_INT < 34) {
            e(5);
            return;
        }
        d dVar = this.f1324j;
        if (dVar != null && dVar.S() != 0) {
            i10 = 3;
        }
        b2.c cVar = new b2.c(this, 2);
        WeakReference weakReference = this.f1334z;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iJ = this.f1324j.J(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: c3.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f962a.f1324j.u0(marginLayoutParams, y1.a.c(iJ, 0, valueAnimator.getAnimatedFraction()));
                    view.requestLayout();
                }
            };
        }
        kVar.c(backEventCompat, i10, cVar, animatorUpdateListener);
    }

    public final void e(int i10) {
        if (i10 == 1 || i10 == 2) {
            throw new IllegalArgumentException(androidx.compose.foundation.b.w(new StringBuilder("STATE_"), i10 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.f1333y;
        if (weakReference == null || weakReference.get() == null) {
            f(i10);
            return;
        }
        View view = (View) this.f1333y.get();
        androidx.core.content.res.a aVar = new androidx.core.content.res.a(this, i10, 2);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested() && view.isAttachedToWindow()) {
            view.post(aVar);
        } else {
            aVar.run();
        }
    }

    public final void f(int i10) {
        View view;
        if (this.f1325q == i10) {
            return;
        }
        this.f1325q = i10;
        WeakReference weakReference = this.f1333y;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i11 = this.f1325q == 5 ? 4 : 0;
        if (view.getVisibility() != i11) {
            view.setVisibility(i11);
        }
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((e) it.next()).b();
        }
        i();
    }

    public final boolean g() {
        if (this.f1326r != null) {
            return this.p || this.f1325q == 1;
        }
        return false;
    }

    public final void h(View view, int i10, boolean z10) {
        int iK;
        if (i10 == 3) {
            iK = this.f1324j.K();
        } else {
            if (i10 != 5) {
                throw new IllegalArgumentException(a5.a.h(i10, "Invalid state to get outer edge offset: "));
            }
            iK = this.f1324j.L();
        }
        ViewDragHelper viewDragHelper = this.f1326r;
        if (viewDragHelper == null || (!z10 ? viewDragHelper.smoothSlideViewTo(view, iK, view.getTop()) : viewDragHelper.settleCapturedViewAt(iK, view.getTop()))) {
            f(i10);
        } else {
            f(2);
            this.n.a(i10);
        }
    }

    public final void i() {
        View view;
        WeakReference weakReference = this.f1333y;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        ViewCompat.removeAccessibilityAction(view, 262144);
        ViewCompat.removeAccessibilityAction(view, 1048576);
        int i10 = 5;
        if (this.f1325q != 5) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_DISMISS, null, new androidx.media3.common.i(this, i10, 2));
        }
        int i11 = 3;
        if (this.f1325q != 3) {
            ViewCompat.replaceAccessibilityAction(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_EXPAND, null, new androidx.media3.common.i(this, i11, 2));
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.f1333y = null;
        this.f1326r = null;
        this.C = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.f1333y = null;
        this.f1326r = null;
        this.C = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        ViewDragHelper viewDragHelper;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && ViewCompat.getAccessibilityPaneTitle(view) == null) || !this.p) {
            this.f1327s = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.B) != null) {
            velocityTracker.recycle();
            this.B = null;
        }
        if (this.B == null) {
            this.B = VelocityTracker.obtain();
        }
        this.B.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.D = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f1327s) {
            this.f1327s = false;
            return false;
        }
        return (this.f1327s || (viewDragHelper = this.f1326r) == null || !viewDragHelper.shouldInterceptTouchEvent(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View view2;
        View view3;
        int i11;
        View viewFindViewById;
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        int iP = 0;
        if (this.f1333y == null) {
            this.f1333y = new WeakReference(view);
            this.C = new k(view);
            i iVar = this.k;
            if (iVar != null) {
                view.setBackground(iVar);
                float elevation = this.o;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                this.k.q(elevation);
            } else {
                ColorStateList colorStateList = this.l;
                if (colorStateList != null) {
                    ViewCompat.setBackgroundTintList(view, colorStateList);
                }
            }
            int i12 = this.f1325q == 5 ? 4 : 0;
            if (view.getVisibility() != i12) {
                view.setVisibility(i12);
            }
            i();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
            if (ViewCompat.getAccessibilityPaneTitle(view) == null) {
                ViewCompat.setAccessibilityPaneTitle(view, view.getResources().getString(G));
            }
        }
        int i13 = Gravity.getAbsoluteGravity(((CoordinatorLayout.LayoutParams) view.getLayoutParams()).gravity, i10) == 3 ? 1 : 0;
        d dVar = this.f1324j;
        if (dVar == null || dVar.S() != i13) {
            CoordinatorLayout.LayoutParams layoutParams = null;
            n nVar = this.m;
            if (i13 == 0) {
                this.f1324j = new c3.a(this, 1);
                if (nVar != null) {
                    WeakReference weakReference = this.f1333y;
                    if (weakReference != null && (view3 = (View) weakReference.get()) != null && (view3.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
                        layoutParams = (CoordinatorLayout.LayoutParams) view3.getLayoutParams();
                    }
                    if (layoutParams == null || ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin <= 0) {
                        n.a aVar = new n.a(nVar);
                        aVar.g(0.0f);
                        aVar.e(0.0f);
                        n nVarA = aVar.a();
                        i iVar2 = this.k;
                        if (iVar2 != null) {
                            iVar2.setShapeAppearanceModel(nVarA);
                        }
                    }
                }
            } else {
                if (i13 != 1) {
                    throw new IllegalArgumentException(androidx.compose.foundation.b.p(i13, "Invalid sheet edge position value: ", ". Must be 0 or 1."));
                }
                this.f1324j = new c3.a(this, 0);
                if (nVar != null) {
                    WeakReference weakReference2 = this.f1333y;
                    if (weakReference2 != null && (view2 = (View) weakReference2.get()) != null && (view2.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
                        layoutParams = (CoordinatorLayout.LayoutParams) view2.getLayoutParams();
                    }
                    if (layoutParams == null || ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin <= 0) {
                        n.a aVar2 = new n.a(nVar);
                        aVar2.f(0.0f);
                        aVar2.d(0.0f);
                        n nVarA2 = aVar2.a();
                        i iVar3 = this.k;
                        if (iVar3 != null) {
                            iVar3.setShapeAppearanceModel(nVarA2);
                        }
                    }
                }
            }
        }
        if (this.f1326r == null) {
            this.f1326r = ViewDragHelper.create(coordinatorLayout, this.F);
        }
        int iP2 = this.f1324j.P(view);
        coordinatorLayout.onLayoutChild(view, i10);
        this.f1330v = coordinatorLayout.getWidth();
        this.f1331w = this.f1324j.Q(coordinatorLayout);
        this.f1329u = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f1332x = marginLayoutParams != null ? this.f1324j.h(marginLayoutParams) : 0;
        int i14 = this.f1325q;
        if (i14 == 1 || i14 == 2) {
            iP = iP2 - this.f1324j.P(view);
        } else if (i14 != 3) {
            if (i14 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f1325q);
            }
            iP = this.f1324j.L();
        }
        ViewCompat.offsetLeftAndRight(view, iP);
        if (this.f1334z == null && (i11 = this.A) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i11)) != null) {
            this.f1334z = new WeakReference(viewFindViewById);
        }
        for (e eVar : this.E) {
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        a aVar = (a) parcelable;
        if (aVar.getSuperState() != null) {
            super.onRestoreInstanceState(coordinatorLayout, view, aVar.getSuperState());
        }
        int i10 = aVar.f1335j;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f1325q = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        return new a(super.onSaveInstanceState(coordinatorLayout, view), (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f1325q == 1 && actionMasked == 0) {
            return true;
        }
        if (g()) {
            this.f1326r.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.B) != null) {
            velocityTracker.recycle();
            this.B = null;
        }
        if (this.B == null) {
            this.B = VelocityTracker.obtain();
        }
        this.B.addMovement(motionEvent);
        if (g() && actionMasked == 2 && !this.f1327s && g() && Math.abs(this.D - motionEvent.getX()) > this.f1326r.getTouchSlop()) {
            this.f1326r.captureChildView(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f1327s;
    }

    public SideSheetBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.n = new c3.d(this);
        this.p = true;
        this.f1325q = 5;
        this.f1328t = 0.1f;
        this.A = -1;
        this.E = new LinkedHashSet();
        this.F = new c(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SideSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_backgroundTint)) {
            this.l = x2.d.a(context, typedArrayObtainStyledAttributes, R$styleable.SideSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_shapeAppearance)) {
            this.m = n.c(context, attributeSet, 0, H).a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SideSheetBehavior_Layout_coplanarSiblingViewId, -1);
            this.A = resourceId;
            WeakReference weakReference = this.f1334z;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f1334z = null;
            WeakReference weakReference2 = this.f1333y;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1 && view.isLaidOut()) {
                    view.requestLayout();
                }
            }
        }
        n nVar = this.m;
        if (nVar != null) {
            i iVar = new i(nVar);
            this.k = iVar;
            iVar.n(context);
            ColorStateList colorStateList = this.l;
            if (colorStateList != null) {
                this.k.r(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
                this.k.setTint(typedValue.data);
            }
        }
        this.o = typedArrayObtainStyledAttributes.getDimension(R$styleable.SideSheetBehavior_Layout_android_elevation, -1.0f);
        this.p = typedArrayObtainStyledAttributes.getBoolean(R$styleable.SideSheetBehavior_Layout_behavior_draggable, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
