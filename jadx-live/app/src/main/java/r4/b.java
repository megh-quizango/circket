package r4;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f3076u = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f3077a = new RectF();
    public final RectF b = new RectF();
    public final RectF c;
    public final Bitmap d;
    public final Paint e;
    public final int f;
    public final int g;
    public final RectF h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f3078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Matrix f3079j;
    public final RectF k;
    public Shader.TileMode l;
    public Shader.TileMode m;
    public boolean n;
    public float o;
    public final boolean[] p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f3082s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView.ScaleType f3083t;

    public b(Bitmap bitmap) {
        RectF rectF = new RectF();
        this.c = rectF;
        this.h = new RectF();
        this.f3079j = new Matrix();
        this.k = new RectF();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.l = tileMode;
        this.m = tileMode;
        this.n = true;
        this.o = 0.0f;
        this.p = new boolean[]{true, true, true, true};
        this.f3080q = false;
        this.f3081r = 0.0f;
        this.f3082s = ColorStateList.valueOf(ViewCompat.MEASURED_STATE_MASK);
        this.f3083t = ImageView.ScaleType.FIT_CENTER;
        this.d = bitmap;
        int width = bitmap.getWidth();
        this.f = width;
        int height = bitmap.getHeight();
        this.g = height;
        rectF.set(0.0f, 0.0f, width, height);
        Paint paint = new Paint();
        this.e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f3078i = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f3082s.getColorForState(getState(), ViewCompat.MEASURED_STATE_MASK));
        paint2.setStrokeWidth(this.f3081r);
    }

    public static Drawable a(Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        if (drawable == null || (drawable instanceof b)) {
            return drawable;
        }
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            for (int i10 = 0; i10 < numberOfLayers; i10++) {
                layerDrawable.setDrawableByLayerId(layerDrawable.getId(i10), a(layerDrawable.getDrawable(i10)));
            }
            return layerDrawable;
        }
        if (drawable instanceof BitmapDrawable) {
            bitmapCreateBitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            try {
                bitmapCreateBitmap = Bitmap.createBitmap(Math.max(drawable.getIntrinsicWidth(), 2), Math.max(drawable.getIntrinsicHeight(), 2), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
            } catch (Exception e) {
                e.printStackTrace();
                Log.w("RoundedDrawable", "Failed to create bitmap from drawable!");
                bitmapCreateBitmap = null;
            }
        }
        return bitmapCreateBitmap != null ? new b(bitmapCreateBitmap) : drawable;
    }

    public final void b(Canvas canvas) {
        boolean[] zArr = this.p;
        for (boolean z10 : zArr) {
            if (z10) {
                if (this.o == 0.0f) {
                    return;
                }
                RectF rectF = this.b;
                float f = rectF.left;
                float f8 = rectF.top;
                float fWidth = rectF.width() + f;
                float fHeight = rectF.height() + f8;
                float f10 = this.o;
                boolean z11 = zArr[0];
                Paint paint = this.e;
                RectF rectF2 = this.k;
                if (!z11) {
                    rectF2.set(f, f8, f + f10, f8 + f10);
                    canvas.drawRect(rectF2, paint);
                }
                if (!zArr[1]) {
                    rectF2.set(fWidth - f10, f8, fWidth, f10);
                    canvas.drawRect(rectF2, paint);
                }
                if (!zArr[2]) {
                    rectF2.set(fWidth - f10, fHeight - f10, fWidth, fHeight);
                    canvas.drawRect(rectF2, paint);
                }
                if (zArr[3]) {
                    return;
                }
                rectF2.set(f, fHeight - f10, f10 + f, fHeight);
                canvas.drawRect(rectF2, paint);
                return;
            }
        }
    }

    public final void c() {
        float fWidth;
        float fA;
        int i10 = a.f3075a[this.f3083t.ordinal()];
        int i11 = this.g;
        int i12 = this.f;
        RectF rectF = this.f3077a;
        Matrix matrix = this.f3079j;
        RectF rectF2 = this.h;
        if (i10 == 1) {
            rectF2.set(rectF);
            float f = this.f3081r;
            rectF2.inset(f / 2.0f, f / 2.0f);
            matrix.reset();
            matrix.setTranslate((int) a5.a.a(rectF2.width(), i12, 0.5f, 0.5f), (int) a5.a.a(rectF2.height(), i11, 0.5f, 0.5f));
        } else if (i10 != 2) {
            RectF rectF3 = this.c;
            if (i10 == 3) {
                matrix.reset();
                float fMin = (((float) i12) > rectF.width() || ((float) i11) > rectF.height()) ? Math.min(rectF.width() / i12, rectF.height() / i11) : 1.0f;
                float fWidth2 = (int) (((rectF.width() - (i12 * fMin)) * 0.5f) + 0.5f);
                float fHeight = (int) (((rectF.height() - (i11 * fMin)) * 0.5f) + 0.5f);
                matrix.setScale(fMin, fMin);
                matrix.postTranslate(fWidth2, fHeight);
                rectF2.set(rectF3);
                matrix.mapRect(rectF2);
                float f8 = this.f3081r;
                rectF2.inset(f8 / 2.0f, f8 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i10 == 5) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.END);
                matrix.mapRect(rectF2);
                float f10 = this.f3081r;
                rectF2.inset(f10 / 2.0f, f10 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i10 == 6) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.START);
                matrix.mapRect(rectF2);
                float f11 = this.f3081r;
                rectF2.inset(f11 / 2.0f, f11 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else if (i10 != 7) {
                rectF2.set(rectF3);
                matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
                matrix.mapRect(rectF2);
                float f12 = this.f3081r;
                rectF2.inset(f12 / 2.0f, f12 / 2.0f);
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            } else {
                rectF2.set(rectF);
                float f13 = this.f3081r;
                rectF2.inset(f13 / 2.0f, f13 / 2.0f);
                matrix.reset();
                matrix.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
            }
        } else {
            rectF2.set(rectF);
            float f14 = this.f3081r;
            rectF2.inset(f14 / 2.0f, f14 / 2.0f);
            matrix.reset();
            float fA2 = 0.0f;
            if (rectF2.height() * i12 > rectF2.width() * i11) {
                fWidth = rectF2.height() / i11;
                fA = 0.0f;
                fA2 = androidx.compose.foundation.b.a(i12, fWidth, rectF2.width(), 0.5f);
            } else {
                fWidth = rectF2.width() / i12;
                fA = androidx.compose.foundation.b.a(i11, fWidth, rectF2.height(), 0.5f);
            }
            matrix.setScale(fWidth, fWidth);
            float f15 = (int) (fA2 + 0.5f);
            float f16 = this.f3081r;
            matrix.postTranslate((f16 / 2.0f) + f15, (f16 / 2.0f) + ((int) (fA + 0.5f)));
        }
        this.b.set(rectF2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f8;
        float f10;
        boolean z10 = this.n;
        Paint paint = this.e;
        if (z10) {
            BitmapShader bitmapShader = new BitmapShader(this.d, this.l, this.m);
            Shader.TileMode tileMode = this.l;
            Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
            if (tileMode == tileMode2 && this.m == tileMode2) {
                bitmapShader.setLocalMatrix(this.f3079j);
            }
            paint.setShader(bitmapShader);
            this.n = false;
        }
        boolean z11 = this.f3080q;
        RectF rectF = this.h;
        Paint paint2 = this.f3078i;
        RectF rectF2 = this.b;
        if (z11) {
            if (this.f3081r <= 0.0f) {
                canvas.drawOval(rectF2, paint);
                return;
            } else {
                canvas.drawOval(rectF2, paint);
                canvas.drawOval(rectF, paint2);
                return;
            }
        }
        boolean[] zArr = this.p;
        for (boolean z12 : zArr) {
            if (z12) {
                float f11 = this.o;
                if (this.f3081r <= 0.0f) {
                    canvas.drawRoundRect(rectF2, f11, f11, paint);
                    b(canvas);
                    return;
                }
                canvas.drawRoundRect(rectF2, f11, f11, paint);
                canvas.drawRoundRect(rectF, f11, f11, paint2);
                b(canvas);
                for (boolean z13 : zArr) {
                    if (z13) {
                        if (this.o == 0.0f) {
                            return;
                        }
                        float f12 = rectF2.left;
                        float f13 = rectF2.top;
                        float fWidth = rectF2.width() + f12;
                        float fHeight = rectF2.height() + f13;
                        float f14 = this.o;
                        float f15 = this.f3081r / 2.0f;
                        if (zArr[0]) {
                            canvas2 = canvas;
                            f = f12;
                            f8 = f13;
                        } else {
                            canvas2 = canvas;
                            canvas2.drawLine(f12 - f15, f13, f12 + f14, f13, paint2);
                            f8 = f13;
                            canvas2.drawLine(f12, f8 - f15, f12, f8 + f14, paint2);
                            f = f12;
                        }
                        if (!zArr[1]) {
                            float f16 = f8;
                            canvas2.drawLine((fWidth - f14) - f15, f16, fWidth, f8, paint2);
                            canvas2.drawLine(fWidth, f16 - f15, fWidth, f16 + f14, paint2);
                            fWidth = fWidth;
                        }
                        if (zArr[2]) {
                            f10 = fHeight;
                        } else {
                            canvas2.drawLine((fWidth - f14) - f15, fHeight, fWidth + f15, fHeight, paint2);
                            canvas2.drawLine(fWidth, fHeight - f14, fWidth, fHeight, paint2);
                            f10 = fHeight;
                        }
                        if (zArr[3]) {
                            return;
                        }
                        float f17 = f10;
                        canvas2.drawLine(f - f15, f10, f + f14, f17, paint2);
                        canvas2.drawLine(f, f10 - f14, f, f17, paint2);
                        return;
                    }
                }
                return;
            }
        }
        canvas.drawRect(rectF2, paint);
        if (this.f3081r > 0.0f) {
            canvas.drawRect(rectF, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.e.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.e.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f3082s.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3077a.set(rect);
        c();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState = this.f3082s.getColorForState(iArr, 0);
        Paint paint = this.f3078i;
        if (paint.getColor() == colorForState) {
            return super.onStateChange(iArr);
        }
        paint.setColor(colorForState);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        this.e.setAlpha(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.e.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setDither(boolean z10) {
        this.e.setDither(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setFilterBitmap(boolean z10) {
        this.e.setFilterBitmap(z10);
        invalidateSelf();
    }
}
