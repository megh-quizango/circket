package com.makeramen.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.support.annotation.ColorInt;
import android.support.annotation.DimenRes;
import android.support.annotation.DrawableRes;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import java.util.HashSet;
import r4.b;
import r4.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class RoundedImageView extends ImageView {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Shader.TileMode f1689y = Shader.TileMode.CLAMP;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final ImageView.ScaleType[] f1690z = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f1691j;
    public Drawable k;
    public ColorStateList l;
    public float m;
    public ColorFilter n;
    public boolean o;
    public Drawable p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1692q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1693r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f1694s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f1695t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1696u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ImageView.ScaleType f1697v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Shader.TileMode f1698w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Shader.TileMode f1699x;

    public RoundedImageView(Context context) {
        super(context);
        this.f1691j = new float[]{0.0f, 0.0f, 0.0f, 0.0f};
        this.l = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.m = 0.0f;
        this.n = null;
        this.o = false;
        this.f1692q = false;
        this.f1693r = false;
        this.f1694s = false;
        Shader.TileMode tileMode = f1689y;
        this.f1698w = tileMode;
        this.f1699x = tileMode;
    }

    public static Shader.TileMode a(int i10) {
        if (i10 == 0) {
            return Shader.TileMode.CLAMP;
        }
        if (i10 == 1) {
            return Shader.TileMode.REPEAT;
        }
        if (i10 != 2) {
            return null;
        }
        return Shader.TileMode.MIRROR;
    }

    public final void b(float f, float f8, float f10, float f11) {
        float[] fArr = this.f1691j;
        if (fArr[0] == f && fArr[1] == f8 && fArr[2] == f11 && fArr[3] == f10) {
            return;
        }
        fArr[0] = f;
        fArr[1] = f8;
        fArr[3] = f10;
        fArr[2] = f11;
        e();
        d(false);
        invalidate();
    }

    public final void c(Drawable drawable, ImageView.ScaleType scaleType) {
        if (drawable == null) {
            return;
        }
        if (!(drawable instanceof b)) {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    c(layerDrawable.getDrawable(i10), scaleType);
                }
                return;
            }
            return;
        }
        b bVar = (b) drawable;
        Paint paint = bVar.f3078i;
        if (scaleType == null) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
        }
        if (bVar.f3083t != scaleType) {
            bVar.f3083t = scaleType;
            bVar.c();
        }
        float f = this.m;
        bVar.f3081r = f;
        paint.setStrokeWidth(f);
        ColorStateList colorStateListValueOf = this.l;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        bVar.f3082s = colorStateListValueOf;
        paint.setColor(colorStateListValueOf.getColorForState(bVar.getState(), ViewCompat.MEASURED_STATE_MASK));
        bVar.f3080q = this.f1693r;
        Shader.TileMode tileMode = this.f1698w;
        if (bVar.l != tileMode) {
            bVar.l = tileMode;
            bVar.n = true;
            bVar.invalidateSelf();
        }
        Shader.TileMode tileMode2 = this.f1699x;
        if (bVar.m != tileMode2) {
            bVar.m = tileMode2;
            bVar.n = true;
            bVar.invalidateSelf();
        }
        float[] fArr = this.f1691j;
        if (fArr != null) {
            float f8 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr[2];
            float f12 = fArr[3];
            HashSet hashSet = new HashSet(4);
            hashSet.add(Float.valueOf(f8));
            hashSet.add(Float.valueOf(f10));
            hashSet.add(Float.valueOf(f11));
            hashSet.add(Float.valueOf(f12));
            hashSet.remove(Float.valueOf(0.0f));
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("Multiple nonzero corner radii not yet supported.");
            }
            if (hashSet.isEmpty()) {
                bVar.o = 0.0f;
            } else {
                float fFloatValue = ((Float) hashSet.iterator().next()).floatValue();
                if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue) || fFloatValue < 0.0f) {
                    throw new IllegalArgumentException("Invalid radius value: " + fFloatValue);
                }
                bVar.o = fFloatValue;
            }
            boolean[] zArr = bVar.p;
            zArr[0] = f8 > 0.0f;
            zArr[1] = f10 > 0.0f;
            zArr[2] = f11 > 0.0f;
            zArr[3] = f12 > 0.0f;
        }
        Drawable drawable2 = this.p;
        if (drawable2 == null || !this.o) {
            return;
        }
        Drawable drawableMutate = drawable2.mutate();
        this.p = drawableMutate;
        if (this.f1692q) {
            drawableMutate.setColorFilter(this.n);
        }
    }

    public final void d(boolean z10) {
        if (this.f1694s) {
            if (z10) {
                this.k = b.a(this.k);
            }
            c(this.k, ImageView.ScaleType.FIT_XY);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        invalidate();
    }

    public final void e() {
        c(this.p, this.f1697v);
    }

    @ColorInt
    public int getBorderColor() {
        return this.l.getDefaultColor();
    }

    public ColorStateList getBorderColors() {
        return this.l;
    }

    public float getBorderWidth() {
        return this.m;
    }

    public float getCornerRadius() {
        return getMaxCornerRadius();
    }

    public float getMaxCornerRadius() {
        float fMax = 0.0f;
        for (float f : this.f1691j) {
            fMax = Math.max(f, fMax);
        }
        return fMax;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.f1697v;
    }

    public Shader.TileMode getTileModeX() {
        return this.f1698w;
    }

    public Shader.TileMode getTileModeY() {
        return this.f1699x;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        ColorDrawable colorDrawable = new ColorDrawable(i10);
        this.k = colorDrawable;
        setBackgroundDrawable(colorDrawable);
    }

    @Override // android.view.View
    @Deprecated
    public void setBackgroundDrawable(Drawable drawable) {
        this.k = drawable;
        d(true);
        super.setBackgroundDrawable(this.k);
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i10) {
        if (this.f1696u != i10) {
            this.f1696u = i10;
            Resources resources = getResources();
            Drawable drawable = null;
            if (resources != null) {
                int i11 = this.f1696u;
                if (i11 != 0) {
                    try {
                        drawable = resources.getDrawable(i11);
                    } catch (Exception e) {
                        Log.w("RoundedImageView", "Unable to find resource: " + this.f1696u, e);
                        this.f1696u = 0;
                    }
                }
                drawable = b.a(drawable);
            }
            this.k = drawable;
            setBackgroundDrawable(drawable);
        }
    }

    public void setBorderColor(@ColorInt int i10) {
        setBorderColor(ColorStateList.valueOf(i10));
    }

    public void setBorderWidth(@DimenRes int i10) {
        setBorderWidth(getResources().getDimension(i10));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.n != colorFilter) {
            this.n = colorFilter;
            this.f1692q = true;
            this.o = true;
            Drawable drawable = this.p;
            if (drawable != null) {
                Drawable drawableMutate = drawable.mutate();
                this.p = drawableMutate;
                if (this.f1692q) {
                    drawableMutate.setColorFilter(this.n);
                }
            }
            invalidate();
        }
    }

    public void setCornerRadius(float f) {
        b(f, f, f, f);
    }

    public void setCornerRadiusDimen(@DimenRes int i10) {
        float dimension = getResources().getDimension(i10);
        b(dimension, dimension, dimension, dimension);
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        b bVar;
        this.f1695t = 0;
        if (bitmap != null) {
            bVar = new b(bitmap);
        } else {
            int i10 = b.f3076u;
            bVar = null;
        }
        this.p = bVar;
        e();
        super.setImageDrawable(this.p);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        this.f1695t = 0;
        this.p = b.a(drawable);
        e();
        super.setImageDrawable(this.p);
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i10) {
        if (this.f1695t != i10) {
            this.f1695t = i10;
            Resources resources = getResources();
            Drawable drawable = null;
            if (resources != null) {
                int i11 = this.f1695t;
                if (i11 != 0) {
                    try {
                        drawable = resources.getDrawable(i11);
                    } catch (Exception e) {
                        Log.w("RoundedImageView", "Unable to find resource: " + this.f1695t, e);
                        this.f1695t = 0;
                    }
                }
                drawable = b.a(drawable);
            }
            this.p = drawable;
            e();
            super.setImageDrawable(this.p);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        setImageDrawable(getDrawable());
    }

    public void setOval(boolean z10) {
        this.f1693r = z10;
        e();
        d(false);
        invalidate();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (this.f1697v != scaleType) {
            this.f1697v = scaleType;
            switch (c.f3084a[scaleType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    super.setScaleType(ImageView.ScaleType.FIT_XY);
                    break;
                default:
                    super.setScaleType(scaleType);
                    break;
            }
            e();
            d(false);
            invalidate();
        }
    }

    public void setTileModeX(Shader.TileMode tileMode) {
        if (this.f1698w == tileMode) {
            return;
        }
        this.f1698w = tileMode;
        e();
        d(false);
        invalidate();
    }

    public void setTileModeY(Shader.TileMode tileMode) {
        if (this.f1699x == tileMode) {
            return;
        }
        this.f1699x = tileMode;
        e();
        d(false);
        invalidate();
    }

    public void setBorderColor(ColorStateList colorStateList) {
        if (this.l.equals(colorStateList)) {
            return;
        }
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        this.l = colorStateList;
        e();
        d(false);
        if (this.m > 0.0f) {
            invalidate();
        }
    }

    public void setBorderWidth(float f) {
        if (this.m == f) {
            return;
        }
        this.m = f;
        e();
        d(false);
        invalidate();
    }

    public RoundedImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundedImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f};
        this.f1691j = fArr;
        this.l = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.m = 0.0f;
        this.n = null;
        this.o = false;
        this.f1692q = false;
        this.f1693r = false;
        this.f1694s = false;
        Shader.TileMode tileMode = f1689y;
        this.f1698w = tileMode;
        this.f1699x = tileMode;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RoundedImageView, i10, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.RoundedImageView_android_scaleType, -1);
        if (i11 >= 0) {
            setScaleType(f1690z[i11]);
        } else {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundedImageView_riv_corner_radius, -1);
        fArr[0] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundedImageView_riv_corner_radius_top_left, -1);
        fArr[1] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundedImageView_riv_corner_radius_top_right, -1);
        fArr[2] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundedImageView_riv_corner_radius_bottom_right, -1);
        fArr[3] = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundedImageView_riv_corner_radius_bottom_left, -1);
        int length = fArr.length;
        boolean z10 = false;
        for (int i12 = 0; i12 < length; i12++) {
            float[] fArr2 = this.f1691j;
            if (fArr2[i12] < 0.0f) {
                fArr2[i12] = 0.0f;
            } else {
                z10 = true;
            }
        }
        if (!z10) {
            dimensionPixelSize = dimensionPixelSize < 0.0f ? 0.0f : dimensionPixelSize;
            int length2 = this.f1691j.length;
            for (int i13 = 0; i13 < length2; i13++) {
                this.f1691j[i13] = dimensionPixelSize;
            }
        }
        float dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.RoundedImageView_riv_border_width, -1);
        this.m = dimensionPixelSize2;
        if (dimensionPixelSize2 < 0.0f) {
            this.m = 0.0f;
        }
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(R$styleable.RoundedImageView_riv_border_color);
        this.l = colorStateList;
        if (colorStateList == null) {
            this.l = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        }
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RoundedImageView_riv_mutate_background, false);
        this.f1694s = z11;
        this.f1693r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RoundedImageView_riv_oval, false);
        int i14 = typedArrayObtainStyledAttributes.getInt(R$styleable.RoundedImageView_riv_tile_mode, -2);
        if (i14 != -2) {
            setTileModeX(a(i14));
            setTileModeY(a(i14));
        }
        int i15 = typedArrayObtainStyledAttributes.getInt(R$styleable.RoundedImageView_riv_tile_mode_x, -2);
        if (i15 != -2) {
            setTileModeX(a(i15));
        }
        int i16 = typedArrayObtainStyledAttributes.getInt(R$styleable.RoundedImageView_riv_tile_mode_y, -2);
        if (i16 != -2) {
            setTileModeY(a(i16));
        }
        e();
        d(true);
        if (z11) {
            super.setBackgroundDrawable(this.k);
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
