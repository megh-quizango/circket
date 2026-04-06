package androidx.compose.ui.tooling.preview;

import androidx.compose.material3.carousel.CarouselDefaults;
import androidx.compose.ui.tooling.preview.Preview;
import androidx.media3.common.util.GlUtil;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Preview.Container({@Preview(fontScale = CarouselDefaults.MediumLargeItemDiffThreshold, name = "85%"), @Preview(fontScale = 1.0f, name = "100%"), @Preview(fontScale = 1.15f, name = "115%"), @Preview(fontScale = 1.3f, name = "130%"), @Preview(fontScale = 1.5f, name = "150%"), @Preview(fontScale = 1.8f, name = "180%"), @Preview(fontScale = GlUtil.LENGTH_NDC, name = "200%")})
@Target({ElementType.METHOD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.CLASS)
public @interface PreviewFontScale {
}
