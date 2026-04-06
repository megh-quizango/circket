.class public final Lo8/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Lk8/f;

.field public final l:Lk8/a;

.field public m:Li8/b;


# direct methods
.method public constructor <init>(Lg8/r;Lk8/f;Lk8/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/r;",
            "Lk8/f;",
            "Lk8/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo8/j;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Lo8/j;->k:Lk8/f;

    .line 7
    .line 8
    iput-object p3, p0, Lo8/j;->l:Lk8/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo8/j;->m:Li8/b;

    .line 2
    .line 3
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput-object v1, p0, Lo8/j;->m:Li8/b;

    .line 8
    .line 9
    :try_start_0
    iget-object v1, p0, Lo8/j;->l:Lk8/a;

    .line 10
    .line 11
    invoke-interface {v1}, Lk8/a;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    move-exception v1

    .line 16
    invoke-static {v1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo8/j;->m:Li8/b;

    .line 2
    .line 3
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput-object v1, p0, Lo8/j;->m:Li8/b;

    .line 8
    .line 9
    iget-object v0, p0, Lo8/j;->j:Lg8/r;

    .line 10
    .line 11
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo8/j;->m:Li8/b;

    .line 2
    .line 3
    sget-object v1, Ll8/c;->j:Ll8/c;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    iput-object v1, p0, Lo8/j;->m:Li8/b;

    .line 8
    .line 9
    iget-object v0, p0, Lo8/j;->j:Lg8/r;

    .line 10
    .line 11
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo8/j;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo8/j;->j:Lg8/r;

    .line 2
    .line 3
    :try_start_0
    iget-object v1, p0, Lo8/j;->k:Lk8/f;

    .line 4
    .line 5
    invoke-interface {v1, p1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lo8/j;->m:Li8/b;

    .line 9
    .line 10
    invoke-static {v1, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    iput-object p1, p0, Lo8/j;->m:Li8/b;

    .line 17
    .line 18
    invoke-interface {v0, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :catchall_0
    move-exception v1

    .line 23
    invoke-static {v1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 27
    .line 28
    .line 29
    sget-object p1, Ll8/c;->j:Ll8/c;

    .line 30
    .line 31
    iput-object p1, p0, Lo8/j;->m:Li8/b;

    .line 32
    .line 33
    invoke-static {v1, v0}, Ll8/d;->c(Ljava/lang/Throwable;Lg8/r;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
