package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class ChangeTracker implements TextFieldBuffer.ChangeList {
    public static final int $stable = 8;
    private MutableVector<Change> _changes;
    private MutableVector<Change> _changesTemp;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Change {
        private int originalEnd;
        private int originalStart;
        private int preEnd;
        private int preStart;

        public Change(int i10, int i11, int i12, int i13) {
            this.preStart = i10;
            this.preEnd = i11;
            this.originalStart = i12;
            this.originalEnd = i13;
        }

        public static /* synthetic */ Change copy$default(Change change, int i10, int i11, int i12, int i13, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                i10 = change.preStart;
            }
            if ((i14 & 2) != 0) {
                i11 = change.preEnd;
            }
            if ((i14 & 4) != 0) {
                i12 = change.originalStart;
            }
            if ((i14 & 8) != 0) {
                i13 = change.originalEnd;
            }
            return change.copy(i10, i11, i12, i13);
        }

        public final int component1() {
            return this.preStart;
        }

        public final int component2() {
            return this.preEnd;
        }

        public final int component3() {
            return this.originalStart;
        }

        public final int component4() {
            return this.originalEnd;
        }

        public final Change copy(int i10, int i11, int i12, int i13) {
            return new Change(i10, i11, i12, i13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Change)) {
                return false;
            }
            Change change = (Change) obj;
            return this.preStart == change.preStart && this.preEnd == change.preEnd && this.originalStart == change.originalStart && this.originalEnd == change.originalEnd;
        }

        public final int getOriginalEnd() {
            return this.originalEnd;
        }

        public final int getOriginalStart() {
            return this.originalStart;
        }

        public final int getPreEnd() {
            return this.preEnd;
        }

        public final int getPreStart() {
            return this.preStart;
        }

        public int hashCode() {
            return Integer.hashCode(this.originalEnd) + androidx.compose.foundation.b.c(this.originalStart, androidx.compose.foundation.b.c(this.preEnd, Integer.hashCode(this.preStart) * 31, 31), 31);
        }

        public final void setOriginalEnd(int i10) {
            this.originalEnd = i10;
        }

        public final void setOriginalStart(int i10) {
            this.originalStart = i10;
        }

        public final void setPreEnd(int i10) {
            this.preEnd = i10;
        }

        public final void setPreStart(int i10) {
            this.preStart = i10;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("Change(preStart=");
            sb.append(this.preStart);
            sb.append(", preEnd=");
            sb.append(this.preEnd);
            sb.append(", originalStart=");
            sb.append(this.originalStart);
            sb.append(", originalEnd=");
            return a5.a.m(sb, this.originalEnd, ')');
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChangeTracker() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final void appendNewChange(Change change, int i10, int i11, int i12) {
        int preEnd;
        if (this._changesTemp.isEmpty()) {
            preEnd = 0;
        } else {
            Change changeLast = this._changesTemp.last();
            preEnd = changeLast.getPreEnd() - changeLast.getOriginalEnd();
        }
        if (change == null) {
            int i13 = i10 - preEnd;
            change = new Change(i10, i11 + i12, i13, (i11 - i10) + i13);
        } else {
            if (change.getPreStart() > i10) {
                change.setPreStart(i10);
                change.setOriginalStart(i10);
            }
            if (i11 > change.getPreEnd()) {
                int preEnd2 = change.getPreEnd() - change.getOriginalEnd();
                change.setPreEnd(i11);
                change.setOriginalEnd(i11 - preEnd2);
            }
            change.setPreEnd(change.getPreEnd() + i12);
        }
        this._changesTemp.add(change);
    }

    public final void clearChanges() {
        this._changes.clear();
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    public int getChangeCount() {
        return this._changes.getSize();
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* JADX INFO: renamed from: getOriginalRange--jx7JFs */
    public long mo1132getOriginalRangejx7JFs(int i10) {
        Change change = this._changes.getContent()[i10];
        return TextRangeKt.TextRange(change.getOriginalStart(), change.getOriginalEnd());
    }

    @Override // androidx.compose.foundation.text.input.TextFieldBuffer.ChangeList
    /* JADX INFO: renamed from: getRange--jx7JFs */
    public long mo1133getRangejx7JFs(int i10) {
        Change change = this._changes.getContent()[i10];
        return TextRangeKt.TextRange(change.getPreStart(), change.getPreEnd());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChangeList(changes=[");
        MutableVector<Change> mutableVector = this._changes;
        int size = mutableVector.getSize();
        if (size > 0) {
            Change[] content = mutableVector.getContent();
            int i10 = 0;
            do {
                Change change = content[i10];
                sb.append("(" + change.getOriginalStart() + ',' + change.getOriginalEnd() + ")->(" + change.getPreStart() + ',' + change.getPreEnd() + ')');
                if (i10 < getChangeCount() - 1) {
                    sb.append(", ");
                }
                i10++;
            } while (i10 < size);
        }
        sb.append("])");
        String string = sb.toString();
        s.f(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void trackChange(int i10, int i11, int i12) {
        int preEnd;
        if (i10 == i11 && i12 == 0) {
            return;
        }
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i13 = i12 - (iMax - iMin);
        Change change = null;
        boolean z10 = false;
        for (int i14 = 0; i14 < this._changes.getSize(); i14++) {
            Change change2 = this._changes.getContent()[i14];
            int preStart = change2.getPreStart();
            if ((iMin > preStart || preStart > iMax) && (iMin > (preEnd = change2.getPreEnd()) || preEnd > iMax)) {
                if (change2.getPreStart() > iMax && !z10) {
                    appendNewChange(change, iMin, iMax, i13);
                    z10 = true;
                }
                if (z10) {
                    change2.setPreStart(change2.getPreStart() + i13);
                    change2.setPreEnd(change2.getPreEnd() + i13);
                }
                this._changesTemp.add(change2);
            } else if (change == null) {
                change = change2;
            } else {
                change.setPreEnd(change2.getPreEnd());
                change.setOriginalEnd(change2.getOriginalEnd());
            }
        }
        if (!z10) {
            appendNewChange(change, iMin, iMax, i13);
        }
        MutableVector<Change> mutableVector = this._changes;
        this._changes = this._changesTemp;
        this._changesTemp = mutableVector;
        mutableVector.clear();
    }

    public ChangeTracker(ChangeTracker changeTracker) {
        MutableVector<Change> mutableVector;
        int size;
        int i10 = 0;
        this._changes = new MutableVector<>(new Change[16], 0);
        this._changesTemp = new MutableVector<>(new Change[16], 0);
        if (changeTracker == null || (mutableVector = changeTracker._changes) == null || (size = mutableVector.getSize()) <= 0) {
            return;
        }
        Change[] content = mutableVector.getContent();
        do {
            Change change = content[i10];
            this._changes.add(new Change(change.getPreStart(), change.getPreEnd(), change.getOriginalStart(), change.getOriginalEnd()));
            i10++;
        } while (i10 < size);
    }

    public /* synthetic */ ChangeTracker(ChangeTracker changeTracker, int i10, k kVar) {
        this((i10 & 1) != 0 ? null : changeTracker);
    }
}
