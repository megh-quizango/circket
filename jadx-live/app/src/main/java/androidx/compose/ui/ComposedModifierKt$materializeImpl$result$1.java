package androidx.compose.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComposedModifierKt$materializeImpl$result$1 extends t implements e {
    final /* synthetic */ Composer $this_materializeImpl;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposedModifierKt$materializeImpl$result$1(Composer composer) {
        super(2);
        this.$this_materializeImpl = composer;
    }

    @Override // s9.e
    public final Modifier invoke(Modifier modifier, Modifier.Element element) {
        boolean z10 = element instanceof ComposedModifier;
        Modifier modifierMaterializeImpl = element;
        if (z10) {
            f factory = ((ComposedModifier) element).getFactory();
            s.e(factory, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function3<androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, kotlin.Int, androidx.compose.ui.Modifier>");
            p0.d(3, factory);
            modifierMaterializeImpl = ComposedModifierKt.materializeImpl(this.$this_materializeImpl, (Modifier) factory.invoke(Modifier.Companion, this.$this_materializeImpl, 0));
        }
        return modifier.then(modifierMaterializeImpl);
    }
}
