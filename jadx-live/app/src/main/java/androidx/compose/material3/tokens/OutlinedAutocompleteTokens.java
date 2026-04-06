package androidx.compose.material3.tokens;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class OutlinedAutocompleteTokens {
    public static final int $stable = 0;
    private static final ColorSchemeKeyTokens FieldDisabledInputTextColor;
    private static final float FieldDisabledInputTextOpacity;
    private static final ColorSchemeKeyTokens FieldDisabledLabelTextColor;
    private static final float FieldDisabledLabelTextOpacity;
    private static final ColorSchemeKeyTokens FieldDisabledSupportingTextColor;
    private static final float FieldDisabledSupportingTextOpacity;
    private static final ColorSchemeKeyTokens FieldErrorFocusInputTextColor;
    private static final ColorSchemeKeyTokens FieldErrorFocusLabelTextColor;
    private static final ColorSchemeKeyTokens FieldErrorFocusSupportingTextColor;
    private static final ColorSchemeKeyTokens FieldErrorHoverInputTextColor;
    private static final ColorSchemeKeyTokens FieldErrorHoverLabelTextColor;
    private static final ColorSchemeKeyTokens FieldErrorHoverSupportingTextColor;
    private static final ColorSchemeKeyTokens FieldErrorInputTextColor;
    private static final ColorSchemeKeyTokens FieldErrorLabelTextColor;
    private static final ColorSchemeKeyTokens FieldErrorSupportingTextColor;
    private static final ColorSchemeKeyTokens FieldFocusInputTextColor;
    private static final ColorSchemeKeyTokens FieldFocusLabelTextColor;
    private static final ColorSchemeKeyTokens FieldFocusSupportingTextColor;
    private static final ColorSchemeKeyTokens FieldHoverInputTextColor;
    private static final ColorSchemeKeyTokens FieldHoverLabelTextColor;
    private static final ColorSchemeKeyTokens FieldHoverSupportingTextColor;
    private static final ColorSchemeKeyTokens FieldInputTextColor;
    private static final TypographyKeyTokens FieldInputTextFont;
    private static final ColorSchemeKeyTokens FieldLabelTextColor;
    private static final TypographyKeyTokens FieldLabelTextFont;
    private static final ColorSchemeKeyTokens FieldSupportingTextColor;
    private static final TypographyKeyTokens FieldSupportingTextFont;
    public static final OutlinedAutocompleteTokens INSTANCE = new OutlinedAutocompleteTokens();
    private static final ColorSchemeKeyTokens MenuContainerColor = ColorSchemeKeyTokens.SurfaceContainer;
    private static final float MenuContainerElevation = ElevationTokens.INSTANCE.m2945getLevel2D9Ej5fM();
    private static final ShapeKeyTokens MenuContainerShape;
    private static final ColorSchemeKeyTokens TextFieldCaretColor;
    private static final ColorSchemeKeyTokens TextFieldContainerColor;
    private static final ShapeKeyTokens TextFieldContainerShape;
    private static final ColorSchemeKeyTokens TextFieldDisabledLeadingIconColor;
    private static final float TextFieldDisabledLeadingIconOpacity;
    private static final ColorSchemeKeyTokens TextFieldDisabledOutlineColor;
    private static final float TextFieldDisabledOutlineOpacity;
    private static final float TextFieldDisabledOutlineWidth;
    private static final ColorSchemeKeyTokens TextFieldDisabledTrailingIconColor;
    private static final float TextFieldDisabledTrailingIconOpacity;
    private static final ColorSchemeKeyTokens TextFieldErrorFocusCaretColor;
    private static final ColorSchemeKeyTokens TextFieldErrorFocusLeadingIconColor;
    private static final ColorSchemeKeyTokens TextFieldErrorFocusOutlineColor;
    private static final ColorSchemeKeyTokens TextFieldErrorFocusTrailingIconColor;
    private static final ColorSchemeKeyTokens TextFieldErrorHoverLeadingIconColor;
    private static final ColorSchemeKeyTokens TextFieldErrorHoverOutlineColor;
    private static final ColorSchemeKeyTokens TextFieldErrorHoverTrailingIconColor;
    private static final ColorSchemeKeyTokens TextFieldErrorLeadingIconColor;
    private static final ColorSchemeKeyTokens TextFieldErrorOutlineColor;
    private static final ColorSchemeKeyTokens TextFieldErrorTrailingIconColor;
    private static final ColorSchemeKeyTokens TextFieldFocusLeadingIconColor;
    private static final ColorSchemeKeyTokens TextFieldFocusOutlineColor;
    private static final float TextFieldFocusOutlineWidth;
    private static final ColorSchemeKeyTokens TextFieldFocusTrailingIconColor;
    private static final ColorSchemeKeyTokens TextFieldHoverLeadingIconColor;
    private static final ColorSchemeKeyTokens TextFieldHoverOutlineColor;
    private static final float TextFieldHoverOutlineWidth;
    private static final ColorSchemeKeyTokens TextFieldHoverTrailingIconColor;
    private static final ColorSchemeKeyTokens TextFieldLeadingIconColor;
    private static final float TextFieldLeadingIconSize;
    private static final ColorSchemeKeyTokens TextFieldOutlineColor;
    private static final float TextFieldOutlineWidth;
    private static final ColorSchemeKeyTokens TextFieldTrailingIconColor;
    private static final float TextFieldTrailingIconSize;

    static {
        ShapeKeyTokens shapeKeyTokens = ShapeKeyTokens.CornerExtraSmall;
        MenuContainerShape = shapeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens = ColorSchemeKeyTokens.Primary;
        TextFieldCaretColor = colorSchemeKeyTokens;
        TextFieldContainerColor = ColorSchemeKeyTokens.SurfaceContainerHighest;
        TextFieldContainerShape = shapeKeyTokens;
        ColorSchemeKeyTokens colorSchemeKeyTokens2 = ColorSchemeKeyTokens.OnSurface;
        FieldDisabledInputTextColor = colorSchemeKeyTokens2;
        FieldDisabledInputTextOpacity = 0.38f;
        FieldDisabledLabelTextColor = colorSchemeKeyTokens2;
        FieldDisabledLabelTextOpacity = 0.38f;
        TextFieldDisabledLeadingIconColor = colorSchemeKeyTokens2;
        TextFieldDisabledLeadingIconOpacity = 0.38f;
        TextFieldDisabledOutlineColor = colorSchemeKeyTokens2;
        TextFieldDisabledOutlineOpacity = 0.12f;
        float f = (float) 1.0d;
        TextFieldDisabledOutlineWidth = Dp.m6839constructorimpl(f);
        FieldDisabledSupportingTextColor = colorSchemeKeyTokens2;
        FieldDisabledSupportingTextOpacity = 0.38f;
        TextFieldDisabledTrailingIconColor = colorSchemeKeyTokens2;
        TextFieldDisabledTrailingIconOpacity = 0.38f;
        ColorSchemeKeyTokens colorSchemeKeyTokens3 = ColorSchemeKeyTokens.Error;
        TextFieldErrorFocusCaretColor = colorSchemeKeyTokens3;
        FieldErrorFocusInputTextColor = colorSchemeKeyTokens2;
        FieldErrorFocusLabelTextColor = colorSchemeKeyTokens3;
        ColorSchemeKeyTokens colorSchemeKeyTokens4 = ColorSchemeKeyTokens.OnSurfaceVariant;
        TextFieldErrorFocusLeadingIconColor = colorSchemeKeyTokens4;
        TextFieldErrorFocusOutlineColor = colorSchemeKeyTokens3;
        FieldErrorFocusSupportingTextColor = colorSchemeKeyTokens3;
        TextFieldErrorFocusTrailingIconColor = colorSchemeKeyTokens3;
        FieldErrorHoverInputTextColor = colorSchemeKeyTokens2;
        ColorSchemeKeyTokens colorSchemeKeyTokens5 = ColorSchemeKeyTokens.OnErrorContainer;
        FieldErrorHoverLabelTextColor = colorSchemeKeyTokens5;
        TextFieldErrorHoverLeadingIconColor = colorSchemeKeyTokens4;
        TextFieldErrorHoverOutlineColor = colorSchemeKeyTokens5;
        FieldErrorHoverSupportingTextColor = colorSchemeKeyTokens3;
        TextFieldErrorHoverTrailingIconColor = colorSchemeKeyTokens5;
        FieldErrorInputTextColor = colorSchemeKeyTokens2;
        FieldErrorLabelTextColor = colorSchemeKeyTokens3;
        TextFieldErrorLeadingIconColor = colorSchemeKeyTokens4;
        TextFieldErrorOutlineColor = colorSchemeKeyTokens3;
        FieldErrorSupportingTextColor = colorSchemeKeyTokens3;
        TextFieldErrorTrailingIconColor = colorSchemeKeyTokens3;
        FieldFocusInputTextColor = colorSchemeKeyTokens2;
        FieldFocusLabelTextColor = colorSchemeKeyTokens;
        TextFieldFocusLeadingIconColor = colorSchemeKeyTokens4;
        TextFieldFocusOutlineColor = colorSchemeKeyTokens;
        TextFieldFocusOutlineWidth = Dp.m6839constructorimpl((float) 2.0d);
        FieldFocusSupportingTextColor = colorSchemeKeyTokens4;
        TextFieldFocusTrailingIconColor = colorSchemeKeyTokens4;
        FieldHoverInputTextColor = colorSchemeKeyTokens2;
        FieldHoverLabelTextColor = colorSchemeKeyTokens4;
        TextFieldHoverLeadingIconColor = colorSchemeKeyTokens4;
        TextFieldHoverOutlineColor = colorSchemeKeyTokens2;
        TextFieldHoverOutlineWidth = Dp.m6839constructorimpl(f);
        FieldHoverSupportingTextColor = colorSchemeKeyTokens4;
        TextFieldHoverTrailingIconColor = colorSchemeKeyTokens4;
        FieldInputTextColor = colorSchemeKeyTokens2;
        TypographyKeyTokens typographyKeyTokens = TypographyKeyTokens.BodyLarge;
        FieldInputTextFont = typographyKeyTokens;
        FieldLabelTextColor = colorSchemeKeyTokens4;
        FieldLabelTextFont = typographyKeyTokens;
        TextFieldLeadingIconColor = colorSchemeKeyTokens4;
        float f8 = (float) 24.0d;
        TextFieldLeadingIconSize = Dp.m6839constructorimpl(f8);
        TextFieldOutlineColor = ColorSchemeKeyTokens.Outline;
        TextFieldOutlineWidth = Dp.m6839constructorimpl(f);
        FieldSupportingTextColor = colorSchemeKeyTokens4;
        FieldSupportingTextFont = TypographyKeyTokens.BodySmall;
        TextFieldTrailingIconColor = colorSchemeKeyTokens4;
        TextFieldTrailingIconSize = Dp.m6839constructorimpl(f8);
    }

    private OutlinedAutocompleteTokens() {
    }

    public final ColorSchemeKeyTokens getFieldDisabledInputTextColor() {
        return FieldDisabledInputTextColor;
    }

    public final float getFieldDisabledInputTextOpacity() {
        return FieldDisabledInputTextOpacity;
    }

    public final ColorSchemeKeyTokens getFieldDisabledLabelTextColor() {
        return FieldDisabledLabelTextColor;
    }

    public final float getFieldDisabledLabelTextOpacity() {
        return FieldDisabledLabelTextOpacity;
    }

    public final ColorSchemeKeyTokens getFieldDisabledSupportingTextColor() {
        return FieldDisabledSupportingTextColor;
    }

    public final float getFieldDisabledSupportingTextOpacity() {
        return FieldDisabledSupportingTextOpacity;
    }

    public final ColorSchemeKeyTokens getFieldErrorFocusInputTextColor() {
        return FieldErrorFocusInputTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorFocusLabelTextColor() {
        return FieldErrorFocusLabelTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorFocusSupportingTextColor() {
        return FieldErrorFocusSupportingTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorHoverInputTextColor() {
        return FieldErrorHoverInputTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorHoverLabelTextColor() {
        return FieldErrorHoverLabelTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorHoverSupportingTextColor() {
        return FieldErrorHoverSupportingTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorInputTextColor() {
        return FieldErrorInputTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorLabelTextColor() {
        return FieldErrorLabelTextColor;
    }

    public final ColorSchemeKeyTokens getFieldErrorSupportingTextColor() {
        return FieldErrorSupportingTextColor;
    }

    public final ColorSchemeKeyTokens getFieldFocusInputTextColor() {
        return FieldFocusInputTextColor;
    }

    public final ColorSchemeKeyTokens getFieldFocusLabelTextColor() {
        return FieldFocusLabelTextColor;
    }

    public final ColorSchemeKeyTokens getFieldFocusSupportingTextColor() {
        return FieldFocusSupportingTextColor;
    }

    public final ColorSchemeKeyTokens getFieldHoverInputTextColor() {
        return FieldHoverInputTextColor;
    }

    public final ColorSchemeKeyTokens getFieldHoverLabelTextColor() {
        return FieldHoverLabelTextColor;
    }

    public final ColorSchemeKeyTokens getFieldHoverSupportingTextColor() {
        return FieldHoverSupportingTextColor;
    }

    public final ColorSchemeKeyTokens getFieldInputTextColor() {
        return FieldInputTextColor;
    }

    public final TypographyKeyTokens getFieldInputTextFont() {
        return FieldInputTextFont;
    }

    public final ColorSchemeKeyTokens getFieldLabelTextColor() {
        return FieldLabelTextColor;
    }

    public final TypographyKeyTokens getFieldLabelTextFont() {
        return FieldLabelTextFont;
    }

    public final ColorSchemeKeyTokens getFieldSupportingTextColor() {
        return FieldSupportingTextColor;
    }

    public final TypographyKeyTokens getFieldSupportingTextFont() {
        return FieldSupportingTextFont;
    }

    public final ColorSchemeKeyTokens getMenuContainerColor() {
        return MenuContainerColor;
    }

    /* JADX INFO: renamed from: getMenuContainerElevation-D9Ej5fM, reason: not valid java name */
    public final float m3106getMenuContainerElevationD9Ej5fM() {
        return MenuContainerElevation;
    }

    public final ShapeKeyTokens getMenuContainerShape() {
        return MenuContainerShape;
    }

    public final ColorSchemeKeyTokens getTextFieldCaretColor() {
        return TextFieldCaretColor;
    }

    public final ColorSchemeKeyTokens getTextFieldContainerColor() {
        return TextFieldContainerColor;
    }

    public final ShapeKeyTokens getTextFieldContainerShape() {
        return TextFieldContainerShape;
    }

    public final ColorSchemeKeyTokens getTextFieldDisabledLeadingIconColor() {
        return TextFieldDisabledLeadingIconColor;
    }

    public final float getTextFieldDisabledLeadingIconOpacity() {
        return TextFieldDisabledLeadingIconOpacity;
    }

    public final ColorSchemeKeyTokens getTextFieldDisabledOutlineColor() {
        return TextFieldDisabledOutlineColor;
    }

    public final float getTextFieldDisabledOutlineOpacity() {
        return TextFieldDisabledOutlineOpacity;
    }

    /* JADX INFO: renamed from: getTextFieldDisabledOutlineWidth-D9Ej5fM, reason: not valid java name */
    public final float m3107getTextFieldDisabledOutlineWidthD9Ej5fM() {
        return TextFieldDisabledOutlineWidth;
    }

    public final ColorSchemeKeyTokens getTextFieldDisabledTrailingIconColor() {
        return TextFieldDisabledTrailingIconColor;
    }

    public final float getTextFieldDisabledTrailingIconOpacity() {
        return TextFieldDisabledTrailingIconOpacity;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorFocusCaretColor() {
        return TextFieldErrorFocusCaretColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorFocusLeadingIconColor() {
        return TextFieldErrorFocusLeadingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorFocusOutlineColor() {
        return TextFieldErrorFocusOutlineColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorFocusTrailingIconColor() {
        return TextFieldErrorFocusTrailingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorHoverLeadingIconColor() {
        return TextFieldErrorHoverLeadingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorHoverOutlineColor() {
        return TextFieldErrorHoverOutlineColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorHoverTrailingIconColor() {
        return TextFieldErrorHoverTrailingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorLeadingIconColor() {
        return TextFieldErrorLeadingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorOutlineColor() {
        return TextFieldErrorOutlineColor;
    }

    public final ColorSchemeKeyTokens getTextFieldErrorTrailingIconColor() {
        return TextFieldErrorTrailingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldFocusLeadingIconColor() {
        return TextFieldFocusLeadingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldFocusOutlineColor() {
        return TextFieldFocusOutlineColor;
    }

    /* JADX INFO: renamed from: getTextFieldFocusOutlineWidth-D9Ej5fM, reason: not valid java name */
    public final float m3108getTextFieldFocusOutlineWidthD9Ej5fM() {
        return TextFieldFocusOutlineWidth;
    }

    public final ColorSchemeKeyTokens getTextFieldFocusTrailingIconColor() {
        return TextFieldFocusTrailingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldHoverLeadingIconColor() {
        return TextFieldHoverLeadingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldHoverOutlineColor() {
        return TextFieldHoverOutlineColor;
    }

    /* JADX INFO: renamed from: getTextFieldHoverOutlineWidth-D9Ej5fM, reason: not valid java name */
    public final float m3109getTextFieldHoverOutlineWidthD9Ej5fM() {
        return TextFieldHoverOutlineWidth;
    }

    public final ColorSchemeKeyTokens getTextFieldHoverTrailingIconColor() {
        return TextFieldHoverTrailingIconColor;
    }

    public final ColorSchemeKeyTokens getTextFieldLeadingIconColor() {
        return TextFieldLeadingIconColor;
    }

    /* JADX INFO: renamed from: getTextFieldLeadingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m3110getTextFieldLeadingIconSizeD9Ej5fM() {
        return TextFieldLeadingIconSize;
    }

    public final ColorSchemeKeyTokens getTextFieldOutlineColor() {
        return TextFieldOutlineColor;
    }

    /* JADX INFO: renamed from: getTextFieldOutlineWidth-D9Ej5fM, reason: not valid java name */
    public final float m3111getTextFieldOutlineWidthD9Ej5fM() {
        return TextFieldOutlineWidth;
    }

    public final ColorSchemeKeyTokens getTextFieldTrailingIconColor() {
        return TextFieldTrailingIconColor;
    }

    /* JADX INFO: renamed from: getTextFieldTrailingIconSize-D9Ej5fM, reason: not valid java name */
    public final float m3112getTextFieldTrailingIconSizeD9Ej5fM() {
        return TextFieldTrailingIconSize;
    }
}
