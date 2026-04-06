package androidx.compose.material3.carousel;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.shape.GenericShape;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalMaterial3Api
public interface CarouselItemScope {
    CarouselItemInfo getCarouselItemInfo();

    @Composable
    Modifier maskBorder(Modifier modifier, BorderStroke borderStroke, Shape shape, Composer composer, int i10);

    @Composable
    Modifier maskClip(Modifier modifier, Shape shape, Composer composer, int i10);

    @Composable
    GenericShape rememberMaskShape(Shape shape, Composer composer, int i10);
}
