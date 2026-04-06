package de.hdodenhof.circleimageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.compose.foundation.b;
import androidx.core.view.ViewCompat;
import b3.w;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class CircleImageView extends ImageView {
    public static final ImageView.ScaleType D = ImageView.ScaleType.CENTER_CROP;
    public static final Bitmap.Config E = Bitmap.Config.ARGB_8888;
    public boolean A;
    public boolean B;
    public boolean C;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f1841j;
    public final RectF k;
    public final Matrix l;
    public final Paint m;
    public final Paint n;
    public final Paint o;
    public int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1842q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1843r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bitmap f1844s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public BitmapShader f1845t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1846u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f1847v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f1848w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1849x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorFilter f1850y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f1851z;

    public CircleImageView(Context context) {
        super(context);
        this.f1841j = new RectF();
        this.k = new RectF();
        this.l = new Matrix();
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        this.p = ViewCompat.MEASURED_STATE_MASK;
        this.f1842q = 0;
        this.f1843r = 0;
        a();
    }

    public final void a() {
        super.setScaleType(D);
        this.f1851z = true;
        setOutlineProvider(new w(this, 2));
        if (this.A) {
            c();
            this.A = false;
        }
    }

    public final void b() {
        Bitmap bitmap = null;
        if (this.C) {
            this.f1844s = null;
        } else {
            Drawable drawable = getDrawable();
            if (drawable != null) {
                if (drawable instanceof BitmapDrawable) {
                    bitmap = ((BitmapDrawable) drawable).getBitmap();
                } else {
                    try {
                        boolean z10 = drawable instanceof ColorDrawable;
                        Bitmap.Config config = E;
                        Bitmap bitmapCreateBitmap = z10 ? Bitmap.createBitmap(2, 2, config) : Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), config);
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                        drawable.draw(canvas);
                        bitmap = bitmapCreateBitmap;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            this.f1844s = bitmap;
        }
        c();
    }

    public final void c() {
        float fWidth;
        float fA;
        int i10;
        if (!this.f1851z) {
            this.A = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        if (this.f1844s == null) {
            invalidate();
            return;
        }
        Bitmap bitmap = this.f1844s;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.f1845t = new BitmapShader(bitmap, tileMode, tileMode);
        Paint paint = this.m;
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setShader(this.f1845t);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint2 = this.n;
        paint2.setStyle(style);
        paint2.setAntiAlias(true);
        paint2.setColor(this.p);
        paint2.setStrokeWidth(this.f1842q);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint3 = this.o;
        paint3.setStyle(style2);
        paint3.setAntiAlias(true);
        paint3.setColor(this.f1843r);
        this.f1847v = this.f1844s.getHeight();
        this.f1846u = this.f1844s.getWidth();
        int iMin = Math.min((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        float paddingLeft = ((r1 - iMin) / 2.0f) + getPaddingLeft();
        float paddingTop = ((r2 - iMin) / 2.0f) + getPaddingTop();
        float f = iMin;
        RectF rectF = new RectF(paddingLeft, paddingTop, paddingLeft + f, f + paddingTop);
        RectF rectF2 = this.k;
        rectF2.set(rectF);
        this.f1849x = Math.min((rectF2.height() - this.f1842q) / 2.0f, (rectF2.width() - this.f1842q) / 2.0f);
        RectF rectF3 = this.f1841j;
        rectF3.set(rectF2);
        if (!this.B && (i10 = this.f1842q) > 0) {
            float f8 = i10 - 1.0f;
            rectF3.inset(f8, f8);
        }
        this.f1848w = Math.min(rectF3.height() / 2.0f, rectF3.width() / 2.0f);
        if (paint != null) {
            paint.setColorFilter(this.f1850y);
        }
        Matrix matrix = this.l;
        matrix.set(null);
        float fA2 = 0.0f;
        if (rectF3.height() * this.f1846u > rectF3.width() * this.f1847v) {
            fWidth = rectF3.height() / this.f1847v;
            fA = 0.0f;
            fA2 = b.a(this.f1846u, fWidth, rectF3.width(), 0.5f);
        } else {
            fWidth = rectF3.width() / this.f1846u;
            fA = b.a(this.f1847v, fWidth, rectF3.height(), 0.5f);
        }
        matrix.setScale(fWidth, fWidth);
        matrix.postTranslate(((int) (fA2 + 0.5f)) + rectF3.left, ((int) (fA + 0.5f)) + rectF3.top);
        this.f1845t.setLocalMatrix(matrix);
        invalidate();
    }

    public int getBorderColor() {
        return this.p;
    }

    public int getBorderWidth() {
        return this.f1842q;
    }

    public int getCircleBackgroundColor() {
        return this.f1843r;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.f1850y;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return D;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.C) {
            super.onDraw(canvas);
            return;
        }
        if (this.f1844s == null) {
            return;
        }
        int i10 = this.f1843r;
        RectF rectF = this.f1841j;
        if (i10 != 0) {
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.f1848w, this.o);
        }
        canvas.drawCircle(rectF.centerX(), rectF.centerY(), this.f1848w, this.m);
        if (this.f1842q > 0) {
            RectF rectF2 = this.k;
            canvas.drawCircle(rectF2.centerX(), rectF2.centerY(), this.f1849x, this.n);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        c();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.C) {
            return super.onTouchEvent(motionEvent);
        }
        float x3 = motionEvent.getX();
        float y3 = motionEvent.getY();
        if (!this.k.isEmpty()) {
            if (Math.pow(y3 - r2.centerY(), 2.0d) + Math.pow(x3 - r2.centerX(), 2.0d) > Math.pow(this.f1849x, 2.0d)) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z10) {
        if (z10) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(@ColorInt int i10) {
        if (i10 == this.p) {
            return;
        }
        this.p = i10;
        this.n.setColor(i10);
        invalidate();
    }

    public void setBorderOverlay(boolean z10) {
        if (z10 == this.B) {
            return;
        }
        this.B = z10;
        c();
    }

    public void setBorderWidth(int i10) {
        if (i10 == this.f1842q) {
            return;
        }
        this.f1842q = i10;
        c();
    }

    public void setCircleBackgroundColor(@ColorInt int i10) {
        if (i10 == this.f1843r) {
            return;
        }
        this.f1843r = i10;
        this.o.setColor(i10);
        invalidate();
    }

    public void setCircleBackgroundColorResource(@ColorRes int i10) {
        setCircleBackgroundColor(getContext().getResources().getColor(i10));
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.f1850y) {
            return;
        }
        this.f1850y = colorFilter;
        Paint paint = this.m;
        if (paint != null) {
            paint.setColorFilter(colorFilter);
        }
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z10) {
        if (this.C == z10) {
            return;
        }
        this.C = z10;
        b();
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        b();
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        b();
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i10) {
        super.setImageResource(i10);
        b();
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        b();
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        c();
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        c();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == D) {
            return;
        }
        throw new IllegalArgumentException("ScaleType " + scaleType + " not supported.");
    }

    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CircleImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1841j = new RectF();
        this.k = new RectF();
        this.l = new Matrix();
        this.m = new Paint();
        this.n = new Paint();
        this.o = new Paint();
        this.p = ViewCompat.MEASURED_STATE_MASK;
        this.f1842q = 0;
        this.f1843r = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CircleImageView, i10, 0);
        this.f1842q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.CircleImageView_civ_border_width, 0);
        this.p = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_border_color, ViewCompat.MEASURED_STATE_MASK);
        this.B = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CircleImageView_civ_border_overlay, false);
        this.f1843r = typedArrayObtainStyledAttributes.getColor(R$styleable.CircleImageView_civ_circle_background_color, 0);
        typedArrayObtainStyledAttributes.recycle();
        a();
    }
}
