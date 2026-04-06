.class public final Ls8/k0;
.super Lo8/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;
.implements Li8/b;


# instance fields
.field public final p:Ljava/util/concurrent/Callable;

.field public final q:J

.field public final r:J

.field public final s:Ljava/util/concurrent/TimeUnit;

.field public final t:Lg8/v$a;

.field public final u:Ljava/util/LinkedList;

.field public v:Li8/b;


# direct methods
.method public constructor <init>(Lz8/e;Ljava/util/concurrent/Callable;JJLjava/util/concurrent/TimeUnit;Lg8/v$a;)V
    .locals 1

    .line 1
    new-instance v0, Lu8/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lu8/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, v0}, Lo8/p;-><init>(Lg8/r;Ln8/e;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Ls8/k0;->p:Ljava/util/concurrent/Callable;

    .line 10
    .line 11
    iput-wide p3, p0, Ls8/k0;->q:J

    .line 12
    .line 13
    iput-wide p5, p0, Ls8/k0;->r:J

    .line 14
    .line 15
    iput-object p7, p0, Ls8/k0;->s:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    iput-object p8, p0, Ls8/k0;->t:Lg8/v$a;

    .line 18
    .line 19
    new-instance p1, Ljava/util/LinkedList;

    .line 20
    .line 21
    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lo8/p;->m:Z

    .line 7
    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object v0, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/LinkedList;->clear()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    iget-object v0, p0, Ls8/k0;->v:Li8/b;

    .line 16
    .line 17
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Ls8/k0;->t:Lg8/v$a;

    .line 21
    .line 22
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 28
    throw v0

    .line 29
    :cond_0
    return-void
.end method

.method public final l0(Lg8/r;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onComplete()V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    .line 4
    iget-object v1, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 5
    .line 6
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/LinkedList;->clear()V

    .line 12
    .line 13
    .line 14
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    if-ge v2, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    check-cast v3, Ljava/util/Collection;

    .line 29
    .line 30
    iget-object v4, p0, Lo8/p;->l:Ln8/e;

    .line 31
    .line 32
    invoke-interface {v4, v3}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 38
    .line 39
    invoke-virtual {p0}, Lo8/p;->m0()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lo8/p;->l:Ln8/e;

    .line 46
    .line 47
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 48
    .line 49
    iget-object v2, p0, Ls8/k0;->t:Lg8/v$a;

    .line 50
    .line 51
    invoke-static {v0, v1, v2, p0}, Lpa/e;->v(Ln8/e;Lg8/r;Li8/b;Lo8/p;)V

    .line 52
    .line 53
    .line 54
    :cond_1
    return-void

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 57
    throw v0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo8/p;->n:Z

    .line 3
    .line 4
    monitor-enter p0

    .line 5
    :try_start_0
    iget-object v0, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/LinkedList;->clear()V

    .line 8
    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    iget-object v0, p0, Lo8/p;->k:Lg8/r;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Ls8/k0;->t:Lg8/v$a;

    .line 17
    .line 18
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 24
    throw p1
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 3
    .line 4
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/util/Collection;

    .line 19
    .line 20
    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    monitor-exit p0

    .line 27
    return-void

    .line 28
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    throw p1
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 10

    .line 1
    iget-object v1, p0, Ls8/k0;->t:Lg8/v$a;

    .line 2
    .line 3
    iget-object v2, p0, Lo8/p;->k:Lg8/r;

    .line 4
    .line 5
    iget-object v0, p0, Ls8/k0;->v:Li8/b;

    .line 6
    .line 7
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iput-object p1, p0, Ls8/k0;->v:Li8/b;

    .line 14
    .line 15
    :try_start_0
    iget-object v0, p0, Ls8/k0;->p:Ljava/util/concurrent/Callable;

    .line 16
    .line 17
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v3, "The buffer supplied is null"

    .line 22
    .line 23
    invoke-static {v0, v3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    iget-object p1, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 29
    .line 30
    invoke-virtual {p1, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    invoke-interface {v2, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 34
    .line 35
    .line 36
    iget-wide v5, p0, Ls8/k0;->r:J

    .line 37
    .line 38
    iget-object v9, p0, Ls8/k0;->s:Ljava/util/concurrent/TimeUnit;

    .line 39
    .line 40
    iget-object v3, p0, Ls8/k0;->t:Lg8/v$a;

    .line 41
    .line 42
    move-wide v7, v5

    .line 43
    move-object v4, p0

    .line 44
    invoke-virtual/range {v3 .. v9}, Lg8/v$a;->c(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 45
    .line 46
    .line 47
    new-instance p1, Ls8/j0;

    .line 48
    .line 49
    invoke-direct {p1, p0, v0}, Ls8/j0;-><init>(Ls8/k0;Ljava/util/Collection;)V

    .line 50
    .line 51
    .line 52
    iget-wide v2, v4, Ls8/k0;->q:J

    .line 53
    .line 54
    iget-object v0, v4, Ls8/k0;->s:Ljava/util/concurrent/TimeUnit;

    .line 55
    .line 56
    invoke-virtual {v1, p1, v2, v3, v0}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    move-object v4, p0

    .line 62
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v2}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 69
    .line 70
    .line 71
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_0
    move-object v4, p0

    .line 76
    return-void
.end method

.method public final run()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lo8/p;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    iget-object v0, p0, Ls8/k0;->p:Ljava/util/concurrent/Callable;

    .line 7
    .line 8
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "The bufferSupplier returned a null buffer"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 18
    .line 19
    monitor-enter p0

    .line 20
    :try_start_1
    iget-boolean v1, p0, Lo8/p;->m:Z

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    monitor-exit p0

    .line 25
    return-void

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    iget-object v1, p0, Ls8/k0;->u:Ljava/util/LinkedList;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 34
    iget-object v1, p0, Ls8/k0;->t:Lg8/v$a;

    .line 35
    .line 36
    new-instance v2, Ls8/i0;

    .line 37
    .line 38
    invoke-direct {v2, p0, v0}, Ls8/i0;-><init>(Ls8/k0;Ljava/util/Collection;)V

    .line 39
    .line 40
    .line 41
    iget-wide v3, p0, Ls8/k0;->q:J

    .line 42
    .line 43
    iget-object v0, p0, Ls8/k0;->s:Ljava/util/concurrent/TimeUnit;

    .line 44
    .line 45
    invoke-virtual {v1, v2, v3, v4, v0}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_0
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 50
    throw v0

    .line 51
    :catchall_1
    move-exception v0

    .line 52
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    iget-object v1, p0, Lo8/p;->k:Lg8/r;

    .line 56
    .line 57
    invoke-interface {v1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Ls8/k0;->dispose()V

    .line 61
    .line 62
    .line 63
    return-void
.end method
