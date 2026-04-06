package androidx.compose.runtime.snapshots;

import aa.o;
import androidx.activity.v;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.internal.AtomicInt;
import androidx.compose.runtime.internal.SnapshotThreadLocal;
import androidx.compose.runtime.internal.WeakReference;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotIdSet;
import d9.i;
import d9.r0;
import e9.p0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SnapshotKt {
    private static final long INVALID_SNAPSHOT = 0;
    private static List<? extends s9.e> applyObservers;
    private static final SnapshotWeakSet<StateObject> extraStateObjects;
    private static final GlobalSnapshot globalSnapshot;
    private static List<? extends s9.c> globalWriteObservers;
    private static long nextSnapshotId;
    private static SnapshotIdSet openSnapshots;
    private static AtomicInt pendingApplyObserverCount;
    private static final SnapshotDoubleIndexHeap pinningTable;
    private static final Snapshot snapshotInitializer;
    private static final s9.c emptyLambda = new v(4);
    private static final SnapshotThreadLocal<Snapshot> threadSnapshot = new SnapshotThreadLocal<>();
    private static final Object lock = new Object();

    static {
        SnapshotIdSet.Companion companion = SnapshotIdSet.Companion;
        openSnapshots = companion.getEMPTY();
        long j10 = 1;
        nextSnapshotId = SnapshotId_jvmKt.toSnapshotId(1) + j10;
        pinningTable = new SnapshotDoubleIndexHeap();
        extraStateObjects = new SnapshotWeakSet<>();
        p0 p0Var = p0.f1915j;
        applyObservers = p0Var;
        globalWriteObservers = p0Var;
        long j11 = nextSnapshotId;
        nextSnapshotId = j10 + j11;
        GlobalSnapshot globalSnapshot2 = new GlobalSnapshot(j11, companion.getEMPTY());
        openSnapshots = openSnapshots.set(globalSnapshot2.getSnapshotId());
        globalSnapshot = globalSnapshot2;
        snapshotInitializer = globalSnapshot2;
        pendingApplyObserverCount = new AtomicInt(0);
    }

    public static final SnapshotIdSet addRange(SnapshotIdSet snapshotIdSet, long j10, long j11) {
        while (s.j(j10, j11) < 0) {
            snapshotIdSet = snapshotIdSet.set(j10);
            j10 += (long) 1;
        }
        return snapshotIdSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T advanceGlobalSnapshot(s9.c r15) {
        /*
            androidx.compose.runtime.snapshots.GlobalSnapshot r0 = androidx.compose.runtime.snapshots.SnapshotKt.globalSnapshot
            java.lang.Object r1 = getLock()
            monitor-enter(r1)
            androidx.collection.MutableScatterSet r2 = r0.getModified$runtime()     // Catch: java.lang.Throwable -> L14
            if (r2 == 0) goto L17
            androidx.compose.runtime.internal.AtomicInt r3 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount     // Catch: java.lang.Throwable -> L14
            r4 = 1
            r3.add(r4)     // Catch: java.lang.Throwable -> L14
            goto L17
        L14:
            r15 = move-exception
            goto L9c
        L17:
            java.lang.Object r15 = resetGlobalSnapshotLocked(r0, r15)     // Catch: java.lang.Throwable -> L14
            monitor-exit(r1)
            r1 = 0
            if (r2 == 0) goto L47
            r3 = -1
            java.util.List<? extends s9.e> r4 = androidx.compose.runtime.snapshots.SnapshotKt.applyObservers     // Catch: java.lang.Throwable -> L39
            int r5 = r4.size()     // Catch: java.lang.Throwable -> L39
            r6 = r1
        L27:
            if (r6 >= r5) goto L3b
            java.lang.Object r7 = r4.get(r6)     // Catch: java.lang.Throwable -> L39
            s9.e r7 = (s9.e) r7     // Catch: java.lang.Throwable -> L39
            java.util.Set r8 = androidx.compose.runtime.collection.ScatterSetWrapperKt.wrapIntoSet(r2)     // Catch: java.lang.Throwable -> L39
            r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L39
            int r6 = r6 + 1
            goto L27
        L39:
            r15 = move-exception
            goto L41
        L3b:
            androidx.compose.runtime.internal.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount
            r0.add(r3)
            goto L47
        L41:
            androidx.compose.runtime.internal.AtomicInt r0 = androidx.compose.runtime.snapshots.SnapshotKt.pendingApplyObserverCount
            r0.add(r3)
            throw r15
        L47:
            java.lang.Object r0 = getLock()
            monitor-enter(r0)
            checkAndOverwriteUnusedRecordsLocked()     // Catch: java.lang.Throwable -> L8b
            if (r2 == 0) goto L98
            java.lang.Object[] r3 = r2.elements     // Catch: java.lang.Throwable -> L8b
            long[] r2 = r2.metadata     // Catch: java.lang.Throwable -> L8b
            int r4 = r2.length     // Catch: java.lang.Throwable -> L8b
            int r4 = r4 + (-2)
            if (r4 < 0) goto L98
            r5 = r1
        L5b:
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L8b
            long r8 = ~r6     // Catch: java.lang.Throwable -> L8b
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L93
            int r8 = r5 - r4
            int r8 = ~r8     // Catch: java.lang.Throwable -> L8b
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r1
        L75:
            if (r10 >= r8) goto L91
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.32E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L8d
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]     // Catch: java.lang.Throwable -> L8b
            androidx.compose.runtime.snapshots.StateObject r11 = (androidx.compose.runtime.snapshots.StateObject) r11     // Catch: java.lang.Throwable -> L8b
            processForUnusedRecordsLocked(r11)     // Catch: java.lang.Throwable -> L8b
            goto L8d
        L8b:
            r15 = move-exception
            goto L9a
        L8d:
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L75
        L91:
            if (r8 != r9) goto L98
        L93:
            if (r5 == r4) goto L98
            int r5 = r5 + 1
            goto L5b
        L98:
            monitor-exit(r0)
            return r15
        L9a:
            monitor-exit(r0)
            throw r15
        L9c:
            monitor-exit(r1)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotKt.advanceGlobalSnapshot(s9.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAndOverwriteUnusedRecordsLocked() {
        SnapshotWeakSet<StateObject> snapshotWeakSet = extraStateObjects;
        int size$runtime = snapshotWeakSet.getSize$runtime();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= size$runtime) {
                break;
            }
            WeakReference<StateObject> weakReference = snapshotWeakSet.getValues$runtime()[i10];
            StateObject stateObject = weakReference != null ? weakReference.get() : null;
            if (stateObject != null && overwriteUnusedRecordsLocked(stateObject)) {
                if (i11 != i10) {
                    snapshotWeakSet.getValues$runtime()[i11] = weakReference;
                    snapshotWeakSet.getHashes$runtime()[i11] = snapshotWeakSet.getHashes$runtime()[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < size$runtime; i12++) {
            snapshotWeakSet.getValues$runtime()[i12] = null;
            snapshotWeakSet.getHashes$runtime()[i12] = 0;
        }
        if (i11 != size$runtime) {
            snapshotWeakSet.setSize$runtime(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Snapshot createTransparentSnapshotWithNoParentReadObserver(Snapshot snapshot, s9.c cVar, boolean z10) {
        boolean z11 = snapshot instanceof MutableSnapshot;
        if (z11 || snapshot == null) {
            return new TransparentObserverMutableSnapshot(z11 ? (MutableSnapshot) snapshot : null, cVar, null, false, z10);
        }
        return new TransparentObserverSnapshot(snapshot, cVar, false, z10);
    }

    public static /* synthetic */ Snapshot createTransparentSnapshotWithNoParentReadObserver$default(Snapshot snapshot, s9.c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            cVar = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return createTransparentSnapshotWithNoParentReadObserver(snapshot, cVar, z10);
    }

    public static final <T extends StateRecord> T current(T t2, Snapshot snapshot) {
        T t10;
        T t11 = (T) readable(t2, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        if (t11 != null) {
            return t11;
        }
        synchronized (getLock()) {
            t10 = (T) readable(t2, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        }
        if (t10 != null) {
            return t10;
        }
        readError();
        throw new i();
    }

    public static final Snapshot currentSnapshot() {
        Snapshot snapshot = threadSnapshot.get();
        return snapshot == null ? globalSnapshot : snapshot;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 emptyLambda$lambda$1(SnapshotIdSet snapshotIdSet) {
        return r0.f1833a;
    }

    private static final StateRecord findYoungestOr(StateRecord stateRecord, s9.c cVar) {
        StateRecord stateRecord2 = stateRecord;
        while (stateRecord != null) {
            if (((Boolean) cVar.invoke(stateRecord)).booleanValue()) {
                return stateRecord;
            }
            if (s.j(stateRecord2.getSnapshotId$runtime(), stateRecord.getSnapshotId$runtime()) < 0) {
                stateRecord2 = stateRecord;
            }
            stateRecord = stateRecord.getNext$runtime();
        }
        return stateRecord2;
    }

    public static final Object getLock() {
        return lock;
    }

    public static /* synthetic */ void getLock$annotations() {
    }

    public static final Snapshot getSnapshotInitializer() {
        return snapshotInitializer;
    }

    public static /* synthetic */ void getSnapshotInitializer$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.c mergedReadObserver(s9.c cVar, s9.c cVar2, boolean z10) {
        if (!z10) {
            cVar2 = null;
        }
        return (cVar == null || cVar2 == null || cVar == cVar2) ? cVar == null ? cVar2 : cVar : new b(0, cVar, cVar2);
    }

    public static /* synthetic */ s9.c mergedReadObserver$default(s9.c cVar, s9.c cVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return mergedReadObserver(cVar, cVar2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 mergedReadObserver$lambda$2(s9.c cVar, s9.c cVar2, Object obj) {
        cVar.invoke(obj);
        cVar2.invoke(obj);
        return r0.f1833a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s9.c mergedWriteObserver(s9.c cVar, s9.c cVar2) {
        return (cVar == null || cVar2 == null || cVar == cVar2) ? cVar == null ? cVar2 : cVar : new b(1, cVar, cVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 mergedWriteObserver$lambda$3(s9.c cVar, s9.c cVar2, Object obj) {
        cVar.invoke(obj);
        cVar2.invoke(obj);
        return r0.f1833a;
    }

    public static final <T extends StateRecord> T newOverwritableRecordLocked(T t2, StateObject stateObject) {
        T t10 = (T) usedLocked(stateObject);
        if (t10 != null) {
            t10.setSnapshotId$runtime(Long.MAX_VALUE);
            return t10;
        }
        T t11 = (T) t2.create(Long.MAX_VALUE);
        t11.setNext$runtime(stateObject.getFirstStateRecord());
        stateObject.prependStateRecord(t11);
        return t11;
    }

    public static final <T extends StateRecord> T newWritableRecord(T t2, StateObject stateObject, Snapshot snapshot) {
        T t10;
        synchronized (getLock()) {
            t10 = (T) newWritableRecordLocked(t2, stateObject, snapshot);
        }
        return t10;
    }

    private static final <T extends StateRecord> T newWritableRecordLocked(T t2, StateObject stateObject, Snapshot snapshot) {
        T t10 = (T) newOverwritableRecordLocked(t2, stateObject);
        t10.assign(t2);
        t10.setSnapshotId$runtime(snapshot.getSnapshotId());
        return t10;
    }

    public static final void notifyWrite(Snapshot snapshot, StateObject stateObject) {
        snapshot.setWriteCount$runtime(snapshot.getWriteCount$runtime() + 1);
        s9.c writeObserver$runtime = snapshot.getWriteObserver$runtime();
        if (writeObserver$runtime != null) {
            writeObserver$runtime.invoke(stateObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<StateRecord, StateRecord> optimisticMerges(long j10, MutableSnapshot mutableSnapshot, SnapshotIdSet snapshotIdSet) {
        long[] jArr;
        Map<StateRecord, StateRecord> map;
        SnapshotIdSet snapshotIdSet2;
        long[] jArr2;
        Map<StateRecord, StateRecord> map2;
        SnapshotIdSet snapshotIdSet3;
        int i10;
        long j11 = j10;
        MutableScatterSet<StateObject> modified$runtime = mutableSnapshot.getModified$runtime();
        Map<StateRecord, StateRecord> map3 = null;
        if (modified$runtime == null) {
            return null;
        }
        SnapshotIdSet snapshotIdSetOr = mutableSnapshot.getInvalid$runtime().set(mutableSnapshot.getSnapshotId()).or(mutableSnapshot.getPreviousIds$runtime());
        Object[] objArr = modified$runtime.elements;
        long[] jArr3 = modified$runtime.metadata;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i11 = 0;
        while (true) {
            long j12 = jArr3[i11];
            if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8;
                int i13 = 8 - ((~(i11 - length)) >>> 31);
                int i14 = 0;
                while (i14 < i13) {
                    if ((255 & j12) < 128) {
                        StateObject stateObject = (StateObject) objArr[(i11 << 3) + i14];
                        map2 = map3;
                        StateRecord firstStateRecord = stateObject.getFirstStateRecord();
                        i10 = i12;
                        StateRecord stateRecord = readable(firstStateRecord, j11, snapshotIdSet);
                        if (stateRecord == null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr3;
                            StateRecord stateRecord2 = readable(firstStateRecord, j11, snapshotIdSetOr);
                            if (stateRecord2 != null && !stateRecord.equals(stateRecord2)) {
                                snapshotIdSet3 = snapshotIdSetOr;
                                StateRecord stateRecord3 = readable(firstStateRecord, mutableSnapshot.getSnapshotId(), mutableSnapshot.getInvalid$runtime());
                                if (stateRecord3 == null) {
                                    readError();
                                    throw new i();
                                }
                                StateRecord stateRecordMergeRecords = stateObject.mergeRecords(stateRecord2, stateRecord, stateRecord3);
                                if (stateRecordMergeRecords == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(stateRecord, stateRecordMergeRecords);
                                map4 = map4;
                            }
                        }
                        snapshotIdSet3 = snapshotIdSetOr;
                    } else {
                        jArr2 = jArr3;
                        map2 = map3;
                        snapshotIdSet3 = snapshotIdSetOr;
                        i10 = i12;
                    }
                    j12 >>= i10;
                    i14++;
                    j11 = j10;
                    map3 = map2;
                    i12 = i10;
                    jArr3 = jArr2;
                    snapshotIdSetOr = snapshotIdSet3;
                }
                jArr = jArr3;
                map = map3;
                snapshotIdSet2 = snapshotIdSetOr;
                if (i13 != i12) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                map = map3;
                snapshotIdSet2 = snapshotIdSetOr;
            }
            if (i11 == length) {
                return map4;
            }
            i11++;
            j11 = j10;
            map3 = map;
            jArr3 = jArr;
            snapshotIdSetOr = snapshotIdSet2;
        }
    }

    public static final <T extends StateRecord, R> R overwritable(T t2, StateObject stateObject, T t10, s9.c cVar) {
        Snapshot current;
        R r10;
        synchronized (getLock()) {
            current = Snapshot.Companion.getCurrent();
            r10 = (R) cVar.invoke(overwritableRecord(t2, stateObject, current, t10));
        }
        notifyWrite(current, stateObject);
        return r10;
    }

    public static final <T extends StateRecord> T overwritableRecord(T t2, StateObject stateObject, Snapshot snapshot, T t10) {
        T t11;
        if (snapshot.getReadOnly()) {
            snapshot.mo3589recordModified$runtime(stateObject);
        }
        long snapshotId = snapshot.getSnapshotId();
        if (t10.getSnapshotId$runtime() == snapshotId) {
            return t10;
        }
        synchronized (getLock()) {
            t11 = (T) newOverwritableRecordLocked(t2, stateObject);
        }
        t11.setSnapshotId$runtime(snapshotId);
        if (t10.getSnapshotId$runtime() != SnapshotId_jvmKt.toSnapshotId(1)) {
            snapshot.mo3589recordModified$runtime(stateObject);
        }
        return t11;
    }

    private static final boolean overwriteUnusedRecordsLocked(StateObject stateObject) {
        StateRecord stateRecord;
        long jLowestOrDefault = pinningTable.lowestOrDefault(nextSnapshotId);
        StateRecord stateRecord2 = null;
        StateRecord firstStateRecord = null;
        int i10 = 0;
        for (StateRecord firstStateRecord2 = stateObject.getFirstStateRecord(); firstStateRecord2 != null; firstStateRecord2 = firstStateRecord2.getNext$runtime()) {
            long snapshotId$runtime = firstStateRecord2.getSnapshotId$runtime();
            if (snapshotId$runtime != INVALID_SNAPSHOT) {
                if (s.j(snapshotId$runtime, jLowestOrDefault) >= 0) {
                    i10++;
                } else if (stateRecord2 == null) {
                    i10++;
                    stateRecord2 = firstStateRecord2;
                } else {
                    if (s.j(firstStateRecord2.getSnapshotId$runtime(), stateRecord2.getSnapshotId$runtime()) < 0) {
                        stateRecord = stateRecord2;
                        stateRecord2 = firstStateRecord2;
                    } else {
                        stateRecord = firstStateRecord2;
                    }
                    if (firstStateRecord == null) {
                        firstStateRecord = stateObject.getFirstStateRecord();
                        StateRecord stateRecord3 = firstStateRecord;
                        while (true) {
                            if (firstStateRecord == null) {
                                firstStateRecord = stateRecord3;
                                break;
                            }
                            if (s.j(firstStateRecord.getSnapshotId$runtime(), jLowestOrDefault) >= 0) {
                                break;
                            }
                            if (s.j(stateRecord3.getSnapshotId$runtime(), firstStateRecord.getSnapshotId$runtime()) < 0) {
                                stateRecord3 = firstStateRecord;
                            }
                            firstStateRecord = firstStateRecord.getNext$runtime();
                        }
                    }
                    stateRecord2.setSnapshotId$runtime(INVALID_SNAPSHOT);
                    stateRecord2.assign(firstStateRecord);
                    stateRecord2 = stateRecord;
                }
            }
        }
        return i10 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void processForUnusedRecordsLocked(StateObject stateObject) {
        if (overwriteUnusedRecordsLocked(stateObject)) {
            extraStateObjects.add(stateObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void readError() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends StateRecord> T readable(T t2, long j10, SnapshotIdSet snapshotIdSet) {
        T t10 = null;
        while (t2 != null) {
            if (valid(t2, j10, snapshotIdSet) && (t10 == null || s.j(t10.getSnapshotId$runtime(), t2.getSnapshotId$runtime()) < 0)) {
                t10 = t2;
            }
            t2 = (T) t2.getNext$runtime();
        }
        if (t10 != null) {
            return t10;
        }
        return null;
    }

    public static final void releasePinningLocked(int i10) {
        pinningTable.remove(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void reportReadonlySnapshotWrite() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T resetGlobalSnapshotLocked(GlobalSnapshot globalSnapshot2, s9.c cVar) {
        long snapshotId = globalSnapshot2.getSnapshotId();
        T t2 = (T) cVar.invoke(openSnapshots.clear(snapshotId));
        long j10 = nextSnapshotId;
        nextSnapshotId = ((long) 1) + j10;
        openSnapshots = openSnapshots.clear(snapshotId);
        globalSnapshot2.setSnapshotId$runtime(j10);
        globalSnapshot2.setInvalid$runtime(openSnapshots);
        globalSnapshot2.setWriteCount$runtime(0);
        globalSnapshot2.setModified$runtime(null);
        globalSnapshot2.releasePinnedSnapshotLocked$runtime();
        openSnapshots = openSnapshots.set(j10);
        return t2;
    }

    public static final <T> T sync(s9.a aVar) {
        T t2;
        synchronized (getLock()) {
            t2 = (T) aVar.invoke();
        }
        return t2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends Snapshot> T takeNewSnapshot(s9.c cVar) {
        return (T) advanceGlobalSnapshot(new o(cVar, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Snapshot takeNewSnapshot$lambda$12(s9.c cVar, SnapshotIdSet snapshotIdSet) {
        Snapshot snapshot = (Snapshot) cVar.invoke(snapshotIdSet);
        synchronized (getLock()) {
            openSnapshots = openSnapshots.set(snapshot.getSnapshotId());
        }
        return snapshot;
    }

    public static final int trackPinning(long j10, SnapshotIdSet snapshotIdSet) {
        int iAdd;
        long jLowest = snapshotIdSet.lowest(j10);
        synchronized (getLock()) {
            iAdd = pinningTable.add(jLowest);
        }
        return iAdd;
    }

    private static final StateRecord usedLocked(StateObject stateObject) {
        long jLowestOrDefault = pinningTable.lowestOrDefault(nextSnapshotId) - ((long) 1);
        SnapshotIdSet empty = SnapshotIdSet.Companion.getEMPTY();
        StateRecord stateRecord = null;
        for (StateRecord firstStateRecord = stateObject.getFirstStateRecord(); firstStateRecord != null; firstStateRecord = firstStateRecord.getNext$runtime()) {
            if (firstStateRecord.getSnapshotId$runtime() != INVALID_SNAPSHOT) {
                if (valid(firstStateRecord, jLowestOrDefault, empty)) {
                    if (stateRecord == null) {
                        stateRecord = firstStateRecord;
                    } else if (s.j(firstStateRecord.getSnapshotId$runtime(), stateRecord.getSnapshotId$runtime()) >= 0) {
                        return stateRecord;
                    }
                }
            }
            return firstStateRecord;
        }
        return null;
    }

    private static final boolean valid(long j10, long j11, SnapshotIdSet snapshotIdSet) {
        return (j11 == INVALID_SNAPSHOT || s.j(j11, j10) > 0 || snapshotIdSet.get(j11)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void validateOpen(Snapshot snapshot) {
        long jLowestOrDefault;
        if (openSnapshots.get(snapshot.getSnapshotId())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: snapshotId=");
        sb.append(snapshot.getSnapshotId());
        sb.append(", disposed=");
        sb.append(snapshot.getDisposed$runtime());
        sb.append(", applied=");
        MutableSnapshot mutableSnapshot = snapshot instanceof MutableSnapshot ? (MutableSnapshot) snapshot : null;
        sb.append(mutableSnapshot != null ? Boolean.valueOf(mutableSnapshot.getApplied$runtime()) : "read-only");
        sb.append(", lowestPin=");
        synchronized (getLock()) {
            jLowestOrDefault = pinningTable.lowestOrDefault(-1L);
        }
        sb.append(jLowestOrDefault);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final <T extends StateRecord, R> R withCurrent(T t2, s9.c cVar) {
        return (R) cVar.invoke(current(t2));
    }

    public static final <T extends StateRecord, R> R writable(T t2, StateObject stateObject, Snapshot snapshot, s9.c cVar) {
        R r10;
        synchronized (getLock()) {
            r10 = (R) cVar.invoke(writableRecord(t2, stateObject, snapshot));
        }
        notifyWrite(snapshot, stateObject);
        return r10;
    }

    public static final <T extends StateRecord> T writableRecord(T t2, StateObject stateObject, Snapshot snapshot) {
        T t10;
        if (snapshot.getReadOnly()) {
            snapshot.mo3589recordModified$runtime(stateObject);
        }
        long snapshotId = snapshot.getSnapshotId();
        T t11 = (T) readable(t2, snapshotId, snapshot.getInvalid$runtime());
        if (t11 == null) {
            readError();
            throw new i();
        }
        if (t11.getSnapshotId$runtime() == snapshot.getSnapshotId()) {
            return t11;
        }
        synchronized (getLock()) {
            t10 = (T) readable(stateObject.getFirstStateRecord(), snapshotId, snapshot.getInvalid$runtime());
            if (t10 == null) {
                readError();
                throw new i();
            }
            if (t10.getSnapshotId$runtime() != snapshotId) {
                t10 = (T) newWritableRecordLocked(t10, stateObject, snapshot);
            }
        }
        s.e(t10, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (t11.getSnapshotId$runtime() != SnapshotId_jvmKt.toSnapshotId(1)) {
            snapshot.mo3589recordModified$runtime(stateObject);
        }
        return t10;
    }

    private static final boolean valid(StateRecord stateRecord, long j10, SnapshotIdSet snapshotIdSet) {
        return valid(j10, stateRecord.getSnapshotId$runtime(), snapshotIdSet);
    }

    public static final <T extends StateRecord> T readable(T t2, StateObject stateObject) {
        T t10;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot current = companion.getCurrent();
        s9.c readObserver = current.getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(stateObject);
        }
        T t11 = (T) readable(t2, current.getSnapshotId(), current.getInvalid$runtime());
        if (t11 != null) {
            return t11;
        }
        synchronized (getLock()) {
            Snapshot current2 = companion.getCurrent();
            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
            s.e(firstStateRecord, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t10 = (T) readable(firstStateRecord, current2.getSnapshotId(), current2.getInvalid$runtime());
            if (t10 == null) {
                readError();
                throw new i();
            }
        }
        return t10;
    }

    public static final <T extends StateRecord, R> R writable(T t2, StateObject stateObject, s9.c cVar) {
        Snapshot current;
        R r10;
        synchronized (getLock()) {
            current = Snapshot.Companion.getCurrent();
            r10 = (R) cVar.invoke(writableRecord(t2, stateObject, current));
        }
        notifyWrite(current, stateObject);
        return r10;
    }

    public static final <T extends StateRecord> T current(T t2) {
        T t10;
        Snapshot.Companion companion = Snapshot.Companion;
        Snapshot current = companion.getCurrent();
        T t11 = (T) readable(t2, current.getSnapshotId(), current.getInvalid$runtime());
        if (t11 != null) {
            return t11;
        }
        synchronized (getLock()) {
            Snapshot current2 = companion.getCurrent();
            t10 = (T) readable(t2, current2.getSnapshotId(), current2.getInvalid$runtime());
        }
        if (t10 != null) {
            return t10;
        }
        readError();
        throw new i();
    }

    public static final <T extends StateRecord> T readable(T t2, StateObject stateObject, Snapshot snapshot) {
        T t10;
        s9.c readObserver = snapshot.getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(stateObject);
        }
        T t11 = (T) readable(t2, snapshot.getSnapshotId(), snapshot.getInvalid$runtime());
        if (t11 != null) {
            return t11;
        }
        synchronized (getLock()) {
            Snapshot current = Snapshot.Companion.getCurrent();
            StateRecord firstStateRecord = stateObject.getFirstStateRecord();
            s.e(firstStateRecord, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            t10 = (T) readable(firstStateRecord, current.getSnapshotId(), current.getInvalid$runtime());
            if (t10 == null) {
                readError();
                throw new i();
            }
        }
        return t10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void advanceGlobalSnapshot() {
        advanceGlobalSnapshot(emptyLambda);
    }
}
