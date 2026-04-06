package okhttp3.internal;

import kotlin.jvm.internal.s;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes5.dex */
public final class UnreadableResponseBodyKt {
    public static final Response stripBody(Response response) {
        s.g(response, "<this>");
        return response.newBuilder().body(new UnreadableResponseBody(response.body().contentType(), response.body().contentLength())).build();
    }
}
