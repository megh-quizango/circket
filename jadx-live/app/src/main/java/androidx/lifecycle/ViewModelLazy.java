package androidx.lifecycle;

import androidx.activity.p;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import d9.l;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewModelLazy<VM extends ViewModel> implements l {
    private VM cached;
    private final s9.a extrasProducer;
    private final s9.a factoryProducer;
    private final s9.a storeProducer;
    private final z9.c viewModelClass;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(z9.c viewModelClass, s9.a storeProducer, s9.a factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        s.g(viewModelClass, "viewModelClass");
        s.g(storeProducer, "storeProducer");
        s.g(factoryProducer, "factoryProducer");
    }

    @Override // d9.l
    public boolean isInitialized() {
        return this.cached != null;
    }

    public ViewModelLazy(z9.c viewModelClass, s9.a storeProducer, s9.a factoryProducer, s9.a extrasProducer) {
        s.g(viewModelClass, "viewModelClass");
        s.g(storeProducer, "storeProducer");
        s.g(factoryProducer, "factoryProducer");
        s.g(extrasProducer, "extrasProducer");
        this.viewModelClass = viewModelClass;
        this.storeProducer = storeProducer;
        this.factoryProducer = factoryProducer;
        this.extrasProducer = extrasProducer;
    }

    @Override // d9.l
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) ViewModelProvider.Companion.create((ViewModelStore) this.storeProducer.invoke(), (ViewModelProvider.Factory) this.factoryProducer.invoke(), (CreationExtras) this.extrasProducer.invoke()).get(this.viewModelClass);
        this.cached = vm2;
        return vm2;
    }

    public /* synthetic */ ViewModelLazy(z9.c cVar, s9.a aVar, s9.a aVar2, s9.a aVar3, int i10, k kVar) {
        this(cVar, aVar, aVar2, (i10 & 8) != 0 ? new p(5) : aVar3);
    }
}
