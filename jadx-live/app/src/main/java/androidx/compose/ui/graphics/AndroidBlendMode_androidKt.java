package androidx.compose.ui.graphics;

import android.graphics.PorterDuff;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.compose.ui.graphics.BlendMode;
import d9.o;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidBlendMode_androidKt {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[android.graphics.BlendMode.values().length];
            try {
                android.graphics.BlendMode unused = android.graphics.BlendMode.CLEAR;
                iArr[android.graphics.BlendMode.CLEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                android.graphics.BlendMode unused3 = android.graphics.BlendMode.SRC;
                iArr[android.graphics.BlendMode.SRC.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                android.graphics.BlendMode unused5 = android.graphics.BlendMode.DST;
                iArr[android.graphics.BlendMode.DST.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                android.graphics.BlendMode unused7 = android.graphics.BlendMode.SRC_OVER;
                iArr[android.graphics.BlendMode.SRC_OVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                android.graphics.BlendMode unused9 = android.graphics.BlendMode.DST_OVER;
                iArr[android.graphics.BlendMode.DST_OVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                android.graphics.BlendMode unused11 = android.graphics.BlendMode.SRC_IN;
                iArr[android.graphics.BlendMode.SRC_IN.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                android.graphics.BlendMode unused13 = android.graphics.BlendMode.DST_IN;
                iArr[android.graphics.BlendMode.DST_IN.ordinal()] = 7;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                android.graphics.BlendMode unused15 = android.graphics.BlendMode.SRC_OUT;
                iArr[android.graphics.BlendMode.SRC_OUT.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                android.graphics.BlendMode unused17 = android.graphics.BlendMode.DST_OUT;
                iArr[android.graphics.BlendMode.DST_OUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                android.graphics.BlendMode unused19 = android.graphics.BlendMode.SRC_ATOP;
                iArr[android.graphics.BlendMode.SRC_ATOP.ordinal()] = 10;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                android.graphics.BlendMode unused21 = android.graphics.BlendMode.DST_ATOP;
                iArr[android.graphics.BlendMode.DST_ATOP.ordinal()] = 11;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                android.graphics.BlendMode unused23 = android.graphics.BlendMode.XOR;
                iArr[android.graphics.BlendMode.XOR.ordinal()] = 12;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                android.graphics.BlendMode unused25 = android.graphics.BlendMode.PLUS;
                iArr[android.graphics.BlendMode.PLUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                android.graphics.BlendMode unused27 = android.graphics.BlendMode.MODULATE;
                iArr[android.graphics.BlendMode.MODULATE.ordinal()] = 14;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                android.graphics.BlendMode unused29 = android.graphics.BlendMode.SCREEN;
                iArr[android.graphics.BlendMode.SCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                android.graphics.BlendMode unused31 = android.graphics.BlendMode.OVERLAY;
                iArr[android.graphics.BlendMode.OVERLAY.ordinal()] = 16;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                android.graphics.BlendMode unused33 = android.graphics.BlendMode.DARKEN;
                iArr[android.graphics.BlendMode.DARKEN.ordinal()] = 17;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                android.graphics.BlendMode unused35 = android.graphics.BlendMode.LIGHTEN;
                iArr[android.graphics.BlendMode.LIGHTEN.ordinal()] = 18;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                android.graphics.BlendMode unused37 = android.graphics.BlendMode.COLOR_DODGE;
                iArr[android.graphics.BlendMode.COLOR_DODGE.ordinal()] = 19;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                android.graphics.BlendMode unused39 = android.graphics.BlendMode.COLOR_BURN;
                iArr[android.graphics.BlendMode.COLOR_BURN.ordinal()] = 20;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                android.graphics.BlendMode unused41 = android.graphics.BlendMode.HARD_LIGHT;
                iArr[android.graphics.BlendMode.HARD_LIGHT.ordinal()] = 21;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                android.graphics.BlendMode unused43 = android.graphics.BlendMode.SOFT_LIGHT;
                iArr[android.graphics.BlendMode.SOFT_LIGHT.ordinal()] = 22;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                android.graphics.BlendMode unused45 = android.graphics.BlendMode.DIFFERENCE;
                iArr[android.graphics.BlendMode.DIFFERENCE.ordinal()] = 23;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                android.graphics.BlendMode unused47 = android.graphics.BlendMode.EXCLUSION;
                iArr[android.graphics.BlendMode.EXCLUSION.ordinal()] = 24;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                android.graphics.BlendMode unused49 = android.graphics.BlendMode.MULTIPLY;
                iArr[android.graphics.BlendMode.MULTIPLY.ordinal()] = 25;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                android.graphics.BlendMode unused51 = android.graphics.BlendMode.HUE;
                iArr[android.graphics.BlendMode.HUE.ordinal()] = 26;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                android.graphics.BlendMode unused53 = android.graphics.BlendMode.SATURATION;
                iArr[android.graphics.BlendMode.SATURATION.ordinal()] = 27;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                android.graphics.BlendMode unused55 = android.graphics.BlendMode.COLOR;
                iArr[android.graphics.BlendMode.COLOR.ordinal()] = 28;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                android.graphics.BlendMode unused57 = android.graphics.BlendMode.LUMINOSITY;
                iArr[android.graphics.BlendMode.LUMINOSITY.ordinal()] = 29;
            } catch (NoSuchFieldError unused58) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: isSupported-s9anfk8, reason: not valid java name */
    public static final boolean m3979isSupporteds9anfk8(int i10) {
        return Build.VERSION.SDK_INT >= 29 || BlendMode.m4042equalsimpl0(i10, BlendMode.Companion.m4073getSrcOver0nO6VwU()) || m3981toPorterDuffModes9anfk8(i10) != PorterDuff.Mode.SRC_OVER;
    }

    @RequiresApi(29)
    /* JADX INFO: renamed from: toAndroidBlendMode-s9anfk8, reason: not valid java name */
    public static final android.graphics.BlendMode m3980toAndroidBlendModes9anfk8(int i10) {
        BlendMode.Companion companion = BlendMode.Companion;
        return BlendMode.m4042equalsimpl0(i10, companion.m4046getClear0nO6VwU()) ? android.graphics.BlendMode.CLEAR : BlendMode.m4042equalsimpl0(i10, companion.m4069getSrc0nO6VwU()) ? android.graphics.BlendMode.SRC : BlendMode.m4042equalsimpl0(i10, companion.m4052getDst0nO6VwU()) ? android.graphics.BlendMode.DST : BlendMode.m4042equalsimpl0(i10, companion.m4073getSrcOver0nO6VwU()) ? android.graphics.BlendMode.SRC_OVER : BlendMode.m4042equalsimpl0(i10, companion.m4056getDstOver0nO6VwU()) ? android.graphics.BlendMode.DST_OVER : BlendMode.m4042equalsimpl0(i10, companion.m4071getSrcIn0nO6VwU()) ? android.graphics.BlendMode.SRC_IN : BlendMode.m4042equalsimpl0(i10, companion.m4054getDstIn0nO6VwU()) ? android.graphics.BlendMode.DST_IN : BlendMode.m4042equalsimpl0(i10, companion.m4072getSrcOut0nO6VwU()) ? android.graphics.BlendMode.SRC_OUT : BlendMode.m4042equalsimpl0(i10, companion.m4055getDstOut0nO6VwU()) ? android.graphics.BlendMode.DST_OUT : BlendMode.m4042equalsimpl0(i10, companion.m4070getSrcAtop0nO6VwU()) ? android.graphics.BlendMode.SRC_ATOP : BlendMode.m4042equalsimpl0(i10, companion.m4053getDstAtop0nO6VwU()) ? android.graphics.BlendMode.DST_ATOP : BlendMode.m4042equalsimpl0(i10, companion.m4074getXor0nO6VwU()) ? android.graphics.BlendMode.XOR : BlendMode.m4042equalsimpl0(i10, companion.m4065getPlus0nO6VwU()) ? android.graphics.BlendMode.PLUS : BlendMode.m4042equalsimpl0(i10, companion.m4062getModulate0nO6VwU()) ? android.graphics.BlendMode.MODULATE : BlendMode.m4042equalsimpl0(i10, companion.m4067getScreen0nO6VwU()) ? android.graphics.BlendMode.SCREEN : BlendMode.m4042equalsimpl0(i10, companion.m4064getOverlay0nO6VwU()) ? android.graphics.BlendMode.OVERLAY : BlendMode.m4042equalsimpl0(i10, companion.m4050getDarken0nO6VwU()) ? android.graphics.BlendMode.DARKEN : BlendMode.m4042equalsimpl0(i10, companion.m4060getLighten0nO6VwU()) ? android.graphics.BlendMode.LIGHTEN : BlendMode.m4042equalsimpl0(i10, companion.m4049getColorDodge0nO6VwU()) ? android.graphics.BlendMode.COLOR_DODGE : BlendMode.m4042equalsimpl0(i10, companion.m4048getColorBurn0nO6VwU()) ? android.graphics.BlendMode.COLOR_BURN : BlendMode.m4042equalsimpl0(i10, companion.m4058getHardlight0nO6VwU()) ? android.graphics.BlendMode.HARD_LIGHT : BlendMode.m4042equalsimpl0(i10, companion.m4068getSoftlight0nO6VwU()) ? android.graphics.BlendMode.SOFT_LIGHT : BlendMode.m4042equalsimpl0(i10, companion.m4051getDifference0nO6VwU()) ? android.graphics.BlendMode.DIFFERENCE : BlendMode.m4042equalsimpl0(i10, companion.m4057getExclusion0nO6VwU()) ? android.graphics.BlendMode.EXCLUSION : BlendMode.m4042equalsimpl0(i10, companion.m4063getMultiply0nO6VwU()) ? android.graphics.BlendMode.MULTIPLY : BlendMode.m4042equalsimpl0(i10, companion.m4059getHue0nO6VwU()) ? android.graphics.BlendMode.HUE : BlendMode.m4042equalsimpl0(i10, companion.m4066getSaturation0nO6VwU()) ? android.graphics.BlendMode.SATURATION : BlendMode.m4042equalsimpl0(i10, companion.m4047getColor0nO6VwU()) ? android.graphics.BlendMode.COLOR : BlendMode.m4042equalsimpl0(i10, companion.m4061getLuminosity0nO6VwU()) ? android.graphics.BlendMode.LUMINOSITY : android.graphics.BlendMode.SRC_OVER;
    }

    @RequiresApi(29)
    public static final int toComposeBlendMode(android.graphics.BlendMode blendMode) {
        switch (WhenMappings.$EnumSwitchMapping$0[blendMode.ordinal()]) {
            case 1:
                return BlendMode.Companion.m4046getClear0nO6VwU();
            case 2:
                return BlendMode.Companion.m4069getSrc0nO6VwU();
            case 3:
                return BlendMode.Companion.m4052getDst0nO6VwU();
            case 4:
                return BlendMode.Companion.m4073getSrcOver0nO6VwU();
            case 5:
                return BlendMode.Companion.m4056getDstOver0nO6VwU();
            case 6:
                return BlendMode.Companion.m4071getSrcIn0nO6VwU();
            case 7:
                return BlendMode.Companion.m4054getDstIn0nO6VwU();
            case 8:
                return BlendMode.Companion.m4072getSrcOut0nO6VwU();
            case 9:
                return BlendMode.Companion.m4055getDstOut0nO6VwU();
            case 10:
                return BlendMode.Companion.m4070getSrcAtop0nO6VwU();
            case 11:
                return BlendMode.Companion.m4053getDstAtop0nO6VwU();
            case 12:
                return BlendMode.Companion.m4074getXor0nO6VwU();
            case 13:
                return BlendMode.Companion.m4065getPlus0nO6VwU();
            case 14:
                return BlendMode.Companion.m4062getModulate0nO6VwU();
            case 15:
                return BlendMode.Companion.m4067getScreen0nO6VwU();
            case 16:
                return BlendMode.Companion.m4064getOverlay0nO6VwU();
            case 17:
                return BlendMode.Companion.m4050getDarken0nO6VwU();
            case 18:
                return BlendMode.Companion.m4060getLighten0nO6VwU();
            case 19:
                return BlendMode.Companion.m4049getColorDodge0nO6VwU();
            case 20:
                return BlendMode.Companion.m4048getColorBurn0nO6VwU();
            case 21:
                return BlendMode.Companion.m4058getHardlight0nO6VwU();
            case 22:
                return BlendMode.Companion.m4068getSoftlight0nO6VwU();
            case 23:
                return BlendMode.Companion.m4051getDifference0nO6VwU();
            case 24:
                return BlendMode.Companion.m4057getExclusion0nO6VwU();
            case 25:
                return BlendMode.Companion.m4063getMultiply0nO6VwU();
            case 26:
                return BlendMode.Companion.m4059getHue0nO6VwU();
            case 27:
                return BlendMode.Companion.m4066getSaturation0nO6VwU();
            case 28:
                return BlendMode.Companion.m4047getColor0nO6VwU();
            case 29:
                return BlendMode.Companion.m4061getLuminosity0nO6VwU();
            default:
                throw new o();
        }
    }

    /* JADX INFO: renamed from: toPorterDuffMode-s9anfk8, reason: not valid java name */
    public static final PorterDuff.Mode m3981toPorterDuffModes9anfk8(int i10) {
        BlendMode.Companion companion = BlendMode.Companion;
        return BlendMode.m4042equalsimpl0(i10, companion.m4046getClear0nO6VwU()) ? PorterDuff.Mode.CLEAR : BlendMode.m4042equalsimpl0(i10, companion.m4069getSrc0nO6VwU()) ? PorterDuff.Mode.SRC : BlendMode.m4042equalsimpl0(i10, companion.m4052getDst0nO6VwU()) ? PorterDuff.Mode.DST : BlendMode.m4042equalsimpl0(i10, companion.m4073getSrcOver0nO6VwU()) ? PorterDuff.Mode.SRC_OVER : BlendMode.m4042equalsimpl0(i10, companion.m4056getDstOver0nO6VwU()) ? PorterDuff.Mode.DST_OVER : BlendMode.m4042equalsimpl0(i10, companion.m4071getSrcIn0nO6VwU()) ? PorterDuff.Mode.SRC_IN : BlendMode.m4042equalsimpl0(i10, companion.m4054getDstIn0nO6VwU()) ? PorterDuff.Mode.DST_IN : BlendMode.m4042equalsimpl0(i10, companion.m4072getSrcOut0nO6VwU()) ? PorterDuff.Mode.SRC_OUT : BlendMode.m4042equalsimpl0(i10, companion.m4055getDstOut0nO6VwU()) ? PorterDuff.Mode.DST_OUT : BlendMode.m4042equalsimpl0(i10, companion.m4070getSrcAtop0nO6VwU()) ? PorterDuff.Mode.SRC_ATOP : BlendMode.m4042equalsimpl0(i10, companion.m4053getDstAtop0nO6VwU()) ? PorterDuff.Mode.DST_ATOP : BlendMode.m4042equalsimpl0(i10, companion.m4074getXor0nO6VwU()) ? PorterDuff.Mode.XOR : BlendMode.m4042equalsimpl0(i10, companion.m4065getPlus0nO6VwU()) ? PorterDuff.Mode.ADD : BlendMode.m4042equalsimpl0(i10, companion.m4067getScreen0nO6VwU()) ? PorterDuff.Mode.SCREEN : BlendMode.m4042equalsimpl0(i10, companion.m4064getOverlay0nO6VwU()) ? PorterDuff.Mode.OVERLAY : BlendMode.m4042equalsimpl0(i10, companion.m4050getDarken0nO6VwU()) ? PorterDuff.Mode.DARKEN : BlendMode.m4042equalsimpl0(i10, companion.m4060getLighten0nO6VwU()) ? PorterDuff.Mode.LIGHTEN : BlendMode.m4042equalsimpl0(i10, companion.m4062getModulate0nO6VwU()) ? PorterDuff.Mode.MULTIPLY : PorterDuff.Mode.SRC_OVER;
    }
}
