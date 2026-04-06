package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.ui.unit.Dp;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.TabIndicatorOffsetNode$measure$2", f = "TabRow.kt", l = {900}, m = "invokeSuspend")
public final class TabIndicatorOffsetNode$measure$2 extends j implements s9.e {
    final /* synthetic */ float $currentTabWidth;
    final /* synthetic */ Animatable<Dp, AnimationVector1D> $widthAnim;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabIndicatorOffsetNode$measure$2(Animatable<Dp, AnimationVector1D> animatable, float f, i9.e<? super TabIndicatorOffsetNode$measure$2> eVar) {
        super(2, eVar);
        this.$widthAnim = animatable;
        this.$currentTabWidth = f;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new TabIndicatorOffsetNode$measure$2(this.$widthAnim, this.$currentTabWidth, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((TabIndicatorOffsetNode$measure$2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            Animatable<Dp, AnimationVector1D> animatable = this.$widthAnim;
            Dp dpM6837boximpl = Dp.m6837boximpl(this.$currentTabWidth);
            AnimationSpec animationSpec = TabRowKt.TabRowIndicatorSpec;
            this.label = 1;
            if (Animatable.animateTo$default(animatable, dpM6837boximpl, animationSpec, null, null, this, 12, null) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }
}
