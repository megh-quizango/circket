.class public final Ls8/n1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lz8/e;

.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v$a;

.field public n:Li8/b;

.field public o:Ls8/m1;

.field public volatile p:J

.field public q:Z


# direct methods
.method public constructor <init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/n1;->j:Lz8/e;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/n1;->k:J

    .line 7
    .line 8
    iput-object p4, p0, Ls8/n1;->l:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, Ls8/n1;->m:Lg8/v$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/n1;->n:Li8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/n1;->m:Lg8/v$a;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/n1;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/n1;->q:Z

    .line 8
    .line 9
    iget-object v0, p0, Ls8/n1;->o:Ls8/m1;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 14
    .line 15
    .line 16
    :cond_1
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Ls8/m1;->run()V

    .line 19
    .line 20
    .line 21
    :cond_2
    iget-object v0, p0, Ls8/n1;->j:Lz8/e;

    .line 22
    .line 23
    invoke-virtual {v0}, Lz8/e;->onComplete()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Ls8/n1;->m:Lg8/v$a;

    .line 27
    .line 28
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Ls8/n1;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Ls8/n1;->o:Ls8/m1;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 14
    .line 15
    .line 16
    :cond_1
    const/4 v0, 0x1

    .line 17
    iput-boolean v0, p0, Ls8/n1;->q:Z

    .line 18
    .line 19
    iget-object v0, p0, Ls8/n1;->j:Lz8/e;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lz8/e;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Ls8/n1;->m:Lg8/v$a;

    .line 25
    .line 26
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Ls8/n1;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-wide v0, p0, Ls8/n1;->p:J

    .line 7
    .line 8
    const-wide/16 v2, 0x1

    .line 9
    .line 10
    add-long/2addr v0, v2

    .line 11
    iput-wide v0, p0, Ls8/n1;->p:J

    .line 12
    .line 13
    iget-object v2, p0, Ls8/n1;->o:Ls8/m1;

    .line 14
    .line 15
    if-eqz v2, :cond_1

    .line 16
    .line 17
    invoke-static {v2}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 18
    .line 19
    .line 20
    :cond_1
    new-instance v2, Ls8/m1;

    .line 21
    .line 22
    invoke-direct {v2, p1, v0, v1, p0}, Ls8/m1;-><init>(Ljava/lang/Object;JLs8/n1;)V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Ls8/n1;->o:Ls8/m1;

    .line 26
    .line 27
    iget-object p1, p0, Ls8/n1;->m:Lg8/v$a;

    .line 28
    .line 29
    iget-wide v0, p0, Ls8/n1;->k:J

    .line 30
    .line 31
    iget-object v3, p0, Ls8/n1;->l:Ljava/util/concurrent/TimeUnit;

    .line 32
    .line 33
    invoke-virtual {p1, v2, v0, v1, v3}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-static {v2, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/n1;->n:Li8/b;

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
    iput-object p1, p0, Ls8/n1;->n:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/n1;->j:Lz8/e;

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lz8/e;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
