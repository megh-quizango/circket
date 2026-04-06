.class final Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;
.super Lkotlin/jvm/internal/t;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/ScaffoldKt;->ScaffoldLayout-FMILGgc(ILs9/e;Ls9/f;Ls9/e;Ls9/e;Landroidx/compose/foundation/layout/WindowInsets;Ls9/e;Landroidx/compose/runtime/Composer;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/t;",
        "Ls9/e;"
    }
.end annotation


# instance fields
.field final synthetic $bottomBar:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $content:Ls9/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/f;"
        }
    .end annotation
.end field

.field final synthetic $contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

.field final synthetic $fab:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $fabPosition:I

.field final synthetic $snackbar:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field

.field final synthetic $topBar:Ls9/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls9/e;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ls9/e;Ls9/e;Ls9/e;ILandroidx/compose/foundation/layout/WindowInsets;Ls9/e;Ls9/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ls9/e;",
            "Ls9/e;",
            "Ls9/e;",
            "I",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "Ls9/e;",
            "Ls9/f;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$topBar:Ls9/e;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$snackbar:Ls9/e;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$fab:Ls9/e;

    .line 6
    .line 7
    iput p4, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$fabPosition:I

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 10
    .line 11
    iput-object p6, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$bottomBar:Ls9/e;

    .line 12
    .line 13
    iput-object p7, p0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$content:Ls9/f;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/t;-><init>(I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Landroidx/compose/ui/layout/SubcomposeMeasureScope;

    .line 2
    .line 3
    check-cast p2, Landroidx/compose/ui/unit/Constraints;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/unit/Constraints;->unbox-impl()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, p1, v0, v1}, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->invoke-0kLqBqw(Landroidx/compose/ui/layout/SubcomposeMeasureScope;J)Landroidx/compose/ui/layout/MeasureResult;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final invoke-0kLqBqw(Landroidx/compose/ui/layout/SubcomposeMeasureScope;J)Landroidx/compose/ui/layout/MeasureResult;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/Constraints;->getMaxWidth-impl(J)I

    .line 6
    .line 7
    .line 8
    move-result v9

    .line 9
    invoke-static/range {p2 .. p3}, Landroidx/compose/ui/unit/Constraints;->getMaxHeight-impl(J)I

    .line 10
    .line 11
    .line 12
    move-result v11

    .line 13
    const/16 v18, 0xa

    .line 14
    .line 15
    const/16 v19, 0x0

    .line 16
    .line 17
    const/4 v14, 0x0

    .line 18
    const/4 v15, 0x0

    .line 19
    const/16 v16, 0x0

    .line 20
    .line 21
    const/16 v17, 0x0

    .line 22
    .line 23
    move-wide/from16 v12, p2

    .line 24
    .line 25
    invoke-static/range {v12 .. v19}, Landroidx/compose/ui/unit/Constraints;->copy-Zbe2FdA$default(JIIIIILjava/lang/Object;)J

    .line 26
    .line 27
    .line 28
    move-result-wide v12

    .line 29
    sget-object v2, Landroidx/compose/material3/ScaffoldLayoutContent;->TopBar:Landroidx/compose/material3/ScaffoldLayoutContent;

    .line 30
    .line 31
    iget-object v3, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$topBar:Ls9/e;

    .line 32
    .line 33
    invoke-interface {v1, v2, v3}, Landroidx/compose/ui/layout/SubcomposeMeasureScope;->subcompose(Ljava/lang/Object;Ls9/e;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    new-instance v3, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    const/4 v10, 0x0

    .line 51
    move v5, v10

    .line 52
    :goto_0
    if-ge v5, v4, :cond_0

    .line 53
    .line 54
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    check-cast v6, Landroidx/compose/ui/layout/Measurable;

    .line 59
    .line 60
    invoke-interface {v6, v12, v13}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    add-int/lit8 v5, v5, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    const/4 v14, 0x1

    .line 75
    if-eqz v2, :cond_1

    .line 76
    .line 77
    const/4 v2, 0x0

    .line 78
    goto :goto_2

    .line 79
    :cond_1
    invoke-virtual {v3, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    move-object v5, v2

    .line 84
    check-cast v5, Landroidx/compose/ui/layout/Placeable;

    .line 85
    .line 86
    invoke-virtual {v5}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result v5

    .line 90
    invoke-static {v3}, Le9/d0;->h(Ljava/util/List;)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-gt v14, v6, :cond_3

    .line 95
    .line 96
    move v7, v14

    .line 97
    :goto_1
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v8

    .line 101
    move-object v15, v8

    .line 102
    check-cast v15, Landroidx/compose/ui/layout/Placeable;

    .line 103
    .line 104
    invoke-virtual {v15}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 105
    .line 106
    .line 107
    move-result v15

    .line 108
    if-ge v5, v15, :cond_2

    .line 109
    .line 110
    move-object v2, v8

    .line 111
    move v5, v15

    .line 112
    :cond_2
    if-eq v7, v6, :cond_3

    .line 113
    .line 114
    add-int/lit8 v7, v7, 0x1

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_3
    :goto_2
    check-cast v2, Landroidx/compose/ui/layout/Placeable;

    .line 118
    .line 119
    if-eqz v2, :cond_4

    .line 120
    .line 121
    invoke-virtual {v2}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    move v5, v2

    .line 126
    goto :goto_3

    .line 127
    :cond_4
    move v5, v10

    .line 128
    :goto_3
    sget-object v2, Landroidx/compose/material3/ScaffoldLayoutContent;->Snackbar:Landroidx/compose/material3/ScaffoldLayoutContent;

    .line 129
    .line 130
    iget-object v6, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$snackbar:Ls9/e;

    .line 131
    .line 132
    invoke-interface {v1, v2, v6}, Landroidx/compose/ui/layout/SubcomposeMeasureScope;->subcompose(Ljava/lang/Object;Ls9/e;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    iget-object v6, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 137
    .line 138
    new-instance v15, Ljava/util/ArrayList;

    .line 139
    .line 140
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 141
    .line 142
    .line 143
    move-result v7

    .line 144
    invoke-direct {v15, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    move v8, v10

    .line 152
    :goto_4
    if-ge v8, v7, :cond_5

    .line 153
    .line 154
    invoke-interface {v2, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v16

    .line 158
    move-object/from16 v4, v16

    .line 159
    .line 160
    check-cast v4, Landroidx/compose/ui/layout/Measurable;

    .line 161
    .line 162
    invoke-interface {v1}, Landroidx/compose/ui/layout/IntrinsicMeasureScope;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 163
    .line 164
    .line 165
    move-result-object v14

    .line 166
    invoke-interface {v6, v1, v14}, Landroidx/compose/foundation/layout/WindowInsets;->getLeft(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I

    .line 167
    .line 168
    .line 169
    move-result v14

    .line 170
    invoke-interface {v1}, Landroidx/compose/ui/layout/IntrinsicMeasureScope;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    invoke-interface {v6, v1, v10}, Landroidx/compose/foundation/layout/WindowInsets;->getRight(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I

    .line 175
    .line 176
    .line 177
    move-result v10

    .line 178
    move-object/from16 v17, v2

    .line 179
    .line 180
    invoke-interface {v6, v1}, Landroidx/compose/foundation/layout/WindowInsets;->getBottom(Landroidx/compose/ui/unit/Density;)I

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    neg-int v14, v14

    .line 185
    sub-int/2addr v14, v10

    .line 186
    neg-int v2, v2

    .line 187
    move-object v10, v3

    .line 188
    invoke-static {v12, v13, v14, v2}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U(JII)J

    .line 189
    .line 190
    .line 191
    move-result-wide v2

    .line 192
    invoke-interface {v4, v2, v3}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    add-int/lit8 v8, v8, 0x1

    .line 200
    .line 201
    move-object v3, v10

    .line 202
    move-object/from16 v2, v17

    .line 203
    .line 204
    const/4 v10, 0x0

    .line 205
    const/4 v14, 0x1

    .line 206
    goto :goto_4

    .line 207
    :cond_5
    move-object v10, v3

    .line 208
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-eqz v2, :cond_6

    .line 213
    .line 214
    const/4 v3, 0x0

    .line 215
    goto :goto_6

    .line 216
    :cond_6
    const/4 v2, 0x0

    .line 217
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    move-object v2, v3

    .line 222
    check-cast v2, Landroidx/compose/ui/layout/Placeable;

    .line 223
    .line 224
    invoke-virtual {v2}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 225
    .line 226
    .line 227
    move-result v2

    .line 228
    invoke-static {v15}, Le9/d0;->h(Ljava/util/List;)I

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    const/4 v6, 0x1

    .line 233
    if-gt v6, v4, :cond_9

    .line 234
    .line 235
    move-object v6, v3

    .line 236
    move v3, v2

    .line 237
    const/4 v2, 0x1

    .line 238
    :goto_5
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v7

    .line 242
    move-object v8, v7

    .line 243
    check-cast v8, Landroidx/compose/ui/layout/Placeable;

    .line 244
    .line 245
    invoke-virtual {v8}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 246
    .line 247
    .line 248
    move-result v8

    .line 249
    if-ge v3, v8, :cond_7

    .line 250
    .line 251
    move-object v6, v7

    .line 252
    move v3, v8

    .line 253
    :cond_7
    if-eq v2, v4, :cond_8

    .line 254
    .line 255
    add-int/lit8 v2, v2, 0x1

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_8
    move-object v3, v6

    .line 259
    :cond_9
    :goto_6
    check-cast v3, Landroidx/compose/ui/layout/Placeable;

    .line 260
    .line 261
    if-eqz v3, :cond_a

    .line 262
    .line 263
    invoke-virtual {v3}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 264
    .line 265
    .line 266
    move-result v2

    .line 267
    goto :goto_7

    .line 268
    :cond_a
    const/4 v2, 0x0

    .line 269
    :goto_7
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 270
    .line 271
    .line 272
    move-result v3

    .line 273
    if-eqz v3, :cond_b

    .line 274
    .line 275
    const/4 v4, 0x0

    .line 276
    goto :goto_9

    .line 277
    :cond_b
    const/4 v3, 0x0

    .line 278
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v4

    .line 282
    move-object v3, v4

    .line 283
    check-cast v3, Landroidx/compose/ui/layout/Placeable;

    .line 284
    .line 285
    invoke-virtual {v3}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    invoke-static {v15}, Le9/d0;->h(Ljava/util/List;)I

    .line 290
    .line 291
    .line 292
    move-result v6

    .line 293
    const/4 v7, 0x1

    .line 294
    if-gt v7, v6, :cond_e

    .line 295
    .line 296
    move-object v7, v4

    .line 297
    move v4, v3

    .line 298
    const/4 v3, 0x1

    .line 299
    :goto_8
    invoke-virtual {v15, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object v8

    .line 303
    move-object v14, v8

    .line 304
    check-cast v14, Landroidx/compose/ui/layout/Placeable;

    .line 305
    .line 306
    invoke-virtual {v14}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 307
    .line 308
    .line 309
    move-result v14

    .line 310
    if-ge v4, v14, :cond_c

    .line 311
    .line 312
    move-object v7, v8

    .line 313
    move v4, v14

    .line 314
    :cond_c
    if-eq v3, v6, :cond_d

    .line 315
    .line 316
    add-int/lit8 v3, v3, 0x1

    .line 317
    .line 318
    goto :goto_8

    .line 319
    :cond_d
    move-object v4, v7

    .line 320
    :cond_e
    :goto_9
    check-cast v4, Landroidx/compose/ui/layout/Placeable;

    .line 321
    .line 322
    if-eqz v4, :cond_f

    .line 323
    .line 324
    invoke-virtual {v4}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 325
    .line 326
    .line 327
    move-result v3

    .line 328
    move v14, v3

    .line 329
    goto :goto_a

    .line 330
    :cond_f
    const/4 v14, 0x0

    .line 331
    :goto_a
    sget-object v3, Landroidx/compose/material3/ScaffoldLayoutContent;->Fab:Landroidx/compose/material3/ScaffoldLayoutContent;

    .line 332
    .line 333
    iget-object v4, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$fab:Ls9/e;

    .line 334
    .line 335
    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/layout/SubcomposeMeasureScope;->subcompose(Ljava/lang/Object;Ls9/e;)Ljava/util/List;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    iget-object v4, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 340
    .line 341
    move/from16 v17, v14

    .line 342
    .line 343
    new-instance v14, Ljava/util/ArrayList;

    .line 344
    .line 345
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 346
    .line 347
    .line 348
    move-result v6

    .line 349
    invoke-direct {v14, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 353
    .line 354
    .line 355
    move-result v6

    .line 356
    const/4 v7, 0x0

    .line 357
    :goto_b
    if-ge v7, v6, :cond_12

    .line 358
    .line 359
    invoke-interface {v3, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 360
    .line 361
    .line 362
    move-result-object v8

    .line 363
    check-cast v8, Landroidx/compose/ui/layout/Measurable;

    .line 364
    .line 365
    move/from16 v18, v2

    .line 366
    .line 367
    invoke-interface {v1}, Landroidx/compose/ui/layout/IntrinsicMeasureScope;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 368
    .line 369
    .line 370
    move-result-object v2

    .line 371
    invoke-interface {v4, v1, v2}, Landroidx/compose/foundation/layout/WindowInsets;->getLeft(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I

    .line 372
    .line 373
    .line 374
    move-result v2

    .line 375
    move-object/from16 v19, v3

    .line 376
    .line 377
    invoke-interface {v1}, Landroidx/compose/ui/layout/IntrinsicMeasureScope;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 378
    .line 379
    .line 380
    move-result-object v3

    .line 381
    invoke-interface {v4, v1, v3}, Landroidx/compose/foundation/layout/WindowInsets;->getRight(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;)I

    .line 382
    .line 383
    .line 384
    move-result v3

    .line 385
    move/from16 v20, v3

    .line 386
    .line 387
    invoke-interface {v4, v1}, Landroidx/compose/foundation/layout/WindowInsets;->getBottom(Landroidx/compose/ui/unit/Density;)I

    .line 388
    .line 389
    .line 390
    move-result v3

    .line 391
    neg-int v2, v2

    .line 392
    sub-int v2, v2, v20

    .line 393
    .line 394
    neg-int v3, v3

    .line 395
    invoke-static {v12, v13, v2, v3}, Landroidx/compose/ui/unit/ConstraintsKt;->offset-NN6Ew-U(JII)J

    .line 396
    .line 397
    .line 398
    move-result-wide v2

    .line 399
    invoke-interface {v8, v2, v3}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 400
    .line 401
    .line 402
    move-result-object v2

    .line 403
    invoke-virtual {v2}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 404
    .line 405
    .line 406
    move-result v3

    .line 407
    if-eqz v3, :cond_10

    .line 408
    .line 409
    invoke-virtual {v2}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 410
    .line 411
    .line 412
    move-result v3

    .line 413
    if-eqz v3, :cond_10

    .line 414
    .line 415
    goto :goto_c

    .line 416
    :cond_10
    const/4 v2, 0x0

    .line 417
    :goto_c
    if-eqz v2, :cond_11

    .line 418
    .line 419
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 420
    .line 421
    .line 422
    :cond_11
    add-int/lit8 v7, v7, 0x1

    .line 423
    .line 424
    move/from16 v2, v18

    .line 425
    .line 426
    move-object/from16 v3, v19

    .line 427
    .line 428
    goto :goto_b

    .line 429
    :cond_12
    move/from16 v18, v2

    .line 430
    .line 431
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 432
    .line 433
    .line 434
    move-result v2

    .line 435
    if-nez v2, :cond_20

    .line 436
    .line 437
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 438
    .line 439
    .line 440
    move-result v2

    .line 441
    if-eqz v2, :cond_13

    .line 442
    .line 443
    const/4 v3, 0x0

    .line 444
    goto :goto_e

    .line 445
    :cond_13
    const/4 v2, 0x0

    .line 446
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 447
    .line 448
    .line 449
    move-result-object v3

    .line 450
    move-object v2, v3

    .line 451
    check-cast v2, Landroidx/compose/ui/layout/Placeable;

    .line 452
    .line 453
    invoke-virtual {v2}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 454
    .line 455
    .line 456
    move-result v2

    .line 457
    invoke-static {v14}, Le9/d0;->h(Ljava/util/List;)I

    .line 458
    .line 459
    .line 460
    move-result v4

    .line 461
    const/4 v6, 0x1

    .line 462
    if-gt v6, v4, :cond_16

    .line 463
    .line 464
    move-object v6, v3

    .line 465
    move v3, v2

    .line 466
    const/4 v2, 0x1

    .line 467
    :goto_d
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 468
    .line 469
    .line 470
    move-result-object v7

    .line 471
    move-object v8, v7

    .line 472
    check-cast v8, Landroidx/compose/ui/layout/Placeable;

    .line 473
    .line 474
    invoke-virtual {v8}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 475
    .line 476
    .line 477
    move-result v8

    .line 478
    if-ge v3, v8, :cond_14

    .line 479
    .line 480
    move-object v6, v7

    .line 481
    move v3, v8

    .line 482
    :cond_14
    if-eq v2, v4, :cond_15

    .line 483
    .line 484
    add-int/lit8 v2, v2, 0x1

    .line 485
    .line 486
    goto :goto_d

    .line 487
    :cond_15
    move-object v3, v6

    .line 488
    :cond_16
    :goto_e
    invoke-static {v3}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 489
    .line 490
    .line 491
    check-cast v3, Landroidx/compose/ui/layout/Placeable;

    .line 492
    .line 493
    invoke-virtual {v3}, Landroidx/compose/ui/layout/Placeable;->getWidth()I

    .line 494
    .line 495
    .line 496
    move-result v2

    .line 497
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    .line 498
    .line 499
    .line 500
    move-result v3

    .line 501
    if-eqz v3, :cond_17

    .line 502
    .line 503
    move/from16 v20, v5

    .line 504
    .line 505
    const/4 v4, 0x0

    .line 506
    goto :goto_10

    .line 507
    :cond_17
    const/4 v3, 0x0

    .line 508
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v4

    .line 512
    move-object v3, v4

    .line 513
    check-cast v3, Landroidx/compose/ui/layout/Placeable;

    .line 514
    .line 515
    invoke-virtual {v3}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    invoke-static {v14}, Le9/d0;->h(Ljava/util/List;)I

    .line 520
    .line 521
    .line 522
    move-result v6

    .line 523
    const/4 v7, 0x1

    .line 524
    if-gt v7, v6, :cond_1a

    .line 525
    .line 526
    move-object v7, v4

    .line 527
    move v4, v3

    .line 528
    const/4 v3, 0x1

    .line 529
    :goto_f
    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v8

    .line 533
    move-object/from16 v19, v8

    .line 534
    .line 535
    check-cast v19, Landroidx/compose/ui/layout/Placeable;

    .line 536
    .line 537
    move/from16 v20, v5

    .line 538
    .line 539
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 540
    .line 541
    .line 542
    move-result v5

    .line 543
    if-ge v4, v5, :cond_18

    .line 544
    .line 545
    move v4, v5

    .line 546
    move-object v7, v8

    .line 547
    :cond_18
    if-eq v3, v6, :cond_19

    .line 548
    .line 549
    add-int/lit8 v3, v3, 0x1

    .line 550
    .line 551
    move/from16 v5, v20

    .line 552
    .line 553
    goto :goto_f

    .line 554
    :cond_19
    move-object v4, v7

    .line 555
    goto :goto_10

    .line 556
    :cond_1a
    move/from16 v20, v5

    .line 557
    .line 558
    :goto_10
    invoke-static {v4}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 559
    .line 560
    .line 561
    check-cast v4, Landroidx/compose/ui/layout/Placeable;

    .line 562
    .line 563
    invoke-virtual {v4}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 564
    .line 565
    .line 566
    move-result v3

    .line 567
    iget v4, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$fabPosition:I

    .line 568
    .line 569
    sget-object v5, Landroidx/compose/material3/FabPosition;->Companion:Landroidx/compose/material3/FabPosition$Companion;

    .line 570
    .line 571
    invoke-virtual {v5}, Landroidx/compose/material3/FabPosition$Companion;->getStart-ERTFSPs()I

    .line 572
    .line 573
    .line 574
    move-result v6

    .line 575
    invoke-static {v4, v6}, Landroidx/compose/material3/FabPosition;->equals-impl0(II)Z

    .line 576
    .line 577
    .line 578
    move-result v6

    .line 579
    if-eqz v6, :cond_1c

    .line 580
    .line 581
    invoke-interface {v1}, Landroidx/compose/ui/layout/IntrinsicMeasureScope;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 582
    .line 583
    .line 584
    move-result-object v4

    .line 585
    sget-object v5, Landroidx/compose/ui/unit/LayoutDirection;->Ltr:Landroidx/compose/ui/unit/LayoutDirection;

    .line 586
    .line 587
    if-ne v4, v5, :cond_1b

    .line 588
    .line 589
    invoke-static {}, Landroidx/compose/material3/ScaffoldKt;->access$getFabSpacing$p()F

    .line 590
    .line 591
    .line 592
    move-result v4

    .line 593
    invoke-interface {v1, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 594
    .line 595
    .line 596
    move-result v4

    .line 597
    goto :goto_13

    .line 598
    :cond_1b
    invoke-static {}, Landroidx/compose/material3/ScaffoldKt;->access$getFabSpacing$p()F

    .line 599
    .line 600
    .line 601
    move-result v4

    .line 602
    invoke-interface {v1, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 603
    .line 604
    .line 605
    move-result v4

    .line 606
    :goto_11
    sub-int v4, v9, v4

    .line 607
    .line 608
    sub-int/2addr v4, v2

    .line 609
    goto :goto_13

    .line 610
    :cond_1c
    invoke-virtual {v5}, Landroidx/compose/material3/FabPosition$Companion;->getEnd-ERTFSPs()I

    .line 611
    .line 612
    .line 613
    move-result v6

    .line 614
    invoke-static {v4, v6}, Landroidx/compose/material3/FabPosition;->equals-impl0(II)Z

    .line 615
    .line 616
    .line 617
    move-result v6

    .line 618
    if-eqz v6, :cond_1d

    .line 619
    .line 620
    const/4 v4, 0x1

    .line 621
    goto :goto_12

    .line 622
    :cond_1d
    invoke-virtual {v5}, Landroidx/compose/material3/FabPosition$Companion;->getEndOverlay-ERTFSPs()I

    .line 623
    .line 624
    .line 625
    move-result v5

    .line 626
    invoke-static {v4, v5}, Landroidx/compose/material3/FabPosition;->equals-impl0(II)Z

    .line 627
    .line 628
    .line 629
    move-result v4

    .line 630
    :goto_12
    if-eqz v4, :cond_1f

    .line 631
    .line 632
    invoke-interface {v1}, Landroidx/compose/ui/layout/IntrinsicMeasureScope;->getLayoutDirection()Landroidx/compose/ui/unit/LayoutDirection;

    .line 633
    .line 634
    .line 635
    move-result-object v4

    .line 636
    sget-object v5, Landroidx/compose/ui/unit/LayoutDirection;->Ltr:Landroidx/compose/ui/unit/LayoutDirection;

    .line 637
    .line 638
    if-ne v4, v5, :cond_1e

    .line 639
    .line 640
    invoke-static {}, Landroidx/compose/material3/ScaffoldKt;->access$getFabSpacing$p()F

    .line 641
    .line 642
    .line 643
    move-result v4

    .line 644
    invoke-interface {v1, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 645
    .line 646
    .line 647
    move-result v4

    .line 648
    goto :goto_11

    .line 649
    :cond_1e
    invoke-static {}, Landroidx/compose/material3/ScaffoldKt;->access$getFabSpacing$p()F

    .line 650
    .line 651
    .line 652
    move-result v4

    .line 653
    invoke-interface {v1, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 654
    .line 655
    .line 656
    move-result v4

    .line 657
    goto :goto_13

    .line 658
    :cond_1f
    sub-int v4, v9, v2

    .line 659
    .line 660
    div-int/lit8 v4, v4, 0x2

    .line 661
    .line 662
    :goto_13
    new-instance v5, Landroidx/compose/material3/FabPlacement;

    .line 663
    .line 664
    invoke-direct {v5, v4, v2, v3}, Landroidx/compose/material3/FabPlacement;-><init>(III)V

    .line 665
    .line 666
    .line 667
    move-object/from16 v19, v5

    .line 668
    .line 669
    goto :goto_14

    .line 670
    :cond_20
    move/from16 v20, v5

    .line 671
    .line 672
    const/16 v19, 0x0

    .line 673
    .line 674
    :goto_14
    sget-object v2, Landroidx/compose/material3/ScaffoldLayoutContent;->BottomBar:Landroidx/compose/material3/ScaffoldLayoutContent;

    .line 675
    .line 676
    new-instance v3, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1$bottomBarPlaceables$1;

    .line 677
    .line 678
    iget-object v4, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$bottomBar:Ls9/e;

    .line 679
    .line 680
    invoke-direct {v3, v4}, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1$bottomBarPlaceables$1;-><init>(Ls9/e;)V

    .line 681
    .line 682
    .line 683
    const v4, -0x7ff00d2f

    .line 684
    .line 685
    .line 686
    const/4 v6, 0x1

    .line 687
    invoke-static {v4, v6, v3}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 688
    .line 689
    .line 690
    move-result-object v3

    .line 691
    invoke-interface {v1, v2, v3}, Landroidx/compose/ui/layout/SubcomposeMeasureScope;->subcompose(Ljava/lang/Object;Ls9/e;)Ljava/util/List;

    .line 692
    .line 693
    .line 694
    move-result-object v2

    .line 695
    new-instance v5, Ljava/util/ArrayList;

    .line 696
    .line 697
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 698
    .line 699
    .line 700
    move-result v3

    .line 701
    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 702
    .line 703
    .line 704
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 705
    .line 706
    .line 707
    move-result v3

    .line 708
    const/4 v4, 0x0

    .line 709
    :goto_15
    if-ge v4, v3, :cond_21

    .line 710
    .line 711
    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 712
    .line 713
    .line 714
    move-result-object v6

    .line 715
    check-cast v6, Landroidx/compose/ui/layout/Measurable;

    .line 716
    .line 717
    invoke-interface {v6, v12, v13}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 718
    .line 719
    .line 720
    move-result-object v6

    .line 721
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 722
    .line 723
    .line 724
    add-int/lit8 v4, v4, 0x1

    .line 725
    .line 726
    goto :goto_15

    .line 727
    :cond_21
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 728
    .line 729
    .line 730
    move-result v2

    .line 731
    if-eqz v2, :cond_22

    .line 732
    .line 733
    const/4 v3, 0x0

    .line 734
    goto :goto_17

    .line 735
    :cond_22
    const/4 v2, 0x0

    .line 736
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 737
    .line 738
    .line 739
    move-result-object v3

    .line 740
    move-object v4, v3

    .line 741
    check-cast v4, Landroidx/compose/ui/layout/Placeable;

    .line 742
    .line 743
    invoke-virtual {v4}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 744
    .line 745
    .line 746
    move-result v4

    .line 747
    invoke-static {v5}, Le9/d0;->h(Ljava/util/List;)I

    .line 748
    .line 749
    .line 750
    move-result v6

    .line 751
    const/4 v7, 0x1

    .line 752
    if-gt v7, v6, :cond_24

    .line 753
    .line 754
    const/4 v7, 0x1

    .line 755
    :goto_16
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 756
    .line 757
    .line 758
    move-result-object v8

    .line 759
    move-object/from16 v16, v8

    .line 760
    .line 761
    check-cast v16, Landroidx/compose/ui/layout/Placeable;

    .line 762
    .line 763
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 764
    .line 765
    .line 766
    move-result v2

    .line 767
    if-ge v4, v2, :cond_23

    .line 768
    .line 769
    move v4, v2

    .line 770
    move-object v3, v8

    .line 771
    :cond_23
    if-eq v7, v6, :cond_24

    .line 772
    .line 773
    add-int/lit8 v7, v7, 0x1

    .line 774
    .line 775
    const/4 v2, 0x0

    .line 776
    goto :goto_16

    .line 777
    :cond_24
    :goto_17
    check-cast v3, Landroidx/compose/ui/layout/Placeable;

    .line 778
    .line 779
    if-eqz v3, :cond_25

    .line 780
    .line 781
    invoke-virtual {v3}, Landroidx/compose/ui/layout/Placeable;->getHeight()I

    .line 782
    .line 783
    .line 784
    move-result v2

    .line 785
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 786
    .line 787
    .line 788
    move-result-object v2

    .line 789
    move-object v7, v2

    .line 790
    goto :goto_18

    .line 791
    :cond_25
    const/4 v7, 0x0

    .line 792
    :goto_18
    if-eqz v19, :cond_28

    .line 793
    .line 794
    iget v2, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$fabPosition:I

    .line 795
    .line 796
    iget-object v3, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 797
    .line 798
    if-eqz v7, :cond_27

    .line 799
    .line 800
    sget-object v4, Landroidx/compose/material3/FabPosition;->Companion:Landroidx/compose/material3/FabPosition$Companion;

    .line 801
    .line 802
    invoke-virtual {v4}, Landroidx/compose/material3/FabPosition$Companion;->getEndOverlay-ERTFSPs()I

    .line 803
    .line 804
    .line 805
    move-result v4

    .line 806
    invoke-static {v2, v4}, Landroidx/compose/material3/FabPosition;->equals-impl0(II)Z

    .line 807
    .line 808
    .line 809
    move-result v2

    .line 810
    if-eqz v2, :cond_26

    .line 811
    .line 812
    goto :goto_19

    .line 813
    :cond_26
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 814
    .line 815
    .line 816
    move-result v2

    .line 817
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/material3/FabPlacement;->getHeight()I

    .line 818
    .line 819
    .line 820
    move-result v3

    .line 821
    add-int/2addr v3, v2

    .line 822
    invoke-static {}, Landroidx/compose/material3/ScaffoldKt;->access$getFabSpacing$p()F

    .line 823
    .line 824
    .line 825
    move-result v2

    .line 826
    invoke-interface {v1, v2}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 827
    .line 828
    .line 829
    move-result v2

    .line 830
    add-int/2addr v2, v3

    .line 831
    goto :goto_1a

    .line 832
    :cond_27
    :goto_19
    invoke-virtual/range {v19 .. v19}, Landroidx/compose/material3/FabPlacement;->getHeight()I

    .line 833
    .line 834
    .line 835
    move-result v2

    .line 836
    invoke-static {}, Landroidx/compose/material3/ScaffoldKt;->access$getFabSpacing$p()F

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    invoke-interface {v1, v4}, Landroidx/compose/ui/unit/Density;->roundToPx-0680j_4(F)I

    .line 841
    .line 842
    .line 843
    move-result v4

    .line 844
    add-int/2addr v4, v2

    .line 845
    invoke-interface {v3, v1}, Landroidx/compose/foundation/layout/WindowInsets;->getBottom(Landroidx/compose/ui/unit/Density;)I

    .line 846
    .line 847
    .line 848
    move-result v2

    .line 849
    add-int/2addr v2, v4

    .line 850
    :goto_1a
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 851
    .line 852
    .line 853
    move-result-object v4

    .line 854
    move-object/from16 v16, v4

    .line 855
    .line 856
    goto :goto_1b

    .line 857
    :cond_28
    const/16 v16, 0x0

    .line 858
    .line 859
    :goto_1b
    if-eqz v18, :cond_2b

    .line 860
    .line 861
    if-eqz v16, :cond_29

    .line 862
    .line 863
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 864
    .line 865
    .line 866
    move-result v2

    .line 867
    goto :goto_1c

    .line 868
    :cond_29
    if-eqz v7, :cond_2a

    .line 869
    .line 870
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    .line 871
    .line 872
    .line 873
    move-result v2

    .line 874
    goto :goto_1c

    .line 875
    :cond_2a
    iget-object v2, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 876
    .line 877
    invoke-interface {v2, v1}, Landroidx/compose/foundation/layout/WindowInsets;->getBottom(Landroidx/compose/ui/unit/Density;)I

    .line 878
    .line 879
    .line 880
    move-result v2

    .line 881
    :goto_1c
    add-int v2, v18, v2

    .line 882
    .line 883
    move/from16 v18, v2

    .line 884
    .line 885
    goto :goto_1d

    .line 886
    :cond_2b
    const/16 v18, 0x0

    .line 887
    .line 888
    :goto_1d
    sget-object v2, Landroidx/compose/material3/ScaffoldLayoutContent;->MainContent:Landroidx/compose/material3/ScaffoldLayoutContent;

    .line 889
    .line 890
    new-instance v1, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1$bodyContentPlaceables$1;

    .line 891
    .line 892
    move-object v3, v2

    .line 893
    iget-object v2, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 894
    .line 895
    iget-object v8, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$content:Ls9/f;

    .line 896
    .line 897
    move-object v6, v5

    .line 898
    move-object v4, v10

    .line 899
    move/from16 v5, v20

    .line 900
    .line 901
    const/16 v21, 0x0

    .line 902
    .line 903
    move-object v10, v3

    .line 904
    move-object/from16 v3, p1

    .line 905
    .line 906
    invoke-direct/range {v1 .. v8}, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1$bodyContentPlaceables$1;-><init>(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/layout/SubcomposeMeasureScope;Ljava/util/List;ILjava/util/List;Ljava/lang/Integer;Ls9/f;)V

    .line 907
    .line 908
    .line 909
    move-object v2, v1

    .line 910
    move-object v1, v3

    .line 911
    move-object v3, v4

    .line 912
    move-object v5, v6

    .line 913
    const v4, -0x48526920

    .line 914
    .line 915
    .line 916
    const/4 v6, 0x1

    .line 917
    invoke-static {v4, v6, v2}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->composableLambdaInstance(IZLjava/lang/Object;)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 918
    .line 919
    .line 920
    move-result-object v2

    .line 921
    invoke-interface {v1, v10, v2}, Landroidx/compose/ui/layout/SubcomposeMeasureScope;->subcompose(Ljava/lang/Object;Ls9/e;)Ljava/util/List;

    .line 922
    .line 923
    .line 924
    move-result-object v2

    .line 925
    new-instance v4, Ljava/util/ArrayList;

    .line 926
    .line 927
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 928
    .line 929
    .line 930
    move-result v6

    .line 931
    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 932
    .line 933
    .line 934
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 935
    .line 936
    .line 937
    move-result v6

    .line 938
    move/from16 v10, v21

    .line 939
    .line 940
    :goto_1e
    if-ge v10, v6, :cond_2c

    .line 941
    .line 942
    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 943
    .line 944
    .line 945
    move-result-object v8

    .line 946
    check-cast v8, Landroidx/compose/ui/layout/Measurable;

    .line 947
    .line 948
    invoke-interface {v8, v12, v13}, Landroidx/compose/ui/layout/Measurable;->measure-BRTryo0(J)Landroidx/compose/ui/layout/Placeable;

    .line 949
    .line 950
    .line 951
    move-result-object v8

    .line 952
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 953
    .line 954
    .line 955
    add-int/lit8 v10, v10, 0x1

    .line 956
    .line 957
    goto :goto_1e

    .line 958
    :cond_2c
    new-instance v2, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1$1;

    .line 959
    .line 960
    move-object v13, v7

    .line 961
    move v7, v9

    .line 962
    iget-object v9, v0, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1;->$contentWindowInsets:Landroidx/compose/foundation/layout/WindowInsets;

    .line 963
    .line 964
    move-object v10, v1

    .line 965
    move-object v1, v2

    .line 966
    move-object v2, v4

    .line 967
    move-object v4, v15

    .line 968
    move-object/from16 v15, v16

    .line 969
    .line 970
    move/from16 v8, v17

    .line 971
    .line 972
    move/from16 v12, v18

    .line 973
    .line 974
    move-object/from16 v6, v19

    .line 975
    .line 976
    invoke-direct/range {v1 .. v15}, Landroidx/compose/material3/ScaffoldKt$ScaffoldLayout$1$1$1;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Landroidx/compose/material3/FabPlacement;IILandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/layout/SubcomposeMeasureScope;IILjava/lang/Integer;Ljava/util/List;Ljava/lang/Integer;)V

    .line 977
    .line 978
    .line 979
    move v3, v11

    .line 980
    const/4 v6, 0x4

    .line 981
    move v2, v7

    .line 982
    const/4 v7, 0x0

    .line 983
    const/4 v4, 0x0

    .line 984
    move-object v5, v1

    .line 985
    move-object/from16 v1, p1

    .line 986
    .line 987
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/MeasureScope;->layout$default(Landroidx/compose/ui/layout/MeasureScope;IILjava/util/Map;Ls9/c;ILjava/lang/Object;)Landroidx/compose/ui/layout/MeasureResult;

    .line 988
    .line 989
    .line 990
    move-result-object v1

    .line 991
    return-object v1
.end method
