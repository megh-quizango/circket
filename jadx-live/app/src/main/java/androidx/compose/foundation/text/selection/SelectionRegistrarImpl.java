package androidx.compose.foundation.text.selection;

import androidx.collection.LongObjectMap;
import androidx.collection.LongObjectMapKt;
import androidx.collection.MutableLongObjectMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import e9.h0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import s9.c;
import s9.e;
import s9.g;
import s9.i;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class SelectionRegistrarImpl implements SelectionRegistrar {
    private final MutableLongObjectMap<Selectable> _selectableMap;
    private final List<Selectable> _selectables;
    private c afterSelectableUnsubscribe;
    private AtomicLong incrementId;
    private c onPositionChangeCallback;
    private c onSelectableChangeCallback;
    private i onSelectionUpdateCallback;
    private s9.a onSelectionUpdateEndCallback;
    private e onSelectionUpdateSelectAll;
    private g onSelectionUpdateStartCallback;
    private boolean sorted;
    private final MutableState subselections$delegate;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Saver<SelectionRegistrarImpl, Long> Saver = SaverKt.Saver(SelectionRegistrarImpl$Companion$Saver$1.INSTANCE, SelectionRegistrarImpl$Companion$Saver$2.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        public final Saver<SelectionRegistrarImpl, Long> getSaver() {
            return SelectionRegistrarImpl.Saver;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$sort$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements e {
        final /* synthetic */ LayoutCoordinates $containerLayoutCoordinates;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LayoutCoordinates layoutCoordinates) {
            super(2);
            this.$containerLayoutCoordinates = layoutCoordinates;
        }

        @Override // s9.e
        public final Integer invoke(Selectable selectable, Selectable selectable2) {
            LayoutCoordinates layoutCoordinates = selectable.getLayoutCoordinates();
            LayoutCoordinates layoutCoordinates2 = selectable2.getLayoutCoordinates();
            long jMo5552localPositionOfR5De75A = layoutCoordinates != null ? this.$containerLayoutCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates, Offset.Companion.m3904getZeroF1C5BW0()) : Offset.Companion.m3904getZeroF1C5BW0();
            long jMo5552localPositionOfR5De75A2 = layoutCoordinates2 != null ? this.$containerLayoutCoordinates.mo5552localPositionOfR5De75A(layoutCoordinates2, Offset.Companion.m3904getZeroF1C5BW0()) : Offset.Companion.m3904getZeroF1C5BW0();
            return Integer.valueOf(Offset.m3889getYimpl(jMo5552localPositionOfR5De75A) == Offset.m3889getYimpl(jMo5552localPositionOfR5De75A2) ? g9.a.a(Float.valueOf(Offset.m3888getXimpl(jMo5552localPositionOfR5De75A)), Float.valueOf(Offset.m3888getXimpl(jMo5552localPositionOfR5De75A2))) : g9.a.a(Float.valueOf(Offset.m3889getYimpl(jMo5552localPositionOfR5De75A)), Float.valueOf(Offset.m3889getYimpl(jMo5552localPositionOfR5De75A2))));
        }
    }

    public /* synthetic */ SelectionRegistrarImpl(long j10, k kVar) {
        this(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$2(e eVar, Object obj, Object obj2) {
        return ((Number) eVar.invoke(obj, obj2)).intValue();
    }

    public final c getAfterSelectableUnsubscribe$foundation_release() {
        return this.afterSelectableUnsubscribe;
    }

    public final c getOnPositionChangeCallback$foundation_release() {
        return this.onPositionChangeCallback;
    }

    public final c getOnSelectableChangeCallback$foundation_release() {
        return this.onSelectableChangeCallback;
    }

    public final i getOnSelectionUpdateCallback$foundation_release() {
        return this.onSelectionUpdateCallback;
    }

    public final s9.a getOnSelectionUpdateEndCallback$foundation_release() {
        return this.onSelectionUpdateEndCallback;
    }

    public final e getOnSelectionUpdateSelectAll$foundation_release() {
        return this.onSelectionUpdateSelectAll;
    }

    public final g getOnSelectionUpdateStartCallback$foundation_release() {
        return this.onSelectionUpdateStartCallback;
    }

    public final LongObjectMap<Selectable> getSelectableMap$foundation_release() {
        return this._selectableMap;
    }

    public final List<Selectable> getSelectables$foundation_release() {
        return this._selectables;
    }

    public final boolean getSorted$foundation_release() {
        return this.sorted;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public LongObjectMap<Selection> getSubselections() {
        return (LongObjectMap) this.subselections$delegate.getValue();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public long nextSelectableId() {
        long andIncrement = this.incrementId.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = this.incrementId.getAndIncrement();
        }
        return andIncrement;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifyPositionChange(long j10) {
        this.sorted = false;
        c cVar = this.onPositionChangeCallback;
        if (cVar != null) {
            cVar.invoke(Long.valueOf(j10));
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifySelectableChange(long j10) {
        c cVar = this.onSelectableChangeCallback;
        if (cVar != null) {
            cVar.invoke(Long.valueOf(j10));
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    /* JADX INFO: renamed from: notifySelectionUpdate-njBpvok */
    public boolean mo1436notifySelectionUpdatenjBpvok(LayoutCoordinates layoutCoordinates, long j10, long j11, boolean z10, SelectionAdjustment selectionAdjustment, boolean z11) {
        i iVar = this.onSelectionUpdateCallback;
        if (iVar != null) {
            return ((Boolean) iVar.invoke(Boolean.valueOf(z11), layoutCoordinates, Offset.m3877boximpl(j10), Offset.m3877boximpl(j11), Boolean.valueOf(z10), selectionAdjustment)).booleanValue();
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifySelectionUpdateEnd() {
        s9.a aVar = this.onSelectionUpdateEndCallback;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void notifySelectionUpdateSelectAll(long j10, boolean z10) {
        e eVar = this.onSelectionUpdateSelectAll;
        if (eVar != null) {
            eVar.invoke(Boolean.valueOf(z10), Long.valueOf(j10));
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    /* JADX INFO: renamed from: notifySelectionUpdateStart-ubNVwUQ */
    public void mo1437notifySelectionUpdateStartubNVwUQ(LayoutCoordinates layoutCoordinates, long j10, SelectionAdjustment selectionAdjustment, boolean z10) {
        g gVar = this.onSelectionUpdateStartCallback;
        if (gVar != null) {
            gVar.invoke(Boolean.valueOf(z10), layoutCoordinates, Offset.m3877boximpl(j10), selectionAdjustment);
        }
    }

    public final void setAfterSelectableUnsubscribe$foundation_release(c cVar) {
        this.afterSelectableUnsubscribe = cVar;
    }

    public final void setOnPositionChangeCallback$foundation_release(c cVar) {
        this.onPositionChangeCallback = cVar;
    }

    public final void setOnSelectableChangeCallback$foundation_release(c cVar) {
        this.onSelectableChangeCallback = cVar;
    }

    public final void setOnSelectionUpdateCallback$foundation_release(i iVar) {
        this.onSelectionUpdateCallback = iVar;
    }

    public final void setOnSelectionUpdateEndCallback$foundation_release(s9.a aVar) {
        this.onSelectionUpdateEndCallback = aVar;
    }

    public final void setOnSelectionUpdateSelectAll$foundation_release(e eVar) {
        this.onSelectionUpdateSelectAll = eVar;
    }

    public final void setOnSelectionUpdateStartCallback$foundation_release(g gVar) {
        this.onSelectionUpdateStartCallback = gVar;
    }

    public final void setSorted$foundation_release(boolean z10) {
        this.sorted = z10;
    }

    public void setSubselections(LongObjectMap<Selection> longObjectMap) {
        this.subselections$delegate.setValue(longObjectMap);
    }

    public final List<Selectable> sort(LayoutCoordinates layoutCoordinates) {
        if (!this.sorted) {
            h0.p(this._selectables, new b(new AnonymousClass1(layoutCoordinates), 0));
            this.sorted = true;
        }
        return getSelectables$foundation_release();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public Selectable subscribe(Selectable selectable) {
        if (selectable.getSelectableId() == 0) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + selectable.getSelectableId()).toString());
        }
        if (this._selectableMap.containsKey(selectable.getSelectableId())) {
            throw new IllegalArgumentException(("Another selectable with the id: " + selectable + ".selectableId has already subscribed.").toString());
        }
        this._selectableMap.set(selectable.getSelectableId(), selectable);
        this._selectables.add(selectable);
        this.sorted = false;
        return selectable;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public void unsubscribe(Selectable selectable) {
        if (this._selectableMap.containsKey(selectable.getSelectableId())) {
            this._selectables.remove(selectable);
            this._selectableMap.remove(selectable.getSelectableId());
            c cVar = this.afterSelectableUnsubscribe;
            if (cVar != null) {
                cVar.invoke(Long.valueOf(selectable.getSelectableId()));
            }
        }
    }

    private SelectionRegistrarImpl(long j10) {
        this._selectables = new ArrayList();
        this._selectableMap = LongObjectMapKt.mutableLongObjectMapOf();
        this.incrementId = new AtomicLong(j10);
        this.subselections$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(LongObjectMapKt.emptyLongObjectMap(), null, 2, null);
    }

    public SelectionRegistrarImpl() {
        this(1L);
    }
}
