.class public final Ls8/k9;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lg8/p;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    new-instance p1, Lm8/a;

    invoke-direct {p1, p2}, Lm8/a;-><init>(I)V

    .line 3
    iput-object p1, p0, Ls8/k9;->k:Ljava/util/concurrent/Callable;

    return-void
.end method

.method public constructor <init>(Lg8/p;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 5
    iput-object p2, p0, Ls8/k9;->k:Ljava/util/concurrent/Callable;

    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/k9;->k:Ljava/util/concurrent/Callable;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."

    .line 8
    .line 9
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    iget-object v1, p0, Ls8/a;->j:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Lg8/p;

    .line 17
    .line 18
    new-instance v2, Ls8/o4;

    .line 19
    .line 20
    const/4 v3, 0x2

    .line 21
    invoke-direct {v2, p1, v0, v3}, Ls8/o4;-><init>(Ljava/lang/Object;Ljava/util/Collection;I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method
