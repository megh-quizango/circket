.class public abstract Ls8/d7;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Lz8/e;

.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;

.field public final n:Ljava/util/concurrent/atomic/AtomicReference;

.field public o:Li8/b;


# direct methods
.method public constructor <init>(Lz8/e;JLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ls8/d7;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    iput-object p1, p0, Ls8/d7;->j:Lz8/e;

    .line 12
    .line 13
    iput-wide p2, p0, Ls8/d7;->k:J

    .line 14
    .line 15
    iput-object p4, p0, Ls8/d7;->l:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    iput-object p5, p0, Ls8/d7;->m:Lg8/v;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public abstract a()V
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d7;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/d7;->o:Li8/b;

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
    iget-object v0, p0, Ls8/d7;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls8/d7;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/d7;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/d7;->j:Lz8/e;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lz8/e;->onError(Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ls8/d7;->o:Li8/b;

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
    iput-object p1, p0, Ls8/d7;->o:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/d7;->j:Lz8/e;

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Lz8/e;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    iget-wide v2, p0, Ls8/d7;->k:J

    .line 17
    .line 18
    iget-object v6, p0, Ls8/d7;->l:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    iget-object v0, p0, Ls8/d7;->m:Lg8/v;

    .line 21
    .line 22
    move-wide v4, v2

    .line 23
    move-object v1, p0

    .line 24
    invoke-virtual/range {v0 .. v6}, Lg8/v;->e(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget-object v0, v1, Ls8/d7;->n:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    .line 30
    invoke-static {v0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_0
    move-object v1, p0

    .line 35
    return-void
.end method
