package androidx.activity.compose;

import androidx.activity.compose.internal.BackHandlerCompat;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ComposeBackHandler extends BackHandlerCompat {
    private s9.a currentOnBackCompleted;

    public ComposeBackHandler(BackHandlerInfo backHandlerInfo) {
        super(backHandlerInfo);
        this.currentOnBackCompleted = new h(0);
    }

    public final s9.a getCurrentOnBackCompleted() {
        return this.currentOnBackCompleted;
    }

    @Override // androidx.activity.compose.internal.BackHandlerCompat
    public void onBackCompleted() {
        this.currentOnBackCompleted.invoke();
    }

    public final void setCurrentOnBackCompleted(s9.a aVar) {
        this.currentOnBackCompleted = aVar;
    }
}
