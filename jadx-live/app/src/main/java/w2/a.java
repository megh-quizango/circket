package w2;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import s2.i0;
import x2.d;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a extends AppCompatRadioButton {
    public static final int l = R$style.Widget_MaterialComponents_CompoundButton_RadioButton;
    public static final int[][] m = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f3953j;
    public boolean k;

    public a(@NonNull Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f3953j == null) {
            int iB = m2.a.b(this, androidx.appcompat.R.attr.colorControlActivated);
            int iB2 = m2.a.b(this, R$attr.colorOnSurface);
            int iB3 = m2.a.b(this, R$attr.colorSurface);
            this.f3953j = new ColorStateList(m, new int[]{m2.a.d(1.0f, iB3, iB), m2.a.d(0.54f, iB3, iB2), m2.a.d(0.38f, iB3, iB2), m2.a.d(0.38f, iB3, iB2)});
        }
        return this.f3953j;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.k && CompoundButtonCompat.getButtonTintList(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.k = z10;
        if (z10) {
            CompoundButtonCompat.setButtonTintList(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.setButtonTintList(this, null);
        }
    }

    public a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        int i11 = l;
        super(i3.a.a(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayD = i0.d(context2, attributeSet, R$styleable.MaterialRadioButton, i10, i11, new int[0]);
        if (typedArrayD.hasValue(R$styleable.MaterialRadioButton_buttonTint)) {
            CompoundButtonCompat.setButtonTintList(this, d.a(context2, typedArrayD, R$styleable.MaterialRadioButton_buttonTint));
        }
        this.k = typedArrayD.getBoolean(R$styleable.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayD.recycle();
    }
}
