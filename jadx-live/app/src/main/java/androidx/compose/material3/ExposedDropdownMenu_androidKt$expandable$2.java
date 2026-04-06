package androidx.compose.material3;

import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExposedDropdownMenu_androidKt$expandable$2 extends t implements s9.c {
    final /* synthetic */ String $anchorType;
    final /* synthetic */ String $collapsedDescription;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ String $expandedDescription;
    final /* synthetic */ SoftwareKeyboardController $keyboardController;
    final /* synthetic */ s9.a $onExpandedChange;
    final /* synthetic */ String $toggleDescription;

    /* JADX INFO: renamed from: androidx.compose.material3.ExposedDropdownMenu_androidKt$expandable$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.a {
        final /* synthetic */ String $anchorType;
        final /* synthetic */ SoftwareKeyboardController $keyboardController;
        final /* synthetic */ s9.a $onExpandedChange;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(s9.a aVar, String str, SoftwareKeyboardController softwareKeyboardController) {
            super(0);
            this.$onExpandedChange = aVar;
            this.$anchorType = str;
            this.$keyboardController = softwareKeyboardController;
        }

        @Override // s9.a
        public final Boolean invoke() {
            SoftwareKeyboardController softwareKeyboardController;
            this.$onExpandedChange.invoke();
            if (MenuAnchorType.m1972equalsimpl0(this.$anchorType, MenuAnchorType.Companion.m1976getPrimaryEditableMg6Rgbw()) && (softwareKeyboardController = this.$keyboardController) != null) {
                softwareKeyboardController.show();
            }
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$expandable$2(String str, boolean z10, String str2, String str3, String str4, s9.a aVar, SoftwareKeyboardController softwareKeyboardController) {
        super(1);
        this.$anchorType = str;
        this.$expanded = z10;
        this.$expandedDescription = str2;
        this.$collapsedDescription = str3;
        this.$toggleDescription = str4;
        this.$onExpandedChange = aVar;
        this.$keyboardController = softwareKeyboardController;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SemanticsPropertyReceiver) obj);
        return r0.f1833a;
    }

    public final void invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        if (MenuAnchorType.m1972equalsimpl0(this.$anchorType, MenuAnchorType.Companion.m1978getSecondaryEditableMg6Rgbw())) {
            SemanticsPropertiesKt.m6094setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m6075getButtono7Vup1c());
            SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, this.$expanded ? this.$expandedDescription : this.$collapsedDescription);
            SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, this.$toggleDescription);
        } else {
            SemanticsPropertiesKt.m6094setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m6078getDropdownListo7Vup1c());
        }
        SemanticsPropertiesKt.onClick$default(semanticsPropertyReceiver, null, new AnonymousClass1(this.$onExpandedChange, this.$anchorType, this.$keyboardController), 1, null);
    }
}
