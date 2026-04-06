package androidx.compose.ui.graphics.vector;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface VectorConfig {

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class DefaultImpls {
        @Deprecated
        public static <T> T getOrDefault(VectorConfig vectorConfig, VectorProperty<T> vectorProperty, T t2) {
            return (T) VectorConfig.super.getOrDefault(vectorProperty, t2);
        }
    }

    default <T> T getOrDefault(VectorProperty<T> vectorProperty, T t2) {
        return t2;
    }
}
