package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.StabilityInferred;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public abstract class StateRecord {
    public static final int $stable = 8;
    private StateRecord next;
    private long snapshotId;

    public StateRecord(long j10) {
        this.snapshotId = j10;
    }

    public abstract void assign(StateRecord stateRecord);

    public abstract StateRecord create();

    @d9.e
    public /* synthetic */ StateRecord create(int i10) {
        StateRecord stateRecordCreate = create();
        stateRecordCreate.snapshotId = SnapshotId_jvmKt.toSnapshotId(i10);
        return stateRecordCreate;
    }

    public final StateRecord getNext$runtime() {
        return this.next;
    }

    public final long getSnapshotId$runtime() {
        return this.snapshotId;
    }

    public final void setNext$runtime(StateRecord stateRecord) {
        this.next = stateRecord;
    }

    public final void setSnapshotId$runtime(long j10) {
        this.snapshotId = j10;
    }

    public StateRecord create(long j10) {
        StateRecord stateRecordCreate = create();
        stateRecordCreate.snapshotId = j10;
        return stateRecordCreate;
    }

    public StateRecord() {
        this(SnapshotKt.currentSnapshot().getSnapshotId());
    }

    @d9.e
    public StateRecord(int i10) {
        this(SnapshotId_jvmKt.toSnapshotId(i10));
    }
}
