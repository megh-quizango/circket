package androidx.compose.runtime;

import d9.p;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComposablesKt {
    @Composable
    public static final <T, E extends Applier<?>> void ComposeNode(s9.a aVar, s9.c cVar, Composer composer, int i10) {
        composer.getApplier();
        s.n();
        throw null;
    }

    @Composable
    public static final <T, E extends Applier<?>> void ReusableComposeNode(s9.a aVar, s9.c cVar, Composer composer, int i10) {
        composer.getApplier();
        s.n();
        throw null;
    }

    @Composable
    public static final void ReusableContent(Object obj, s9.e eVar, Composer composer, int i10) {
        composer.startReusableGroup(ComposerKt.reuseKey, obj);
        eVar.invoke(composer, Integer.valueOf((i10 >> 3) & 14));
        composer.endReusableGroup();
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final void ReusableContentHost(boolean z10, s9.e eVar, Composer composer, int i10) {
        composer.startReusableGroup(ComposerKt.reuseKey, Boolean.valueOf(z10));
        boolean zChanged = composer.changed(z10);
        if (z10) {
            eVar.invoke(composer, Integer.valueOf((i10 >> 3) & 14));
        } else {
            composer.deactivateToEndGroup(zChanged);
        }
        composer.endReusableGroup();
    }

    @Composable
    @ReadOnlyComposable
    public static final Composer getCurrentComposer(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-554250212, i10, -1, "androidx.compose.runtime.<get-currentComposer> (Composables.kt:180)");
        }
        throw new p("Implemented as an intrinsic");
    }

    @Composable
    public static final int getCurrentCompositeKeyHash(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(524444915, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:241)");
        }
        int compoundKeyHash = composer.getCompoundKeyHash();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return compoundKeyHash;
    }

    @d9.e
    public static /* synthetic */ void getCurrentCompositeKeyHash$annotations() {
    }

    @Composable
    public static final long getCurrentCompositeKeyHashCode(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-168259424, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:257)");
        }
        long compositeKeyHashCode = composer.getCompositeKeyHashCode();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return compositeKeyHashCode;
    }

    @Composable
    @ReadOnlyComposable
    public static final CompositionContext getCurrentCompositionContext(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1645225943, i10, -1, "androidx.compose.runtime.<get-currentCompositionContext> (Composables.kt:195)");
        }
        ControlledComposition composition = composer.getComposition();
        s.e(composition, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        CompositionContext parent = ((CompositionImpl) composition).getParent();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return parent;
    }

    @InternalComposeApi
    public static /* synthetic */ void getCurrentCompositionContext$annotations() {
    }

    @Composable
    public static final CompositionLocalContext getCurrentCompositionLocalContext(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-43352356, i10, -1, "androidx.compose.runtime.<get-currentCompositionLocalContext> (Composables.kt:220)");
        }
        CompositionLocalContext compositionLocalContext = new CompositionLocalContext(composer.buildContext().getCompositionLocalScope$runtime());
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return compositionLocalContext;
    }

    public static /* synthetic */ void getCurrentCompositionLocalContext$annotations() {
    }

    @Composable
    @ReadOnlyComposable
    public static final RecomposeScope getCurrentRecomposeScope(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(394957799, i10, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:205)");
        }
        RecomposeScope recomposeScope = composer.getRecomposeScope();
        if (recomposeScope == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        composer.recordUsed(recomposeScope);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return recomposeScope;
    }

    public static final void invalidApplier() {
        throw new IllegalStateException("Invalid applier");
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final <T> T key(Object[] objArr, s9.e eVar, Composer composer, int i10) {
        return (T) eVar.invoke(composer, Integer.valueOf((i10 >> 3) & 14));
    }

    @Composable
    public static final <T> T remember(Object obj, s9.a aVar, Composer composer, int i10) {
        boolean zChanged = composer.changed(obj);
        T t2 = (T) composer.rememberedValue();
        if (!zChanged && t2 != Composer.Companion.getEmpty()) {
            return t2;
        }
        T t10 = (T) aVar.invoke();
        composer.updateRememberedValue(t10);
        return t10;
    }

    @Composable
    public static final CompositionContext rememberCompositionContext(Composer composer, int i10) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1165786124, i10, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:505)");
        }
        CompositionContext compositionContextBuildContext = composer.buildContext();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return compositionContextBuildContext;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final <T, E extends Applier<?>> void ComposeNode(s9.a aVar, s9.c cVar, s9.e eVar, Composer composer, int i10) {
        composer.getApplier();
        s.n();
        throw null;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0]]")
    public static final <T, E extends Applier<?>> void ReusableComposeNode(s9.a aVar, s9.c cVar, s9.e eVar, Composer composer, int i10) {
        composer.getApplier();
        s.n();
        throw null;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <T, E extends Applier<?>> void ComposeNode(s9.a aVar, s9.c cVar, s9.f fVar, s9.e eVar, Composer composer, int i10) {
        composer.getApplier();
        s.n();
        throw null;
    }

    @Composable
    @ComposableInferredTarget(scheme = "[0[0][0]]")
    public static final <T, E extends Applier<?>> void ReusableComposeNode(s9.a aVar, s9.c cVar, s9.f fVar, s9.e eVar, Composer composer, int i10) {
        composer.getApplier();
        s.n();
        throw null;
    }

    @Composable
    public static final <T> T remember(Object obj, Object obj2, s9.a aVar, Composer composer, int i10) {
        boolean zChanged = composer.changed(obj) | composer.changed(obj2);
        T t2 = (T) composer.rememberedValue();
        if (!zChanged && t2 != Composer.Companion.getEmpty()) {
            return t2;
        }
        T t10 = (T) aVar.invoke();
        composer.updateRememberedValue(t10);
        return t10;
    }

    @Composable
    public static final <T> T remember(Object obj, Object obj2, Object obj3, s9.a aVar, Composer composer, int i10) {
        boolean zChanged = composer.changed(obj) | composer.changed(obj2) | composer.changed(obj3);
        T t2 = (T) composer.rememberedValue();
        if (!zChanged && t2 != Composer.Companion.getEmpty()) {
            return t2;
        }
        T t10 = (T) aVar.invoke();
        composer.updateRememberedValue(t10);
        return t10;
    }

    @Composable
    public static final <T> T remember(Object[] objArr, s9.a aVar, Composer composer, int i10) {
        boolean zChanged = false;
        for (Object obj : objArr) {
            zChanged |= composer.changed(obj);
        }
        T t2 = (T) composer.rememberedValue();
        if (!zChanged && t2 != Composer.Companion.getEmpty()) {
            return t2;
        }
        T t10 = (T) aVar.invoke();
        composer.updateRememberedValue(t10);
        return t10;
    }

    @Composable
    public static final <T> T remember(s9.a aVar, Composer composer, int i10) {
        T t2 = (T) composer.rememberedValue();
        if (t2 != Composer.Companion.getEmpty()) {
            return t2;
        }
        T t10 = (T) aVar.invoke();
        composer.updateRememberedValue(t10);
        return t10;
    }
}
