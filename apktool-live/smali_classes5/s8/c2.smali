.class public final Ls8/c2;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lk8/n;

.field public final l:Ljava/util/concurrent/Callable;


# direct methods
.method public constructor <init>(Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Collection<",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/c2;->k:Lk8/n;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/c2;->l:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Ls8/c2;->l:Ljava/util/concurrent/Callable;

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
    new-instance v2, Ls8/b2;

    .line 19
    .line 20
    iget-object v3, p0, Ls8/c2;->k:Lk8/n;

    .line 21
    .line 22
    invoke-direct {v2, p1, v3, v0}, Ls8/b2;-><init>(Lg8/r;Lk8/n;Ljava/util/Collection;)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v1, v2}, Lg8/p;->subscribe(Lg8/r;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v0, p1}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
