package androidx.lifecycle.viewmodel;

import androidx.compose.ui.text.f;
import androidx.lifecycle.viewmodel.CreationExtras;
import d9.r0;
import e9.a1;
import kotlin.jvm.internal.s;
import s9.c;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class CreationExtrasKt {
    public static final CreationExtras CreationExtras() {
        return CreationExtras$default(null, null, 3, null);
    }

    public static /* synthetic */ CreationExtras CreationExtras$default(CreationExtras creationExtras, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            creationExtras = CreationExtras.Empty.INSTANCE;
        }
        if ((i10 & 2) != 0) {
            cVar = new f(12);
        }
        return CreationExtras(creationExtras, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 CreationExtras$lambda$0(MutableCreationExtras mutableCreationExtras) {
        s.g(mutableCreationExtras, "<this>");
        return r0.f1833a;
    }

    public static final boolean contains(CreationExtras creationExtras, CreationExtras.Key<?> key) {
        s.g(creationExtras, "<this>");
        s.g(key, "key");
        return creationExtras.getExtras$lifecycle_viewmodel().containsKey(key);
    }

    public static final MutableCreationExtras plus(CreationExtras creationExtras, CreationExtras creationExtras2) {
        s.g(creationExtras, "<this>");
        s.g(creationExtras2, "creationExtras");
        return new MutableCreationExtras(a1.f(creationExtras.getExtras$lifecycle_viewmodel(), creationExtras2.getExtras$lifecycle_viewmodel()));
    }

    public static final void plusAssign(MutableCreationExtras mutableCreationExtras, CreationExtras creationExtras) {
        s.g(mutableCreationExtras, "<this>");
        s.g(creationExtras, "creationExtras");
        mutableCreationExtras.getExtras$lifecycle_viewmodel().putAll(creationExtras.getExtras$lifecycle_viewmodel());
    }

    public static final CreationExtras CreationExtras(CreationExtras initialExtras) {
        s.g(initialExtras, "initialExtras");
        return CreationExtras$default(initialExtras, null, 2, null);
    }

    public static final CreationExtras CreationExtras(CreationExtras initialExtras, c builderAction) {
        s.g(initialExtras, "initialExtras");
        s.g(builderAction, "builderAction");
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(initialExtras);
        builderAction.invoke(mutableCreationExtras);
        return mutableCreationExtras;
    }
}
