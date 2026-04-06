package h2;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2225a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f2225a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        boolean z10;
        a2.a aVar;
        switch (this.f2225a) {
            case 0:
                CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) this.b;
                if (i12 - i10 != i16 - i14 || i13 - i11 != i17 - i15) {
                    view.post(new androidx.compose.material.ripple.a(carouselLayoutManager, 20));
                }
                break;
            default:
                v2.f fVar = (v2.f) this.b;
                View view2 = fVar.A;
                ImageView imageView = fVar.C;
                if (imageView.getVisibility() == 0 && (aVar = fVar.f3832j0) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.j(imageView, null);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fVar.f3850z.getLayoutParams();
                int i18 = (i12 - i10) + layoutParams.rightMargin + layoutParams.leftMargin;
                int i19 = (i13 - i11) + layoutParams.topMargin + layoutParams.bottomMargin;
                boolean z11 = true;
                if (fVar.f3833k0 == 1 && fVar.f3826e0 == -2) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
                    if (fVar.f3826e0 != -2 || view2.getMeasuredWidth() == i18) {
                        z10 = false;
                    } else {
                        layoutParams2.width = Math.max(i18, Math.min(fVar.f3824c0, fVar.getMeasuredWidth() - (fVar.f3829h0 * 2)));
                        z10 = true;
                    }
                    if (view2.getMeasuredHeight() < i19) {
                        layoutParams2.height = i19;
                    } else {
                        z11 = z10;
                    }
                    if (z11) {
                        view2.setLayoutParams(layoutParams2);
                    }
                    break;
                }
                break;
        }
    }
}
