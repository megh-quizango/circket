package androidx.compose.ui.unit;

import androidx.annotation.RestrictTo;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.Stable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Immutable
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface FontScalingLinear {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Stable
        public static /* synthetic */ void getFontScale$annotations() {
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m6956toDpGaN1DYA(FontScalingLinear fontScalingLinear, long j10) {
            return FontScalingLinear.super.m6954toDpGaN1DYA(j10);
        }

        @Stable
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m6957toSp0xMU5do(FontScalingLinear fontScalingLinear, float f) {
            return FontScalingLinear.super.m6955toSp0xMU5do(f);
        }
    }

    float getFontScale();

    @Stable
    /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
    default float m6954toDpGaN1DYA(long j10) {
        if (!TextUnitType.m7061equalsimpl0(TextUnit.m7032getTypeUIouoOA(j10), TextUnitType.Companion.m7066getSpUIouoOA())) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        return Dp.m6839constructorimpl(getFontScale() * TextUnit.m7033getValueimpl(j10));
    }

    @Stable
    /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
    default long m6955toSp0xMU5do(float f) {
        return TextUnitKt.getSp(f / getFontScale());
    }
}
