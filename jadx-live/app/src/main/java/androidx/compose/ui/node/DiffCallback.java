package androidx.compose.ui.node;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public interface DiffCallback {
    boolean areItemsTheSame(int i10, int i11);

    void insert(int i10);

    void remove(int i10, int i11);

    void same(int i10, int i11);
}
