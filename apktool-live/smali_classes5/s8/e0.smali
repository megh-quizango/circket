.class public final Ls8/e0;
.super Lz8/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic k:I

.field public final l:Lo8/p;


# direct methods
.method public synthetic constructor <init>(Lo8/p;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/e0;->k:I

    .line 2
    .line 3
    invoke-direct {p0}, Lz8/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/e0;->l:Lo8/p;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/e0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e0;->l:Lo8/p;

    .line 7
    .line 8
    check-cast v0, Ls8/w9;

    .line 9
    .line 10
    invoke-virtual {v0}, Ls8/w9;->onComplete()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object v0, p0, Ls8/e0;->l:Lo8/p;

    .line 15
    .line 16
    check-cast v0, Ls8/c0;

    .line 17
    .line 18
    invoke-virtual {v0}, Ls8/c0;->onComplete()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/e0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e0;->l:Lo8/p;

    .line 7
    .line 8
    check-cast v0, Ls8/w9;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/w9;->t:Li8/b;

    .line 11
    .line 12
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, Ls8/w9;->s:Li8/a;

    .line 16
    .line 17
    invoke-virtual {v1}, Li8/a;->dispose()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ls8/w9;->onError(Ljava/lang/Throwable;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Ls8/e0;->l:Lo8/p;

    .line 25
    .line 26
    check-cast v0, Ls8/c0;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Ls8/c0;->onError(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Ls8/e0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/e0;->l:Lo8/p;

    .line 7
    .line 8
    check-cast v0, Ls8/w9;

    .line 9
    .line 10
    iget-object v1, v0, Lo8/p;->l:Ln8/e;

    .line 11
    .line 12
    new-instance v2, Ls8/x9;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-direct {v2, v3, p1}, Ls8/x9;-><init>(Lc9/f;Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v1, v2}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Lo8/p;->m0()Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Ls8/w9;->q0()V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void

    .line 31
    :pswitch_0
    iget-object p1, p0, Ls8/e0;->l:Lo8/p;

    .line 32
    .line 33
    check-cast p1, Ls8/c0;

    .line 34
    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    :try_start_0
    iget-object v0, p1, Ls8/c0;->q:Ljava/util/concurrent/Callable;

    .line 39
    .line 40
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v1, "The buffer supplied is null"

    .line 45
    .line 46
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    check-cast v0, Ljava/util/Collection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 50
    .line 51
    monitor-enter p1

    .line 52
    :try_start_1
    iget-object v1, p1, Ls8/c0;->s:Ljava/util/Collection;

    .line 53
    .line 54
    if-nez v1, :cond_1

    .line 55
    .line 56
    monitor-exit p1

    .line 57
    goto :goto_1

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iput-object v0, p1, Ls8/c0;->s:Ljava/util/Collection;

    .line 61
    .line 62
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    invoke-virtual {p1, v1, p1}, Lo8/p;->o0(Ljava/lang/Object;Li8/b;)V

    .line 64
    .line 65
    .line 66
    goto :goto_1

    .line 67
    :goto_0
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 68
    throw v0

    .line 69
    :catchall_1
    move-exception v0

    .line 70
    invoke-static {v0}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Ls8/c0;->dispose()V

    .line 74
    .line 75
    .line 76
    iget-object p1, p1, Lo8/p;->k:Lg8/r;

    .line 77
    .line 78
    invoke-interface {p1, v0}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
