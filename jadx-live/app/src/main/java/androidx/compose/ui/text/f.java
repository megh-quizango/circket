package androidx.compose.ui.text;

import androidx.activity.p;
import androidx.compose.ui.text.font.FontFamilyResolverImpl;
import androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter;
import androidx.compose.ui.text.font.TypefaceRequest;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.datastore.core.CorruptionException;
import androidx.lifecycle.viewmodel.CreationExtrasKt;
import androidx.lifecycle.viewmodel.MutableCreationExtras;
import androidx.savedstate.serialization.SavedStateConfigurationKt;
import androidx.savedstate.serialization.SavedStateConfiguration_androidKt;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import d9.r0;
import ea.y;
import ea.z0;
import i9.h;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipEntry;
import okio.internal.ZipFilesKt;
import ua.i;
import ua.l;
import ua.t;
import va.i0;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements s9.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f442j;

    public /* synthetic */ f(int i10) {
        this.f442j = i10;
    }

    @Override // s9.c
    public final Object invoke(Object obj) {
        int i10 = this.f442j;
        r0 r0Var = r0.f1833a;
        switch (i10) {
            case 0:
                return Savers_androidKt.LineBreakSaver$lambda$3(obj);
            case 1:
                return Savers_androidKt.TextMotionSaver$lambda$5(obj);
            case 2:
                return FontFamilyResolverImpl.preload$lambda$4$lambda$2((TypefaceResult.Immutable) obj);
            case 3:
                return FontFamilyResolverImpl.preload$lambda$4$lambda$3((TypefaceResult.Immutable) obj);
            case 4:
                return FontListFontFamilyTypefaceAdapter.preload$lambda$4$lambda$3((TypefaceRequest) obj);
            case 5:
                return TextFieldValue.Saver$lambda$1(obj);
            case 6:
                return SavedStateConfigurationKt.DEFAULT_SERIALIZERS_MODULE$lambda$1$lambda$0((List) obj);
            case 7:
                return SavedStateConfiguration_androidKt.getDefaultSerializersModuleOnPlatform$lambda$1$lambda$0((List) obj);
            case 8:
                return FirebaseSessionsComponent.MainModule.Companion.sessionConfigsDataStore$lambda$0((CorruptionException) obj);
            case 9:
                h hVar = (h) obj;
                if (hVar instanceof y) {
                    return (y) hVar;
                }
                return null;
            case 10:
                h hVar2 = (h) obj;
                if (hVar2 instanceof z0) {
                    return (z0) hVar2;
                }
                return null;
            case 11:
                return obj;
            case 12:
                return CreationExtrasKt.CreationExtras$lambda$0((MutableCreationExtras) obj);
            case 13:
                return Boolean.valueOf(ResourceFileSystem.toJarRoot$lambda$0((ZipEntry) obj));
            case 14:
                return Boolean.valueOf(ZipFilesKt.openZip$lambda$0((ZipEntry) obj));
            case 15:
                s.g((ra.a) obj, "<this>");
                return r0Var;
            case 16:
                ra.a buildSerialDescriptor = (ra.a) obj;
                s.g(buildSerialDescriptor, "$this$buildSerialDescriptor");
                ra.a.a(buildSerialDescriptor, "JsonPrimitive", new l(new p(12)));
                ra.a.a(buildSerialDescriptor, "JsonNull", new l(new p(13)));
                ra.a.a(buildSerialDescriptor, "JsonLiteral", new l(new p(14)));
                ra.a.a(buildSerialDescriptor, "JsonObject", new l(new p(15)));
                ra.a.a(buildSerialDescriptor, "JsonArray", new l(new p(16)));
                return r0Var;
            default:
                Map.Entry entry = (Map.Entry) obj;
                t.a aVar = t.Companion;
                s.g(entry, "<destruct>");
                String str = (String) entry.getKey();
                i iVar = (i) entry.getValue();
                StringBuilder sb = new StringBuilder();
                i0.a(sb, str);
                sb.append(':');
                sb.append(iVar);
                String string = sb.toString();
                s.f(string, "toString(...)");
                return string;
        }
    }
}
