.class public final synthetic Laa/o;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/c;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Laa/o;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Laa/o;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Laa/o;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lta/w0;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v2, v0, Lta/w0;->e:[Ljava/lang/String;

    .line 22
    .line 23
    aget-object v2, v2, p1

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string v2, ": "

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1}, Lta/w0;->g(I)Lra/p;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Lra/p;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    return-object p1

    .line 49
    :pswitch_0
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v0, Lta/s0;

    .line 52
    .line 53
    check-cast p1, Lra/a;

    .line 54
    .line 55
    const-string v1, "$this$buildSerialDescriptor"

    .line 56
    .line 57
    invoke-static {p1, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    iget-object v0, v0, Lta/s0;->b:Ljava/util/List;

    .line 61
    .line 62
    const-string v1, "<set-?>"

    .line 63
    .line 64
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iput-object v0, p1, Lra/a;->b:Ljava/util/List;

    .line 68
    .line 69
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 70
    .line 71
    return-object p1

    .line 72
    :pswitch_1
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, Lra/q;

    .line 75
    .line 76
    check-cast p1, Ljava/lang/Integer;

    .line 77
    .line 78
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    new-instance v1, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    iget-object v2, v0, Lra/q;->f:[Ljava/lang/String;

    .line 88
    .line 89
    aget-object v2, v2, p1

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    const-string v2, ": "

    .line 95
    .line 96
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    iget-object v0, v0, Lra/q;->g:[Lra/p;

    .line 100
    .line 101
    aget-object p1, v0, p1

    .line 102
    .line 103
    invoke-interface {p1}, Lra/p;->h()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    return-object p1

    .line 115
    :pswitch_2
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v0, Lpa/d;

    .line 118
    .line 119
    check-cast p1, Lra/a;

    .line 120
    .line 121
    const-string v1, "$this$buildSerialDescriptor"

    .line 122
    .line 123
    invoke-static {p1, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const-string v1, "type"

    .line 127
    .line 128
    sget-object v2, Lta/i1;->b:Lta/a1;

    .line 129
    .line 130
    invoke-static {p1, v1, v2}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 131
    .line 132
    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 134
    .line 135
    const-string v2, "kotlinx.serialization.Polymorphic<"

    .line 136
    .line 137
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    iget-object v2, v0, Lpa/d;->a:Lz9/c;

    .line 141
    .line 142
    check-cast v2, Lkotlin/jvm/internal/j;

    .line 143
    .line 144
    invoke-virtual {v2}, Lkotlin/jvm/internal/j;->c()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    const/16 v2, 0x3e

    .line 152
    .line 153
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    sget-object v2, Lra/s;->a:Lra/s;

    .line 161
    .line 162
    const/4 v3, 0x0

    .line 163
    new-array v3, v3, [Lra/p;

    .line 164
    .line 165
    new-instance v4, Landroidx/compose/ui/text/f;

    .line 166
    .line 167
    const/16 v5, 0xf

    .line 168
    .line 169
    invoke-direct {v4, v5}, Landroidx/compose/ui/text/f;-><init>(I)V

    .line 170
    .line 171
    .line 172
    invoke-static {v1, v2, v3, v4}, Lpa/e;->e(Ljava/lang/String;Lra/u;[Lra/p;Ls9/c;)Lra/q;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    const-string v2, "value"

    .line 177
    .line 178
    invoke-static {p1, v2, v1}, Lra/a;->a(Lra/a;Ljava/lang/String;Lra/p;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, v0, Lpa/d;->b:Ljava/util/List;

    .line 182
    .line 183
    const-string v1, "<set-?>"

    .line 184
    .line 185
    invoke-static {v0, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    iput-object v0, p1, Lra/a;->b:Ljava/util/List;

    .line 189
    .line 190
    sget-object p1, Ld9/r0;->a:Ld9/r0;

    .line 191
    .line 192
    return-object p1

    .line 193
    :pswitch_3
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 194
    .line 195
    check-cast v0, Lokio/ForwardingFileSystem;

    .line 196
    .line 197
    check-cast p1, Lokio/Path;

    .line 198
    .line 199
    invoke-static {v0, p1}, Lokio/ForwardingFileSystem;->a(Lokio/ForwardingFileSystem;Lokio/Path;)Lokio/Path;

    .line 200
    .line 201
    .line 202
    move-result-object p1

    .line 203
    return-object p1

    .line 204
    :pswitch_4
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v0, Lokhttp3/internal/cache/DiskLruCache;

    .line 207
    .line 208
    check-cast p1, Ljava/io/IOException;

    .line 209
    .line 210
    invoke-static {v0, p1}, Lokhttp3/internal/cache/DiskLruCache;->a(Lokhttp3/internal/cache/DiskLruCache;Ljava/io/IOException;)Ld9/r0;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    return-object p1

    .line 215
    :pswitch_5
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v0, Le9/i;

    .line 218
    .line 219
    check-cast p1, Ljava/util/Map$Entry;

    .line 220
    .line 221
    const-string v1, "it"

    .line 222
    .line 223
    invoke-static {p1, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    new-instance v1, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    const-string v3, "(this Map)"

    .line 236
    .line 237
    if-ne v2, v0, :cond_0

    .line 238
    .line 239
    move-object v2, v3

    .line 240
    goto :goto_0

    .line 241
    :cond_0
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    :goto_0
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    const/16 v2, 0x3d

    .line 249
    .line 250
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object p1

    .line 257
    if-ne p1, v0, :cond_1

    .line 258
    .line 259
    goto :goto_1

    .line 260
    :cond_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v3

    .line 264
    :goto_1
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 265
    .line 266
    .line 267
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 268
    .line 269
    .line 270
    move-result-object p1

    .line 271
    return-object p1

    .line 272
    :pswitch_6
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 273
    .line 274
    check-cast v0, Le9/a;

    .line 275
    .line 276
    if-ne p1, v0, :cond_2

    .line 277
    .line 278
    const-string p1, "(this Collection)"

    .line 279
    .line 280
    goto :goto_2

    .line 281
    :cond_2
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    :goto_2
    return-object p1

    .line 286
    :pswitch_7
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 287
    .line 288
    check-cast v0, Lba/m;

    .line 289
    .line 290
    check-cast p1, Ljava/lang/Integer;

    .line 291
    .line 292
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result p1

    .line 296
    invoke-virtual {v0, p1}, Lba/m;->a(I)Lba/j;

    .line 297
    .line 298
    .line 299
    move-result-object p1

    .line 300
    return-object p1

    .line 301
    :pswitch_8
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 302
    .line 303
    check-cast v0, Landroidx/navigationevent/NavigationEventDispatcher;

    .line 304
    .line 305
    check-cast p1, Landroidx/compose/runtime/DisposableEffectScope;

    .line 306
    .line 307
    invoke-static {v0, p1}, Landroidx/navigationevent/compose/RememberNavigationEventDispatcherOwnerKt;->a(Landroidx/navigationevent/NavigationEventDispatcher;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 308
    .line 309
    .line 310
    move-result-object p1

    .line 311
    return-object p1

    .line 312
    :pswitch_9
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 313
    .line 314
    check-cast v0, Landroidx/navigationevent/compose/NavigationEventState;

    .line 315
    .line 316
    check-cast p1, Landroidx/navigationevent/NavigationEventTransitionState;

    .line 317
    .line 318
    invoke-static {v0, p1}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->j(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    return-object p1

    .line 323
    :pswitch_a
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v0, Landroidx/compose/ui/unit/Density;

    .line 326
    .line 327
    check-cast p1, Landroidx/compose/ui/text/font/FontVariation$Setting;

    .line 328
    .line 329
    invoke-static {v0, p1}, Landroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt;->a(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontVariation$Setting;)Ljava/lang/CharSequence;

    .line 330
    .line 331
    .line 332
    move-result-object p1

    .line 333
    return-object p1

    .line 334
    :pswitch_b
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 335
    .line 336
    check-cast v0, Landroidx/compose/runtime/snapshots/SnapshotStateObserver;

    .line 337
    .line 338
    invoke-static {v0, p1}, Landroidx/compose/runtime/snapshots/SnapshotStateObserver;->c(Landroidx/compose/runtime/snapshots/SnapshotStateObserver;Ljava/lang/Object;)Ld9/r0;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    return-object p1

    .line 343
    :pswitch_c
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 344
    .line 345
    check-cast v0, Ls9/c;

    .line 346
    .line 347
    check-cast p1, Landroidx/compose/runtime/snapshots/SnapshotIdSet;

    .line 348
    .line 349
    invoke-static {v0, p1}, Landroidx/compose/runtime/snapshots/SnapshotKt;->b(Ls9/c;Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/Snapshot;

    .line 350
    .line 351
    .line 352
    move-result-object p1

    .line 353
    return-object p1

    .line 354
    :pswitch_d
    iget-object v0, p0, Laa/o;->k:Ljava/lang/Object;

    .line 355
    .line 356
    check-cast v0, Ls9/a;

    .line 357
    .line 358
    const-string v1, "it"

    .line 359
    .line 360
    invoke-static {p1, v1}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    invoke-interface {v0}, Ls9/a;->invoke()Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object p1

    .line 367
    return-object p1

    .line 368
    nop

    .line 369
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
