package androidx.compose.foundation.selection;

import androidx.compose.foundation.ClickableNode;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableStateKt;
import d9.r0;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import s9.a;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
final class ToggleableNode extends ClickableNode {
    private final a _onClick;
    private c onValueChange;
    private boolean value;

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.ToggleableNode$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1 extends t implements a {
        final /* synthetic */ c $onValueChange;
        final /* synthetic */ boolean $value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, boolean z10) {
            super(0);
            this.$onValueChange = cVar;
            this.$value = z10;
        }

        @Override // s9.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m960invoke();
            return r0.f1833a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m960invoke() {
            this.$onValueChange.invoke(Boolean.valueOf(!this.$value));
        }
    }

    public /* synthetic */ ToggleableNode(boolean z10, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z11, Role role, c cVar, k kVar) {
        this(z10, mutableInteractionSource, indicationNodeFactory, z11, role, cVar);
    }

    @Override // androidx.compose.foundation.AbstractClickableNode
    public void applyAdditionalSemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, ToggleableStateKt.ToggleableState(this.value));
    }

    public final a get_onClick() {
        return this._onClick;
    }

    /* JADX INFO: renamed from: update-QzZPfjk, reason: not valid java name */
    public final void m959updateQzZPfjk(boolean z10, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z11, Role role, c cVar) {
        if (this.value != z10) {
            this.value = z10;
            SemanticsModifierNodeKt.invalidateSemantics(this);
        }
        this.onValueChange = cVar;
        m275updateQzZPfjk(mutableInteractionSource, indicationNodeFactory, z11, (String) null, role, this._onClick);
    }

    private ToggleableNode(boolean z10, MutableInteractionSource mutableInteractionSource, IndicationNodeFactory indicationNodeFactory, boolean z11, Role role, c cVar) {
        super(mutableInteractionSource, indicationNodeFactory, z11, null, role, new AnonymousClass1(cVar, z10), null);
        this.value = z10;
        this.onValueChange = cVar;
        this._onClick = new ToggleableNode$_onClick$1(this);
    }
}
