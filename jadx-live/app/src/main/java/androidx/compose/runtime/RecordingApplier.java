package androidx.compose.runtime;

import androidx.collection.MutableIntList;
import androidx.collection.MutableObjectList;
import androidx.compose.runtime.internal.RememberEventDispatcher;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class RecordingApplier<N> implements Applier<N> {
    public static final int APPLY = 7;
    public static final int CLEAR = 4;
    public static final int DOWN = 1;
    public static final int INSERT_BOTTOM_UP = 5;
    public static final int INSERT_TOP_DOWN = 6;
    public static final int MOVE = 3;
    public static final int REMOVE = 2;
    public static final int REUSE = 8;
    public static final int UP = 0;
    private N current;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private final MutableIntList operations = new MutableIntList(0, 1, null);
    private final MutableObjectList<Object> instances = new MutableObjectList<>(0, 1, null);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.k kVar) {
            this();
        }

        private Companion() {
        }
    }

    public RecordingApplier(N n) {
        this.current = n;
    }

    @Override // androidx.compose.runtime.Applier
    public void apply(s9.e eVar, Object obj) {
        this.operations.add(7);
        this.instances.add(eVar);
        this.instances.add(obj);
    }

    @Override // androidx.compose.runtime.Applier
    public void clear() {
        this.operations.add(4);
    }

    @Override // androidx.compose.runtime.Applier
    public void down(N n) {
        this.operations.add(1);
        this.instances.add(n);
    }

    @Override // androidx.compose.runtime.Applier
    public N getCurrent() {
        return this.current;
    }

    @Override // androidx.compose.runtime.Applier
    public void insertBottomUp(int i10, N n) {
        this.operations.add(5);
        this.operations.add(i10);
        this.instances.add(n);
    }

    @Override // androidx.compose.runtime.Applier
    public void insertTopDown(int i10, N n) {
        this.operations.add(6);
        this.operations.add(i10);
        this.instances.add(n);
    }

    @Override // androidx.compose.runtime.Applier
    public void move(int i10, int i11, int i12) {
        this.operations.add(3);
        this.operations.add(i10);
        this.operations.add(i11);
        this.operations.add(i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void playTo(Applier<N> applier, RememberEventDispatcher rememberEventDispatcher) {
        Exception exc;
        int i10;
        int i11;
        MutableIntList mutableIntList = this.operations;
        int i12 = mutableIntList._size;
        MutableObjectList<Object> mutableObjectList = this.instances;
        int i13 = 0;
        MutableObjectList mutableObjectList2 = new MutableObjectList(0, 1, null);
        applier.onBeginChanges();
        int i14 = 0;
        while (i13 < i12) {
            int i15 = i13 + 1;
            try {
                try {
                    switch (mutableIntList.get(i13)) {
                        case 0:
                            applier.up();
                            i13 = i15;
                            break;
                        case 1:
                            int i16 = i14 + 1;
                            applier.down(mutableObjectList.get(i14));
                            i14 = i16;
                            i13 = i15;
                            break;
                        case 2:
                            int i17 = i13 + 2;
                            i13 += 3;
                            applier.remove(mutableIntList.get(i15), mutableIntList.get(i17));
                            break;
                        case 3:
                            int i18 = i13 + 2;
                            try {
                                int i19 = i13 + 3;
                                try {
                                    i13 += 4;
                                    applier.move(mutableIntList.get(i15), mutableIntList.get(i18), mutableIntList.get(i19));
                                } catch (Exception e) {
                                    exc = e;
                                    i10 = i19;
                                    throw new ComposePausableCompositionException(mutableObjectList, mutableObjectList2, mutableIntList, i10, exc);
                                }
                            } catch (Exception e10) {
                                exc = e10;
                                i10 = i18;
                            }
                            break;
                        case 4:
                            applier.clear();
                            i13 = i15;
                            break;
                        case 5:
                            i13 += 2;
                            i11 = i14 + 1;
                            applier.insertBottomUp(mutableIntList.get(i15), mutableObjectList.get(i14));
                            i14 = i11;
                            break;
                        case 6:
                            i13 += 2;
                            try {
                                i11 = i14 + 1;
                                applier.insertTopDown(mutableIntList.get(i15), mutableObjectList.get(i14));
                                i14 = i11;
                            } catch (Exception e11) {
                                exc = e11;
                                i10 = i13;
                                throw new ComposePausableCompositionException(mutableObjectList, mutableObjectList2, mutableIntList, i10, exc);
                            }
                            break;
                        case 7:
                            int i20 = i14 + 1;
                            Object obj = mutableObjectList.get(i14);
                            s.e(obj, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            p0.d(2, obj);
                            i14 += 2;
                            applier.apply((s9.e) obj, mutableObjectList.get(i20));
                            i13 = i15;
                            break;
                        case 8:
                            Object current = applier.getCurrent();
                            if (current instanceof ComposeNodeLifecycleCallback) {
                                rememberEventDispatcher.dispatchOnDeactivateIfNecessary((ComposeNodeLifecycleCallback) current);
                            }
                            mutableObjectList2.add(current);
                            applier.reuse();
                            i13 = i15;
                            break;
                        default:
                            i13 = i15;
                            break;
                    }
                } catch (Throwable th) {
                    applier.onEndChanges();
                    throw th;
                }
            } catch (Exception e12) {
                i10 = i15;
                exc = e12;
            }
        }
        if (i14 != mutableObjectList.getSize()) {
            ComposerKt.composeImmediateRuntimeError("Applier operation size mismatch");
        }
        mutableObjectList.clear();
        mutableIntList.clear();
        applier.onEndChanges();
    }

    @Override // androidx.compose.runtime.Applier
    public void remove(int i10, int i11) {
        this.operations.add(2);
        this.operations.add(i10);
        this.operations.add(i11);
    }

    @Override // androidx.compose.runtime.Applier
    public void reuse() {
        this.operations.add(8);
    }

    public void setCurrent(N n) {
        this.current = n;
    }

    @Override // androidx.compose.runtime.Applier
    public void up() {
        this.operations.add(0);
    }
}
