package androidx.compose.material3;

import androidx.compose.ui.unit.Density;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeToDismissBoxState$Companion$Saver$2 extends t implements s9.c {
    final /* synthetic */ s9.c $confirmValueChange;
    final /* synthetic */ Density $density;
    final /* synthetic */ s9.c $positionalThreshold;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeToDismissBoxState$Companion$Saver$2(Density density, s9.c cVar, s9.c cVar2) {
        super(1);
        this.$density = density;
        this.$confirmValueChange = cVar;
        this.$positionalThreshold = cVar2;
    }

    @Override // s9.c
    public final SwipeToDismissBoxState invoke(SwipeToDismissBoxValue swipeToDismissBoxValue) {
        return new SwipeToDismissBoxState(swipeToDismissBoxValue, this.$density, this.$confirmValueChange, this.$positionalThreshold);
    }
}
