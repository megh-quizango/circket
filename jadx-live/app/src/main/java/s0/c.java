package s0;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public class c implements j0.m {
    public static final j0.i b = j0.i.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");
    public static final j0.i c = new j0.i("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, j0.i.e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m0.b f3143a;

    public c(@NonNull m0.b bVar) {
        this.f3143a = bVar;
    }

    @Override // j0.c
    public final boolean a(Object obj, File file, j0.j jVar) throws Throwable {
        boolean z10;
        Bitmap bitmap = (Bitmap) ((l0.i0) obj).get();
        j0.i iVar = c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) jVar.c(iVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i10 = f1.k.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) jVar.c(b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                m0.b bVar = this.f3143a;
                if (bVar != null) {
                    try {
                        cVar = new com.bumptech.glide.load.data.c(fileOutputStream, bVar);
                    } catch (IOException e) {
                        e = e;
                        cVar = fileOutputStream;
                        if (Log.isLoggable("BitmapEncoder", 3)) {
                            Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                        }
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused) {
                            }
                        }
                        z10 = false;
                    } catch (Throwable th) {
                        th = th;
                        cVar = fileOutputStream;
                        if (cVar != null) {
                            try {
                                cVar.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } else {
                    cVar = fileOutputStream;
                }
                bitmap.compress(compressFormat, iIntValue, cVar);
                cVar.close();
                try {
                    cVar.close();
                } catch (IOException unused3) {
                }
                z10 = true;
            } catch (IOException e10) {
                e = e10;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormat + " of size " + f1.q.c(bitmap) + " in " + f1.k.a(jElapsedRealtimeNanos) + ", options format: " + jVar.c(iVar) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z10;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // j0.m
    public final int b(j0.j jVar) {
        return 2;
    }

    @Deprecated
    public c() {
        this.f3143a = null;
    }
}
