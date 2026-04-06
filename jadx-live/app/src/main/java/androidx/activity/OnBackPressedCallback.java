package androidx.activity;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import androidx.annotation.MainThread;
import androidx.navigationevent.NavigationEvent;
import androidx.navigationevent.NavigationEventHandler;
import androidx.navigationevent.NavigationEventInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public abstract class OnBackPressedCallback {
    private boolean isEnabled;
    private final List<OnBackPressedEventHandler> eventHandlers = new ArrayList();
    private final CopyOnWriteArrayList<AutoCloseable> closeables = new CopyOnWriteArrayList<>();

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class OnBackPressedEventHandler extends NavigationEventHandler<NavigationEventInfo> {
        private boolean isLifecycleActive;
        private final OnBackPressedCallback onBackPressedCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnBackPressedEventHandler(OnBackPressedCallback onBackPressedCallback, NavigationEventInfo info) {
            super(info, onBackPressedCallback.isEnabled());
            kotlin.jvm.internal.s.g(onBackPressedCallback, "onBackPressedCallback");
            kotlin.jvm.internal.s.g(info, "info");
            this.onBackPressedCallback = onBackPressedCallback;
            this.isLifecycleActive = true;
        }

        public final boolean isLifecycleActive() {
            return this.isLifecycleActive;
        }

        @Override // androidx.navigationevent.NavigationEventHandler
        public void onBackCancelled() {
            this.onBackPressedCallback.handleOnBackCancelled();
        }

        @Override // androidx.navigationevent.NavigationEventHandler
        public void onBackCompleted() {
            this.onBackPressedCallback.handleOnBackPressed();
        }

        @Override // androidx.navigationevent.NavigationEventHandler
        public void onBackProgressed(NavigationEvent event) {
            kotlin.jvm.internal.s.g(event, "event");
            this.onBackPressedCallback.handleOnBackProgressed(new BackEventCompat(event));
        }

        @Override // androidx.navigationevent.NavigationEventHandler
        public void onBackStarted(NavigationEvent event) {
            kotlin.jvm.internal.s.g(event, "event");
            this.onBackPressedCallback.handleOnBackStarted(new BackEventCompat(event));
        }

        public final void setLifecycleActive(boolean z10) {
            this.isLifecycleActive = z10;
            setBackEnabled(z10 && this.onBackPressedCallback.isEnabled());
        }
    }

    public OnBackPressedCallback(boolean z10) {
        this.isEnabled = z10;
    }

    public final void addCloseable$activity(AutoCloseable closeable) {
        kotlin.jvm.internal.s.g(closeable, "closeable");
        this.closeables.add(closeable);
    }

    public final OnBackPressedEventHandler createNavigationEventHandler$activity(NavigationEventInfo info) {
        kotlin.jvm.internal.s.g(info, "info");
        OnBackPressedEventHandler onBackPressedEventHandler = new OnBackPressedEventHandler(this, info);
        this.eventHandlers.add(onBackPressedEventHandler);
        return onBackPressedEventHandler;
    }

    @MainThread
    public void handleOnBackCancelled() {
    }

    @MainThread
    public abstract void handleOnBackPressed();

    @MainThread
    public void handleOnBackProgressed(BackEventCompat backEvent) {
        kotlin.jvm.internal.s.g(backEvent, "backEvent");
    }

    @MainThread
    public void handleOnBackStarted(BackEventCompat backEvent) {
        kotlin.jvm.internal.s.g(backEvent, "backEvent");
    }

    @MainThread
    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @MainThread
    public final void remove() throws Exception {
        boolean zIsTerminated;
        Iterator<AutoCloseable> it = this.closeables.iterator();
        kotlin.jvm.internal.s.f(it, "iterator(...)");
        while (it.hasNext()) {
            AutoCloseable next = it.next();
            if (next instanceof AutoCloseable) {
                next.close();
            } else if (next instanceof ExecutorService) {
                ExecutorService executorService = (ExecutorService) next;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z10 = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z10) {
                                executorService.shutdownNow();
                                z10 = true;
                            }
                        }
                    }
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                }
            } else if (next instanceof TypedArray) {
                ((TypedArray) next).recycle();
            } else if (next instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) next).release();
            } else {
                if (!(next instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) next).release();
            }
        }
        this.closeables.clear();
        Iterator<OnBackPressedEventHandler> it2 = this.eventHandlers.iterator();
        while (it2.hasNext()) {
            it2.next().remove();
        }
        this.eventHandlers.clear();
    }

    public final void removeCloseable$activity(AutoCloseable closeable) {
        kotlin.jvm.internal.s.g(closeable, "closeable");
        this.closeables.remove(closeable);
    }

    @MainThread
    public final void setEnabled(boolean z10) {
        this.isEnabled = z10;
        for (OnBackPressedEventHandler onBackPressedEventHandler : this.eventHandlers) {
            onBackPressedEventHandler.setBackEnabled(onBackPressedEventHandler.isLifecycleActive() && z10);
        }
    }
}
