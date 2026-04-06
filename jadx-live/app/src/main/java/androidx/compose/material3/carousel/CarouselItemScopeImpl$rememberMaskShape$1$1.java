package androidx.compose.material3.carousel;

import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CarouselItemScopeImpl$rememberMaskShape$1$1 extends t implements f {
    final /* synthetic */ Density $density;
    final /* synthetic */ Shape $shape;
    final /* synthetic */ CarouselItemScopeImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarouselItemScopeImpl$rememberMaskShape$1$1(CarouselItemScopeImpl carouselItemScopeImpl, Shape shape, Density density) {
        super(3);
        this.this$0 = carouselItemScopeImpl;
        this.$shape = shape;
        this.$density = density;
    }

    @Override // s9.f
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m2649invoke12SF9DM((Path) obj, ((Size) obj2).m3962unboximpl(), (LayoutDirection) obj3);
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke-12SF9DM, reason: not valid java name */
    public final void m2649invoke12SF9DM(Path path, long j10, LayoutDirection layoutDirection) {
        Rect rectIntersect = this.this$0.getCarouselItemInfo().getMaskRect().intersect(SizeKt.m3978toRectuvyYCjk(j10));
        OutlineKt.addOutline(path, this.$shape.mo282createOutlinePq9zytI(rectIntersect.m3921getSizeNHjbRc(), layoutDirection, this.$density));
        path.mo4025translatek4lQ0M(OffsetKt.Offset(rectIntersect.getLeft(), rectIntersect.getTop()));
    }
}
