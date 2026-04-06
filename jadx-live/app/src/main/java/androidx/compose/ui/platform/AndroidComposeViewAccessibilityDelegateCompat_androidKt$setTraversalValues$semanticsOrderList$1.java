package androidx.compose.ui.platform;

import androidx.collection.IntObjectMap;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeWithAdjustedBounds;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeViewAccessibilityDelegateCompat_androidKt$setTraversalValues$semanticsOrderList$1 extends t implements s9.c {
    final /* synthetic */ IntObjectMap<SemanticsNodeWithAdjustedBounds> $currentSemanticsNodes;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeViewAccessibilityDelegateCompat_androidKt$setTraversalValues$semanticsOrderList$1(IntObjectMap<SemanticsNodeWithAdjustedBounds> intObjectMap) {
        super(1);
        this.$currentSemanticsNodes = intObjectMap;
    }

    @Override // s9.c
    public final Boolean invoke(SemanticsNode semanticsNode) {
        return Boolean.valueOf(this.$currentSemanticsNodes.containsKey(semanticsNode.getId()));
    }
}
