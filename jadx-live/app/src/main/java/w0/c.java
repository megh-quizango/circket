package w0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import j0.n;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c extends Drawable implements h, Animatable, Animatable2Compat {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final r2.d f3940j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public int o;
    public final int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3941q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Paint f3942r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Rect f3943s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f3944t;

    @Deprecated
    public c(Context context, i0.b bVar, m0.d dVar, n nVar, int i10, int i11, Bitmap bitmap) {
        this(context, bVar, nVar, i10, i11, bitmap);
    }

    public final void a() {
        f1.h.a(!this.m, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        i iVar = (i) this.f3940j.b;
        if (((i0.f) iVar.f3945a).l.c == 1) {
            invalidateSelf();
            return;
        }
        if (this.k) {
            return;
        }
        this.k = true;
        ArrayList arrayList = iVar.c;
        if (iVar.f3947j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !iVar.f) {
            iVar.f = true;
            iVar.f3947j = false;
            iVar.a();
        }
        invalidateSelf();
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void clearAnimationCallbacks() {
        ArrayList arrayList = this.f3944t;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.m) {
            return;
        }
        if (this.f3941q) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.f3943s == null) {
                this.f3943s = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.f3943s);
            this.f3941q = false;
        }
        i iVar = (i) this.f3940j.b;
        g gVar = iVar.f3946i;
        Bitmap bitmap = gVar != null ? gVar.p : iVar.l;
        if (this.f3943s == null) {
            this.f3943s = new Rect();
        }
        Rect rect = this.f3943s;
        if (this.f3942r == null) {
            this.f3942r = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f3942r);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f3940j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((i) this.f3940j.b).p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((i) this.f3940j.b).o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f3941q = true;
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final void registerAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        if (animationCallback == null) {
            return;
        }
        if (this.f3944t == null) {
            this.f3944t = new ArrayList();
        }
        this.f3944t.add(animationCallback);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i10) {
        if (this.f3942r == null) {
            this.f3942r = new Paint(2);
        }
        this.f3942r.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f3942r == null) {
            this.f3942r = new Paint(2);
        }
        this.f3942r.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        f1.h.a(!this.m, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.n = z10;
        if (!z10) {
            this.k = false;
            i iVar = (i) this.f3940j.b;
            ArrayList arrayList = iVar.c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                iVar.f = false;
            }
        } else if (this.l) {
            a();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.l = true;
        this.o = 0;
        if (this.n) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.l = false;
        this.k = false;
        i iVar = (i) this.f3940j.b;
        ArrayList arrayList = iVar.c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            iVar.f = false;
        }
    }

    @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat
    public final boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback animationCallback) {
        ArrayList arrayList = this.f3944t;
        if (arrayList == null || animationCallback == null) {
            return false;
        }
        return arrayList.remove(animationCallback);
    }

    public c(Context context, i0.b bVar, n nVar, int i10, int i11, Bitmap bitmap) {
        this(new r2.d(new i(com.bumptech.glide.c.a(context), bVar, i10, i11, nVar, bitmap)));
    }

    public c(r2.d dVar) {
        this.n = true;
        this.p = -1;
        this.f3940j = dVar;
    }
}
