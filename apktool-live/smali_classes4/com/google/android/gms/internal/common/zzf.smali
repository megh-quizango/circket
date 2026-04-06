.class public final Lcom/google/android/gms/internal/common/zzf;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final zza:Lcom/google/android/gms/internal/common/zzd;

.field private static volatile zzb:Lcom/google/android/gms/internal/common/zzd;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/common/zze;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/common/zze;-><init>([B)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/gms/internal/common/zzf;->zza:Lcom/google/android/gms/internal/common/zzd;

    .line 8
    .line 9
    sput-object v0, Lcom/google/android/gms/internal/common/zzf;->zzb:Lcom/google/android/gms/internal/common/zzd;

    .line 10
    .line 11
    return-void
.end method

.method public static zza()Lcom/google/android/gms/internal/common/zzd;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/common/zzf;->zzb:Lcom/google/android/gms/internal/common/zzd;

    .line 2
    .line 3
    return-object v0
.end method
