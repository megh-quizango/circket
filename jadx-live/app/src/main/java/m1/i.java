package m1;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f2606a = new i();
    public static final FieldDescriptor b = FieldDescriptor.of("eventTimeMs");
    public static final FieldDescriptor c = FieldDescriptor.of("eventCode");
    public static final FieldDescriptor d = FieldDescriptor.of("complianceData");
    public static final FieldDescriptor e = FieldDescriptor.of("eventUptimeMs");
    public static final FieldDescriptor f = FieldDescriptor.of("sourceExtension");
    public static final FieldDescriptor g = FieldDescriptor.of("sourceExtensionJsonProto3");
    public static final FieldDescriptor h = FieldDescriptor.of("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f2607i = FieldDescriptor.of("networkConnectionInfo");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FieldDescriptor f2608j = FieldDescriptor.of("experimentIds");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        o0 o0Var = (o0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, o0Var.c());
        objectEncoderContext2.add(c, o0Var.b());
        objectEncoderContext2.add(d, o0Var.a());
        objectEncoderContext2.add(e, o0Var.d());
        objectEncoderContext2.add(f, o0Var.g());
        objectEncoderContext2.add(g, o0Var.h());
        objectEncoderContext2.add(h, o0Var.i());
        objectEncoderContext2.add(f2607i, o0Var.f());
        objectEncoderContext2.add(f2608j, o0Var.e());
    }
}
