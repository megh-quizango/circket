package n1;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2665a = new a();
    public static final FieldDescriptor b = com.google.android.gms.ads.internal.client.a.g(1, FieldDescriptor.builder("window"));
    public static final FieldDescriptor c = com.google.android.gms.ads.internal.client.a.g(2, FieldDescriptor.builder("logSourceMetrics"));
    public static final FieldDescriptor d = com.google.android.gms.ads.internal.client.a.g(3, FieldDescriptor.builder("globalMetrics"));
    public static final FieldDescriptor e = com.google.android.gms.ads.internal.client.a.g(4, FieldDescriptor.builder("appNamespace"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        q1.b bVar = (q1.b) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, bVar.f2916a);
        objectEncoderContext2.add(c, bVar.b);
        objectEncoderContext2.add(d, bVar.c);
        objectEncoderContext2.add(e, bVar.d);
    }
}
