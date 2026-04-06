.class public final Ls8/s1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final j:Lg8/r;

.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v$a;

.field public final n:Z

.field public o:Li8/b;


# direct methods
.method public constructor <init>(Lg8/r;JLjava/util/concurrent/TimeUnit;Lg8/v$a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/s1;->j:Lg8/r;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/s1;->k:J

    .line 7
    .line 8
    iput-object p4, p0, Ls8/s1;->l:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, Ls8/s1;->m:Lg8/v$a;

    .line 11
    .line 12
    iput-boolean p6, p0, Ls8/s1;->n:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/s1;->o:Li8/b;

    .line 2
    .line 3
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/s1;->m:Lg8/v$a;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onComplete()V
    .locals 5

    .line 1
    new-instance v0, Ls8/q1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/q1;-><init>(Ls8/s1;)V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Ls8/s1;->k:J

    .line 7
    .line 8
    iget-object v3, p0, Ls8/s1;->l:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iget-object v4, p0, Ls8/s1;->m:Lg8/v$a;

    .line 11
    .line 12
    invoke-virtual {v4, v0, v1, v2, v3}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    new-instance v0, Ls8/r1;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ls8/r1;-><init>(Ls8/s1;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Ls8/s1;->n:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-wide v1, p0, Ls8/s1;->k:J

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const-wide/16 v1, 0x0

    .line 14
    .line 15
    :goto_0
    iget-object p1, p0, Ls8/s1;->l:Ljava/util/concurrent/TimeUnit;

    .line 16
    .line 17
    iget-object v3, p0, Ls8/s1;->m:Lg8/v$a;

    .line 18
    .line 19
    invoke-virtual {v3, v0, v1, v2, p1}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    new-instance v0, Lu3/z;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1, p0, p1}, Lu3/z;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-wide v1, p0, Ls8/s1;->k:J

    .line 8
    .line 9
    iget-object p1, p0, Ls8/s1;->l:Ljava/util/concurrent/TimeUnit;

    .line 10
    .line 11
    iget-object v3, p0, Ls8/s1;->m:Lg8/v$a;

    .line 12
    .line 13
    invoke-virtual {v3, v0, v1, v2, p1}, Lg8/v$a;->a(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Li8/b;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/s1;->o:Li8/b;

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
    iput-object p1, p0, Ls8/s1;->o:Li8/b;

    .line 10
    .line 11
    iget-object p1, p0, Ls8/s1;->j:Lg8/r;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
