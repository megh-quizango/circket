.class public final Ls8/x1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public k:Li8/b;

.field public l:Z

.field public final m:Ljava/lang/Object;

.field public n:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg8/i;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ls8/x1;->j:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Ls8/x1;->m:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg8/r;Lk8/n;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ls8/x1;->j:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, Ls8/x1;->n:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/x1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x1;->k:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/x1;->k:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    nop

    .line 19
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/x1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/i;

    .line 9
    .line 10
    iget-boolean v1, p0, Ls8/x1;->l:Z

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    iput-boolean v1, p0, Ls8/x1;->l:Z

    .line 17
    .line 18
    iget-object v1, p0, Ls8/x1;->n:Ljava/lang/Object;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    iput-object v2, p0, Ls8/x1;->n:Ljava/lang/Object;

    .line 22
    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    invoke-interface {v0}, Lg8/i;->onComplete()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-interface {v0, v1}, Lg8/i;->onSuccess(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void

    .line 33
    :pswitch_0
    iget-boolean v0, p0, Ls8/x1;->l:Z

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    const/4 v0, 0x1

    .line 39
    iput-boolean v0, p0, Ls8/x1;->l:Z

    .line 40
    .line 41
    iget-object v0, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lg8/r;

    .line 44
    .line 45
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 46
    .line 47
    .line 48
    :goto_1
    return-void

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/x1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/x1;->l:Z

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
    iput-boolean v0, p0, Ls8/x1;->l:Z

    .line 16
    .line 17
    iget-object v0, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lg8/i;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lg8/i;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void

    .line 25
    :pswitch_0
    iget-boolean v0, p0, Ls8/x1;->l:Z

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Ls8/x1;->l:Z

    .line 35
    .line 36
    iget-object v0, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lg8/r;

    .line 39
    .line 40
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_1
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/x1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/x1;->l:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v0, p0, Ls8/x1;->n:Ljava/lang/Object;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Ls8/x1;->l:Z

    .line 17
    .line 18
    iget-object p1, p0, Ls8/x1;->k:Li8/b;

    .line 19
    .line 20
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p1, Lg8/i;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string v1, "Sequence contains more than one element!"

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, v0}, Lg8/i;->onError(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iput-object p1, p0, Ls8/x1;->n:Ljava/lang/Object;

    .line 39
    .line 40
    :goto_0
    return-void

    .line 41
    :pswitch_0
    iget-boolean v0, p0, Ls8/x1;->l:Z

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    instance-of v0, p1, Lg8/k;

    .line 46
    .line 47
    if-eqz v0, :cond_6

    .line 48
    .line 49
    check-cast p1, Lg8/k;

    .line 50
    .line 51
    iget-object v0, p1, Lg8/k;->a:Ljava/lang/Object;

    .line 52
    .line 53
    instance-of v0, v0, Lx8/k;

    .line 54
    .line 55
    if-eqz v0, :cond_6

    .line 56
    .line 57
    invoke-virtual {p1}, Lg8/k;->a()Ljava/lang/Throwable;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_2
    :try_start_0
    iget-object v0, p0, Ls8/x1;->n:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v0, Lk8/n;

    .line 68
    .line 69
    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    const-string v0, "The selector returned a null Notification"

    .line 74
    .line 75
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    check-cast p1, Lg8/k;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    iget-object v0, p1, Lg8/k;->a:Ljava/lang/Object;

    .line 81
    .line 82
    instance-of v1, v0, Lx8/k;

    .line 83
    .line 84
    if-eqz v1, :cond_3

    .line 85
    .line 86
    iget-object v0, p0, Ls8/x1;->k:Li8/b;

    .line 87
    .line 88
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1}, Lg8/k;->a()Ljava/lang/Throwable;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-virtual {p0, p1}, Ls8/x1;->onError(Ljava/lang/Throwable;)V

    .line 96
    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_3
    if-nez v0, :cond_4

    .line 100
    .line 101
    iget-object p1, p0, Ls8/x1;->k:Li8/b;

    .line 102
    .line 103
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p0}, Ls8/x1;->onComplete()V

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_4
    iget-object p1, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, Lg8/r;

    .line 113
    .line 114
    if-eqz v0, :cond_5

    .line 115
    .line 116
    instance-of v1, v0, Lx8/k;

    .line 117
    .line 118
    if-nez v1, :cond_5

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_5
    const/4 v0, 0x0

    .line 122
    :goto_1
    invoke-interface {p1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 123
    .line 124
    .line 125
    goto :goto_2

    .line 126
    :catchall_0
    move-exception p1

    .line 127
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Ls8/x1;->k:Li8/b;

    .line 131
    .line 132
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p1}, Ls8/x1;->onError(Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    :cond_6
    :goto_2
    return-void

    .line 139
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/x1;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/x1;->k:Li8/b;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iput-object p1, p0, Ls8/x1;->k:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lg8/i;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Lg8/i;->onSubscribe(Li8/b;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Ls8/x1;->k:Li8/b;

    .line 25
    .line 26
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iput-object p1, p0, Ls8/x1;->k:Li8/b;

    .line 33
    .line 34
    iget-object p1, p0, Ls8/x1;->m:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lg8/r;

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
