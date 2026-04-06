.class public final Ls8/o0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public k:Ljava/lang/Object;

.field public l:Ljava/lang/Object;

.field public m:Li8/b;

.field public n:Z

.field public final o:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lg8/i;Lk8/c;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Ls8/o0;->j:I

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 7
    iput-object p2, p0, Ls8/o0;->k:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg8/r;Ljava/util/Iterator;Lk8/c;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, Ls8/o0;->j:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 10
    iput-object p2, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 11
    iput-object p3, p0, Ls8/o0;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lg8/x;Ljava/lang/Object;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Ls8/o0;->j:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Ls8/o0;->l:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lk8/b;I)V
    .locals 0

    .line 1
    iput p4, p0, Ls8/o0;->j:I

    iput-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    iput-object p3, p0, Ls8/o0;->k:Ljava/lang/Object;

    iput-object p2, p0, Ls8/o0;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 19
    .line 20
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_2
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 25
    .line 26
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_3
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 31
    .line 32
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Ls8/o0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/o0;->n:Z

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
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 13
    .line 14
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lg8/r;

    .line 17
    .line 18
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lg8/x;

    .line 25
    .line 26
    iget-boolean v1, p0, Ls8/o0;->n:Z

    .line 27
    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    const/4 v1, 0x1

    .line 32
    iput-boolean v1, p0, Ls8/o0;->n:Z

    .line 33
    .line 34
    iget-object v1, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    iput-object v2, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 38
    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 42
    .line 43
    :cond_2
    if-eqz v1, :cond_3

    .line 44
    .line 45
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_3
    new-instance v1, Ljava/util/NoSuchElementException;

    .line 50
    .line 51
    invoke-direct {v1}, Ljava/util/NoSuchElementException;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0, v1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    return-void

    .line 58
    :pswitch_1
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lg8/i;

    .line 61
    .line 62
    iget-boolean v1, p0, Ls8/o0;->n:Z

    .line 63
    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_4
    const/4 v1, 0x1

    .line 68
    iput-boolean v1, p0, Ls8/o0;->n:Z

    .line 69
    .line 70
    iget-object v1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 71
    .line 72
    const/4 v2, 0x0

    .line 73
    iput-object v2, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 74
    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    invoke-interface {v0, v1}, Lg8/i;->onSuccess(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_5
    invoke-interface {v0}, Lg8/i;->onComplete()V

    .line 82
    .line 83
    .line 84
    :goto_2
    return-void

    .line 85
    :pswitch_2
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 86
    .line 87
    if-eqz v0, :cond_6

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_6
    const/4 v0, 0x1

    .line 91
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 92
    .line 93
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 94
    .line 95
    check-cast v0, Lg8/x;

    .line 96
    .line 97
    iget-object v1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 98
    .line 99
    invoke-interface {v0, v1}, Lg8/x;->onSuccess(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :goto_3
    return-void

    .line 103
    :pswitch_3
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v0, Lg8/r;

    .line 106
    .line 107
    iget-boolean v1, p0, Ls8/o0;->n:Z

    .line 108
    .line 109
    if-eqz v1, :cond_7

    .line 110
    .line 111
    goto :goto_4

    .line 112
    :cond_7
    const/4 v1, 0x1

    .line 113
    iput-boolean v1, p0, Ls8/o0;->n:Z

    .line 114
    .line 115
    iget-object v1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 116
    .line 117
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 121
    .line 122
    .line 123
    :goto_4
    return-void

    .line 124
    nop

    .line 125
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/o0;->n:Z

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
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 16
    .line 17
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lg8/r;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void

    .line 25
    :pswitch_0
    iget-boolean v0, p0, Ls8/o0;->n:Z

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
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 35
    .line 36
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lg8/x;

    .line 39
    .line 40
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 41
    .line 42
    .line 43
    :goto_1
    return-void

    .line 44
    :pswitch_1
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 45
    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    const/4 v0, 0x1

    .line 53
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 54
    .line 55
    const/4 v0, 0x0

    .line 56
    iput-object v0, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 57
    .line 58
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lg8/i;

    .line 61
    .line 62
    invoke-interface {v0, p1}, Lg8/i;->onError(Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    :goto_2
    return-void

    .line 66
    :pswitch_2
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 67
    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    const/4 v0, 0x1

    .line 75
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 76
    .line 77
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lg8/x;

    .line 80
    .line 81
    invoke-interface {v0, p1}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :goto_3
    return-void

    .line 85
    :pswitch_3
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 86
    .line 87
    if-eqz v0, :cond_4

    .line 88
    .line 89
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_4
    const/4 v0, 0x1

    .line 94
    iput-boolean v0, p0, Ls8/o0;->n:Z

    .line 95
    .line 96
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast v0, Lg8/r;

    .line 99
    .line 100
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 101
    .line 102
    .line 103
    :goto_4
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget v0, p0, Ls8/o0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lg8/r;

    .line 9
    .line 10
    iget-object v1, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, Ljava/util/Iterator;

    .line 13
    .line 14
    iget-boolean v2, p0, Ls8/o0;->n:Z

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v2, 0x1

    .line 20
    :try_start_0
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v4, "The iterator returned a null value"

    .line 25
    .line 26
    invoke-static {v3, v4}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 27
    .line 28
    .line 29
    :try_start_1
    iget-object v4, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v4, Lk8/c;

    .line 32
    .line 33
    invoke-interface {v4, p1, v3}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string v3, "The zipper function returned a null value"

    .line 38
    .line 39
    invoke-static {p1, v3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    .line 41
    .line 42
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    :try_start_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 49
    if-nez p1, :cond_1

    .line 50
    .line 51
    iput-boolean v2, p0, Ls8/o0;->n:Z

    .line 52
    .line 53
    iget-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 54
    .line 55
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 56
    .line 57
    .line 58
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    iput-boolean v2, p0, Ls8/o0;->n:Z

    .line 67
    .line 68
    iget-object v1, p0, Ls8/o0;->m:Li8/b;

    .line 69
    .line 70
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :catchall_1
    move-exception p1

    .line 78
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 79
    .line 80
    .line 81
    iput-boolean v2, p0, Ls8/o0;->n:Z

    .line 82
    .line 83
    iget-object v1, p0, Ls8/o0;->m:Li8/b;

    .line 84
    .line 85
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 86
    .line 87
    .line 88
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :catchall_2
    move-exception p1

    .line 93
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    iput-boolean v2, p0, Ls8/o0;->n:Z

    .line 97
    .line 98
    iget-object v1, p0, Ls8/o0;->m:Li8/b;

    .line 99
    .line 100
    invoke-interface {v1}, Li8/b;->dispose()V

    .line 101
    .line 102
    .line 103
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    :goto_0
    return-void

    .line 107
    :pswitch_0
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 108
    .line 109
    if-eqz v0, :cond_2

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_2
    iget-object v0, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 113
    .line 114
    if-eqz v0, :cond_3

    .line 115
    .line 116
    const/4 p1, 0x1

    .line 117
    iput-boolean p1, p0, Ls8/o0;->n:Z

    .line 118
    .line 119
    iget-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 120
    .line 121
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 122
    .line 123
    .line 124
    iget-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p1, Lg8/x;

    .line 127
    .line 128
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 129
    .line 130
    const-string v1, "Sequence contains more than one element!"

    .line 131
    .line 132
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-interface {p1, v0}, Lg8/x;->onError(Ljava/lang/Throwable;)V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_3
    iput-object p1, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 140
    .line 141
    :goto_1
    return-void

    .line 142
    :pswitch_1
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 143
    .line 144
    if-nez v0, :cond_5

    .line 145
    .line 146
    iget-object v0, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 147
    .line 148
    if-nez v0, :cond_4

    .line 149
    .line 150
    iput-object p1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_4
    :try_start_3
    iget-object v1, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast v1, Lk8/c;

    .line 156
    .line 157
    invoke-interface {v1, v0, p1}, Lk8/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    const-string v0, "The reducer returned a null value"

    .line 162
    .line 163
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    iput-object p1, p0, Ls8/o0;->l:Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :catchall_3
    move-exception p1

    .line 170
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 171
    .line 172
    .line 173
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 174
    .line 175
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0, p1}, Ls8/o0;->onError(Ljava/lang/Throwable;)V

    .line 179
    .line 180
    .line 181
    :cond_5
    :goto_2
    return-void

    .line 182
    :pswitch_2
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 183
    .line 184
    if-eqz v0, :cond_6

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    :try_start_4
    iget-object v0, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 188
    .line 189
    check-cast v0, Lk8/b;

    .line 190
    .line 191
    iget-object v1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 192
    .line 193
    invoke-interface {v0, v1, p1}, Lk8/b;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 194
    .line 195
    .line 196
    goto :goto_3

    .line 197
    :catchall_4
    move-exception p1

    .line 198
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 199
    .line 200
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 201
    .line 202
    .line 203
    invoke-virtual {p0, p1}, Ls8/o0;->onError(Ljava/lang/Throwable;)V

    .line 204
    .line 205
    .line 206
    :goto_3
    return-void

    .line 207
    :pswitch_3
    iget-boolean v0, p0, Ls8/o0;->n:Z

    .line 208
    .line 209
    if-eqz v0, :cond_7

    .line 210
    .line 211
    goto :goto_4

    .line 212
    :cond_7
    :try_start_5
    iget-object v0, p0, Ls8/o0;->k:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v0, Lk8/b;

    .line 215
    .line 216
    iget-object v1, p0, Ls8/o0;->l:Ljava/lang/Object;

    .line 217
    .line 218
    invoke-interface {v0, v1, p1}, Lk8/b;->accept(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    .line 219
    .line 220
    .line 221
    goto :goto_4

    .line 222
    :catchall_5
    move-exception p1

    .line 223
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 224
    .line 225
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 226
    .line 227
    .line 228
    invoke-virtual {p0, p1}, Ls8/o0;->onError(Ljava/lang/Throwable;)V

    .line 229
    .line 230
    .line 231
    :goto_4
    return-void

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/o0;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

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
    iput-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast p1, Lg8/r;

    .line 19
    .line 20
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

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
    iput-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 33
    .line 34
    iget-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Lg8/x;

    .line 37
    .line 38
    invoke-interface {p1, p0}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :pswitch_1
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 43
    .line 44
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iput-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 51
    .line 52
    iget-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast p1, Lg8/i;

    .line 55
    .line 56
    invoke-interface {p1, p0}, Lg8/i;->onSubscribe(Li8/b;)V

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void

    .line 60
    :pswitch_2
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 61
    .line 62
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iput-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 69
    .line 70
    iget-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lg8/x;

    .line 73
    .line 74
    invoke-interface {p1, p0}, Lg8/x;->onSubscribe(Li8/b;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void

    .line 78
    :pswitch_3
    iget-object v0, p0, Ls8/o0;->m:Li8/b;

    .line 79
    .line 80
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    iput-object p1, p0, Ls8/o0;->m:Li8/b;

    .line 87
    .line 88
    iget-object p1, p0, Ls8/o0;->o:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast p1, Lg8/r;

    .line 91
    .line 92
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 93
    .line 94
    .line 95
    :cond_4
    return-void

    .line 96
    nop

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
