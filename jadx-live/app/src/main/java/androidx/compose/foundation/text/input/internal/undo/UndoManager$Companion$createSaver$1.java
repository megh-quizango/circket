package androidx.compose.foundation.text.input.internal.undo;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import e9.c0;
import f9.b;
import java.util.List;
import kotlin.jvm.internal.s;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class UndoManager$Companion$createSaver$1<T> implements Saver<UndoManager<T>, Object> {
    final /* synthetic */ Saver<T, Object> $itemSaver;

    public UndoManager$Companion$createSaver$1(Saver<T, Object> saver) {
        this.$itemSaver = saver;
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public UndoManager<T> restore(Object obj) {
        s.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        int iIntValue = ((Number) list.get(0)).intValue();
        int iIntValue2 = ((Number) list.get(1)).intValue();
        int iIntValue3 = ((Number) list.get(2)).intValue();
        Saver<T, Object> saver = this.$itemSaver;
        b bVarB = c0.b();
        int i10 = 3;
        while (i10 < iIntValue2 + 3) {
            T tRestore = saver.restore(list.get(i10));
            s.d(tRestore);
            bVarB.add(tRestore);
            i10++;
        }
        b bVarA = c0.a(bVarB);
        Saver<T, Object> saver2 = this.$itemSaver;
        b bVarB2 = c0.b();
        while (i10 < iIntValue2 + iIntValue3 + 3) {
            T tRestore2 = saver2.restore(list.get(i10));
            s.d(tRestore2);
            bVarB2.add(tRestore2);
            i10++;
        }
        return new UndoManager<>(bVarA, c0.a(bVarB2), iIntValue);
    }

    @Override // androidx.compose.runtime.saveable.Saver
    public Object save(SaverScope saverScope, UndoManager<T> undoManager) {
        Saver<T, Object> saver = this.$itemSaver;
        b bVarB = c0.b();
        bVarB.add(Integer.valueOf(((UndoManager) undoManager).capacity));
        bVarB.add(Integer.valueOf(((UndoManager) undoManager).undoStack.size()));
        bVarB.add(Integer.valueOf(((UndoManager) undoManager).redoStack.size()));
        SnapshotStateList snapshotStateList = ((UndoManager) undoManager).undoStack;
        int size = snapshotStateList.size();
        for (int i10 = 0; i10 < size; i10++) {
            bVarB.add(saver.save(saverScope, snapshotStateList.get(i10)));
        }
        SnapshotStateList snapshotStateList2 = ((UndoManager) undoManager).redoStack;
        int size2 = snapshotStateList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            bVarB.add(saver.save(saverScope, snapshotStateList2.get(i11)));
        }
        return c0.a(bVarB);
    }
}
