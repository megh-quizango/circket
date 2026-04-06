package com.google.firebase.database;

import com.bumptech.glide.d;
import d9.r0;
import ga.w;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
@e(c = "com.google.firebase.database.DatabaseKt$childEvents$1", f = "Database.kt", l = {122}, m = "invokeSuspend")
public final class DatabaseKt$childEvents$1 extends j implements s9.e {
    final /* synthetic */ Query $this_childEvents;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseKt$childEvents$1(Query query, i9.e<? super DatabaseKt$childEvents$1> eVar) {
        super(2, eVar);
        this.$this_childEvents = query;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 invokeSuspend$lambda$0(Query query, ChildEventListener childEventListener) {
        query.removeEventListener(childEventListener);
        return r0.f1833a;
    }

    @Override // k9.a
    public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
        DatabaseKt$childEvents$1 databaseKt$childEvents$1 = new DatabaseKt$childEvents$1(this.$this_childEvents, eVar);
        databaseKt$childEvents$1.L$0 = obj;
        return databaseKt$childEvents$1;
    }

    @Override // s9.e
    public final Object invoke(w wVar, i9.e<? super r0> eVar) {
        return ((DatabaseKt$childEvents$1) create(wVar, eVar)).invokeSuspend(r0.f1833a);
    }

    @Override // k9.a
    public final Object invokeSuspend(Object obj) {
        j9.a aVar = j9.a.f2417j;
        int i10 = this.label;
        if (i10 == 0) {
            d.p0(obj);
            w wVar = (w) this.L$0;
            Query query = this.$this_childEvents;
            ChildEventListener childEventListenerAddChildEventListener = query.addChildEventListener(new DatabaseKt$childEvents$1$listener$1(query, wVar));
            s.f(childEventListenerAddChildEventListener, "addChildEventListener(...)");
            a aVar2 = new a(this.$this_childEvents, childEventListenerAddChildEventListener, 0);
            this.label = 1;
            if (d.f(wVar, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.p0(obj);
        }
        return r0.f1833a;
    }
}
