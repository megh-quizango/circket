package androidx.compose.runtime;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface SnapshotMutationPolicy<T> {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static <T> T merge(SnapshotMutationPolicy<T> snapshotMutationPolicy, T t2, T t10, T t11) {
            return (T) SnapshotMutationPolicy.super.merge(t2, t10, t11);
        }
    }

    boolean equivalent(T t2, T t10);

    default T merge(T t2, T t10, T t11) {
        return null;
    }
}
