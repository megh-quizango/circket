package androidx.work.impl.constraints;

import androidx.annotation.MainThread;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public interface ConstraintListener<T> {
    @MainThread
    void onConstraintChanged(T t2);
}
