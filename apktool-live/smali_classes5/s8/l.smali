.class public final Ls8/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/r;
.implements Li8/b;


# instance fields
.field public final synthetic j:I

.field public final k:Lg8/r;

.field public final l:Lk8/o;

.field public m:Li8/b;

.field public n:Z


# direct methods
.method public synthetic constructor <init>(Lg8/r;Lk8/o;I)V
    .locals 0

    .line 1
    iput p3, p0, Ls8/l;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Ls8/l;->k:Lg8/r;

    .line 4
    .line 5
    iput-object p2, p0, Ls8/l;->l:Lk8/o;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget v0, p0, Ls8/l;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 7
    .line 8
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 13
    .line 14
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_1
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 19
    .line 20
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :pswitch_2
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 25
    .line 26
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_3
    iget-object v0, p0, Ls8/l;->m:Li8/b;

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
    .locals 2

    .line 1
    iget v0, p0, Ls8/l;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/l;->n:Z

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
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 13
    .line 14
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 15
    .line 16
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void

    .line 20
    :pswitch_0
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 21
    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 26
    .line 27
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 28
    .line 29
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-void

    .line 33
    :pswitch_1
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 34
    .line 35
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_2
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 40
    .line 41
    if-nez v0, :cond_2

    .line 42
    .line 43
    const/4 v0, 0x1

    .line 44
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 45
    .line 46
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 47
    .line 48
    iget-object v1, p0, Ls8/l;->k:Lg8/r;

    .line 49
    .line 50
    invoke-interface {v1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void

    .line 57
    :pswitch_3
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 58
    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    const/4 v0, 0x1

    .line 63
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 64
    .line 65
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 66
    .line 67
    iget-object v1, p0, Ls8/l;->k:Lg8/r;

    .line 68
    .line 69
    invoke-interface {v1, v0}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 73
    .line 74
    .line 75
    :goto_1
    return-void

    .line 76
    nop

    .line 77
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
    iget v0, p0, Ls8/l;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/l;->n:Z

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
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 16
    .line 17
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void

    .line 23
    :pswitch_0
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 29
    .line 30
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_1
    return-void

    .line 40
    :pswitch_1
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_2
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    const/4 v0, 0x1

    .line 55
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 56
    .line 57
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 58
    .line 59
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    :goto_2
    return-void

    .line 63
    :pswitch_3
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 64
    .line 65
    if-eqz v0, :cond_3

    .line 66
    .line 67
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    const/4 v0, 0x1

    .line 72
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 73
    .line 74
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 75
    .line 76
    invoke-interface {v0, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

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
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final onNext(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Ls8/l;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    iget-object v0, p0, Ls8/l;->l:Lk8/o;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    iget-object v1, p0, Ls8/l;->k:Lg8/r;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Ls8/l;->n:Z

    .line 23
    .line 24
    iget-object p1, p0, Ls8/l;->m:Li8/b;

    .line 25
    .line 26
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 27
    .line 28
    .line 29
    invoke-interface {v1}, Lg8/r;->onComplete()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p1

    .line 38
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 42
    .line 43
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, p1}, Ls8/l;->onError(Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    return-void

    .line 50
    :pswitch_0
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 51
    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 55
    .line 56
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :try_start_1
    iget-object v1, p0, Ls8/l;->l:Lk8/o;

    .line 60
    .line 61
    invoke-interface {v1, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 65
    if-eqz p1, :cond_2

    .line 66
    .line 67
    const/4 p1, 0x1

    .line 68
    iput-boolean p1, p0, Ls8/l;->n:Z

    .line 69
    .line 70
    iget-object p1, p0, Ls8/l;->m:Li8/b;

    .line 71
    .line 72
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 73
    .line 74
    .line 75
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_1
    move-exception p1

    .line 80
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 81
    .line 82
    .line 83
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 84
    .line 85
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p0, p1}, Ls8/l;->onError(Ljava/lang/Throwable;)V

    .line 89
    .line 90
    .line 91
    :cond_2
    :goto_1
    return-void

    .line 92
    :pswitch_1
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 93
    .line 94
    iget-object v1, p0, Ls8/l;->k:Lg8/r;

    .line 95
    .line 96
    if-eqz v0, :cond_3

    .line 97
    .line 98
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_3
    :try_start_2
    iget-object v0, p0, Ls8/l;->l:Lk8/o;

    .line 103
    .line 104
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 108
    if-nez v0, :cond_4

    .line 109
    .line 110
    const/4 v0, 0x1

    .line 111
    iput-boolean v0, p0, Ls8/l;->n:Z

    .line 112
    .line 113
    invoke-interface {v1, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    goto :goto_2

    .line 117
    :catchall_2
    move-exception p1

    .line 118
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 122
    .line 123
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 124
    .line 125
    .line 126
    invoke-interface {v1, p1}, Lg8/r;->onError(Ljava/lang/Throwable;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    :goto_2
    return-void

    .line 130
    :pswitch_2
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 131
    .line 132
    if-eqz v0, :cond_5

    .line 133
    .line 134
    goto :goto_3

    .line 135
    :cond_5
    :try_start_3
    iget-object v0, p0, Ls8/l;->l:Lk8/o;

    .line 136
    .line 137
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 141
    if-eqz p1, :cond_6

    .line 142
    .line 143
    const/4 p1, 0x1

    .line 144
    iput-boolean p1, p0, Ls8/l;->n:Z

    .line 145
    .line 146
    iget-object p1, p0, Ls8/l;->m:Li8/b;

    .line 147
    .line 148
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 149
    .line 150
    .line 151
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 152
    .line 153
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 154
    .line 155
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :catchall_3
    move-exception p1

    .line 163
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 167
    .line 168
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p0, p1}, Ls8/l;->onError(Ljava/lang/Throwable;)V

    .line 172
    .line 173
    .line 174
    :cond_6
    :goto_3
    return-void

    .line 175
    :pswitch_3
    iget-boolean v0, p0, Ls8/l;->n:Z

    .line 176
    .line 177
    if-eqz v0, :cond_7

    .line 178
    .line 179
    goto :goto_4

    .line 180
    :cond_7
    :try_start_4
    iget-object v0, p0, Ls8/l;->l:Lk8/o;

    .line 181
    .line 182
    invoke-interface {v0, p1}, Lk8/o;->test(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 186
    if-nez p1, :cond_8

    .line 187
    .line 188
    const/4 p1, 0x1

    .line 189
    iput-boolean p1, p0, Ls8/l;->n:Z

    .line 190
    .line 191
    iget-object p1, p0, Ls8/l;->m:Li8/b;

    .line 192
    .line 193
    invoke-interface {p1}, Li8/b;->dispose()V

    .line 194
    .line 195
    .line 196
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 197
    .line 198
    iget-object v0, p0, Ls8/l;->k:Lg8/r;

    .line 199
    .line 200
    invoke-interface {v0, p1}, Lg8/r;->onNext(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    invoke-interface {v0}, Lg8/r;->onComplete()V

    .line 204
    .line 205
    .line 206
    goto :goto_4

    .line 207
    :catchall_4
    move-exception p1

    .line 208
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 209
    .line 210
    .line 211
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 212
    .line 213
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, p1}, Ls8/l;->onError(Ljava/lang/Throwable;)V

    .line 217
    .line 218
    .line 219
    :cond_8
    :goto_4
    return-void

    .line 220
    nop

    .line 221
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
    iget v0, p0, Ls8/l;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ls8/l;->m:Li8/b;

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
    iput-object p1, p0, Ls8/l;->m:Li8/b;

    .line 15
    .line 16
    iget-object p1, p0, Ls8/l;->k:Lg8/r;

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
    iget-object v0, p0, Ls8/l;->m:Li8/b;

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
    iput-object p1, p0, Ls8/l;->m:Li8/b;

    .line 31
    .line 32
    iget-object p1, p0, Ls8/l;->k:Lg8/r;

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    :pswitch_1
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 39
    .line 40
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_2

    .line 45
    .line 46
    iput-object p1, p0, Ls8/l;->m:Li8/b;

    .line 47
    .line 48
    iget-object p1, p0, Ls8/l;->k:Lg8/r;

    .line 49
    .line 50
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void

    .line 54
    :pswitch_2
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 55
    .line 56
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    iput-object p1, p0, Ls8/l;->m:Li8/b;

    .line 63
    .line 64
    iget-object p1, p0, Ls8/l;->k:Lg8/r;

    .line 65
    .line 66
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 67
    .line 68
    .line 69
    :cond_3
    return-void

    .line 70
    :pswitch_3
    iget-object v0, p0, Ls8/l;->m:Li8/b;

    .line 71
    .line 72
    invoke-static {v0, p1}, Ll8/c;->f(Li8/b;Li8/b;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_4

    .line 77
    .line 78
    iput-object p1, p0, Ls8/l;->m:Li8/b;

    .line 79
    .line 80
    iget-object p1, p0, Ls8/l;->k:Lg8/r;

    .line 81
    .line 82
    invoke-interface {p1, p0}, Lg8/r;->onSubscribe(Li8/b;)V

    .line 83
    .line 84
    .line 85
    :cond_4
    return-void

    .line 86
    nop

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
