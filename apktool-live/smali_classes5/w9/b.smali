.class public final Lw9/b;
.super Lw9/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final l:Le0/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lw9/a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Le0/k;

    .line 5
    .line 6
    const/4 v1, 0x4

    .line 7
    invoke-direct {v0, v1}, Le0/k;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lw9/b;->l:Le0/k;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e()Ljava/util/Random;
    .locals 2

    .line 1
    iget-object v0, p0, Lw9/b;->l:Le0/k;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "get(...)"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Ljava/util/Random;

    .line 13
    .line 14
    return-object v0
.end method
