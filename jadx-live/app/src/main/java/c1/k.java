package c1;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.bumptech.glide.R$id;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k extends a {
    public static final int m = R$id.glide_custom_view_target_tag;
    public final View k;
    public final j l;

    public k(@NonNull View view) {
        f1.h.c(view, "Argument must not be null");
        this.k = view;
        this.l = new j(view);
    }

    @Override // c1.a, c1.h
    public void b(Drawable drawable) {
    }

    @Override // c1.a, c1.h
    public final b1.d c() {
        Object tag = this.k.getTag(m);
        if (tag == null) {
            return null;
        }
        if (tag instanceof b1.d) {
            return (b1.d) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // c1.a, c1.h
    public void d(Drawable drawable) {
        j jVar = this.l;
        ViewTreeObserver viewTreeObserver = jVar.f953a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(jVar.d);
        }
        jVar.d = null;
        jVar.b.clear();
    }

    @Override // c1.h
    public final void e(b1.h hVar) {
        this.l.b.remove(hVar);
    }

    @Override // c1.a, c1.h
    public final void f(b1.d dVar) {
        this.k.setTag(m, dVar);
    }

    @Override // c1.h
    public final void h(b1.h hVar) throws Throwable {
        j jVar = this.l;
        ArrayList arrayList = jVar.b;
        View view = jVar.f953a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = jVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = jVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            hVar.k(iA, iA2);
            return;
        }
        if (!arrayList.contains(hVar)) {
            arrayList.add(hVar);
        }
        if (jVar.d == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            i iVar = new i(jVar);
            jVar.d = iVar;
            viewTreeObserver.addOnPreDrawListener(iVar);
        }
    }

    public final String toString() {
        return "Target for: " + this.k;
    }

    @Deprecated
    public k(@NonNull View view, boolean z10) {
        this(view);
        if (z10) {
            this.l.c = true;
        }
    }
}
