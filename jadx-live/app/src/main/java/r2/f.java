package r2;

import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements i {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f3050j;
    public final /* synthetic */ ExtendedFloatingActionButton k;

    public /* synthetic */ f(ExtendedFloatingActionButton extendedFloatingActionButton, int i10) {
        this.f3050j = i10;
        this.k = extendedFloatingActionButton;
    }

    @Override // r2.i
    public final int a() {
        switch (this.f3050j) {
            case 0:
                return this.k.getCollapsedPadding();
            default:
                return this.k.f1264b0;
        }
    }

    @Override // r2.i
    public final int b() {
        switch (this.f3050j) {
            case 0:
                return this.k.getCollapsedPadding();
            default:
                return this.k.f1263a0;
        }
    }

    @Override // r2.i
    public final int getHeight() {
        switch (this.f3050j) {
            case 0:
                return this.k.getCollapsedSize();
            default:
                return this.k.getMeasuredHeight();
        }
    }

    @Override // r2.i
    public final ViewGroup.LayoutParams getLayoutParams() {
        switch (this.f3050j) {
            case 0:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.k;
                return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
            default:
                return new ViewGroup.LayoutParams(-2, -2);
        }
    }

    @Override // r2.i
    public final int getWidth() {
        switch (this.f3050j) {
            case 0:
                return this.k.getCollapsedSize();
            default:
                ExtendedFloatingActionButton extendedFloatingActionButton = this.k;
                return ((extendedFloatingActionButton.getMeasuredWidth() - extendedFloatingActionButton.getPaddingStart()) - extendedFloatingActionButton.getPaddingEnd()) + extendedFloatingActionButton.f1263a0 + extendedFloatingActionButton.f1264b0;
        }
    }
}
