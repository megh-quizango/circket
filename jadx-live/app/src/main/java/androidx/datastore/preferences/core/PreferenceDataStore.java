package androidx.datastore.preferences.core;

import androidx.datastore.core.DataStore;
import com.bumptech.glide.d;
import d9.r0;
import j9.a;
import k9.e;
import k9.j;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceDataStore implements DataStore<Preferences> {
    private final DataStore<Preferences> delegate;

    /* JADX INFO: renamed from: androidx.datastore.preferences.core.PreferenceDataStore$updateData$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends j implements s9.e {
        final /* synthetic */ s9.e $transform;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(s9.e eVar, i9.e<? super AnonymousClass2> eVar2) {
            super(2, eVar2);
            this.$transform = eVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$transform, eVar);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // s9.e
        public final Object invoke(Preferences preferences, i9.e<? super Preferences> eVar) {
            return ((AnonymousClass2) create(preferences, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                Preferences preferences = (Preferences) this.L$0;
                s9.e eVar = this.$transform;
                this.label = 1;
                obj = eVar.invoke(preferences, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            Preferences preferences2 = (Preferences) obj;
            s.e(preferences2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((MutablePreferences) preferences2).freeze$datastore_preferences_core_release();
            return preferences2;
        }
    }

    public PreferenceDataStore(DataStore<Preferences> delegate) {
        s.g(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // androidx.datastore.core.DataStore
    public ha.j getData() {
        return this.delegate.getData();
    }

    @Override // androidx.datastore.core.DataStore
    public Object updateData(s9.e eVar, i9.e<? super Preferences> eVar2) {
        return this.delegate.updateData(new AnonymousClass2(eVar, null), eVar2);
    }
}
