.class public final Ls8/y8;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/v;

.field public final l:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(Lg8/p;Ljava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Ls8/y8;->k:Lg8/v;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/y8;->l:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/x8;

    .line 6
    .line 7
    iget-object v2, p0, Ls8/y8;->l:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-object v3, p0, Ls8/y8;->k:Lg8/v;

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3}, Ls8/x8;-><init>(Lg8/r;Ljava/util/concurrent/TimeUnit;Lg8/v;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
