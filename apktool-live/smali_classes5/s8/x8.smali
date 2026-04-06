.class public final Ls8/x8;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:Ljava/util/concurrent/TimeUnit;

.field public final l:Lg8/v;

.field public m:J

.field public n:Li8/b;


# direct methods
.method public constructor <init>(Lg8/r;Ljava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/x8;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p3, p0, Ls8/x8;->l:Lg8/v;

    .line 7
    .line 8
    iput-object p2, p0, Ls8/x8;->k:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/x8;->n:Li8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/x8;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/x8;->j:Lg8/r;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/x8;->l:Lg8/v;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x8;->k:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    invoke-static {v0}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iget-wide v3, p0, Ls8/x8;->m:J

    .line 13
    .line 14
    iput-wide v1, p0, Ls8/x8;->m:J

    .line 15
    .line 16
    sub-long/2addr v1, v3

    .line 17
    new-instance v3, Lb9/g;

    .line 18
    .line 19
    invoke-direct {v3, p1, v1, v2, v0}, Lb9/g;-><init>(Ljava/lang/Object;JLjava/util/concurrent/TimeUnit;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Ls8/x8;->j:Lg8/r;

    .line 23
    .line 24
    invoke-interface {p1, v3}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/x8;->n:Li8/b;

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
    iput-object p1, p0, Ls8/x8;->n:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/x8;->l:Lg8/v;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Ls8/x8;->k:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    invoke-static {p1}, Lg8/v;->a(Ljava/util/concurrent/TimeUnit;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iput-wide v0, p0, Ls8/x8;->m:J

    .line 23
    .line 24
    iget-object p1, p0, Ls8/x8;->j:Lg8/r;

    .line 25
    .line 26
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method
