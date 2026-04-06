package m1;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f2592a = new b();
    public static final FieldDescriptor b = FieldDescriptor.of(RemoteConfigConstants.RequestFieldKey.SDK_VERSION);
    public static final FieldDescriptor c = FieldDescriptor.of("model");
    public static final FieldDescriptor d = FieldDescriptor.of("hardware");
    public static final FieldDescriptor e = FieldDescriptor.of("device");
    public static final FieldDescriptor f = FieldDescriptor.of("product");
    public static final FieldDescriptor g = FieldDescriptor.of("osBuild");
    public static final FieldDescriptor h = FieldDescriptor.of("manufacturer");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f2593i = FieldDescriptor.of("fingerprint");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FieldDescriptor f2594j = FieldDescriptor.of("locale");
    public static final FieldDescriptor k = FieldDescriptor.of("country");
    public static final FieldDescriptor l = FieldDescriptor.of("mccMnc");
    public static final FieldDescriptor m = FieldDescriptor.of("applicationBuild");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        a aVar = (a) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, aVar.l());
        objectEncoderContext2.add(c, aVar.i());
        objectEncoderContext2.add(d, aVar.e());
        objectEncoderContext2.add(e, aVar.c());
        objectEncoderContext2.add(f, aVar.k());
        objectEncoderContext2.add(g, aVar.j());
        objectEncoderContext2.add(h, aVar.g());
        objectEncoderContext2.add(f2593i, aVar.d());
        objectEncoderContext2.add(f2594j, aVar.f());
        objectEncoderContext2.add(k, aVar.b());
        objectEncoderContext2.add(l, aVar.h());
        objectEncoderContext2.add(m, aVar.a());
    }
}
