package androidx.compose.foundation.text.selection;

import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionContainerKt$SelectionContainer$registrarImpl$1 extends t implements s9.a {
    public static final SelectionContainerKt$SelectionContainer$registrarImpl$1 INSTANCE = new SelectionContainerKt$SelectionContainer$registrarImpl$1();

    public SelectionContainerKt$SelectionContainer$registrarImpl$1() {
        super(0);
    }

    @Override // s9.a
    public final SelectionRegistrarImpl invoke() {
        return new SelectionRegistrarImpl();
    }
}
