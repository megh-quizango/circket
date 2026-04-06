package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatDrawableManager;
import androidx.appcompat.widget.AppCompatImageHelper;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.TintableBackgroundView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TintableImageSourceView;
import b3.n;
import b3.u;
import c2.c;
import c2.d;
import c2.e;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.List;
import o3.x;
import q2.b;
import r2.j;
import r2.l;
import r2.o;
import r2.q;
import s2.i0;
import s2.o0;
import s2.p0;
import y1.h;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class FloatingActionButton extends p0 implements TintableBackgroundView, TintableImageSourceView, q2.a, u, CoordinatorLayout.AttachedBehavior {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1273z = R$style.Widget_Design_FloatingActionButton;
    public ColorStateList k;
    public PorterDuff.Mode l;
    public ColorStateList m;
    public PorterDuff.Mode n;
    public ColorStateList o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1274q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1275r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1276s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1277t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f1278u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Rect f1279v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final AppCompatImageHelper f1280w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final b f1281x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public q f1282y;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static abstract class a {
        public void a(FloatingActionButton floatingActionButton) {
        }

        public void b() {
        }
    }

    public FloatingActionButton(@NonNull Context context) {
        this(context, null);
    }

    private q getImpl() {
        if (this.f1282y == null) {
            this.f1282y = new q(this, new x(this, 4));
        }
        return this.f1282y;
    }

    public final void c(c2.b bVar) {
        q impl = getImpl();
        if (impl.f3064t == null) {
            impl.f3064t = new ArrayList();
        }
        impl.f3064t.add(bVar);
    }

    public final void d(c2.b bVar) {
        q impl = getImpl();
        if (impl.f3063s == null) {
            impl.f3063s = new ArrayList();
        }
        impl.f3063s.add(bVar);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
    }

    public final void e(c cVar) {
        q impl = getImpl();
        j jVar = new j(this, cVar);
        if (impl.f3065u == null) {
            impl.f3065u = new ArrayList();
        }
        impl.f3065u.add(jVar);
    }

    public final void f(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        int i10 = rect.left;
        Rect rect2 = this.f1278u;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final int g(int i10) {
        int i11 = this.f1274q;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        return i10 != -1 ? i10 != 1 ? resources.getDimensionPixelSize(R$dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R$dimen.design_fab_size_mini) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? g(1) : g(0);
    }

    @Override // android.widget.ImageButton, android.widget.ImageView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "com.google.android.material.floatingactionbutton.FloatingActionButton";
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.k;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.l;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    @NonNull
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().f3066v.getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f3059i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f3060j;
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().e;
    }

    @Px
    public int getCustomSize() {
        return this.f1274q;
    }

    public int getExpandedComponentIdHint() {
        return this.f1281x.c;
    }

    @Nullable
    public h getHideMotionSpec() {
        return getImpl().o;
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.o;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.o;
    }

    @NonNull
    public n getShapeAppearanceModel() {
        return (n) Preconditions.checkNotNull(getImpl().f3058a);
    }

    @Nullable
    public h getShowMotionSpec() {
        return getImpl().n;
    }

    public int getSize() {
        return this.p;
    }

    public int getSizeDimension() {
        return g(this.p);
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // androidx.core.view.TintableBackgroundView
    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.m;
    }

    @Override // androidx.core.widget.TintableImageSourceView
    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.n;
    }

    public boolean getUseCompatPadding() {
        return this.f1277t;
    }

    public final void h(e eVar, boolean z10) {
        q impl = getImpl();
        com.google.android.material.floatingactionbutton.a aVar = eVar == null ? null : new com.google.android.material.floatingactionbutton.a(this, eVar);
        FloatingActionButton floatingActionButton = impl.f3066v;
        FloatingActionButton floatingActionButton2 = impl.f3066v;
        if (floatingActionButton.getVisibility() == 0) {
            if (impl.f3062r == 1) {
                return;
            }
        } else if (impl.f3062r != 2) {
            return;
        }
        Animator animator = impl.m;
        if (animator != null) {
            animator.cancel();
        }
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton2.a(z10 ? 8 : 4, z10);
            if (aVar != null) {
                aVar.f1284a.a(aVar.b);
                return;
            }
            return;
        }
        h hVar = impl.o;
        AnimatorSet animatorSetB = hVar != null ? impl.b(hVar, 0.0f, 0.0f, 0.0f) : impl.c(0.0f, q.E, q.F, 0.4f, 0.4f);
        animatorSetB.addListener(new l(impl, z10, aVar));
        ArrayList arrayList = impl.f3064t;
        if (arrayList != null) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    public final boolean i() {
        q impl = getImpl();
        if (impl.f3066v.getVisibility() == 0) {
            if (impl.f3062r != 1) {
                return false;
            }
        } else if (impl.f3062r == 2) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        q impl = getImpl();
        if (impl.f3066v.getVisibility() != 0) {
            if (impl.f3062r != 2) {
                return false;
            }
        } else if (impl.f3062r == 1) {
            return false;
        }
        return true;
    }

    public final void k() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.m;
        if (colorStateList == null) {
            DrawableCompat.clearColorFilter(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.n;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(AppCompatDrawableManager.getPorterDuffColorFilter(colorForState, mode));
    }

    public final void l(d dVar, boolean z10) {
        q impl = getImpl();
        com.google.android.material.floatingactionbutton.a aVar = dVar == null ? null : new com.google.android.material.floatingactionbutton.a(this, dVar);
        FloatingActionButton floatingActionButton = impl.f3066v;
        Matrix matrix = impl.A;
        FloatingActionButton floatingActionButton2 = impl.f3066v;
        if (floatingActionButton.getVisibility() != 0) {
            if (impl.f3062r == 2) {
                return;
            }
        } else if (impl.f3062r != 1) {
            return;
        }
        Animator animator = impl.m;
        if (animator != null) {
            animator.cancel();
        }
        int i10 = 0;
        boolean z11 = impl.n == null;
        if (!floatingActionButton2.isLaidOut() || floatingActionButton2.isInEditMode()) {
            floatingActionButton.a(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
            if (aVar != null) {
                aVar.f1284a.b();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z11 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z11 ? 0.4f : 0.0f);
            float f = z11 ? 0.4f : 0.0f;
            impl.p = f;
            impl.a(f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
        }
        h hVar = impl.n;
        AnimatorSet animatorSetB = hVar != null ? impl.b(hVar, 1.0f, 1.0f, 1.0f) : impl.c(1.0f, q.C, q.D, 1.0f, 1.0f);
        animatorSetB.addListener(new j3.b(impl, z10, aVar));
        ArrayList arrayList = impl.f3063s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                animatorSetB.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetB.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q impl = getImpl();
        o oVar = impl.b;
        if (oVar != null) {
            com.bumptech.glide.d.k0(impl.f3066v, oVar);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().f3066v.getViewTreeObserver();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f1275r = (sizeDimension - this.f1276s) / 2;
        getImpl().i();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f1278u;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof e3.b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        e3.b bVar = (e3.b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        Bundle bundle = (Bundle) Preconditions.checkNotNull((Bundle) bVar.f1891j.get("expandableWidgetHelper"));
        b bVar2 = this.f1281x;
        bVar2.getClass();
        bVar2.b = bundle.getBoolean("expanded", false);
        bVar2.c = bundle.getInt("expandedComponentIdHint", 0);
        if (bVar2.b) {
            View view = bVar2.f2925a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).dispatchDependentViewsChanged(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        e3.b bVar = new e3.b(parcelableOnSaveInstanceState);
        b bVar2 = this.f1281x;
        bVar2.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar2.b);
        bundle.putInt("expandedComponentIdHint", bVar2.c);
        bVar.f1891j.put("expandableWidgetHelper", bundle);
        return bVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Rect rect = this.f1279v;
            f(rect);
            q qVar = this.f1282y;
            int i10 = -(qVar.f ? Math.max((qVar.k - qVar.f3066v.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i10, i10);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.k != colorStateList) {
            this.k = colorStateList;
            q impl = getImpl();
            o oVar = impl.b;
            if (oVar != null) {
                oVar.setTintList(colorStateList);
            }
            r2.e eVar = impl.d;
            if (eVar != null) {
                if (colorStateList != null) {
                    eVar.m = colorStateList.getColorForState(eVar.getState(), eVar.m);
                }
                eVar.p = colorStateList;
                eVar.n = true;
                eVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.l != mode) {
            this.l = mode;
            o oVar = getImpl().b;
            if (oVar != null) {
                oVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f) {
        q impl = getImpl();
        if (impl.h != f) {
            impl.h = f;
            impl.e(f, impl.f3059i, impl.f3060j);
        }
    }

    public void setCompatElevationResource(@DimenRes int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        q impl = getImpl();
        if (impl.f3059i != f) {
            impl.f3059i = f;
            impl.e(impl.h, f, impl.f3060j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f) {
        q impl = getImpl();
        if (impl.f3060j != f) {
            impl.f3060j = f;
            impl.e(impl.h, impl.f3059i, f);
        }
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(@Px int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.f1274q) {
            this.f1274q = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        o oVar = getImpl().b;
        if (oVar != null) {
            oVar.q(f);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f) {
            getImpl().f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(@IdRes int i10) {
        this.f1281x.c = i10;
    }

    public void setHideMotionSpec(@Nullable h hVar) {
        getImpl().o = hVar;
    }

    public void setHideMotionSpecResource(@AnimatorRes int i10) {
        setHideMotionSpec(h.b(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            q impl = getImpl();
            float f = impl.p;
            impl.p = f;
            Matrix matrix = impl.A;
            impl.a(f, matrix);
            impl.f3066v.setImageMatrix(matrix);
            if (this.m != null) {
                k();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i10) {
        this.f1280w.setImageResource(i10);
        k();
    }

    public void setMaxImageSize(int i10) {
        this.f1276s = i10;
        q impl = getImpl();
        if (impl.f3061q != i10) {
            impl.f3061q = i10;
            float f = impl.p;
            impl.p = f;
            Matrix matrix = impl.A;
            impl.a(f, matrix);
            impl.f3066v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(@ColorInt int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().f();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().f();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean z10) {
        q impl = getImpl();
        impl.g = z10;
        impl.i();
    }

    @Override // b3.u
    public void setShapeAppearanceModel(@NonNull n nVar) {
        getImpl().h(nVar);
    }

    public void setShowMotionSpec(@Nullable h hVar) {
        getImpl().n = hVar;
    }

    public void setShowMotionSpecResource(@AnimatorRes int i10) {
        setShowMotionSpec(h.b(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f1274q = 0;
        if (i10 != this.p) {
            this.p = i10;
            requestLayout();
        }
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // androidx.core.view.TintableBackgroundView
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.m != colorStateList) {
            this.m = colorStateList;
            k();
        }
    }

    @Override // androidx.core.widget.TintableImageSourceView
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.n != mode) {
            this.n = mode;
            k();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().g();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().g();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().g();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f1277t != z10) {
            this.f1277t = z10;
            getImpl().i();
        }
    }

    @Override // s2.p0, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Rect f1283j;
        public final boolean k;

        public BaseBehavior() {
            this.k = true;
        }

        public final boolean e(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams();
            if (!this.k || layoutParams.getAnchorId() != appBarLayout.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (this.f1283j == null) {
                this.f1283j = new Rect();
            }
            Rect rect = this.f1283j;
            s2.d.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.l(null, false);
            return true;
        }

        public final boolean f(View view, FloatingActionButton floatingActionButton) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams();
            if (!this.k || layoutParams.getAnchorId() != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.l(null, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f1278u;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.dodgeInsetEdges == 0) {
                layoutParams.dodgeInsetEdges = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                e(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.LayoutParams ? ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior : false) {
                    f(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            List<View> dependencies = coordinatorLayout.getDependencies(floatingActionButton);
            int size = dependencies.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                View view2 = dependencies.get(i12);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof CoordinatorLayout.LayoutParams ? ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior : false) && f(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (e(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(floatingActionButton, i10);
            Rect rect = floatingActionButton.f1278u;
            if (rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams();
                int i13 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin) {
                    i11 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin) {
                    i11 = -rect.top;
                }
                if (i11 != 0) {
                    ViewCompat.offsetTopAndBottom(floatingActionButton, i11);
                }
                if (i13 != 0) {
                    ViewCompat.offsetLeftAndRight(floatingActionButton, i13);
                }
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FloatingActionButton_Behavior_Layout);
            this.k = typedArrayObtainStyledAttributes.getBoolean(R$styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.floatingActionButtonStyle);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            q impl = getImpl();
            ColorStateList colorStateList2 = this.o;
            RippleDrawable rippleDrawable = impl.c;
            if (rippleDrawable != null) {
                rippleDrawable.setColor(y2.a.c(colorStateList2));
            } else if (rippleDrawable != null) {
                rippleDrawable.setTintList(y2.a.c(colorStateList2));
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        ColorStateList colorStateList;
        Drawable drawable;
        Drawable layerDrawable;
        int i11 = f1273z;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f1278u = new Rect();
        this.f1279v = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.FloatingActionButton, i10, i11, new int[0]);
        this.k = x2.d.a(context2, typedArrayD, R$styleable.FloatingActionButton_backgroundTint);
        this.l = o0.d(typedArrayD.getInt(R$styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.o = x2.d.a(context2, typedArrayD, R$styleable.FloatingActionButton_rippleColor);
        this.p = typedArrayD.getInt(R$styleable.FloatingActionButton_fabSize, -1);
        this.f1274q = typedArrayD.getDimensionPixelSize(R$styleable.FloatingActionButton_fabCustomSize, 0);
        int dimensionPixelSize = typedArrayD.getDimensionPixelSize(R$styleable.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayD.getDimension(R$styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayD.getDimension(R$styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = typedArrayD.getDimension(R$styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.f1277t = typedArrayD.getBoolean(R$styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayD.getDimensionPixelSize(R$styleable.FloatingActionButton_maxImageSize, 0));
        h hVarA = h.a(context2, typedArrayD, R$styleable.FloatingActionButton_showMotionSpec);
        h hVarA2 = h.a(context2, typedArrayD, R$styleable.FloatingActionButton_hideMotionSpec);
        n nVarA = n.d(context2, attributeSet, i10, i11, n.m).a();
        boolean z10 = typedArrayD.getBoolean(R$styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayD.getBoolean(R$styleable.FloatingActionButton_android_enabled, true));
        typedArrayD.recycle();
        AppCompatImageHelper appCompatImageHelper = new AppCompatImageHelper(this);
        this.f1280w = appCompatImageHelper;
        appCompatImageHelper.loadFromAttributes(attributeSet, i10);
        this.f1281x = new b(this);
        getImpl().h(nVarA);
        q impl = getImpl();
        ColorStateList colorStateList2 = this.k;
        PorterDuff.Mode mode = this.l;
        ColorStateList colorStateList3 = this.o;
        FloatingActionButton floatingActionButton = impl.f3066v;
        o oVar = new o((n) Preconditions.checkNotNull(impl.f3058a));
        impl.b = oVar;
        oVar.setTintList(colorStateList2);
        if (mode != null) {
            impl.b.setTintMode(mode);
        }
        impl.b.n(floatingActionButton.getContext());
        if (dimensionPixelSize > 0) {
            Context context3 = floatingActionButton.getContext();
            r2.e eVar = new r2.e((n) Preconditions.checkNotNull(impl.f3058a));
            int color = ContextCompat.getColor(context3, R$color.design_fab_stroke_top_outer_color);
            int color2 = ContextCompat.getColor(context3, R$color.design_fab_stroke_top_inner_color);
            colorStateList = colorStateList3;
            int color3 = ContextCompat.getColor(context3, R$color.design_fab_stroke_end_inner_color);
            int color4 = ContextCompat.getColor(context3, R$color.design_fab_stroke_end_outer_color);
            eVar.f3048i = color;
            eVar.f3049j = color2;
            eVar.k = color3;
            eVar.l = color4;
            float f = dimensionPixelSize;
            if (eVar.h != f) {
                eVar.h = f;
                eVar.b.setStrokeWidth(f * 1.3333f);
                eVar.n = true;
                eVar.invalidateSelf();
            }
            if (colorStateList2 != null) {
                eVar.m = colorStateList2.getColorForState(eVar.getState(), eVar.m);
            }
            eVar.p = colorStateList2;
            eVar.n = true;
            eVar.invalidateSelf();
            impl.d = eVar;
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) Preconditions.checkNotNull(impl.d), (Drawable) Preconditions.checkNotNull(impl.b)});
            drawable = null;
        } else {
            colorStateList = colorStateList3;
            drawable = null;
            impl.d = null;
            layerDrawable = impl.b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(y2.a.c(colorStateList), layerDrawable, drawable);
        impl.c = rippleDrawable;
        impl.e = rippleDrawable;
        getImpl().k = dimensionPixelSize2;
        q impl2 = getImpl();
        if (impl2.h != dimension) {
            impl2.h = dimension;
            impl2.e(dimension, impl2.f3059i, impl2.f3060j);
        }
        q impl3 = getImpl();
        if (impl3.f3059i != dimension2) {
            impl3.f3059i = dimension2;
            impl3.e(impl3.h, dimension2, impl3.f3060j);
        }
        q impl4 = getImpl();
        if (impl4.f3060j != dimension3) {
            impl4.f3060j = dimension3;
            impl4.e(impl4.h, impl4.f3059i, dimension3);
        }
        getImpl().n = hVarA;
        getImpl().o = hVarA2;
        getImpl().f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
