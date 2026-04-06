package androidx.compose.runtime.changelist;

import androidx.compose.runtime.Anchor;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RememberManager;
import androidx.compose.runtime.SlotWriter;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.p0;
import kotlin.jvm.internal.s;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class FixupList extends OperationsDebugStringFormattable {
    public static final int $stable = 8;
    private final Operations operations = new Operations();
    private final Operations pendingOperations = new Operations();

    public final void clear() {
        this.pendingOperations.clear();
        this.operations.clear();
    }

    public final void createAndInsertNode(s9.a aVar, int i10, Anchor anchor) {
        Operations operations = this.operations;
        Operation.InsertNodeFixup insertNodeFixup = Operation.InsertNodeFixup.INSTANCE;
        operations.pushOp(insertNodeFixup);
        Operations operationsM3528constructorimpl = Operations.WriteScope.m3528constructorimpl(operations);
        Operations.WriteScope.m3536setObjectDKhxnng(operationsM3528constructorimpl, Operation.ObjectParameter.m3505constructorimpl(0), aVar);
        operationsM3528constructorimpl.intArgs[operationsM3528constructorimpl.intArgsSize - operationsM3528constructorimpl.opCodes[operationsM3528constructorimpl.opCodesSize - 1].getInts()] = i10;
        Operations.WriteScope.m3536setObjectDKhxnng(operationsM3528constructorimpl, Operation.ObjectParameter.m3505constructorimpl(1), anchor);
        operations.ensureAllArgumentsPushedFor(insertNodeFixup);
        Operations operations2 = this.pendingOperations;
        Operation.PostInsertNodeFixup postInsertNodeFixup = Operation.PostInsertNodeFixup.INSTANCE;
        operations2.pushOp(postInsertNodeFixup);
        Operations operationsM3528constructorimpl2 = Operations.WriteScope.m3528constructorimpl(operations2);
        operationsM3528constructorimpl2.intArgs[operationsM3528constructorimpl2.intArgsSize - operationsM3528constructorimpl2.opCodes[operationsM3528constructorimpl2.opCodesSize - 1].getInts()] = i10;
        Operations.WriteScope.m3536setObjectDKhxnng(operationsM3528constructorimpl2, Operation.ObjectParameter.m3505constructorimpl(0), anchor);
        operations2.ensureAllArgumentsPushedFor(postInsertNodeFixup);
    }

    public final void endNodeInsert() {
        if (!this.pendingOperations.isNotEmpty()) {
            ComposerKt.composeImmediateRuntimeError("Cannot end node insertion, there are no pending operations that can be realized.");
        }
        this.pendingOperations.popInto(this.operations);
    }

    public final void executeAndFlushAllPendingFixups(Applier<?> applier, SlotWriter slotWriter, RememberManager rememberManager, OperationErrorContext operationErrorContext) {
        if (!this.pendingOperations.isEmpty()) {
            ComposerKt.composeImmediateRuntimeError("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        this.operations.executeAndFlushAllPendingOperations(applier, slotWriter, rememberManager, operationErrorContext);
    }

    public final int getSize() {
        return this.operations.getSize();
    }

    public final boolean isEmpty() {
        return this.operations.isEmpty();
    }

    public final boolean isNotEmpty() {
        return this.operations.isNotEmpty();
    }

    @Override // androidx.compose.runtime.changelist.OperationsDebugStringFormattable
    public String toDebugString(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("FixupList instance containing " + getSize() + " operations");
        if (sb.length() > 0) {
            sb.append(":\n" + this.operations.toDebugString(str));
        }
        String string = sb.toString();
        s.f(string, "toString(...)");
        return string;
    }

    public final <V, T> void updateNode(V v10, e eVar) {
        Operations operations = this.operations;
        Operation.UpdateNode updateNode = Operation.UpdateNode.INSTANCE;
        operations.pushOp(updateNode);
        Operations operationsM3528constructorimpl = Operations.WriteScope.m3528constructorimpl(operations);
        Operations.WriteScope.m3536setObjectDKhxnng(operationsM3528constructorimpl, Operation.ObjectParameter.m3505constructorimpl(0), v10);
        int iM3505constructorimpl = Operation.ObjectParameter.m3505constructorimpl(1);
        s.e(eVar, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        p0.d(2, eVar);
        Operations.WriteScope.m3536setObjectDKhxnng(operationsM3528constructorimpl, iM3505constructorimpl, eVar);
        operations.ensureAllArgumentsPushedFor(updateNode);
    }
}
