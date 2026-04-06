package androidx.compose.material3;

import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.MutableIntState;
import com.bumptech.glide.d;
import d9.r0;
import ea.c0;
import ha.k;
import k9.e;
import k9.j;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1", f = "SegmentedButton.kt", l = {400}, m = "invokeSuspend")
public final class SegmentedButtonKt$interactionCountAsState$1$1 extends j implements s9.e {
    final /* synthetic */ MutableIntState $interactionCount;
    final /* synthetic */ InteractionSource $this_interactionCountAsState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SegmentedButtonKt$interactionCountAsState$1$1(InteractionSource interactionSource, MutableIntState mutableIntState, i9.e<? super SegmentedButtonKt$interactionCountAsState$1$1> eVar) {
        super(2, eVar);
        this.$this_interactionCountAsState = interactionSource;
        this.$interactionCount = mutableIntState;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        return new SegmentedButtonKt$interactionCountAsState$1$1(this.$this_interactionCountAsState, this.$interactionCount, eVar);
    }

    @Override // s9.e
    public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
        return ((SegmentedButtonKt$interactionCountAsState$1$1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            ha.j interactions = this.$this_interactionCountAsState.getInteractions();
            final MutableIntState mutableIntState = this.$interactionCount;
            k kVar = new k() { // from class: androidx.compose.material3.SegmentedButtonKt$interactionCountAsState$1$1.1
                @Override // ha.k
                public /* bridge */ /* synthetic */ Object emit(Object obj2, i9.e eVar) {
                    return emit((Interaction) obj2, (i9.e<? super r0>) eVar);
                }

                public final Object emit(Interaction interaction, i9.e<? super r0> eVar) {
                    if (interaction instanceof PressInteraction.Press ? true : interaction instanceof FocusInteraction.Focus) {
                        MutableIntState mutableIntState2 = mutableIntState;
                        mutableIntState2.setIntValue(mutableIntState2.getIntValue() + 1);
                    } else {
                        if (interaction instanceof PressInteraction.Release ? true : interaction instanceof FocusInteraction.Unfocus ? true : interaction instanceof PressInteraction.Cancel) {
                            mutableIntState.setIntValue(r2.getIntValue() - 1);
                        }
                    }
                    return r0.f1833a;
                }
            };
            this.label = 1;
            if (interactions.collect(kVar, this) == aVar) {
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
