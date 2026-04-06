package okhttp3.internal;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.s;
import z9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class TagsKt {
    public static final <T> T computeIfAbsent(AtomicReference<Tags> atomicReference, c type, s9.a compute) {
        s.g(atomicReference, "<this>");
        s.g(type, "type");
        s.g(compute, "compute");
        T t2 = null;
        while (true) {
            Tags tags = atomicReference.get();
            T t10 = (T) tags.get(type);
            if (t10 != null) {
                return t10;
            }
            if (t2 == null) {
                t2 = (T) compute.invoke();
            }
            Tags tagsPlus = tags.plus(type, t2);
            while (!atomicReference.compareAndSet(tags, tagsPlus)) {
                if (atomicReference.get() != tags) {
                    break;
                }
            }
            return t2;
        }
    }
}
