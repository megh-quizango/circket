package e0;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import androidx.core.graphics.PaintCompat;
import r.v;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class j {
    public static final Matrix B = new Matrix();
    public b A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f1866a;
    public a b;
    public int c;
    public RectF d;
    public RectF e;
    public Rect f;
    public RectF g;
    public RectF h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f1867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f1868j;
    public s.a k;
    public Bitmap l;
    public Canvas m;
    public Rect n;
    public s.a o;
    public Matrix p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float[] f1869q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bitmap f1870r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Bitmap f1871s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Canvas f1872t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Canvas f1873u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public s.a f1874v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public BlurMaskFilter f1875w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1876x = 0.0f;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RenderNode f1877y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public RenderNode f1878z;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1879a = 255;
        public b b = null;

        public final boolean a() {
            return this.b != null;
        }
    }

    public static Bitmap a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    public static boolean d(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    public final RectF b(RectF rectF, b bVar) {
        if (this.e == null) {
            this.e = new RectF();
        }
        if (this.g == null) {
            this.g = new RectF();
        }
        this.e.set(rectF);
        this.e.offsetTo(rectF.left + bVar.b, rectF.top + bVar.c);
        RectF rectF2 = this.e;
        float f = bVar.f1853a;
        rectF2.inset(-f, -f);
        this.g.set(rectF);
        this.e.union(this.g);
        return this.e;
    }

    public final void c() {
        float f;
        s.a aVar;
        if (this.f1866a == null || this.b == null || this.f1869q == null || this.d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int iA = v.a(this.c);
        if (iA == 0 || iA == 1) {
            this.f1866a.restore();
        } else {
            if (iA != 2) {
                if (iA == 3) {
                    if (this.f1877y == null) {
                        throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                    }
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 < 29) {
                        throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
                    }
                    this.f1866a.save();
                    Canvas canvas = this.f1866a;
                    float[] fArr = this.f1869q;
                    canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                    this.f1877y.endRecording();
                    if (this.b.a()) {
                        Canvas canvas2 = this.f1866a;
                        b bVar = this.b.b;
                        if (this.f1877y == null || this.f1878z == null) {
                            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
                        }
                        if (i10 < 31) {
                            throw new RuntimeException("RenderEffect is not supported on API level <31");
                        }
                        float[] fArr2 = this.f1869q;
                        float f8 = fArr2 != null ? fArr2[0] : 1.0f;
                        f = fArr2 != null ? fArr2[4] : 1.0f;
                        b bVar2 = this.A;
                        if (bVar2 == null || bVar.f1853a != bVar2.f1853a || bVar.b != bVar2.b || bVar.c != bVar2.c || bVar.d != bVar2.d) {
                            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(bVar.d, PorterDuff.Mode.SRC_IN));
                            float f10 = bVar.f1853a;
                            if (f10 > 0.0f) {
                                float f11 = ((f8 + f) * f10) / 2.0f;
                                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(f11, f11, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
                            }
                            this.f1878z.setRenderEffect(renderEffectCreateColorFilterEffect);
                            this.A = bVar;
                        }
                        RectF rectFB = b(this.d, bVar);
                        RectF rectF = new RectF(rectFB.left * f8, rectFB.top * f, rectFB.right * f8, rectFB.bottom * f);
                        this.f1878z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
                        RecordingCanvas recordingCanvasBeginRecording = this.f1878z.beginRecording((int) rectF.width(), (int) rectF.height());
                        recordingCanvasBeginRecording.translate((bVar.b * f8) + (-rectF.left), (bVar.c * f) + (-rectF.top));
                        recordingCanvasBeginRecording.drawRenderNode(this.f1877y);
                        this.f1878z.endRecording();
                        canvas2.save();
                        canvas2.translate(rectF.left, rectF.top);
                        canvas2.drawRenderNode(this.f1878z);
                        canvas2.restore();
                    }
                    this.f1866a.drawRenderNode(this.f1877y);
                    this.f1866a.restore();
                }
            } else {
                if (this.l == null) {
                    throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
                }
                if (this.b.a()) {
                    Canvas canvas3 = this.f1866a;
                    b bVar3 = this.b.b;
                    RectF rectF2 = this.d;
                    if (rectF2 == null || this.l == null) {
                        throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
                    }
                    RectF rectFB2 = b(rectF2, bVar3);
                    if (this.f == null) {
                        this.f = new Rect();
                    }
                    this.f.set((int) Math.floor(rectFB2.left), (int) Math.floor(rectFB2.top), (int) Math.ceil(rectFB2.right), (int) Math.ceil(rectFB2.bottom));
                    float[] fArr3 = this.f1869q;
                    float f12 = fArr3 != null ? fArr3[0] : 1.0f;
                    f = fArr3 != null ? fArr3[4] : 1.0f;
                    if (this.h == null) {
                        this.h = new RectF();
                    }
                    this.h.set(rectFB2.left * f12, rectFB2.top * f, rectFB2.right * f12, rectFB2.bottom * f);
                    if (this.f1867i == null) {
                        this.f1867i = new Rect();
                    }
                    this.f1867i.set(0, 0, Math.round(this.h.width()), Math.round(this.h.height()));
                    if (d(this.f1870r, this.h)) {
                        Bitmap bitmap = this.f1870r;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        Bitmap bitmap2 = this.f1871s;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        this.f1870r = a(this.h, Bitmap.Config.ARGB_8888);
                        this.f1871s = a(this.h, Bitmap.Config.ALPHA_8);
                        this.f1872t = new Canvas(this.f1870r);
                        this.f1873u = new Canvas(this.f1871s);
                    } else {
                        Canvas canvas4 = this.f1872t;
                        if (canvas4 == null || this.f1873u == null || (aVar = this.o) == null) {
                            throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
                        }
                        canvas4.drawRect(this.f1867i, aVar);
                        this.f1873u.drawRect(this.f1867i, this.o);
                    }
                    if (this.f1871s == null) {
                        throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
                    }
                    if (this.f1874v == null) {
                        this.f1874v = new s.a(1);
                    }
                    RectF rectF3 = this.d;
                    this.f1873u.drawBitmap(this.l, Math.round((rectF3.left - rectFB2.left) * f12), Math.round((rectF3.top - rectFB2.top) * f), (Paint) null);
                    if (this.f1875w == null || this.f1876x != bVar3.f1853a) {
                        float f13 = ((f12 + f) * bVar3.f1853a) / 2.0f;
                        if (f13 > 0.0f) {
                            this.f1875w = new BlurMaskFilter(f13, BlurMaskFilter.Blur.NORMAL);
                        } else {
                            this.f1875w = null;
                        }
                        this.f1876x = bVar3.f1853a;
                    }
                    this.f1874v.setColor(bVar3.d);
                    if (bVar3.f1853a > 0.0f) {
                        this.f1874v.setMaskFilter(this.f1875w);
                    } else {
                        this.f1874v.setMaskFilter(null);
                    }
                    this.f1874v.setFilterBitmap(true);
                    this.f1872t.drawBitmap(this.f1871s, Math.round(bVar3.b * f12), Math.round(bVar3.c * f), this.f1874v);
                    canvas3.drawBitmap(this.f1870r, this.f1867i, this.f, this.k);
                }
                if (this.n == null) {
                    this.n = new Rect();
                }
                this.n.set(0, 0, (int) (this.d.width() * this.f1869q[0]), (int) (this.d.height() * this.f1869q[4]));
                this.f1866a.drawBitmap(this.l, this.n, this.d, this.k);
            }
        }
        this.f1866a = null;
    }

    public final Canvas e(Canvas canvas, RectF rectF, a aVar) {
        if (this.f1866a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f1869q == null) {
            this.f1869q = new float[9];
        }
        if (this.p == null) {
            this.p = new Matrix();
        }
        canvas.getMatrix(this.p);
        this.p.getValues(this.f1869q);
        float[] fArr = this.f1869q;
        float f = fArr[0];
        int i10 = 4;
        float f8 = fArr[4];
        if (this.f1868j == null) {
            this.f1868j = new RectF();
        }
        this.f1868j.set(rectF.left * f, rectF.top * f8, rectF.right * f, rectF.bottom * f8);
        this.f1866a = canvas;
        this.b = aVar;
        if (aVar.f1879a >= 255 && !aVar.a()) {
            i10 = 1;
        } else if (aVar.a()) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 29 || !canvas.isHardwareAccelerated() || i11 <= 31) {
                i10 = 3;
            }
        } else {
            i10 = 2;
        }
        this.c = i10;
        if (this.d == null) {
            this.d = new RectF();
        }
        this.d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.k == null) {
            this.k = new s.a();
        }
        this.k.reset();
        int iA = v.a(this.c);
        if (iA == 0) {
            canvas.save();
            return canvas;
        }
        if (iA == 1) {
            this.k.setAlpha(aVar.f1879a);
            this.k.setColorFilter(null);
            l.e(canvas, rectF, this.k);
            return canvas;
        }
        Matrix matrix = B;
        if (iA == 2) {
            if (this.o == null) {
                s.a aVar2 = new s.a();
                this.o = aVar2;
                aVar2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (d(this.l, this.f1868j)) {
                Bitmap bitmap = this.l;
                if (bitmap != null) {
                    bitmap.recycle();
                }
                this.l = a(this.f1868j, Bitmap.Config.ARGB_8888);
                this.m = new Canvas(this.l);
            } else {
                Canvas canvas2 = this.m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(matrix);
                this.m.drawRect(-1.0f, -1.0f, this.f1868j.width() + 1.0f, this.f1868j.height() + 1.0f, this.o);
            }
            PaintCompat.setBlendMode(this.k, null);
            this.k.setColorFilter(null);
            this.k.setAlpha(aVar.f1879a);
            Canvas canvas3 = this.m;
            canvas3.scale(f, f8);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (iA != 3) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (Build.VERSION.SDK_INT < 29) {
            throw new IllegalStateException("RenderNode not supported but we chose it as render strategy");
        }
        if (this.f1877y == null) {
            this.f1877y = com.google.android.gms.internal.ads.a.d();
        }
        if (aVar.a() && this.f1878z == null) {
            this.f1878z = com.google.android.gms.internal.ads.a.u();
            this.A = null;
        }
        this.f1877y.setAlpha(aVar.f1879a / 255.0f);
        if (aVar.a()) {
            RenderNode renderNode = this.f1878z;
            if (renderNode == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode.setAlpha(aVar.f1879a / 255.0f);
        }
        this.f1877y.setHasOverlappingRendering(true);
        RenderNode renderNode2 = this.f1877y;
        RectF rectF2 = this.f1868j;
        renderNode2.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f1877y.beginRecording((int) this.f1868j.width(), (int) this.f1868j.height());
        recordingCanvasBeginRecording.setMatrix(matrix);
        recordingCanvasBeginRecording.scale(f, f8);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
