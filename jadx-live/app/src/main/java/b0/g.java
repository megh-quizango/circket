package b0;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;
import r.b0;
import r.m;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f807a;
    public final e b;

    public g(@Nullable f fVar, @NonNull e eVar) {
        this.f807a = fVar;
        this.b = eVar;
    }

    public final b0 a(Context context, String str, InputStream inputStream, String str2, String str3) {
        b0 b0VarG;
        c cVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        boolean zContains = str2.contains("application/zip");
        f fVar = this.f807a;
        if (zContains || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            e0.e.a();
            c cVar2 = c.ZIP;
            b0VarG = (str3 == null || fVar == null) ? m.g(context, new ZipInputStream(inputStream), null) : m.g(context, new ZipInputStream(new FileInputStream(fVar.d(str, inputStream, cVar2))), str);
            cVar = cVar2;
        } else if (str2.contains("application/gzip") || str2.contains("application/x-gzip") || str.split("\\?")[0].endsWith(".tgs")) {
            e0.e.a();
            cVar = c.GZIP;
            b0VarG = (str3 == null || fVar == null) ? m.d(null, new GZIPInputStream(inputStream)) : m.d(str, new GZIPInputStream(new FileInputStream(fVar.d(str, inputStream, cVar))));
        } else {
            e0.e.a();
            cVar = c.JSON;
            b0VarG = (str3 == null || fVar == null) ? m.d(null, inputStream) : m.d(str, new FileInputStream(fVar.d(str, inputStream, cVar).getAbsolutePath()));
        }
        if (str3 != null && b0VarG.f2998a != null && fVar != null) {
            File file = new File(fVar.c(), f.a(str, cVar, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            e0.e.a();
            if (!zRenameTo) {
                e0.e.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return b0VarG;
    }
}
