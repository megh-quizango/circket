package androidx.navigationevent.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.navigationevent.NavigationEventHandler;
import androidx.navigationevent.NavigationEventInfo;
import androidx.navigationevent.NavigationEventTransitionState;
import e9.p0;
import java.util.List;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@Stable
public final class NavigationEventState<T extends NavigationEventInfo> {
    public static final int $stable = 0;
    private final MutableState backInfo$delegate;
    private final MutableState currentInfo$delegate;
    private final MutableState forwardInfo$delegate;
    private NavigationEventHandler<? extends NavigationEventInfo> sourceHandler;
    private final MutableState transitionState$delegate;

    public NavigationEventState(T t2, List<? extends T> list, List<? extends T> list2) {
        this.transitionState$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(NavigationEventTransitionState.Idle.INSTANCE, null, 2, null);
        this.backInfo$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list, null, 2, null);
        this.currentInfo$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(t2, null, 2, null);
        this.forwardInfo$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list2, null, 2, null);
    }

    public final List<T> getBackInfo() {
        return (List) this.backInfo$delegate.getValue();
    }

    public final T getCurrentInfo() {
        return (T) this.currentInfo$delegate.getValue();
    }

    public final List<T> getForwardInfo() {
        return (List) this.forwardInfo$delegate.getValue();
    }

    public final NavigationEventHandler<? extends NavigationEventInfo> getSourceHandler$navigationevent_compose() {
        return this.sourceHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final NavigationEventTransitionState getTransitionState() {
        return (NavigationEventTransitionState) this.transitionState$delegate.getValue();
    }

    public final void setBackInfo$navigationevent_compose(List<? extends T> list) {
        this.backInfo$delegate.setValue(list);
    }

    public final void setCurrentInfo$navigationevent_compose(T t2) {
        this.currentInfo$delegate.setValue(t2);
    }

    public final void setForwardInfo$navigationevent_compose(List<? extends T> list) {
        this.forwardInfo$delegate.setValue(list);
    }

    public final void setSourceHandler$navigationevent_compose(NavigationEventHandler<? extends NavigationEventInfo> navigationEventHandler) {
        this.sourceHandler = navigationEventHandler;
    }

    public final void setTransitionState$navigationevent_compose(NavigationEventTransitionState navigationEventTransitionState) {
        this.transitionState$delegate.setValue(navigationEventTransitionState);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ NavigationEventState(NavigationEventInfo navigationEventInfo, List list, List list2, int i10, k kVar) {
        int i11 = i10 & 2;
        p0 p0Var = p0.f1915j;
        this(navigationEventInfo, i11 != 0 ? p0Var : list, (i10 & 4) != 0 ? p0Var : list2);
    }
}
