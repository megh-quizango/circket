package androidx.lifecycle;

import androidx.annotation.RequiresApi;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.room.RoomTrackingLiveData;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import ea.t1;
import ga.w;
import ha.k;
import ha.l1;
import ha.m;
import ja.p;
import java.time.Duration;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class FlowLiveDataConversions {

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {105, FacebookMediationAdapter.ERROR_WRONG_NATIVE_TYPE, 108}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass1 extends k9.j implements s9.e {
        final /* synthetic */ LiveData<T> $this_asFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class C01251 extends k9.j implements s9.e {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01251(LiveData<T> liveData, Observer<T> observer, i9.e<? super C01251> eVar) {
                super(2, eVar);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new C01251(this.$this_asFlow, this.$observer, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((C01251) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                this.$this_asFlow.observeForever(this.$observer);
                return r0.f1833a;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @k9.e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class AnonymousClass2 extends k9.j implements s9.e {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LiveData<T> liveData, Observer<T> observer, i9.e<? super AnonymousClass2> eVar) {
                super(2, eVar);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                return new AnonymousClass2(this.$this_asFlow, this.$observer, eVar);
            }

            @Override // s9.e
            public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
                return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                this.$this_asFlow.removeObserver(this.$observer);
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LiveData<T> liveData, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$this_asFlow = liveData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void invokeSuspend$lambda$0(w wVar, Object obj) {
            ((ga.i) wVar).h(obj);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_asFlow, eVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // s9.e
        public final Object invoke(w wVar, i9.e<? super r0> eVar) {
            return ((AnonymousClass1) create(wVar, eVar)).invokeSuspend(r0.f1833a);
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.lifecycle.Observer, int] */
        @Override // k9.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Observer observer;
            j9.a aVar = j9.a.f2417j;
            ?? r1 = this.label;
            try {
            } catch (Throwable th) {
                la.d dVar = p0.f1961a;
                i9.j jVarPlus = p.f2435a.m.plus(t1.f1965j);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_asFlow, r1, null);
                this.L$0 = th;
                this.label = 3;
                if (f0.j0(jVarPlus, anonymousClass2, this) != aVar) {
                    throw th;
                }
            }
            if (r1 == 0) {
                com.bumptech.glide.d.p0(obj);
                final w wVar = (w) this.L$0;
                observer = new Observer() { // from class: androidx.lifecycle.e
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        FlowLiveDataConversions.AnonymousClass1.invokeSuspend$lambda$0(wVar, obj2);
                    }
                };
                la.d dVar2 = p0.f1961a;
                fa.d dVar3 = p.f2435a.m;
                C01251 c01251 = new C01251(this.$this_asFlow, observer, null);
                this.L$0 = observer;
                this.label = 1;
                if (f0.j0(dVar3, c01251, this) == aVar) {
                    return aVar;
                }
            } else {
                if (r1 != 1) {
                    if (r1 == 2) {
                        com.bumptech.glide.d.p0(obj);
                        throw new d9.i();
                    }
                    if (r1 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th2 = (Throwable) this.L$0;
                    com.bumptech.glide.d.p0(obj);
                    throw th2;
                }
                observer = (Observer) this.L$0;
                com.bumptech.glide.d.p0(obj);
            }
            this.L$0 = observer;
            this.label = 2;
            f0.h(this);
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asLiveData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {MdtaMetadataEntry.TYPE_INDICATOR_UNSIGNED_INT64}, m = "invokeSuspend", v = 1)
    public static final class C06911 extends k9.j implements s9.e {
        final /* synthetic */ ha.j $this_asLiveData;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06911(ha.j jVar, i9.e<? super C06911> eVar) {
            super(2, eVar);
            this.$this_asLiveData = jVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C06911 c06911 = new C06911(this.$this_asLiveData, eVar);
            c06911.L$0 = obj;
            return c06911;
        }

        @Override // s9.e
        public final Object invoke(LiveDataScope<T> liveDataScope, i9.e<? super r0> eVar) {
            return ((C06911) create(liveDataScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                final LiveDataScope liveDataScope = (LiveDataScope) this.L$0;
                ha.j jVar = this.$this_asLiveData;
                k kVar = new k() { // from class: androidx.lifecycle.FlowLiveDataConversions.asLiveData.1.1
                    @Override // ha.k
                    public final Object emit(T t2, i9.e<? super r0> eVar) {
                        Object objEmit = liveDataScope.emit(t2, eVar);
                        return objEmit == j9.a.f2417j ? objEmit : r0.f1833a;
                    }
                };
                this.label = 1;
                if (jVar.collect(kVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            return r0.f1833a;
        }
    }

    public static final <T> ha.j asFlow(LiveData<T> liveData) {
        s.g(liveData, "<this>");
        return m.c(m.d(new AnonymousClass1(liveData, null)), -1);
    }

    public static final <T> LiveData<T> asLiveData(ha.j jVar) {
        s.g(jVar, "<this>");
        return asLiveData$default(jVar, (i9.j) null, 0L, 3, (Object) null);
    }

    public static /* synthetic */ LiveData asLiveData$default(ha.j jVar, i9.j jVar2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            jVar2 = i9.k.f2339j;
        }
        if ((i10 & 2) != 0) {
            j10 = 5000;
        }
        return asLiveData(jVar, jVar2, j10);
    }

    public static final <T> LiveData<T> asLiveData(ha.j jVar, i9.j context) {
        s.g(jVar, "<this>");
        s.g(context, "context");
        return asLiveData$default(jVar, context, 0L, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> LiveData<T> asLiveData(ha.j jVar, i9.j context, long j10) {
        s.g(jVar, "<this>");
        s.g(context, "context");
        RoomTrackingLiveData roomTrackingLiveData = (LiveData<T>) CoroutineLiveDataKt.liveData(context, j10, new C06911(jVar, null));
        if (jVar instanceof l1) {
            if (ArchTaskExecutor.getInstance().isMainThread()) {
                roomTrackingLiveData.setValue(((l1) jVar).getValue());
                return roomTrackingLiveData;
            }
            roomTrackingLiveData.postValue(((l1) jVar).getValue());
        }
        return roomTrackingLiveData;
    }

    public static /* synthetic */ LiveData asLiveData$default(ha.j jVar, Duration duration, i9.j jVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            jVar2 = i9.k.f2339j;
        }
        return asLiveData(jVar, duration, jVar2);
    }

    @RequiresApi(26)
    public static final <T> LiveData<T> asLiveData(ha.j jVar, Duration timeout, i9.j context) {
        s.g(jVar, "<this>");
        s.g(timeout, "timeout");
        s.g(context, "context");
        return asLiveData(jVar, context, Api26Impl.INSTANCE.toMillis(timeout));
    }
}
