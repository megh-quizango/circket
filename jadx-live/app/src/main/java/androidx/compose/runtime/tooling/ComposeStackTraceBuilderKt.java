package androidx.compose.runtime.tooling;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.SlotReader;
import androidx.compose.runtime.SlotTable;
import androidx.compose.runtime.SlotWriter;
import e9.p0;
import java.util.List;
import kotlin.jvm.internal.j0;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeStackTraceBuilderKt {
    public static final List<ComposeStackTraceFrame> buildTrace(SlotWriter slotWriter, Object obj, int i10, Integer num) {
        if (slotWriter.getClosed() || slotWriter.getSize$runtime() == 0) {
            return p0.f1915j;
        }
        WriterTraceBuilder writerTraceBuilder = new WriterTraceBuilder(slotWriter);
        int iIntValue = num != null ? num.intValue() : slotWriter.getParent() < 0 ? slotWriter.parent(i10) : slotWriter.getParent();
        if (obj == null) {
            obj = Integer.valueOf(slotWriter.groupSlotIndex(i10));
        }
        while (i10 >= 0) {
            writerTraceBuilder.processEdge(slotWriter.sourceInformationOf$runtime(i10), obj);
            obj = slotWriter.anchor(i10);
            if (iIntValue >= 0) {
                int i11 = iIntValue;
                iIntValue = slotWriter.parent(iIntValue);
                i10 = i11;
            } else {
                i10 = iIntValue;
            }
        }
        return writerTraceBuilder.trace();
    }

    public static /* synthetic */ List buildTrace$default(SlotWriter slotWriter, Object obj, int i10, Integer num, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            i10 = slotWriter.getCurrentGroup();
        }
        if ((i11 & 4) != 0) {
            num = null;
        }
        return buildTrace(slotWriter, obj, i10, num);
    }

    public static final ObjectLocation findLocation(SlotTable slotTable, c cVar) {
        SlotReader slotReaderOpenReader = slotTable.openReader();
        try {
            j0 j0Var = new j0();
            while (j0Var.f2477j < slotTable.getGroupsSize()) {
                if (slotReaderOpenReader.isNode(j0Var.f2477j) && ((Boolean) cVar.invoke(slotReaderOpenReader.node(j0Var.f2477j))).booleanValue()) {
                    return new ObjectLocation(j0Var.f2477j, null);
                }
                int iSlotSize = slotReaderOpenReader.slotSize(j0Var.f2477j);
                for (int i10 = 0; i10 < iSlotSize; i10++) {
                    if (((Boolean) cVar.invoke(slotReaderOpenReader.groupGet(j0Var.f2477j, i10))).booleanValue()) {
                        return new ObjectLocation(j0Var.f2477j, Integer.valueOf(i10));
                    }
                }
                j0Var.f2477j++;
            }
            return null;
        } finally {
            slotReaderOpenReader.close();
        }
    }

    public static final Integer findSubcompositionContextGroup(SlotTable slotTable, CompositionContext compositionContext) {
        SlotReader slotReaderOpenReader = slotTable.openReader();
        try {
            return findSubcompositionContextGroup$lambda$3$scanGroup(slotReaderOpenReader, compositionContext, 0, slotReaderOpenReader.getSize());
        } finally {
            slotReaderOpenReader.close();
        }
    }

    private static final Integer findSubcompositionContextGroup$lambda$3$scanGroup(SlotReader slotReader, CompositionContext compositionContext, int i10, int i11) {
        Integer numFindSubcompositionContextGroup$lambda$3$scanGroup;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int iGroupSize = slotReader.groupSize(i10) + i10;
            if (slotReader.hasMark(i10) && slotReader.groupKey(i10) == 206 && s.b(slotReader.groupObjectKey(i10), ComposerKt.getReference())) {
                Object objGroupGet = slotReader.groupGet(i10, 0);
                ComposerImpl.CompositionContextHolder compositionContextHolder = objGroupGet instanceof ComposerImpl.CompositionContextHolder ? (ComposerImpl.CompositionContextHolder) objGroupGet : null;
                if (compositionContextHolder != null && s.b(compositionContextHolder.getRef(), compositionContext)) {
                    return Integer.valueOf(i10);
                }
            }
            if (slotReader.containsMark(i10) && (numFindSubcompositionContextGroup$lambda$3$scanGroup = findSubcompositionContextGroup$lambda$3$scanGroup(slotReader, compositionContext, i10 + 1, iGroupSize)) != null) {
                return Integer.valueOf(numFindSubcompositionContextGroup$lambda$3$scanGroup.intValue());
            }
            i10 = iGroupSize;
        }
    }

    public static final List<ComposeStackTraceFrame> traceForGroup(SlotReader slotReader, int i10, Object obj) {
        ReaderTraceBuilder readerTraceBuilder = new ReaderTraceBuilder(slotReader);
        int iParent = slotReader.parent(i10);
        Anchor anchor = slotReader.anchor(i10);
        while (i10 >= 0) {
            readerTraceBuilder.processEdge(slotReader.getTable$runtime().sourceInformationOf(i10), obj);
            if (iParent >= 0) {
                Anchor anchor2 = anchor;
                anchor = slotReader.anchor(iParent);
                i10 = iParent;
                iParent = slotReader.parent(iParent);
                obj = anchor2;
            } else {
                i10 = iParent;
                obj = anchor;
            }
        }
        return readerTraceBuilder.trace();
    }

    public static final List<ComposeStackTraceFrame> buildTrace(SlotReader slotReader) {
        if (!slotReader.getClosed() && slotReader.getSize() != 0) {
            ReaderTraceBuilder readerTraceBuilder = new ReaderTraceBuilder(slotReader);
            int parent = slotReader.getParent();
            Object objValueOf = Integer.valueOf(slotReader.getSlot());
            while (parent >= 0) {
                readerTraceBuilder.processEdge(slotReader.getTable$runtime().sourceInformationOf(parent), objValueOf);
                objValueOf = slotReader.anchor(parent);
                parent = slotReader.parent(parent);
            }
            return readerTraceBuilder.trace();
        }
        return p0.f1915j;
    }
}
