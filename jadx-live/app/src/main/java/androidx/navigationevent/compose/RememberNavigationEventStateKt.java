package androidx.navigationevent.compose;

import androidx.compose.runtime.Composable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.navigationevent.NavigationEventInfo;
import d9.r0;
import e9.p0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class RememberNavigationEventStateKt {
    @Composable
    public static final <T extends NavigationEventInfo> NavigationEventState<T> rememberNavigationEventState(final T t2, final List<? extends T> list, final List<? extends T> list2, Composer composer, int i10, int i11) {
        int i12 = i11 & 2;
        p0 p0Var = p0.f1915j;
        if (i12 != 0) {
            list = p0Var;
        }
        if ((i11 & 4) != 0) {
            list2 = p0Var;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(116613162, i10, -1, "androidx.navigationevent.compose.rememberNavigationEventState (RememberNavigationEventState.kt:44)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new NavigationEventState(t2, list, list2);
            composer.updateRememberedValue(objRememberedValue);
        }
        final NavigationEventState<T> navigationEventState = (NavigationEventState) objRememberedValue;
        boolean zChangedInstance = ((((i10 & 14) ^ 6) > 4 && composer.changedInstance(t2)) || (i10 & 6) == 4) | composer.changedInstance(list) | composer.changedInstance(list2);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = new s9.a() { // from class: androidx.navigationevent.compose.g
                @Override // s9.a
                public final Object invoke() {
                    return RememberNavigationEventStateKt.rememberNavigationEventState$lambda$2$lambda$1(navigationEventState, t2, list, list2);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        EffectsKt.SideEffect((s9.a) objRememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return navigationEventState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 rememberNavigationEventState$lambda$2$lambda$1(NavigationEventState navigationEventState, NavigationEventInfo navigationEventInfo, List list, List list2) {
        navigationEventState.setCurrentInfo$navigationevent_compose(navigationEventInfo);
        navigationEventState.setBackInfo$navigationevent_compose(list);
        navigationEventState.setForwardInfo$navigationevent_compose(list2);
        return r0.f1833a;
    }
}
