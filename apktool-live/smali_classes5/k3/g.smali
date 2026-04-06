.class public final Lk3/g;
.super Ll3/f;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Ll3/g;

.field public final k:Lcom/google/android/gms/tasks/TaskCompletionSource;

.field public final synthetic l:Lk3/h;


# direct methods
.method public constructor <init>(Lk3/h;Lcom/google/android/gms/tasks/TaskCompletionSource;)V
    .locals 2

    .line 1
    new-instance v0, Ll3/g;

    .line 2
    .line 3
    const-string v1, "OnRequestInstallCallback"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ll3/g;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, p0, Lk3/g;->l:Lk3/h;

    .line 9
    .line 10
    invoke-direct {p0}, Ll3/f;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, Lk3/g;->j:Ll3/g;

    .line 14
    .line 15
    iput-object p2, p0, Lk3/g;->k:Lcom/google/android/gms/tasks/TaskCompletionSource;

    .line 16
    .line 17
    return-void
.end method
