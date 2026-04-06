package androidx.compose.foundation.text;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.t;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSizeKt {

    /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldSizeKt$textFieldMinSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements f {
        final /* synthetic */ TextStyle $style;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TextStyle textStyle) {
            super(3);
            this.$style = textStyle;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }

        @Composable
        public final Modifier invoke(Modifier modifier, Composer composer, int i10) {
            composer.startReplaceGroup(1582736677);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1582736677, i10, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
            }
            Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            FontFamily.Resolver resolver = (FontFamily.Resolver) composer.consume(CompositionLocalsKt.getLocalFontFamilyResolver());
            LayoutDirection layoutDirection = (LayoutDirection) composer.consume(CompositionLocalsKt.getLocalLayoutDirection());
            boolean zChanged = composer.changed(this.$style) | composer.changed(layoutDirection);
            TextStyle textStyle = this.$style;
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = TextStyleKt.resolveDefaults(textStyle, layoutDirection);
                composer.updateRememberedValue(objRememberedValue);
            }
            TextStyle textStyle2 = (TextStyle) objRememberedValue;
            boolean zChanged2 = composer.changed(resolver) | composer.changed(textStyle2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                FontFamily fontFamily = textStyle2.getFontFamily();
                FontWeight fontWeight = textStyle2.getFontWeight();
                if (fontWeight == null) {
                    fontWeight = FontWeight.Companion.getNormal();
                }
                FontStyle fontStyleM6338getFontStyle4Lr2A7w = textStyle2.m6338getFontStyle4Lr2A7w();
                int iM6420unboximpl = fontStyleM6338getFontStyle4Lr2A7w != null ? fontStyleM6338getFontStyle4Lr2A7w.m6420unboximpl() : FontStyle.Companion.m6424getNormal_LCdwA();
                FontSynthesis fontSynthesisM6339getFontSynthesisZQGJjVo = textStyle2.m6339getFontSynthesisZQGJjVo();
                objRememberedValue2 = resolver.mo6390resolveDPcqOEQ(fontFamily, fontWeight, iM6420unboximpl, fontSynthesisM6339getFontSynthesisZQGJjVo != null ? fontSynthesisM6339getFontSynthesisZQGJjVo.m6433unboximpl() : FontSynthesis.Companion.m6434getAllGVVA2EU());
                composer.updateRememberedValue(objRememberedValue2);
            }
            State state = (State) objRememberedValue2;
            TextStyle textStyle3 = this.$style;
            Object objRememberedValue3 = composer.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new TextFieldSize(layoutDirection, density, resolver, textStyle3, state.getValue());
                composer.updateRememberedValue(objRememberedValue3);
            }
            TextFieldSize textFieldSize = (TextFieldSize) objRememberedValue3;
            textFieldSize.update(layoutDirection, density, resolver, textStyle2, state.getValue());
            Modifier.Companion companion2 = Modifier.Companion;
            boolean zChangedInstance = composer.changedInstance(textFieldSize);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = new TextFieldSizeKt$textFieldMinSize$1$1$1(textFieldSize);
                composer.updateRememberedValue(objRememberedValue4);
            }
            Modifier modifierLayout = LayoutModifierKt.layout(companion2, (f) objRememberedValue4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return modifierLayout;
        }
    }

    public static final Modifier textFieldMinSize(Modifier modifier, TextStyle textStyle) {
        return ComposedModifierKt.composed$default(modifier, null, new AnonymousClass1(textStyle), 1, null);
    }
}
