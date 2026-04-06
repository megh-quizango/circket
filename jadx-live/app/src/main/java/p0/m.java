package p0;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Resources.Theme f2796j;
    public final Resources k;
    public final n1.n l;
    public final int m;
    public Object n;

    public m(Resources.Theme theme, Resources resources, n1.n nVar, int i10) {
        this.f2796j = theme;
        this.k = resources;
        this.l = nVar;
        this.m = i10;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class a() {
        switch (this.l.f2684j) {
            case 1:
                return AssetFileDescriptor.class;
            case 2:
                return Drawable.class;
            default:
                return InputStream.class;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
        Object obj = this.n;
        if (obj != null) {
            try {
                switch (this.l.f2684j) {
                    case 1:
                        ((AssetFileDescriptor) obj).close();
                        break;
                    case 2:
                        break;
                    default:
                        ((InputStream) obj).close();
                        break;
                }
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final j0.a d() {
        return j0.a.f2360j;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.i iVar, com.bumptech.glide.load.data.d dVar) {
        Object objOpenRawResourceFd;
        try {
            n1.n nVar = this.l;
            Resources.Theme theme = this.f2796j;
            Resources resources = this.k;
            int i10 = this.m;
            switch (nVar.f2684j) {
                case 1:
                    objOpenRawResourceFd = resources.openRawResourceFd(i10);
                    break;
                case 2:
                    Context context = nVar.k;
                    objOpenRawResourceFd = pa.e.B(context, context, i10, theme);
                    break;
                default:
                    objOpenRawResourceFd = resources.openRawResource(i10);
                    break;
            }
            this.n = objOpenRawResourceFd;
            dVar.f(objOpenRawResourceFd);
        } catch (Resources.NotFoundException e) {
            dVar.c(e);
        }
    }
}
