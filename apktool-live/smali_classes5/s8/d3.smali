.class public final Ls8/d3;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Z

.field public final m:Li8/a;

.field public final n:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final o:Lx8/c;

.field public final p:Lk8/n;

.field public final q:Ljava/util/concurrent/atomic/AtomicReference;

.field public r:Li8/b;

.field public volatile s:Z


# direct methods
.method public constructor <init>(ILg8/r;Lk8/n;Z)V
    .locals 0

    .line 1
    iput p1, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Ls8/d3;->k:Lg8/r;

    .line 10
    .line 11
    iput-object p3, p0, Ls8/d3;->p:Lk8/n;

    .line 12
    .line 13
    iput-boolean p4, p0, Ls8/d3;->l:Z

    .line 14
    .line 15
    new-instance p1, Li8/a;

    .line 16
    .line 17
    invoke-direct {p1}, Li8/a;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Ls8/d3;->m:Li8/a;

    .line 21
    .line 22
    new-instance p1, Lx8/c;

    .line 23
    .line 24
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object p1, p0, Ls8/d3;->o:Lx8/c;

    .line 28
    .line 29
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 30
    .line 31
    const/4 p2, 0x1

    .line 32
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 33
    .line 34
    .line 35
    iput-object p1, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    .line 37
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 43
    .line 44
    return-void

    .line 45
    :pswitch_0
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 46
    .line 47
    .line 48
    iput-object p2, p0, Ls8/d3;->k:Lg8/r;

    .line 49
    .line 50
    iput-object p3, p0, Ls8/d3;->p:Lk8/n;

    .line 51
    .line 52
    iput-boolean p4, p0, Ls8/d3;->l:Z

    .line 53
    .line 54
    new-instance p1, Li8/a;

    .line 55
    .line 56
    invoke-direct {p1}, Li8/a;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Ls8/d3;->m:Li8/a;

    .line 60
    .line 61
    new-instance p1, Lx8/c;

    .line 62
    .line 63
    invoke-direct {p1}, Lx8/c;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Ls8/d3;->o:Lx8/c;

    .line 67
    .line 68
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 69
    .line 70
    const/4 p2, 0x1

    .line 71
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 72
    .line 73
    .line 74
    iput-object p1, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 75
    .line 76
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 79
    .line 80
    .line 81
    iput-object p1, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 82
    .line 83
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    iget v0, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/d3;->k:Lg8/r;

    .line 7
    .line 8
    iget-object v1, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    .line 10
    iget-object v2, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    move v4, v3

    .line 14
    :cond_0
    :goto_0
    iget-boolean v5, p0, Ls8/d3;->s:Z

    .line 15
    .line 16
    if-eqz v5, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lu8/d;

    .line 25
    .line 26
    if-eqz v0, :cond_9

    .line 27
    .line 28
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_1
    iget-boolean v5, p0, Ls8/d3;->l:Z

    .line 34
    .line 35
    if-nez v5, :cond_3

    .line 36
    .line 37
    iget-object v5, p0, Ls8/d3;->o:Lx8/c;

    .line 38
    .line 39
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Ljava/lang/Throwable;

    .line 44
    .line 45
    if-eqz v5, :cond_3

    .line 46
    .line 47
    iget-object v1, p0, Ls8/d3;->o:Lx8/c;

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {v1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    iget-object v2, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 57
    .line 58
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Lu8/d;

    .line 63
    .line 64
    if-eqz v2, :cond_2

    .line 65
    .line 66
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    const/4 v6, 0x0

    .line 78
    if-nez v5, :cond_4

    .line 79
    .line 80
    move v5, v3

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    move v5, v6

    .line 83
    :goto_1
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    check-cast v7, Lu8/d;

    .line 88
    .line 89
    if-eqz v7, :cond_5

    .line 90
    .line 91
    invoke-virtual {v7}, Lu8/d;->poll()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v7

    .line 95
    goto :goto_2

    .line 96
    :cond_5
    const/4 v7, 0x0

    .line 97
    :goto_2
    if-nez v7, :cond_6

    .line 98
    .line 99
    move v6, v3

    .line 100
    :cond_6
    if-eqz v5, :cond_8

    .line 101
    .line 102
    if-eqz v6, :cond_8

    .line 103
    .line 104
    iget-object v1, p0, Ls8/d3;->o:Lx8/c;

    .line 105
    .line 106
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 107
    .line 108
    .line 109
    invoke-static {v1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    if-eqz v1, :cond_7

    .line 114
    .line 115
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 116
    .line 117
    .line 118
    goto :goto_3

    .line 119
    :cond_7
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 120
    .line 121
    .line 122
    goto :goto_3

    .line 123
    :cond_8
    if-eqz v6, :cond_a

    .line 124
    .line 125
    neg-int v4, v4

    .line 126
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    if-nez v4, :cond_0

    .line 131
    .line 132
    :cond_9
    :goto_3
    return-void

    .line 133
    :cond_a
    invoke-interface {v0, v7}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    goto :goto_0

    .line 137
    :pswitch_0
    iget-object v0, p0, Ls8/d3;->k:Lg8/r;

    .line 138
    .line 139
    iget-object v1, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 140
    .line 141
    iget-object v2, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 142
    .line 143
    const/4 v3, 0x1

    .line 144
    move v4, v3

    .line 145
    :cond_b
    :goto_4
    iget-boolean v5, p0, Ls8/d3;->s:Z

    .line 146
    .line 147
    if-eqz v5, :cond_c

    .line 148
    .line 149
    iget-object v0, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 150
    .line 151
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Lu8/d;

    .line 156
    .line 157
    if-eqz v0, :cond_14

    .line 158
    .line 159
    invoke-virtual {v0}, Lu8/d;->clear()V

    .line 160
    .line 161
    .line 162
    goto/16 :goto_7

    .line 163
    .line 164
    :cond_c
    iget-boolean v5, p0, Ls8/d3;->l:Z

    .line 165
    .line 166
    if-nez v5, :cond_e

    .line 167
    .line 168
    iget-object v5, p0, Ls8/d3;->o:Lx8/c;

    .line 169
    .line 170
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v5

    .line 174
    check-cast v5, Ljava/lang/Throwable;

    .line 175
    .line 176
    if-eqz v5, :cond_e

    .line 177
    .line 178
    iget-object v1, p0, Ls8/d3;->o:Lx8/c;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    invoke-static {v1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    iget-object v2, p0, Ls8/d3;->q:Ljava/util/concurrent/atomic/AtomicReference;

    .line 188
    .line 189
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v2

    .line 193
    check-cast v2, Lu8/d;

    .line 194
    .line 195
    if-eqz v2, :cond_d

    .line 196
    .line 197
    invoke-virtual {v2}, Lu8/d;->clear()V

    .line 198
    .line 199
    .line 200
    :cond_d
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 201
    .line 202
    .line 203
    goto :goto_7

    .line 204
    :cond_e
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    const/4 v6, 0x0

    .line 209
    if-nez v5, :cond_f

    .line 210
    .line 211
    move v5, v3

    .line 212
    goto :goto_5

    .line 213
    :cond_f
    move v5, v6

    .line 214
    :goto_5
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v7

    .line 218
    check-cast v7, Lu8/d;

    .line 219
    .line 220
    if-eqz v7, :cond_10

    .line 221
    .line 222
    invoke-virtual {v7}, Lu8/d;->poll()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v7

    .line 226
    goto :goto_6

    .line 227
    :cond_10
    const/4 v7, 0x0

    .line 228
    :goto_6
    if-nez v7, :cond_11

    .line 229
    .line 230
    move v6, v3

    .line 231
    :cond_11
    if-eqz v5, :cond_13

    .line 232
    .line 233
    if-eqz v6, :cond_13

    .line 234
    .line 235
    iget-object v1, p0, Ls8/d3;->o:Lx8/c;

    .line 236
    .line 237
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 238
    .line 239
    .line 240
    invoke-static {v1}, Lx8/h;->b(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    if-eqz v1, :cond_12

    .line 245
    .line 246
    invoke-interface {v0, v1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 247
    .line 248
    .line 249
    goto :goto_7

    .line 250
    :cond_12
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 251
    .line 252
    .line 253
    goto :goto_7

    .line 254
    :cond_13
    if-eqz v6, :cond_15

    .line 255
    .line 256
    neg-int v4, v4

    .line 257
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    if-nez v4, :cond_b

    .line 262
    .line 263
    :cond_14
    :goto_7
    return-void

    .line 264
    :cond_15
    invoke-interface {v0, v7}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 265
    .line 266
    .line 267
    goto :goto_4

    .line 268
    nop

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Ls8/d3;->s:Z

    .line 8
    .line 9
    iget-object v0, p0, Ls8/d3;->r:Li8/b;

    .line 10
    .line 11
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Ls8/d3;->m:Li8/a;

    .line 15
    .line 16
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, p0, Ls8/d3;->s:Z

    .line 22
    .line 23
    iget-object v0, p0, Ls8/d3;->r:Li8/b;

    .line 24
    .line 25
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ls8/d3;->m:Li8/a;

    .line 29
    .line 30
    invoke-virtual {v0}, Li8/a;->dispose()V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onComplete()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Ls8/d3;->a()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :pswitch_0
    iget-object v0, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Ls8/d3;->a()V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ls8/d3;->o:Lx8/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget-boolean p1, p0, Ls8/d3;->l:Z

    .line 23
    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Ls8/d3;->m:Li8/a;

    .line 27
    .line 28
    invoke-virtual {p1}, Li8/a;->dispose()V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p0}, Ls8/d3;->a()V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    :cond_2
    :goto_0
    return-void

    .line 45
    :pswitch_0
    iget-object v0, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Ls8/d3;->o:Lx8/c;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    invoke-static {v0, p1}, Lx8/h;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_4

    .line 60
    .line 61
    iget-boolean p1, p0, Ls8/d3;->l:Z

    .line 62
    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    iget-object p1, p0, Ls8/d3;->m:Li8/a;

    .line 66
    .line 67
    invoke-virtual {p1}, Li8/a;->dispose()V

    .line 68
    .line 69
    .line 70
    :cond_3
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-nez p1, :cond_5

    .line 75
    .line 76
    invoke-virtual {p0}, Ls8/d3;->a()V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    :cond_5
    :goto_1
    return-void

    .line 84
    nop

    .line 85
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Ls8/d3;->p:Lk8/n;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    const-string v0, "The mapper returned a null SingleSource"

    .line 13
    .line 14
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    check-cast p1, Lg8/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    iget-object v0, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 22
    .line 23
    .line 24
    new-instance v0, Ls8/y2;

    .line 25
    .line 26
    const/4 v1, 0x3

    .line 27
    invoke-direct {v0, p0, v1}, Ls8/y2;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 28
    .line 29
    .line 30
    iget-boolean v1, p0, Ls8/d3;->s:Z

    .line 31
    .line 32
    if-nez v1, :cond_0

    .line 33
    .line 34
    iget-object v1, p0, Ls8/d3;->m:Li8/a;

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Li8/a;->a(Li8/b;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    check-cast p1, Lg8/w;

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lg8/w;->b(Lg8/x;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p1

    .line 49
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    iget-object v0, p0, Ls8/d3;->r:Li8/b;

    .line 53
    .line 54
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Ls8/d3;->onError(Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_0
    :goto_0
    return-void

    .line 61
    :pswitch_0
    :try_start_1
    iget-object v0, p0, Ls8/d3;->p:Lk8/n;

    .line 62
    .line 63
    invoke-interface {v0, p1}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const-string v0, "The mapper returned a null MaybeSource"

    .line 68
    .line 69
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    check-cast p1, Lg8/j;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 73
    .line 74
    iget-object v0, p0, Ls8/d3;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 77
    .line 78
    .line 79
    new-instance v0, Ls8/y2;

    .line 80
    .line 81
    const/4 v1, 0x2

    .line 82
    invoke-direct {v0, p0, v1}, Ls8/y2;-><init>(Ljava/util/concurrent/atomic/AtomicInteger;I)V

    .line 83
    .line 84
    .line 85
    iget-boolean v1, p0, Ls8/d3;->s:Z

    .line 86
    .line 87
    if-nez v1, :cond_1

    .line 88
    .line 89
    iget-object v1, p0, Ls8/d3;->m:Li8/a;

    .line 90
    .line 91
    invoke-virtual {v1, v0}, Li8/a;->a(Li8/b;)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_1

    .line 96
    .line 97
    check-cast p1, Lg8/h;

    .line 98
    .line 99
    invoke-virtual {p1, v0}, Lg8/h;->b(Lg8/i;)V

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catchall_1
    move-exception p1

    .line 104
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 105
    .line 106
    .line 107
    iget-object v0, p0, Ls8/d3;->r:Li8/b;

    .line 108
    .line 109
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, p1}, Ls8/d3;->onError(Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    :cond_1
    :goto_1
    return-void

    .line 116
    nop

    .line 117
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final onSubscribe(Li8/b;)V
    .locals 1

    .line 1
    iget v0, p0, Ls8/d3;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/d3;->r:Li8/b;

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
    iput-object p1, p0, Ls8/d3;->r:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/d3;->k:Lg8/r;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void

    .line 22
    :pswitch_0
    iget-object v0, p0, Ls8/d3;->r:Li8/b;

    .line 23
    .line 24
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    iput-object p1, p0, Ls8/d3;->r:Li8/b;

    .line 31
    .line 32
    iget-object p1, p0, Ls8/d3;->k:Lg8/r;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
