package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ScaffoldKt$ScaffoldLayout$2 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ e $bottomBar;
    final /* synthetic */ f $content;
    final /* synthetic */ WindowInsets $contentWindowInsets;
    final /* synthetic */ e $fab;
    final /* synthetic */ int $fabPosition;
    final /* synthetic */ e $snackbar;
    final /* synthetic */ e $topBar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldKt$ScaffoldLayout$2(int i10, e eVar, f fVar, e eVar2, e eVar3, WindowInsets windowInsets, e eVar4, int i11) {
        super(2);
        this.$fabPosition = i10;
        this.$topBar = eVar;
        this.$content = fVar;
        this.$snackbar = eVar2;
        this.$fab = eVar3;
        this.$contentWindowInsets = windowInsets;
        this.$bottomBar = eVar4;
        this.$$changed = i11;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        ScaffoldKt.m2167ScaffoldLayoutFMILGgc(this.$fabPosition, this.$topBar, this.$content, this.$snackbar, this.$fab, this.$contentWindowInsets, this.$bottomBar, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
    }
}
