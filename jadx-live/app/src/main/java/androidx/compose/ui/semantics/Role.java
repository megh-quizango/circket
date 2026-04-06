package androidx.compose.ui.semantics;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class Role {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Button = m6069constructorimpl(0);
    private static final int Checkbox = m6069constructorimpl(1);
    private static final int Switch = m6069constructorimpl(2);
    private static final int RadioButton = m6069constructorimpl(3);
    private static final int Tab = m6069constructorimpl(4);
    private static final int Image = m6069constructorimpl(5);
    private static final int DropdownList = m6069constructorimpl(6);
    private static final int ValuePicker = m6069constructorimpl(7);
    private static final int Carousel = m6069constructorimpl(8);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getButton-o7Vup1c, reason: not valid java name */
        public final int m6075getButtono7Vup1c() {
            return Role.Button;
        }

        /* JADX INFO: renamed from: getCarousel-o7Vup1c, reason: not valid java name */
        public final int m6076getCarouselo7Vup1c() {
            return Role.Carousel;
        }

        /* JADX INFO: renamed from: getCheckbox-o7Vup1c, reason: not valid java name */
        public final int m6077getCheckboxo7Vup1c() {
            return Role.Checkbox;
        }

        /* JADX INFO: renamed from: getDropdownList-o7Vup1c, reason: not valid java name */
        public final int m6078getDropdownListo7Vup1c() {
            return Role.DropdownList;
        }

        /* JADX INFO: renamed from: getImage-o7Vup1c, reason: not valid java name */
        public final int m6079getImageo7Vup1c() {
            return Role.Image;
        }

        /* JADX INFO: renamed from: getRadioButton-o7Vup1c, reason: not valid java name */
        public final int m6080getRadioButtono7Vup1c() {
            return Role.RadioButton;
        }

        /* JADX INFO: renamed from: getSwitch-o7Vup1c, reason: not valid java name */
        public final int m6081getSwitcho7Vup1c() {
            return Role.Switch;
        }

        /* JADX INFO: renamed from: getTab-o7Vup1c, reason: not valid java name */
        public final int m6082getTabo7Vup1c() {
            return Role.Tab;
        }

        /* JADX INFO: renamed from: getValuePicker-o7Vup1c, reason: not valid java name */
        public final int m6083getValuePickero7Vup1c() {
            return Role.ValuePicker;
        }

        private Companion() {
        }
    }

    private /* synthetic */ Role(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Role m6068boximpl(int i10) {
        return new Role(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    private static int m6069constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6070equalsimpl(int i10, Object obj) {
        return (obj instanceof Role) && i10 == ((Role) obj).m6074unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6071equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6072hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6073toStringimpl(int i10) {
        return m6071equalsimpl0(i10, Button) ? "Button" : m6071equalsimpl0(i10, Checkbox) ? "Checkbox" : m6071equalsimpl0(i10, Switch) ? "Switch" : m6071equalsimpl0(i10, RadioButton) ? "RadioButton" : m6071equalsimpl0(i10, Tab) ? "Tab" : m6071equalsimpl0(i10, Image) ? "Image" : m6071equalsimpl0(i10, DropdownList) ? "DropdownList" : m6071equalsimpl0(i10, ValuePicker) ? "Picker" : m6071equalsimpl0(i10, Carousel) ? "Carousel" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m6070equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m6072hashCodeimpl(this.value);
    }

    public String toString() {
        return m6073toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m6074unboximpl() {
        return this.value;
    }
}
