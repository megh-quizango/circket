.class final Lcom/google/android/gms/internal/consent_sdk/zzbc;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln3/l;
.implements Ln3/k;


# instance fields
.field private final zza:Ln3/l;

.field private final zzb:Ln3/k;


# direct methods
.method public synthetic constructor <init>(Ln3/l;Ln3/k;Lcom/google/android/gms/internal/consent_sdk/zzbd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/google/android/gms/internal/consent_sdk/zzbc;->zza:Ln3/l;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/consent_sdk/zzbc;->zzb:Ln3/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onConsentFormLoadFailure(Ln3/j;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/consent_sdk/zzbc;->zzb:Ln3/k;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ln3/k;->onConsentFormLoadFailure(Ln3/j;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onConsentFormLoadSuccess(Ln3/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/consent_sdk/zzbc;->zza:Ln3/l;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ln3/l;->onConsentFormLoadSuccess(Ln3/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
