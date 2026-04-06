package androidx.compose.ui.text.input;

import androidx.compose.runtime.Immutable;
import androidx.compose.ui.text.intl.LocaleList;
import d9.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class ImeOptions {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final ImeOptions Default = new ImeOptions(false, 0, false, 0, 0, null, null, 127, null);
    private final boolean autoCorrect;
    private final int capitalization;
    private final LocaleList hintLocales;
    private final int imeAction;
    private final int keyboardType;
    private final PlatformImeOptions platformImeOptions;
    private final boolean singleLine;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final ImeOptions getDefault() {
            return ImeOptions.Default;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, LocaleList localeList, k kVar) {
        this(z10, i10, z11, i11, i12, platformImeOptions, localeList);
    }

    /* JADX INFO: renamed from: copy-YTHSh70$default, reason: not valid java name */
    public static /* synthetic */ ImeOptions m6494copyYTHSh70$default(ImeOptions imeOptions, boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = imeOptions.singleLine;
        }
        if ((i13 & 2) != 0) {
            i10 = imeOptions.capitalization;
        }
        if ((i13 & 4) != 0) {
            z11 = imeOptions.autoCorrect;
        }
        if ((i13 & 8) != 0) {
            i11 = imeOptions.keyboardType;
        }
        if ((i13 & 16) != 0) {
            i12 = imeOptions.imeAction;
        }
        if ((i13 & 32) != 0) {
            platformImeOptions = imeOptions.platformImeOptions;
        }
        int i14 = i12;
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        return imeOptions.m6497copyYTHSh70(z10, i10, z11, i11, i14, platformImeOptions2);
    }

    /* JADX INFO: renamed from: copy-uxg59PA$default, reason: not valid java name */
    public static /* synthetic */ ImeOptions m6495copyuxg59PA$default(ImeOptions imeOptions, boolean z10, int i10, boolean z11, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = imeOptions.singleLine;
        }
        if ((i13 & 2) != 0) {
            i10 = imeOptions.capitalization;
        }
        if ((i13 & 4) != 0) {
            z11 = imeOptions.autoCorrect;
        }
        if ((i13 & 8) != 0) {
            i11 = imeOptions.keyboardType;
        }
        if ((i13 & 16) != 0) {
            i12 = imeOptions.imeAction;
        }
        int i14 = i12;
        boolean z12 = z11;
        return imeOptions.m6498copyuxg59PA(z10, i10, z12, i11, i14);
    }

    /* JADX INFO: renamed from: copy-wBHncE4$default, reason: not valid java name */
    public static /* synthetic */ ImeOptions m6496copywBHncE4$default(ImeOptions imeOptions, boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, LocaleList localeList, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            z10 = imeOptions.singleLine;
        }
        if ((i13 & 2) != 0) {
            i10 = imeOptions.capitalization;
        }
        if ((i13 & 4) != 0) {
            z11 = imeOptions.autoCorrect;
        }
        if ((i13 & 8) != 0) {
            i11 = imeOptions.keyboardType;
        }
        if ((i13 & 16) != 0) {
            i12 = imeOptions.imeAction;
        }
        if ((i13 & 32) != 0) {
            platformImeOptions = imeOptions.platformImeOptions;
        }
        if ((i13 & 64) != 0) {
            localeList = imeOptions.hintLocales;
        }
        PlatformImeOptions platformImeOptions2 = platformImeOptions;
        LocaleList localeList2 = localeList;
        int i14 = i12;
        boolean z12 = z11;
        return imeOptions.m6499copywBHncE4(z10, i10, z12, i11, i14, platformImeOptions2, localeList2);
    }

    @e
    /* JADX INFO: renamed from: copy-YTHSh70, reason: not valid java name */
    public final /* synthetic */ ImeOptions m6497copyYTHSh70(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions) {
        return new ImeOptions(z10, i10, z11, i11, i12, platformImeOptions, this.hintLocales, (k) null);
    }

    @e
    /* JADX INFO: renamed from: copy-uxg59PA, reason: not valid java name */
    public final /* synthetic */ ImeOptions m6498copyuxg59PA(boolean z10, int i10, boolean z11, int i11, int i12) {
        return new ImeOptions(z10, i10, z11, i11, i12, this.platformImeOptions, this.hintLocales, (k) null);
    }

    /* JADX INFO: renamed from: copy-wBHncE4, reason: not valid java name */
    public final ImeOptions m6499copywBHncE4(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, LocaleList localeList) {
        return new ImeOptions(z10, i10, z11, i11, i12, platformImeOptions, localeList, (k) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImeOptions)) {
            return false;
        }
        ImeOptions imeOptions = (ImeOptions) obj;
        return this.singleLine == imeOptions.singleLine && KeyboardCapitalization.m6508equalsimpl0(this.capitalization, imeOptions.capitalization) && this.autoCorrect == imeOptions.autoCorrect && KeyboardType.m6525equalsimpl0(this.keyboardType, imeOptions.keyboardType) && ImeAction.m6472equalsimpl0(this.imeAction, imeOptions.imeAction) && s.b(this.platformImeOptions, imeOptions.platformImeOptions) && s.b(this.hintLocales, imeOptions.hintLocales);
    }

    public final boolean getAutoCorrect() {
        return this.autoCorrect;
    }

    /* JADX INFO: renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m6500getCapitalizationIUNYP9k() {
        return this.capitalization;
    }

    public final LocaleList getHintLocales() {
        return this.hintLocales;
    }

    /* JADX INFO: renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m6501getImeActioneUduSuo() {
        return this.imeAction;
    }

    /* JADX INFO: renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m6502getKeyboardTypePjHm6EE() {
        return this.keyboardType;
    }

    public final PlatformImeOptions getPlatformImeOptions() {
        return this.platformImeOptions;
    }

    public final boolean getSingleLine() {
        return this.singleLine;
    }

    public int hashCode() {
        int iM6473hashCodeimpl = (ImeAction.m6473hashCodeimpl(this.imeAction) + ((KeyboardType.m6526hashCodeimpl(this.keyboardType) + a5.a.d((KeyboardCapitalization.m6509hashCodeimpl(this.capitalization) + (Boolean.hashCode(this.singleLine) * 31)) * 31, 31, this.autoCorrect)) * 31)) * 31;
        PlatformImeOptions platformImeOptions = this.platformImeOptions;
        return this.hintLocales.hashCode() + ((iM6473hashCodeimpl + (platformImeOptions != null ? platformImeOptions.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "ImeOptions(singleLine=" + this.singleLine + ", capitalization=" + ((Object) KeyboardCapitalization.m6510toStringimpl(this.capitalization)) + ", autoCorrect=" + this.autoCorrect + ", keyboardType=" + ((Object) KeyboardType.m6527toStringimpl(this.keyboardType)) + ", imeAction=" + ((Object) ImeAction.m6474toStringimpl(this.imeAction)) + ", platformImeOptions=" + this.platformImeOptions + ", hintLocales=" + this.hintLocales + ')';
    }

    @e
    public /* synthetic */ ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, k kVar) {
        this(z10, i10, z11, i11, i12, platformImeOptions);
    }

    @e
    public /* synthetic */ ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, k kVar) {
        this(z10, i10, z11, i11, i12);
    }

    private ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, LocaleList localeList) {
        this.singleLine = z10;
        this.capitalization = i10;
        this.autoCorrect = z11;
        this.keyboardType = i11;
        this.imeAction = i12;
        this.platformImeOptions = platformImeOptions;
        this.hintLocales = localeList;
    }

    public /* synthetic */ ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, LocaleList localeList, int i13, k kVar) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? KeyboardCapitalization.Companion.m6518getNoneIUNYP9k() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? KeyboardType.Companion.m6546getTextPjHm6EE() : i11, (i13 & 16) != 0 ? ImeAction.Companion.m6485getDefaulteUduSuo() : i12, (i13 & 32) != 0 ? null : platformImeOptions, (i13 & 64) != 0 ? LocaleList.Companion.getEmpty() : localeList, (k) null);
    }

    public /* synthetic */ ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions, int i13, k kVar) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? KeyboardCapitalization.Companion.m6518getNoneIUNYP9k() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? KeyboardType.Companion.m6546getTextPjHm6EE() : i11, (i13 & 16) != 0 ? ImeAction.Companion.m6485getDefaulteUduSuo() : i12, (i13 & 32) != 0 ? null : platformImeOptions, (k) null);
    }

    private ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, PlatformImeOptions platformImeOptions) {
        this(z10, i10, z11, i11, i12, platformImeOptions, LocaleList.Companion.getEmpty(), (k) null);
    }

    public /* synthetic */ ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12, int i13, k kVar) {
        this((i13 & 1) != 0 ? false : z10, (i13 & 2) != 0 ? KeyboardCapitalization.Companion.m6518getNoneIUNYP9k() : i10, (i13 & 4) != 0 ? true : z11, (i13 & 8) != 0 ? KeyboardType.Companion.m6546getTextPjHm6EE() : i11, (i13 & 16) != 0 ? ImeAction.Companion.m6485getDefaulteUduSuo() : i12, (k) null);
    }

    private ImeOptions(boolean z10, int i10, boolean z11, int i11, int i12) {
        this(z10, i10, z11, i11, i12, null, null, 64, null);
    }
}
