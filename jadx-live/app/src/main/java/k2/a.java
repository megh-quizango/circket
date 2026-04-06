package k2;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class a extends FrameLayout implements h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final c f2450j;

    public a(@NonNull Context context) {
        this(context, null);
    }

    @Override // k2.h
    public final void a() {
        this.f2450j.getClass();
    }

    @Override // k2.h
    public final void b() {
        this.f2450j.getClass();
    }

    @Override // k2.b
    public final void c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // k2.b
    public final boolean d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        c cVar = this.f2450j;
        if (cVar != null) {
            cVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Nullable
    public Drawable getCircularRevealOverlayDrawable() {
        return this.f2450j.e;
    }

    @Override // k2.h
    public int getCircularRevealScrimColor() {
        return this.f2450j.c.getColor();
    }

    @Override // k2.h
    @Nullable
    public g getRevealInfo() {
        c cVar = this.f2450j;
        g gVar = cVar.d;
        if (gVar == null) {
            return null;
        }
        g gVar2 = new g(gVar);
        if (gVar2.c == Float.MAX_VALUE) {
            float f = gVar2.f2455a;
            float f8 = gVar2.b;
            View view = cVar.b;
            gVar2.c = pa.e.t(f, f8, view.getWidth(), view.getHeight());
        }
        return gVar2;
    }

    @Override // android.view.View
    public final boolean isOpaque() {
        c cVar = this.f2450j;
        if (cVar == null) {
            return super.isOpaque();
        }
        if (!cVar.f2451a.d()) {
            return false;
        }
        g gVar = cVar.d;
        return gVar == null || gVar.c == Float.MAX_VALUE;
    }

    @Override // k2.h
    public void setCircularRevealOverlayDrawable(@Nullable Drawable drawable) {
        c cVar = this.f2450j;
        cVar.e = drawable;
        cVar.b.invalidate();
    }

    @Override // k2.h
    public void setCircularRevealScrimColor(@ColorInt int i10) {
        c cVar = this.f2450j;
        cVar.c.setColor(i10);
        cVar.b.invalidate();
    }

    @Override // k2.h
    public void setRevealInfo(@Nullable g gVar) {
        this.f2450j.b(gVar);
    }

    public a(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2450j = new c(this);
    }
}
