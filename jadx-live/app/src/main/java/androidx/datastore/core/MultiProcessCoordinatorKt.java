package androidx.datastore.core;

import i9.j;
import java.io.File;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class MultiProcessCoordinatorKt {
    public static final InterProcessCoordinator createMultiProcessCoordinator(j context, File file) {
        s.g(context, "context");
        s.g(file, "file");
        return new MultiProcessCoordinator(context, file);
    }
}
