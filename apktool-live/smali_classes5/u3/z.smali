.class public final Lu3/z;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final k:Ljava/lang/Object;

.field public final l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lu3/z;->j:I

    iput-object p2, p0, Lu3/z;->l:Ljava/lang/Object;

    iput-object p3, p0, Lu3/z;->k:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lu3/f0;Lu3/y;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lu3/z;->j:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lu3/z;->l:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, Lu3/z;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Ls0/b0;->a()Ls0/b0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lf1/q;->a()V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Ls0/b0;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Ly0/e;

    .line 25
    .line 26
    iget-object v0, v0, Ly0/e;->k:Ly0/f;

    .line 27
    .line 28
    iput-boolean v1, v0, Ly0/f;->k:Z

    .line 29
    .line 30
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Ly0/e;

    .line 33
    .line 34
    iget-object v0, v0, Ly0/e;->j:Landroid/view/View;

    .line 35
    .line 36
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v1, Ly0/e;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v0, Ly0/e;

    .line 50
    .line 51
    iget-object v0, v0, Ly0/e;->k:Ly0/f;

    .line 52
    .line 53
    iget-object v0, v0, Ly0/f;->j:Ljava/util/Set;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_0
    iget-object v0, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v0, Lv8/u;

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    iput-boolean v1, v0, Lv8/u;->m:Z

    .line 65
    .line 66
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast v0, Lv8/v;

    .line 69
    .line 70
    iget-object v0, v0, Lv8/v;->j:Ljava/util/concurrent/PriorityBlockingQueue;

    .line 71
    .line 72
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v1, Lv8/u;

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/util/concurrent/PriorityBlockingQueue;->remove(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :pswitch_1
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ls8/fa;

    .line 83
    .line 84
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 85
    .line 86
    check-cast v1, Lc9/f;

    .line 87
    .line 88
    iget-object v2, v0, Lo8/p;->l:Ln8/e;

    .line 89
    .line 90
    new-instance v3, Ls8/ea;

    .line 91
    .line 92
    const/4 v4, 0x0

    .line 93
    invoke-direct {v3, v1, v4}, Ls8/ea;-><init>(Lc9/f;Z)V

    .line 94
    .line 95
    .line 96
    invoke-interface {v2, v3}, Ln8/f;->offer(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0}, Lo8/p;->m0()Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-eqz v1, :cond_0

    .line 104
    .line 105
    invoke-virtual {v0}, Ls8/fa;->q0()V

    .line 106
    .line 107
    .line 108
    :cond_0
    return-void

    .line 109
    :pswitch_2
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast v0, Ls8/d8;

    .line 112
    .line 113
    iget-object v0, v0, Ls8/a;->j:Ljava/lang/Object;

    .line 114
    .line 115
    check-cast v0, Lg8/p;

    .line 116
    .line 117
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 118
    .line 119
    check-cast v1, Ls8/p5;

    .line 120
    .line 121
    invoke-interface {v0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :pswitch_3
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v0, Ls8/s1;

    .line 128
    .line 129
    iget-object v0, v0, Ls8/s1;->j:Lg8/r;

    .line 130
    .line 131
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 132
    .line 133
    invoke-interface {v0, v1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :pswitch_4
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 138
    .line 139
    check-cast v0, Lo0/c;

    .line 140
    .line 141
    iget-boolean v1, v0, Lo0/c;->m:Z

    .line 142
    .line 143
    if-eqz v1, :cond_1

    .line 144
    .line 145
    new-instance v1, Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 146
    .line 147
    invoke-direct {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>()V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->detectNetwork()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->penaltyDeath()Landroid/os/StrictMode$ThreadPolicy$Builder;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    invoke-virtual {v1}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-static {v1}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    .line 163
    .line 164
    .line 165
    :cond_1
    :try_start_0
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 166
    .line 167
    check-cast v1, Ljava/lang/Runnable;

    .line 168
    .line 169
    invoke-interface {v1}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 170
    .line 171
    .line 172
    goto :goto_0

    .line 173
    :catchall_0
    move-exception v1

    .line 174
    iget-object v0, v0, Lo0/c;->l:Lo0/d;

    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    const/4 v0, 0x6

    .line 180
    const-string v2, "GlideExecutor"

    .line 181
    .line 182
    invoke-static {v2, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    if-eqz v0, :cond_2

    .line 187
    .line 188
    const-string v0, "Request threw uncaught throwable"

    .line 189
    .line 190
    invoke-static {v2, v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 191
    .line 192
    .line 193
    :cond_2
    :goto_0
    return-void

    .line 194
    :pswitch_5
    iget-object v0, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 195
    .line 196
    check-cast v0, Lu3/y;

    .line 197
    .line 198
    iget-object v1, p0, Lu3/z;->k:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v1, Ljava/util/concurrent/Future;

    .line 201
    .line 202
    instance-of v2, v1, Lv3/a;

    .line 203
    .line 204
    if-eqz v2, :cond_3

    .line 205
    .line 206
    move-object v2, v1

    .line 207
    check-cast v2, Lv3/a;

    .line 208
    .line 209
    invoke-virtual {v2}, Lv3/a;->a()Ljava/lang/Throwable;

    .line 210
    .line 211
    .line 212
    move-result-object v2

    .line 213
    if-eqz v2, :cond_3

    .line 214
    .line 215
    invoke-interface {v0, v2}, Lu3/y;->onFailure(Ljava/lang/Throwable;)V

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_3
    :try_start_1
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 220
    .line 221
    .line 222
    move-result v2

    .line 223
    const-string v3, "Future was expected to be done: %s"
    :try_end_1
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 224
    .line 225
    if-eqz v2, :cond_6

    .line 226
    .line 227
    const/4 v2, 0x0

    .line 228
    :goto_1
    :try_start_2
    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 232
    if-eqz v2, :cond_4

    .line 233
    .line 234
    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V
    :try_end_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 239
    .line 240
    .line 241
    :cond_4
    invoke-interface {v0, v1}, Lu3/y;->onSuccess(Ljava/lang/Object;)V

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :catchall_1
    move-exception v1

    .line 246
    if-eqz v2, :cond_5

    .line 247
    .line 248
    :try_start_4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 249
    .line 250
    .line 251
    move-result-object v2

    .line 252
    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    .line 253
    .line 254
    .line 255
    :cond_5
    throw v1

    .line 256
    :catch_0
    const/4 v2, 0x1

    .line 257
    goto :goto_1

    .line 258
    :cond_6
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 259
    .line 260
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 261
    .line 262
    .line 263
    move-result-object v1

    .line 264
    invoke-static {v3, v1}, Lea/f0;->K(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw v2
    :try_end_4
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 272
    :catchall_2
    move-exception v1

    .line 273
    invoke-interface {v0, v1}, Lu3/y;->onFailure(Ljava/lang/Throwable;)V

    .line 274
    .line 275
    .line 276
    goto :goto_2

    .line 277
    :catch_1
    move-exception v1

    .line 278
    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 279
    .line 280
    .line 281
    move-result-object v1

    .line 282
    invoke-interface {v0, v1}, Lu3/y;->onFailure(Ljava/lang/Throwable;)V

    .line 283
    .line 284
    .line 285
    :goto_2
    return-void

    .line 286
    nop

    .line 287
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget v0, p0, Lu3/z;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :pswitch_0
    new-instance v0, Ll0/h;

    .line 12
    .line 13
    const-class v1, Lu3/z;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Ll0/h;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object v1, p0, Lu3/z;->l:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, Lu3/y;

    .line 25
    .line 26
    new-instance v2, Ld0/c;

    .line 27
    .line 28
    const/16 v3, 0x10

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    invoke-direct {v2, v3, v4}, Ld0/c;-><init>(IZ)V

    .line 32
    .line 33
    .line 34
    iget-object v3, v0, Ll0/h;->m:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v3, Ld0/c;

    .line 37
    .line 38
    iput-object v2, v3, Ld0/c;->l:Ljava/lang/Object;

    .line 39
    .line 40
    iput-object v2, v0, Ll0/h;->m:Ljava/lang/Object;

    .line 41
    .line 42
    iput-object v1, v2, Ld0/c;->k:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {v0}, Ll0/h;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
