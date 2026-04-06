.class public final Ls8/v4;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;

.field public final l:Lk8/n;

.field public final m:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/v4;->k:Lk8/n;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/v4;->l:Lk8/n;

    .line 7
    .line 8
    iput-object p4, p0, Ls8/v4;->m:Ljava/util/concurrent/Callable;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lg8/p;

    .line 4
    .line 5
    new-instance v1, Ls8/u4;

    .line 6
    .line 7
    iget-object v2, p0, Ls8/v4;->l:Lk8/n;

    .line 8
    .line 9
    iget-object v3, p0, Ls8/v4;->m:Ljava/util/concurrent/Callable;

    .line 10
    .line 11
    iget-object v4, p0, Ls8/v4;->k:Lk8/n;

    .line 12
    .line 13
    invoke-direct {v1, p1, v4, v2, v3}, Ls8/u4;-><init>(Lg8/r;Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
