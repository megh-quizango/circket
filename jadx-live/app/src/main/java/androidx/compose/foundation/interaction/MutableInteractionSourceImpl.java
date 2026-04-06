package androidx.compose.foundation.interaction;

import androidx.compose.runtime.Stable;
import d9.r0;
import ga.a;
import ha.a1;
import ha.u0;
import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
final class MutableInteractionSourceImpl implements MutableInteractionSource {
    private final u0 interactions = a1.a(a.k, 1);

    @Override // androidx.compose.foundation.interaction.MutableInteractionSource
    public Object emit(Interaction interaction, e<? super r0> eVar) {
        Object objEmit = getInteractions().emit(interaction, eVar);
        return objEmit == j9.a.f2417j ? objEmit : r0.f1833a;
    }

    @Override // androidx.compose.foundation.interaction.MutableInteractionSource
    public boolean tryEmit(Interaction interaction) {
        return getInteractions().a(interaction);
    }

    @Override // androidx.compose.foundation.interaction.InteractionSource
    public u0 getInteractions() {
        return this.interactions;
    }
}
