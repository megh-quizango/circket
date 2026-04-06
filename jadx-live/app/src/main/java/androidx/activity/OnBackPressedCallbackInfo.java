package androidx.activity;

import androidx.lifecycle.LifecycleOwner;
import androidx.navigationevent.NavigationEventInfo;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class OnBackPressedCallbackInfo extends NavigationEventInfo {
    private final OnBackPressedCallback callback;
    private final LifecycleOwner owner;

    public OnBackPressedCallbackInfo(OnBackPressedCallback callback, LifecycleOwner lifecycleOwner) {
        kotlin.jvm.internal.s.g(callback, "callback");
        this.callback = callback;
        this.owner = lifecycleOwner;
    }

    public static /* synthetic */ OnBackPressedCallbackInfo copy$default(OnBackPressedCallbackInfo onBackPressedCallbackInfo, OnBackPressedCallback onBackPressedCallback, LifecycleOwner lifecycleOwner, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            onBackPressedCallback = onBackPressedCallbackInfo.callback;
        }
        if ((i10 & 2) != 0) {
            lifecycleOwner = onBackPressedCallbackInfo.owner;
        }
        return onBackPressedCallbackInfo.copy(onBackPressedCallback, lifecycleOwner);
    }

    public final OnBackPressedCallback component1() {
        return this.callback;
    }

    public final LifecycleOwner component2() {
        return this.owner;
    }

    public final OnBackPressedCallbackInfo copy(OnBackPressedCallback callback, LifecycleOwner lifecycleOwner) {
        kotlin.jvm.internal.s.g(callback, "callback");
        return new OnBackPressedCallbackInfo(callback, lifecycleOwner);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnBackPressedCallbackInfo)) {
            return false;
        }
        OnBackPressedCallbackInfo onBackPressedCallbackInfo = (OnBackPressedCallbackInfo) obj;
        return kotlin.jvm.internal.s.b(this.callback, onBackPressedCallbackInfo.callback) && kotlin.jvm.internal.s.b(this.owner, onBackPressedCallbackInfo.owner);
    }

    public final OnBackPressedCallback getCallback() {
        return this.callback;
    }

    public final LifecycleOwner getOwner() {
        return this.owner;
    }

    public int hashCode() {
        int iHashCode = this.callback.hashCode() * 31;
        LifecycleOwner lifecycleOwner = this.owner;
        return iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode());
    }

    public String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.callback + ", owner=" + this.owner + ')';
    }

    public /* synthetic */ OnBackPressedCallbackInfo(OnBackPressedCallback onBackPressedCallback, LifecycleOwner lifecycleOwner, int i10, kotlin.jvm.internal.k kVar) {
        this(onBackPressedCallback, (i10 & 2) != 0 ? null : lifecycleOwner);
    }
}
