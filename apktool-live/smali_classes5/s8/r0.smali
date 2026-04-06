.class public final Ls8/r0;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;


# instance fields
.field public final j:Ls8/s0;

.field public final k:I


# direct methods
.method public constructor <init>(Ls8/s0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/r0;->j:Ls8/s0;

    .line 5
    .line 6
    iput p2, p0, Ls8/r0;->k:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/r0;->j:Ls8/s0;

    .line 2
    .line 3
    iget v1, p0, Ls8/r0;->k:I

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v2, v0, Ls8/s0;->m:[Ljava/lang/Object;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception v1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    aget-object v1, v2, v1

    .line 15
    .line 16
    const/4 v3, 0x1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    move v1, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    :goto_0
    if-nez v1, :cond_2

    .line 23
    .line 24
    iget v4, v0, Ls8/s0;->t:I

    .line 25
    .line 26
    add-int/2addr v4, v3

    .line 27
    iput v4, v0, Ls8/s0;->t:I

    .line 28
    .line 29
    array-length v2, v2

    .line 30
    if-ne v4, v2, :cond_3

    .line 31
    .line 32
    :cond_2
    iput-boolean v3, v0, Ls8/s0;->q:Z

    .line 33
    .line 34
    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    invoke-virtual {v0}, Ls8/s0;->a()V

    .line 38
    .line 39
    .line 40
    :cond_4
    invoke-virtual {v0}, Ls8/s0;->c()V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 45
    throw v1
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ls8/r0;->j:Ls8/s0;

    .line 2
    .line 3
    iget v1, p0, Ls8/r0;->k:I

    .line 4
    .line 5
    iget-object v2, v0, Ls8/s0;->r:Lx8/c;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    invoke-static {v2, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_6

    .line 15
    .line 16
    iget-boolean p1, v0, Ls8/s0;->o:Z

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-eqz p1, :cond_4

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_0
    iget-object p1, v0, Ls8/s0;->m:[Ljava/lang/Object;

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    monitor-exit v0

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception p1

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    aget-object v1, p1, v1

    .line 31
    .line 32
    if-nez v1, :cond_1

    .line 33
    .line 34
    move v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    :goto_0
    if-nez v1, :cond_2

    .line 38
    .line 39
    iget v3, v0, Ls8/s0;->t:I

    .line 40
    .line 41
    add-int/2addr v3, v2

    .line 42
    iput v3, v0, Ls8/s0;->t:I

    .line 43
    .line 44
    array-length p1, p1

    .line 45
    if-ne v3, p1, :cond_3

    .line 46
    .line 47
    :cond_2
    iput-boolean v2, v0, Ls8/s0;->q:Z

    .line 48
    .line 49
    :cond_3
    monitor-exit v0

    .line 50
    move v2, v1

    .line 51
    goto :goto_2

    .line 52
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p1

    .line 54
    :cond_4
    :goto_2
    if-eqz v2, :cond_5

    .line 55
    .line 56
    invoke-virtual {v0}, Ls8/s0;->a()V

    .line 57
    .line 58
    .line 59
    :cond_5
    invoke-virtual {v0}, Ls8/s0;->c()V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :cond_6
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/r0;->j:Ls8/s0;

    .line 2
    .line 3
    iget v1, p0, Ls8/r0;->k:I

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v2, v0, Ls8/s0;->m:[Ljava/lang/Object;

    .line 7
    .line 8
    if-nez v2, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-void

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    aget-object v3, v2, v1

    .line 15
    .line 16
    iget v4, v0, Ls8/s0;->s:I

    .line 17
    .line 18
    if-nez v3, :cond_1

    .line 19
    .line 20
    add-int/lit8 v4, v4, 0x1

    .line 21
    .line 22
    iput v4, v0, Ls8/s0;->s:I

    .line 23
    .line 24
    :cond_1
    aput-object p1, v2, v1

    .line 25
    .line 26
    array-length p1, v2

    .line 27
    if-ne v4, p1, :cond_2

    .line 28
    .line 29
    iget-object p1, v0, Ls8/s0;->n:Lu8/d;

    .line 30
    .line 31
    invoke-virtual {v2}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {p1, v1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    const/4 p1, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_2
    const/4 p1, 0x0

    .line 41
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    if-eqz p1, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Ls8/s0;->c()V

    .line 45
    .line 46
    .line 47
    :cond_3
    return-void

    .line 48
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw p1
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
