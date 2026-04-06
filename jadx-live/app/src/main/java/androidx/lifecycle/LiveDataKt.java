package androidx.lifecycle;

import androidx.annotation.MainThread;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class LiveDataKt {
    @d9.e
    @MainThread
    public static final <T> Observer<T> observe(LiveData<T> liveData, LifecycleOwner owner, final s9.c onChanged) {
        s.g(liveData, "<this>");
        s.g(owner, "owner");
        s.g(onChanged, "onChanged");
        Observer<T> observer = new Observer() { // from class: androidx.lifecycle.LiveDataKt$observe$wrappedObserver$1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(T t2) {
                onChanged.invoke(t2);
            }
        };
        liveData.observe(owner, observer);
        return observer;
    }
}
