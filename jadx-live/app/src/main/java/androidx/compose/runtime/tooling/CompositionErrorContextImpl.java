package androidx.compose.runtime.tooling;

import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.changelist.OperationErrorContext;
import androidx.compose.runtime.d;
import androidx.compose.runtime.internal.StabilityInferred;
import i9.h;
import i9.i;
import i9.j;
import java.util.List;
import kotlin.jvm.internal.k;
import s9.e;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred(parameters = 0)
public final class CompositionErrorContextImpl implements CompositionErrorContext, OperationErrorContext, h {
    private final ComposerImpl composer;
    public static final Key Key = new Key(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Key implements i {
        public /* synthetic */ Key(k kVar) {
            this();
        }

        public String toString() {
            return "CompositionErrorContext";
        }

        private Key() {
        }
    }

    public CompositionErrorContextImpl(ComposerImpl composerImpl) {
        this.composer = composerImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List attachComposeStackTrace$lambda$0(CompositionErrorContextImpl compositionErrorContextImpl, Object obj) {
        return compositionErrorContextImpl.composer.stackTraceForValue$runtime(obj);
    }

    @Override // androidx.compose.runtime.tooling.CompositionErrorContext
    public boolean attachComposeStackTrace(Throwable th, Object obj) {
        return ComposeStackTraceKt.tryAttachComposeStackTrace(th, new d(2, this, obj));
    }

    @Override // androidx.compose.runtime.changelist.OperationErrorContext
    public List<ComposeStackTraceFrame> buildStackTrace(Integer num) {
        return this.composer.parentStackTrace();
    }

    @Override // i9.j
    public <R> R fold(R r10, e eVar) {
        return (R) com.bumptech.glide.d.G(this, r10, eVar);
    }

    @Override // i9.j
    public <E extends h> E get(i iVar) {
        return (E) com.bumptech.glide.d.I(this, iVar);
    }

    @Override // i9.h
    public i getKey() {
        return Key;
    }

    @Override // i9.j
    public j minusKey(i iVar) {
        return com.bumptech.glide.d.c0(this, iVar);
    }

    @Override // i9.j
    public j plus(j jVar) {
        return com.bumptech.glide.d.e0(jVar, this);
    }
}
