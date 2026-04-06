.class public final Ls8/c7;
.super Ls8/d7;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d7;->j:Lz8/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz8/e;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final run()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v1, p0, Ls8/d7;->j:Lz8/e;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Lz8/e;->onNext(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
