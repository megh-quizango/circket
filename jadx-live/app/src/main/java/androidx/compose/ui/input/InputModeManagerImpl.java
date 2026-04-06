package androidx.compose.ui.input;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 1)
public final class InputModeManagerImpl implements InputModeManager {
    public static final int $stable = 0;
    private final MutableState inputMode$delegate;
    private final c onRequestInputModeChange;

    public /* synthetic */ InputModeManagerImpl(int i10, c cVar, k kVar) {
        this(i10, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.input.InputModeManager
    /* JADX INFO: renamed from: getInputMode-aOaMEAU */
    public int mo4940getInputModeaOaMEAU() {
        return ((InputMode) this.inputMode$delegate.getValue()).m4937unboximpl();
    }

    @Override // androidx.compose.ui.input.InputModeManager
    /* JADX INFO: renamed from: requestInputMode-iuPiT84 */
    public boolean mo4941requestInputModeiuPiT84(int i10) {
        return ((Boolean) this.onRequestInputModeChange.invoke(InputMode.m4931boximpl(i10))).booleanValue();
    }

    /* JADX INFO: renamed from: setInputMode-iuPiT84, reason: not valid java name */
    public void m4942setInputModeiuPiT84(int i10) {
        this.inputMode$delegate.setValue(InputMode.m4931boximpl(i10));
    }

    private InputModeManagerImpl(int i10, c cVar) {
        this.onRequestInputModeChange = cVar;
        this.inputMode$delegate = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(InputMode.m4931boximpl(i10), null, 2, null);
    }
}
