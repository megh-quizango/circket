package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.animation.core.AnimationConstants;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.GravityCompat;
import androidx.customview.view.AbsSavedState;
import b3.i;
import b3.n;
import c2.c;
import c2.e;
import c2.f;
import c2.g;
import c2.h;
import com.bumptech.glide.d;
import com.google.android.material.R$animator;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import s2.i0;
import s2.k0;
import s2.o0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.AttachedBehavior {
    public static final int G = R$style.Widget_MaterialComponents_BottomAppBar;
    public static final int H = R$attr.motionDurationLong2;
    public static final int I = R$attr.motionEasingEmphasizedInterpolator;
    public Behavior A;
    public int B;
    public int C;
    public int D;
    public final c2.b E;
    public final c F;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f1127j;
    public final i k;
    public AnimatorSet l;
    public AnimatorSet m;
    public int n;
    public int o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f1128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f1131t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f1135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f1136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1137z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AbsSavedState {
        public static final Parcelable.Creator<a> CREATOR = new b();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1140j;
        public boolean k;

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f1140j);
            parcel.writeInt(this.k ? 1 : 0);
        }

        public a(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1140j = parcel.readInt();
            this.k = parcel.readInt() != 0;
        }
    }

    public BottomAppBar(@NonNull Context context) {
        this(context, null);
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.B;
    }

    private int getFabAlignmentAnimationDuration() {
        return p9.a.G(getContext(), H, AnimationConstants.DefaultDurationMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return h(this.n);
    }

    private float getFabTranslationY() {
        if (this.p == 1) {
            return -getTopEdgeTreatment().m;
        }
        return f() != null ? (-((getMeasuredHeight() + getBottomInset()) - r0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.C;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public h getTopEdgeTreatment() {
        return (h) this.k.k.f861a.f870i;
    }

    public static void o(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        layoutParams.anchorGravity = 17;
        int i10 = bottomAppBar.p;
        if (i10 == 1) {
            layoutParams.anchorGravity = 49;
        }
        if (i10 == 0) {
            layoutParams.anchorGravity |= 80;
        }
    }

    public final View f() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int g(ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11 = 0;
        if (this.f1130s != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean z11 = getLayoutDirection() == 1;
        int measuredWidth = z11 ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.LayoutParams) && (((Toolbar.LayoutParams) childAt.getLayoutParams()).gravity & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK) == 8388611) {
                measuredWidth = z11 ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = z11 ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = z11 ? this.C : -this.D;
        if (getNavigationIcon() == null) {
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R$dimen.m3_bottomappbar_horizontal_padding);
            if (!z11) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
            i11 = dimensionPixelOffset;
        }
        return measuredWidth - ((right + i13) + i11);
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.k.k.f;
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m;
    }

    public int getFabAlignmentMode() {
        return this.n;
    }

    @Px
    public int getFabAlignmentModeEndMargin() {
        return this.f1129r;
    }

    public int getFabAnchorMode() {
        return this.p;
    }

    public int getFabAnimationMode() {
        return this.o;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().k;
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f960j;
    }

    public boolean getHideOnScroll() {
        return this.f1132u;
    }

    public int getMenuAlignmentMode() {
        return this.f1130s;
    }

    public final float h(int i10) {
        boolean z10 = getLayoutDirection() == 1;
        if (i10 != 1) {
            return 0.0f;
        }
        View viewF = f();
        int i11 = z10 ? this.D : this.C;
        return ((getMeasuredWidth() / 2) - ((this.f1129r == -1 || viewF == null) ? this.f1128q + i11 : ((viewF.getMeasuredWidth() / 2) + this.f1129r) + i11)) * (z10 ? -1 : 1);
    }

    public final boolean i() {
        View viewF = f();
        FloatingActionButton floatingActionButton = viewF instanceof FloatingActionButton ? (FloatingActionButton) viewF : null;
        return floatingActionButton != null && floatingActionButton.j();
    }

    public final void j(int i10, boolean z10) {
        if (!isLaidOut()) {
            this.f1136y = false;
            return;
        }
        AnimatorSet animatorSet = this.m;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!i()) {
            i10 = 0;
            z10 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        int i11 = 2;
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - g(actionMenuView, i10, z10)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new f(this, actionMenuView, i10, z10));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.m = animatorSet3;
        animatorSet3.addListener(new c2.b(this, i11));
        this.m.start();
    }

    public final void k() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.m != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (i()) {
            n(actionMenuView, this.n, this.f1137z, false);
        } else {
            n(actionMenuView, 0, false, false);
        }
    }

    public final void l() {
        getTopEdgeTreatment().n = getFabTranslationX();
        this.k.s((this.f1137z && i() && this.p == 1) ? 1.0f : 0.0f);
        View viewF = f();
        if (viewF != null) {
            viewF.setTranslationY(getFabTranslationY());
            viewF.setTranslationX(getFabTranslationX());
        }
    }

    public final void m(int i10) {
        float f = i10;
        if (f != getTopEdgeTreatment().l) {
            getTopEdgeTreatment().l = f;
            this.k.invalidateSelf();
        }
    }

    public final void n(ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        g gVar = new g(this, actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(gVar);
        } else {
            gVar.run();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d.k0(this, this.k);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            AnimatorSet animatorSet = this.m;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.l;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            l();
            View viewF = f();
            if (viewF != null && viewF.isLaidOut()) {
                viewF.post(new c2.a(viewF, 0));
            }
        }
        k();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.n = aVar.f1140j;
        this.f1137z = aVar.k;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f1140j = this.n;
        aVar.k = this.f1137z;
        return aVar;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        this.k.setTintList(colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f) {
        if (f != getCradleVerticalOffset()) {
            getTopEdgeTreatment().b(f);
            this.k.invalidateSelf();
            l();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        i iVar = this.k;
        iVar.q(f);
        int iJ = iVar.k.p - iVar.j();
        Behavior behavior = getBehavior();
        behavior.f1113t = iJ;
        if (behavior.f1112s == 1) {
            setTranslationY(behavior.o + iJ);
        }
    }

    public void setFabAlignmentMode(int i10) {
        int i11 = 1;
        this.f1136y = true;
        j(i10, this.f1137z);
        if (this.n != i10 && isLaidOut()) {
            AnimatorSet animatorSet = this.l;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (this.o == 1) {
                View viewF = f();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewF instanceof FloatingActionButton ? (FloatingActionButton) viewF : null, "translationX", h(i10));
                objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                arrayList.add(objectAnimatorOfFloat);
            } else {
                View viewF2 = f();
                FloatingActionButton floatingActionButton = viewF2 instanceof FloatingActionButton ? (FloatingActionButton) viewF2 : null;
                if (floatingActionButton != null && !floatingActionButton.i()) {
                    floatingActionButton.h(new e(this, i10), true);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            animatorSet2.setInterpolator(p9.a.H(getContext(), I, y1.a.f4019a));
            this.l = animatorSet2;
            animatorSet2.addListener(new c2.b(this, i11));
            this.l.start();
        }
        this.n = i10;
    }

    public void setFabAlignmentModeEndMargin(@Px int i10) {
        if (this.f1129r != i10) {
            this.f1129r = i10;
            l();
        }
    }

    public void setFabAnchorMode(int i10) {
        this.p = i10;
        l();
        View viewF = f();
        if (viewF != null) {
            o(this, viewF);
            viewF.requestLayout();
            this.k.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i10) {
        this.o = i10;
    }

    public void setFabCornerSize(@Dimension float f) {
        if (f != getTopEdgeTreatment().o) {
            getTopEdgeTreatment().o = f;
            this.k.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f) {
        if (f != getFabCradleMargin()) {
            getTopEdgeTreatment().k = f;
            this.k.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f) {
        if (f != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f960j = f;
            this.k.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z10) {
        this.f1132u = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f1130s != i10) {
            this.f1130s = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                n(actionMenuView, this.n, i(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        if (drawable != null && this.f1127j != null) {
            drawable = DrawableCompat.wrap(drawable.mutate());
            drawable.setTint(this.f1127j.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(@ColorInt int i10) {
        this.f1127j = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.bottomAppBarStyle);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public Behavior getBehavior() {
        if (this.A == null) {
            this.A = new Behavior();
        }
        return this.A;
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {
        public int A;
        public final com.google.android.material.bottomappbar.a B;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final Rect f1138y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public WeakReference f1139z;

        public Behavior() {
            this.B = new com.google.android.material.bottomappbar.a(this);
            this.f1138y = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f1139z = new WeakReference(bottomAppBar);
            int i11 = BottomAppBar.G;
            View viewF = bottomAppBar.f();
            if (viewF != null && !viewF.isLaidOut()) {
                BottomAppBar.o(bottomAppBar, viewF);
                this.A = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) viewF.getLayoutParams())).bottomMargin;
                if (viewF instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewF;
                    if (bottomAppBar.p == 0 && bottomAppBar.f1131t) {
                        floatingActionButton.setElevation(0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R$animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R$animator.mtrl_fab_hide_motion_spec);
                    }
                    floatingActionButton.c(bottomAppBar.E);
                    floatingActionButton.d(new c2.b(bottomAppBar, 3));
                    floatingActionButton.e(bottomAppBar.F);
                }
                viewF.addOnLayoutChangeListener(this.B);
                bottomAppBar.l();
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i10);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i10);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view2, view3, i10, i11);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.B = new com.google.android.material.bottomappbar.a(this);
            this.f1138y = new Rect();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = G;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        i iVar = new i();
        this.k = iVar;
        this.f1136y = false;
        this.f1137z = true;
        this.E = new c2.b(this, 0);
        this.F = new c(this);
        Context context2 = getContext();
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.BottomAppBar, i10, i11, new int[0]);
        ColorStateList colorStateListA = x2.d.a(context2, typedArrayD, R$styleable.BottomAppBar_backgroundTint);
        if (typedArrayD.hasValue(R$styleable.BottomAppBar_navigationIconTint)) {
            setNavigationIconTint(typedArrayD.getColor(R$styleable.BottomAppBar_navigationIconTint, -1));
        }
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(R$styleable.BottomAppBar_elevation, 0);
        float dimensionPixelOffset = typedArrayD.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleMargin, 0);
        float dimensionPixelOffset2 = typedArrayD.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float dimensionPixelOffset3 = typedArrayD.getDimensionPixelOffset(R$styleable.BottomAppBar_fabCradleVerticalOffset, 0);
        this.n = typedArrayD.getInt(R$styleable.BottomAppBar_fabAlignmentMode, 0);
        this.o = typedArrayD.getInt(R$styleable.BottomAppBar_fabAnimationMode, 0);
        this.p = typedArrayD.getInt(R$styleable.BottomAppBar_fabAnchorMode, 1);
        this.f1131t = typedArrayD.getBoolean(R$styleable.BottomAppBar_removeEmbeddedFabElevation, true);
        this.f1130s = typedArrayD.getInt(R$styleable.BottomAppBar_menuAlignmentMode, 0);
        this.f1132u = typedArrayD.getBoolean(R$styleable.BottomAppBar_hideOnScroll, false);
        this.f1133v = typedArrayD.getBoolean(R$styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.f1134w = typedArrayD.getBoolean(R$styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.f1135x = typedArrayD.getBoolean(R$styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
        this.f1129r = typedArrayD.getDimensionPixelOffset(R$styleable.BottomAppBar_fabAlignmentModeEndMargin, -1);
        boolean z10 = typedArrayD.getBoolean(R$styleable.BottomAppBar_addElevationShadow, true);
        typedArrayD.recycle();
        this.f1128q = getResources().getDimensionPixelOffset(R$dimen.mtrl_bottomappbar_fabOffsetEndMode);
        h hVar = new h(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        n.a aVar = new n.a();
        aVar.f873i = hVar;
        iVar.setShapeAppearanceModel(aVar.a());
        if (z10) {
            iVar.v(2);
        } else {
            iVar.v(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        Paint.Style style = Paint.Style.FILL;
        iVar.t();
        iVar.n(context2);
        iVar.setTintList(colorStateListA);
        setElevation(dimensionPixelSize);
        setBackground(iVar);
        c cVar = new c(this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.Insets, i10, i11);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Insets_paddingBottomSystemWindowInsets, false);
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Insets_paddingLeftSystemWindowInsets, false);
        boolean z13 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.Insets_paddingRightSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        o0.b(this, new k0(z11, z12, z13, cVar));
    }
}
