package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import i9.h;
import i9.j;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements s9.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f441j;

    public /* synthetic */ e(int i10) {
        this.f441j = i10;
    }

    @Override // s9.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f441j) {
            case 0:
                return SaversKt.AnnotatedStringSaver$lambda$5((SaverScope) obj, (AnnotatedString) obj2);
            case 1:
                return SaversKt.TextDecorationSaver$lambda$27((SaverScope) obj, (TextDecoration) obj2);
            case 2:
                return SaversKt.TextGeometricTransformSaver$lambda$29((SaverScope) obj, (TextGeometricTransform) obj2);
            case 3:
                return SaversKt.TextIndentSaver$lambda$31((SaverScope) obj, (TextIndent) obj2);
            case 4:
                return SaversKt.FontWeightSaver$lambda$33((SaverScope) obj, (FontWeight) obj2);
            case 5:
                return SaversKt.LinkSaver$lambda$17((SaverScope) obj, (LinkAnnotation.Url) obj2);
            case 6:
                return SaversKt.BaselineShiftSaver$lambda$35((SaverScope) obj, (BaselineShift) obj2);
            case 7:
                return SaversKt.AnnotationRangeListSaver$lambda$8((SaverScope) obj, (List) obj2);
            case 8:
                return SaversKt.TextRangeSaver$lambda$37((SaverScope) obj, (TextRange) obj2);
            case 9:
                return SaversKt.ShadowSaver$lambda$39((SaverScope) obj, (Shadow) obj2);
            case 10:
                return SaversKt.TextUnitSaver$lambda$41((SaverScope) obj, (TextUnit) obj2);
            case 11:
                return SaversKt.OffsetSaver$lambda$43((SaverScope) obj, (Offset) obj2);
            case 12:
                return SaversKt.LocaleListSaver$lambda$46((SaverScope) obj, (LocaleList) obj2);
            case 13:
                return SaversKt.LocaleSaver$lambda$49((SaverScope) obj, (Locale) obj2);
            case 14:
                return SaversKt.LineHeightStyleSaver$lambda$51((SaverScope) obj, (LineHeightStyle) obj2);
            case 15:
                return SaversKt.AnnotationRangeSaver$lambda$11((SaverScope) obj, (AnnotatedString.Range) obj2);
            case 16:
                return SaversKt.ClickableSaver$lambda$19((SaverScope) obj, (LinkAnnotation.Clickable) obj2);
            case 17:
                return SaversKt.VerbatimTtsAnnotationSaver$lambda$13((SaverScope) obj, (VerbatimTtsAnnotation) obj2);
            case 18:
                return SaversKt.UrlAnnotationSaver$lambda$15((SaverScope) obj, (UrlAnnotation) obj2);
            case 19:
                return SaversKt.ParagraphStyleSaver$lambda$21((SaverScope) obj, (ParagraphStyle) obj2);
            case 20:
                return SaversKt.SpanStyleSaver$lambda$23((SaverScope) obj, (SpanStyle) obj2);
            case 21:
                return SaversKt.TextLinkStylesSaver$lambda$25((SaverScope) obj, (TextLinkStyles) obj2);
            case 22:
                return Savers_androidKt.PlatformParagraphStyleSaver$lambda$0((SaverScope) obj, (PlatformParagraphStyle) obj2);
            case 23:
                return Savers_androidKt.LineBreakSaver$lambda$2((SaverScope) obj, (LineBreak) obj2);
            case 24:
                return Savers_androidKt.TextMotionSaver$lambda$4((SaverScope) obj, (TextMotion) obj2);
            case 25:
                return TextFieldValue.Saver$lambda$0((SaverScope) obj, (TextFieldValue) obj2);
            case 26:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 27:
                return ((j) obj).plus((h) obj2);
            case 28:
                return ((j) obj).plus((h) obj2);
            default:
                return Boolean.valueOf(s.b(obj, obj2));
        }
    }
}
