package androidx.activity.compose.internal;

import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.CallSuper;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.navigationevent.NavigationEvent;
import androidx.navigationevent.NavigationEventHandler;
import androidx.navigationevent.NavigationEventInfo;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class BackHandlerCompat {
    public static final int $stable = 8;
    private final NavigationEventInfo info;
    private final NavigationEventHandler<NavigationEventInfo> navigationEventHandler;
    private final OnBackPressedCallback onBackPressedCallback = new OnBackPressedCallback() { // from class: androidx.activity.compose.internal.BackHandlerCompat$onBackPressedCallback$1
        {
            super(false);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackCancelled() {
            this.this$0.onBackCancelled();
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            this.this$0.onBackCompleted();
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackProgressed(BackEventCompat backEventCompat) {
            this.this$0.onBackProgressed(backEventCompat);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackStarted(BackEventCompat backEventCompat) {
            this.this$0.onBackStarted(backEventCompat);
        }
    };

    public BackHandlerCompat(final NavigationEventInfo navigationEventInfo) {
        this.info = navigationEventInfo;
        this.navigationEventHandler = new NavigationEventHandler<NavigationEventInfo>(navigationEventInfo) { // from class: androidx.activity.compose.internal.BackHandlerCompat$navigationEventHandler$1
            @Override // androidx.navigationevent.NavigationEventHandler
            public void onBackCancelled() {
                this.this$0.onBackCancelled();
            }

            @Override // androidx.navigationevent.NavigationEventHandler
            public void onBackCompleted() {
                this.this$0.onBackCompleted();
            }

            @Override // androidx.navigationevent.NavigationEventHandler
            public void onBackProgressed(NavigationEvent navigationEvent) {
                this.this$0.onBackProgressed(new BackEventCompat(navigationEvent));
            }

            @Override // androidx.navigationevent.NavigationEventHandler
            public void onBackStarted(NavigationEvent navigationEvent) {
                this.this$0.onBackStarted(new BackEventCompat(navigationEvent));
            }
        };
    }

    public final NavigationEventInfo getInfo() {
        return this.info;
    }

    public final NavigationEventHandler<NavigationEventInfo> getNavigationEventHandler() {
        return this.navigationEventHandler;
    }

    public final OnBackPressedCallback getOnBackPressedCallback() {
        return this.onBackPressedCallback;
    }

    @CallSuper
    public boolean isBackEnabled() {
        return this.onBackPressedCallback.isEnabled() && this.navigationEventHandler.isBackEnabled();
    }

    public void onBackCancelled() {
    }

    public abstract void onBackCompleted();

    public void onBackProgressed(BackEventCompat backEventCompat) {
    }

    public void onBackStarted(BackEventCompat backEventCompat) {
    }

    @CallSuper
    public void setBackEnabled(boolean z10) {
        this.onBackPressedCallback.setEnabled(z10);
        this.navigationEventHandler.setBackEnabled(z10);
    }
}
