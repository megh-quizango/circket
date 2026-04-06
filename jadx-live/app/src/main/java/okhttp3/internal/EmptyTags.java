package okhttp3.internal;

import kotlin.jvm.internal.s;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class EmptyTags extends Tags {
    public static final EmptyTags INSTANCE = new EmptyTags();

    private EmptyTags() {
        super(null);
    }

    @Override // okhttp3.internal.Tags
    public <T> T get(c key) {
        s.g(key, "key");
        return null;
    }

    @Override // okhttp3.internal.Tags
    public <T> Tags plus(c key, T t2) {
        s.g(key, "key");
        return t2 != null ? new LinkedTags(key, t2, this) : this;
    }

    public String toString() {
        return "{}";
    }
}
