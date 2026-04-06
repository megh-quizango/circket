package androidx.datastore.core;

import com.bumptech.glide.d;
import d9.r0;
import k9.e;
import k9.j;
import s9.f;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class StorageConnectionKt {

    /* JADX INFO: renamed from: androidx.datastore.core.StorageConnectionKt$readData$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements f {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(i9.e<? super AnonymousClass2> eVar) {
            super(3, eVar);
        }

        public final Object invoke(ReadScope<T> readScope, boolean z10, i9.e<? super T> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(eVar);
            anonymousClass2.L$0 = readScope;
            return anonymousClass2.invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
                return obj;
            }
            d.p0(obj);
            ReadScope readScope = (ReadScope) this.L$0;
            this.label = 1;
            Object data = readScope.readData(this);
            return data == aVar ? aVar : data;
        }

        @Override // s9.f
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke((ReadScope) obj, ((Boolean) obj2).booleanValue(), (i9.e) obj3);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.StorageConnectionKt$writeData$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.datastore.core.StorageConnectionKt$writeData$2", f = "StorageConnection.kt", l = {77}, m = "invokeSuspend")
    public static final class C06772 extends j implements s9.e {
        final /* synthetic */ T $value;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06772(T t2, i9.e<? super C06772> eVar) {
            super(2, eVar);
            this.$value = t2;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            C06772 c06772 = new C06772(this.$value, eVar);
            c06772.L$0 = obj;
            return c06772;
        }

        @Override // s9.e
        public final Object invoke(WriteScope<T> writeScope, i9.e<? super r0> eVar) {
            return ((C06772) create(writeScope, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                WriteScope writeScope = (WriteScope) this.L$0;
                T t2 = this.$value;
                this.label = 1;
                if (writeScope.writeData(t2, this) == aVar) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> Object readData(StorageConnection<T> storageConnection, i9.e<? super T> eVar) {
        return storageConnection.readScope(new AnonymousClass2(null), eVar);
    }

    public static final <T> Object writeData(StorageConnection<T> storageConnection, T t2, i9.e<? super r0> eVar) {
        Object objWriteScope = storageConnection.writeScope(new C06772(t2, null), eVar);
        return objWriteScope == j9.a.f2417j ? objWriteScope : r0.f1833a;
    }
}
