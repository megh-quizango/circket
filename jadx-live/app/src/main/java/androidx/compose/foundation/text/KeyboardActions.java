package androidx.compose.foundation.text;

import androidx.compose.runtime.Stable;
import kotlin.jvm.internal.k;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@Stable
public final class KeyboardActions {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private static final KeyboardActions Default = new KeyboardActions(null, null, null, null, null, null, 63, null);
    private final c onDone;
    private final c onGo;
    private final c onNext;
    private final c onPrevious;
    private final c onSearch;
    private final c onSend;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Companion {
        public /* synthetic */ Companion(k kVar) {
            this();
        }

        @Stable
        public static /* synthetic */ void getDefault$annotations() {
        }

        public final KeyboardActions getDefault() {
            return KeyboardActions.Default;
        }

        private Companion() {
        }
    }

    public KeyboardActions() {
        this(null, null, null, null, null, null, 63, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyboardActions)) {
            return false;
        }
        KeyboardActions keyboardActions = (KeyboardActions) obj;
        return this.onDone == keyboardActions.onDone && this.onGo == keyboardActions.onGo && this.onNext == keyboardActions.onNext && this.onPrevious == keyboardActions.onPrevious && this.onSearch == keyboardActions.onSearch && this.onSend == keyboardActions.onSend;
    }

    public final c getOnDone() {
        return this.onDone;
    }

    public final c getOnGo() {
        return this.onGo;
    }

    public final c getOnNext() {
        return this.onNext;
    }

    public final c getOnPrevious() {
        return this.onPrevious;
    }

    public final c getOnSearch() {
        return this.onSearch;
    }

    public final c getOnSend() {
        return this.onSend;
    }

    public int hashCode() {
        c cVar = this.onDone;
        int iHashCode = (cVar != null ? cVar.hashCode() : 0) * 31;
        c cVar2 = this.onGo;
        int iHashCode2 = (iHashCode + (cVar2 != null ? cVar2.hashCode() : 0)) * 31;
        c cVar3 = this.onNext;
        int iHashCode3 = (iHashCode2 + (cVar3 != null ? cVar3.hashCode() : 0)) * 31;
        c cVar4 = this.onPrevious;
        int iHashCode4 = (iHashCode3 + (cVar4 != null ? cVar4.hashCode() : 0)) * 31;
        c cVar5 = this.onSearch;
        int iHashCode5 = (iHashCode4 + (cVar5 != null ? cVar5.hashCode() : 0)) * 31;
        c cVar6 = this.onSend;
        return iHashCode5 + (cVar6 != null ? cVar6.hashCode() : 0);
    }

    public KeyboardActions(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, c cVar6) {
        this.onDone = cVar;
        this.onGo = cVar2;
        this.onNext = cVar3;
        this.onPrevious = cVar4;
        this.onSearch = cVar5;
        this.onSend = cVar6;
    }

    public /* synthetic */ KeyboardActions(c cVar, c cVar2, c cVar3, c cVar4, c cVar5, c cVar6, int i10, k kVar) {
        this((i10 & 1) != 0 ? null : cVar, (i10 & 2) != 0 ? null : cVar2, (i10 & 4) != 0 ? null : cVar3, (i10 & 8) != 0 ? null : cVar4, (i10 & 16) != 0 ? null : cVar5, (i10 & 32) != 0 ? null : cVar6);
    }
}
