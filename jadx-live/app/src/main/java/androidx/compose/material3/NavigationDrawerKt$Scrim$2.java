package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationDrawerKt$Scrim$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ long $color;
    final /* synthetic */ s9.a $fraction;
    final /* synthetic */ s9.a $onClose;
    final /* synthetic */ boolean $open;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavigationDrawerKt$Scrim$2(boolean z10, s9.a aVar, s9.a aVar2, long j10, int i10) {
        super(2);
        this.$open = z10;
        this.$onClose = aVar;
        this.$fraction = aVar2;
        this.$color = j10;
        this.$$changed = i10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        NavigationDrawerKt.m2042ScrimBx497Mc(this.$open, this.$onClose, this.$fraction, this.$color, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
    }
}
