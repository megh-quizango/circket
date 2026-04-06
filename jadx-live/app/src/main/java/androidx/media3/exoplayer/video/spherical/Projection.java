package androidx.media3.exoplayer.video.spherical;

import com.bumptech.glide.d;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes3.dex */
final class Projection {
    public static final int DRAW_MODE_TRIANGLES = 0;
    public static final int DRAW_MODE_TRIANGLES_FAN = 2;
    public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
    public static final int POSITION_COORDS_PER_VERTEX = 3;
    public static final int TEXTURE_COORDS_PER_VERTEX = 2;
    public final Mesh leftMesh;
    public final Mesh rightMesh;
    public final boolean singleMesh;
    public final int stereoMode;

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface DrawMode {
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class Mesh {
        private final SubMesh[] subMeshes;

        public Mesh(SubMesh... subMeshArr) {
            this.subMeshes = subMeshArr;
        }

        public SubMesh getSubMesh(int i10) {
            return this.subMeshes[i10];
        }

        public int getSubMeshCount() {
            return this.subMeshes.length;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
    public static final class SubMesh {
        public static final int VIDEO_TEXTURE_ID = 0;
        public final int mode;
        public final float[] textureCoords;
        public final int textureId;
        public final float[] vertices;

        public SubMesh(int i10, float[] fArr, float[] fArr2, int i11) {
            this.textureId = i10;
            d.m(((long) fArr.length) * 2 == ((long) fArr2.length) * 3);
            this.vertices = fArr;
            this.textureCoords = fArr2;
            this.mode = i11;
        }

        public int getVertexCount() {
            return this.vertices.length / 3;
        }
    }

    public Projection(Mesh mesh, int i10) {
        this(mesh, mesh, i10);
    }

    public static Projection createEquirectangular(int i10) {
        return createEquirectangular(50.0f, 36, 72, 180.0f, 360.0f, i10);
    }

    public Projection(Mesh mesh, Mesh mesh2, int i10) {
        this.leftMesh = mesh;
        this.rightMesh = mesh2;
        this.stereoMode = i10;
        this.singleMesh = mesh == mesh2;
    }

    public static Projection createEquirectangular(float f, int i10, int i11, float f8, float f10, int i12) {
        int i13;
        int i14 = i10;
        d.m(f > 0.0f);
        d.m(i14 >= 1);
        d.m(i11 >= 1);
        d.m(f8 > 0.0f && f8 <= 180.0f);
        d.m(f10 > 0.0f && f10 <= 360.0f);
        float radians = (float) Math.toRadians(f8);
        float radians2 = (float) Math.toRadians(f10);
        float f11 = radians / i14;
        float f12 = radians2 / i11;
        int i15 = i11 + 1;
        int i16 = ((i15 * 2) + 2) * i14;
        float[] fArr = new float[i16 * 3];
        float[] fArr2 = new float[i16 * 2];
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < i14) {
            float f13 = radians / 2.0f;
            float f14 = (i17 * f11) - f13;
            int i20 = i17 + 1;
            float f15 = (i20 * f11) - f13;
            int i21 = 0;
            while (i21 < i15) {
                float f16 = radians;
                float f17 = radians2;
                int i22 = 0;
                int i23 = 2;
                while (i22 < i23) {
                    float f18 = f11;
                    float f19 = i21 * f12;
                    float f20 = f12;
                    float f21 = f14;
                    double d = f;
                    double d10 = (f19 + 3.1415927f) - (f17 / 2.0f);
                    double d11 = i22 == 0 ? f14 : f15;
                    fArr[i18] = -((float) (Math.cos(d11) * Math.sin(d10) * d));
                    fArr[i18 + 1] = (float) (Math.sin(d11) * d);
                    int i24 = i18 + 3;
                    fArr[i18 + 2] = (float) (Math.cos(d11) * Math.cos(d10) * d);
                    fArr2[i19] = f19 / f17;
                    int i25 = i19 + 2;
                    fArr2[i19 + 1] = ((i17 + i22) * f18) / f16;
                    if ((i21 == 0 && i22 == 0) || (i21 == i11 && i22 == 1)) {
                        System.arraycopy(fArr, i18, fArr, i24, 3);
                        i18 += 6;
                        i13 = 2;
                        System.arraycopy(fArr2, i19, fArr2, i25, 2);
                        i19 += 4;
                    } else {
                        i13 = 2;
                        i18 = i24;
                        i19 = i25;
                    }
                    i22++;
                    i23 = i13;
                    f11 = f18;
                    f12 = f20;
                    f14 = f21;
                }
                i21++;
                radians2 = f17;
                radians = f16;
                f11 = f11;
            }
            i14 = i10;
            i17 = i20;
        }
        return new Projection(new Mesh(new SubMesh(0, fArr, fArr2, 1)), i12);
    }
}
