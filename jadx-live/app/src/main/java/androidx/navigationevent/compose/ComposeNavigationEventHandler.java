package androidx.navigationevent.compose;

import androidx.navigationevent.NavigationEvent;
import androidx.navigationevent.NavigationEventHandler;
import androidx.navigationevent.NavigationEventInfo;
import androidx.navigationevent.NavigationEventTransitionState;
import d9.r0;
import kotlin.jvm.internal.k;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class ComposeNavigationEventHandler<T extends NavigationEventInfo> extends NavigationEventHandler<T> {
    private s9.a currentOnBackCancelled;
    private s9.a currentOnBackCompleted;
    private s9.a currentOnForwardCancelled;
    private s9.a currentOnForwardCompleted;
    private final s9.c onTransitionStateChanged;

    public /* synthetic */ ComposeNavigationEventHandler(NavigationEventInfo navigationEventInfo, s9.c cVar, int i10, k kVar) {
        this(navigationEventInfo, (i10 & 2) != 0 ? new a() : cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 _init_$lambda$0(NavigationEventTransitionState navigationEventTransitionState) {
        return r0.f1833a;
    }

    public final s9.a getCurrentOnBackCancelled() {
        return this.currentOnBackCancelled;
    }

    public final s9.a getCurrentOnBackCompleted() {
        return this.currentOnBackCompleted;
    }

    public final s9.a getCurrentOnForwardCancelled() {
        return this.currentOnForwardCancelled;
    }

    public final s9.a getCurrentOnForwardCompleted() {
        return this.currentOnForwardCompleted;
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onBackCancelled() {
        this.onTransitionStateChanged.invoke(getTransitionState());
        this.currentOnBackCancelled.invoke();
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onBackCompleted() {
        this.onTransitionStateChanged.invoke(getTransitionState());
        this.currentOnBackCompleted.invoke();
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onBackProgressed(NavigationEvent navigationEvent) {
        this.onTransitionStateChanged.invoke(getTransitionState());
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onBackStarted(NavigationEvent navigationEvent) {
        this.onTransitionStateChanged.invoke(getTransitionState());
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onForwardCancelled() {
        this.onTransitionStateChanged.invoke(getTransitionState());
        this.currentOnForwardCancelled.invoke();
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onForwardCompleted() {
        this.onTransitionStateChanged.invoke(getTransitionState());
        this.currentOnForwardCompleted.invoke();
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onForwardProgressed(NavigationEvent navigationEvent) {
        this.onTransitionStateChanged.invoke(getTransitionState());
    }

    @Override // androidx.navigationevent.NavigationEventHandler
    public void onForwardStarted(NavigationEvent navigationEvent) {
        this.onTransitionStateChanged.invoke(getTransitionState());
    }

    public final void setCurrentOnBackCancelled(s9.a aVar) {
        this.currentOnBackCancelled = aVar;
    }

    public final void setCurrentOnBackCompleted(s9.a aVar) {
        this.currentOnBackCompleted = aVar;
    }

    public final void setCurrentOnForwardCancelled(s9.a aVar) {
        this.currentOnForwardCancelled = aVar;
    }

    public final void setCurrentOnForwardCompleted(s9.a aVar) {
        this.currentOnForwardCompleted = aVar;
    }

    public ComposeNavigationEventHandler(T t2, s9.c cVar) {
        super(t2, false, false);
        this.onTransitionStateChanged = cVar;
        this.currentOnForwardCancelled = new b(0);
        this.currentOnForwardCompleted = new b(1);
        this.currentOnBackCancelled = new b(2);
        this.currentOnBackCompleted = new b(3);
    }
}
