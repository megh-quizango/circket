package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface MouseSelectionObserver {
    /* JADX INFO: renamed from: onDrag-3MmeM6k */
    boolean mo1300onDrag3MmeM6k(long j10, SelectionAdjustment selectionAdjustment);

    void onDragDone();

    /* JADX INFO: renamed from: onExtend-k-4lQ0M */
    boolean mo1301onExtendk4lQ0M(long j10);

    /* JADX INFO: renamed from: onExtendDrag-k-4lQ0M */
    boolean mo1302onExtendDragk4lQ0M(long j10);

    /* JADX INFO: renamed from: onStart-3MmeM6k */
    boolean mo1303onStart3MmeM6k(long j10, SelectionAdjustment selectionAdjustment);
}
