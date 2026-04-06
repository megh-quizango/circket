package androidx.compose.ui.text.android.selection;

import androidx.annotation.RequiresApi;
import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 1)
@RequiresApi(34)
public final class Api34SegmentFinder {
    public static final int $stable = 0;
    public static final Api34SegmentFinder INSTANCE = new Api34SegmentFinder();

    private Api34SegmentFinder() {
    }

    public final android.text.SegmentFinder toAndroidSegmentFinder$ui_text(final SegmentFinder segmentFinder) {
        return new android.text.SegmentFinder() { // from class: androidx.compose.ui.text.android.selection.Api34SegmentFinder$toAndroidSegmentFinder$1
            public int nextEndBoundary(int i10) {
                return segmentFinder.nextEndBoundary(i10);
            }

            public int nextStartBoundary(int i10) {
                return segmentFinder.nextStartBoundary(i10);
            }

            public int previousEndBoundary(int i10) {
                return segmentFinder.previousEndBoundary(i10);
            }

            public int previousStartBoundary(int i10) {
                return segmentFinder.previousStartBoundary(i10);
            }
        };
    }
}
