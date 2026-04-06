package androidx.compose.ui.text.style;

import androidx.compose.runtime.Immutable;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
public final class TextMotion {
    public static final int $stable = 0;
    private static final TextMotion Animated;
    public static final Companion Companion;
    private static final TextMotion Static;
    private final int linearity;
    private final boolean subpixelTextPositioning;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final TextMotion getAnimated() {
            return TextMotion.Animated;
        }

        public final TextMotion getStatic() {
            return TextMotion.Static;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Linearity {
        private final int value;
        public static final Companion Companion = new Companion(null);
        private static final int Linear = m6753constructorimpl(1);
        private static final int FontHinting = m6753constructorimpl(2);
        private static final int None = m6753constructorimpl(3);

        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        public static final class Companion {
            public /* synthetic */ Companion(k kVar) {
                this();
            }

            /* JADX INFO: renamed from: getFontHinting-4e0Vf04, reason: not valid java name */
            public final int m6759getFontHinting4e0Vf04() {
                return Linearity.FontHinting;
            }

            /* JADX INFO: renamed from: getLinear-4e0Vf04, reason: not valid java name */
            public final int m6760getLinear4e0Vf04() {
                return Linearity.Linear;
            }

            /* JADX INFO: renamed from: getNone-4e0Vf04, reason: not valid java name */
            public final int m6761getNone4e0Vf04() {
                return Linearity.None;
            }

            private Companion() {
            }
        }

        private /* synthetic */ Linearity(int i10) {
            this.value = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Linearity m6752boximpl(int i10) {
            return new Linearity(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        private static int m6753constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m6754equalsimpl(int i10, Object obj) {
            return (obj instanceof Linearity) && i10 == ((Linearity) obj).m6758unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m6755equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m6756hashCodeimpl(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m6757toStringimpl(int i10) {
            return m6755equalsimpl0(i10, Linear) ? "Linearity.Linear" : m6755equalsimpl0(i10, FontHinting) ? "Linearity.FontHinting" : m6755equalsimpl0(i10, None) ? "Linearity.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m6754equalsimpl(this.value, obj);
        }

        public int hashCode() {
            return m6756hashCodeimpl(this.value);
        }

        public String toString() {
            return m6757toStringimpl(this.value);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m6758unboximpl() {
            return this.value;
        }
    }

    static {
        k kVar = null;
        Companion = new Companion(kVar);
        Linearity.Companion companion = Linearity.Companion;
        Static = new TextMotion(companion.m6759getFontHinting4e0Vf04(), false, kVar);
        Animated = new TextMotion(companion.m6760getLinear4e0Vf04(), true, kVar);
    }

    public /* synthetic */ TextMotion(int i10, boolean z10, k kVar) {
        this(i10, z10);
    }

    /* JADX INFO: renamed from: copy-JdDtMQo$ui_text$default, reason: not valid java name */
    public static /* synthetic */ TextMotion m6749copyJdDtMQo$ui_text$default(TextMotion textMotion, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = textMotion.linearity;
        }
        if ((i11 & 2) != 0) {
            z10 = textMotion.subpixelTextPositioning;
        }
        return textMotion.m6750copyJdDtMQo$ui_text(i10, z10);
    }

    /* JADX INFO: renamed from: copy-JdDtMQo$ui_text, reason: not valid java name */
    public final TextMotion m6750copyJdDtMQo$ui_text(int i10, boolean z10) {
        return new TextMotion(i10, z10, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextMotion)) {
            return false;
        }
        TextMotion textMotion = (TextMotion) obj;
        return Linearity.m6755equalsimpl0(this.linearity, textMotion.linearity) && this.subpixelTextPositioning == textMotion.subpixelTextPositioning;
    }

    /* JADX INFO: renamed from: getLinearity-4e0Vf04$ui_text, reason: not valid java name */
    public final int m6751getLinearity4e0Vf04$ui_text() {
        return this.linearity;
    }

    public final boolean getSubpixelTextPositioning$ui_text() {
        return this.subpixelTextPositioning;
    }

    public int hashCode() {
        return Boolean.hashCode(this.subpixelTextPositioning) + (Linearity.m6756hashCodeimpl(this.linearity) * 31);
    }

    public String toString() {
        return equals(Static) ? "TextMotion.Static" : equals(Animated) ? "TextMotion.Animated" : "Invalid";
    }

    private TextMotion(int i10, boolean z10) {
        this.linearity = i10;
        this.subpixelTextPositioning = z10;
    }
}
