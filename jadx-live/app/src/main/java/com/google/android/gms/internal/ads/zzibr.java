package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzibl;
import com.google.android.gms.internal.ads.zzibr;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzibr<MessageType extends zzibr<MessageType, BuilderType>, BuilderType extends zzibl<MessageType, BuilderType>> extends zzhzw<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, zzibr<?, ?>> zzd = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzc = -1;
    protected zzieg zzt = zzieg.zza();

    public static Method zzbA(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            String name = cls.getName();
            int length = name.length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 43 + 2);
            androidx.compose.ui.graphics.vector.a.A(sb, "Generated message class \"", name, "\" missing method \"", str);
            sb.append("\".");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public static Object zzbB(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static zzibz zzbC() {
        return zzibs.zzd();
    }

    public static zzibz zzbD(zzibz zzibzVar) {
        int size = zzibzVar.size();
        return zzibzVar.zzh(size + size);
    }

    public static zzicc zzbE() {
        return zzicq.zzg();
    }

    public static zzicc zzbF(zzicc zziccVar) {
        int size = zziccVar.size();
        return zziccVar.zzh(size + size);
    }

    public static zziby zzbG() {
        return zzibi.zzd();
    }

    public static zziby zzbH(zziby zzibyVar) {
        int size = zzibyVar.size();
        return zzibyVar.zzh(size + size);
    }

    public static zzibu zzbI() {
        return zziay.zzd();
    }

    public static zzibu zzbJ(zzibu zzibuVar) {
        int size = zzibuVar.size();
        return zzibuVar.zzh(size + size);
    }

    public static zzibt zzbK() {
        return zziad.zzd();
    }

    public static zzibt zzbL(zzibt zzibtVar) {
        int size = zzibtVar.size();
        return zzibtVar.zzh(size + size);
    }

    public static <E> zzicd<E> zzbM() {
        return zzidn.zzd();
    }

    public static <E> zzicd<E> zzbN(zzicd<E> zzicdVar) {
        int size = zzicdVar.size();
        return zzicdVar.zzh(size + size);
    }

    public static <T extends zzibr<T, ?>> T zzbO(T t2, zziaq zziaqVar, zzibb zzibbVar) throws zzicg {
        T t10 = (T) t2.zzbg();
        try {
            zzidu zziduVarZzb = zzidm.zza().zzb(t10.getClass());
            zziduVarZzb.zzg(t10, zziar.zza(zziaqVar), zzibbVar);
            zziduVarZzb.zzk(t10);
            return t10;
        } catch (zzicg e) {
            if (e.zzb()) {
                throw new zzicg(e);
            }
            throw e;
        } catch (zziee e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzicg) {
                throw ((zzicg) e11.getCause());
            }
            throw new zzicg(e11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof zzicg) {
                throw ((zzicg) e12.getCause());
            }
            throw e12;
        }
    }

    public static <T extends zzibr<T, ?>> T zzbP(T t2, zziaq zziaqVar) throws zzicg {
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        return (T) zzbO(t2, zziaqVar, zzibb.zza);
    }

    public static <T extends zzibr<T, ?>> T zzbQ(T t2, ByteBuffer byteBuffer, zzibb zzibbVar) throws zzicg {
        zziaq zziaqVarZzG;
        if (byteBuffer.hasArray()) {
            zziaqVarZzG = zziaq.zzG(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            zziaqVarZzG = zziaq.zzG(bArr, 0, iRemaining, true);
        }
        T t10 = (T) zzbZ(t2, zziaqVarZzG, zzibbVar);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbR(T t2, ByteBuffer byteBuffer) throws zzicg {
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        return (T) zzbQ(t2, byteBuffer, zzibb.zza);
    }

    public static <T extends zzibr<T, ?>> T zzbS(T t2, zzian zzianVar) throws zzicg {
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        T t10 = (T) zzbT(t2, zzianVar, zzibb.zza);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbT(T t2, zzian zzianVar, zzibb zzibbVar) throws zzicg {
        T t10 = (T) zzj(t2, zzianVar, zzibbVar);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbU(T t2, byte[] bArr) throws zzicg {
        int length = bArr.length;
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        T t10 = (T) zzh(t2, bArr, 0, length, zzibb.zza);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbV(T t2, byte[] bArr, zzibb zzibbVar) throws zzicg {
        T t10 = (T) zzh(t2, bArr, 0, bArr.length, zzibbVar);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbW(T t2, InputStream inputStream) throws zzicg {
        zziaq zziaqVarZzF = zziaq.zzF(inputStream, 4096);
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        T t10 = (T) zzbO(t2, zziaqVarZzF, zzibb.zza);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbX(T t2, InputStream inputStream, zzibb zzibbVar) throws zzicg {
        T t10 = (T) zzbO(t2, zziaq.zzF(inputStream, 4096), zzibbVar);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzbY(T t2, zziaq zziaqVar) throws zzicg {
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        return (T) zzbZ(t2, zziaqVar, zzibb.zza);
    }

    public static <T extends zzibr<T, ?>> T zzbZ(T t2, zziaq zziaqVar, zzibb zzibbVar) throws zzicg {
        T t10 = (T) zzbO(t2, zziaqVar, zzibbVar);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr> T zzbt(Class<T> cls) {
        zzibr<?, ?> zzibrVar = zzd.get(cls);
        if (zzibrVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzibrVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzibrVar != null) {
            return zzibrVar;
        }
        zzibr<?, ?> zzibrVarZzbw = ((zzibr) zziem.zzc(cls)).zzbw();
        if (zzibrVarZzbw == null) {
            throw new IllegalStateException();
        }
        zzd.put(cls, zzibrVarZzbw);
        return zzibrVarZzbw;
    }

    public static <T extends zzibr> void zzbu(Class<T> cls, T t2) {
        t2.zzaY();
        zzd.put(cls, t2);
    }

    public static Object zzbv(zzidc zzidcVar, String str, Object[] objArr) {
        return new zzido(zzidcVar, str, objArr);
    }

    public static <ContainingType extends zzidc, Type> zzibp<ContainingType, Type> zzby(ContainingType containingtype, Type type, zzidc zzidcVar, zzibw zzibwVar, int i10, zzies zziesVar, Class cls) {
        return new zzibp<>(containingtype, type, zzidcVar, new zzibo(zzibwVar, i10, zziesVar, false, false), cls);
    }

    public static <ContainingType extends zzidc, Type> zzibp<ContainingType, Type> zzbz(ContainingType containingtype, zzidc zzidcVar, zzibw zzibwVar, int i10, zzies zziesVar, boolean z10, Class cls) {
        return new zzibp<>(containingtype, zzidn.zzd(), zzidcVar, new zzibo(zzibwVar, i10, zziesVar, true, z10), cls);
    }

    private void zzc() {
        if (this.zzt == zzieg.zza()) {
            this.zzt = zzieg.zzb();
        }
    }

    public static <T extends zzibr<T, ?>> T zzca(T t2, InputStream inputStream) throws zzicg {
        int i10 = zzibb.zzb;
        int i11 = zziaa.zza;
        T t10 = (T) zzk(t2, inputStream, zzibb.zza);
        zzi(t10);
        return t10;
    }

    public static <T extends zzibr<T, ?>> T zzcb(T t2, InputStream inputStream, zzibb zzibbVar) throws zzicg {
        T t10 = (T) zzk(t2, inputStream, zzibbVar);
        zzi(t10);
        return t10;
    }

    private int zzd(zzidu<?> zziduVar) {
        if (zziduVar != null) {
            return zziduVar.zze(this);
        }
        return zzidm.zza().zzb(getClass()).zze(this);
    }

    private static <MessageType extends zzibn<MessageType, BuilderType>, BuilderType, T> zzibp<MessageType, T> zze(zziaz<MessageType, T> zziazVar) {
        return (zzibp) zziazVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzibr<T, ?>> boolean zzg(T t2, boolean z10) {
        byte bByteValue = ((Byte) t2.zzdc(zzibq.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzidm.zza().zzb(t2.getClass()).zzl(t2);
        if (z10) {
            t2.zzdc(zzibq.SET_MEMOIZED_IS_INITIALIZED, true != zZzl ? null : t2, null);
        }
        return zZzl;
    }

    private static <T extends zzibr<T, ?>> T zzh(T t2, byte[] bArr, int i10, int i11, zzibb zzibbVar) throws zzicg {
        if (i11 == 0) {
            return t2;
        }
        T t10 = (T) t2.zzbg();
        try {
            zzidu zziduVarZzb = zzidm.zza().zzb(t10.getClass());
            zziduVarZzb.zzj(t10, bArr, i10, i10 + i11, new zziab(zzibbVar));
            zziduVarZzb.zzk(t10);
            return t10;
        } catch (zzicg e) {
            if (e.zzb()) {
                throw new zzicg(e);
            }
            throw e;
        } catch (zziee e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzicg) {
                throw ((zzicg) e11.getCause());
            }
            throw new zzicg(e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzicg("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private static <T extends zzibr<T, ?>> T zzi(T t2) throws zzicg {
        if (t2 == null || t2.zzbi()) {
            return t2;
        }
        throw t2.zzaU().zza();
    }

    private static <T extends zzibr<T, ?>> T zzj(T t2, zzian zzianVar, zzibb zzibbVar) throws zzicg {
        zziaq zziaqVarZzm = zzianVar.zzm();
        T t10 = (T) zzbO(t2, zziaqVarZzm, zzibbVar);
        zziaqVarZzm.zzb(0);
        return t10;
    }

    private static <T extends zzibr<T, ?>> T zzk(T t2, InputStream inputStream, zzibb zzibbVar) throws zzicg {
        try {
            int i10 = inputStream.read();
            if (i10 == -1) {
                return null;
            }
            zziaq zziaqVarZzF = zziaq.zzF(new zzhzu(inputStream, zziaq.zzM(i10, inputStream)), 4096);
            T t10 = (T) zzbO(t2, zziaqVarZzF, zzibbVar);
            zziaqVarZzF.zzb(0);
            return t10;
        } catch (zzicg e) {
            if (e.zzb()) {
                throw new zzicg(e);
            }
            throw e;
        } catch (IOException e10) {
            throw new zzicg(e10);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzidm.zza().zzb(getClass()).zzb(this, (zzibr) obj);
    }

    public int hashCode() {
        if (zzaX()) {
            return zzbh();
        }
        if (zzbc()) {
            zzba(zzbh());
        }
        return zzaZ();
    }

    public String toString() {
        return zzide.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzhzw
    public int zzaQ() {
        return this.zzc & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzhzw
    public void zzaR(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(i10).length() + 42), "serialized size must be non-negative, was ", i10));
        }
        this.zzc = i10 | (this.zzc & Integer.MIN_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zzhzw
    public int zzaT(zzidu zziduVar) {
        if (zzaX()) {
            int iZzd = zzd(zziduVar);
            if (iZzd >= 0) {
                return iZzd;
            }
            throw new IllegalStateException(androidx.compose.ui.graphics.vector.a.m(new StringBuilder(String.valueOf(iZzd).length() + 42), "serialized size must be non-negative, was ", iZzd));
        }
        if (zzaQ() != Integer.MAX_VALUE) {
            return zzaQ();
        }
        int iZzd2 = zzd(zziduVar);
        zzaR(iZzd2);
        return iZzd2;
    }

    public boolean zzaX() {
        return (this.zzc & Integer.MIN_VALUE) != 0;
    }

    public void zzaY() {
        this.zzc &= Integer.MAX_VALUE;
    }

    public int zzaZ() {
        return this.zzq;
    }

    public void zzba(int i10) {
        this.zzq = i10;
    }

    public void zzbb() {
        this.zzq = 0;
    }

    public boolean zzbc() {
        return zzaZ() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzidc
    public final zzidk<MessageType> zzbd() {
        return (zzidk) zzdc(zzibq.GET_PARSER, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzidd
    /* JADX INFO: renamed from: zzbe, reason: merged with bridge method [inline-methods] */
    public final MessageType zzbw() {
        return (MessageType) zzdc(zzibq.GET_DEFAULT_INSTANCE, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzidc
    /* JADX INFO: renamed from: zzbf, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzcY() {
        return (BuilderType) zzdc(zzibq.NEW_BUILDER, null, null);
    }

    public MessageType zzbg() {
        return (MessageType) zzdc(zzibq.NEW_MUTABLE_INSTANCE, null, null);
    }

    public int zzbh() {
        return zzidm.zza().zzb(getClass()).zzc(this);
    }

    @Override // com.google.android.gms.internal.ads.zzidd
    public final boolean zzbi() {
        return zzg(this, true);
    }

    public boolean zzbj(int i10, zziaq zziaqVar) throws IOException {
        if ((i10 & 7) == 4) {
            return false;
        }
        zzc();
        return this.zzt.zzl(i10, zziaqVar);
    }

    public void zzbk(int i10, int i11) {
        zzc();
        zzieg zziegVar = this.zzt;
        zziegVar.zze();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zziegVar.zzk(i10 << 3, Long.valueOf(i11));
    }

    public void zzbl(int i10, zzian zzianVar) {
        zzc();
        zzieg zziegVar = this.zzt;
        zziegVar.zze();
        if (i10 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zziegVar.zzk((i10 << 3) | 2, zzianVar);
    }

    public void zzbm() {
        zzidm.zza().zzb(getClass()).zzk(this);
        zzaY();
    }

    public final <MessageType2 extends zzibr<MessageType2, BuilderType2>, BuilderType2 extends zzibl<MessageType2, BuilderType2>> BuilderType2 zzbn() {
        return (BuilderType2) zzdc(zzibq.NEW_BUILDER, null, null);
    }

    public final <MessageType2 extends zzibr<MessageType2, BuilderType2>, BuilderType2 extends zzibl<MessageType2, BuilderType2>> BuilderType2 zzbo(MessageType2 messagetype2) {
        BuilderType2 buildertype2 = (BuilderType2) zzbn();
        buildertype2.zzbo(messagetype2);
        return buildertype2;
    }

    /* JADX INFO: renamed from: zzbp, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzcc() {
        BuilderType buildertype = (BuilderType) zzdc(zzibq.NEW_BUILDER, null, null);
        buildertype.zzbo(this);
        return buildertype;
    }

    public void zzbq() {
        zzaR(Integer.MAX_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zzidc
    public int zzbr() {
        return zzaT(null);
    }

    public Object zzbs() throws Exception {
        return zzdc(zzibq.BUILD_MESSAGE_INFO, null, null);
    }

    public final void zzbx(zzieg zziegVar) {
        this.zzt = zzieg.zzc(this.zzt, zziegVar);
    }

    @Override // com.google.android.gms.internal.ads.zzidc
    public void zzcX(zziaw zziawVar) throws IOException {
        zzidm.zza().zzb(getClass()).zzf(this, zziax.zza(zziawVar));
    }

    public abstract Object zzdc(zzibq zzibqVar, Object obj, Object obj2);
}
