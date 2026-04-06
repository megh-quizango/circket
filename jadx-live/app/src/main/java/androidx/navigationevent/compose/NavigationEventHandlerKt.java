package androidx.navigationevent.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventTransitionState;
import d9.r0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class NavigationEventHandlerKt {
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NavigationBackHandler(androidx.navigationevent.compose.NavigationEventState<? extends androidx.navigationevent.NavigationEventInfo> r16, boolean r17, s9.a r18, s9.a r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigationevent.compose.NavigationEventHandlerKt.NavigationBackHandler(androidx.navigationevent.compose.NavigationEventState, boolean, s9.a, s9.a, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 NavigationBackHandler$lambda$24(NavigationEventState navigationEventState, boolean z10, s9.a aVar, s9.a aVar2, int i10, int i11, Composer composer, int i12) {
        NavigationBackHandler(navigationEventState, z10, aVar, aVar2, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1), i11);
        return r0.f1833a;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NavigationEventHandler(final androidx.navigationevent.compose.NavigationEventState<? extends androidx.navigationevent.NavigationEventInfo> r22, boolean r23, s9.a r24, s9.a r25, boolean r26, s9.a r27, s9.a r28, androidx.compose.runtime.Composer r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigationevent.compose.NavigationEventHandlerKt.NavigationEventHandler(androidx.navigationevent.compose.NavigationEventState, boolean, s9.a, s9.a, boolean, s9.a, s9.a, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 NavigationEventHandler$lambda$10$lambda$9(NavigationEventState navigationEventState, NavigationEventTransitionState navigationEventTransitionState) {
        navigationEventState.setTransitionState$navigationevent_compose(navigationEventTransitionState);
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 NavigationEventHandler$lambda$12$lambda$11(ComposeNavigationEventHandler composeNavigationEventHandler, boolean z10, s9.a aVar, s9.a aVar2, boolean z11, s9.a aVar3, s9.a aVar4, NavigationEventState navigationEventState) {
        composeNavigationEventHandler.setForwardEnabled(z10);
        composeNavigationEventHandler.setCurrentOnForwardCancelled(aVar);
        composeNavigationEventHandler.setCurrentOnForwardCompleted(aVar2);
        composeNavigationEventHandler.setBackEnabled(z11);
        composeNavigationEventHandler.setCurrentOnBackCancelled(aVar3);
        composeNavigationEventHandler.setCurrentOnBackCompleted(aVar4);
        composeNavigationEventHandler.setInfo(navigationEventState.getCurrentInfo(), navigationEventState.getBackInfo(), navigationEventState.getForwardInfo());
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult NavigationEventHandler$lambda$16$lambda$15(final NavigationEventState navigationEventState, final ComposeNavigationEventHandler composeNavigationEventHandler, NavigationEventDispatcher navigationEventDispatcher, DisposableEffectScope disposableEffectScope) {
        if (navigationEventState.getSourceHandler$navigationevent_compose() == null) {
            navigationEventState.setSourceHandler$navigationevent_compose(composeNavigationEventHandler);
            NavigationEventDispatcher.addHandler$default(navigationEventDispatcher, composeNavigationEventHandler, 0, 2, null);
            return new DisposableEffectResult() { // from class: androidx.navigationevent.compose.NavigationEventHandlerKt$NavigationEventHandler$lambda$16$lambda$15$$inlined$onDispose$1
                @Override // androidx.compose.runtime.DisposableEffectResult
                public void dispose() {
                    composeNavigationEventHandler.remove();
                    navigationEventState.setSourceHandler$navigationevent_compose(null);
                }
            };
        }
        throw new IllegalArgumentException(("NavigationEventState '" + navigationEventState + "' is already registered with a NavigationEventHandler '" + composeNavigationEventHandler + "'.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 NavigationEventHandler$lambda$17(NavigationEventState navigationEventState, boolean z10, s9.a aVar, s9.a aVar2, boolean z11, s9.a aVar3, s9.a aVar4, int i10, int i11, Composer composer, int i12) {
        NavigationEventHandler(navigationEventState, z10, aVar, aVar2, z11, aVar3, aVar4, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1), i11);
        return r0.f1833a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    @androidx.compose.runtime.Composable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NavigationForwardHandler(androidx.navigationevent.compose.NavigationEventState<? extends androidx.navigationevent.NavigationEventInfo> r16, boolean r17, s9.a r18, s9.a r19, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigationevent.compose.NavigationEventHandlerKt.NavigationForwardHandler(androidx.navigationevent.compose.NavigationEventState, boolean, s9.a, s9.a, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 NavigationForwardHandler$lambda$31(NavigationEventState navigationEventState, boolean z10, s9.a aVar, s9.a aVar2, int i10, int i11, Composer composer, int i12) {
        NavigationForwardHandler(navigationEventState, z10, aVar, aVar2, composer, RecomposeScopeImplKt.updateChangedFlags(i10 | 1), i11);
        return r0.f1833a;
    }
}
