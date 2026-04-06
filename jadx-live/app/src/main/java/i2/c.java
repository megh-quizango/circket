package i2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.widget.CompoundButtonCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$drawable;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import s2.i0;
import s2.o0;
import x2.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class c extends AppCompatCheckBox {
    public static final int D = R$style.Widget_MaterialComponents_CompoundButton_CheckBox;
    public static final int[] E = {R$attr.state_indeterminate};
    public static final int[] F;
    public static final int[][] G;
    public static final int H;
    public CompoundButton.OnCheckedChangeListener A;
    public final AnimatedVectorDrawableCompat B;
    public final a C;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashSet f2321j;
    public final LinkedHashSet k;
    public ColorStateList l;
    public boolean m;
    public boolean n;
    public boolean o;
    public CharSequence p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Drawable f2322q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f2323r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f2324s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ColorStateList f2325t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ColorStateList f2326u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public PorterDuff.Mode f2327v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2328w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int[] f2329x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2330y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f2331z;

    static {
        int i10 = R$attr.state_error;
        F = new int[]{i10};
        G = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        H = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public c(Context context) {
        this(context, null);
    }

    @NonNull
    private String getButtonStateDescription() {
        int i10 = this.f2328w;
        return i10 == 1 ? getResources().getString(R$string.mtrl_checkbox_state_description_checked) : i10 == 0 ? getResources().getString(R$string.mtrl_checkbox_state_description_unchecked) : getResources().getString(R$string.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.l == null) {
            int iB = m2.a.b(this, androidx.appcompat.R.attr.colorControlActivated);
            int iB2 = m2.a.b(this, androidx.appcompat.R.attr.colorError);
            int iB3 = m2.a.b(this, R$attr.colorSurface);
            int iB4 = m2.a.b(this, R$attr.colorOnSurface);
            this.l = new ColorStateList(G, new int[]{m2.a.d(1.0f, iB3, iB2), m2.a.d(1.0f, iB3, iB), m2.a.d(0.54f, iB3, iB4), m2.a.d(0.38f, iB3, iB4), m2.a.d(0.38f, iB3, iB4)});
        }
        return this.l;
    }

    @Nullable
    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.f2325t;
        return colorStateList != null ? colorStateList : super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void a() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawableMutate = this.f2322q;
        ColorStateList colorStateList3 = this.f2325t;
        PorterDuff.Mode buttonTintMode = CompoundButtonCompat.getButtonTintMode(this);
        Drawable drawableMutate2 = null;
        if (drawableMutate == null) {
            drawableMutate = null;
        } else if (colorStateList3 != null) {
            drawableMutate = DrawableCompat.wrap(drawableMutate).mutate();
            if (buttonTintMode != null) {
                drawableMutate.setTintMode(buttonTintMode);
            }
        }
        this.f2322q = drawableMutate;
        Drawable drawable = this.f2323r;
        ColorStateList colorStateList4 = this.f2326u;
        PorterDuff.Mode mode = this.f2327v;
        if (drawable != null) {
            if (colorStateList4 != null) {
                drawableMutate2 = DrawableCompat.wrap(drawable).mutate();
                if (mode != null) {
                    drawableMutate2.setTintMode(mode);
                }
            } else {
                drawableMutate2 = drawable;
            }
        }
        this.f2323r = drawableMutate2;
        if (this.f2324s) {
            AnimatedVectorDrawableCompat animatedVectorDrawableCompat = this.B;
            if (animatedVectorDrawableCompat != null) {
                a aVar = this.C;
                animatedVectorDrawableCompat.unregisterAnimationCallback(aVar);
                animatedVectorDrawableCompat.registerAnimationCallback(aVar);
            }
            Drawable drawable2 = this.f2322q;
            if ((drawable2 instanceof AnimatedStateListDrawable) && animatedVectorDrawableCompat != null) {
                ((AnimatedStateListDrawable) drawable2).addTransition(R$id.checked, R$id.unchecked, animatedVectorDrawableCompat, false);
                ((AnimatedStateListDrawable) this.f2322q).addTransition(R$id.indeterminate, R$id.unchecked, animatedVectorDrawableCompat, false);
            }
        }
        Drawable drawable3 = this.f2322q;
        if (drawable3 != null && (colorStateList2 = this.f2325t) != null) {
            drawable3.setTintList(colorStateList2);
        }
        Drawable drawable4 = this.f2323r;
        if (drawable4 != null && (colorStateList = this.f2326u) != null) {
            drawable4.setTintList(colorStateList);
        }
        Drawable drawable5 = this.f2322q;
        Drawable drawable6 = this.f2323r;
        if (drawable5 == null) {
            drawable5 = drawable6;
        } else if (drawable6 != null) {
            int intrinsicWidth = drawable6.getIntrinsicWidth();
            if (intrinsicWidth == -1) {
                intrinsicWidth = drawable5.getIntrinsicWidth();
            }
            int intrinsicHeight = drawable6.getIntrinsicHeight();
            if (intrinsicHeight == -1) {
                intrinsicHeight = drawable5.getIntrinsicHeight();
            }
            if (intrinsicWidth > drawable5.getIntrinsicWidth() || intrinsicHeight > drawable5.getIntrinsicHeight()) {
                float f = intrinsicWidth / intrinsicHeight;
                if (f >= drawable5.getIntrinsicWidth() / drawable5.getIntrinsicHeight()) {
                    int intrinsicWidth2 = drawable5.getIntrinsicWidth();
                    intrinsicHeight = (int) (intrinsicWidth2 / f);
                    intrinsicWidth = intrinsicWidth2;
                } else {
                    intrinsicHeight = drawable5.getIntrinsicHeight();
                    intrinsicWidth = (int) (f * intrinsicHeight);
                }
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable5, drawable6});
            layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
            layerDrawable.setLayerGravity(1, 17);
            drawable5 = layerDrawable;
        }
        super.setButtonDrawable(drawable5);
        refreshDrawableState();
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public Drawable getButtonDrawable() {
        return this.f2322q;
    }

    @Nullable
    public Drawable getButtonIconDrawable() {
        return this.f2323r;
    }

    @Nullable
    public ColorStateList getButtonIconTintList() {
        return this.f2326u;
    }

    @NonNull
    public PorterDuff.Mode getButtonIconTintMode() {
        return this.f2327v;
    }

    @Override // android.widget.CompoundButton
    @Nullable
    public ColorStateList getButtonTintList() {
        return this.f2325t;
    }

    public int getCheckedState() {
        return this.f2328w;
    }

    @Nullable
    public CharSequence getErrorAccessibilityLabel() {
        return this.p;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final boolean isChecked() {
        return this.f2328w == 1;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.m && this.f2325t == null && this.f2326u == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int[] iArrCopyOf;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, E);
        }
        if (this.o) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        int i11 = 0;
        while (true) {
            if (i11 >= iArrOnCreateDrawableState.length) {
                iArrCopyOf = Arrays.copyOf(iArrOnCreateDrawableState, iArrOnCreateDrawableState.length + 1);
                iArrCopyOf[iArrOnCreateDrawableState.length] = 16842912;
                break;
            }
            int i12 = iArrOnCreateDrawableState[i11];
            if (i12 == 16842912) {
                iArrCopyOf = iArrOnCreateDrawableState;
                break;
            }
            if (i12 == 0) {
                iArrCopyOf = (int[]) iArrOnCreateDrawableState.clone();
                iArrCopyOf[i11] = 16842912;
                break;
            }
            i11++;
        }
        this.f2329x = iArrCopyOf;
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable buttonDrawable;
        if (!this.n || !TextUtils.isEmpty(getText()) || (buttonDrawable = CompoundButtonCompat.getButtonDrawable(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - buttonDrawable.getIntrinsicWidth()) / 2) * (getLayoutDirection() == 1 ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = buttonDrawable.getBounds();
            getBackground().setHotspotBounds(bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && this.o) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.p));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        setCheckedState(bVar.f2320j);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f2320j = getCheckedState();
        return bVar;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i10) {
        setButtonDrawable(AppCompatResources.getDrawable(getContext(), i10));
    }

    public void setButtonIconDrawable(@Nullable Drawable drawable) {
        this.f2323r = drawable;
        a();
    }

    public void setButtonIconDrawableResource(@DrawableRes int i10) {
        setButtonIconDrawable(AppCompatResources.getDrawable(getContext(), i10));
    }

    public void setButtonIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.f2326u == colorStateList) {
            return;
        }
        this.f2326u = colorStateList;
        a();
    }

    public void setButtonIconTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f2327v == mode) {
            return;
        }
        this.f2327v = mode;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(@Nullable ColorStateList colorStateList) {
        if (this.f2325t == colorStateList) {
            return;
        }
        this.f2325t = colorStateList;
        a();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        a();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.n = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        AutofillManager autofillManager;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.f2328w != i10) {
            this.f2328w = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 30 && this.f2331z == null) {
                super.setStateDescription(getButtonStateDescription());
            }
            if (this.f2330y) {
                return;
            }
            this.f2330y = true;
            LinkedHashSet linkedHashSet = this.k;
            if (linkedHashSet != null) {
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (this.f2328w != 2 && (onCheckedChangeListener = this.A) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (i11 >= 26 && (autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class)) != null) {
                autofillManager.notifyValueChanged(this);
            }
            this.f2330y = false;
        }
    }

    public void setErrorAccessibilityLabel(@Nullable CharSequence charSequence) {
        this.p = charSequence;
    }

    public void setErrorAccessibilityLabelResource(@StringRes int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.o == z10) {
            return;
        }
        this.o = z10;
        refreshDrawableState();
        Iterator it = this.f2321j.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(@Nullable CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.A = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    @RequiresApi(30)
    public void setStateDescription(@Nullable CharSequence charSequence) {
        this.f2331z = charSequence;
        if (charSequence != null) {
            super.setStateDescription(charSequence);
        } else {
            if (Build.VERSION.SDK_INT < 30 || charSequence != null) {
                return;
            }
            super.setStateDescription(getButtonStateDescription());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.m = z10;
        if (z10) {
            CompoundButtonCompat.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.setButtonTintList(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    public c(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.checkboxStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(@Nullable Drawable drawable) {
        this.f2322q = drawable;
        this.f2324s = false;
        a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = D;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        this.f2321j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.B = AnimatedVectorDrawableCompat.create(getContext(), R$drawable.mtrl_checkbox_button_checked_unchecked);
        this.C = new a(this);
        Context context2 = getContext();
        this.f2322q = CompoundButtonCompat.getButtonDrawable(this);
        this.f2325t = getSuperButtonTintList();
        setSupportButtonTintList(null);
        int[] iArr = R$styleable.MaterialCheckBox;
        i0.a(context2, attributeSet, i10, i11);
        i0.b(context2, attributeSet, iArr, i10, i11, new int[0]);
        TintTypedArray tintTypedArrayObtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context2, attributeSet, iArr, i10, i11);
        this.f2323r = tintTypedArrayObtainStyledAttributes.getDrawable(R$styleable.MaterialCheckBox_buttonIcon);
        if (this.f2322q != null && x2.c.b(context2, R$attr.isMaterial3Theme, false)) {
            int resourceId = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCheckBox_android_button, 0);
            int resourceId2 = tintTypedArrayObtainStyledAttributes.getResourceId(R$styleable.MaterialCheckBox_buttonCompat, 0);
            if (resourceId == H && resourceId2 == 0) {
                super.setButtonDrawable((Drawable) null);
                this.f2322q = AppCompatResources.getDrawable(context2, R$drawable.mtrl_checkbox_button);
                this.f2324s = true;
                if (this.f2323r == null) {
                    this.f2323r = AppCompatResources.getDrawable(context2, R$drawable.mtrl_checkbox_button_icon);
                }
            }
        }
        this.f2326u = d.b(context2, tintTypedArrayObtainStyledAttributes, R$styleable.MaterialCheckBox_buttonIconTint);
        this.f2327v = o0.d(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.m = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialCheckBox_useMaterialThemeColors, false);
        this.n = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.o = tintTypedArrayObtainStyledAttributes.getBoolean(R$styleable.MaterialCheckBox_errorShown, false);
        this.p = tintTypedArrayObtainStyledAttributes.getText(R$styleable.MaterialCheckBox_errorAccessibilityLabel);
        if (tintTypedArrayObtainStyledAttributes.hasValue(R$styleable.MaterialCheckBox_checkedState)) {
            setCheckedState(tintTypedArrayObtainStyledAttributes.getInt(R$styleable.MaterialCheckBox_checkedState, 0));
        }
        tintTypedArrayObtainStyledAttributes.recycle();
        a();
    }
}
