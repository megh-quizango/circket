package androidx.compose.foundation.text.selection;

import androidx.collection.MutableLongObjectMap;
import d9.r0;
import kotlin.jvm.internal.t;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class MultiSelectionLayout$createSubSelections$2$1 extends t implements c {
    final /* synthetic */ Selection $selection;
    final /* synthetic */ MutableLongObjectMap<Selection> $this_apply;
    final /* synthetic */ MultiSelectionLayout this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiSelectionLayout$createSubSelections$2$1(MultiSelectionLayout multiSelectionLayout, MutableLongObjectMap<Selection> mutableLongObjectMap, Selection selection) {
        super(1);
        this.this$0 = multiSelectionLayout;
        this.$this_apply = mutableLongObjectMap;
        this.$selection = selection;
    }

    @Override // s9.c
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SelectableInfo) obj);
        return r0.f1833a;
    }

    public final void invoke(SelectableInfo selectableInfo) {
        this.this$0.createAndPutSubSelection(this.$this_apply, this.$selection, selectableInfo, 0, selectableInfo.getTextLength());
    }
}
