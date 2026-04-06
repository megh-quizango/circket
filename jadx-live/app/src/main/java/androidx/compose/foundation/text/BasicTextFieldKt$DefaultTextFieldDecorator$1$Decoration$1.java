package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class BasicTextFieldKt$DefaultTextFieldDecorator$1$Decoration$1 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ e $it;
    final /* synthetic */ BasicTextFieldKt$DefaultTextFieldDecorator$1 $tmp0_rcvr;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicTextFieldKt$DefaultTextFieldDecorator$1$Decoration$1(BasicTextFieldKt$DefaultTextFieldDecorator$1 basicTextFieldKt$DefaultTextFieldDecorator$1, e eVar, int i10) {
        super(2);
        this.$tmp0_rcvr = basicTextFieldKt$DefaultTextFieldDecorator$1;
        this.$it = eVar;
        this.$$changed = i10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        this.$tmp0_rcvr.Decoration(this.$it, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
    }
}
