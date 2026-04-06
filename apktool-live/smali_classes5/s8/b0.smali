.class public final Ls8/b0;
.super Lz8/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic k:I

.field public l:Z

.field public final m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/b0;->k:I

    .line 2
    .line 3
    invoke-direct {p0}, Lz8/c;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/b0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/b0;->l:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Ls8/b0;->l:Z

    .line 13
    .line 14
    iget-object v1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v1, Ls8/z9;

    .line 17
    .line 18
    iget-object v2, v1, Ls8/z9;->r:Li8/b;

    .line 19
    .line 20
    invoke-interface {v2}, Li8/b;->dispose()V

    .line 21
    .line 22
    .line 23
    iput-boolean v0, v1, Ls8/z9;->s:Z

    .line 24
    .line 25
    invoke-virtual {v1}, Ls8/z9;->b()V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void

    .line 29
    :pswitch_0
    iget-boolean v0, p0, Ls8/b0;->l:Z

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v0, 0x1

    .line 35
    iput-boolean v0, p0, Ls8/b0;->l:Z

    .line 36
    .line 37
    iget-object v1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v1, Ls8/t9;

    .line 40
    .line 41
    iget-object v2, v1, Ls8/t9;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 42
    .line 43
    invoke-static {v2}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 44
    .line 45
    .line 46
    iput-boolean v0, v1, Ls8/t9;->r:Z

    .line 47
    .line 48
    invoke-virtual {v1}, Ls8/t9;->a()V

    .line 49
    .line 50
    .line 51
    :goto_1
    return-void

    .line 52
    :pswitch_1
    iget-boolean v0, p0, Ls8/b0;->l:Z

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    goto :goto_2

    .line 57
    :cond_2
    const/4 v0, 0x1

    .line 58
    iput-boolean v0, p0, Ls8/b0;->l:Z

    .line 59
    .line 60
    iget-object v0, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v0, Ls8/c0;

    .line 63
    .line 64
    invoke-virtual {v0}, Ls8/c0;->q0()V

    .line 65
    .line 66
    .line 67
    :goto_2
    return-void

    .line 68
    nop

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, Ls8/b0;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/b0;->l:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Ls8/b0;->l:Z

    .line 16
    .line 17
    iget-object v1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Ls8/z9;

    .line 20
    .line 21
    iget-object v2, v1, Ls8/z9;->r:Li8/b;

    .line 22
    .line 23
    invoke-interface {v2}, Li8/b;->dispose()V

    .line 24
    .line 25
    .line 26
    iget-object v2, v1, Ls8/z9;->o:Lx8/c;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-static {v2, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iput-boolean v0, v1, Ls8/z9;->s:Z

    .line 38
    .line 39
    invoke-virtual {v1}, Ls8/z9;->b()V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void

    .line 47
    :pswitch_0
    iget-boolean v0, p0, Ls8/b0;->l:Z

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const/4 v0, 0x1

    .line 56
    iput-boolean v0, p0, Ls8/b0;->l:Z

    .line 57
    .line 58
    iget-object v1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ls8/t9;

    .line 61
    .line 62
    iget-object v2, v1, Ls8/t9;->m:Ljava/util/concurrent/atomic/AtomicReference;

    .line 63
    .line 64
    invoke-static {v2}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 65
    .line 66
    .line 67
    iget-object v2, v1, Ls8/t9;->p:Lx8/c;

    .line 68
    .line 69
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    invoke-static {v2, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-eqz v2, :cond_3

    .line 77
    .line 78
    iput-boolean v0, v1, Ls8/t9;->r:Z

    .line 79
    .line 80
    invoke-virtual {v1}, Ls8/t9;->a()V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    return-void

    .line 88
    :pswitch_1
    iget-boolean v0, p0, Ls8/b0;->l:Z

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 93
    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_4
    const/4 v0, 0x1

    .line 97
    iput-boolean v0, p0, Ls8/b0;->l:Z

    .line 98
    .line 99
    iget-object v0, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v0, Ls8/c0;

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Ls8/c0;->onError(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :goto_2
    return-void

    .line 107
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget p1, p0, Ls8/b0;->k:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Ls8/b0;->l:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Ls8/b0;->l:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Lz8/c;->dispose()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Ls8/z9;

    .line 20
    .line 21
    iget-object v0, p1, Ls8/z9;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    :cond_1
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, p0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eq v1, p0, :cond_1

    .line 36
    .line 37
    :goto_0
    iget-object v0, p1, Ls8/z9;->n:Lu8/b;

    .line 38
    .line 39
    sget-object v1, Ls8/z9;->v:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lu8/b;->offer(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Ls8/z9;->b()V

    .line 45
    .line 46
    .line 47
    :goto_1
    return-void

    .line 48
    :pswitch_0
    iget-boolean p1, p0, Ls8/b0;->l:Z

    .line 49
    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_3
    iget-object p1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p1, Ls8/t9;

    .line 56
    .line 57
    invoke-virtual {p1}, Ls8/t9;->b()V

    .line 58
    .line 59
    .line 60
    :goto_2
    return-void

    .line 61
    :pswitch_1
    iget-boolean p1, p0, Ls8/b0;->l:Z

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    goto :goto_3

    .line 66
    :cond_4
    const/4 p1, 0x1

    .line 67
    iput-boolean p1, p0, Ls8/b0;->l:Z

    .line 68
    .line 69
    invoke-virtual {p0}, Lz8/c;->dispose()V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Ls8/b0;->m:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast p1, Ls8/c0;

    .line 75
    .line 76
    invoke-virtual {p1}, Ls8/c0;->q0()V

    .line 77
    .line 78
    .line 79
    :goto_3
    return-void

    .line 80
    nop

    .line 81
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
