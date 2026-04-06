package androidx.compose.ui.graphics;

import androidx.compose.runtime.Immutable;
import androidx.exifinterface.media.ExifInterface;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Immutable
public final class BlendMode {
    private final int value;
    public static final Companion Companion = new Companion(null);
    private static final int Clear = m4040constructorimpl(0);
    private static final int Src = m4040constructorimpl(1);
    private static final int Dst = m4040constructorimpl(2);
    private static final int SrcOver = m4040constructorimpl(3);
    private static final int DstOver = m4040constructorimpl(4);
    private static final int SrcIn = m4040constructorimpl(5);
    private static final int DstIn = m4040constructorimpl(6);
    private static final int SrcOut = m4040constructorimpl(7);
    private static final int DstOut = m4040constructorimpl(8);
    private static final int SrcAtop = m4040constructorimpl(9);
    private static final int DstAtop = m4040constructorimpl(10);
    private static final int Xor = m4040constructorimpl(11);
    private static final int Plus = m4040constructorimpl(12);
    private static final int Modulate = m4040constructorimpl(13);
    private static final int Screen = m4040constructorimpl(14);
    private static final int Overlay = m4040constructorimpl(15);
    private static final int Darken = m4040constructorimpl(16);
    private static final int Lighten = m4040constructorimpl(17);
    private static final int ColorDodge = m4040constructorimpl(18);
    private static final int ColorBurn = m4040constructorimpl(19);
    private static final int Hardlight = m4040constructorimpl(20);
    private static final int Softlight = m4040constructorimpl(21);
    private static final int Difference = m4040constructorimpl(22);
    private static final int Exclusion = m4040constructorimpl(23);
    private static final int Multiply = m4040constructorimpl(24);
    private static final int Hue = m4040constructorimpl(25);
    private static final int Saturation = m4040constructorimpl(26);
    private static final int Color = m4040constructorimpl(27);
    private static final int Luminosity = m4040constructorimpl(28);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        /* JADX INFO: renamed from: getClear-0nO6VwU, reason: not valid java name */
        public final int m4046getClear0nO6VwU() {
            return BlendMode.Clear;
        }

        /* JADX INFO: renamed from: getColor-0nO6VwU, reason: not valid java name */
        public final int m4047getColor0nO6VwU() {
            return BlendMode.Color;
        }

        /* JADX INFO: renamed from: getColorBurn-0nO6VwU, reason: not valid java name */
        public final int m4048getColorBurn0nO6VwU() {
            return BlendMode.ColorBurn;
        }

        /* JADX INFO: renamed from: getColorDodge-0nO6VwU, reason: not valid java name */
        public final int m4049getColorDodge0nO6VwU() {
            return BlendMode.ColorDodge;
        }

        /* JADX INFO: renamed from: getDarken-0nO6VwU, reason: not valid java name */
        public final int m4050getDarken0nO6VwU() {
            return BlendMode.Darken;
        }

        /* JADX INFO: renamed from: getDifference-0nO6VwU, reason: not valid java name */
        public final int m4051getDifference0nO6VwU() {
            return BlendMode.Difference;
        }

        /* JADX INFO: renamed from: getDst-0nO6VwU, reason: not valid java name */
        public final int m4052getDst0nO6VwU() {
            return BlendMode.Dst;
        }

        /* JADX INFO: renamed from: getDstAtop-0nO6VwU, reason: not valid java name */
        public final int m4053getDstAtop0nO6VwU() {
            return BlendMode.DstAtop;
        }

        /* JADX INFO: renamed from: getDstIn-0nO6VwU, reason: not valid java name */
        public final int m4054getDstIn0nO6VwU() {
            return BlendMode.DstIn;
        }

        /* JADX INFO: renamed from: getDstOut-0nO6VwU, reason: not valid java name */
        public final int m4055getDstOut0nO6VwU() {
            return BlendMode.DstOut;
        }

        /* JADX INFO: renamed from: getDstOver-0nO6VwU, reason: not valid java name */
        public final int m4056getDstOver0nO6VwU() {
            return BlendMode.DstOver;
        }

        /* JADX INFO: renamed from: getExclusion-0nO6VwU, reason: not valid java name */
        public final int m4057getExclusion0nO6VwU() {
            return BlendMode.Exclusion;
        }

        /* JADX INFO: renamed from: getHardlight-0nO6VwU, reason: not valid java name */
        public final int m4058getHardlight0nO6VwU() {
            return BlendMode.Hardlight;
        }

        /* JADX INFO: renamed from: getHue-0nO6VwU, reason: not valid java name */
        public final int m4059getHue0nO6VwU() {
            return BlendMode.Hue;
        }

        /* JADX INFO: renamed from: getLighten-0nO6VwU, reason: not valid java name */
        public final int m4060getLighten0nO6VwU() {
            return BlendMode.Lighten;
        }

        /* JADX INFO: renamed from: getLuminosity-0nO6VwU, reason: not valid java name */
        public final int m4061getLuminosity0nO6VwU() {
            return BlendMode.Luminosity;
        }

        /* JADX INFO: renamed from: getModulate-0nO6VwU, reason: not valid java name */
        public final int m4062getModulate0nO6VwU() {
            return BlendMode.Modulate;
        }

        /* JADX INFO: renamed from: getMultiply-0nO6VwU, reason: not valid java name */
        public final int m4063getMultiply0nO6VwU() {
            return BlendMode.Multiply;
        }

        /* JADX INFO: renamed from: getOverlay-0nO6VwU, reason: not valid java name */
        public final int m4064getOverlay0nO6VwU() {
            return BlendMode.Overlay;
        }

        /* JADX INFO: renamed from: getPlus-0nO6VwU, reason: not valid java name */
        public final int m4065getPlus0nO6VwU() {
            return BlendMode.Plus;
        }

        /* JADX INFO: renamed from: getSaturation-0nO6VwU, reason: not valid java name */
        public final int m4066getSaturation0nO6VwU() {
            return BlendMode.Saturation;
        }

        /* JADX INFO: renamed from: getScreen-0nO6VwU, reason: not valid java name */
        public final int m4067getScreen0nO6VwU() {
            return BlendMode.Screen;
        }

        /* JADX INFO: renamed from: getSoftlight-0nO6VwU, reason: not valid java name */
        public final int m4068getSoftlight0nO6VwU() {
            return BlendMode.Softlight;
        }

        /* JADX INFO: renamed from: getSrc-0nO6VwU, reason: not valid java name */
        public final int m4069getSrc0nO6VwU() {
            return BlendMode.Src;
        }

        /* JADX INFO: renamed from: getSrcAtop-0nO6VwU, reason: not valid java name */
        public final int m4070getSrcAtop0nO6VwU() {
            return BlendMode.SrcAtop;
        }

        /* JADX INFO: renamed from: getSrcIn-0nO6VwU, reason: not valid java name */
        public final int m4071getSrcIn0nO6VwU() {
            return BlendMode.SrcIn;
        }

        /* JADX INFO: renamed from: getSrcOut-0nO6VwU, reason: not valid java name */
        public final int m4072getSrcOut0nO6VwU() {
            return BlendMode.SrcOut;
        }

        /* JADX INFO: renamed from: getSrcOver-0nO6VwU, reason: not valid java name */
        public final int m4073getSrcOver0nO6VwU() {
            return BlendMode.SrcOver;
        }

        /* JADX INFO: renamed from: getXor-0nO6VwU, reason: not valid java name */
        public final int m4074getXor0nO6VwU() {
            return BlendMode.Xor;
        }

        private Companion() {
        }
    }

    private /* synthetic */ BlendMode(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BlendMode m4039boximpl(int i10) {
        return new BlendMode(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m4040constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4041equalsimpl(int i10, Object obj) {
        return (obj instanceof BlendMode) && i10 == ((BlendMode) obj).m4045unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4042equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4043hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m4044toStringimpl(int i10) {
        return m4042equalsimpl0(i10, Clear) ? "Clear" : m4042equalsimpl0(i10, Src) ? "Src" : m4042equalsimpl0(i10, Dst) ? "Dst" : m4042equalsimpl0(i10, SrcOver) ? "SrcOver" : m4042equalsimpl0(i10, DstOver) ? "DstOver" : m4042equalsimpl0(i10, SrcIn) ? "SrcIn" : m4042equalsimpl0(i10, DstIn) ? "DstIn" : m4042equalsimpl0(i10, SrcOut) ? "SrcOut" : m4042equalsimpl0(i10, DstOut) ? "DstOut" : m4042equalsimpl0(i10, SrcAtop) ? "SrcAtop" : m4042equalsimpl0(i10, DstAtop) ? "DstAtop" : m4042equalsimpl0(i10, Xor) ? "Xor" : m4042equalsimpl0(i10, Plus) ? "Plus" : m4042equalsimpl0(i10, Modulate) ? "Modulate" : m4042equalsimpl0(i10, Screen) ? "Screen" : m4042equalsimpl0(i10, Overlay) ? "Overlay" : m4042equalsimpl0(i10, Darken) ? "Darken" : m4042equalsimpl0(i10, Lighten) ? "Lighten" : m4042equalsimpl0(i10, ColorDodge) ? "ColorDodge" : m4042equalsimpl0(i10, ColorBurn) ? "ColorBurn" : m4042equalsimpl0(i10, Hardlight) ? "HardLight" : m4042equalsimpl0(i10, Softlight) ? "Softlight" : m4042equalsimpl0(i10, Difference) ? "Difference" : m4042equalsimpl0(i10, Exclusion) ? "Exclusion" : m4042equalsimpl0(i10, Multiply) ? "Multiply" : m4042equalsimpl0(i10, Hue) ? "Hue" : m4042equalsimpl0(i10, Saturation) ? ExifInterface.TAG_SATURATION : m4042equalsimpl0(i10, Color) ? "Color" : m4042equalsimpl0(i10, Luminosity) ? "Luminosity" : "Unknown";
    }

    public boolean equals(Object obj) {
        return m4041equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m4043hashCodeimpl(this.value);
    }

    public String toString() {
        return m4044toStringimpl(this.value);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m4045unboximpl() {
        return this.value;
    }
}
