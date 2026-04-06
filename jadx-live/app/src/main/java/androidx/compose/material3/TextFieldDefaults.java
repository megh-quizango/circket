package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class TextFieldDefaults {
    public static final int $stable = 0;
    private static final float FocusedBorderThickness;
    private static final float FocusedIndicatorThickness;
    public static final TextFieldDefaults INSTANCE = new TextFieldDefaults();
    private static final float MinHeight = Dp.m6839constructorimpl(56);
    private static final float MinWidth = Dp.m6839constructorimpl(280);
    private static final float UnfocusedBorderThickness;
    private static final float UnfocusedIndicatorThickness;

    /* JADX INFO: renamed from: androidx.compose.material3.TextFieldDefaults$ContainerBox$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ InteractionSource $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ Shape $shape;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z10, boolean z11, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, int i10, int i11) {
            super(2);
            this.$enabled = z10;
            this.$isError = z11;
            this.$interactionSource = interactionSource;
            this.$colors = textFieldColors;
            this.$shape = shape;
            this.$$changed = i10;
            this.$$default = i11;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            TextFieldDefaults.this.ContainerBox(this.$enabled, this.$isError, this.$interactionSource, this.$colors, this.$shape, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), this.$$default);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.TextFieldDefaults$DecorationBox$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class C05651 extends t implements e {
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ InteractionSource $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ Shape $shape;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05651(boolean z10, boolean z11, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape) {
            super(2);
            this.$enabled = z10;
            this.$isError = z11;
            this.$interactionSource = interactionSource;
            this.$colors = textFieldColors;
            this.$shape = shape;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
        @Composable
        public final void invoke(Composer composer, int i10) {
            if ((i10 & 3) == 2 && composer.getSkipping()) {
                composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-435523791, i10, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:265)");
            }
            TextFieldDefaults textFieldDefaults = TextFieldDefaults.INSTANCE;
            textFieldDefaults.m2437Container4EFweAY(this.$enabled, this.$isError, this.$interactionSource, Modifier.Companion, this.$colors, this.$shape, textFieldDefaults.m2442getFocusedIndicatorThicknessD9Ej5fM(), textFieldDefaults.m2446getUnfocusedIndicatorThicknessD9Ej5fM(), composer, 114822144, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.TextFieldDefaults$DecorationBox$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2 extends t implements e {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$changed1;
        final /* synthetic */ int $$default;
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ e $container;
        final /* synthetic */ PaddingValues $contentPadding;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ e $innerTextField;
        final /* synthetic */ InteractionSource $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ e $label;
        final /* synthetic */ e $leadingIcon;
        final /* synthetic */ e $placeholder;
        final /* synthetic */ e $prefix;
        final /* synthetic */ Shape $shape;
        final /* synthetic */ boolean $singleLine;
        final /* synthetic */ e $suffix;
        final /* synthetic */ e $supportingText;
        final /* synthetic */ e $trailingIcon;
        final /* synthetic */ String $value;
        final /* synthetic */ VisualTransformation $visualTransformation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, e eVar, boolean z10, boolean z11, VisualTransformation visualTransformation, InteractionSource interactionSource, boolean z12, e eVar2, e eVar3, e eVar4, e eVar5, e eVar6, e eVar7, e eVar8, Shape shape, TextFieldColors textFieldColors, PaddingValues paddingValues, e eVar9, int i10, int i11, int i12) {
            super(2);
            this.$value = str;
            this.$innerTextField = eVar;
            this.$enabled = z10;
            this.$singleLine = z11;
            this.$visualTransformation = visualTransformation;
            this.$interactionSource = interactionSource;
            this.$isError = z12;
            this.$label = eVar2;
            this.$placeholder = eVar3;
            this.$leadingIcon = eVar4;
            this.$trailingIcon = eVar5;
            this.$prefix = eVar6;
            this.$suffix = eVar7;
            this.$supportingText = eVar8;
            this.$shape = shape;
            this.$colors = textFieldColors;
            this.$contentPadding = paddingValues;
            this.$container = eVar9;
            this.$$changed = i10;
            this.$$changed1 = i11;
            this.$$default = i12;
        }

        @Override // s9.e
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((Composer) obj, ((Number) obj2).intValue());
            return r0.f1833a;
        }

        public final void invoke(Composer composer, int i10) {
            TextFieldDefaults.this.DecorationBox(this.$value, this.$innerTextField, this.$enabled, this.$singleLine, this.$visualTransformation, this.$interactionSource, this.$isError, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, this.$shape, this.$colors, this.$contentPadding, this.$container, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1), RecomposeScopeImplKt.updateChangedFlags(this.$$changed1), this.$$default);
        }
    }

    static {
        float fM6839constructorimpl = Dp.m6839constructorimpl(1);
        UnfocusedIndicatorThickness = fM6839constructorimpl;
        float fM6839constructorimpl2 = Dp.m6839constructorimpl(2);
        FocusedIndicatorThickness = fM6839constructorimpl2;
        UnfocusedBorderThickness = fM6839constructorimpl;
        FocusedBorderThickness = fM6839constructorimpl2;
    }

    private TextFieldDefaults() {
    }

    /* JADX INFO: renamed from: contentPaddingWithLabel-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2428contentPaddingWithLabela9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 2) != 0) {
            f8 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 4) != 0) {
            f10 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        if ((i10 & 8) != 0) {
            f11 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        return textFieldDefaults.m2439contentPaddingWithLabela9UjIt4(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: contentPaddingWithoutLabel-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2429contentPaddingWithoutLabela9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 2) != 0) {
            f8 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 4) != 0) {
            f10 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 8) != 0) {
            f11 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults.m2440contentPaddingWithoutLabela9UjIt4(f, f8, f10, f11);
    }

    @d9.e
    public static /* synthetic */ void getFilledShape$annotations() {
    }

    @d9.e
    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m2430getFocusedBorderThicknessD9Ej5fM$annotations() {
    }

    @d9.e
    public static /* synthetic */ void getOutlinedShape$annotations() {
    }

    @d9.e
    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m2431getUnfocusedBorderThicknessD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: indicatorLine-gv0btCI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m2432indicatorLinegv0btCI$default(TextFieldDefaults textFieldDefaults, Modifier modifier, boolean z10, boolean z11, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f8, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            f = FocusedIndicatorThickness;
        }
        return textFieldDefaults.m2447indicatorLinegv0btCI(modifier, z10, z11, interactionSource, textFieldColors, f, (i10 & 32) != 0 ? UnfocusedIndicatorThickness : f8);
    }

    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2433outlinedTextFieldPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 2) != 0) {
            f8 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 4) != 0) {
            f10 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 8) != 0) {
            f11 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults.m2448outlinedTextFieldPaddinga9UjIt4(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: supportingTextPadding-a9UjIt4$material3_release$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2434supportingTextPaddinga9UjIt4$material3_release$default(TextFieldDefaults textFieldDefaults, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 2) != 0) {
            f8 = TextFieldImplKt.getSupportingTopPadding();
        }
        if ((i10 & 4) != 0) {
            f10 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 8) != 0) {
            f11 = Dp.m6839constructorimpl(0);
        }
        return textFieldDefaults.m2449supportingTextPaddinga9UjIt4$material3_release(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2435textFieldWithLabelPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 2) != 0) {
            f8 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 4) != 0) {
            f10 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        if ((i10 & 8) != 0) {
            f11 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        return textFieldDefaults.m2450textFieldWithLabelPaddinga9UjIt4(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2436textFieldWithoutLabelPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f8, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 2) != 0) {
            f8 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 4) != 0) {
            f10 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i10 & 8) != 0) {
            f11 = TextFieldImplKt.getTextFieldPadding();
        }
        return textFieldDefaults.m2451textFieldWithoutLabelPaddinga9UjIt4(f, f8, f10, f11);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ed  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    /* JADX INFO: renamed from: Container-4EFweAY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2437Container4EFweAY(boolean r22, boolean r23, androidx.compose.foundation.interaction.InteractionSource r24, androidx.compose.ui.Modifier r25, androidx.compose.material3.TextFieldColors r26, androidx.compose.ui.graphics.Shape r27, float r28, float r29, androidx.compose.runtime.Composer r30, int r31, int r32) {
        /*
            Method dump skipped, instruction units count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.m2437Container4EFweAY(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.ui.Modifier, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, float, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x012a  */
    @androidx.compose.runtime.ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @d9.e
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ContainerBox(boolean r21, boolean r22, androidx.compose.foundation.interaction.InteractionSource r23, androidx.compose.material3.TextFieldColors r24, androidx.compose.ui.graphics.Shape r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.ContainerBox(boolean, boolean, androidx.compose.foundation.interaction.InteractionSource, androidx.compose.material3.TextFieldColors, androidx.compose.ui.graphics.Shape, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:279:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0125  */
    @androidx.compose.runtime.Composable
    @androidx.compose.material3.ExperimentalMaterial3Api
    @androidx.compose.runtime.ComposableInferredTarget(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DecorationBox(java.lang.String r36, s9.e r37, boolean r38, boolean r39, androidx.compose.ui.text.input.VisualTransformation r40, androidx.compose.foundation.interaction.InteractionSource r41, boolean r42, s9.e r43, s9.e r44, s9.e r45, s9.e r46, s9.e r47, s9.e r48, s9.e r49, androidx.compose.ui.graphics.Shape r50, androidx.compose.material3.TextFieldColors r51, androidx.compose.foundation.layout.PaddingValues r52, s9.e r53, androidx.compose.runtime.Composer r54, int r55, int r56, int r57) {
        /*
            Method dump skipped, instruction units count: 1171
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TextFieldDefaults.DecorationBox(java.lang.String, s9.e, boolean, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.interaction.InteractionSource, boolean, s9.e, s9.e, s9.e, s9.e, s9.e, s9.e, s9.e, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.foundation.layout.PaddingValues, s9.e, androidx.compose.runtime.Composer, int, int, int):void");
    }

    @Composable
    public final TextFieldColors colors(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(831731228, i10, -1, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:336)");
        }
        TextFieldColors defaultTextFieldColors = getDefaultTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i10 << 3) & 112);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTextFieldColors;
    }

    @Composable
    /* JADX INFO: renamed from: colors-0hiis_0, reason: not valid java name */
    public final TextFieldColors m2438colors0hiis_0(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, TextSelectionColors textSelectionColors, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j50, long j51, Composer composer, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        long j52;
        TextSelectionColors textSelectionColors2;
        long jM4168getUnspecified0d7_KjU = (i15 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j10;
        long jM4168getUnspecified0d7_KjU2 = (i15 & 2) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j11;
        long jM4168getUnspecified0d7_KjU3 = (i15 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j12;
        long jM4168getUnspecified0d7_KjU4 = (i15 & 8) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j13;
        long jM4168getUnspecified0d7_KjU5 = (i15 & 16) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j14;
        long jM4168getUnspecified0d7_KjU6 = (i15 & 32) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j15;
        long jM4168getUnspecified0d7_KjU7 = (i15 & 64) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j16;
        long j53 = jM4168getUnspecified0d7_KjU;
        long jM4168getUnspecified0d7_KjU8 = (i15 & 128) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j17;
        long jM4168getUnspecified0d7_KjU9 = (i15 & 256) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j18;
        long jM4168getUnspecified0d7_KjU10 = (i15 & 512) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j19;
        TextSelectionColors textSelectionColors3 = (i15 & 1024) != 0 ? null : textSelectionColors;
        long jM4168getUnspecified0d7_KjU11 = (i15 & 2048) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j20;
        long jM4168getUnspecified0d7_KjU12 = (i15 & 4096) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j21;
        long jM4168getUnspecified0d7_KjU13 = (i15 & 8192) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j22;
        long jM4168getUnspecified0d7_KjU14 = (i15 & 16384) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j23;
        long jM4168getUnspecified0d7_KjU15 = (32768 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j24;
        long jM4168getUnspecified0d7_KjU16 = (65536 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j25;
        long jM4168getUnspecified0d7_KjU17 = (131072 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j26;
        long jM4168getUnspecified0d7_KjU18 = (262144 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j27;
        long jM4168getUnspecified0d7_KjU19 = (524288 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j28;
        long jM4168getUnspecified0d7_KjU20 = (1048576 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j29;
        long jM4168getUnspecified0d7_KjU21 = (2097152 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j30;
        long jM4168getUnspecified0d7_KjU22 = (4194304 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j31;
        long jM4168getUnspecified0d7_KjU23 = (8388608 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j32;
        long jM4168getUnspecified0d7_KjU24 = (16777216 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j33;
        long jM4168getUnspecified0d7_KjU25 = (33554432 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j34;
        long jM4168getUnspecified0d7_KjU26 = (67108864 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j35;
        long jM4168getUnspecified0d7_KjU27 = (134217728 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j36;
        long jM4168getUnspecified0d7_KjU28 = (268435456 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j37;
        long jM4168getUnspecified0d7_KjU29 = (536870912 & i15) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j38;
        long jM4168getUnspecified0d7_KjU30 = (i15 & 1073741824) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j39;
        long jM4168getUnspecified0d7_KjU31 = (i16 & 1) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j40;
        long jM4168getUnspecified0d7_KjU32 = (i16 & 2) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j41;
        long jM4168getUnspecified0d7_KjU33 = (i16 & 4) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j42;
        long jM4168getUnspecified0d7_KjU34 = (i16 & 8) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j43;
        long jM4168getUnspecified0d7_KjU35 = (i16 & 16) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j44;
        long jM4168getUnspecified0d7_KjU36 = (i16 & 32) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j45;
        long jM4168getUnspecified0d7_KjU37 = (i16 & 64) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j46;
        long jM4168getUnspecified0d7_KjU38 = (i16 & 128) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j47;
        long jM4168getUnspecified0d7_KjU39 = (i16 & 256) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j48;
        long jM4168getUnspecified0d7_KjU40 = (i16 & 512) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j49;
        long jM4168getUnspecified0d7_KjU41 = (i16 & 1024) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j50;
        long jM4168getUnspecified0d7_KjU42 = (i16 & 2048) != 0 ? Color.Companion.m4168getUnspecified0d7_KjU() : j51;
        if (ComposerKt.isTraceInProgress()) {
            j52 = jM4168getUnspecified0d7_KjU42;
            textSelectionColors2 = textSelectionColors3;
            ComposerKt.traceEventStart(1513344955, i10, i11, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:438)");
        } else {
            j52 = jM4168getUnspecified0d7_KjU42;
            textSelectionColors2 = textSelectionColors3;
        }
        TextFieldColors textFieldColorsM2375copyejIjP34 = getDefaultTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i14 >> 6) & 112).m2375copyejIjP34(j53, jM4168getUnspecified0d7_KjU2, jM4168getUnspecified0d7_KjU3, jM4168getUnspecified0d7_KjU4, jM4168getUnspecified0d7_KjU5, jM4168getUnspecified0d7_KjU6, jM4168getUnspecified0d7_KjU7, jM4168getUnspecified0d7_KjU8, jM4168getUnspecified0d7_KjU9, jM4168getUnspecified0d7_KjU10, textSelectionColors2, jM4168getUnspecified0d7_KjU11, jM4168getUnspecified0d7_KjU12, jM4168getUnspecified0d7_KjU13, jM4168getUnspecified0d7_KjU14, jM4168getUnspecified0d7_KjU15, jM4168getUnspecified0d7_KjU16, jM4168getUnspecified0d7_KjU17, jM4168getUnspecified0d7_KjU18, jM4168getUnspecified0d7_KjU19, jM4168getUnspecified0d7_KjU20, jM4168getUnspecified0d7_KjU21, jM4168getUnspecified0d7_KjU22, jM4168getUnspecified0d7_KjU23, jM4168getUnspecified0d7_KjU24, jM4168getUnspecified0d7_KjU25, jM4168getUnspecified0d7_KjU26, jM4168getUnspecified0d7_KjU27, jM4168getUnspecified0d7_KjU28, jM4168getUnspecified0d7_KjU29, jM4168getUnspecified0d7_KjU30, jM4168getUnspecified0d7_KjU31, jM4168getUnspecified0d7_KjU32, jM4168getUnspecified0d7_KjU33, jM4168getUnspecified0d7_KjU34, jM4168getUnspecified0d7_KjU35, jM4168getUnspecified0d7_KjU36, jM4168getUnspecified0d7_KjU37, jM4168getUnspecified0d7_KjU38, jM4168getUnspecified0d7_KjU39, jM4168getUnspecified0d7_KjU40, jM4168getUnspecified0d7_KjU41, j52);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return textFieldColorsM2375copyejIjP34;
    }

    /* JADX INFO: renamed from: contentPaddingWithLabel-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2439contentPaddingWithLabela9UjIt4(float f, float f8, float f10, float f11) {
        return PaddingKt.m689PaddingValuesa9UjIt4(f, f10, f8, f11);
    }

    /* JADX INFO: renamed from: contentPaddingWithoutLabel-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2440contentPaddingWithoutLabela9UjIt4(float f, float f8, float f10, float f11) {
        return PaddingKt.m689PaddingValuesa9UjIt4(f, f8, f10, f11);
    }

    @Composable
    public final TextFieldColors getDefaultTextFieldColors(ColorScheme colorScheme, Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1341970309, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-defaultTextFieldColors> (TextFieldDefaults.kt:486)");
        }
        TextFieldColors defaultTextFieldColorsCached$material3_release = colorScheme.getDefaultTextFieldColorsCached$material3_release();
        composer.startReplaceGroup(27085453);
        if (defaultTextFieldColorsCached$material3_release == null) {
            FilledTextFieldTokens filledTextFieldTokens = FilledTextFieldTokens.INSTANCE;
            TextFieldColors textFieldColors = new TextFieldColors(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusInputColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledInputColor()), filledTextFieldTokens.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorInputColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getCaretColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorFocusCaretColor()), (TextSelectionColors) composer.consume(TextSelectionColorsKt.getLocalTextSelectionColors()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusActiveIndicatorColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getActiveIndicatorColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledActiveIndicatorColor()), filledTextFieldTokens.getDisabledActiveIndicatorOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorActiveIndicatorColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getLeadingIconColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledLeadingIconColor()), filledTextFieldTokens.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getTrailingIconColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledTrailingIconColor()), filledTextFieldTokens.getDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusLabelColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getLabelColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledLabelColor()), filledTextFieldTokens.getDisabledLabelOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorLabelColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPlaceholderColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledInputColor()), filledTextFieldTokens.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getFocusSupportingColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getSupportingColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getDisabledSupportingColor()), filledTextFieldTokens.getDisabledSupportingOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getErrorSupportingColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor()), filledTextFieldTokens.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor()), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor()), Color.m4131copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor()), filledTextFieldTokens.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, filledTextFieldTokens.getInputSuffixColor()), null);
            colorScheme.setDefaultTextFieldColorsCached$material3_release(textFieldColors);
            defaultTextFieldColorsCached$material3_release = textFieldColors;
        }
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return defaultTextFieldColorsCached$material3_release;
    }

    @Composable
    public final Shape getFilledShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(611926497, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-filledShape> (TextFieldDefaults.kt:621)");
        }
        Shape shape = getShape(composer, i10 & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shape;
    }

    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2441getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getFocusedIndicatorThickness-D9Ej5fM, reason: not valid java name */
    public final float m2442getFocusedIndicatorThicknessD9Ej5fM() {
        return FocusedIndicatorThickness;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m2443getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m2444getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    @Composable
    public final Shape getOutlinedShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-584749279, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-outlinedShape> (TextFieldDefaults.kt:613)");
        }
        Shape shape = OutlinedTextFieldDefaults.INSTANCE.getShape(composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shape;
    }

    @Composable
    public final Shape getShape(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1941327459, i10, -1, "androidx.compose.material3.TextFieldDefaults.<get-shape> (TextFieldDefaults.kt:60)");
        }
        Shape value = ShapesKt.getValue(FilledTextFieldTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return value;
    }

    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2445getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getUnfocusedIndicatorThickness-D9Ej5fM, reason: not valid java name */
    public final float m2446getUnfocusedIndicatorThicknessD9Ej5fM() {
        return UnfocusedIndicatorThickness;
    }

    @ExperimentalMaterial3Api
    /* JADX INFO: renamed from: indicatorLine-gv0btCI, reason: not valid java name */
    public final Modifier m2447indicatorLinegv0btCI(Modifier modifier, boolean z10, boolean z11, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f8) {
        return ComposedModifierKt.composed(modifier, InspectableValueKt.isDebugInspectorInfoEnabled() ? new TextFieldDefaults$indicatorLinegv0btCI$$inlined$debugInspectorInfo$1(z10, z11, interactionSource, textFieldColors, f, f8) : InspectableValueKt.getNoInspectorInfo(), new TextFieldDefaults$indicatorLine$2(interactionSource, z10, z11, textFieldColors, f, f8));
    }

    @d9.e
    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2448outlinedTextFieldPaddinga9UjIt4(float f, float f8, float f10, float f11) {
        return OutlinedTextFieldDefaults.INSTANCE.m2102contentPaddinga9UjIt4(f, f8, f10, f11);
    }

    /* JADX INFO: renamed from: supportingTextPadding-a9UjIt4$material3_release, reason: not valid java name */
    public final PaddingValues m2449supportingTextPaddinga9UjIt4$material3_release(float f, float f8, float f10, float f11) {
        return PaddingKt.m689PaddingValuesa9UjIt4(f, f8, f10, f11);
    }

    @d9.e
    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2450textFieldWithLabelPaddinga9UjIt4(float f, float f8, float f10, float f11) {
        return m2439contentPaddingWithLabela9UjIt4(f, f8, f10, f11);
    }

    @d9.e
    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2451textFieldWithoutLabelPaddinga9UjIt4(float f, float f8, float f10, float f11) {
        return m2440contentPaddingWithoutLabela9UjIt4(f, f8, f10, f11);
    }
}
