package androidx.compose.foundation.pager;

import a5.a;
import androidx.compose.runtime.Stable;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public interface PagerSnapDistance {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final PagerSnapDistance atMost(int i10) {
            if (i10 >= 0) {
                return new PagerSnapDistanceMaxPages(i10);
            }
            throw new IllegalArgumentException(a.i("pages should be greater than or equal to 0. You have used ", i10, '.').toString());
        }
    }

    int calculateTargetPage(int i10, int i11, float f, int i12, int i13);
}
