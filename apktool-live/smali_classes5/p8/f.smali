.class public final Lp8/f;
.super Ljava/util/concurrent/atomic/AtomicLong;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/g;
.implements Lza/b;


# instance fields
.field public final j:Lg8/g;

.field public final k:Lk8/f;

.field public l:Lza/b;

.field public m:Z


# direct methods
.method public constructor <init>(Lg8/g;Lk8/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp8/f;->j:Lg8/g;

    .line 5
    .line 6
    iput-object p2, p0, Lp8/f;->k:Lk8/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lza/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lp8/f;->l:Lza/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lw8/b;->b(Lza/b;Lza/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, Lp8/f;->l:Lza/b;

    .line 10
    .line 11
    iget-object v0, p0, Lp8/f;->j:Lg8/g;

    .line 12
    .line 13
    invoke-interface {v0, p0}, Lg8/g;->a(Lza/b;)V

    .line 14
    .line 15
    .line 16
    const-wide v0, 0x7fffffffffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    invoke-interface {p1, v0, v1}, Lza/b;->request(J)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final cancel()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp8/f;->l:Lza/b;

    .line 2
    .line 3
    invoke-interface {v0}, Lza/b;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lp8/f;->m:Z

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
    iput-boolean v0, p0, Lp8/f;->m:Z

    .line 8
    .line 9
    iget-object v0, p0, Lp8/f;->j:Lg8/g;

    .line 10
    .line 11
    invoke-interface {v0}, Lg8/g;->onComplete()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lp8/f;->m:Z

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
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lp8/f;->m:Z

    .line 11
    .line 12
    iget-object v0, p0, Lp8/f;->j:Lg8/g;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lg8/g;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lp8/f;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    const-wide/16 v2, 0x0

    .line 11
    .line 12
    cmp-long v0, v0, v2

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lp8/f;->j:Lg8/g;

    .line 17
    .line 18
    invoke-interface {v0, p1}, Lg8/g;->onNext(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    const-wide/16 v0, 0x1

    .line 22
    .line 23
    invoke-static {p0, v0, v1}, Lp9/a;->E(Ljava/util/concurrent/atomic/AtomicLong;J)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_1
    :try_start_0
    iget-object v0, p0, Lp8/f;->k:Lk8/f;

    .line 28
    .line 29
    invoke-interface {v0, p1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception p1

    .line 34
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lp8/f;->cancel()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, p1}, Lp8/f;->onError(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final request(J)V
    .locals 1

    .line 1
    invoke-static {p1, p2}, Lw8/b;->a(J)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0, p1, p2}, Lp9/a;->g(Ljava/util/concurrent/atomic/AtomicLong;J)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
