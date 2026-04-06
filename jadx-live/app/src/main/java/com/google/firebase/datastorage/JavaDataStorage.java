package com.google.firebase.datastorage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import androidx.datastore.preferences.PreferenceDataStoreDelegateKt;
import androidx.datastore.preferences.SharedPreferencesMigrationKt;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesFactory;
import androidx.datastore.preferences.core.PreferencesKt;
import com.bumptech.glide.d;
import d9.r0;
import e9.q0;
import ea.c0;
import ha.m;
import i9.k;
import java.util.List;
import java.util.Map;
import k9.e;
import k9.j;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.s;
import s9.c;
import z9.q;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class JavaDataStorage {
    static final /* synthetic */ q[] $$delegatedProperties;
    private final Context context;
    private final DataStore<Preferences> dataStore;
    private final v9.a dataStore$delegate;
    private final ThreadLocal<Boolean> editLock;
    private final String name;

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$contains$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "com.google.firebase.datastorage.JavaDataStorage$contains$1", f = "JavaDataStorage.kt", l = {124}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends j implements s9.e {
        final /* synthetic */ Preferences.Key<T> $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Preferences.Key<T> key, i9.e<? super AnonymousClass1> eVar) {
            super(2, eVar);
            this.$key = key;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return JavaDataStorage.this.new AnonymousClass1(this.$key, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Boolean> eVar) {
            return ((AnonymousClass1) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                ha.j data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = m.k(data, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            Preferences preferences = (Preferences) obj;
            return Boolean.valueOf(preferences != null ? preferences.contains(this.$key) : false);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1", f = "JavaDataStorage.kt", l = {220}, m = "invokeSuspend")
    public static final class C26131 extends j implements s9.e {
        final /* synthetic */ c $transform;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$editSync$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "com.google.firebase.datastorage.JavaDataStorage$editSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
        public static final class C01451 extends j implements s9.e {
            final /* synthetic */ c $transform;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01451(c cVar, i9.e<? super C01451> eVar) {
                super(2, eVar);
                this.$transform = cVar;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                C01451 c01451 = new C01451(this.$transform, eVar);
                c01451.L$0 = obj;
                return c01451;
            }

            @Override // s9.e
            public final Object invoke(MutablePreferences mutablePreferences, i9.e<? super r0> eVar) {
                return ((C01451) create(mutablePreferences, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
                this.$transform.invoke((MutablePreferences) this.L$0);
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26131(c cVar, i9.e<? super C26131> eVar) {
            super(2, eVar);
            this.$transform = cVar;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return JavaDataStorage.this.new C26131(this.$transform, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Preferences> eVar) {
            return ((C26131) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    d.p0(obj);
                    Object obj2 = JavaDataStorage.this.editLock.get();
                    Boolean bool = Boolean.TRUE;
                    if (s.b(obj2, bool)) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    JavaDataStorage.this.editLock.set(bool);
                    DataStore dataStore = JavaDataStorage.this.dataStore;
                    C01451 c01451 = new C01451(this.$transform, null);
                    this.label = 1;
                    obj = PreferencesKt.edit(dataStore, c01451, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    d.p0(obj);
                }
                return (Preferences) obj;
            } finally {
                JavaDataStorage.this.editLock.set(Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$getAllSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "com.google.firebase.datastorage.JavaDataStorage$getAllSync$1", f = "JavaDataStorage.kt", l = {170}, m = "invokeSuspend")
    public static final class C26141 extends j implements s9.e {
        int label;

        public C26141(i9.e<? super C26141> eVar) {
            super(2, eVar);
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return JavaDataStorage.this.new C26141(eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Map<Preferences.Key<?>, ? extends Object>> eVar) {
            return ((C26141) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            Map<Preferences.Key<?>, Object> mapAsMap;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                ha.j data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = m.k(data, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            Preferences preferences = (Preferences) obj;
            return (preferences == null || (mapAsMap = preferences.asMap()) == null) ? q0.f1917j : mapAsMap;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$getSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "com.google.firebase.datastorage.JavaDataStorage$getSync$1", f = "JavaDataStorage.kt", l = {104}, m = "invokeSuspend")
    public static final class C26151 extends j implements s9.e {
        final /* synthetic */ T $defaultValue;
        final /* synthetic */ Preferences.Key<T> $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26151(Preferences.Key<T> key, T t2, i9.e<? super C26151> eVar) {
            super(2, eVar);
            this.$key = key;
            this.$defaultValue = t2;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return JavaDataStorage.this.new C26151(this.$key, this.$defaultValue, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super T> eVar) {
            return ((C26151) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
        }

        @Override // k9.a
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            j9.a aVar = j9.a.f2417j;
            int i10 = this.label;
            if (i10 == 0) {
                d.p0(obj);
                ha.j data = JavaDataStorage.this.dataStore.getData();
                this.label = 1;
                obj = m.k(data, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
            }
            Preferences preferences = (Preferences) obj;
            return (preferences == null || (obj2 = preferences.get(this.$key)) == null) ? this.$defaultValue : obj2;
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @e(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1", f = "JavaDataStorage.kt", l = {145}, m = "invokeSuspend")
    public static final class C26161 extends j implements s9.e {
        final /* synthetic */ Preferences.Key<T> $key;
        final /* synthetic */ T $value;
        int label;

        /* JADX INFO: renamed from: com.google.firebase.datastorage.JavaDataStorage$putSync$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
        @e(c = "com.google.firebase.datastorage.JavaDataStorage$putSync$1$1", f = "JavaDataStorage.kt", l = {}, m = "invokeSuspend")
        public static final class C01461 extends j implements s9.e {
            final /* synthetic */ Preferences.Key<T> $key;
            final /* synthetic */ T $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01461(Preferences.Key<T> key, T t2, i9.e<? super C01461> eVar) {
                super(2, eVar);
                this.$key = key;
                this.$value = t2;
            }

            @Override // k9.a
            public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
                C01461 c01461 = new C01461(this.$key, this.$value, eVar);
                c01461.L$0 = obj;
                return c01461;
            }

            @Override // s9.e
            public final Object invoke(MutablePreferences mutablePreferences, i9.e<? super r0> eVar) {
                return ((C01461) create(mutablePreferences, eVar)).invokeSuspend(r0.f1833a);
            }

            @Override // k9.a
            public final Object invokeSuspend(Object obj) {
                j9.a aVar = j9.a.f2417j;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d.p0(obj);
                ((MutablePreferences) this.L$0).set(this.$key, this.$value);
                return r0.f1833a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26161(Preferences.Key<T> key, T t2, i9.e<? super C26161> eVar) {
            super(2, eVar);
            this.$key = key;
            this.$value = t2;
        }

        @Override // k9.a
        public final i9.e<r0> create(Object obj, i9.e<?> eVar) {
            return JavaDataStorage.this.new C26161(this.$key, this.$value, eVar);
        }

        @Override // s9.e
        public final Object invoke(c0 c0Var, i9.e<? super Preferences> eVar) {
            return ((C26161) create(c0Var, eVar)).invokeSuspend(r0.f1833a);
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
            DataStore dataStore = JavaDataStorage.this.dataStore;
            C01461 c01461 = new C01461(this.$key, this.$value, null);
            this.label = 1;
            Object objEdit = PreferencesKt.edit(dataStore, c01461, this);
            return objEdit == aVar ? aVar : objEdit;
        }
    }

    static {
        f0 f0Var = new f0(JavaDataStorage.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0);
        m0.f2481a.getClass();
        $$delegatedProperties = new q[]{f0Var};
    }

    public JavaDataStorage(Context context, String name) {
        s.g(context, "context");
        s.g(name, "name");
        this.context = context;
        this.name = name;
        this.editLock = new ThreadLocal<>();
        final int i10 = 0;
        final int i11 = 1;
        this.dataStore$delegate = PreferenceDataStoreDelegateKt.preferencesDataStore$default(name, new ReplaceFileCorruptionHandler(new c(this) { // from class: com.google.firebase.datastorage.a
            public final /* synthetic */ JavaDataStorage k;

            {
                this.k = this;
            }

            @Override // s9.c
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        return JavaDataStorage.dataStore_delegate$lambda$0(this.k, (CorruptionException) obj);
                    default:
                        return JavaDataStorage.dataStore_delegate$lambda$1(this.k, (Context) obj);
                }
            }
        }), new c(this) { // from class: com.google.firebase.datastorage.a
            public final /* synthetic */ JavaDataStorage k;

            {
                this.k = this;
            }

            @Override // s9.c
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return JavaDataStorage.dataStore_delegate$lambda$0(this.k, (CorruptionException) obj);
                    default:
                        return JavaDataStorage.dataStore_delegate$lambda$1(this.k, (Context) obj);
                }
            }
        }, null, 8, null);
        this.dataStore = getDataStore(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Preferences dataStore_delegate$lambda$0(JavaDataStorage javaDataStorage, CorruptionException ex) {
        s.g(ex, "ex");
        Log.w(m0.a(JavaDataStorage.class).c(), "CorruptionException in " + javaDataStorage.name + " DataStore running in process " + Process.myPid(), ex);
        return PreferencesFactory.createEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List dataStore_delegate$lambda$1(JavaDataStorage javaDataStorage, Context it) {
        s.g(it, "it");
        return e9.c0.c(SharedPreferencesMigrationKt.SharedPreferencesMigration$default(it, javaDataStorage.name, null, 4, null));
    }

    private final DataStore<Preferences> getDataStore(Context context) {
        return (DataStore) this.dataStore$delegate.getValue(context, $$delegatedProperties[0]);
    }

    public final <T> boolean contains(Preferences.Key<T> key) {
        s.g(key, "key");
        return ((Boolean) ea.f0.U(k.f2339j, new AnonymousClass1(key, null))).booleanValue();
    }

    public final Preferences editSync(c transform) {
        s.g(transform, "transform");
        return (Preferences) ea.f0.U(k.f2339j, new C26131(transform, null));
    }

    public final Map<Preferences.Key<?>, Object> getAllSync() {
        return (Map) ea.f0.U(k.f2339j, new C26141(null));
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getName() {
        return this.name;
    }

    public final <T> T getSync(Preferences.Key<T> key, T t2) {
        s.g(key, "key");
        return (T) ea.f0.U(k.f2339j, new C26151(key, t2, null));
    }

    public final <T> Preferences putSync(Preferences.Key<T> key, T t2) {
        s.g(key, "key");
        return (Preferences) ea.f0.U(k.f2339j, new C26161(key, t2, null));
    }
}
