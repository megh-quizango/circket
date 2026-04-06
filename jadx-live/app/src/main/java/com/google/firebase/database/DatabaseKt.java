package com.google.firebase.database;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import ha.j;
import ha.m;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class DatabaseKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseKt$getValue$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass1<T> extends GenericTypeIndicator<T> {
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.google.firebase.database.DatabaseKt$getValue$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class AnonymousClass2<T> extends GenericTypeIndicator<T> {
    }

    public static final FirebaseDatabase database(Firebase firebase, String url) {
        s.g(firebase, "<this>");
        s.g(url, "url");
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance(url);
        s.f(firebaseDatabase, "getInstance(...)");
        return firebaseDatabase;
    }

    public static final j getChildEvents(Query query) {
        s.g(query, "<this>");
        return m.d(new DatabaseKt$childEvents$1(query, null));
    }

    public static final FirebaseDatabase getDatabase(Firebase firebase) {
        s.g(firebase, "<this>");
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance();
        s.f(firebaseDatabase, "getInstance(...)");
        return firebaseDatabase;
    }

    public static final j getSnapshots(Query query) {
        s.g(query, "<this>");
        return m.d(new DatabaseKt$snapshots$1(query, null));
    }

    public static final <T> T getValue(DataSnapshot dataSnapshot) {
        s.g(dataSnapshot, "<this>");
        s.n();
        throw null;
    }

    public static final <T> j values(Query query) {
        s.g(query, "<this>");
        getSnapshots(query);
        s.n();
        throw null;
    }

    public static final FirebaseDatabase database(Firebase firebase, FirebaseApp app) {
        s.g(firebase, "<this>");
        s.g(app, "app");
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance(app);
        s.f(firebaseDatabase, "getInstance(...)");
        return firebaseDatabase;
    }

    public static final <T> T getValue(MutableData mutableData) {
        s.g(mutableData, "<this>");
        s.n();
        throw null;
    }

    public static final FirebaseDatabase database(Firebase firebase, FirebaseApp app, String url) {
        s.g(firebase, "<this>");
        s.g(app, "app");
        s.g(url, "url");
        FirebaseDatabase firebaseDatabase = FirebaseDatabase.getInstance(app, url);
        s.f(firebaseDatabase, "getInstance(...)");
        return firebaseDatabase;
    }
}
