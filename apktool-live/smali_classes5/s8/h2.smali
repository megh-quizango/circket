.class public final Ls8/h2;
.super Lo8/b;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Lg8/r;

.field public final k:Lk8/a;

.field public l:Li8/b;

.field public m:Ln8/b;

.field public n:Z


# direct methods
.method public constructor <init>(Lg8/r;Lk8/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo8/b;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/h2;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/h2;->k:Lk8/a;

    .line 7
    .line 8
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
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    :try_start_0
    iget-object v0, p0, Ls8/h2;->k:Lk8/a;

    .line 10
    .line 11
    invoke-interface {v0}, Lk8/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public final b(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Ls8/h2;->m:Ln8/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    and-int/lit8 v2, p1, 0x4

    .line 7
    .line 8
    if-nez v2, :cond_2

    .line 9
    .line 10
    invoke-interface {v0, p1}, Ln8/c;->b(I)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    if-ne p1, v0, :cond_0

    .line 18
    .line 19
    move v1, v0

    .line 20
    :cond_0
    iput-boolean v1, p0, Ls8/h2;->n:Z

    .line 21
    .line 22
    :cond_1
    return p1

    .line 23
    :cond_2
    return v1
.end method

.method public final clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/h2;->m:Ln8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Ln8/f;->clear()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/h2;->l:Li8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls8/h2;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final isEmpty()Z
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/h2;->m:Ln8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Ln8/f;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/h2;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls8/h2;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/h2;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ls8/h2;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/h2;->j:Lg8/r;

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
    iget-object v0, p0, Ls8/h2;->l:Li8/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iput-object p1, p0, Ls8/h2;->l:Li8/b;

    .line 10
    .line 11
    instance-of v0, p1, Ln8/b;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast p1, Ln8/b;

    .line 16
    .line 17
    iput-object p1, p0, Ls8/h2;->m:Ln8/b;

    .line 18
    .line 19
    :cond_0
    iget-object p1, p0, Ls8/h2;->j:Lg8/r;

    .line 20
    .line 21
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method

.method public final poll()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/h2;->m:Ln8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Ln8/f;->poll()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-boolean v1, p0, Ls8/h2;->n:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ls8/h2;->a()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-object v0
.end method
