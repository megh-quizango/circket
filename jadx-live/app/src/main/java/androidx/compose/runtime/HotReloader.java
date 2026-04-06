package androidx.compose.runtime;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class HotReloader {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        private final void loadStateAndCompose(Object obj) {
            Recomposer.Companion.loadStateAndComposeForHotReload$runtime(obj);
        }

        private final Object saveStateAndDispose(Object obj) {
            return Recomposer.Companion.saveStateAndDisposeForHotReload$runtime();
        }

        public final void clearErrors() {
            Recomposer.Companion.clearErrors$runtime();
        }

        public final List<RecomposerErrorInfo> getCurrentErrors() {
            return Recomposer.Companion.getCurrentErrors$runtime();
        }

        public final void invalidateGroupsWithKey(int i10) {
            Recomposer.Companion.invalidateGroupsWithKey$runtime(i10);
        }

        public final void simulateHotReload$runtime(Object obj) {
            loadStateAndCompose(saveStateAndDispose(obj));
        }

        private Companion() {
        }
    }
}
