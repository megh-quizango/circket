package androidx.compose.runtime;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 2)
@InternalComposeApi
public final class MovableContent<P> {
    public static final int $stable = 0;
    private final s9.f content;

    public MovableContent(s9.f fVar) {
        this.content = fVar;
    }

    public final s9.f getContent() {
        return this.content;
    }
}
