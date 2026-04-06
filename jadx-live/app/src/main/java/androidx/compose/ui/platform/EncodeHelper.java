package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.AndroidColor_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import d9.h0;
import d9.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class EncodeHelper {
    public static final int $stable = 8;
    private Parcel parcel = Parcel.obtain();

    public final void encode(SpanStyle spanStyle) {
        long jM6247getColor0d7_KjU = spanStyle.m6247getColor0d7_KjU();
        Color.Companion companion = Color.Companion;
        if (!Color.m4133equalsimpl0(jM6247getColor0d7_KjU, companion.m4168getUnspecified0d7_KjU())) {
            encode((byte) 1);
            m6006encode8_81llA(spanStyle.m6247getColor0d7_KjU());
        }
        long jM6248getFontSizeXSAIIZE = spanStyle.m6248getFontSizeXSAIIZE();
        TextUnit.Companion companion2 = TextUnit.Companion;
        if (!TextUnit.m7030equalsimpl0(jM6248getFontSizeXSAIIZE, companion2.m7044getUnspecifiedXSAIIZE())) {
            encode((byte) 2);
            m6003encodeR2X_6o(spanStyle.m6248getFontSizeXSAIIZE());
        }
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight != null) {
            encode((byte) 3);
            encode(fontWeight);
        }
        FontStyle fontStyleM6249getFontStyle4Lr2A7w = spanStyle.m6249getFontStyle4Lr2A7w();
        if (fontStyleM6249getFontStyle4Lr2A7w != null) {
            int iM6420unboximpl = fontStyleM6249getFontStyle4Lr2A7w.m6420unboximpl();
            encode((byte) 4);
            m6008encodenzbMABs(iM6420unboximpl);
        }
        FontSynthesis fontSynthesisM6250getFontSynthesisZQGJjVo = spanStyle.m6250getFontSynthesisZQGJjVo();
        if (fontSynthesisM6250getFontSynthesisZQGJjVo != null) {
            int iM6433unboximpl = fontSynthesisM6250getFontSynthesisZQGJjVo.m6433unboximpl();
            encode((byte) 5);
            m6005encode6p3vJLY(iM6433unboximpl);
        }
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings != null) {
            encode((byte) 6);
            encode(fontFeatureSettings);
        }
        if (!TextUnit.m7030equalsimpl0(spanStyle.m6251getLetterSpacingXSAIIZE(), companion2.m7044getUnspecifiedXSAIIZE())) {
            encode((byte) 7);
            m6003encodeR2X_6o(spanStyle.m6251getLetterSpacingXSAIIZE());
        }
        BaselineShift baselineShiftM6246getBaselineShift5SSeXJ0 = spanStyle.m6246getBaselineShift5SSeXJ0();
        if (baselineShiftM6246getBaselineShift5SSeXJ0 != null) {
            float fM6601unboximpl = baselineShiftM6246getBaselineShift5SSeXJ0.m6601unboximpl();
            encode((byte) 8);
            m6004encode4Dl_Bck(fM6601unboximpl);
        }
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform != null) {
            encode((byte) 9);
            encode(textGeometricTransform);
        }
        if (!Color.m4133equalsimpl0(spanStyle.m6245getBackground0d7_KjU(), companion.m4168getUnspecified0d7_KjU())) {
            encode((byte) 10);
            m6006encode8_81llA(spanStyle.m6245getBackground0d7_KjU());
        }
        TextDecoration textDecoration = spanStyle.getTextDecoration();
        if (textDecoration != null) {
            encode((byte) 11);
            encode(textDecoration);
        }
        Shadow shadow = spanStyle.getShadow();
        if (shadow != null) {
            encode((byte) 12);
            encode(shadow);
        }
    }

    /* JADX INFO: renamed from: encode--R2X_6o, reason: not valid java name */
    public final void m6003encodeR2X_6o(long j10) {
        long jM7032getTypeUIouoOA = TextUnit.m7032getTypeUIouoOA(j10);
        TextUnitType.Companion companion = TextUnitType.Companion;
        byte b = 0;
        if (!TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7067getUnspecifiedUIouoOA())) {
            if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7066getSpUIouoOA())) {
                b = 1;
            } else if (TextUnitType.m7061equalsimpl0(jM7032getTypeUIouoOA, companion.m7065getEmUIouoOA())) {
                b = 2;
            }
        }
        encode(b);
        if (TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j10), companion.m7067getUnspecifiedUIouoOA())) {
            return;
        }
        encode(TextUnit.m7033getValueimpl(j10));
    }

    /* JADX INFO: renamed from: encode-4Dl_Bck, reason: not valid java name */
    public final void m6004encode4Dl_Bck(float f) {
        encode(f);
    }

    /* JADX INFO: renamed from: encode-6p3vJLY, reason: not valid java name */
    public final void m6005encode6p3vJLY(int i10) {
        FontSynthesis.Companion companion = FontSynthesis.Companion;
        byte b = 0;
        if (!FontSynthesis.m6428equalsimpl0(i10, companion.m6435getNoneGVVA2EU())) {
            if (FontSynthesis.m6428equalsimpl0(i10, companion.m6434getAllGVVA2EU())) {
                b = 1;
            } else if (FontSynthesis.m6428equalsimpl0(i10, companion.m6437getWeightGVVA2EU())) {
                b = 2;
            } else if (FontSynthesis.m6428equalsimpl0(i10, companion.m6436getStyleGVVA2EU())) {
                b = 3;
            }
        }
        encode(b);
    }

    /* JADX INFO: renamed from: encode-8_81llA, reason: not valid java name */
    public final void m6006encode8_81llA(long j10) {
        long jM3996toColorLong8_81llA = AndroidColor_androidKt.m3996toColorLong8_81llA(j10);
        h0 h0Var = i0.k;
        m6007encodeVKZWuLQ(jM3996toColorLong8_81llA);
    }

    /* JADX INFO: renamed from: encode-VKZWuLQ, reason: not valid java name */
    public final void m6007encodeVKZWuLQ(long j10) {
        this.parcel.writeLong(j10);
    }

    /* JADX INFO: renamed from: encode-nzbMABs, reason: not valid java name */
    public final void m6008encodenzbMABs(int i10) {
        FontStyle.Companion companion = FontStyle.Companion;
        byte b = 0;
        if (!FontStyle.m6417equalsimpl0(i10, companion.m6424getNormal_LCdwA()) && FontStyle.m6417equalsimpl0(i10, companion.m6423getItalic_LCdwA())) {
            b = 1;
        }
        encode(b);
    }

    public final String encodedString() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    public final void reset() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }

    public final void encode(FontWeight fontWeight) {
        encode(fontWeight.getWeight());
    }

    public final void encode(TextGeometricTransform textGeometricTransform) {
        encode(textGeometricTransform.getScaleX());
        encode(textGeometricTransform.getSkewX());
    }

    public final void encode(TextDecoration textDecoration) {
        encode(textDecoration.getMask());
    }

    public final void encode(Shadow shadow) {
        m6006encode8_81llA(shadow.m4471getColor0d7_KjU());
        encode(Float.intBitsToFloat((int) (shadow.m4472getOffsetF1C5BW0() >> 32)));
        encode(Float.intBitsToFloat((int) (shadow.m4472getOffsetF1C5BW0() & 4294967295L)));
        encode(shadow.getBlurRadius());
    }

    public final void encode(byte b) {
        this.parcel.writeByte(b);
    }

    public final void encode(int i10) {
        this.parcel.writeInt(i10);
    }

    public final void encode(float f) {
        this.parcel.writeFloat(f);
    }

    public final void encode(String str) {
        this.parcel.writeString(str);
    }
}
