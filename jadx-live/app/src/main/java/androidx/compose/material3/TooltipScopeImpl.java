package androidx.compose.material3;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.draw.DrawResult;
import kotlin.jvm.internal.t;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class TooltipScopeImpl implements TooltipScope {
    public static final int $stable = 0;
    private final s9.a getAnchorBounds;

    /* JADX INFO: renamed from: androidx.compose.material3.TooltipScopeImpl$drawCaret$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements s9.c {
        final /* synthetic */ e $draw;
        final /* synthetic */ TooltipScopeImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, TooltipScopeImpl tooltipScopeImpl) {
            super(1);
            this.$draw = eVar;
            this.this$0 = tooltipScopeImpl;
        }

        @Override // s9.c
        public final DrawResult invoke(CacheDrawScope cacheDrawScope) {
            return (DrawResult) this.$draw.invoke(cacheDrawScope, this.this$0.getGetAnchorBounds().invoke());
        }
    }

    public TooltipScopeImpl(s9.a aVar) {
        this.getAnchorBounds = aVar;
    }

    @Override // androidx.compose.material3.TooltipScope
    public Modifier drawCaret(Modifier modifier, e eVar) {
        return DrawModifierKt.drawWithCache(modifier, new AnonymousClass1(eVar, this));
    }

    public final s9.a getGetAnchorBounds() {
        return this.getAnchorBounds;
    }
}
