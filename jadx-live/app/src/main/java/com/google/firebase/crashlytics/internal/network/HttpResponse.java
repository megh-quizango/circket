package com.google.firebase.crashlytics.internal.network;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public class HttpResponse {
    private final String body;
    private final int code;

    public HttpResponse(int i10, String str) {
        this.code = i10;
        this.body = str;
    }

    public String body() {
        return this.body;
    }

    public int code() {
        return this.code;
    }
}
