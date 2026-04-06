package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ListItemKt$ProvideTextStyleFromToken$1 extends t implements e {
    final /* synthetic */ int $$changed;
    final /* synthetic */ long $color;
    final /* synthetic */ e $content;
    final /* synthetic */ TypographyKeyTokens $textToken;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListItemKt$ProvideTextStyleFromToken$1(long j10, TypographyKeyTokens typographyKeyTokens, e eVar, int i10) {
        super(2);
        this.$color = j10;
        this.$textToken = typographyKeyTokens;
        this.$content = eVar;
        this.$$changed = i10;
    }

    @Override // s9.e
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Composer) obj, ((Number) obj2).intValue());
        return r0.f1833a;
    }

    public final void invoke(Composer composer, int i10) {
        ListItemKt.m1948ProvideTextStyleFromToken3JVO9M(this.$color, this.$textToken, this.$content, composer, RecomposeScopeImplKt.updateChangedFlags(this.$$changed | 1));
    }
}
