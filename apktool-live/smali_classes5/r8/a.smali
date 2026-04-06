.class public final Lr8/a;
.super Ljava/util/concurrent/atomic/AtomicReference;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/c;
.implements Lg8/i;
.implements Lg8/x;


# instance fields
.field public final synthetic j:I

.field public final k:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method public synthetic constructor <init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V
    .locals 0

    .line 1
    iput p2, p0, Lr8/a;->j:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 3

    .line 1
    iget v0, p0, Lr8/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/z4;

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    iput v1, v0, Ls8/z4;->r:I

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Ls8/z4;->a()V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :pswitch_1
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 24
    .line 25
    check-cast v0, Ls8/x4;

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    iput-boolean v1, v0, Ls8/x4;->o:Z

    .line 29
    .line 30
    iget-boolean v1, v0, Ls8/x4;->n:Z

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget-object v1, v0, Ls8/x4;->j:Lg8/r;

    .line 35
    .line 36
    iget-object v2, v0, Ls8/x4;->m:Lx8/c;

    .line 37
    .line 38
    invoke-static {v1, v0, v2}, Lp9/a;->B(Lg8/r;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 39
    .line 40
    .line 41
    :cond_1
    return-void

    .line 42
    :pswitch_2
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    check-cast v0, Lr8/d;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    iput v1, v0, Lr8/d;->t:I

    .line 48
    .line 49
    invoke-virtual {v0}, Lr8/d;->a()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :pswitch_3
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 54
    .line 55
    check-cast v0, Lr8/b;

    .line 56
    .line 57
    const/4 v1, 0x0

    .line 58
    iput-boolean v1, v0, Lr8/b;->r:Z

    .line 59
    .line 60
    invoke-virtual {v0}, Lr8/b;->a()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget v0, p0, Lr8/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/z4;

    .line 9
    .line 10
    iget-object v1, v0, Ls8/z4;->m:Lx8/c;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {v1, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object p1, v0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    .line 23
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Ls8/z4;->a()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    :goto_0
    return-void

    .line 40
    :pswitch_0
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    check-cast v0, Ls8/z4;

    .line 43
    .line 44
    iget-object v1, v0, Ls8/z4;->m:Lx8/c;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-static {v1, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_2

    .line 54
    .line 55
    iget-object p1, v0, Ls8/z4;->l:Ljava/util/concurrent/atomic/AtomicReference;

    .line 56
    .line 57
    invoke-static {p1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-nez p1, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Ls8/z4;->a()V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    :cond_3
    :goto_1
    return-void

    .line 74
    :pswitch_1
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 75
    .line 76
    check-cast v0, Ls8/x4;

    .line 77
    .line 78
    iget-object v1, v0, Ls8/x4;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 79
    .line 80
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 81
    .line 82
    .line 83
    iget-object v1, v0, Ls8/x4;->j:Lg8/r;

    .line 84
    .line 85
    iget-object v2, v0, Ls8/x4;->m:Lx8/c;

    .line 86
    .line 87
    invoke-static {v1, p1, v0, v2}, Lp9/a;->C(Lg8/r;Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Lx8/c;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_2
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 92
    .line 93
    check-cast v0, Lr8/d;

    .line 94
    .line 95
    iget-object v1, v0, Lr8/d;->m:Lx8/c;

    .line 96
    .line 97
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 98
    .line 99
    .line 100
    invoke-static {v1, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_5

    .line 105
    .line 106
    iget-object p1, v0, Lr8/d;->o:Lx8/f;

    .line 107
    .line 108
    sget-object v1, Lx8/f;->l:Lx8/f;

    .line 109
    .line 110
    if-eq p1, v1, :cond_4

    .line 111
    .line 112
    iget-object p1, v0, Lr8/d;->p:Li8/b;

    .line 113
    .line 114
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 115
    .line 116
    .line 117
    :cond_4
    const/4 p1, 0x0

    .line 118
    iput p1, v0, Lr8/d;->t:I

    .line 119
    .line 120
    invoke-virtual {v0}, Lr8/d;->a()V

    .line 121
    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_5
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 125
    .line 126
    .line 127
    :goto_2
    return-void

    .line 128
    :pswitch_3
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 129
    .line 130
    check-cast v0, Lr8/d;

    .line 131
    .line 132
    iget-object v1, v0, Lr8/d;->m:Lx8/c;

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 135
    .line 136
    .line 137
    invoke-static {v1, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_7

    .line 142
    .line 143
    iget-object p1, v0, Lr8/d;->o:Lx8/f;

    .line 144
    .line 145
    sget-object v1, Lx8/f;->l:Lx8/f;

    .line 146
    .line 147
    if-eq p1, v1, :cond_6

    .line 148
    .line 149
    iget-object p1, v0, Lr8/d;->p:Li8/b;

    .line 150
    .line 151
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 152
    .line 153
    .line 154
    :cond_6
    const/4 p1, 0x0

    .line 155
    iput p1, v0, Lr8/d;->t:I

    .line 156
    .line 157
    invoke-virtual {v0}, Lr8/d;->a()V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_7
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 162
    .line 163
    .line 164
    :goto_3
    return-void

    .line 165
    :pswitch_4
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 166
    .line 167
    check-cast v0, Lr8/b;

    .line 168
    .line 169
    iget-object v1, v0, Lr8/b;->m:Lx8/c;

    .line 170
    .line 171
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 172
    .line 173
    .line 174
    invoke-static {v1, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_a

    .line 179
    .line 180
    iget-object p1, v0, Lr8/b;->l:Lx8/f;

    .line 181
    .line 182
    sget-object v1, Lx8/f;->j:Lx8/f;

    .line 183
    .line 184
    if-ne p1, v1, :cond_9

    .line 185
    .line 186
    const/4 p1, 0x1

    .line 187
    iput-boolean p1, v0, Lr8/b;->t:Z

    .line 188
    .line 189
    iget-object p1, v0, Lr8/b;->q:Li8/b;

    .line 190
    .line 191
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 192
    .line 193
    .line 194
    iget-object p1, v0, Lr8/b;->m:Lx8/c;

    .line 195
    .line 196
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    invoke-static {p1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    sget-object v1, Lx8/h;->a:Lx8/g;

    .line 204
    .line 205
    if-eq p1, v1, :cond_8

    .line 206
    .line 207
    iget-object v1, v0, Lr8/b;->j:Lg8/c;

    .line 208
    .line 209
    invoke-interface {v1, p1}, Lg8/c;->onError(Ljava/lang/Throwable;)V

    .line 210
    .line 211
    .line 212
    :cond_8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-nez p1, :cond_b

    .line 217
    .line 218
    iget-object p1, v0, Lr8/b;->p:Ln8/f;

    .line 219
    .line 220
    invoke-interface {p1}, Ln8/f;->clear()V

    .line 221
    .line 222
    .line 223
    goto :goto_4

    .line 224
    :cond_9
    const/4 p1, 0x0

    .line 225
    iput-boolean p1, v0, Lr8/b;->r:Z

    .line 226
    .line 227
    invoke-virtual {v0}, Lr8/b;->a()V

    .line 228
    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_a
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 232
    .line 233
    .line 234
    :cond_b
    :goto_4
    return-void

    .line 235
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Lr8/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 7
    .line 8
    .line 9
    return-void

    .line 10
    :pswitch_0
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_1
    invoke-static {p0, p1}, Ll8/c;->e(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_2
    invoke-static {p0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_3
    invoke-static {p0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_4
    invoke-static {p0, p1}, Ll8/c;->c(Ljava/util/concurrent/atomic/AtomicReference;Li8/b;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lr8/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :pswitch_0
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    check-cast v0, Ls8/z4;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget-object v1, v0, Ls8/z4;->k:Lg8/r;

    .line 19
    .line 20
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x2

    .line 24
    iput p1, v0, Ls8/z4;->r:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iput-object p1, v0, Ls8/z4;->o:Ljava/lang/Object;

    .line 28
    .line 29
    iput v2, v0, Ls8/z4;->r:I

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    invoke-virtual {v0}, Ls8/z4;->a()V

    .line 39
    .line 40
    .line 41
    :goto_1
    return-void

    .line 42
    :pswitch_1
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 43
    .line 44
    check-cast v0, Ls8/z4;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    const/4 v2, 0x1

    .line 48
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    iget-object v1, v0, Ls8/z4;->k:Lg8/r;

    .line 55
    .line 56
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const/4 p1, 0x2

    .line 60
    iput p1, v0, Ls8/z4;->r:I

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    iput-object p1, v0, Ls8/z4;->o:Ljava/lang/Object;

    .line 64
    .line 65
    iput v2, v0, Ls8/z4;->r:I

    .line 66
    .line 67
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_3

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_3
    :goto_2
    invoke-virtual {v0}, Ls8/z4;->a()V

    .line 75
    .line 76
    .line 77
    :goto_3
    return-void

    .line 78
    :pswitch_2
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 79
    .line 80
    check-cast v0, Lr8/d;

    .line 81
    .line 82
    iput-object p1, v0, Lr8/d;->s:Ljava/lang/Object;

    .line 83
    .line 84
    const/4 p1, 0x2

    .line 85
    iput p1, v0, Lr8/d;->t:I

    .line 86
    .line 87
    invoke-virtual {v0}, Lr8/d;->a()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_3
    iget-object v0, p0, Lr8/a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 92
    .line 93
    check-cast v0, Lr8/d;

    .line 94
    .line 95
    iput-object p1, v0, Lr8/d;->s:Ljava/lang/Object;

    .line 96
    .line 97
    const/4 p1, 0x2

    .line 98
    iput p1, v0, Lr8/d;->t:I

    .line 99
    .line 100
    invoke-virtual {v0}, Lr8/d;->a()V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method
