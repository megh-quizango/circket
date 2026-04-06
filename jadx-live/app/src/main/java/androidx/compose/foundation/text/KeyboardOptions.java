package androidx.compose.foundation.text;

import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import d9.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class KeyboardOptions {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final KeyboardOptions Default = new KeyboardOptions(0, (Boolean) null, 0, 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 127, (k) null);
    private static final KeyboardOptions SecureTextField = new KeyboardOptions(0, Boolean.FALSE, KeyboardType.Companion.m6544getPasswordPjHm6EE(), 0, (PlatformImeOptions) (0 == true ? 1 : 0), (Boolean) (0 == true ? 1 : 0), (LocaleList) null, 121, (k) null);
    private final Boolean autoCorrectEnabled;
    private final int capitalization;
    private final LocaleList hintLocales;
    private final int imeAction;
    private final int keyboardType;
    private final PlatformImeOptions platformImeOptions;
    private final Boolean showKeyboardOnFocus;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        @Stable
        public static /* synthetic */ void getDefault$annotations() {
        }

        @Stable
        public static /* synthetic */ void getSecureTextField$foundation_release$annotations() {
        }

        public final KeyboardOptions getDefault() {
            return KeyboardOptions.Default;
        }

        public final KeyboardOptions getSecureTextField$foundation_release() {
            return KeyboardOptions.SecureTextField;
        }

        private Companion() {
        }
    }

    public /* synthetic */ KeyboardOptions(int i10, Boolean bool, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList, k kVar) {
        this(i10, bool, i11, i12, platformImeOptions, bool2, localeList);
    }

    /* JADX INFO: renamed from: copy-3m2b7yw$default, reason: not valid java name */
    public static /* synthetic */ KeyboardOptions m1021copy3m2b7yw$default(KeyboardOptions keyboardOptions, int i10, boolean z10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = keyboardOptions.capitalization;
        }
        if ((i13 & 2) != 0) {
            z10 = keyboardOptions.getAutoCorrectOrDefault();
        }
        if ((i13 & 4) != 0) {
            i11 = keyboardOptions.keyboardType;
        }
        if ((i13 & 8) != 0) {
            i12 = keyboardOptions.imeAction;
        }
        return keyboardOptions.m1027copy3m2b7yw(i10, z10, i11, i12);
    }

    /* JADX INFO: renamed from: copy-INvB4aQ$default, reason: not valid java name */
    public static /* synthetic */ KeyboardOptions m1022copyINvB4aQ$default(KeyboardOptions keyboardOptions, int i10, Boolean bool, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList, int i13, Object obj) {
        LocaleList localeList2;
        Boolean bool3;
        int i14;
        PlatformImeOptions platformImeOptions2;
        Boolean bool4;
        int i15;
        KeyboardOptions keyboardOptions2;
        int i16;
        if ((i13 & 1) != 0) {
            i10 = keyboardOptions.capitalization;
        }
        if ((i13 & 2) != 0) {
            bool = keyboardOptions.autoCorrectEnabled;
        }
        if ((i13 & 4) != 0) {
            i11 = keyboardOptions.keyboardType;
        }
        if ((i13 & 8) != 0) {
            i12 = keyboardOptions.imeAction;
        }
        if ((i13 & 16) != 0) {
            platformImeOptions = keyboardOptions.platformImeOptions;
        }
        if ((i13 & 32) != 0) {
            bool2 = null;
        }
        if ((i13 & 64) != 0) {
            localeList2 = null;
            platformImeOptions2 = platformImeOptions;
            bool3 = bool2;
            i15 = i11;
            i14 = i12;
            i16 = i10;
            bool4 = bool;
            keyboardOptions2 = keyboardOptions;
        } else {
            localeList2 = localeList;
            bool3 = bool2;
            i14 = i12;
            platformImeOptions2 = platformImeOptions;
            bool4 = bool;
            i15 = i11;
            keyboardOptions2 = keyboardOptions;
            i16 = i10;
        }
        return keyboardOptions2.m1028copyINvB4aQ(i16, bool4, i15, i14, platformImeOptions2, bool3, localeList2);
    }

    /* JADX INFO: renamed from: copy-ij11fho$default, reason: not valid java name */
    public static /* synthetic */ KeyboardOptions m1024copyij11fho$default(KeyboardOptions keyboardOptions, int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = keyboardOptions.capitalization;
        }
        if ((i13 & 2) != 0) {
            z10 = keyboardOptions.getAutoCorrectOrDefault();
        }
        if ((i13 & 4) != 0) {
            i11 = keyboardOptions.keyboardType;
        }
        if ((i13 & 8) != 0) {
            i12 = keyboardOptions.imeAction;
        }
        if ((i13 & 16) != 0) {
            platformImeOptions = keyboardOptions.platformImeOptions;
        }
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        int i14 = i11;
        return keyboardOptions.m1030copyij11fho(i10, z10, i14, i12, platformImeOptions2);
    }

    @e
    public static /* synthetic */ void getAutoCorrect$annotations() {
    }

    private final boolean getAutoCorrectOrDefault() {
        Boolean bool = this.autoCorrectEnabled;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: getCapitalizationOrDefault-IUNYP9k, reason: not valid java name */
    private final int m1025getCapitalizationOrDefaultIUNYP9k() {
        KeyboardCapitalization keyboardCapitalizationM6505boximpl = KeyboardCapitalization.m6505boximpl(this.capitalization);
        int iM6511unboximpl = keyboardCapitalizationM6505boximpl.m6511unboximpl();
        KeyboardCapitalization.Companion companion = KeyboardCapitalization.Companion;
        if (KeyboardCapitalization.m6508equalsimpl0(iM6511unboximpl, companion.m6520getUnspecifiedIUNYP9k())) {
            keyboardCapitalizationM6505boximpl = null;
        }
        return keyboardCapitalizationM6505boximpl != null ? keyboardCapitalizationM6505boximpl.m6511unboximpl() : companion.m6518getNoneIUNYP9k();
    }

    private final LocaleList getHintLocalesOrDefault() {
        LocaleList localeList = this.hintLocales;
        return localeList == null ? LocaleList.Companion.getEmpty() : localeList;
    }

    /* JADX INFO: renamed from: getKeyboardTypeOrDefault-PjHm6EE, reason: not valid java name */
    private final int m1026getKeyboardTypeOrDefaultPjHm6EE() {
        KeyboardType keyboardTypeM6522boximpl = KeyboardType.m6522boximpl(this.keyboardType);
        int iM6528unboximpl = keyboardTypeM6522boximpl.m6528unboximpl();
        KeyboardType.Companion companion = KeyboardType.Companion;
        if (KeyboardType.m6525equalsimpl0(iM6528unboximpl, companion.m6547getUnspecifiedPjHm6EE())) {
            keyboardTypeM6522boximpl = null;
        }
        return keyboardTypeM6522boximpl != null ? keyboardTypeM6522boximpl.m6528unboximpl() : companion.m6546getTextPjHm6EE();
    }

    @e
    public static /* synthetic */ void getShouldShowKeyboardOnFocus$annotations() {
    }

    private final boolean isCompletelyUnspecified() {
        return KeyboardCapitalization.m6508equalsimpl0(this.capitalization, KeyboardCapitalization.Companion.m6520getUnspecifiedIUNYP9k()) && this.autoCorrectEnabled == null && KeyboardType.m6525equalsimpl0(this.keyboardType, KeyboardType.Companion.m6547getUnspecifiedPjHm6EE()) && ImeAction.m6472equalsimpl0(this.imeAction, ImeAction.Companion.m6493getUnspecifiedeUduSuo()) && this.platformImeOptions == null && this.showKeyboardOnFocus == null && this.hintLocales == null;
    }

    public static /* synthetic */ ImeOptions toImeOptions$foundation_release$default(KeyboardOptions keyboardOptions, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = ImeOptions.Companion.getDefault().getSingleLine();
        }
        return keyboardOptions.toImeOptions$foundation_release(z10);
    }

    @e
    /* JADX INFO: renamed from: copy-3m2b7yw, reason: not valid java name */
    public final /* synthetic */ KeyboardOptions m1027copy3m2b7yw(int i10, boolean z10, int i11, int i12) {
        return new KeyboardOptions(i10, Boolean.valueOf(z10), i11, i12, this.platformImeOptions, this.showKeyboardOnFocus, this.hintLocales, (k) null);
    }

    /* JADX INFO: renamed from: copy-INvB4aQ, reason: not valid java name */
    public final KeyboardOptions m1028copyINvB4aQ(int i10, Boolean bool, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList) {
        return new KeyboardOptions(i10, bool, i11, i12, platformImeOptions, bool2, localeList, (k) null);
    }

    @e
    /* JADX INFO: renamed from: copy-ij11fho, reason: not valid java name */
    public final /* synthetic */ KeyboardOptions m1030copyij11fho(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions) {
        return new KeyboardOptions(i10, Boolean.valueOf(z10), i11, i12, platformImeOptions, this.showKeyboardOnFocus, this.hintLocales, (k) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyboardOptions)) {
            return false;
        }
        KeyboardOptions keyboardOptions = (KeyboardOptions) obj;
        return KeyboardCapitalization.m6508equalsimpl0(this.capitalization, keyboardOptions.capitalization) && s.b(this.autoCorrectEnabled, keyboardOptions.autoCorrectEnabled) && KeyboardType.m6525equalsimpl0(this.keyboardType, keyboardOptions.keyboardType) && ImeAction.m6472equalsimpl0(this.imeAction, keyboardOptions.imeAction) && s.b(this.platformImeOptions, keyboardOptions.platformImeOptions) && s.b(this.showKeyboardOnFocus, keyboardOptions.showKeyboardOnFocus) && s.b(this.hintLocales, keyboardOptions.hintLocales);
    }

    @Stable
    public final KeyboardOptions fillUnspecifiedValuesWith$foundation_release(KeyboardOptions keyboardOptions) {
        if (keyboardOptions == null || keyboardOptions.isCompletelyUnspecified() || keyboardOptions.equals(this)) {
            return this;
        }
        if (isCompletelyUnspecified()) {
            return keyboardOptions;
        }
        KeyboardCapitalization keyboardCapitalizationM6505boximpl = KeyboardCapitalization.m6505boximpl(this.capitalization);
        if (KeyboardCapitalization.m6508equalsimpl0(keyboardCapitalizationM6505boximpl.m6511unboximpl(), KeyboardCapitalization.Companion.m6520getUnspecifiedIUNYP9k())) {
            keyboardCapitalizationM6505boximpl = null;
        }
        int iM6511unboximpl = keyboardCapitalizationM6505boximpl != null ? keyboardCapitalizationM6505boximpl.m6511unboximpl() : keyboardOptions.capitalization;
        Boolean bool = this.autoCorrectEnabled;
        if (bool == null) {
            bool = keyboardOptions.autoCorrectEnabled;
        }
        Boolean bool2 = bool;
        KeyboardType keyboardTypeM6522boximpl = KeyboardType.m6522boximpl(this.keyboardType);
        if (KeyboardType.m6525equalsimpl0(keyboardTypeM6522boximpl.m6528unboximpl(), KeyboardType.Companion.m6547getUnspecifiedPjHm6EE())) {
            keyboardTypeM6522boximpl = null;
        }
        int iM6528unboximpl = keyboardTypeM6522boximpl != null ? keyboardTypeM6522boximpl.m6528unboximpl() : keyboardOptions.keyboardType;
        ImeAction imeActionM6469boximpl = ImeAction.m6469boximpl(this.imeAction);
        ImeAction imeAction = ImeAction.m6472equalsimpl0(imeActionM6469boximpl.m6475unboximpl(), ImeAction.Companion.m6493getUnspecifiedeUduSuo()) ? null : imeActionM6469boximpl;
        int iM6475unboximpl = imeAction != null ? imeAction.m6475unboximpl() : keyboardOptions.imeAction;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        if (platformImeOptions == null) {
            platformImeOptions = keyboardOptions.platformImeOptions;
        }
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        Boolean bool3 = this.showKeyboardOnFocus;
        if (bool3 == null) {
            bool3 = keyboardOptions.showKeyboardOnFocus;
        }
        Boolean bool4 = bool3;
        LocaleList localeList = this.hintLocales;
        if (localeList == null) {
            localeList = keyboardOptions.hintLocales;
        }
        return new KeyboardOptions(iM6511unboximpl, bool2, iM6528unboximpl, iM6475unboximpl, platformImeOptions2, bool4, localeList, (k) null);
    }

    public final boolean getAutoCorrect() {
        return getAutoCorrectOrDefault();
    }

    public final Boolean getAutoCorrectEnabled() {
        return this.autoCorrectEnabled;
    }

    /* JADX INFO: renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m1031getCapitalizationIUNYP9k() {
        return this.capitalization;
    }

    public final LocaleList getHintLocales() {
        return this.hintLocales;
    }

    /* JADX INFO: renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m1032getImeActioneUduSuo() {
        return this.imeAction;
    }

    /* JADX INFO: renamed from: getImeActionOrDefault-eUduSuo$foundation_release, reason: not valid java name */
    public final int m1033getImeActionOrDefaulteUduSuo$foundation_release() {
        ImeAction imeActionM6469boximpl = ImeAction.m6469boximpl(this.imeAction);
        int iM6475unboximpl = imeActionM6469boximpl.m6475unboximpl();
        ImeAction.Companion companion = ImeAction.Companion;
        if (ImeAction.m6472equalsimpl0(iM6475unboximpl, companion.m6493getUnspecifiedeUduSuo())) {
            imeActionM6469boximpl = null;
        }
        return imeActionM6469boximpl != null ? imeActionM6469boximpl.m6475unboximpl() : companion.m6485getDefaulteUduSuo();
    }

    /* JADX INFO: renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m1034getKeyboardTypePjHm6EE() {
        return this.keyboardType;
    }

    public final PlatformImeOptions getPlatformImeOptions() {
        return this.platformImeOptions;
    }

    public final /* synthetic */ boolean getShouldShowKeyboardOnFocus() {
        Boolean bool = this.showKeyboardOnFocus;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Boolean getShowKeyboardOnFocus() {
        return this.showKeyboardOnFocus;
    }

    public final boolean getShowKeyboardOnFocusOrDefault$foundation_release() {
        Boolean bool = this.showKeyboardOnFocus;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public int hashCode() {
        int iM6509hashCodeimpl = KeyboardCapitalization.m6509hashCodeimpl(this.capitalization) * 31;
        Boolean bool = this.autoCorrectEnabled;
        int iM6473hashCodeimpl = (ImeAction.m6473hashCodeimpl(this.imeAction) + ((KeyboardType.m6526hashCodeimpl(this.keyboardType) + ((iM6509hashCodeimpl + (bool != null ? bool.hashCode() : 0)) * 31)) * 31)) * 31;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        int iHashCode = (iM6473hashCodeimpl + (platformImeOptions != null ? platformImeOptions.hashCode() : 0)) * 31;
        Boolean bool2 = this.showKeyboardOnFocus;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        LocaleList localeList = this.hintLocales;
        return iHashCode2 + (localeList != null ? localeList.hashCode() : 0);
    }

    public final KeyboardOptions merge(KeyboardOptions keyboardOptions) {
        KeyboardOptions keyboardOptionsFillUnspecifiedValuesWith$foundation_release;
        return (keyboardOptions == null || (keyboardOptionsFillUnspecifiedValuesWith$foundation_release = keyboardOptions.fillUnspecifiedValuesWith$foundation_release(this)) == null) ? this : keyboardOptionsFillUnspecifiedValuesWith$foundation_release;
    }

    public final ImeOptions toImeOptions$foundation_release(boolean z10) {
        return new ImeOptions(z10, m1025getCapitalizationOrDefaultIUNYP9k(), getAutoCorrectOrDefault(), m1026getKeyboardTypeOrDefaultPjHm6EE(), m1033getImeActionOrDefaulteUduSuo$foundation_release(), this.platformImeOptions, getHintLocalesOrDefault(), (k) null);
    }

    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) KeyboardCapitalization.m6510toStringimpl(this.capitalization)) + ", autoCorrectEnabled=" + this.autoCorrectEnabled + ", keyboardType=" + ((Object) KeyboardType.m6527toStringimpl(this.keyboardType)) + ", imeAction=" + ((Object) ImeAction.m6474toStringimpl(this.imeAction)) + ", platformImeOptions=" + this.platformImeOptions + "showKeyboardOnFocus=" + this.showKeyboardOnFocus + ", hintLocales=" + this.hintLocales + ')';
    }

    @e
    public /* synthetic */ KeyboardOptions(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool, LocaleList localeList, k kVar) {
        this(i10, z10, i11, i12, platformImeOptions, bool, localeList);
    }

    @e
    /* JADX INFO: renamed from: copy-INvB4aQ, reason: not valid java name */
    public final /* synthetic */ KeyboardOptions m1029copyINvB4aQ(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool, LocaleList localeList) {
        return new KeyboardOptions(i10, Boolean.valueOf(z10), i11, i12, platformImeOptions, bool, localeList, (k) null);
    }

    @e
    public /* synthetic */ KeyboardOptions(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, k kVar) {
        this(i10, z10, i11, i12, platformImeOptions);
    }

    @e
    public /* synthetic */ KeyboardOptions(int i10, boolean z10, int i11, int i12, k kVar) {
        this(i10, z10, i11, i12);
    }

    private KeyboardOptions(int i10, Boolean bool, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList) {
        this.capitalization = i10;
        this.autoCorrectEnabled = bool;
        this.keyboardType = i11;
        this.imeAction = i12;
        this.platformImeOptions = platformImeOptions;
        this.showKeyboardOnFocus = bool2;
        this.hintLocales = localeList;
    }

    /* JADX INFO: renamed from: copy-INvB4aQ$default, reason: not valid java name */
    public static /* synthetic */ KeyboardOptions m1023copyINvB4aQ$default(KeyboardOptions keyboardOptions, int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool, LocaleList localeList, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = keyboardOptions.capitalization;
        }
        if ((i13 & 2) != 0) {
            z10 = keyboardOptions.getAutoCorrectOrDefault();
        }
        if ((i13 & 4) != 0) {
            i11 = keyboardOptions.keyboardType;
        }
        if ((i13 & 8) != 0) {
            i12 = keyboardOptions.imeAction;
        }
        if ((i13 & 16) != 0) {
            platformImeOptions = keyboardOptions.platformImeOptions;
        }
        if ((i13 & 32) != 0) {
            bool = Boolean.valueOf(keyboardOptions.getShowKeyboardOnFocusOrDefault$foundation_release());
        }
        if ((i13 & 64) != 0) {
            localeList = keyboardOptions.hintLocales;
        }
        Boolean bool2 = bool;
        LocaleList localeList2 = localeList;
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        int i14 = i11;
        return keyboardOptions.m1029copyINvB4aQ(i10, z10, i14, i12, platformImeOptions2, bool2, localeList2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyboardOptions(int i10, Boolean bool, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool2, LocaleList localeList, int i13, k kVar) {
        int iM6520getUnspecifiedIUNYP9k = (i13 & 1) != 0 ? KeyboardCapitalization.Companion.m6520getUnspecifiedIUNYP9k() : i10;
        Boolean bool3 = (i13 & 2) != 0 ? null : bool;
        int iM6547getUnspecifiedPjHm6EE = (i13 & 4) != 0 ? KeyboardType.Companion.m6547getUnspecifiedPjHm6EE() : i11;
        int iM6493getUnspecifiedeUduSuo = (i13 & 8) != 0 ? ImeAction.Companion.m6493getUnspecifiedeUduSuo() : i12;
        PlatformImeOptions platformImeOptions2 = (i13 & 16) != 0 ? null : platformImeOptions;
        Boolean bool4 = (i13 & 32) != 0 ? null : bool2;
        this(iM6520getUnspecifiedIUNYP9k, bool3, iM6547getUnspecifiedPjHm6EE, iM6493getUnspecifiedeUduSuo, platformImeOptions2, bool4, (i13 & 64) == 0 ? localeList : null, (k) null);
    }

    public /* synthetic */ KeyboardOptions(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool, LocaleList localeList, int i13, k kVar) {
        this((i13 & 1) != 0 ? KeyboardCapitalization.Companion.m6520getUnspecifiedIUNYP9k() : i10, z10, (i13 & 4) != 0 ? KeyboardType.Companion.m6547getUnspecifiedPjHm6EE() : i11, (i13 & 8) != 0 ? ImeAction.Companion.m6493getUnspecifiedeUduSuo() : i12, (i13 & 16) != 0 ? null : platformImeOptions, (i13 & 32) != 0 ? null : bool, (i13 & 64) != 0 ? null : localeList, (k) null);
    }

    private KeyboardOptions(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, Boolean bool, LocaleList localeList) {
        this(i10, Boolean.valueOf(z10), i11, i12, platformImeOptions, bool, localeList, (k) null);
    }

    public /* synthetic */ KeyboardOptions(int i10, boolean z10, int i11, int i12, int i13, k kVar) {
        this((i13 & 1) != 0 ? KeyboardCapitalization.Companion.m6520getUnspecifiedIUNYP9k() : i10, (i13 & 2) != 0 ? Default.getAutoCorrectOrDefault() : z10, (i13 & 4) != 0 ? KeyboardType.Companion.m6547getUnspecifiedPjHm6EE() : i11, (i13 & 8) != 0 ? ImeAction.Companion.m6485getDefaulteUduSuo() : i12, (k) null);
    }

    private KeyboardOptions(int i10, boolean z10, int i11, int i12) {
        this(i10, Boolean.valueOf(z10), i11, i12, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 96, (k) null);
    }

    public /* synthetic */ KeyboardOptions(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions, int i13, k kVar) {
        this((i13 & 1) != 0 ? KeyboardCapitalization.Companion.m6518getNoneIUNYP9k() : i10, (i13 & 2) != 0 ? Default.getAutoCorrectOrDefault() : z10, (i13 & 4) != 0 ? KeyboardType.Companion.m6546getTextPjHm6EE() : i11, (i13 & 8) != 0 ? ImeAction.Companion.m6485getDefaulteUduSuo() : i12, (i13 & 16) != 0 ? null : platformImeOptions, (k) null);
    }

    private KeyboardOptions(int i10, boolean z10, int i11, int i12, PlatformImeOptions platformImeOptions) {
        this(i10, Boolean.valueOf(z10), i11, i12, platformImeOptions, Boolean.valueOf(Default.getShowKeyboardOnFocusOrDefault$foundation_release()), (LocaleList) null, 64, (k) null);
    }
}
