package androidx.compose.material3;

import androidx.compose.runtime.MutableState;
import d9.r0;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1 extends t implements s9.a {
    final /* synthetic */ MutableState<MenuAnchorType> $anchorTypeState;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ s9.c $onExpandedChange;
    final /* synthetic */ String $type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenu_androidKt$ExposedDropdownMenuBox$scope$1$1$menuAnchor$1(MutableState<MenuAnchorType> mutableState, String str, s9.c cVar, boolean z10) {
        super(0);
        this.$anchorTypeState = mutableState;
        this.$type = str;
        this.$onExpandedChange = cVar;
        this.$expanded = z10;
    }

    @Override // s9.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m1845invoke();
        return r0.f1833a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m1845invoke() {
        this.$anchorTypeState.setValue(MenuAnchorType.m1969boximpl(this.$type));
        this.$onExpandedChange.invoke(Boolean.valueOf(!this.$expanded));
    }
}
