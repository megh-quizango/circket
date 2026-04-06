.class public final Ls8/q;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Ls8/p;

.field public final k:I

.field public final l:Lg8/r;

.field public m:Z


# direct methods
.method public constructor <init>(Ls8/p;ILg8/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/q;->j:Ls8/p;

    .line 5
    .line 6
    iput p2, p0, Ls8/q;->k:I

    .line 7
    .line 8
    iput-object p3, p0, Ls8/q;->l:Lg8/r;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ls8/q;->m:Z

    .line 2
    .line 3
    iget-object v1, p0, Ls8/q;->l:Lg8/r;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Ls8/q;->j:Ls8/p;

    .line 12
    .line 13
    iget v2, p0, Ls8/q;->k:I

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ls8/p;->a(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Ls8/q;->m:Z

    .line 23
    .line 24
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ls8/q;->m:Z

    .line 2
    .line 3
    iget-object v1, p0, Ls8/q;->l:Lg8/r;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v1, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Ls8/q;->j:Ls8/p;

    .line 12
    .line 13
    iget v2, p0, Ls8/q;->k:I

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ls8/p;->a(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Ls8/q;->m:Z

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Ls8/q;->m:Z

    .line 2
    .line 3
    iget-object v1, p0, Ls8/q;->l:Lg8/r;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Ls8/q;->j:Ls8/p;

    .line 12
    .line 13
    iget v2, p0, Ls8/q;->k:I

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ls8/p;->a(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    iput-boolean v0, p0, Ls8/q;->m:Z

    .line 23
    .line 24
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Li8/b;

    .line 33
    .line 34
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method
