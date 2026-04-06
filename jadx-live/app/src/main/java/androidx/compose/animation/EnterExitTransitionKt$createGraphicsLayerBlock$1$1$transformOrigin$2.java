package androidx.compose.animation;

import androidx.compose.ui.graphics.TransformOrigin;
import d9.o;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2 extends t implements c {
    final /* synthetic */ EnterTransition $enter;
    final /* synthetic */ ExitTransition $exit;
    final /* synthetic */ TransformOrigin $transformOriginWhenVisible;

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
    public EnterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$2(TransformOrigin transformOrigin, EnterTransition enterTransition, ExitTransition exitTransition) {
        super(1);
        this.$transformOriginWhenVisible = transformOrigin;
        this.$enter = enterTransition;
        this.$exit = exitTransition;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return TransformOrigin.m4526boximpl(m70invokeLIALnN8((EnterExitState) obj));
    }

    /* JADX INFO: renamed from: invoke-LIALnN8, reason: not valid java name */
    public final long m70invokeLIALnN8(EnterExitState enterExitState) {
        TransformOrigin transformOriginM4526boximpl;
        int i10 = WhenMappings.$EnumSwitchMapping$0[enterExitState.ordinal()];
        if (i10 != 1) {
            transformOriginM4526boximpl = null;
            if (i10 == 2) {
                Scale scale = this.$enter.getData$animation_release().getScale();
                if (scale != null || (scale = this.$exit.getData$animation_release().getScale()) != null) {
                    transformOriginM4526boximpl = TransformOrigin.m4526boximpl(scale.m93getTransformOriginSzJe1aQ());
                }
            } else {
                if (i10 != 3) {
                    throw new o();
                }
                Scale scale2 = this.$exit.getData$animation_release().getScale();
                if (scale2 != null || (scale2 = this.$enter.getData$animation_release().getScale()) != null) {
                    transformOriginM4526boximpl = TransformOrigin.m4526boximpl(scale2.m93getTransformOriginSzJe1aQ());
                }
            }
        } else {
            transformOriginM4526boximpl = this.$transformOriginWhenVisible;
        }
        return transformOriginM4526boximpl != null ? transformOriginM4526boximpl.m4538unboximpl() : TransformOrigin.Companion.m4539getCenterSzJe1aQ();
    }
}
