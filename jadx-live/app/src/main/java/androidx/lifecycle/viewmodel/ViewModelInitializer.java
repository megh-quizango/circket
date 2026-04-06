package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewModelInitializer<T extends ViewModel> {
    private final c clazz;
    private final s9.c initializer;

    public ViewModelInitializer(c clazz, s9.c initializer) {
        s.g(clazz, "clazz");
        s.g(initializer, "initializer");
        this.clazz = clazz;
        this.initializer = initializer;
    }

    public final c getClazz$lifecycle_viewmodel() {
        return this.clazz;
    }

    public final s9.c getInitializer$lifecycle_viewmodel() {
        return this.initializer;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelInitializer(Class<T> clazz, s9.c initializer) {
        this(m0.a(clazz), initializer);
        s.g(clazz, "clazz");
        s.g(initializer, "initializer");
    }
}
