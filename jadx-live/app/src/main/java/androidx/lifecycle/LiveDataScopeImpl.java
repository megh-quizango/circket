package androidx.lifecycle;

import android.annotation.SuppressLint;
import d9.r0;
import ea.c0;
import ea.f0;
import ea.p0;
import ja.p;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class LiveDataScopeImpl<T> implements LiveDataScope<T> {
    private final i9.j coroutineContext;
    private CoroutineLiveData<T> target;

    /* JADX INFO: renamed from: androidx.lifecycle.LiveDataScopeImpl$emit$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", l = {100}, m = "invokeSuspend", v = 1)
    public static final class AnonymousClass2 extends k9.j implements s9.e {
        final /* synthetic */ T $value;
        int label;
        final /* synthetic */ LiveDataScopeImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(LiveDataScopeImpl<T> liveDataScopeImpl, T t2, i9.e<? super AnonymousClass2> eVar) {
            super(2, eVar);
            this.this$0 = liveDataScopeImpl;
            this.$value = t2;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new AnonymousClass2(this.this$0, this.$value, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super r0> eVar) {
            return ((AnonymousClass2) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                com.bumptech.glide.d.p0(obj);
                CoroutineLiveData<T> target$lifecycle_livedata = this.this$0.getTarget$lifecycle_livedata();
                this.label = 1;
                if (target$lifecycle_livedata.clearSource$lifecycle_livedata(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
            }
            this.this$0.getTarget$lifecycle_livedata().setValue(this.$value);
            return r0.f1833a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.LiveDataScopeImpl$emitSource$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @k9.e(c = "androidx.lifecycle.LiveDataScopeImpl$emitSource$2", f = "CoroutineLiveData.kt", l = {94}, m = "invokeSuspend", v = 1)
    public static final class C06942 extends k9.j implements s9.e {
        final /* synthetic */ LiveData<T> $source;
        int label;
        final /* synthetic */ LiveDataScopeImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06942(LiveDataScopeImpl<T> liveDataScopeImpl, LiveData<T> liveData, i9.e<? super C06942> eVar) {
            super(2, eVar);
            this.this$0 = liveDataScopeImpl;
            this.$source = liveData;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return new C06942(this.this$0, this.$source, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super ea.r0> eVar) {
            return ((C06942) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                com.bumptech.glide.d.p0(obj);
                return obj;
            }
            com.bumptech.glide.d.p0(obj);
            CoroutineLiveData<T> target$lifecycle_livedata = this.this$0.getTarget$lifecycle_livedata();
            LiveData<T> liveData = this.$source;
            this.label = 1;
            Object objEmitSource$lifecycle_livedata = target$lifecycle_livedata.emitSource$lifecycle_livedata(liveData, this);
            return objEmitSource$lifecycle_livedata == aVar ? aVar : objEmitSource$lifecycle_livedata;
        }
    }

    public LiveDataScopeImpl(CoroutineLiveData<T> target, i9.j context) {
        s.g(target, "target");
        s.g(context, "context");
        this.target = target;
        la.d dVar = p0.f1961a;
        this.coroutineContext = context.plus(p.f2435a.m);
    }

    @Override // androidx.lifecycle.LiveDataScope
    @SuppressLint({"NullSafeMutableLiveData"})
    public Object emit(T t2, i9.e<? super r0> eVar) {
        Object objJ0 = f0.j0(this.coroutineContext, new AnonymousClass2(this, t2, null), eVar);
        return objJ0 == j9.a.f2417j ? objJ0 : r0.f1833a;
    }

    @Override // androidx.lifecycle.LiveDataScope
    public Object emitSource(LiveData<T> liveData, i9.e<? super ea.r0> eVar) {
        return f0.j0(this.coroutineContext, new C06942(this, liveData, null), eVar);
    }

    @Override // androidx.lifecycle.LiveDataScope
    public T getLatestValue() {
        return this.target.getValue();
    }

    public final CoroutineLiveData<T> getTarget$lifecycle_livedata() {
        return this.target;
    }

    public final void setTarget$lifecycle_livedata(CoroutineLiveData<T> coroutineLiveData) {
        s.g(coroutineLiveData, "<set-?>");
        this.target = coroutineLiveData;
    }
}
