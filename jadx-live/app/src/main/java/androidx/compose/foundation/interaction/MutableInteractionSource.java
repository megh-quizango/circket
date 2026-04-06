package androidx.compose.foundation.interaction;

import androidx.compose.runtime.Stable;
import d9.r0;
import i9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface MutableInteractionSource extends InteractionSource {
    Object emit(Interaction interaction, e<? super r0> eVar);

    boolean tryEmit(Interaction interaction);
}
