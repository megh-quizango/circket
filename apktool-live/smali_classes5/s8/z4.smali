.class public final Ls8/z4;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Ljava/util/concurrent/atomic/AtomicReference;

.field public final m:Lx8/c;

.field public volatile n:Lu8/d;

.field public o:Ljava/lang/Object;

.field public volatile p:Z

.field public volatile q:Z

.field public volatile r:I

.field public final s:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lg8/r;I)V
    .locals 0

    .line 1
    iput p2, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Ls8/z4;->k:Lg8/r;

    .line 10
    .line 11
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 12
    .line 13
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    .line 18
    new-instance p1, Lr8/a;

    .line 19
    .line 20
    const/4 p2, 0x4

    .line 21
    invoke-direct {p1, p0, p2}, Lr8/a;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    .line 26
    new-instance p1, Lx8/c;

    .line 27
    .line 28
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Ls8/z4;->m:Lx8/c;

    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_0
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Ls8/z4;->k:Lg8/r;

    .line 38
    .line 39
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 40
    .line 41
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object p1, p0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 45
    .line 46
    new-instance p1, Lr8/a;

    .line 47
    .line 48
    const/4 p2, 0x5

    .line 49
    invoke-direct {p1, p0, p2}, Lr8/a;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 53
    .line 54
    new-instance p1, Lx8/c;

    .line 55
    .line 56
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Ls8/z4;->m:Lx8/c;

    .line 60
    .line 61
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    iget v0, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z4;->k:Lg8/r;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    move v2, v1

    .line 10
    :cond_0
    :goto_0
    iget-boolean v3, p0, Ls8/z4;->p:Z

    .line 11
    .line 12
    const/4 v4, 0x0

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    iput-object v4, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object v4, p0, Ls8/z4;->n:Lu8/d;

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_1
    iget-object v3, p0, Ls8/z4;->m:Lx8/c;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    iput-object v4, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 29
    .line 30
    iput-object v4, p0, Ls8/z4;->n:Lu8/d;

    .line 31
    .line 32
    iget-object v1, p0, Ls8/z4;->m:Lx8/c;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_2
    iget v3, p0, Ls8/z4;->r:I

    .line 46
    .line 47
    const/4 v5, 0x2

    .line 48
    if-ne v3, v1, :cond_3

    .line 49
    .line 50
    iget-object v3, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 51
    .line 52
    iput-object v4, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 53
    .line 54
    iput v5, p0, Ls8/z4;->r:I

    .line 55
    .line 56
    invoke-interface {v0, v3}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    move v3, v5

    .line 60
    :cond_3
    iget-boolean v6, p0, Ls8/z4;->q:Z

    .line 61
    .line 62
    iget-object v7, p0, Ls8/z4;->n:Lu8/d;

    .line 63
    .line 64
    if-eqz v7, :cond_4

    .line 65
    .line 66
    invoke-virtual {v7}, Lu8/d;->poll()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v7

    .line 70
    goto :goto_1

    .line 71
    :cond_4
    move-object v7, v4

    .line 72
    :goto_1
    if-nez v7, :cond_5

    .line 73
    .line 74
    move v8, v1

    .line 75
    goto :goto_2

    .line 76
    :cond_5
    const/4 v8, 0x0

    .line 77
    :goto_2
    if-eqz v6, :cond_6

    .line 78
    .line 79
    if-eqz v8, :cond_6

    .line 80
    .line 81
    if-ne v3, v5, :cond_6

    .line 82
    .line 83
    iput-object v4, p0, Ls8/z4;->n:Lu8/d;

    .line 84
    .line 85
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 86
    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_6
    if-eqz v8, :cond_7

    .line 90
    .line 91
    neg-int v2, v2

    .line 92
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-nez v2, :cond_0

    .line 97
    .line 98
    :goto_3
    return-void

    .line 99
    :cond_7
    invoke-interface {v0, v7}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :pswitch_0
    iget-object v0, p0, Ls8/z4;->k:Lg8/r;

    .line 104
    .line 105
    const/4 v1, 0x1

    .line 106
    move v2, v1

    .line 107
    :cond_8
    :goto_4
    iget-boolean v3, p0, Ls8/z4;->p:Z

    .line 108
    .line 109
    const/4 v4, 0x0

    .line 110
    if-eqz v3, :cond_9

    .line 111
    .line 112
    iput-object v4, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 113
    .line 114
    iput-object v4, p0, Ls8/z4;->n:Lu8/d;

    .line 115
    .line 116
    goto :goto_7

    .line 117
    :cond_9
    iget-object v3, p0, Ls8/z4;->m:Lx8/c;

    .line 118
    .line 119
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    if-eqz v3, :cond_a

    .line 124
    .line 125
    iput-object v4, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 126
    .line 127
    iput-object v4, p0, Ls8/z4;->n:Lu8/d;

    .line 128
    .line 129
    iget-object v1, p0, Ls8/z4;->m:Lx8/c;

    .line 130
    .line 131
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    .line 133
    .line 134
    invoke-static {v1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    goto :goto_7

    .line 142
    :cond_a
    iget v3, p0, Ls8/z4;->r:I

    .line 143
    .line 144
    const/4 v5, 0x2

    .line 145
    if-ne v3, v1, :cond_b

    .line 146
    .line 147
    iget-object v3, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 148
    .line 149
    iput-object v4, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 150
    .line 151
    iput v5, p0, Ls8/z4;->r:I

    .line 152
    .line 153
    invoke-interface {v0, v3}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    move v3, v5

    .line 157
    :cond_b
    iget-boolean v6, p0, Ls8/z4;->q:Z

    .line 158
    .line 159
    iget-object v7, p0, Ls8/z4;->n:Lu8/d;

    .line 160
    .line 161
    if-eqz v7, :cond_c

    .line 162
    .line 163
    invoke-virtual {v7}, Lu8/d;->poll()Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v7

    .line 167
    goto :goto_5

    .line 168
    :cond_c
    move-object v7, v4

    .line 169
    :goto_5
    if-nez v7, :cond_d

    .line 170
    .line 171
    move v8, v1

    .line 172
    goto :goto_6

    .line 173
    :cond_d
    const/4 v8, 0x0

    .line 174
    :goto_6
    if-eqz v6, :cond_e

    .line 175
    .line 176
    if-eqz v8, :cond_e

    .line 177
    .line 178
    if-ne v3, v5, :cond_e

    .line 179
    .line 180
    iput-object v4, p0, Ls8/z4;->n:Lu8/d;

    .line 181
    .line 182
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 183
    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_e
    if-eqz v8, :cond_f

    .line 187
    .line 188
    neg-int v2, v2

    .line 189
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-nez v2, :cond_8

    .line 194
    .line 195
    :goto_7
    return-void

    .line 196
    :cond_f
    invoke-interface {v0, v7}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    goto :goto_4

    .line 200
    nop

    .line 201
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/z4;->p:Z

    .line 8
    .line 9
    iget-object v0, p0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    check-cast v0, Lr8/a;

    .line 17
    .line 18
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    iput-object v0, p0, Ls8/z4;->n:Lu8/d;

    .line 29
    .line 30
    iput-object v0, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 31
    .line 32
    :cond_0
    return-void

    .line 33
    :pswitch_0
    const/4 v0, 0x1

    .line 34
    iput-boolean v0, p0, Ls8/z4;->p:Z

    .line 35
    .line 36
    iget-object v0, p0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 37
    .line 38
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 42
    .line 43
    check-cast v0, Lr8/a;

    .line 44
    .line 45
    invoke-static {v0}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_1

    .line 53
    .line 54
    const/4 v0, 0x0

    .line 55
    iput-object v0, p0, Ls8/z4;->n:Lu8/d;

    .line 56
    .line 57
    iput-object v0, p0, Ls8/z4;->o:Ljava/lang/Object;

    .line 58
    .line 59
    :cond_1
    return-void

    .line 60
    nop

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/z4;->q:Z

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Ls8/z4;->a()V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void

    .line 19
    :pswitch_0
    const/4 v0, 0x1

    .line 20
    iput-boolean v0, p0, Ls8/z4;->q:Z

    .line 21
    .line 22
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Ls8/z4;->a()V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z4;->m:Lx8/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 18
    .line 19
    check-cast p1, Lr8/a;

    .line 20
    .line 21
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Ls8/z4;->a()V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void

    .line 38
    :pswitch_0
    iget-object v0, p0, Ls8/z4;->m:Lx8/c;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object p1, p0, Ls8/z4;->s:Ljava/util/concurrent/atomic/AtomicReference;

    .line 50
    .line 51
    check-cast p1, Lr8/a;

    .line 52
    .line 53
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    if-nez p1, :cond_3

    .line 61
    .line 62
    invoke-virtual {p0}, Ls8/z4;->a()V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    :goto_1
    return-void

    .line 70
    nop

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Ls8/z4;->k:Lg8/r;

    .line 15
    .line 16
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_2

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Ls8/z4;->n:Lu8/d;

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    new-instance v0, Lu8/d;

    .line 31
    .line 32
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-direct {v0, v1}, Lu8/d;-><init>(I)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, Ls8/z4;->n:Lu8/d;

    .line 40
    .line 41
    :cond_1
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-virtual {p0}, Ls8/z4;->a()V

    .line 52
    .line 53
    .line 54
    :goto_0
    return-void

    .line 55
    :pswitch_0
    const/4 v0, 0x0

    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-virtual {p0, v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_3

    .line 62
    .line 63
    iget-object v0, p0, Ls8/z4;->k:Lg8/r;

    .line 64
    .line 65
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_5

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_3
    iget-object v0, p0, Ls8/z4;->n:Lu8/d;

    .line 76
    .line 77
    if-nez v0, :cond_4

    .line 78
    .line 79
    new-instance v0, Lu8/d;

    .line 80
    .line 81
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    invoke-direct {v0, v1}, Lu8/d;-><init>(I)V

    .line 86
    .line 87
    .line 88
    iput-object v0, p0, Ls8/z4;->n:Lu8/d;

    .line 89
    .line 90
    :cond_4
    invoke-virtual {v0, p1}, Lu8/d;->offer(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    if-eqz p1, :cond_5

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_5
    invoke-virtual {p0}, Ls8/z4;->a()V

    .line 101
    .line 102
    .line 103
    :goto_1
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/z4;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    .line 8
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    invoke-static {v0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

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
