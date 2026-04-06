.class public final Lc9/c;
.super Lc9/d;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lk8/o;


# instance fields
.field public final j:Lc9/b;

.field public k:Z

.field public l:Lx8/a;

.field public volatile m:Z


# direct methods
.method public constructor <init>(Lc9/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lc9/d;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc9/c;->j:Lc9/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 6

    .line 1
    :cond_0
    :goto_0
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iput-boolean v1, p0, Lc9/c;->k:Z

    .line 8
    .line 9
    monitor-exit p0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v0

    .line 12
    goto :goto_4

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    iput-object v2, p0, Lc9/c;->l:Lx8/a;

    .line 15
    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    iget-object v2, v0, Lx8/a;->b:[Ljava/lang/Object;

    .line 18
    .line 19
    iget v0, v0, Lx8/a;->a:I

    .line 20
    .line 21
    :goto_1
    if-eqz v2, :cond_0

    .line 22
    .line 23
    move v3, v1

    .line 24
    :goto_2
    if-ge v3, v0, :cond_4

    .line 25
    .line 26
    aget-object v4, v2, v3

    .line 27
    .line 28
    if-nez v4, :cond_2

    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_2
    iget-object v5, p0, Lc9/c;->j:Lc9/b;

    .line 32
    .line 33
    invoke-static {v5, v4}, Lx8/l;->a(Lg8/r;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_4
    :goto_3
    aget-object v2, v2, v0

    .line 44
    .line 45
    check-cast v2, [Ljava/lang/Object;

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :goto_4
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    throw v0
.end method

.method public final onComplete()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lc9/c;->m:Z

    .line 17
    .line 18
    iget-boolean v1, p0, Lc9/c;->k:Z

    .line 19
    .line 20
    if-eqz v1, :cond_3

    .line 21
    .line 22
    iget-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 23
    .line 24
    if-nez v0, :cond_2

    .line 25
    .line 26
    new-instance v0, Lx8/a;

    .line 27
    .line 28
    const/4 v1, 0x4

    .line 29
    invoke-direct {v0, v1}, Lx8/a;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 33
    .line 34
    :cond_2
    sget-object v1, Lx8/l;->j:Lx8/l;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lx8/a;->a(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :cond_3
    iput-boolean v0, p0, Lc9/c;->k:Z

    .line 42
    .line 43
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    iget-object v0, p0, Lc9/c;->j:Lc9/b;

    .line 45
    .line 46
    invoke-virtual {v0}, Lc9/b;->onComplete()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    throw v0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lc9/c;->m:Z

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
    monitor-enter p0

    .line 10
    :try_start_0
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iput-boolean v1, p0, Lc9/c;->m:Z

    .line 17
    .line 18
    iget-boolean v0, p0, Lc9/c;->k:Z

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v0, :cond_3

    .line 22
    .line 23
    iget-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 24
    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    new-instance v0, Lx8/a;

    .line 28
    .line 29
    const/4 v1, 0x4

    .line 30
    invoke-direct {v0, v1}, Lx8/a;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception p1

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    :goto_0
    new-instance v1, Lx8/k;

    .line 39
    .line 40
    invoke-direct {v1, p1}, Lx8/k;-><init>(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, v0, Lx8/a;->b:[Ljava/lang/Object;

    .line 44
    .line 45
    aput-object v1, p1, v2

    .line 46
    .line 47
    monitor-exit p0

    .line 48
    return-void

    .line 49
    :cond_3
    iput-boolean v1, p0, Lc9/c;->k:Z

    .line 50
    .line 51
    move v1, v2

    .line 52
    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    if-eqz v1, :cond_4

    .line 54
    .line 55
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_4
    iget-object v0, p0, Lc9/c;->j:Lc9/b;

    .line 60
    .line 61
    invoke-virtual {v0, p1}, Lc9/b;->onError(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 66
    throw p1
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    monitor-exit p0

    .line 12
    return-void

    .line 13
    :catchall_0
    move-exception p1

    .line 14
    goto :goto_0

    .line 15
    :cond_1
    iget-boolean v0, p0, Lc9/c;->k:Z

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    iget-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 20
    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    new-instance v0, Lx8/a;

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    invoke-direct {v0, v1}, Lx8/a;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 30
    .line 31
    :cond_2
    invoke-virtual {v0, p1}, Lx8/a;->a(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    monitor-exit p0

    .line 35
    return-void

    .line 36
    :cond_3
    const/4 v0, 0x1

    .line 37
    iput-boolean v0, p0, Lc9/c;->k:Z

    .line 38
    .line 39
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    iget-object v0, p0, Lc9/c;->j:Lc9/b;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Lc9/b;->onNext(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Lc9/c;->d()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    throw p1
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_3

    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget-boolean v0, p0, Lc9/c;->m:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-boolean v0, p0, Lc9/c;->k:Z

    .line 13
    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Lx8/a;

    .line 21
    .line 22
    const/4 v1, 0x4

    .line 23
    invoke-direct {v0, v1}, Lx8/a;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lc9/c;->l:Lx8/a;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    :goto_0
    new-instance v1, Lx8/j;

    .line 32
    .line 33
    invoke-direct {v1, p1}, Lx8/j;-><init>(Li8/b;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Lx8/a;->a(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :cond_2
    iput-boolean v1, p0, Lc9/c;->k:Z

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    :goto_1
    monitor-exit p0

    .line 45
    goto :goto_3

    .line 46
    :goto_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    throw p1

    .line 48
    :cond_3
    :goto_3
    if-eqz v1, :cond_4

    .line 49
    .line 50
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_4
    iget-object v0, p0, Lc9/c;->j:Lc9/b;

    .line 55
    .line 56
    invoke-virtual {v0, p1}, Lc9/b;->onSubscribe(Li8/b;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lc9/c;->d()V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc9/c;->j:Lc9/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lg8/l;->subscribe(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final test(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lc9/c;->j:Lc9/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lx8/l;->a(Lg8/r;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
