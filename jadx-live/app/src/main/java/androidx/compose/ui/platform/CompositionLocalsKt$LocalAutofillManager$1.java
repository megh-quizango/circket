package androidx.compose.ui.platform;

import androidx.compose.ui.autofill.AutofillManager;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
public final class CompositionLocalsKt$LocalAutofillManager$1 extends t implements s9.a {
    public static final CompositionLocalsKt$LocalAutofillManager$1 INSTANCE = new CompositionLocalsKt$LocalAutofillManager$1();

    public CompositionLocalsKt$LocalAutofillManager$1() {
        super(0);
    }

    @Override // s9.a
    public final AutofillManager invoke() {
        CompositionLocalsKt.noLocalProvidedFor("LocalAutofillManager");
        throw new d9.i();
    }
}
