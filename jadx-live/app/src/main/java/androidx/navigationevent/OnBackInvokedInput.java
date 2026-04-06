package androidx.navigationevent;

import android.os.Build;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.RequiresApi;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@RequiresApi(33)
public abstract class OnBackInvokedInput extends NavigationEventInput {
    private boolean backInvokedCallbackRegistered;
    private final OnBackInvokedCallback onBackInvokedCallback;
    private final int onBackInvokedCallbackPriority;
    private final OnBackInvokedDispatcher onBackInvokedDispatcher;

    public /* synthetic */ OnBackInvokedInput(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10, k kVar) {
        this(onBackInvokedDispatcher, i10);
    }

    @RequiresApi(34)
    private final OnBackInvokedCallback createOnBackAnimationCallback() {
        return new OnBackAnimationCallback() { // from class: androidx.navigationevent.OnBackInvokedInput.createOnBackAnimationCallback.1
            public void onBackCancelled() {
                OnBackInvokedInput.this.dispatchOnBackCancelled();
            }

            public void onBackInvoked() {
                OnBackInvokedInput.this.dispatchOnBackCompleted();
            }

            public void onBackProgressed(BackEvent backEvent) {
                s.g(backEvent, "backEvent");
                OnBackInvokedInput.this.dispatchOnBackProgressed(NavigationEvent_androidKt.NavigationEvent(backEvent));
            }

            public void onBackStarted(BackEvent backEvent) {
                s.g(backEvent, "backEvent");
                OnBackInvokedInput.this.dispatchOnBackStarted(NavigationEvent_androidKt.NavigationEvent(backEvent));
            }
        };
    }

    private final void updateBackInvokedCallbackState(boolean z10) {
        if (z10 && !this.backInvokedCallbackRegistered) {
            this.onBackInvokedDispatcher.registerOnBackInvokedCallback(this.onBackInvokedCallbackPriority, this.onBackInvokedCallback);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (z10 || !this.backInvokedCallbackRegistered) {
                return;
            }
            this.onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.onBackInvokedCallback);
            this.backInvokedCallbackRegistered = false;
        }
    }

    @Override // androidx.navigationevent.NavigationEventInput
    public void onHasEnabledHandlersChanged(boolean z10) {
        updateBackInvokedCallbackState(z10);
    }

    @Override // androidx.navigationevent.NavigationEventInput
    public void onRemoved() {
        updateBackInvokedCallbackState(false);
    }

    private OnBackInvokedInput(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10) {
        this.onBackInvokedDispatcher = onBackInvokedDispatcher;
        this.onBackInvokedCallbackPriority = i10;
        this.onBackInvokedCallback = Build.VERSION.SDK_INT == 33 ? new a(this, 0) : createOnBackAnimationCallback();
    }
}
