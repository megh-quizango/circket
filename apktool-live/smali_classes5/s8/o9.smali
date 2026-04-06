.class public final Ls8/o9;
.super Ljava/util/concurrent/atomic/AtomicBoolean;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Ljava/lang/Object;

.field public final l:Lk8/f;

.field public final m:Z

.field public n:Li8/b;


# direct methods
.method public constructor <init>(Lg8/r;Ljava/lang/Object;Lk8/f;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/o9;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/o9;->k:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, Ls8/o9;->l:Lk8/f;

    .line 9
    .line 10
    iput-boolean p4, p0, Ls8/o9;->m:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Ls8/o9;->l:Lk8/f;

    .line 10
    .line 11
    iget-object v1, p0, Ls8/o9;->k:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls8/o9;->a()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Ls8/o9;->n:Li8/b;

    .line 5
    .line 6
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onComplete()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ls8/o9;->m:Z

    .line 2
    .line 3
    iget-object v1, p0, Ls8/o9;->j:Lg8/r;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    :try_start_0
    iget-object v0, p0, Ls8/o9;->l:Lk8/f;

    .line 16
    .line 17
    iget-object v2, p0, Ls8/o9;->k:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-interface {v0, v2}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {v1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    :goto_0
    iget-object v0, p0, Ls8/o9;->n:Li8/b;

    .line 32
    .line 33
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 34
    .line 35
    .line 36
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Ls8/o9;->n:Li8/b;

    .line 44
    .line 45
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Ls8/o9;->a()V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ls8/o9;->m:Z

    .line 2
    .line 3
    iget-object v1, p0, Ls8/o9;->j:Lg8/r;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    invoke-virtual {p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    :try_start_0
    iget-object v0, p0, Ls8/o9;->l:Lk8/f;

    .line 16
    .line 17
    iget-object v2, p0, Ls8/o9;->k:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-interface {v0, v2}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lj8/b;

    .line 28
    .line 29
    filled-new-array {p1, v0}, [Ljava/lang/Throwable;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v2, p1}, Lj8/b;-><init>([Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    move-object p1, v2

    .line 37
    :cond_0
    :goto_0
    iget-object v0, p0, Ls8/o9;->n:Li8/b;

    .line 38
    .line 39
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 40
    .line 41
    .line 42
    invoke-interface {v1, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    invoke-interface {v1, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Ls8/o9;->n:Li8/b;

    .line 50
    .line 51
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Ls8/o9;->a()V

    .line 55
    .line 56
    .line 57
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/o9;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/o9;->n:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Ls8/o9;->n:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/o9;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
