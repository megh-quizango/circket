package androidx.compose.animation;

import d9.o;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2 extends t implements c {
    final /* synthetic */ EnterTransition $enter;
    final /* synthetic */ ExitTransition $exit;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnterExitState.values().length];
            try {
                iArr[EnterExitState.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnterExitState.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnterExitState.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$createGraphicsLayerBlock$1$1$scale$2(EnterTransition enterTransition, ExitTransition exitTransition) {
        super(1);
        this.$enter = enterTransition;
        this.$exit = exitTransition;
    }

    @Override // s9.c
    public final Float invoke(EnterExitState enterExitState) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
        float scale = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                Scale scale2 = this.$enter.getData$animation_release().getScale();
                if (scale2 != null) {
                    scale = scale2.getScale();
                }
            } else {
                if (i10 != 3) {
                    throw new o();
                }
                Scale scale3 = this.$exit.getData$animation_release().getScale();
                if (scale3 != null) {
                    scale = scale3.getScale();
                }
            }
        }
        return Float.valueOf(scale);
    }
}
