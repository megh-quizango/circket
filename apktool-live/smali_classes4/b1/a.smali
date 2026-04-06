.class public abstract Lb1/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public A:Z

.field public j:I

.field public k:Ll0/p;

.field public l:Lcom/bumptech/glide/i;

.field public m:I

.field public n:Z

.field public o:I

.field public p:I

.field public q:Lj0/g;

.field public r:Z

.field public s:Z

.field public t:Lj0/j;

.field public u:Lf1/d;

.field public v:Ljava/lang/Class;

.field public w:Z

.field public x:Landroid/content/res/Resources$Theme;

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ll0/p;->d:Ll0/o;

    .line 5
    .line 6
    iput-object v0, p0, Lb1/a;->k:Ll0/p;

    .line 7
    .line 8
    sget-object v0, Lcom/bumptech/glide/i;->l:Lcom/bumptech/glide/i;

    .line 9
    .line 10
    iput-object v0, p0, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Lb1/a;->n:Z

    .line 14
    .line 15
    const/4 v1, -0x1

    .line 16
    iput v1, p0, Lb1/a;->o:I

    .line 17
    .line 18
    iput v1, p0, Lb1/a;->p:I

    .line 19
    .line 20
    sget-object v1, Le1/c;->b:Le1/c;

    .line 21
    .line 22
    iput-object v1, p0, Lb1/a;->q:Lj0/g;

    .line 23
    .line 24
    iput-boolean v0, p0, Lb1/a;->s:Z

    .line 25
    .line 26
    new-instance v1, Lj0/j;

    .line 27
    .line 28
    invoke-direct {v1}, Lj0/j;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lb1/a;->t:Lj0/j;

    .line 32
    .line 33
    new-instance v1, Lf1/d;

    .line 34
    .line 35
    invoke-direct {v1}, Lf1/d;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lb1/a;->u:Lf1/d;

    .line 39
    .line 40
    const-class v1, Ljava/lang/Object;

    .line 41
    .line 42
    iput-object v1, p0, Lb1/a;->v:Ljava/lang/Class;

    .line 43
    .line 44
    iput-boolean v0, p0, Lb1/a;->z:Z

    .line 45
    .line 46
    return-void
.end method

.method public static g(II)Z
    .locals 0

    .line 1
    and-int/2addr p0, p1

    .line 2
    if-eqz p0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x1

    .line 5
    return p0

    .line 6
    :cond_0
    const/4 p0, 0x0

    .line 7
    return p0
.end method


# virtual methods
.method public a(Lb1/a;)Lb1/a;
    .locals 3

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->a(Lb1/a;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget v0, p1, Lb1/a;->j:I

    .line 15
    .line 16
    iget v0, p1, Lb1/a;->j:I

    .line 17
    .line 18
    const/high16 v1, 0x100000

    .line 19
    .line 20
    invoke-static {v0, v1}, Lb1/a;->g(II)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-boolean v0, p1, Lb1/a;->A:Z

    .line 27
    .line 28
    iput-boolean v0, p0, Lb1/a;->A:Z

    .line 29
    .line 30
    :cond_1
    iget v0, p1, Lb1/a;->j:I

    .line 31
    .line 32
    const/4 v1, 0x4

    .line 33
    invoke-static {v0, v1}, Lb1/a;->g(II)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    iget-object v0, p1, Lb1/a;->k:Ll0/p;

    .line 40
    .line 41
    iput-object v0, p0, Lb1/a;->k:Ll0/p;

    .line 42
    .line 43
    :cond_2
    iget v0, p1, Lb1/a;->j:I

    .line 44
    .line 45
    const/16 v1, 0x8

    .line 46
    .line 47
    invoke-static {v0, v1}, Lb1/a;->g(II)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-object v0, p1, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 54
    .line 55
    iput-object v0, p0, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 56
    .line 57
    :cond_3
    iget v0, p1, Lb1/a;->j:I

    .line 58
    .line 59
    const/16 v1, 0x10

    .line 60
    .line 61
    invoke-static {v0, v1}, Lb1/a;->g(II)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const/4 v1, 0x0

    .line 66
    if-eqz v0, :cond_4

    .line 67
    .line 68
    iput v1, p0, Lb1/a;->m:I

    .line 69
    .line 70
    iget v0, p0, Lb1/a;->j:I

    .line 71
    .line 72
    and-int/lit8 v0, v0, -0x21

    .line 73
    .line 74
    iput v0, p0, Lb1/a;->j:I

    .line 75
    .line 76
    :cond_4
    iget v0, p1, Lb1/a;->j:I

    .line 77
    .line 78
    const/16 v2, 0x20

    .line 79
    .line 80
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_5

    .line 85
    .line 86
    iget v0, p1, Lb1/a;->m:I

    .line 87
    .line 88
    iput v0, p0, Lb1/a;->m:I

    .line 89
    .line 90
    iget v0, p0, Lb1/a;->j:I

    .line 91
    .line 92
    and-int/lit8 v0, v0, -0x11

    .line 93
    .line 94
    iput v0, p0, Lb1/a;->j:I

    .line 95
    .line 96
    :cond_5
    iget v0, p1, Lb1/a;->j:I

    .line 97
    .line 98
    const/16 v2, 0x40

    .line 99
    .line 100
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    iget v0, p0, Lb1/a;->j:I

    .line 107
    .line 108
    and-int/lit16 v0, v0, -0x81

    .line 109
    .line 110
    iput v0, p0, Lb1/a;->j:I

    .line 111
    .line 112
    :cond_6
    iget v0, p1, Lb1/a;->j:I

    .line 113
    .line 114
    const/16 v2, 0x80

    .line 115
    .line 116
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-eqz v0, :cond_7

    .line 121
    .line 122
    iget v0, p0, Lb1/a;->j:I

    .line 123
    .line 124
    and-int/lit8 v0, v0, -0x41

    .line 125
    .line 126
    iput v0, p0, Lb1/a;->j:I

    .line 127
    .line 128
    :cond_7
    iget v0, p1, Lb1/a;->j:I

    .line 129
    .line 130
    const/16 v2, 0x100

    .line 131
    .line 132
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_8

    .line 137
    .line 138
    iget-boolean v0, p1, Lb1/a;->n:Z

    .line 139
    .line 140
    iput-boolean v0, p0, Lb1/a;->n:Z

    .line 141
    .line 142
    :cond_8
    iget v0, p1, Lb1/a;->j:I

    .line 143
    .line 144
    const/16 v2, 0x200

    .line 145
    .line 146
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_9

    .line 151
    .line 152
    iget v0, p1, Lb1/a;->p:I

    .line 153
    .line 154
    iput v0, p0, Lb1/a;->p:I

    .line 155
    .line 156
    iget v0, p1, Lb1/a;->o:I

    .line 157
    .line 158
    iput v0, p0, Lb1/a;->o:I

    .line 159
    .line 160
    :cond_9
    iget v0, p1, Lb1/a;->j:I

    .line 161
    .line 162
    const/16 v2, 0x400

    .line 163
    .line 164
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_a

    .line 169
    .line 170
    iget-object v0, p1, Lb1/a;->q:Lj0/g;

    .line 171
    .line 172
    iput-object v0, p0, Lb1/a;->q:Lj0/g;

    .line 173
    .line 174
    :cond_a
    iget v0, p1, Lb1/a;->j:I

    .line 175
    .line 176
    const/16 v2, 0x1000

    .line 177
    .line 178
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_b

    .line 183
    .line 184
    iget-object v0, p1, Lb1/a;->v:Ljava/lang/Class;

    .line 185
    .line 186
    iput-object v0, p0, Lb1/a;->v:Ljava/lang/Class;

    .line 187
    .line 188
    :cond_b
    iget v0, p1, Lb1/a;->j:I

    .line 189
    .line 190
    const/16 v2, 0x2000

    .line 191
    .line 192
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-eqz v0, :cond_c

    .line 197
    .line 198
    iget v0, p0, Lb1/a;->j:I

    .line 199
    .line 200
    and-int/lit16 v0, v0, -0x4001

    .line 201
    .line 202
    iput v0, p0, Lb1/a;->j:I

    .line 203
    .line 204
    :cond_c
    iget v0, p1, Lb1/a;->j:I

    .line 205
    .line 206
    const/16 v2, 0x4000

    .line 207
    .line 208
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_d

    .line 213
    .line 214
    iget v0, p0, Lb1/a;->j:I

    .line 215
    .line 216
    and-int/lit16 v0, v0, -0x2001

    .line 217
    .line 218
    iput v0, p0, Lb1/a;->j:I

    .line 219
    .line 220
    :cond_d
    iget v0, p1, Lb1/a;->j:I

    .line 221
    .line 222
    const v2, 0x8000

    .line 223
    .line 224
    .line 225
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    if-eqz v0, :cond_e

    .line 230
    .line 231
    iget-object v0, p1, Lb1/a;->x:Landroid/content/res/Resources$Theme;

    .line 232
    .line 233
    iput-object v0, p0, Lb1/a;->x:Landroid/content/res/Resources$Theme;

    .line 234
    .line 235
    :cond_e
    iget v0, p1, Lb1/a;->j:I

    .line 236
    .line 237
    const/high16 v2, 0x10000

    .line 238
    .line 239
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_f

    .line 244
    .line 245
    iget-boolean v0, p1, Lb1/a;->s:Z

    .line 246
    .line 247
    iput-boolean v0, p0, Lb1/a;->s:Z

    .line 248
    .line 249
    :cond_f
    iget v0, p1, Lb1/a;->j:I

    .line 250
    .line 251
    const/high16 v2, 0x20000

    .line 252
    .line 253
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_10

    .line 258
    .line 259
    iget-boolean v0, p1, Lb1/a;->r:Z

    .line 260
    .line 261
    iput-boolean v0, p0, Lb1/a;->r:Z

    .line 262
    .line 263
    :cond_10
    iget v0, p1, Lb1/a;->j:I

    .line 264
    .line 265
    const/16 v2, 0x800

    .line 266
    .line 267
    invoke-static {v0, v2}, Lb1/a;->g(II)Z

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    if-eqz v0, :cond_11

    .line 272
    .line 273
    iget-object v0, p0, Lb1/a;->u:Lf1/d;

    .line 274
    .line 275
    iget-object v2, p1, Lb1/a;->u:Lf1/d;

    .line 276
    .line 277
    invoke-interface {v0, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 278
    .line 279
    .line 280
    iget-boolean v0, p1, Lb1/a;->z:Z

    .line 281
    .line 282
    iput-boolean v0, p0, Lb1/a;->z:Z

    .line 283
    .line 284
    :cond_11
    iget-boolean v0, p0, Lb1/a;->s:Z

    .line 285
    .line 286
    if-nez v0, :cond_12

    .line 287
    .line 288
    iget-object v0, p0, Lb1/a;->u:Lf1/d;

    .line 289
    .line 290
    invoke-virtual {v0}, Lf1/d;->clear()V

    .line 291
    .line 292
    .line 293
    iget v0, p0, Lb1/a;->j:I

    .line 294
    .line 295
    iput-boolean v1, p0, Lb1/a;->r:Z

    .line 296
    .line 297
    const v1, -0x20801

    .line 298
    .line 299
    .line 300
    and-int/2addr v0, v1

    .line 301
    iput v0, p0, Lb1/a;->j:I

    .line 302
    .line 303
    const/4 v0, 0x1

    .line 304
    iput-boolean v0, p0, Lb1/a;->z:Z

    .line 305
    .line 306
    :cond_12
    iget v0, p0, Lb1/a;->j:I

    .line 307
    .line 308
    iget v1, p1, Lb1/a;->j:I

    .line 309
    .line 310
    or-int/2addr v0, v1

    .line 311
    iput v0, p0, Lb1/a;->j:I

    .line 312
    .line 313
    iget-object v0, p0, Lb1/a;->t:Lj0/j;

    .line 314
    .line 315
    iget-object p1, p1, Lb1/a;->t:Lj0/j;

    .line 316
    .line 317
    iget-object v0, v0, Lj0/j;->b:Lf1/d;

    .line 318
    .line 319
    iget-object p1, p1, Lj0/j;->b:Lf1/d;

    .line 320
    .line 321
    invoke-virtual {v0, p1}, Lf1/d;->putAll(Landroidx/collection/SimpleArrayMap;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 325
    .line 326
    .line 327
    return-object p0
.end method

.method public b()Lb1/a;
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lb1/a;

    .line 6
    .line 7
    new-instance v1, Lj0/j;

    .line 8
    .line 9
    invoke-direct {v1}, Lj0/j;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v1, v0, Lb1/a;->t:Lj0/j;

    .line 13
    .line 14
    iget-object v2, p0, Lb1/a;->t:Lj0/j;

    .line 15
    .line 16
    iget-object v1, v1, Lj0/j;->b:Lf1/d;

    .line 17
    .line 18
    iget-object v2, v2, Lj0/j;->b:Lf1/d;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lf1/d;->putAll(Landroidx/collection/SimpleArrayMap;)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lf1/d;

    .line 24
    .line 25
    invoke-direct {v1}, Lf1/d;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v1, v0, Lb1/a;->u:Lf1/d;

    .line 29
    .line 30
    iget-object v2, p0, Lb1/a;->u:Lf1/d;

    .line 31
    .line 32
    invoke-interface {v1, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 33
    .line 34
    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, v0, Lb1/a;->w:Z

    .line 37
    .line 38
    iput-boolean v1, v0, Lb1/a;->y:Z
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    .line 40
    return-object v0

    .line 41
    :catch_0
    move-exception v0

    .line 42
    new-instance v1, Ljava/lang/RuntimeException;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    throw v1
.end method

.method public final c(Ljava/lang/Class;)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->c(Ljava/lang/Class;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iput-object p1, p0, Lb1/a;->v:Ljava/lang/Class;

    .line 15
    .line 16
    iget p1, p0, Lb1/a;->j:I

    .line 17
    .line 18
    or-int/lit16 p1, p1, 0x1000

    .line 19
    .line 20
    iput p1, p0, Lb1/a;->j:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final d(Ll0/p;)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    const-string v0, "Argument must not be null"

    .line 15
    .line 16
    invoke-static {p1, v0}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lb1/a;->k:Ll0/p;

    .line 20
    .line 21
    iget p1, p0, Lb1/a;->j:I

    .line 22
    .line 23
    or-int/lit8 p1, p1, 0x4

    .line 24
    .line 25
    iput p1, p0, Lb1/a;->j:I

    .line 26
    .line 27
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public final e(I)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->e(I)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iput p1, p0, Lb1/a;->m:I

    .line 15
    .line 16
    iget p1, p0, Lb1/a;->j:I

    .line 17
    .line 18
    or-int/lit8 p1, p1, 0x20

    .line 19
    .line 20
    and-int/lit8 p1, p1, -0x11

    .line 21
    .line 22
    iput p1, p0, Lb1/a;->j:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lb1/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lb1/a;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lb1/a;->f(Lb1/a;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return p1
.end method

.method public final f(Lb1/a;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    const/high16 v0, 0x3f800000    # 1.0f

    .line 5
    .line 6
    invoke-static {v0, v0}, Ljava/lang/Float;->compare(FF)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget v0, p0, Lb1/a;->m:I

    .line 13
    .line 14
    iget v1, p1, Lb1/a;->m:I

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    sget-object v0, Lf1/q;->a:[C

    .line 19
    .line 20
    iget-boolean v0, p0, Lb1/a;->n:Z

    .line 21
    .line 22
    iget-boolean v1, p1, Lb1/a;->n:Z

    .line 23
    .line 24
    if-ne v0, v1, :cond_0

    .line 25
    .line 26
    iget v0, p0, Lb1/a;->o:I

    .line 27
    .line 28
    iget v1, p1, Lb1/a;->o:I

    .line 29
    .line 30
    if-ne v0, v1, :cond_0

    .line 31
    .line 32
    iget v0, p0, Lb1/a;->p:I

    .line 33
    .line 34
    iget v1, p1, Lb1/a;->p:I

    .line 35
    .line 36
    if-ne v0, v1, :cond_0

    .line 37
    .line 38
    iget-boolean v0, p0, Lb1/a;->r:Z

    .line 39
    .line 40
    iget-boolean v1, p1, Lb1/a;->r:Z

    .line 41
    .line 42
    if-ne v0, v1, :cond_0

    .line 43
    .line 44
    iget-boolean v0, p0, Lb1/a;->s:Z

    .line 45
    .line 46
    iget-boolean v1, p1, Lb1/a;->s:Z

    .line 47
    .line 48
    if-ne v0, v1, :cond_0

    .line 49
    .line 50
    iget-object v0, p0, Lb1/a;->k:Ll0/p;

    .line 51
    .line 52
    iget-object v1, p1, Lb1/a;->k:Ll0/p;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_0

    .line 59
    .line 60
    iget-object v0, p0, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 61
    .line 62
    iget-object v1, p1, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 63
    .line 64
    if-ne v0, v1, :cond_0

    .line 65
    .line 66
    iget-object v0, p0, Lb1/a;->t:Lj0/j;

    .line 67
    .line 68
    iget-object v1, p1, Lb1/a;->t:Lj0/j;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Lj0/j;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    iget-object v0, p0, Lb1/a;->u:Lf1/d;

    .line 77
    .line 78
    iget-object v1, p1, Lb1/a;->u:Lf1/d;

    .line 79
    .line 80
    invoke-interface {v0, v1}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_0

    .line 85
    .line 86
    iget-object v0, p0, Lb1/a;->v:Ljava/lang/Class;

    .line 87
    .line 88
    iget-object v1, p1, Lb1/a;->v:Ljava/lang/Class;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_0

    .line 95
    .line 96
    iget-object v0, p0, Lb1/a;->q:Lj0/g;

    .line 97
    .line 98
    iget-object v1, p1, Lb1/a;->q:Lj0/g;

    .line 99
    .line 100
    invoke-static {v0, v1}, Lf1/q;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_0

    .line 105
    .line 106
    iget-object v0, p0, Lb1/a;->x:Landroid/content/res/Resources$Theme;

    .line 107
    .line 108
    iget-object p1, p1, Lb1/a;->x:Landroid/content/res/Resources$Theme;

    .line 109
    .line 110
    invoke-static {v0, p1}, Lf1/q;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result p1

    .line 114
    if-eqz p1, :cond_0

    .line 115
    .line 116
    const/4 p1, 0x1

    .line 117
    return p1

    .line 118
    :cond_0
    const/4 p1, 0x0

    .line 119
    return p1
.end method

.method public final h(Ls0/q;Ls0/g;)Lb1/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, Lb1/a;->h(Ls0/q;Ls0/g;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Ls0/q;->f:Lj0/i;

    .line 15
    .line 16
    const-string v1, "Argument must not be null"

    .line 17
    .line 18
    invoke-static {p1, v1}, Lf1/h;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0, p1}, Lb1/a;->m(Lj0/i;Ljava/lang/Object;)Lb1/a;

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {p0, p2, p1}, Lb1/a;->q(Lj0/n;Z)Lb1/a;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1
.end method

.method public hashCode()I
    .locals 3

    .line 1
    sget-object v0, Lf1/q;->a:[C

    .line 2
    .line 3
    const/16 v0, 0x11

    .line 4
    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    iget v1, p0, Lb1/a;->m:I

    .line 16
    .line 17
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/4 v2, 0x0

    .line 27
    invoke-static {v2, v0}, Lf1/q;->g(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {v2, v0}, Lf1/q;->g(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    iget-boolean v1, p0, Lb1/a;->n:Z

    .line 44
    .line 45
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget v1, p0, Lb1/a;->o:I

    .line 50
    .line 51
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    iget v1, p0, Lb1/a;->p:I

    .line 56
    .line 57
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    iget-boolean v1, p0, Lb1/a;->r:Z

    .line 62
    .line 63
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    iget-boolean v1, p0, Lb1/a;->s:Z

    .line 68
    .line 69
    invoke-static {v1, v0}, Lf1/q;->g(II)I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-static {v2, v0}, Lf1/q;->g(II)I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    invoke-static {v2, v0}, Lf1/q;->g(II)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iget-object v1, p0, Lb1/a;->k:Ll0/p;

    .line 82
    .line 83
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    iget-object v1, p0, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 88
    .line 89
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget-object v1, p0, Lb1/a;->t:Lj0/j;

    .line 94
    .line 95
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iget-object v1, p0, Lb1/a;->u:Lf1/d;

    .line 100
    .line 101
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    iget-object v1, p0, Lb1/a;->v:Ljava/lang/Class;

    .line 106
    .line 107
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iget-object v1, p0, Lb1/a;->q:Lj0/g;

    .line 112
    .line 113
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-object v1, p0, Lb1/a;->x:Landroid/content/res/Resources$Theme;

    .line 118
    .line 119
    invoke-static {v0, v1}, Lf1/q;->h(ILjava/lang/Object;)I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    return v0
.end method

.method public final i(II)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, Lb1/a;->i(II)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iput p1, p0, Lb1/a;->p:I

    .line 15
    .line 16
    iput p2, p0, Lb1/a;->o:I

    .line 17
    .line 18
    iget p1, p0, Lb1/a;->j:I

    .line 19
    .line 20
    or-int/lit16 p1, p1, 0x200

    .line 21
    .line 22
    iput p1, p0, Lb1/a;->j:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public final j()Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lb1/a;->j()Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    sget-object v0, Lcom/bumptech/glide/i;->m:Lcom/bumptech/glide/i;

    .line 15
    .line 16
    iput-object v0, p0, Lb1/a;->l:Lcom/bumptech/glide/i;

    .line 17
    .line 18
    iget v0, p0, Lb1/a;->j:I

    .line 19
    .line 20
    or-int/lit8 v0, v0, 0x8

    .line 21
    .line 22
    iput v0, p0, Lb1/a;->j:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public final k(Lj0/i;)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->k(Lj0/i;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget-object v0, p0, Lb1/a;->t:Lj0/j;

    .line 15
    .line 16
    iget-object v0, v0, Lj0/j;->b:Lf1/d;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroidx/collection/ArrayMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 22
    .line 23
    .line 24
    return-object p0
.end method

.method public final l()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lb1/a;->w:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 7
    .line 8
    const-string v1, "You cannot modify locked T, consider clone()"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw v0
.end method

.method public final m(Lj0/i;Ljava/lang/Object;)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, Lb1/a;->m(Lj0/i;Ljava/lang/Object;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {p1}, Lf1/h;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p2}, Lf1/h;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lb1/a;->t:Lj0/j;

    .line 21
    .line 22
    iget-object v0, v0, Lj0/j;->b:Lf1/d;

    .line 23
    .line 24
    invoke-virtual {v0, p1, p2}, Lf1/d;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method

.method public final n(Lj0/g;)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->n(Lj0/g;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iput-object p1, p0, Lb1/a;->q:Lj0/g;

    .line 15
    .line 16
    iget p1, p0, Lb1/a;->j:I

    .line 17
    .line 18
    or-int/lit16 p1, p1, 0x400

    .line 19
    .line 20
    iput p1, p0, Lb1/a;->j:I

    .line 21
    .line 22
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 23
    .line 24
    .line 25
    return-object p0
.end method

.method public final o()Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lb1/a;->o()Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p0, Lb1/a;->n:Z

    .line 16
    .line 17
    iget v0, p0, Lb1/a;->j:I

    .line 18
    .line 19
    or-int/lit16 v0, v0, 0x100

    .line 20
    .line 21
    iput v0, p0, Lb1/a;->j:I

    .line 22
    .line 23
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 24
    .line 25
    .line 26
    return-object p0
.end method

.method public final p(Landroid/content/res/Resources$Theme;)Lb1/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Lb1/a;->p(Landroid/content/res/Resources$Theme;)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    iput-object p1, p0, Lb1/a;->x:Landroid/content/res/Resources$Theme;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    iget v0, p0, Lb1/a;->j:I

    .line 19
    .line 20
    const v1, 0x8000

    .line 21
    .line 22
    .line 23
    or-int/2addr v0, v1

    .line 24
    iput v0, p0, Lb1/a;->j:I

    .line 25
    .line 26
    sget-object v0, Lu0/d;->b:Lj0/i;

    .line 27
    .line 28
    invoke-virtual {p0, v0, p1}, Lb1/a;->m(Lj0/i;Ljava/lang/Object;)Lb1/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    return-object p1

    .line 33
    :cond_1
    iget p1, p0, Lb1/a;->j:I

    .line 34
    .line 35
    const v0, -0x8001

    .line 36
    .line 37
    .line 38
    and-int/2addr p1, v0

    .line 39
    iput p1, p0, Lb1/a;->j:I

    .line 40
    .line 41
    sget-object p1, Lu0/d;->b:Lj0/i;

    .line 42
    .line 43
    invoke-virtual {p0, p1}, Lb1/a;->k(Lj0/i;)Lb1/a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public final q(Lj0/n;Z)Lb1/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2}, Lb1/a;->q(Lj0/n;Z)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    new-instance v0, Ls0/v;

    .line 15
    .line 16
    invoke-direct {v0, p1, p2}, Ls0/v;-><init>(Lj0/n;Z)V

    .line 17
    .line 18
    .line 19
    const-class v1, Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-virtual {p0, v1, p1, p2}, Lb1/a;->r(Ljava/lang/Class;Lj0/n;Z)Lb1/a;

    .line 22
    .line 23
    .line 24
    const-class v1, Landroid/graphics/drawable/Drawable;

    .line 25
    .line 26
    invoke-virtual {p0, v1, v0, p2}, Lb1/a;->r(Ljava/lang/Class;Lj0/n;Z)Lb1/a;

    .line 27
    .line 28
    .line 29
    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 30
    .line 31
    invoke-virtual {p0, v1, v0, p2}, Lb1/a;->r(Ljava/lang/Class;Lj0/n;Z)Lb1/a;

    .line 32
    .line 33
    .line 34
    new-instance v0, Lw0/f;

    .line 35
    .line 36
    invoke-direct {v0, p1}, Lw0/f;-><init>(Lj0/n;)V

    .line 37
    .line 38
    .line 39
    const-class p1, Lw0/c;

    .line 40
    .line 41
    invoke-virtual {p0, p1, v0, p2}, Lb1/a;->r(Ljava/lang/Class;Lj0/n;Z)Lb1/a;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 45
    .line 46
    .line 47
    return-object p0
.end method

.method public final r(Ljava/lang/Class;Lj0/n;Z)Lb1/a;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1, p2, p3}, Lb1/a;->r(Ljava/lang/Class;Lj0/n;Z)Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {p2}, Lf1/h;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lb1/a;->u:Lf1/d;

    .line 18
    .line 19
    invoke-virtual {v0, p1, p2}, Lf1/d;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    iget p1, p0, Lb1/a;->j:I

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    iput-boolean p2, p0, Lb1/a;->s:Z

    .line 26
    .line 27
    const v0, 0x10800

    .line 28
    .line 29
    .line 30
    or-int/2addr v0, p1

    .line 31
    iput v0, p0, Lb1/a;->j:I

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-boolean v0, p0, Lb1/a;->z:Z

    .line 35
    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    const p3, 0x30800

    .line 39
    .line 40
    .line 41
    or-int/2addr p1, p3

    .line 42
    iput p1, p0, Lb1/a;->j:I

    .line 43
    .line 44
    iput-boolean p2, p0, Lb1/a;->r:Z

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 47
    .line 48
    .line 49
    return-object p0
.end method

.method public final s()Lb1/a;
    .locals 2

    .line 1
    iget-boolean v0, p0, Lb1/a;->y:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lb1/a;->b()Lb1/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lb1/a;->s()Lb1/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0

    .line 14
    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lb1/a;->A:Z

    .line 16
    .line 17
    iget v0, p0, Lb1/a;->j:I

    .line 18
    .line 19
    const/high16 v1, 0x100000

    .line 20
    .line 21
    or-int/2addr v0, v1

    .line 22
    iput v0, p0, Lb1/a;->j:I

    .line 23
    .line 24
    invoke-virtual {p0}, Lb1/a;->l()V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method
