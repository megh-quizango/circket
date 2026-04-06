.class public Li0/f;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Li0/b;


# instance fields
.field public a:[I

.field public final b:[I

.field public final c:Li0/a;

.field public d:Ljava/nio/ByteBuffer;

.field public e:[B

.field public f:[S

.field public g:[B

.field public h:[B

.field public i:[B

.field public final j:[I

.field public k:I

.field public l:Li0/d;

.field public m:Landroid/graphics/Bitmap;

.field public final n:Z

.field public o:I

.field public final p:I

.field public final q:I

.field public final r:I

.field public s:Ljava/lang/Boolean;

.field public t:Landroid/graphics/Bitmap$Config;


# direct methods
.method public constructor <init>(Li0/a;)V
    .locals 1
    .param p1    # Li0/a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x100

    .line 32
    new-array v0, v0, [I

    iput-object v0, p0, Li0/f;->b:[I

    .line 33
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    iput-object v0, p0, Li0/f;->t:Landroid/graphics/Bitmap$Config;

    .line 34
    iput-object p1, p0, Li0/f;->c:Li0/a;

    .line 35
    new-instance p1, Li0/d;

    invoke-direct {p1}, Li0/d;-><init>()V

    iput-object p1, p0, Li0/f;->l:Li0/d;

    return-void
.end method

.method public constructor <init>(Li0/a;Li0/d;Ljava/nio/ByteBuffer;)V
    .locals 1
    .param p1    # Li0/a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    const/4 v0, 0x1

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Li0/f;-><init>(Li0/a;Li0/d;Ljava/nio/ByteBuffer;I)V

    return-void
.end method

.method public constructor <init>(Li0/a;Li0/d;Ljava/nio/ByteBuffer;I)V
    .locals 3
    .param p1    # Li0/a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1}, Li0/f;-><init>(Li0/a;)V

    .line 3
    const-string p1, "Sample size must be >=0, not: "

    monitor-enter p0

    if-lez p4, :cond_4

    .line 4
    :try_start_0
    invoke-static {p4}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result p1

    const/4 p4, 0x0

    .line 5
    iput p4, p0, Li0/f;->o:I

    .line 6
    iput-object p2, p0, Li0/f;->l:Li0/d;

    const/4 v0, -0x1

    .line 7
    iput v0, p0, Li0/f;->k:I

    .line 8
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    move-result-object p3

    iput-object p3, p0, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 9
    invoke-virtual {p3, p4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 10
    iget-object p3, p0, Li0/f;->d:Ljava/nio/ByteBuffer;

    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p3, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 11
    iput-boolean p4, p0, Li0/f;->n:Z

    .line 12
    iget-object p3, p2, Li0/d;->e:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result v0

    :cond_0
    if-ge p4, v0, :cond_1

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 p4, p4, 0x1

    check-cast v1, Li0/c;

    .line 13
    iget v1, v1, Li0/c;->g:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    const/4 p3, 0x1

    .line 14
    iput-boolean p3, p0, Li0/f;->n:Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    .line 15
    :cond_1
    :goto_0
    iput p1, p0, Li0/f;->p:I

    .line 16
    iget p3, p2, Li0/d;->f:I

    div-int p4, p3, p1

    iput p4, p0, Li0/f;->r:I

    .line 17
    iget p2, p2, Li0/d;->g:I

    div-int p1, p2, p1

    iput p1, p0, Li0/f;->q:I

    .line 18
    iget-object p1, p0, Li0/f;->c:Li0/a;

    mul-int/2addr p3, p2

    check-cast p1, Lw0/b;

    .line 19
    iget-object p1, p1, Lw0/b;->b:Lm0/b;

    if-nez p1, :cond_2

    .line 20
    new-array p1, p3, [B

    goto :goto_1

    .line 21
    :cond_2
    const-class p2, [B

    check-cast p1, Lm0/k;

    invoke-virtual {p1, p2, p3}, Lm0/k;->c(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    .line 22
    :goto_1
    iput-object p1, p0, Li0/f;->i:[B

    .line 23
    iget-object p1, p0, Li0/f;->c:Li0/a;

    iget p2, p0, Li0/f;->r:I

    iget p3, p0, Li0/f;->q:I

    mul-int/2addr p2, p3

    check-cast p1, Lw0/b;

    .line 24
    iget-object p1, p1, Lw0/b;->b:Lm0/b;

    if-nez p1, :cond_3

    .line 25
    new-array p1, p2, [I

    goto :goto_2

    .line 26
    :cond_3
    const-class p3, [I

    check-cast p1, Lm0/k;

    invoke-virtual {p1, p3, p2}, Lm0/k;->c(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [I

    .line 27
    :goto_2
    iput-object p1, p0, Li0/f;->j:[I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    monitor-exit p0

    return-void

    .line 29
    :cond_4
    :try_start_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 30
    :goto_3
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method


# virtual methods
.method public final a()Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    iget-object v0, p0, Li0/f;->s:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Li0/f;->t:Landroid/graphics/Bitmap$Config;

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 16
    .line 17
    :goto_1
    iget-object v1, p0, Li0/f;->c:Li0/a;

    .line 18
    .line 19
    check-cast v1, Lw0/b;

    .line 20
    .line 21
    iget-object v1, v1, Lw0/b;->a:Lm0/d;

    .line 22
    .line 23
    iget v2, p0, Li0/f;->r:I

    .line 24
    .line 25
    iget v3, p0, Li0/f;->q:I

    .line 26
    .line 27
    invoke-interface {v1, v2, v3, v0}, Lm0/d;->a(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-virtual {v0, v1}, Landroid/graphics/Bitmap;->setHasAlpha(Z)V

    .line 33
    .line 34
    .line 35
    return-object v0
.end method

.method public final declared-synchronized b()Landroid/graphics/Bitmap;
    .locals 9

    .line 1
    const-string v0, "Unable to decode frame, status="

    .line 2
    .line 3
    const-string v1, "No valid color table found for frame #"

    .line 4
    .line 5
    const-string v2, "Unable to decode frame, frameCount="

    .line 6
    .line 7
    monitor-enter p0

    .line 8
    :try_start_0
    iget-object v3, p0, Li0/f;->l:Li0/d;

    .line 9
    .line 10
    iget v3, v3, Li0/d;->c:I

    .line 11
    .line 12
    const/4 v4, 0x3

    .line 13
    const/4 v5, 0x1

    .line 14
    if-lez v3, :cond_0

    .line 15
    .line 16
    iget v3, p0, Li0/f;->k:I

    .line 17
    .line 18
    if-gez v3, :cond_2

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    goto/16 :goto_5

    .line 23
    .line 24
    :cond_0
    :goto_0
    const-string v3, "f"

    .line 25
    .line 26
    invoke-static {v3, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_1

    .line 31
    .line 32
    const-string v3, "f"

    .line 33
    .line 34
    new-instance v6, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v2, p0, Li0/f;->l:Li0/d;

    .line 40
    .line 41
    iget v2, v2, Li0/d;->c:I

    .line 42
    .line 43
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v2, ", framePointer="

    .line 47
    .line 48
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    iget v2, p0, Li0/f;->k:I

    .line 52
    .line 53
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-static {v3, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    :cond_1
    iput v5, p0, Li0/f;->o:I

    .line 64
    .line 65
    :cond_2
    iget v2, p0, Li0/f;->o:I

    .line 66
    .line 67
    const/4 v3, 0x0

    .line 68
    if-eq v2, v5, :cond_b

    .line 69
    .line 70
    const/4 v6, 0x2

    .line 71
    if-ne v2, v6, :cond_3

    .line 72
    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_3
    const/4 v0, 0x0

    .line 76
    iput v0, p0, Li0/f;->o:I

    .line 77
    .line 78
    iget-object v2, p0, Li0/f;->e:[B

    .line 79
    .line 80
    if-nez v2, :cond_5

    .line 81
    .line 82
    iget-object v2, p0, Li0/f;->c:Li0/a;

    .line 83
    .line 84
    check-cast v2, Lw0/b;

    .line 85
    .line 86
    iget-object v2, v2, Lw0/b;->b:Lm0/b;

    .line 87
    .line 88
    const/16 v7, 0xff

    .line 89
    .line 90
    if-nez v2, :cond_4

    .line 91
    .line 92
    new-array v2, v7, [B

    .line 93
    .line 94
    goto :goto_1

    .line 95
    :cond_4
    const-class v8, [B

    .line 96
    .line 97
    check-cast v2, Lm0/k;

    .line 98
    .line 99
    invoke-virtual {v2, v8, v7}, Lm0/k;->c(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    check-cast v2, [B

    .line 104
    .line 105
    :goto_1
    iput-object v2, p0, Li0/f;->e:[B

    .line 106
    .line 107
    :cond_5
    iget-object v2, p0, Li0/f;->l:Li0/d;

    .line 108
    .line 109
    iget-object v2, v2, Li0/d;->e:Ljava/util/ArrayList;

    .line 110
    .line 111
    iget v7, p0, Li0/f;->k:I

    .line 112
    .line 113
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v2

    .line 117
    check-cast v2, Li0/c;

    .line 118
    .line 119
    iget v7, p0, Li0/f;->k:I

    .line 120
    .line 121
    sub-int/2addr v7, v5

    .line 122
    if-ltz v7, :cond_6

    .line 123
    .line 124
    iget-object v8, p0, Li0/f;->l:Li0/d;

    .line 125
    .line 126
    iget-object v8, v8, Li0/d;->e:Ljava/util/ArrayList;

    .line 127
    .line 128
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    check-cast v7, Li0/c;

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_6
    move-object v7, v3

    .line 136
    :goto_2
    iget-object v8, v2, Li0/c;->k:[I

    .line 137
    .line 138
    if-eqz v8, :cond_7

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_7
    iget-object v8, p0, Li0/f;->l:Li0/d;

    .line 142
    .line 143
    iget-object v8, v8, Li0/d;->a:[I

    .line 144
    .line 145
    :goto_3
    iput-object v8, p0, Li0/f;->a:[I

    .line 146
    .line 147
    if-nez v8, :cond_9

    .line 148
    .line 149
    const-string v0, "f"

    .line 150
    .line 151
    invoke-static {v0, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    if-eqz v0, :cond_8

    .line 156
    .line 157
    const-string v0, "f"

    .line 158
    .line 159
    new-instance v2, Ljava/lang/StringBuilder;

    .line 160
    .line 161
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iget v1, p0, Li0/f;->k:I

    .line 165
    .line 166
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    :cond_8
    iput v5, p0, Li0/f;->o:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 177
    .line 178
    monitor-exit p0

    .line 179
    return-object v3

    .line 180
    :cond_9
    :try_start_1
    iget-boolean v1, v2, Li0/c;->f:Z

    .line 181
    .line 182
    if-eqz v1, :cond_a

    .line 183
    .line 184
    iget-object v1, p0, Li0/f;->b:[I

    .line 185
    .line 186
    array-length v3, v8

    .line 187
    invoke-static {v8, v0, v1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 188
    .line 189
    .line 190
    iget-object v1, p0, Li0/f;->b:[I

    .line 191
    .line 192
    iput-object v1, p0, Li0/f;->a:[I

    .line 193
    .line 194
    iget v3, v2, Li0/c;->h:I

    .line 195
    .line 196
    aput v0, v1, v3

    .line 197
    .line 198
    iget v0, v2, Li0/c;->g:I

    .line 199
    .line 200
    if-ne v0, v6, :cond_a

    .line 201
    .line 202
    iget v0, p0, Li0/f;->k:I

    .line 203
    .line 204
    if-nez v0, :cond_a

    .line 205
    .line 206
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 207
    .line 208
    iput-object v0, p0, Li0/f;->s:Ljava/lang/Boolean;

    .line 209
    .line 210
    :cond_a
    invoke-virtual {p0, v2, v7}, Li0/f;->d(Li0/c;Li0/c;)Landroid/graphics/Bitmap;

    .line 211
    .line 212
    .line 213
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 214
    monitor-exit p0

    .line 215
    return-object v0

    .line 216
    :cond_b
    :goto_4
    :try_start_2
    const-string v1, "f"

    .line 217
    .line 218
    invoke-static {v1, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 219
    .line 220
    .line 221
    move-result v1

    .line 222
    if-eqz v1, :cond_c

    .line 223
    .line 224
    const-string v1, "f"

    .line 225
    .line 226
    new-instance v2, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    iget v0, p0, Li0/f;->o:I

    .line 232
    .line 233
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v0

    .line 240
    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 241
    .line 242
    .line 243
    :cond_c
    monitor-exit p0

    .line 244
    return-object v3

    .line 245
    :goto_5
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 246
    throw v0
.end method

.method public final c(Landroid/graphics/Bitmap$Config;)V
    .locals 5

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    sget-object v1, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 6
    .line 7
    if-ne p1, v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    new-instance v3, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v4, "Unsupported format: "

    .line 15
    .line 16
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p1, ", must be one of "

    .line 23
    .line 24
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string p1, " or "

    .line 31
    .line 32
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-direct {v2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v2

    .line 46
    :cond_1
    :goto_0
    iput-object p1, p0, Li0/f;->t:Landroid/graphics/Bitmap$Config;

    .line 47
    .line 48
    return-void
.end method

.method public final d(Li0/c;Li0/c;)Landroid/graphics/Bitmap;
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    iget-object v3, v0, Li0/f;->c:Li0/a;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    iget-object v6, v0, Li0/f;->j:[I

    .line 11
    .line 12
    if-nez v2, :cond_1

    .line 13
    .line 14
    iget-object v5, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    if-eqz v5, :cond_0

    .line 17
    .line 18
    move-object v7, v3

    .line 19
    check-cast v7, Lw0/b;

    .line 20
    .line 21
    iget-object v7, v7, Lw0/b;->a:Lm0/d;

    .line 22
    .line 23
    invoke-interface {v7, v5}, Lm0/d;->b(Landroid/graphics/Bitmap;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    const/4 v5, 0x0

    .line 27
    iput-object v5, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 28
    .line 29
    invoke-static {v6, v4}, Ljava/util/Arrays;->fill([II)V

    .line 30
    .line 31
    .line 32
    :cond_1
    const/4 v13, 0x3

    .line 33
    if-eqz v2, :cond_2

    .line 34
    .line 35
    iget v5, v2, Li0/c;->g:I

    .line 36
    .line 37
    if-ne v5, v13, :cond_2

    .line 38
    .line 39
    iget-object v5, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 40
    .line 41
    if-nez v5, :cond_2

    .line 42
    .line 43
    invoke-static {v6, v4}, Ljava/util/Arrays;->fill([II)V

    .line 44
    .line 45
    .line 46
    :cond_2
    const/4 v14, 0x2

    .line 47
    if-eqz v2, :cond_7

    .line 48
    .line 49
    iget v5, v2, Li0/c;->g:I

    .line 50
    .line 51
    if-lez v5, :cond_7

    .line 52
    .line 53
    if-ne v5, v14, :cond_6

    .line 54
    .line 55
    iget-boolean v5, v1, Li0/c;->f:Z

    .line 56
    .line 57
    if-nez v5, :cond_3

    .line 58
    .line 59
    iget-object v5, v0, Li0/f;->l:Li0/d;

    .line 60
    .line 61
    iget v7, v5, Li0/d;->k:I

    .line 62
    .line 63
    iget-object v8, v1, Li0/c;->k:[I

    .line 64
    .line 65
    if-eqz v8, :cond_4

    .line 66
    .line 67
    iget v5, v5, Li0/d;->j:I

    .line 68
    .line 69
    iget v8, v1, Li0/c;->h:I

    .line 70
    .line 71
    if-ne v5, v8, :cond_4

    .line 72
    .line 73
    :cond_3
    move v7, v4

    .line 74
    :cond_4
    iget v5, v2, Li0/c;->d:I

    .line 75
    .line 76
    iget v8, v0, Li0/f;->p:I

    .line 77
    .line 78
    div-int/2addr v5, v8

    .line 79
    iget v9, v2, Li0/c;->b:I

    .line 80
    .line 81
    div-int/2addr v9, v8

    .line 82
    iget v10, v2, Li0/c;->c:I

    .line 83
    .line 84
    div-int/2addr v10, v8

    .line 85
    iget v2, v2, Li0/c;->a:I

    .line 86
    .line 87
    div-int/2addr v2, v8

    .line 88
    iget v8, v0, Li0/f;->r:I

    .line 89
    .line 90
    mul-int/2addr v9, v8

    .line 91
    add-int/2addr v9, v2

    .line 92
    mul-int/2addr v5, v8

    .line 93
    add-int/2addr v5, v9

    .line 94
    :goto_0
    if-ge v9, v5, :cond_7

    .line 95
    .line 96
    add-int v2, v9, v10

    .line 97
    .line 98
    move v8, v9

    .line 99
    :goto_1
    if-ge v8, v2, :cond_5

    .line 100
    .line 101
    aput v7, v6, v8

    .line 102
    .line 103
    add-int/lit8 v8, v8, 0x1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :cond_5
    iget v2, v0, Li0/f;->r:I

    .line 107
    .line 108
    add-int/2addr v9, v2

    .line 109
    goto :goto_0

    .line 110
    :cond_6
    if-ne v5, v13, :cond_7

    .line 111
    .line 112
    iget-object v5, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 113
    .line 114
    if-eqz v5, :cond_7

    .line 115
    .line 116
    const/4 v10, 0x0

    .line 117
    iget v12, v0, Li0/f;->q:I

    .line 118
    .line 119
    const/4 v7, 0x0

    .line 120
    iget v8, v0, Li0/f;->r:I

    .line 121
    .line 122
    const/4 v9, 0x0

    .line 123
    move v11, v8

    .line 124
    invoke-virtual/range {v5 .. v12}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 125
    .line 126
    .line 127
    :cond_7
    iget-object v2, v0, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 128
    .line 129
    iget v5, v1, Li0/c;->j:I

    .line 130
    .line 131
    invoke-virtual {v2, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 132
    .line 133
    .line 134
    iget v2, v1, Li0/c;->c:I

    .line 135
    .line 136
    iget v5, v1, Li0/c;->d:I

    .line 137
    .line 138
    mul-int/2addr v2, v5

    .line 139
    iget-object v5, v0, Li0/f;->i:[B

    .line 140
    .line 141
    if-eqz v5, :cond_8

    .line 142
    .line 143
    array-length v5, v5

    .line 144
    if-ge v5, v2, :cond_a

    .line 145
    .line 146
    :cond_8
    check-cast v3, Lw0/b;

    .line 147
    .line 148
    iget-object v3, v3, Lw0/b;->b:Lm0/b;

    .line 149
    .line 150
    if-nez v3, :cond_9

    .line 151
    .line 152
    new-array v3, v2, [B

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_9
    const-class v5, [B

    .line 156
    .line 157
    check-cast v3, Lm0/k;

    .line 158
    .line 159
    invoke-virtual {v3, v5, v2}, Lm0/k;->c(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    check-cast v3, [B

    .line 164
    .line 165
    :goto_2
    iput-object v3, v0, Li0/f;->i:[B

    .line 166
    .line 167
    :cond_a
    iget-object v3, v0, Li0/f;->i:[B

    .line 168
    .line 169
    iget-object v5, v0, Li0/f;->f:[S

    .line 170
    .line 171
    const/16 v7, 0x1000

    .line 172
    .line 173
    if-nez v5, :cond_b

    .line 174
    .line 175
    new-array v5, v7, [S

    .line 176
    .line 177
    iput-object v5, v0, Li0/f;->f:[S

    .line 178
    .line 179
    :cond_b
    iget-object v5, v0, Li0/f;->f:[S

    .line 180
    .line 181
    iget-object v8, v0, Li0/f;->g:[B

    .line 182
    .line 183
    if-nez v8, :cond_c

    .line 184
    .line 185
    new-array v8, v7, [B

    .line 186
    .line 187
    iput-object v8, v0, Li0/f;->g:[B

    .line 188
    .line 189
    :cond_c
    iget-object v8, v0, Li0/f;->g:[B

    .line 190
    .line 191
    iget-object v9, v0, Li0/f;->h:[B

    .line 192
    .line 193
    if-nez v9, :cond_d

    .line 194
    .line 195
    const/16 v9, 0x1001

    .line 196
    .line 197
    new-array v9, v9, [B

    .line 198
    .line 199
    iput-object v9, v0, Li0/f;->h:[B

    .line 200
    .line 201
    :cond_d
    iget-object v9, v0, Li0/f;->h:[B

    .line 202
    .line 203
    iget-object v10, v0, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 204
    .line 205
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->get()B

    .line 206
    .line 207
    .line 208
    move-result v10

    .line 209
    and-int/lit16 v10, v10, 0xff

    .line 210
    .line 211
    const/4 v11, 0x1

    .line 212
    shl-int v12, v11, v10

    .line 213
    .line 214
    add-int/lit8 v15, v12, 0x1

    .line 215
    .line 216
    add-int/lit8 v16, v12, 0x2

    .line 217
    .line 218
    add-int/2addr v10, v11

    .line 219
    shl-int v17, v11, v10

    .line 220
    .line 221
    add-int/lit8 v17, v17, -0x1

    .line 222
    .line 223
    move v14, v4

    .line 224
    :goto_3
    if-ge v14, v12, :cond_e

    .line 225
    .line 226
    aput-short v4, v5, v14

    .line 227
    .line 228
    move/from16 p2, v11

    .line 229
    .line 230
    int-to-byte v11, v14

    .line 231
    aput-byte v11, v8, v14

    .line 232
    .line 233
    add-int/lit8 v14, v14, 0x1

    .line 234
    .line 235
    move/from16 v11, p2

    .line 236
    .line 237
    goto :goto_3

    .line 238
    :cond_e
    move/from16 p2, v11

    .line 239
    .line 240
    iget-object v11, v0, Li0/f;->e:[B

    .line 241
    .line 242
    move v7, v4

    .line 243
    move/from16 v19, v7

    .line 244
    .line 245
    move/from16 v20, v19

    .line 246
    .line 247
    move/from16 v21, v20

    .line 248
    .line 249
    move/from16 v22, v21

    .line 250
    .line 251
    move/from16 v23, v22

    .line 252
    .line 253
    move/from16 v28, v23

    .line 254
    .line 255
    move/from16 v29, v28

    .line 256
    .line 257
    move/from16 v26, v10

    .line 258
    .line 259
    move/from16 v24, v16

    .line 260
    .line 261
    move/from16 v25, v17

    .line 262
    .line 263
    const/16 v27, -0x1

    .line 264
    .line 265
    :goto_4
    const/16 v30, 0x8

    .line 266
    .line 267
    if-ge v7, v2, :cond_1a

    .line 268
    .line 269
    if-nez v19, :cond_11

    .line 270
    .line 271
    const/16 v31, -0x1

    .line 272
    .line 273
    iget-object v14, v0, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 274
    .line 275
    invoke-virtual {v14}, Ljava/nio/ByteBuffer;->get()B

    .line 276
    .line 277
    .line 278
    move-result v14

    .line 279
    and-int/lit16 v14, v14, 0xff

    .line 280
    .line 281
    if-gtz v14, :cond_f

    .line 282
    .line 283
    move-object/from16 v32, v5

    .line 284
    .line 285
    move-object/from16 v33, v6

    .line 286
    .line 287
    goto :goto_5

    .line 288
    :cond_f
    iget-object v13, v0, Li0/f;->d:Ljava/nio/ByteBuffer;

    .line 289
    .line 290
    iget-object v4, v0, Li0/f;->e:[B

    .line 291
    .line 292
    move-object/from16 v32, v5

    .line 293
    .line 294
    invoke-virtual {v13}, Ljava/nio/Buffer;->remaining()I

    .line 295
    .line 296
    .line 297
    move-result v5

    .line 298
    invoke-static {v14, v5}, Ljava/lang/Math;->min(II)I

    .line 299
    .line 300
    .line 301
    move-result v5

    .line 302
    move-object/from16 v33, v6

    .line 303
    .line 304
    const/4 v6, 0x0

    .line 305
    invoke-virtual {v13, v4, v6, v5}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    .line 306
    .line 307
    .line 308
    :goto_5
    if-gtz v14, :cond_10

    .line 309
    .line 310
    const/4 v4, 0x3

    .line 311
    iput v4, v0, Li0/f;->o:I

    .line 312
    .line 313
    const/4 v6, 0x0

    .line 314
    :goto_6
    move/from16 v4, v23

    .line 315
    .line 316
    goto/16 :goto_d

    .line 317
    .line 318
    :cond_10
    move/from16 v19, v14

    .line 319
    .line 320
    const/16 v20, 0x0

    .line 321
    .line 322
    goto :goto_7

    .line 323
    :cond_11
    move-object/from16 v32, v5

    .line 324
    .line 325
    move-object/from16 v33, v6

    .line 326
    .line 327
    const/16 v31, -0x1

    .line 328
    .line 329
    :goto_7
    aget-byte v4, v11, v20

    .line 330
    .line 331
    and-int/lit16 v4, v4, 0xff

    .line 332
    .line 333
    shl-int v4, v4, v21

    .line 334
    .line 335
    add-int v22, v22, v4

    .line 336
    .line 337
    add-int/lit8 v21, v21, 0x8

    .line 338
    .line 339
    add-int/lit8 v20, v20, 0x1

    .line 340
    .line 341
    add-int/lit8 v19, v19, -0x1

    .line 342
    .line 343
    move/from16 v4, v21

    .line 344
    .line 345
    move/from16 v5, v24

    .line 346
    .line 347
    move/from16 v6, v26

    .line 348
    .line 349
    move/from16 v13, v27

    .line 350
    .line 351
    move/from16 v14, v28

    .line 352
    .line 353
    :goto_8
    move/from16 v21, v4

    .line 354
    .line 355
    if-lt v4, v6, :cond_19

    .line 356
    .line 357
    and-int v4, v22, v25

    .line 358
    .line 359
    shr-int v22, v22, v6

    .line 360
    .line 361
    sub-int v21, v21, v6

    .line 362
    .line 363
    if-ne v4, v12, :cond_12

    .line 364
    .line 365
    move v6, v10

    .line 366
    move/from16 v5, v16

    .line 367
    .line 368
    move/from16 v25, v17

    .line 369
    .line 370
    move/from16 v4, v21

    .line 371
    .line 372
    move/from16 v13, v31

    .line 373
    .line 374
    goto :goto_8

    .line 375
    :cond_12
    if-ne v4, v15, :cond_13

    .line 376
    .line 377
    move/from16 v24, v5

    .line 378
    .line 379
    move/from16 v26, v6

    .line 380
    .line 381
    move/from16 v27, v13

    .line 382
    .line 383
    move/from16 v28, v14

    .line 384
    .line 385
    move-object/from16 v5, v32

    .line 386
    .line 387
    move-object/from16 v6, v33

    .line 388
    .line 389
    const/4 v4, 0x0

    .line 390
    const/4 v13, 0x3

    .line 391
    goto :goto_4

    .line 392
    :cond_13
    move/from16 v24, v6

    .line 393
    .line 394
    move/from16 v6, v31

    .line 395
    .line 396
    if-ne v13, v6, :cond_14

    .line 397
    .line 398
    aget-byte v6, v8, v4

    .line 399
    .line 400
    aput-byte v6, v3, v23

    .line 401
    .line 402
    add-int/lit8 v23, v23, 0x1

    .line 403
    .line 404
    add-int/lit8 v7, v7, 0x1

    .line 405
    .line 406
    move v13, v4

    .line 407
    move v14, v13

    .line 408
    move/from16 v4, v21

    .line 409
    .line 410
    move/from16 v6, v24

    .line 411
    .line 412
    :goto_9
    const/16 v31, -0x1

    .line 413
    .line 414
    goto :goto_8

    .line 415
    :cond_14
    if-lt v4, v5, :cond_15

    .line 416
    .line 417
    int-to-byte v6, v14

    .line 418
    aput-byte v6, v9, v29

    .line 419
    .line 420
    add-int/lit8 v29, v29, 0x1

    .line 421
    .line 422
    move v6, v13

    .line 423
    goto :goto_a

    .line 424
    :cond_15
    move v6, v4

    .line 425
    :goto_a
    if-lt v6, v12, :cond_16

    .line 426
    .line 427
    aget-byte v14, v8, v6

    .line 428
    .line 429
    aput-byte v14, v9, v29

    .line 430
    .line 431
    add-int/lit8 v29, v29, 0x1

    .line 432
    .line 433
    aget-short v6, v32, v6

    .line 434
    .line 435
    goto :goto_a

    .line 436
    :cond_16
    aget-byte v6, v8, v6

    .line 437
    .line 438
    and-int/lit16 v14, v6, 0xff

    .line 439
    .line 440
    int-to-byte v6, v14

    .line 441
    aput-byte v6, v3, v23

    .line 442
    .line 443
    :goto_b
    add-int/lit8 v23, v23, 0x1

    .line 444
    .line 445
    add-int/lit8 v7, v7, 0x1

    .line 446
    .line 447
    if-lez v29, :cond_17

    .line 448
    .line 449
    add-int/lit8 v29, v29, -0x1

    .line 450
    .line 451
    aget-byte v26, v9, v29

    .line 452
    .line 453
    aput-byte v26, v3, v23

    .line 454
    .line 455
    goto :goto_b

    .line 456
    :cond_17
    move/from16 v26, v4

    .line 457
    .line 458
    const/16 v4, 0x1000

    .line 459
    .line 460
    if-ge v5, v4, :cond_18

    .line 461
    .line 462
    int-to-short v13, v13

    .line 463
    aput-short v13, v32, v5

    .line 464
    .line 465
    aput-byte v6, v8, v5

    .line 466
    .line 467
    add-int/lit8 v5, v5, 0x1

    .line 468
    .line 469
    and-int v6, v5, v25

    .line 470
    .line 471
    if-nez v6, :cond_18

    .line 472
    .line 473
    if-ge v5, v4, :cond_18

    .line 474
    .line 475
    add-int/lit8 v6, v24, 0x1

    .line 476
    .line 477
    add-int v25, v25, v5

    .line 478
    .line 479
    goto :goto_c

    .line 480
    :cond_18
    move/from16 v6, v24

    .line 481
    .line 482
    :goto_c
    move/from16 v4, v21

    .line 483
    .line 484
    move/from16 v13, v26

    .line 485
    .line 486
    goto :goto_9

    .line 487
    :cond_19
    move/from16 v24, v6

    .line 488
    .line 489
    move/from16 v27, v13

    .line 490
    .line 491
    move/from16 v28, v14

    .line 492
    .line 493
    move/from16 v26, v24

    .line 494
    .line 495
    move-object/from16 v6, v33

    .line 496
    .line 497
    const/4 v4, 0x0

    .line 498
    const/4 v13, 0x3

    .line 499
    move/from16 v24, v5

    .line 500
    .line 501
    move-object/from16 v5, v32

    .line 502
    .line 503
    goto/16 :goto_4

    .line 504
    .line 505
    :cond_1a
    move-object/from16 v33, v6

    .line 506
    .line 507
    move v6, v4

    .line 508
    goto/16 :goto_6

    .line 509
    .line 510
    :goto_d
    invoke-static {v3, v4, v2, v6}, Ljava/util/Arrays;->fill([BIIB)V

    .line 511
    .line 512
    .line 513
    iget-boolean v2, v1, Li0/c;->e:Z

    .line 514
    .line 515
    if-nez v2, :cond_25

    .line 516
    .line 517
    iget v2, v0, Li0/f;->p:I

    .line 518
    .line 519
    move/from16 v3, p2

    .line 520
    .line 521
    if-eq v2, v3, :cond_1b

    .line 522
    .line 523
    goto/16 :goto_13

    .line 524
    .line 525
    :cond_1b
    iget v2, v1, Li0/c;->d:I

    .line 526
    .line 527
    iget v3, v1, Li0/c;->b:I

    .line 528
    .line 529
    iget v4, v1, Li0/c;->c:I

    .line 530
    .line 531
    iget v5, v1, Li0/c;->a:I

    .line 532
    .line 533
    iget v7, v0, Li0/f;->k:I

    .line 534
    .line 535
    if-nez v7, :cond_1c

    .line 536
    .line 537
    const/4 v7, 0x1

    .line 538
    goto :goto_e

    .line 539
    :cond_1c
    move v7, v6

    .line 540
    :goto_e
    iget-object v8, v0, Li0/f;->i:[B

    .line 541
    .line 542
    iget-object v9, v0, Li0/f;->a:[I

    .line 543
    .line 544
    move v10, v6

    .line 545
    const/4 v11, -0x1

    .line 546
    :goto_f
    if-ge v10, v2, :cond_21

    .line 547
    .line 548
    add-int v12, v10, v3

    .line 549
    .line 550
    iget v13, v0, Li0/f;->r:I

    .line 551
    .line 552
    mul-int/2addr v12, v13

    .line 553
    add-int v14, v12, v5

    .line 554
    .line 555
    add-int v15, v14, v4

    .line 556
    .line 557
    add-int/2addr v12, v13

    .line 558
    if-ge v12, v15, :cond_1d

    .line 559
    .line 560
    move v15, v12

    .line 561
    :cond_1d
    iget v12, v1, Li0/c;->c:I

    .line 562
    .line 563
    mul-int/2addr v12, v10

    .line 564
    :goto_10
    if-ge v14, v15, :cond_20

    .line 565
    .line 566
    aget-byte v13, v8, v12

    .line 567
    .line 568
    and-int/lit16 v6, v13, 0xff

    .line 569
    .line 570
    if-eq v6, v11, :cond_1f

    .line 571
    .line 572
    aget v6, v9, v6

    .line 573
    .line 574
    if-eqz v6, :cond_1e

    .line 575
    .line 576
    iget-object v13, v0, Li0/f;->j:[I

    .line 577
    .line 578
    aput v6, v13, v14

    .line 579
    .line 580
    goto :goto_11

    .line 581
    :cond_1e
    move v11, v13

    .line 582
    :cond_1f
    :goto_11
    add-int/lit8 v12, v12, 0x1

    .line 583
    .line 584
    add-int/lit8 v14, v14, 0x1

    .line 585
    .line 586
    const/4 v6, 0x0

    .line 587
    goto :goto_10

    .line 588
    :cond_20
    add-int/lit8 v10, v10, 0x1

    .line 589
    .line 590
    const/4 v6, 0x0

    .line 591
    goto :goto_f

    .line 592
    :cond_21
    iget-object v2, v0, Li0/f;->s:Ljava/lang/Boolean;

    .line 593
    .line 594
    if-eqz v2, :cond_22

    .line 595
    .line 596
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    if-nez v2, :cond_23

    .line 601
    .line 602
    :cond_22
    iget-object v2, v0, Li0/f;->s:Ljava/lang/Boolean;

    .line 603
    .line 604
    if-nez v2, :cond_24

    .line 605
    .line 606
    if-eqz v7, :cond_24

    .line 607
    .line 608
    const/4 v6, -0x1

    .line 609
    if-eq v11, v6, :cond_24

    .line 610
    .line 611
    :cond_23
    const/4 v4, 0x1

    .line 612
    goto :goto_12

    .line 613
    :cond_24
    const/4 v4, 0x0

    .line 614
    :goto_12
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 615
    .line 616
    .line 617
    move-result-object v2

    .line 618
    iput-object v2, v0, Li0/f;->s:Ljava/lang/Boolean;

    .line 619
    .line 620
    goto/16 :goto_23

    .line 621
    .line 622
    :cond_25
    :goto_13
    iget v2, v1, Li0/c;->d:I

    .line 623
    .line 624
    iget v3, v0, Li0/f;->p:I

    .line 625
    .line 626
    div-int/2addr v2, v3

    .line 627
    iget v4, v1, Li0/c;->b:I

    .line 628
    .line 629
    div-int/2addr v4, v3

    .line 630
    iget v5, v1, Li0/c;->c:I

    .line 631
    .line 632
    div-int/2addr v5, v3

    .line 633
    iget v6, v1, Li0/c;->a:I

    .line 634
    .line 635
    div-int/2addr v6, v3

    .line 636
    iget v7, v0, Li0/f;->k:I

    .line 637
    .line 638
    if-nez v7, :cond_26

    .line 639
    .line 640
    const/4 v7, 0x1

    .line 641
    goto :goto_14

    .line 642
    :cond_26
    const/4 v7, 0x0

    .line 643
    :goto_14
    iget-object v8, v0, Li0/f;->i:[B

    .line 644
    .line 645
    iget-object v9, v0, Li0/f;->a:[I

    .line 646
    .line 647
    iget-object v10, v0, Li0/f;->s:Ljava/lang/Boolean;

    .line 648
    .line 649
    move-object v13, v10

    .line 650
    move/from16 v14, v30

    .line 651
    .line 652
    const/4 v10, 0x0

    .line 653
    const/4 v11, 0x1

    .line 654
    const/4 v12, 0x0

    .line 655
    :goto_15
    if-ge v12, v2, :cond_3c

    .line 656
    .line 657
    iget-boolean v15, v1, Li0/c;->e:Z

    .line 658
    .line 659
    if-eqz v15, :cond_2b

    .line 660
    .line 661
    if-lt v10, v2, :cond_2a

    .line 662
    .line 663
    add-int/lit8 v11, v11, 0x1

    .line 664
    .line 665
    const/4 v15, 0x2

    .line 666
    if-eq v11, v15, :cond_29

    .line 667
    .line 668
    const/4 v15, 0x3

    .line 669
    if-eq v11, v15, :cond_28

    .line 670
    .line 671
    const/4 v15, 0x4

    .line 672
    if-eq v11, v15, :cond_27

    .line 673
    .line 674
    goto :goto_16

    .line 675
    :cond_27
    const/4 v10, 0x1

    .line 676
    const/4 v14, 0x2

    .line 677
    goto :goto_16

    .line 678
    :cond_28
    const/4 v15, 0x4

    .line 679
    move v14, v15

    .line 680
    const/4 v10, 0x2

    .line 681
    goto :goto_16

    .line 682
    :cond_29
    const/4 v15, 0x4

    .line 683
    move v10, v15

    .line 684
    :cond_2a
    :goto_16
    add-int v15, v10, v14

    .line 685
    .line 686
    goto :goto_17

    .line 687
    :cond_2b
    move v15, v10

    .line 688
    move v10, v12

    .line 689
    :goto_17
    add-int/2addr v10, v4

    .line 690
    move/from16 v16, v2

    .line 691
    .line 692
    const/4 v2, 0x1

    .line 693
    if-ne v3, v2, :cond_2c

    .line 694
    .line 695
    const/16 v17, 0x1

    .line 696
    .line 697
    goto :goto_18

    .line 698
    :cond_2c
    const/16 v17, 0x0

    .line 699
    .line 700
    :goto_18
    iget v2, v0, Li0/f;->q:I

    .line 701
    .line 702
    if-ge v10, v2, :cond_3b

    .line 703
    .line 704
    iget v2, v0, Li0/f;->r:I

    .line 705
    .line 706
    mul-int/2addr v10, v2

    .line 707
    add-int v18, v10, v6

    .line 708
    .line 709
    move/from16 v19, v2

    .line 710
    .line 711
    add-int v2, v18, v5

    .line 712
    .line 713
    add-int v10, v10, v19

    .line 714
    .line 715
    if-ge v10, v2, :cond_2d

    .line 716
    .line 717
    move v2, v10

    .line 718
    :cond_2d
    mul-int v10, v12, v3

    .line 719
    .line 720
    move/from16 v19, v3

    .line 721
    .line 722
    iget v3, v1, Li0/c;->c:I

    .line 723
    .line 724
    mul-int/2addr v10, v3

    .line 725
    iget-object v3, v0, Li0/f;->j:[I

    .line 726
    .line 727
    if-eqz v17, :cond_32

    .line 728
    .line 729
    move-object/from16 v17, v3

    .line 730
    .line 731
    move/from16 v3, v18

    .line 732
    .line 733
    :goto_19
    if-ge v3, v2, :cond_30

    .line 734
    .line 735
    move/from16 v18, v3

    .line 736
    .line 737
    aget-byte v3, v8, v10

    .line 738
    .line 739
    and-int/lit16 v3, v3, 0xff

    .line 740
    .line 741
    aget v3, v9, v3

    .line 742
    .line 743
    if-eqz v3, :cond_2e

    .line 744
    .line 745
    aput v3, v17, v18

    .line 746
    .line 747
    goto :goto_1a

    .line 748
    :cond_2e
    if-eqz v7, :cond_2f

    .line 749
    .line 750
    if-nez v13, :cond_2f

    .line 751
    .line 752
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 753
    .line 754
    move-object v13, v3

    .line 755
    :cond_2f
    :goto_1a
    add-int v10, v10, v19

    .line 756
    .line 757
    add-int/lit8 v3, v18, 0x1

    .line 758
    .line 759
    goto :goto_19

    .line 760
    :cond_30
    :goto_1b
    move/from16 v18, v4

    .line 761
    .line 762
    :cond_31
    move/from16 v28, v5

    .line 763
    .line 764
    goto/16 :goto_21

    .line 765
    .line 766
    :cond_32
    move-object/from16 v17, v3

    .line 767
    .line 768
    sub-int v3, v2, v18

    .line 769
    .line 770
    mul-int v3, v3, v19

    .line 771
    .line 772
    add-int/2addr v3, v10

    .line 773
    move/from16 v34, v18

    .line 774
    .line 775
    move/from16 v18, v4

    .line 776
    .line 777
    move/from16 v4, v34

    .line 778
    .line 779
    :goto_1c
    if-ge v4, v2, :cond_31

    .line 780
    .line 781
    move/from16 v20, v2

    .line 782
    .line 783
    iget v2, v1, Li0/c;->c:I

    .line 784
    .line 785
    move/from16 v26, v2

    .line 786
    .line 787
    move/from16 v27, v4

    .line 788
    .line 789
    move v2, v10

    .line 790
    const/16 v21, 0x0

    .line 791
    .line 792
    const/16 v22, 0x0

    .line 793
    .line 794
    const/16 v23, 0x0

    .line 795
    .line 796
    const/16 v24, 0x0

    .line 797
    .line 798
    const/16 v25, 0x0

    .line 799
    .line 800
    :goto_1d
    iget v4, v0, Li0/f;->p:I

    .line 801
    .line 802
    add-int/2addr v4, v10

    .line 803
    if-ge v2, v4, :cond_34

    .line 804
    .line 805
    iget-object v4, v0, Li0/f;->i:[B

    .line 806
    .line 807
    move/from16 v28, v5

    .line 808
    .line 809
    array-length v5, v4

    .line 810
    if-ge v2, v5, :cond_35

    .line 811
    .line 812
    if-ge v2, v3, :cond_35

    .line 813
    .line 814
    aget-byte v4, v4, v2

    .line 815
    .line 816
    and-int/lit16 v4, v4, 0xff

    .line 817
    .line 818
    iget-object v5, v0, Li0/f;->a:[I

    .line 819
    .line 820
    aget v4, v5, v4

    .line 821
    .line 822
    if-eqz v4, :cond_33

    .line 823
    .line 824
    shr-int/lit8 v5, v4, 0x18

    .line 825
    .line 826
    and-int/lit16 v5, v5, 0xff

    .line 827
    .line 828
    add-int v21, v21, v5

    .line 829
    .line 830
    shr-int/lit8 v5, v4, 0x10

    .line 831
    .line 832
    and-int/lit16 v5, v5, 0xff

    .line 833
    .line 834
    add-int v22, v22, v5

    .line 835
    .line 836
    shr-int/lit8 v5, v4, 0x8

    .line 837
    .line 838
    and-int/lit16 v5, v5, 0xff

    .line 839
    .line 840
    add-int v23, v23, v5

    .line 841
    .line 842
    and-int/lit16 v4, v4, 0xff

    .line 843
    .line 844
    add-int v24, v24, v4

    .line 845
    .line 846
    add-int/lit8 v25, v25, 0x1

    .line 847
    .line 848
    :cond_33
    add-int/lit8 v2, v2, 0x1

    .line 849
    .line 850
    move/from16 v5, v28

    .line 851
    .line 852
    goto :goto_1d

    .line 853
    :cond_34
    move/from16 v28, v5

    .line 854
    .line 855
    :cond_35
    add-int v2, v10, v26

    .line 856
    .line 857
    move v4, v2

    .line 858
    :goto_1e
    iget v5, v0, Li0/f;->p:I

    .line 859
    .line 860
    add-int/2addr v5, v2

    .line 861
    if-ge v4, v5, :cond_37

    .line 862
    .line 863
    iget-object v5, v0, Li0/f;->i:[B

    .line 864
    .line 865
    move/from16 v26, v2

    .line 866
    .line 867
    array-length v2, v5

    .line 868
    if-ge v4, v2, :cond_37

    .line 869
    .line 870
    if-ge v4, v3, :cond_37

    .line 871
    .line 872
    aget-byte v2, v5, v4

    .line 873
    .line 874
    and-int/lit16 v2, v2, 0xff

    .line 875
    .line 876
    iget-object v5, v0, Li0/f;->a:[I

    .line 877
    .line 878
    aget v2, v5, v2

    .line 879
    .line 880
    if-eqz v2, :cond_36

    .line 881
    .line 882
    shr-int/lit8 v5, v2, 0x18

    .line 883
    .line 884
    and-int/lit16 v5, v5, 0xff

    .line 885
    .line 886
    add-int v21, v21, v5

    .line 887
    .line 888
    shr-int/lit8 v5, v2, 0x10

    .line 889
    .line 890
    and-int/lit16 v5, v5, 0xff

    .line 891
    .line 892
    add-int v22, v22, v5

    .line 893
    .line 894
    shr-int/lit8 v5, v2, 0x8

    .line 895
    .line 896
    and-int/lit16 v5, v5, 0xff

    .line 897
    .line 898
    add-int v23, v23, v5

    .line 899
    .line 900
    and-int/lit16 v2, v2, 0xff

    .line 901
    .line 902
    add-int v24, v24, v2

    .line 903
    .line 904
    add-int/lit8 v25, v25, 0x1

    .line 905
    .line 906
    :cond_36
    add-int/lit8 v4, v4, 0x1

    .line 907
    .line 908
    move/from16 v2, v26

    .line 909
    .line 910
    goto :goto_1e

    .line 911
    :cond_37
    if-nez v25, :cond_38

    .line 912
    .line 913
    const/4 v2, 0x0

    .line 914
    goto :goto_1f

    .line 915
    :cond_38
    div-int v21, v21, v25

    .line 916
    .line 917
    shl-int/lit8 v2, v21, 0x18

    .line 918
    .line 919
    div-int v22, v22, v25

    .line 920
    .line 921
    shl-int/lit8 v4, v22, 0x10

    .line 922
    .line 923
    or-int/2addr v2, v4

    .line 924
    div-int v23, v23, v25

    .line 925
    .line 926
    shl-int/lit8 v4, v23, 0x8

    .line 927
    .line 928
    or-int/2addr v2, v4

    .line 929
    div-int v24, v24, v25

    .line 930
    .line 931
    or-int v2, v2, v24

    .line 932
    .line 933
    :goto_1f
    if-eqz v2, :cond_39

    .line 934
    .line 935
    aput v2, v17, v27

    .line 936
    .line 937
    goto :goto_20

    .line 938
    :cond_39
    if-eqz v7, :cond_3a

    .line 939
    .line 940
    if-nez v13, :cond_3a

    .line 941
    .line 942
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 943
    .line 944
    move-object v13, v2

    .line 945
    :cond_3a
    :goto_20
    add-int v10, v10, v19

    .line 946
    .line 947
    add-int/lit8 v4, v27, 0x1

    .line 948
    .line 949
    move/from16 v2, v20

    .line 950
    .line 951
    move/from16 v5, v28

    .line 952
    .line 953
    goto/16 :goto_1c

    .line 954
    .line 955
    :cond_3b
    move/from16 v19, v3

    .line 956
    .line 957
    goto/16 :goto_1b

    .line 958
    .line 959
    :goto_21
    add-int/lit8 v12, v12, 0x1

    .line 960
    .line 961
    move v10, v15

    .line 962
    move/from16 v2, v16

    .line 963
    .line 964
    move/from16 v4, v18

    .line 965
    .line 966
    move/from16 v3, v19

    .line 967
    .line 968
    move/from16 v5, v28

    .line 969
    .line 970
    goto/16 :goto_15

    .line 971
    .line 972
    :cond_3c
    iget-object v2, v0, Li0/f;->s:Ljava/lang/Boolean;

    .line 973
    .line 974
    if-nez v2, :cond_3e

    .line 975
    .line 976
    if-nez v13, :cond_3d

    .line 977
    .line 978
    const/4 v4, 0x0

    .line 979
    goto :goto_22

    .line 980
    :cond_3d
    invoke-virtual {v13}, Ljava/lang/Boolean;->booleanValue()Z

    .line 981
    .line 982
    .line 983
    move-result v4

    .line 984
    :goto_22
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 985
    .line 986
    .line 987
    move-result-object v2

    .line 988
    iput-object v2, v0, Li0/f;->s:Ljava/lang/Boolean;

    .line 989
    .line 990
    :cond_3e
    :goto_23
    iget-boolean v2, v0, Li0/f;->n:Z

    .line 991
    .line 992
    if-eqz v2, :cond_3f

    .line 993
    .line 994
    iget v1, v1, Li0/c;->g:I

    .line 995
    .line 996
    if-eqz v1, :cond_40

    .line 997
    .line 998
    const/4 v2, 0x1

    .line 999
    if-ne v1, v2, :cond_3f

    .line 1000
    .line 1001
    goto :goto_24

    .line 1002
    :cond_3f
    move-object/from16 v6, v33

    .line 1003
    .line 1004
    goto :goto_25

    .line 1005
    :cond_40
    :goto_24
    iget-object v1, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 1006
    .line 1007
    if-nez v1, :cond_41

    .line 1008
    .line 1009
    invoke-virtual {v0}, Li0/f;->a()Landroid/graphics/Bitmap;

    .line 1010
    .line 1011
    .line 1012
    move-result-object v1

    .line 1013
    iput-object v1, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 1014
    .line 1015
    :cond_41
    iget-object v5, v0, Li0/f;->m:Landroid/graphics/Bitmap;

    .line 1016
    .line 1017
    const/4 v10, 0x0

    .line 1018
    iget v12, v0, Li0/f;->q:I

    .line 1019
    .line 1020
    const/4 v7, 0x0

    .line 1021
    iget v8, v0, Li0/f;->r:I

    .line 1022
    .line 1023
    const/4 v9, 0x0

    .line 1024
    move v11, v8

    .line 1025
    move-object/from16 v6, v33

    .line 1026
    .line 1027
    invoke-virtual/range {v5 .. v12}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 1028
    .line 1029
    .line 1030
    :goto_25
    invoke-virtual {v0}, Li0/f;->a()Landroid/graphics/Bitmap;

    .line 1031
    .line 1032
    .line 1033
    move-result-object v5

    .line 1034
    const/4 v10, 0x0

    .line 1035
    iget v12, v0, Li0/f;->q:I

    .line 1036
    .line 1037
    const/4 v7, 0x0

    .line 1038
    iget v8, v0, Li0/f;->r:I

    .line 1039
    .line 1040
    const/4 v9, 0x0

    .line 1041
    move v11, v8

    .line 1042
    invoke-virtual/range {v5 .. v12}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    .line 1043
    .line 1044
    .line 1045
    return-object v5
.end method
