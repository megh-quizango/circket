package v2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.activity.BackEventCompat;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import b3.n;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.NavigationMenuView;
import s2.a0;
import s2.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class y extends a0 implements u2.b {
    public static final int[] I = {R.attr.state_checked};
    public static final int[] J = {-16842910};
    public static final int K = R$style.Widget_Design_NavigationView;
    public boolean A;
    public int B;
    public final boolean C;
    public final int D;
    public final b3.v E;
    public final u2.k F;
    public final u2.f G;
    public final t H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final s2.n f3883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final s2.o f3884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public w f3885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3886t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int[] f3887u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public SupportMenuInflater f3888v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final v f3889w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3890x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3891y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3892z;

    public y(@NonNull Context context) {
        this(context, null);
    }

    private MenuInflater getMenuInflater() {
        if (this.f3888v == null) {
            this.f3888v = new SupportMenuInflater(getContext());
        }
        return this.f3888v;
    }

    @Override // u2.b
    public final void a() {
        i();
        this.F.b();
        if (!this.C || this.B == 0) {
            return;
        }
        this.B = 0;
        h(getWidth(), getHeight());
    }

    @Override // u2.b
    public final void b(BackEventCompat backEventCompat) {
        i();
        this.F.f = backEventCompat;
    }

    @Override // u2.b
    public final void c(BackEventCompat backEventCompat) {
        int i10 = ((DrawerLayout.LayoutParams) i().second).gravity;
        u2.k kVar = this.F;
        if (kVar.f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = kVar.f;
        kVar.f = backEventCompat;
        if (backEventCompat2 != null) {
            kVar.d(i10, backEventCompat.getProgress(), backEventCompat.getSwipeEdge() == 0);
        }
        if (this.C) {
            this.B = y1.a.c(0, this.D, kVar.f3758a.getInterpolation(backEventCompat.getProgress()));
            h(getWidth(), getHeight());
        }
    }

    @Override // u2.b
    public final void d() {
        Pair pairI = i();
        DrawerLayout drawerLayout = (DrawerLayout) pairI.first;
        u2.k kVar = this.F;
        BackEventCompat backEventCompat = kVar.f;
        kVar.f = null;
        if (backEventCompat == null || Build.VERSION.SDK_INT < 34) {
            drawerLayout.closeDrawer(this);
            return;
        }
        int i10 = ((DrawerLayout.LayoutParams) pairI.second).gravity;
        int i11 = b.f3816a;
        kVar.c(backEventCompat, i10, new j3.c(1, drawerLayout, this), new com.onesignal.inAppMessages.internal.display.impl.j(drawerLayout, 5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        b3.v vVar = this.E;
        Path path = vVar.e;
        if (!vVar.b() || path.isEmpty()) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // s2.a0
    public final void e(WindowInsetsCompat windowInsetsCompat) {
        s2.o oVar = this.f3884r;
        oVar.getClass();
        int systemWindowInsetTop = windowInsetsCompat.getSystemWindowInsetTop();
        if (oVar.J != systemWindowInsetTop) {
            oVar.J = systemWindowInsetTop;
            int i10 = (oVar.k.getChildCount() <= 0 && oVar.H) ? oVar.J : 0;
            NavigationMenuView navigationMenuView = oVar.f3223j;
            navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
        }
        NavigationMenuView navigationMenuView2 = oVar.f3223j;
        navigationMenuView2.setPadding(0, navigationMenuView2.getPaddingTop(), 0, windowInsetsCompat.getSystemWindowInsetBottom());
        ViewCompat.dispatchApplyWindowInsets(oVar.k, windowInsetsCompat);
    }

    public final ColorStateList f(int i10) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i10, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateList = AppCompatResources.getColorStateList(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true)) {
            return null;
        }
        int i11 = typedValue.data;
        int defaultColor = colorStateList.getDefaultColor();
        int[] iArr = I;
        int[] iArr2 = FrameLayout.EMPTY_STATE_SET;
        int[] iArr3 = J;
        return new ColorStateList(new int[][]{iArr3, iArr, iArr2}, new int[]{colorStateList.getColorForState(iArr3, defaultColor), i11, defaultColor});
    }

    public final InsetDrawable g(TintTypedArray tintTypedArray, ColorStateList colorStateList) {
        b3.i iVar = new b3.i(b3.n.a(getContext(), tintTypedArray.getResourceId(R$styleable.NavigationView_itemShapeAppearance, 0), tintTypedArray.getResourceId(R$styleable.NavigationView_itemShapeAppearanceOverlay, 0)).a());
        iVar.r(colorStateList);
        return new InsetDrawable((Drawable) iVar, tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetStart, 0), tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetTop, 0), tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetEnd, 0), tintTypedArray.getDimensionPixelSize(R$styleable.NavigationView_itemShapeInsetBottom, 0));
    }

    @VisibleForTesting
    public u2.k getBackHelper() {
        return this.F;
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.f3884r.o.b;
    }

    @Px
    public int getDividerInsetEnd() {
        return this.f3884r.D;
    }

    @Px
    public int getDividerInsetStart() {
        return this.f3884r.C;
    }

    public int getHeaderCount() {
        return this.f3884r.k.getChildCount();
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.f3884r.f3230w;
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.f3884r.f3232y;
    }

    @Dimension
    public int getItemIconPadding() {
        return this.f3884r.A;
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.f3884r.f3229v;
    }

    public int getItemMaxLines() {
        return this.f3884r.I;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.f3884r.f3228u;
    }

    @Px
    public int getItemVerticalPadding() {
        return this.f3884r.f3233z;
    }

    @NonNull
    public Menu getMenu() {
        return this.f3883q;
    }

    @Px
    public int getSubheaderInsetEnd() {
        return this.f3884r.F;
    }

    @Px
    public int getSubheaderInsetStart() {
        return this.f3884r.E;
    }

    public final void h(int i10, int i11) {
        if ((getParent() instanceof DrawerLayout) && (getLayoutParams() instanceof DrawerLayout.LayoutParams)) {
            if ((this.B > 0 || this.C) && (getBackground() instanceof b3.i)) {
                boolean z10 = Gravity.getAbsoluteGravity(((DrawerLayout.LayoutParams) getLayoutParams()).gravity, getLayoutDirection()) == 3;
                b3.i iVar = (b3.i) getBackground();
                b3.n nVar = iVar.k.f861a;
                nVar.getClass();
                n.a aVar = new n.a(nVar);
                aVar.c(this.B);
                if (z10) {
                    aVar.f(0.0f);
                    aVar.d(0.0f);
                } else {
                    aVar.g(0.0f);
                    aVar.e(0.0f);
                }
                b3.n nVarA = aVar.a();
                iVar.setShapeAppearanceModel(nVarA);
                b3.v vVar = this.E;
                vVar.c = nVarA;
                vVar.c();
                vVar.a(this);
                vVar.d = new RectF(0.0f, 0.0f, i10, i11);
                vVar.c();
                vVar.a(this);
                vVar.b = true;
                vVar.a(this);
            }
        }
    }

    public final Pair i() {
        ViewParent parent = getParent();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((parent instanceof DrawerLayout) && (layoutParams instanceof DrawerLayout.LayoutParams)) {
            return new Pair((DrawerLayout) parent, (DrawerLayout.LayoutParams) layoutParams);
        }
        throw new IllegalStateException("NavigationView back progress requires the direct parent view to be a DrawerLayout.");
    }

    @Override // s2.a0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bumptech.glide.d.l0(this);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            u2.f fVar = this.G;
            if (fVar.f3761a != null) {
                DrawerLayout drawerLayout = (DrawerLayout) parent;
                t tVar = this.H;
                drawerLayout.removeDrawerListener(tVar);
                drawerLayout.addDrawerListener(tVar);
                if (drawerLayout.isDrawerOpen(this)) {
                    fVar.a(true);
                }
            }
        }
    }

    @Override // s2.a0, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f3889w);
        ViewParent parent = getParent();
        if (parent instanceof DrawerLayout) {
            ((DrawerLayout) parent).removeDrawerListener(this.H);
        }
        this.G.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int i12 = this.f3886t;
        if (mode == Integer.MIN_VALUE) {
            i10 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i10), i12), 1073741824);
        } else if (mode == 0) {
            i10 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        }
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.getSuperState());
        this.f3883q.restorePresenterStates(aVar.f3893j);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        Bundle bundle = new Bundle();
        aVar.f3893j = bundle;
        this.f3883q.savePresenterStates(bundle);
        return aVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        h(i10, i11);
    }

    public void setBottomInsetScrimEnabled(boolean z10) {
        this.f3891y = z10;
    }

    public void setCheckedItem(@IdRes int i10) {
        MenuItem menuItemFindItem = this.f3883q.findItem(i10);
        if (menuItemFindItem != null) {
            this.f3884r.o.b((MenuItemImpl) menuItemFindItem);
        }
    }

    public void setDividerInsetEnd(@Px int i10) {
        s2.o oVar = this.f3884r;
        oVar.D = i10;
        oVar.a();
    }

    public void setDividerInsetStart(@Px int i10) {
        s2.o oVar = this.f3884r;
        oVar.C = i10;
        oVar.a();
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        com.bumptech.glide.d.j0(this, f);
    }

    public void setEndInsetScrimEnabled(boolean z10) {
        this.A = z10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public void setForceCompatClippingEnabled(boolean z10) {
        b3.v vVar = this.E;
        if (z10 != vVar.f882a) {
            vVar.f882a = z10;
            vVar.a(this);
        }
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        s2.o oVar = this.f3884r;
        oVar.f3230w = drawable;
        oVar.c();
    }

    public void setItemBackgroundResource(@DrawableRes int i10) {
        setItemBackground(getContext().getDrawable(i10));
    }

    public void setItemHorizontalPadding(@Dimension int i10) {
        s2.o oVar = this.f3884r;
        oVar.f3232y = i10;
        oVar.c();
    }

    public void setItemHorizontalPaddingResource(@DimenRes int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        s2.o oVar = this.f3884r;
        oVar.f3232y = dimensionPixelSize;
        oVar.c();
    }

    public void setItemIconPadding(@Dimension int i10) {
        s2.o oVar = this.f3884r;
        oVar.A = i10;
        oVar.c();
    }

    public void setItemIconPaddingResource(int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        s2.o oVar = this.f3884r;
        oVar.A = dimensionPixelSize;
        oVar.c();
    }

    public void setItemIconSize(@Dimension int i10) {
        s2.o oVar = this.f3884r;
        if (oVar.B != i10) {
            oVar.B = i10;
            oVar.G = true;
            oVar.c();
        }
    }

    public void setItemIconTintList(@Nullable ColorStateList colorStateList) {
        s2.o oVar = this.f3884r;
        oVar.f3229v = colorStateList;
        oVar.c();
    }

    public void setItemMaxLines(int i10) {
        s2.o oVar = this.f3884r;
        oVar.I = i10;
        oVar.c();
    }

    public void setItemTextAppearance(@StyleRes int i10) {
        s2.o oVar = this.f3884r;
        oVar.f3226s = i10;
        oVar.c();
    }

    public void setItemTextAppearanceActiveBoldEnabled(boolean z10) {
        s2.o oVar = this.f3884r;
        oVar.f3227t = z10;
        oVar.c();
    }

    public void setItemTextColor(@Nullable ColorStateList colorStateList) {
        s2.o oVar = this.f3884r;
        oVar.f3228u = colorStateList;
        oVar.c();
    }

    public void setItemVerticalPadding(@Px int i10) {
        s2.o oVar = this.f3884r;
        oVar.f3233z = i10;
        oVar.c();
    }

    public void setItemVerticalPaddingResource(@DimenRes int i10) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(i10);
        s2.o oVar = this.f3884r;
        oVar.f3233z = dimensionPixelSize;
        oVar.c();
    }

    public void setNavigationItemSelectedListener(@Nullable w wVar) {
        this.f3885s = wVar;
    }

    @Override // android.view.View
    public void setOverScrollMode(int i10) {
        super.setOverScrollMode(i10);
        s2.o oVar = this.f3884r;
        if (oVar != null) {
            oVar.L = i10;
            NavigationMenuView navigationMenuView = oVar.f3223j;
            if (navigationMenuView != null) {
                navigationMenuView.setOverScrollMode(i10);
            }
        }
    }

    public void setStartInsetScrimEnabled(boolean z10) {
        this.f3892z = z10;
    }

    public void setSubheaderInsetEnd(@Px int i10) {
        s2.o oVar = this.f3884r;
        oVar.F = i10;
        oVar.b();
    }

    public void setSubheaderInsetStart(@Px int i10) {
        s2.o oVar = this.f3884r;
        oVar.E = i10;
        oVar.b();
    }

    public void setTopInsetScrimEnabled(boolean z10) {
        this.f3890x = z10;
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a extends AbsSavedState {
        public static final Parcelable.Creator<a> CREATOR = new x();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Bundle f3893j;

        public a(@NonNull Parcel parcel, @Nullable ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f3893j = parcel.readBundle(classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeBundle(this.f3893j);
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public y(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.navigationViewStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v13 */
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
    public y(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        b3.v xVar;
        ColorStateList colorStateListF;
        int i11;
        ?? r82;
        int i12 = K;
        super(i3.a.a(context, attributeSet, i10, i12), attributeSet, i10);
        s2.o oVar = new s2.o();
        this.f3884r = oVar;
        this.f3887u = new int[2];
        this.f3890x = true;
        this.f3891y = true;
        this.f3892z = true;
        this.A = true;
        this.B = 0;
        if (Build.VERSION.SDK_INT >= 33) {
            xVar = new b3.y(this);
        } else {
            xVar = new b3.x(this);
        }
        this.E = xVar;
        this.F = new u2.k(this);
        this.G = new u2.f(this);
        this.H = new t(this);
        Context context2 = getContext();
        s2.n nVar = new s2.n(context2);
        this.f3883q = nVar;
        int[] iArr = R$styleable.NavigationView;
        i0.a(context2, attributeSet, i10, i12);
        i0.b(context2, attributeSet, iArr, i10, i12, new int[0]);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context2, attributeSet, iArr, i10, i12);
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_android_background)) {
            setBackground(tintTypedArrayObtainStyledAttributes.getDrawable(R$styleable.NavigationView_android_background));
        }
        int dimensionPixelSize = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_drawerLayoutCornerSize, 0);
        this.B = dimensionPixelSize;
        this.C = dimensionPixelSize == 0;
        this.D = getResources().getDimensionPixelSize(R$dimen.m3_navigation_drawer_layout_corner_size);
        Drawable background = getBackground();
        ColorStateList colorStateListA = o2.c.a(background);
        if (background == null || colorStateListA != null) {
            b3.i iVar = new b3.i(b3.n.c(context2, attributeSet, i10, i12).a());
            if (colorStateListA != null) {
                iVar.r(colorStateListA);
            }
            iVar.n(context2);
            setBackground(iVar);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_elevation)) {
            setElevation(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_elevation, 0));
        }
        setFitsSystemWindows(tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.NavigationView_android_fitsSystemWindows, false));
        this.f3886t = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_android_maxWidth, 0);
        ColorStateList colorStateList = tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_subheaderColor) ? tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.NavigationView_subheaderColor) : null;
        int resourceId = tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_subheaderTextAppearance) ? tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationView_subheaderTextAppearance, 0) : 0;
        if (resourceId == 0 && colorStateList == null) {
            colorStateList = f(R.attr.textColorSecondary);
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemIconTint)) {
            colorStateListF = tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.NavigationView_itemIconTint);
        } else {
            colorStateListF = f(R.attr.textColorSecondary);
        }
        int resourceId2 = tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemTextAppearance) ? tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationView_itemTextAppearance, 0) : 0;
        boolean z10 = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.NavigationView_itemTextAppearanceActiveBoldEnabled, true);
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemIconSize)) {
            setItemIconSize(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_itemIconSize, 0));
        }
        ColorStateList colorStateList2 = tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemTextColor) ? tintTypedArrayObtainStyledAttributes.getColorStateList(R$styleable.NavigationView_itemTextColor) : null;
        if (resourceId2 == 0 && colorStateList2 == null) {
            colorStateList2 = f(R.attr.textColorPrimary);
        }
        Drawable drawable = tintTypedArrayObtainStyledAttributes.getDrawable(R$styleable.NavigationView_itemBackground);
        if (drawable == null && (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemShapeAppearance) || tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemShapeAppearanceOverlay))) {
            drawable = g(tintTypedArrayObtainStyledAttributes, x2.d.b(getContext(), tintTypedArrayObtainStyledAttributes, R$styleable.NavigationView_itemShapeFillColor));
            ColorStateList colorStateListB = x2.d.b(context2, tintTypedArrayObtainStyledAttributes, R$styleable.NavigationView_itemRippleColor);
            if (colorStateListB != null) {
                oVar.f3231x = new RippleDrawable(y2.a.c(colorStateListB), null, g(tintTypedArrayObtainStyledAttributes, null));
                oVar.c();
            }
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemHorizontalPadding)) {
            i11 = 0;
            setItemHorizontalPadding(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_itemHorizontalPadding, 0));
        } else {
            i11 = 0;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_itemVerticalPadding)) {
            setItemVerticalPadding(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_itemVerticalPadding, i11));
        }
        setDividerInsetStart(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_dividerInsetStart, i11));
        setDividerInsetEnd(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_dividerInsetEnd, i11));
        setSubheaderInsetStart(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_subheaderInsetStart, i11));
        setSubheaderInsetEnd(tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_subheaderInsetEnd, i11));
        setTopInsetScrimEnabled(tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.NavigationView_topInsetScrimEnabled, this.f3890x));
        setBottomInsetScrimEnabled(tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.NavigationView_bottomInsetScrimEnabled, this.f3891y));
        setStartInsetScrimEnabled(tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.NavigationView_startInsetScrimEnabled, this.f3892z));
        setEndInsetScrimEnabled(tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.NavigationView_endInsetScrimEnabled, this.A));
        int dimensionPixelSize2 = tintTypedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.NavigationView_itemIconPadding, 0);
        setItemMaxLines(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.NavigationView_itemMaxLines, 1));
        nVar.setCallback(new u(this));
        oVar.n = 1;
        oVar.initForMenu(context2, nVar);
        if (resourceId != 0) {
            oVar.f3224q = resourceId;
            oVar.b();
        }
        oVar.f3225r = colorStateList;
        oVar.b();
        oVar.f3229v = colorStateListF;
        oVar.c();
        int overScrollMode = getOverScrollMode();
        oVar.L = overScrollMode;
        NavigationMenuView navigationMenuView = oVar.f3223j;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(overScrollMode);
        }
        if (resourceId2 != 0) {
            oVar.f3226s = resourceId2;
            oVar.c();
        }
        oVar.f3227t = z10;
        oVar.c();
        oVar.f3228u = colorStateList2;
        oVar.c();
        oVar.f3230w = drawable;
        oVar.c();
        oVar.A = dimensionPixelSize2;
        oVar.c();
        nVar.addMenuPresenter(oVar);
        addView((View) oVar.getMenuView(this));
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_menu)) {
            r82 = 0;
            int resourceId3 = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationView_menu, 0);
            s2.q qVar = oVar.o;
            if (qVar != null) {
                qVar.c = true;
            }
            getMenuInflater().inflate(resourceId3, nVar);
            s2.q qVar2 = oVar.o;
            if (qVar2 != null) {
                qVar2.c = false;
            }
            oVar.updateMenuView(false);
        } else {
            r82 = 0;
        }
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.NavigationView_headerLayout)) {
            oVar.k.addView(oVar.p.inflate(tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.NavigationView_headerLayout, r82), oVar.k, (boolean) r82));
            NavigationMenuView navigationMenuView2 = oVar.f3223j;
            navigationMenuView2.setPadding(r82, r82, r82, navigationMenuView2.getPaddingBottom());
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        this.f3889w = new v(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f3889w);
    }

    public void setCheckedItem(@NonNull MenuItem menuItem) {
        MenuItem menuItemFindItem = this.f3883q.findItem(menuItem.getItemId());
        if (menuItemFindItem != null) {
            this.f3884r.o.b((MenuItemImpl) menuItemFindItem);
            return;
        }
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }
}
