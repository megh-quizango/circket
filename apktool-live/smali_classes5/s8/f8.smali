.class public final Ls8/f8;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Ls8/g8;

.field public final k:J

.field public final l:I

.field public volatile m:Ln8/f;

.field public volatile n:Z


# direct methods
.method public constructor <init>(Ls8/g8;JI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/f8;->j:Ls8/g8;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/f8;->k:J

    .line 7
    .line 8
    iput p4, p0, Ls8/f8;->l:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 4

    .line 1
    iget-wide v0, p0, Ls8/f8;->k:J

    .line 2
    .line 3
    iget-object v2, p0, Ls8/f8;->j:Ls8/g8;

    .line 4
    .line 5
    iget-wide v2, v2, Ls8/g8;->s:J

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Ls8/f8;->n:Z

    .line 13
    .line 14
    iget-object v0, p0, Ls8/f8;->j:Ls8/g8;

    .line 15
    .line 16
    invoke-virtual {v0}, Ls8/g8;->b()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/f8;->j:Ls8/g8;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, Ls8/f8;->k:J

    .line 7
    .line 8
    iget-wide v3, v0, Ls8/g8;->s:J

    .line 9
    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    iget-object v1, v0, Ls8/g8;->n:Lx8/c;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {v1, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    iget-boolean p1, v0, Ls8/g8;->m:Z

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-object p1, v0, Ls8/g8;->q:Li8/b;

    .line 31
    .line 32
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 33
    .line 34
    .line 35
    iput-boolean v1, v0, Ls8/g8;->o:Z

    .line 36
    .line 37
    :cond_0
    iput-boolean v1, p0, Ls8/f8;->n:Z

    .line 38
    .line 39
    invoke-virtual {v0}, Ls8/g8;->b()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Ls8/f8;->k:J

    .line 2
    .line 3
    iget-object v2, p0, Ls8/f8;->j:Ls8/g8;

    .line 4
    .line 5
    iget-wide v2, v2, Ls8/g8;->s:J

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Ls8/f8;->m:Ln8/f;

    .line 14
    .line 15
    invoke-interface {v0, p1}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p1, p0, Ls8/f8;->j:Ls8/g8;

    .line 19
    .line 20
    invoke-virtual {p1}, Ls8/g8;->b()V

    .line 21
    .line 22
    .line 23
    :cond_1
    return-void
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    instance-of v0, p1, Ln8/b;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    check-cast p1, Ln8/b;

    .line 12
    .line 13
    const/4 v0, 0x7

    .line 14
    invoke-interface {p1, v0}, Ln8/c;->b(I)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x1

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    iput-object p1, p0, Ls8/f8;->m:Ln8/f;

    .line 22
    .line 23
    iput-boolean v1, p0, Ls8/f8;->n:Z

    .line 24
    .line 25
    iget-object p1, p0, Ls8/f8;->j:Ls8/g8;

    .line 26
    .line 27
    invoke-virtual {p1}, Ls8/g8;->b()V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_0
    const/4 v1, 0x2

    .line 32
    if-ne v0, v1, :cond_1

    .line 33
    .line 34
    iput-object p1, p0, Ls8/f8;->m:Ln8/f;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_1
    new-instance p1, Lu8/d;

    .line 38
    .line 39
    iget v0, p0, Ls8/f8;->l:I

    .line 40
    .line 41
    invoke-direct {p1, v0}, Lu8/d;-><init>(I)V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Ls8/f8;->m:Ln8/f;

    .line 45
    .line 46
    :cond_2
    return-void
.end method
