.class public final Lr/c0;
.super Ljava/util/concurrent/FutureTask;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lr/d0;


# virtual methods
.method public final done()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->isCancelled()Z

    .line 3
    .line 4
    .line 5
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iput-object v0, p0, Lr/c0;->j:Lr/d0;

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    :try_start_1
    iget-object v1, p0, Lr/c0;->j:Lr/d0;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    check-cast v2, Lr/b0;

    .line 18
    .line 19
    sget-object v3, Lr/d0;->e:Ljava/util/concurrent/Executor;

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lr/d0;->d(Lr/b0;)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_2

    .line 27
    :catch_0
    move-exception v1

    .line 28
    goto :goto_0

    .line 29
    :catch_1
    move-exception v1

    .line 30
    :goto_0
    :try_start_2
    iget-object v2, p0, Lr/c0;->j:Lr/d0;

    .line 31
    .line 32
    new-instance v3, Lr/b0;

    .line 33
    .line 34
    invoke-direct {v3, v1}, Lr/b0;-><init>(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    sget-object v1, Lr/d0;->e:Ljava/util/concurrent/Executor;

    .line 38
    .line 39
    invoke-virtual {v2, v3}, Lr/d0;->d(Lr/b0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    .line 41
    .line 42
    :goto_1
    iput-object v0, p0, Lr/c0;->j:Lr/d0;

    .line 43
    .line 44
    return-void

    .line 45
    :goto_2
    iput-object v0, p0, Lr/c0;->j:Lr/d0;

    .line 46
    .line 47
    throw v1
.end method
