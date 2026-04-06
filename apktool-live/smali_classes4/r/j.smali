.class public final synthetic Lr/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:Ljava/io/Serializable;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput p2, p0, Lr/j;->j:I

    iput-object p1, p0, Lr/j;->k:Ljava/lang/Object;

    iput-object p3, p0, Lr/j;->l:Ljava/lang/String;

    iput-object p4, p0, Lr/j;->m:Ljava/io/Serializable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/work/impl/Processor;Ljava/util/ArrayList;Ljava/lang/String;)V
    .locals 1

    .line 2
    const/4 v0, 0x2

    iput v0, p0, Lr/j;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr/j;->k:Ljava/lang/Object;

    iput-object p2, p0, Lr/j;->m:Ljava/io/Serializable;

    iput-object p3, p0, Lr/j;->l:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 11

    .line 1
    iget v0, p0, Lr/j;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lr/j;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Landroidx/work/impl/Processor;

    .line 9
    .line 10
    iget-object v1, p0, Lr/j;->m:Ljava/io/Serializable;

    .line 11
    .line 12
    check-cast v1, Ljava/util/ArrayList;

    .line 13
    .line 14
    iget-object v2, p0, Lr/j;->l:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v0, v1, v2}, Landroidx/work/impl/Processor;->b(Landroidx/work/impl/Processor;Ljava/util/ArrayList;Ljava/lang/String;)Landroidx/work/impl/model/WorkSpec;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0

    .line 21
    :pswitch_0
    iget-object v0, p0, Lr/j;->k:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Landroid/content/Context;

    .line 24
    .line 25
    iget-object v1, p0, Lr/j;->l:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v2, p0, Lr/j;->m:Ljava/io/Serializable;

    .line 28
    .line 29
    check-cast v2, Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v0, v1, v2}, Lr/m;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lr/b0;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0

    .line 36
    :pswitch_1
    iget-object v0, p0, Lr/j;->k:Ljava/lang/Object;

    .line 37
    .line 38
    move-object v2, v0

    .line 39
    check-cast v2, Landroid/content/Context;

    .line 40
    .line 41
    iget-object v3, p0, Lr/j;->l:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v0, p0, Lr/j;->m:Ljava/io/Serializable;

    .line 44
    .line 45
    move-object v6, v0

    .line 46
    check-cast v6, Ljava/lang/String;

    .line 47
    .line 48
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 49
    .line 50
    if-nez v0, :cond_3

    .line 51
    .line 52
    const-class v1, Lb0/g;

    .line 53
    .line 54
    monitor-enter v1

    .line 55
    :try_start_0
    sget-object v0, Lr/d;->a:Lb0/g;

    .line 56
    .line 57
    if-nez v0, :cond_2

    .line 58
    .line 59
    new-instance v0, Lb0/g;

    .line 60
    .line 61
    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    sget-object v5, Lr/d;->b:Lb0/f;

    .line 66
    .line 67
    if-nez v5, :cond_1

    .line 68
    .line 69
    const-class v5, Lb0/f;

    .line 70
    .line 71
    monitor-enter v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 72
    :try_start_1
    sget-object v7, Lr/d;->b:Lb0/f;

    .line 73
    .line 74
    if-nez v7, :cond_0

    .line 75
    .line 76
    new-instance v7, Lb0/f;

    .line 77
    .line 78
    new-instance v8, Landroidx/work/impl/b;

    .line 79
    .line 80
    invoke-direct {v8, v4}, Landroidx/work/impl/b;-><init>(Landroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    invoke-direct {v7, v8}, Lb0/f;-><init>(Lb0/d;)V

    .line 84
    .line 85
    .line 86
    sput-object v7, Lr/d;->b:Lb0/f;

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :catchall_0
    move-exception v0

    .line 90
    goto :goto_1

    .line 91
    :cond_0
    :goto_0
    monitor-exit v5

    .line 92
    move-object v5, v7

    .line 93
    goto :goto_2

    .line 94
    :goto_1
    monitor-exit v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 95
    :try_start_2
    throw v0

    .line 96
    :cond_1
    :goto_2
    new-instance v4, Lb0/b;

    .line 97
    .line 98
    invoke-direct {v4}, Lb0/b;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-direct {v0, v5, v4}, Lb0/g;-><init>(Lb0/f;Lb0/e;)V

    .line 102
    .line 103
    .line 104
    sput-object v0, Lr/d;->a:Lb0/g;

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    goto :goto_4

    .line 109
    :cond_2
    :goto_3
    monitor-exit v1

    .line 110
    :cond_3
    move-object v1, v0

    .line 111
    goto :goto_5

    .line 112
    :goto_4
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 113
    throw v0

    .line 114
    :goto_5
    const/4 v4, 0x2

    .line 115
    const/4 v5, 0x1

    .line 116
    const/4 v7, 0x0

    .line 117
    if-eqz v6, :cond_8

    .line 118
    .line 119
    iget-object v0, v1, Lb0/g;->a:Lb0/f;

    .line 120
    .line 121
    if-nez v0, :cond_4

    .line 122
    .line 123
    goto :goto_8

    .line 124
    :cond_4
    :try_start_3
    invoke-virtual {v0, v3}, Lb0/f;->b(Ljava/lang/String;)Ljava/io/File;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-nez v0, :cond_5

    .line 129
    .line 130
    :catch_0
    move-object v0, v7

    .line 131
    goto :goto_7

    .line 132
    :cond_5
    new-instance v8, Ljava/io/FileInputStream;

    .line 133
    .line 134
    invoke-direct {v8, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catch Ljava/io/FileNotFoundException; {:try_start_3 .. :try_end_3} :catch_0

    .line 135
    .line 136
    .line 137
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v9

    .line 141
    const-string v10, ".zip"

    .line 142
    .line 143
    invoke-virtual {v9, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-eqz v9, :cond_6

    .line 148
    .line 149
    sget-object v9, Lb0/c;->l:Lb0/c;

    .line 150
    .line 151
    goto :goto_6

    .line 152
    :cond_6
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    const-string v10, ".gz"

    .line 157
    .line 158
    invoke-virtual {v9, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 159
    .line 160
    .line 161
    move-result v9

    .line 162
    if-eqz v9, :cond_7

    .line 163
    .line 164
    sget-object v9, Lb0/c;->m:Lb0/c;

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_7
    sget-object v9, Lb0/c;->k:Lb0/c;

    .line 168
    .line 169
    :goto_6
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    invoke-static {}, Le0/e;->a()V

    .line 173
    .line 174
    .line 175
    new-instance v0, Landroid/util/Pair;

    .line 176
    .line 177
    invoke-direct {v0, v9, v8}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    :goto_7
    if-nez v0, :cond_9

    .line 181
    .line 182
    :cond_8
    :goto_8
    move-object v0, v7

    .line 183
    goto :goto_a

    .line 184
    :cond_9
    iget-object v8, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 185
    .line 186
    check-cast v8, Lb0/c;

    .line 187
    .line 188
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 189
    .line 190
    check-cast v0, Ljava/io/InputStream;

    .line 191
    .line 192
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    if-eq v8, v5, :cond_b

    .line 197
    .line 198
    if-eq v8, v4, :cond_a

    .line 199
    .line 200
    invoke-static {v6, v0}, Lr/m;->d(Ljava/lang/String;Ljava/io/InputStream;)Lr/b0;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    goto :goto_9

    .line 205
    :cond_a
    :try_start_4
    new-instance v8, Ljava/util/zip/GZIPInputStream;

    .line 206
    .line 207
    invoke-direct {v8, v0}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V

    .line 208
    .line 209
    .line 210
    invoke-static {v6, v8}, Lr/m;->d(Ljava/lang/String;Ljava/io/InputStream;)Lr/b0;

    .line 211
    .line 212
    .line 213
    move-result-object v0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 214
    goto :goto_9

    .line 215
    :catch_1
    move-exception v0

    .line 216
    new-instance v8, Lr/b0;

    .line 217
    .line 218
    invoke-direct {v8, v0}, Lr/b0;-><init>(Ljava/lang/Throwable;)V

    .line 219
    .line 220
    .line 221
    move-object v0, v8

    .line 222
    goto :goto_9

    .line 223
    :cond_b
    new-instance v8, Ljava/util/zip/ZipInputStream;

    .line 224
    .line 225
    invoke-direct {v8, v0}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    .line 226
    .line 227
    .line 228
    invoke-static {v2, v8, v6}, Lr/m;->g(Landroid/content/Context;Ljava/util/zip/ZipInputStream;Ljava/lang/String;)Lr/b0;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    :goto_9
    iget-object v0, v0, Lr/b0;->a:Ljava/lang/Object;

    .line 233
    .line 234
    if-eqz v0, :cond_8

    .line 235
    .line 236
    check-cast v0, Lr/i;

    .line 237
    .line 238
    :goto_a
    if-eqz v0, :cond_c

    .line 239
    .line 240
    new-instance v1, Lr/b0;

    .line 241
    .line 242
    invoke-direct {v1, v0}, Lr/b0;-><init>(Ljava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    goto :goto_f

    .line 246
    :cond_c
    invoke-static {}, Le0/e;->a()V

    .line 247
    .line 248
    .line 249
    const-string v8, "LottieFetchResult close failed "

    .line 250
    .line 251
    invoke-static {}, Le0/e;->a()V

    .line 252
    .line 253
    .line 254
    :try_start_5
    iget-object v0, v1, Lb0/g;->b:Lb0/e;

    .line 255
    .line 256
    check-cast v0, Lb0/b;

    .line 257
    .line 258
    invoke-virtual {v0, v3}, Lb0/b;->a(Ljava/lang/String;)Lb0/a;

    .line 259
    .line 260
    .line 261
    move-result-object v7
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 262
    const/4 v0, 0x0

    .line 263
    :try_start_6
    iget-object v9, v7, Lb0/a;->j:Ljava/net/HttpURLConnection;

    .line 264
    .line 265
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 266
    .line 267
    .line 268
    move-result v9

    .line 269
    div-int/lit8 v9, v9, 0x64
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 270
    .line 271
    if-ne v9, v4, :cond_d

    .line 272
    .line 273
    goto :goto_c

    .line 274
    :catch_2
    :cond_d
    move v5, v0

    .line 275
    goto :goto_c

    .line 276
    :goto_b
    move-object v1, v0

    .line 277
    goto :goto_10

    .line 278
    :goto_c
    if-eqz v5, :cond_e

    .line 279
    .line 280
    :try_start_7
    iget-object v0, v7, Lb0/a;->j:Ljava/net/HttpURLConnection;

    .line 281
    .line 282
    invoke-virtual {v0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    iget-object v0, v7, Lb0/a;->j:Ljava/net/HttpURLConnection;

    .line 287
    .line 288
    invoke-virtual {v0}, Ljava/net/URLConnection;->getContentType()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v5

    .line 292
    invoke-virtual/range {v1 .. v6}, Lb0/g;->a(Landroid/content/Context;Ljava/lang/String;Ljava/io/InputStream;Ljava/lang/String;Ljava/lang/String;)Lr/b0;

    .line 293
    .line 294
    .line 295
    move-result-object v1

    .line 296
    iget-object v0, v1, Lr/b0;->a:Ljava/lang/Object;

    .line 297
    .line 298
    invoke-static {}, Le0/e;->a()V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 299
    .line 300
    .line 301
    :goto_d
    :try_start_8
    invoke-virtual {v7}, Lb0/a;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_4

    .line 302
    .line 303
    .line 304
    goto :goto_f

    .line 305
    :catchall_2
    move-exception v0

    .line 306
    goto :goto_b

    .line 307
    :catch_3
    move-exception v0

    .line 308
    goto :goto_e

    .line 309
    :cond_e
    :try_start_9
    new-instance v1, Lr/b0;

    .line 310
    .line 311
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 312
    .line 313
    invoke-virtual {v7}, Lb0/a;->a()Ljava/lang/String;

    .line 314
    .line 315
    .line 316
    move-result-object v2

    .line 317
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-direct {v1, v0}, Lr/b0;-><init>(Ljava/lang/Throwable;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_3
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    .line 321
    .line 322
    .line 323
    goto :goto_d

    .line 324
    :goto_e
    :try_start_a
    new-instance v1, Lr/b0;

    .line 325
    .line 326
    invoke-direct {v1, v0}, Lr/b0;-><init>(Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 327
    .line 328
    .line 329
    if-eqz v7, :cond_f

    .line 330
    .line 331
    :try_start_b
    invoke-interface {v7}, Ljava/io/Closeable;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_4

    .line 332
    .line 333
    .line 334
    goto :goto_f

    .line 335
    :catch_4
    move-exception v0

    .line 336
    invoke-static {v8, v0}, Le0/e;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 337
    .line 338
    .line 339
    :cond_f
    :goto_f
    if-eqz v6, :cond_10

    .line 340
    .line 341
    iget-object v0, v1, Lr/b0;->a:Ljava/lang/Object;

    .line 342
    .line 343
    if-eqz v0, :cond_10

    .line 344
    .line 345
    sget-object v2, Lx/h;->b:Lx/h;

    .line 346
    .line 347
    check-cast v0, Lr/i;

    .line 348
    .line 349
    iget-object v2, v2, Lx/h;->a:Landroidx/collection/LruCache;

    .line 350
    .line 351
    invoke-virtual {v2, v6, v0}, Landroidx/collection/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    :cond_10
    return-object v1

    .line 355
    :goto_10
    if-eqz v7, :cond_11

    .line 356
    .line 357
    :try_start_c
    invoke-interface {v7}, Ljava/io/Closeable;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_5

    .line 358
    .line 359
    .line 360
    goto :goto_11

    .line 361
    :catch_5
    move-exception v0

    .line 362
    invoke-static {v8, v0}, Le0/e;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 363
    .line 364
    .line 365
    :cond_11
    :goto_11
    throw v1

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
