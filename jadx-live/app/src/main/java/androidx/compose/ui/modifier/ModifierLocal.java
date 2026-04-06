package androidx.compose.ui.modifier;

import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;
import s9.a;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public abstract class ModifierLocal<T> {
    public static final int $stable = 0;
    private final a defaultFactory;

    public /* synthetic */ ModifierLocal(a aVar, k kVar) {
        this(aVar);
    }

    public final a getDefaultFactory$ui_release() {
        return this.defaultFactory;
    }

    private ModifierLocal(a aVar) {
        this.defaultFactory = aVar;
    }
}
