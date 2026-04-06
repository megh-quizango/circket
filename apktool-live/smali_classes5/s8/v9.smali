.class public final Ls8/v9;
.super Lz8/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ls8/w9;

.field public final l:Lc9/f;

.field public m:Z


# direct methods
.method public constructor <init>(Ls8/w9;Lc9/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz8/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/v9;->k:Ls8/w9;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/v9;->l:Lc9/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Ls8/v9;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/v9;->m:Z

    .line 8
    .line 9
    iget-object v0, p0, Ls8/v9;->k:Ls8/w9;

    .line 10
    .line 11
    iget-object v1, v0, Ls8/w9;->s:Li8/a;

    .line 12
    .line 13
    invoke-virtual {v1, p0}, Li8/a;->c(Li8/b;)Z

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Lo8/p;->l:Ln8/e;

    .line 17
    .line 18
    new-instance v2, Ls8/x9;

    .line 19
    .line 20
    iget-object v3, p0, Ls8/v9;->l:Lc9/f;

    .line 21
    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-direct {v2, v3, v4}, Ls8/x9;-><init>(Lc9/f;Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {v1, v2}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Lo8/p;->m0()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Ls8/w9;->q0()V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Ls8/v9;->m:Z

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
    iput-boolean v0, p0, Ls8/v9;->m:Z

    .line 11
    .line 12
    iget-object v0, p0, Ls8/v9;->k:Ls8/w9;

    .line 13
    .line 14
    iget-object v1, v0, Ls8/w9;->t:Li8/b;

    .line 15
    .line 16
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 17
    .line 18
    .line 19
    iget-object v1, v0, Ls8/w9;->s:Li8/a;

    .line 20
    .line 21
    invoke-virtual {v1}, Li8/a;->dispose()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ls8/w9;->onError(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lz8/c;->dispose()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Ls8/v9;->onComplete()V

    .line 5
    .line 6
    .line 7
    return-void
.end method
