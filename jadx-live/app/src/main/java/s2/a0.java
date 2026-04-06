package s2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a0 extends FrameLayout {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f3172j;
    public Rect k;
    public final Rect l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;

    public a0(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        int width = getWidth();
        int height = getHeight();
        if (this.k == null || this.f3172j == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        boolean z10 = this.m;
        Rect rect = this.l;
        if (z10) {
            rect.set(0, 0, width, this.k.top);
            this.f3172j.setBounds(rect);
            this.f3172j.draw(canvas);
        }
        if (this.n) {
            rect.set(0, height - this.k.bottom, width, height);
            this.f3172j.setBounds(rect);
            this.f3172j.draw(canvas);
        }
        if (this.o) {
            Rect rect2 = this.k;
            rect.set(0, rect2.top, rect2.left, height - rect2.bottom);
            this.f3172j.setBounds(rect);
            this.f3172j.draw(canvas);
        }
        if (this.p) {
            Rect rect3 = this.k;
            rect.set(width - rect3.right, rect3.top, width, height - rect3.bottom);
            this.f3172j.setBounds(rect);
            this.f3172j.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    public void e(WindowInsetsCompat windowInsetsCompat) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = this.f3172j;
        if (drawable != null) {
            drawable.setCallback(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = this.f3172j;
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public void setDrawBottomInsetForeground(boolean z10) {
        this.n = z10;
    }

    public void setDrawLeftInsetForeground(boolean z10) {
        this.o = z10;
    }

    public void setDrawRightInsetForeground(boolean z10) {
        this.p = z10;
    }

    public void setDrawTopInsetForeground(boolean z10) {
        this.m = z10;
    }

    public void setScrimInsetForeground(@Nullable Drawable drawable) {
        this.f3172j = drawable;
    }

    public a0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.l = new Rect();
        this.m = true;
        this.n = true;
        this.o = true;
        this.p = true;
        TypedArray typedArrayD = i0.d(context, attributeSet, R$styleable.ScrimInsetsFrameLayout, i10, R$style.Widget_Design_ScrimInsetsFrameLayout, new int[0]);
        this.f3172j = typedArrayD.getDrawable(R$styleable.ScrimInsetsFrameLayout_insetForeground);
        typedArrayD.recycle();
        setWillNotDraw(true);
        ViewCompat.setOnApplyWindowInsetsListener(this, new z(this, 0));
    }
}
