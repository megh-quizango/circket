.class public final Landroidx/compose/material3/DateInputKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final InputTextFieldPadding:Landroidx/compose/foundation/layout/PaddingValues;

.field private static final InputTextNonErroneousBottomPadding:F


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    const/16 v0, 0xa

    .line 13
    .line 14
    int-to-float v0, v0

    .line 15
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/16 v5, 0x8

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v4, 0x0

    .line 23
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/layout/PaddingKt;->PaddingValues-a9UjIt4$default(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/PaddingValues;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Landroidx/compose/material3/DateInputKt;->InputTextFieldPadding:Landroidx/compose/foundation/layout/PaddingValues;

    .line 28
    .line 29
    const/16 v0, 0x10

    .line 30
    .line 31
    int-to-float v0, v0

    .line 32
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    sput v0, Landroidx/compose/material3/DateInputKt;->InputTextNonErroneousBottomPadding:F

    .line 37
    .line 38
    return-void
.end method

.method public static final DateInputContent(Ljava/lang/Long;Ls9/c;Landroidx/compose/material3/internal/CalendarModel;Ly9/f;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V
    .locals 19
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableTarget;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Long;",
            "Ls9/c;",
            "Landroidx/compose/material3/internal/CalendarModel;",
            "Ly9/f;",
            "Landroidx/compose/material3/DatePickerFormatter;",
            "Landroidx/compose/material3/SelectableDates;",
            "Landroidx/compose/material3/DatePickerColors;",
            "Landroidx/compose/runtime/Composer;",
            "I)V"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v3, p2

    .line 4
    .line 5
    move-object/from16 v8, p4

    .line 6
    .line 7
    move/from16 v0, p8

    .line 8
    .line 9
    const v2, 0x26585ea9

    .line 10
    .line 11
    .line 12
    move-object/from16 v4, p7

    .line 13
    .line 14
    invoke-interface {v4, v2}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    and-int/lit8 v5, v0, 0x6

    .line 19
    .line 20
    if-nez v5, :cond_1

    .line 21
    .line 22
    invoke-interface {v4, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    if-eqz v5, :cond_0

    .line 27
    .line 28
    const/4 v5, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 v5, 0x2

    .line 31
    :goto_0
    or-int/2addr v5, v0

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move v5, v0

    .line 34
    :goto_1
    and-int/lit8 v6, v0, 0x30

    .line 35
    .line 36
    if-nez v6, :cond_3

    .line 37
    .line 38
    move-object/from16 v6, p1

    .line 39
    .line 40
    invoke-interface {v4, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    if-eqz v7, :cond_2

    .line 45
    .line 46
    const/16 v7, 0x20

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_2
    const/16 v7, 0x10

    .line 50
    .line 51
    :goto_2
    or-int/2addr v5, v7

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    move-object/from16 v6, p1

    .line 54
    .line 55
    :goto_3
    and-int/lit16 v7, v0, 0x180

    .line 56
    .line 57
    if-nez v7, :cond_5

    .line 58
    .line 59
    invoke-interface {v4, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-eqz v7, :cond_4

    .line 64
    .line 65
    const/16 v7, 0x100

    .line 66
    .line 67
    goto :goto_4

    .line 68
    :cond_4
    const/16 v7, 0x80

    .line 69
    .line 70
    :goto_4
    or-int/2addr v5, v7

    .line 71
    :cond_5
    and-int/lit16 v7, v0, 0xc00

    .line 72
    .line 73
    if-nez v7, :cond_7

    .line 74
    .line 75
    move-object/from16 v7, p3

    .line 76
    .line 77
    invoke-interface {v4, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    if-eqz v9, :cond_6

    .line 82
    .line 83
    const/16 v9, 0x800

    .line 84
    .line 85
    goto :goto_5

    .line 86
    :cond_6
    const/16 v9, 0x400

    .line 87
    .line 88
    :goto_5
    or-int/2addr v5, v9

    .line 89
    goto :goto_6

    .line 90
    :cond_7
    move-object/from16 v7, p3

    .line 91
    .line 92
    :goto_6
    and-int/lit16 v9, v0, 0x6000

    .line 93
    .line 94
    const v11, 0x8000

    .line 95
    .line 96
    .line 97
    if-nez v9, :cond_a

    .line 98
    .line 99
    and-int v9, v0, v11

    .line 100
    .line 101
    if-nez v9, :cond_8

    .line 102
    .line 103
    invoke-interface {v4, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v9

    .line 107
    goto :goto_7

    .line 108
    :cond_8
    invoke-interface {v4, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v9

    .line 112
    :goto_7
    if-eqz v9, :cond_9

    .line 113
    .line 114
    const/16 v9, 0x4000

    .line 115
    .line 116
    goto :goto_8

    .line 117
    :cond_9
    const/16 v9, 0x2000

    .line 118
    .line 119
    :goto_8
    or-int/2addr v5, v9

    .line 120
    :cond_a
    const/high16 v9, 0x30000

    .line 121
    .line 122
    and-int/2addr v9, v0

    .line 123
    if-nez v9, :cond_c

    .line 124
    .line 125
    move-object/from16 v9, p5

    .line 126
    .line 127
    invoke-interface {v4, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result v12

    .line 131
    if-eqz v12, :cond_b

    .line 132
    .line 133
    const/high16 v12, 0x20000

    .line 134
    .line 135
    goto :goto_9

    .line 136
    :cond_b
    const/high16 v12, 0x10000

    .line 137
    .line 138
    :goto_9
    or-int/2addr v5, v12

    .line 139
    goto :goto_a

    .line 140
    :cond_c
    move-object/from16 v9, p5

    .line 141
    .line 142
    :goto_a
    const/high16 v12, 0x180000

    .line 143
    .line 144
    and-int/2addr v12, v0

    .line 145
    if-nez v12, :cond_e

    .line 146
    .line 147
    move-object/from16 v12, p6

    .line 148
    .line 149
    invoke-interface {v4, v12}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v13

    .line 153
    if-eqz v13, :cond_d

    .line 154
    .line 155
    const/high16 v13, 0x100000

    .line 156
    .line 157
    goto :goto_b

    .line 158
    :cond_d
    const/high16 v13, 0x80000

    .line 159
    .line 160
    :goto_b
    or-int/2addr v5, v13

    .line 161
    goto :goto_c

    .line 162
    :cond_e
    move-object/from16 v12, p6

    .line 163
    .line 164
    :goto_c
    const v13, 0x92493

    .line 165
    .line 166
    .line 167
    and-int/2addr v13, v5

    .line 168
    const v14, 0x92492

    .line 169
    .line 170
    .line 171
    if-ne v13, v14, :cond_10

    .line 172
    .line 173
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 174
    .line 175
    .line 176
    move-result v13

    .line 177
    if-nez v13, :cond_f

    .line 178
    .line 179
    goto :goto_d

    .line 180
    :cond_f
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 181
    .line 182
    .line 183
    move-object v2, v4

    .line 184
    goto/16 :goto_12

    .line 185
    .line 186
    :cond_10
    :goto_d
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 187
    .line 188
    .line 189
    move-result v13

    .line 190
    if-eqz v13, :cond_11

    .line 191
    .line 192
    const/4 v13, -0x1

    .line 193
    const-string v14, "androidx.compose.material3.DateInputContent (DateInput.kt:60)"

    .line 194
    .line 195
    invoke-static {v2, v5, v13, v14}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 196
    .line 197
    .line 198
    :cond_11
    const/4 v2, 0x0

    .line 199
    invoke-static {v4, v2}, Landroidx/compose/material3/CalendarLocale_androidKt;->defaultLocale(Landroidx/compose/runtime/Composer;I)Ljava/util/Locale;

    .line 200
    .line 201
    .line 202
    move-result-object v13

    .line 203
    invoke-interface {v4, v13}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v14

    .line 207
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v15

    .line 211
    if-nez v14, :cond_12

    .line 212
    .line 213
    sget-object v14, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 214
    .line 215
    invoke-virtual {v14}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v14

    .line 219
    if-ne v15, v14, :cond_13

    .line 220
    .line 221
    :cond_12
    invoke-virtual {v3, v13}, Landroidx/compose/material3/internal/CalendarModel;->getDateInputFormat(Ljava/util/Locale;)Landroidx/compose/material3/internal/DateInputFormat;

    .line 222
    .line 223
    .line 224
    move-result-object v15

    .line 225
    invoke-interface {v4, v15}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 226
    .line 227
    .line 228
    :cond_13
    check-cast v15, Landroidx/compose/material3/internal/DateInputFormat;

    .line 229
    .line 230
    sget-object v14, Landroidx/compose/material3/internal/Strings;->Companion:Landroidx/compose/material3/internal/Strings$Companion;

    .line 231
    .line 232
    sget v14, Landroidx/compose/material3/R$string;->m3c_date_input_invalid_for_pattern:I

    .line 233
    .line 234
    invoke-static {v14}, Landroidx/compose/material3/internal/Strings;->constructor-impl(I)I

    .line 235
    .line 236
    .line 237
    move-result v14

    .line 238
    invoke-static {v14, v4, v2}, Landroidx/compose/material3/internal/Strings_androidKt;->getString-2EP1pXo(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v14

    .line 242
    sget v16, Landroidx/compose/material3/R$string;->m3c_date_input_invalid_year_range:I

    .line 243
    .line 244
    move/from16 p7, v11

    .line 245
    .line 246
    invoke-static/range {v16 .. v16}, Landroidx/compose/material3/internal/Strings;->constructor-impl(I)I

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    invoke-static {v11, v4, v2}, Landroidx/compose/material3/internal/Strings_androidKt;->getString-2EP1pXo(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v11

    .line 254
    sget v16, Landroidx/compose/material3/R$string;->m3c_date_input_invalid_not_allowed:I

    .line 255
    .line 256
    invoke-static/range {v16 .. v16}, Landroidx/compose/material3/internal/Strings;->constructor-impl(I)I

    .line 257
    .line 258
    .line 259
    move-result v10

    .line 260
    invoke-static {v10, v4, v2}, Landroidx/compose/material3/internal/Strings_androidKt;->getString-2EP1pXo(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v10

    .line 264
    invoke-interface {v4, v15}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 265
    .line 266
    .line 267
    move-result v16

    .line 268
    const v18, 0xe000

    .line 269
    .line 270
    .line 271
    and-int v2, v5, v18

    .line 272
    .line 273
    move-object/from16 v18, v13

    .line 274
    .line 275
    const/16 v13, 0x4000

    .line 276
    .line 277
    if-eq v2, v13, :cond_15

    .line 278
    .line 279
    and-int v2, v5, p7

    .line 280
    .line 281
    if-eqz v2, :cond_14

    .line 282
    .line 283
    invoke-interface {v4, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    if-eqz v2, :cond_14

    .line 288
    .line 289
    goto :goto_e

    .line 290
    :cond_14
    const/4 v2, 0x0

    .line 291
    goto :goto_f

    .line 292
    :cond_15
    :goto_e
    const/4 v2, 0x1

    .line 293
    :goto_f
    or-int v2, v16, v2

    .line 294
    .line 295
    invoke-interface {v4}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    move-result-object v13

    .line 299
    if-nez v2, :cond_16

    .line 300
    .line 301
    sget-object v2, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 302
    .line 303
    invoke-virtual {v2}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    if-ne v13, v2, :cond_17

    .line 308
    .line 309
    :cond_16
    move-object v2, v4

    .line 310
    goto :goto_10

    .line 311
    :cond_17
    move-object v2, v4

    .line 312
    move/from16 v17, v5

    .line 313
    .line 314
    move-object v7, v15

    .line 315
    const/4 v0, 0x1

    .line 316
    goto :goto_11

    .line 317
    :goto_10
    new-instance v4, Landroidx/compose/material3/DateInputValidator;

    .line 318
    .line 319
    move-object v7, v15

    .line 320
    const/16 v15, 0x300

    .line 321
    .line 322
    const/16 v16, 0x0

    .line 323
    .line 324
    const-string v12, ""

    .line 325
    .line 326
    const/4 v13, 0x0

    .line 327
    move-object v9, v14

    .line 328
    const/4 v14, 0x0

    .line 329
    move-object v0, v11

    .line 330
    move-object v11, v10

    .line 331
    move-object v10, v0

    .line 332
    move-object/from16 v6, p5

    .line 333
    .line 334
    move/from16 v17, v5

    .line 335
    .line 336
    const/4 v0, 0x1

    .line 337
    move-object/from16 v5, p3

    .line 338
    .line 339
    invoke-direct/range {v4 .. v16}, Landroidx/compose/material3/DateInputValidator;-><init>(Ly9/f;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/internal/DateInputFormat;Landroidx/compose/material3/DatePickerFormatter;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILkotlin/jvm/internal/k;)V

    .line 340
    .line 341
    .line 342
    invoke-interface {v2, v4}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    move-object v13, v4

    .line 346
    :goto_11
    check-cast v13, Landroidx/compose/material3/DateInputValidator;

    .line 347
    .line 348
    invoke-virtual {v7}, Landroidx/compose/material3/internal/DateInputFormat;->getPatternWithDelimiters()Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v4

    .line 352
    sget-object v5, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 353
    .line 354
    invoke-virtual {v4, v5}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v4

    .line 358
    const-string v5, "this as java.lang.String).toUpperCase(Locale.ROOT)"

    .line 359
    .line 360
    invoke-static {v4, v5}, Lkotlin/jvm/internal/s;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 361
    .line 362
    .line 363
    sget v5, Landroidx/compose/material3/R$string;->m3c_date_input_label:I

    .line 364
    .line 365
    invoke-static {v5}, Landroidx/compose/material3/internal/Strings;->constructor-impl(I)I

    .line 366
    .line 367
    .line 368
    move-result v5

    .line 369
    const/4 v6, 0x0

    .line 370
    invoke-static {v5, v2, v6}, Landroidx/compose/material3/internal/Strings_androidKt;->getString-2EP1pXo(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;

    .line 371
    .line 372
    .line 373
    move-result-object v5

    .line 374
    sget-object v6, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 375
    .line 376
    const/4 v8, 0x0

    .line 377
    const/4 v9, 0x0

    .line 378
    invoke-static {v6, v8, v0, v9}, Landroidx/compose/foundation/layout/SizeKt;->fillMaxWidth$default(Landroidx/compose/ui/Modifier;FILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 379
    .line 380
    .line 381
    move-result-object v6

    .line 382
    sget-object v8, Landroidx/compose/material3/DateInputKt;->InputTextFieldPadding:Landroidx/compose/foundation/layout/PaddingValues;

    .line 383
    .line 384
    invoke-static {v6, v8}, Landroidx/compose/foundation/layout/PaddingKt;->padding(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/PaddingValues;)Landroidx/compose/ui/Modifier;

    .line 385
    .line 386
    .line 387
    move-result-object v6

    .line 388
    sget-object v8, Landroidx/compose/material3/InputIdentifier;->Companion:Landroidx/compose/material3/InputIdentifier$Companion;

    .line 389
    .line 390
    invoke-virtual {v8}, Landroidx/compose/material3/InputIdentifier$Companion;->getSingleDateInput-J2x2o4M()I

    .line 391
    .line 392
    .line 393
    move-result v8

    .line 394
    invoke-virtual {v13, v1}, Landroidx/compose/material3/DateInputValidator;->setCurrentStartDateMillis$material3_release(Ljava/lang/Long;)V

    .line 395
    .line 396
    .line 397
    new-instance v9, Landroidx/compose/material3/DateInputKt$DateInputContent$2;

    .line 398
    .line 399
    invoke-direct {v9, v5, v4}, Landroidx/compose/material3/DateInputKt$DateInputContent$2;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    const v5, -0x6c6bf7d5

    .line 403
    .line 404
    .line 405
    const/16 v10, 0x36

    .line 406
    .line 407
    invoke-static {v5, v0, v9, v2, v10}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 408
    .line 409
    .line 410
    move-result-object v5

    .line 411
    new-instance v9, Landroidx/compose/material3/DateInputKt$DateInputContent$3;

    .line 412
    .line 413
    invoke-direct {v9, v4}, Landroidx/compose/material3/DateInputKt$DateInputContent$3;-><init>(Ljava/lang/String;)V

    .line 414
    .line 415
    .line 416
    const v4, -0x21a18394

    .line 417
    .line 418
    .line 419
    invoke-static {v4, v0, v9, v2, v10}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 420
    .line 421
    .line 422
    move-result-object v0

    .line 423
    shl-int/lit8 v4, v17, 0x3

    .line 424
    .line 425
    and-int/lit8 v9, v4, 0x70

    .line 426
    .line 427
    const v10, 0x1b6006

    .line 428
    .line 429
    .line 430
    or-int/2addr v9, v10

    .line 431
    and-int/lit16 v10, v4, 0x380

    .line 432
    .line 433
    or-int/2addr v9, v10

    .line 434
    and-int/lit16 v4, v4, 0x1c00

    .line 435
    .line 436
    or-int v12, v9, v4

    .line 437
    .line 438
    shr-int/lit8 v4, v17, 0x12

    .line 439
    .line 440
    and-int/lit8 v4, v4, 0xe

    .line 441
    .line 442
    move-object v9, v5

    .line 443
    move-object v5, v0

    .line 444
    move-object v0, v6

    .line 445
    move v6, v8

    .line 446
    move-object v8, v7

    .line 447
    move-object v7, v13

    .line 448
    move v13, v4

    .line 449
    move-object v4, v9

    .line 450
    move-object/from16 v10, p6

    .line 451
    .line 452
    move-object v11, v2

    .line 453
    move-object/from16 v9, v18

    .line 454
    .line 455
    move-object/from16 v2, p1

    .line 456
    .line 457
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/DateInputKt;->DateInputTextField-tQNruF0(Landroidx/compose/ui/Modifier;Ljava/lang/Long;Ls9/c;Landroidx/compose/material3/internal/CalendarModel;Ls9/e;Ls9/e;ILandroidx/compose/material3/DateInputValidator;Landroidx/compose/material3/internal/DateInputFormat;Ljava/util/Locale;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V

    .line 458
    .line 459
    .line 460
    move-object v2, v11

    .line 461
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 462
    .line 463
    .line 464
    move-result v0

    .line 465
    if-eqz v0, :cond_18

    .line 466
    .line 467
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 468
    .line 469
    .line 470
    :cond_18
    :goto_12
    invoke-interface {v2}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 471
    .line 472
    .line 473
    move-result-object v9

    .line 474
    if-eqz v9, :cond_19

    .line 475
    .line 476
    new-instance v0, Landroidx/compose/material3/DateInputKt$DateInputContent$4;

    .line 477
    .line 478
    move-object/from16 v1, p0

    .line 479
    .line 480
    move-object/from16 v2, p1

    .line 481
    .line 482
    move-object/from16 v3, p2

    .line 483
    .line 484
    move-object/from16 v4, p3

    .line 485
    .line 486
    move-object/from16 v5, p4

    .line 487
    .line 488
    move-object/from16 v6, p5

    .line 489
    .line 490
    move-object/from16 v7, p6

    .line 491
    .line 492
    move/from16 v8, p8

    .line 493
    .line 494
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/DateInputKt$DateInputContent$4;-><init>(Ljava/lang/Long;Ls9/c;Landroidx/compose/material3/internal/CalendarModel;Ly9/f;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;I)V

    .line 495
    .line 496
    .line 497
    invoke-interface {v9, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 498
    .line 499
    .line 500
    :cond_19
    return-void
.end method

.method public static final DateInputTextField-tQNruF0(Landroidx/compose/ui/Modifier;Ljava/lang/Long;Ls9/c;Landroidx/compose/material3/internal/CalendarModel;Ls9/e;Ls9/e;ILandroidx/compose/material3/DateInputValidator;Landroidx/compose/material3/internal/DateInputFormat;Ljava/util/Locale;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V
    .locals 42
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "Ljava/lang/Long;",
            "Ls9/c;",
            "Landroidx/compose/material3/internal/CalendarModel;",
            "Ls9/e;",
            "Ls9/e;",
            "I",
            "Landroidx/compose/material3/DateInputValidator;",
            "Landroidx/compose/material3/internal/DateInputFormat;",
            "Ljava/util/Locale;",
            "Landroidx/compose/material3/DatePickerColors;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v2, p1

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    move-object/from16 v9, p8

    .line 6
    .line 7
    move-object/from16 v10, p9

    .line 8
    .line 9
    move/from16 v12, p12

    .line 10
    .line 11
    const v0, -0x3314e9cd

    .line 12
    .line 13
    .line 14
    move-object/from16 v1, p11

    .line 15
    .line 16
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    and-int/lit8 v3, v12, 0x6

    .line 21
    .line 22
    if-nez v3, :cond_1

    .line 23
    .line 24
    move-object/from16 v3, p0

    .line 25
    .line 26
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v7

    .line 30
    if-eqz v7, :cond_0

    .line 31
    .line 32
    const/4 v7, 0x4

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v7, 0x2

    .line 35
    :goto_0
    or-int/2addr v7, v12

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move-object/from16 v3, p0

    .line 38
    .line 39
    move v7, v12

    .line 40
    :goto_1
    and-int/lit8 v8, v12, 0x30

    .line 41
    .line 42
    if-nez v8, :cond_3

    .line 43
    .line 44
    invoke-interface {v1, v2}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 45
    .line 46
    .line 47
    move-result v8

    .line 48
    if-eqz v8, :cond_2

    .line 49
    .line 50
    const/16 v8, 0x20

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    const/16 v8, 0x10

    .line 54
    .line 55
    :goto_2
    or-int/2addr v7, v8

    .line 56
    :cond_3
    and-int/lit16 v8, v12, 0x180

    .line 57
    .line 58
    if-nez v8, :cond_5

    .line 59
    .line 60
    move-object/from16 v8, p2

    .line 61
    .line 62
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v14

    .line 66
    if-eqz v14, :cond_4

    .line 67
    .line 68
    const/16 v14, 0x100

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v14, 0x80

    .line 72
    .line 73
    :goto_3
    or-int/2addr v7, v14

    .line 74
    goto :goto_4

    .line 75
    :cond_5
    move-object/from16 v8, p2

    .line 76
    .line 77
    :goto_4
    and-int/lit16 v14, v12, 0xc00

    .line 78
    .line 79
    if-nez v14, :cond_7

    .line 80
    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v14

    .line 85
    if-eqz v14, :cond_6

    .line 86
    .line 87
    const/16 v14, 0x800

    .line 88
    .line 89
    goto :goto_5

    .line 90
    :cond_6
    const/16 v14, 0x400

    .line 91
    .line 92
    :goto_5
    or-int/2addr v7, v14

    .line 93
    :cond_7
    and-int/lit16 v14, v12, 0x6000

    .line 94
    .line 95
    if-nez v14, :cond_9

    .line 96
    .line 97
    move-object/from16 v14, p4

    .line 98
    .line 99
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    if-eqz v15, :cond_8

    .line 104
    .line 105
    const/16 v15, 0x4000

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_8
    const/16 v15, 0x2000

    .line 109
    .line 110
    :goto_6
    or-int/2addr v7, v15

    .line 111
    goto :goto_7

    .line 112
    :cond_9
    move-object/from16 v14, p4

    .line 113
    .line 114
    :goto_7
    const/high16 v15, 0x30000

    .line 115
    .line 116
    and-int/2addr v15, v12

    .line 117
    if-nez v15, :cond_b

    .line 118
    .line 119
    move-object/from16 v15, p5

    .line 120
    .line 121
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v16

    .line 125
    if-eqz v16, :cond_a

    .line 126
    .line 127
    const/high16 v16, 0x20000

    .line 128
    .line 129
    goto :goto_8

    .line 130
    :cond_a
    const/high16 v16, 0x10000

    .line 131
    .line 132
    :goto_8
    or-int v7, v7, v16

    .line 133
    .line 134
    goto :goto_9

    .line 135
    :cond_b
    move-object/from16 v15, p5

    .line 136
    .line 137
    :goto_9
    const/high16 v16, 0x180000

    .line 138
    .line 139
    and-int v16, v12, v16

    .line 140
    .line 141
    move/from16 v5, p6

    .line 142
    .line 143
    if-nez v16, :cond_d

    .line 144
    .line 145
    invoke-interface {v1, v5}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 146
    .line 147
    .line 148
    move-result v16

    .line 149
    if-eqz v16, :cond_c

    .line 150
    .line 151
    const/high16 v16, 0x100000

    .line 152
    .line 153
    goto :goto_a

    .line 154
    :cond_c
    const/high16 v16, 0x80000

    .line 155
    .line 156
    :goto_a
    or-int v7, v7, v16

    .line 157
    .line 158
    :cond_d
    const/high16 v16, 0xc00000

    .line 159
    .line 160
    and-int v16, v12, v16

    .line 161
    .line 162
    move-object/from16 v11, p7

    .line 163
    .line 164
    if-nez v16, :cond_f

    .line 165
    .line 166
    invoke-interface {v1, v11}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v16

    .line 170
    if-eqz v16, :cond_e

    .line 171
    .line 172
    const/high16 v16, 0x800000

    .line 173
    .line 174
    goto :goto_b

    .line 175
    :cond_e
    const/high16 v16, 0x400000

    .line 176
    .line 177
    :goto_b
    or-int v7, v7, v16

    .line 178
    .line 179
    :cond_f
    const/high16 v16, 0x6000000

    .line 180
    .line 181
    and-int v16, v12, v16

    .line 182
    .line 183
    if-nez v16, :cond_11

    .line 184
    .line 185
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v16

    .line 189
    if-eqz v16, :cond_10

    .line 190
    .line 191
    const/high16 v16, 0x4000000

    .line 192
    .line 193
    goto :goto_c

    .line 194
    :cond_10
    const/high16 v16, 0x2000000

    .line 195
    .line 196
    :goto_c
    or-int v7, v7, v16

    .line 197
    .line 198
    :cond_11
    const/high16 v16, 0x30000000

    .line 199
    .line 200
    and-int v16, v12, v16

    .line 201
    .line 202
    if-nez v16, :cond_13

    .line 203
    .line 204
    invoke-interface {v1, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v16

    .line 208
    if-eqz v16, :cond_12

    .line 209
    .line 210
    const/high16 v16, 0x20000000

    .line 211
    .line 212
    goto :goto_d

    .line 213
    :cond_12
    const/high16 v16, 0x10000000

    .line 214
    .line 215
    :goto_d
    or-int v7, v7, v16

    .line 216
    .line 217
    :cond_13
    and-int/lit8 v16, p13, 0x6

    .line 218
    .line 219
    move-object/from16 v14, p10

    .line 220
    .line 221
    if-nez v16, :cond_15

    .line 222
    .line 223
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v17

    .line 227
    if-eqz v17, :cond_14

    .line 228
    .line 229
    const/16 v17, 0x4

    .line 230
    .line 231
    goto :goto_e

    .line 232
    :cond_14
    const/16 v17, 0x2

    .line 233
    .line 234
    :goto_e
    or-int v17, p13, v17

    .line 235
    .line 236
    move/from16 v13, v17

    .line 237
    .line 238
    goto :goto_f

    .line 239
    :cond_15
    move/from16 v13, p13

    .line 240
    .line 241
    :goto_f
    const v17, 0x12492493

    .line 242
    .line 243
    .line 244
    and-int v0, v7, v17

    .line 245
    .line 246
    const v6, 0x12492492

    .line 247
    .line 248
    .line 249
    if-ne v0, v6, :cond_17

    .line 250
    .line 251
    and-int/lit8 v0, v13, 0x3

    .line 252
    .line 253
    const/4 v6, 0x2

    .line 254
    if-ne v0, v6, :cond_17

    .line 255
    .line 256
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    if-nez v0, :cond_16

    .line 261
    .line 262
    goto :goto_10

    .line 263
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 264
    .line 265
    .line 266
    move-object/from16 v17, v1

    .line 267
    .line 268
    goto/16 :goto_1b

    .line 269
    .line 270
    :cond_17
    :goto_10
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eqz v0, :cond_18

    .line 275
    .line 276
    const-string v0, "androidx.compose.material3.DateInputTextField (DateInput.kt:121)"

    .line 277
    .line 278
    const v6, -0x3314e9cd

    .line 279
    .line 280
    .line 281
    invoke-static {v6, v7, v13, v0}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 282
    .line 283
    .line 284
    :cond_18
    const/4 v0, 0x0

    .line 285
    new-array v13, v0, [Ljava/lang/Object;

    .line 286
    .line 287
    const/high16 v6, 0x4000000

    .line 288
    .line 289
    sget-object v16, Landroidx/compose/material3/DateInputKt$DateInputTextField$errorText$1;->INSTANCE:Landroidx/compose/material3/DateInputKt$DateInputTextField$errorText$1;

    .line 290
    .line 291
    const/16 v18, 0xc00

    .line 292
    .line 293
    const/16 v19, 0x6

    .line 294
    .line 295
    const/4 v14, 0x0

    .line 296
    const/4 v15, 0x0

    .line 297
    move-object/from16 v17, v1

    .line 298
    .line 299
    const/16 v1, 0x100

    .line 300
    .line 301
    invoke-static/range {v13 .. v19}, Landroidx/compose/runtime/saveable/RememberSaveableKt;->rememberSaveable([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Ls9/a;Landroidx/compose/runtime/Composer;II)Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v13

    .line 305
    move-object/from16 v14, v17

    .line 306
    .line 307
    check-cast v13, Landroidx/compose/runtime/MutableState;

    .line 308
    .line 309
    move-object v15, v13

    .line 310
    new-array v13, v0, [Ljava/lang/Object;

    .line 311
    .line 312
    sget-object v16, Landroidx/compose/ui/text/input/TextFieldValue;->Companion:Landroidx/compose/ui/text/input/TextFieldValue$Companion;

    .line 313
    .line 314
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/text/input/TextFieldValue$Companion;->getSaver()Landroidx/compose/runtime/saveable/Saver;

    .line 315
    .line 316
    .line 317
    move-result-object v16

    .line 318
    and-int/lit8 v0, v7, 0x70

    .line 319
    .line 320
    const/16 v1, 0x20

    .line 321
    .line 322
    if-ne v0, v1, :cond_19

    .line 323
    .line 324
    const/4 v0, 0x1

    .line 325
    goto :goto_11

    .line 326
    :cond_19
    const/4 v0, 0x0

    .line 327
    :goto_11
    invoke-interface {v14, v4}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    or-int/2addr v0, v1

    .line 332
    const/high16 v1, 0xe000000

    .line 333
    .line 334
    and-int/2addr v1, v7

    .line 335
    if-ne v1, v6, :cond_1a

    .line 336
    .line 337
    const/16 v17, 0x1

    .line 338
    .line 339
    goto :goto_12

    .line 340
    :cond_1a
    const/16 v17, 0x0

    .line 341
    .line 342
    :goto_12
    or-int v0, v0, v17

    .line 343
    .line 344
    invoke-interface {v14, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 345
    .line 346
    .line 347
    move-result v17

    .line 348
    or-int v0, v0, v17

    .line 349
    .line 350
    invoke-interface {v14}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v6

    .line 354
    if-nez v0, :cond_1b

    .line 355
    .line 356
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 357
    .line 358
    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    if-ne v6, v0, :cond_1c

    .line 363
    .line 364
    :cond_1b
    new-instance v6, Landroidx/compose/material3/DateInputKt$DateInputTextField$text$2$1;

    .line 365
    .line 366
    invoke-direct {v6, v2, v4, v9, v10}, Landroidx/compose/material3/DateInputKt$DateInputTextField$text$2$1;-><init>(Ljava/lang/Long;Landroidx/compose/material3/internal/CalendarModel;Landroidx/compose/material3/internal/DateInputFormat;Ljava/util/Locale;)V

    .line 367
    .line 368
    .line 369
    invoke-interface {v14, v6}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 370
    .line 371
    .line 372
    :cond_1c
    check-cast v6, Ls9/a;

    .line 373
    .line 374
    const/16 v18, 0x0

    .line 375
    .line 376
    const/16 v19, 0x4

    .line 377
    .line 378
    move-object v0, v15

    .line 379
    const/4 v15, 0x0

    .line 380
    move-object/from16 v17, v14

    .line 381
    .line 382
    move-object/from16 v14, v16

    .line 383
    .line 384
    move-object/from16 v16, v6

    .line 385
    .line 386
    invoke-static/range {v13 .. v19}, Landroidx/compose/runtime/saveable/RememberSaveableKt;->rememberSaveable([Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Ljava/lang/String;Ls9/a;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/MutableState;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    move-object/from16 v13, v17

    .line 391
    .line 392
    invoke-static {v6}, Landroidx/compose/material3/DateInputKt;->DateInputTextField_tQNruF0$lambda$4(Landroidx/compose/runtime/MutableState;)Landroidx/compose/ui/text/input/TextFieldValue;

    .line 393
    .line 394
    .line 395
    move-result-object v25

    .line 396
    const/high16 v14, 0x4000000

    .line 397
    .line 398
    if-ne v1, v14, :cond_1d

    .line 399
    .line 400
    const/4 v1, 0x1

    .line 401
    goto :goto_13

    .line 402
    :cond_1d
    const/4 v1, 0x0

    .line 403
    :goto_13
    invoke-interface {v13, v6}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 404
    .line 405
    .line 406
    move-result v14

    .line 407
    or-int/2addr v1, v14

    .line 408
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result v14

    .line 412
    or-int/2addr v1, v14

    .line 413
    and-int/lit16 v14, v7, 0x380

    .line 414
    .line 415
    const/16 v15, 0x100

    .line 416
    .line 417
    if-ne v14, v15, :cond_1e

    .line 418
    .line 419
    const/4 v14, 0x1

    .line 420
    goto :goto_14

    .line 421
    :cond_1e
    const/4 v14, 0x0

    .line 422
    :goto_14
    or-int/2addr v1, v14

    .line 423
    invoke-interface {v13, v4}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 424
    .line 425
    .line 426
    move-result v14

    .line 427
    or-int/2addr v1, v14

    .line 428
    const/high16 v14, 0x1c00000

    .line 429
    .line 430
    and-int/2addr v14, v7

    .line 431
    const/high16 v15, 0x800000

    .line 432
    .line 433
    if-ne v14, v15, :cond_1f

    .line 434
    .line 435
    const/4 v14, 0x1

    .line 436
    goto :goto_15

    .line 437
    :cond_1f
    const/4 v14, 0x0

    .line 438
    :goto_15
    or-int/2addr v1, v14

    .line 439
    const/high16 v14, 0x380000

    .line 440
    .line 441
    and-int/2addr v14, v7

    .line 442
    const/high16 v15, 0x100000

    .line 443
    .line 444
    if-ne v14, v15, :cond_20

    .line 445
    .line 446
    const/4 v14, 0x1

    .line 447
    goto :goto_16

    .line 448
    :cond_20
    const/4 v14, 0x0

    .line 449
    :goto_16
    or-int/2addr v1, v14

    .line 450
    invoke-interface {v13, v10}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v14

    .line 454
    or-int/2addr v1, v14

    .line 455
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v14

    .line 459
    if-nez v1, :cond_22

    .line 460
    .line 461
    sget-object v1, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 462
    .line 463
    invoke-virtual {v1}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v1

    .line 467
    if-ne v14, v1, :cond_21

    .line 468
    .line 469
    goto :goto_17

    .line 470
    :cond_21
    move-object v5, v0

    .line 471
    move v0, v7

    .line 472
    goto :goto_18

    .line 473
    :cond_22
    :goto_17
    new-instance v3, Landroidx/compose/material3/DateInputKt$DateInputTextField$1$1;

    .line 474
    .line 475
    move/from16 v41, v5

    .line 476
    .line 477
    move-object v5, v0

    .line 478
    move v0, v7

    .line 479
    move-object v7, v4

    .line 480
    move-object v4, v9

    .line 481
    move/from16 v9, v41

    .line 482
    .line 483
    move-object/from16 v41, v11

    .line 484
    .line 485
    move-object v11, v6

    .line 486
    move-object v6, v8

    .line 487
    move-object/from16 v8, v41

    .line 488
    .line 489
    invoke-direct/range {v3 .. v11}, Landroidx/compose/material3/DateInputKt$DateInputTextField$1$1;-><init>(Landroidx/compose/material3/internal/DateInputFormat;Landroidx/compose/runtime/MutableState;Ls9/c;Landroidx/compose/material3/internal/CalendarModel;Landroidx/compose/material3/DateInputValidator;ILjava/util/Locale;Landroidx/compose/runtime/MutableState;)V

    .line 490
    .line 491
    .line 492
    move-object v9, v4

    .line 493
    invoke-interface {v13, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 494
    .line 495
    .line 496
    move-object v14, v3

    .line 497
    :goto_18
    move-object v1, v14

    .line 498
    check-cast v1, Ls9/c;

    .line 499
    .line 500
    invoke-interface {v5}, Landroidx/compose/runtime/MutableState;->getValue()Ljava/lang/Object;

    .line 501
    .line 502
    .line 503
    move-result-object v3

    .line 504
    check-cast v3, Ljava/lang/CharSequence;

    .line 505
    .line 506
    invoke-static {v3}, Lba/a0;->C(Ljava/lang/CharSequence;)Z

    .line 507
    .line 508
    .line 509
    move-result v3

    .line 510
    if-nez v3, :cond_23

    .line 511
    .line 512
    const/4 v3, 0x0

    .line 513
    int-to-float v4, v3

    .line 514
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    :goto_19
    move/from16 v17, v3

    .line 519
    .line 520
    goto :goto_1a

    .line 521
    :cond_23
    sget v3, Landroidx/compose/material3/DateInputKt;->InputTextNonErroneousBottomPadding:F

    .line 522
    .line 523
    goto :goto_19

    .line 524
    :goto_1a
    const/16 v18, 0x7

    .line 525
    .line 526
    const/16 v19, 0x0

    .line 527
    .line 528
    const/4 v14, 0x0

    .line 529
    const/4 v15, 0x0

    .line 530
    const/16 v16, 0x0

    .line 531
    .line 532
    move-object v3, v13

    .line 533
    move-object/from16 v13, p0

    .line 534
    .line 535
    invoke-static/range {v13 .. v19}, Landroidx/compose/foundation/layout/PaddingKt;->padding-qDBjuR0$default(Landroidx/compose/ui/Modifier;FFFFILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 536
    .line 537
    .line 538
    move-result-object v4

    .line 539
    invoke-interface {v3, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v6

    .line 543
    invoke-interface {v3}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 544
    .line 545
    .line 546
    move-result-object v7

    .line 547
    if-nez v6, :cond_24

    .line 548
    .line 549
    sget-object v6, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 550
    .line 551
    invoke-virtual {v6}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 552
    .line 553
    .line 554
    move-result-object v6

    .line 555
    if-ne v7, v6, :cond_25

    .line 556
    .line 557
    :cond_24
    new-instance v7, Landroidx/compose/material3/DateInputKt$DateInputTextField$2$1;

    .line 558
    .line 559
    invoke-direct {v7, v5}, Landroidx/compose/material3/DateInputKt$DateInputTextField$2$1;-><init>(Landroidx/compose/runtime/MutableState;)V

    .line 560
    .line 561
    .line 562
    invoke-interface {v3, v7}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    :cond_25
    check-cast v7, Ls9/c;

    .line 566
    .line 567
    const/4 v6, 0x0

    .line 568
    const/4 v8, 0x1

    .line 569
    const/4 v10, 0x0

    .line 570
    invoke-static {v4, v10, v7, v8, v6}, Landroidx/compose/ui/semantics/SemanticsModifierKt;->semantics$default(Landroidx/compose/ui/Modifier;ZLs9/c;ILjava/lang/Object;)Landroidx/compose/ui/Modifier;

    .line 571
    .line 572
    .line 573
    move-result-object v15

    .line 574
    new-instance v4, Landroidx/compose/material3/DateInputKt$DateInputTextField$3;

    .line 575
    .line 576
    invoke-direct {v4, v5}, Landroidx/compose/material3/DateInputKt$DateInputTextField$3;-><init>(Landroidx/compose/runtime/MutableState;)V

    .line 577
    .line 578
    .line 579
    const/16 v6, 0x36

    .line 580
    .line 581
    const v7, -0x234914a6

    .line 582
    .line 583
    .line 584
    invoke-static {v7, v8, v4, v3, v6}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 585
    .line 586
    .line 587
    move-result-object v4

    .line 588
    invoke-interface {v5}, Landroidx/compose/runtime/MutableState;->getValue()Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object v5

    .line 592
    check-cast v5, Ljava/lang/CharSequence;

    .line 593
    .line 594
    invoke-static {v5}, Lba/a0;->C(Ljava/lang/CharSequence;)Z

    .line 595
    .line 596
    .line 597
    move-result v5

    .line 598
    xor-int/lit8 v26, v5, 0x1

    .line 599
    .line 600
    new-instance v5, Landroidx/compose/material3/DateVisualTransformation;

    .line 601
    .line 602
    invoke-direct {v5, v9}, Landroidx/compose/material3/DateVisualTransformation;-><init>(Landroidx/compose/material3/internal/DateInputFormat;)V

    .line 603
    .line 604
    .line 605
    new-instance v27, Landroidx/compose/foundation/text/KeyboardOptions;

    .line 606
    .line 607
    sget-object v29, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 608
    .line 609
    sget-object v6, Landroidx/compose/ui/text/input/KeyboardType;->Companion:Landroidx/compose/ui/text/input/KeyboardType$Companion;

    .line 610
    .line 611
    invoke-virtual {v6}, Landroidx/compose/ui/text/input/KeyboardType$Companion;->getNumber-PjHm6EE()I

    .line 612
    .line 613
    .line 614
    move-result v30

    .line 615
    sget-object v6, Landroidx/compose/ui/text/input/ImeAction;->Companion:Landroidx/compose/ui/text/input/ImeAction$Companion;

    .line 616
    .line 617
    invoke-virtual {v6}, Landroidx/compose/ui/text/input/ImeAction$Companion;->getDone-eUduSuo()I

    .line 618
    .line 619
    .line 620
    move-result v31

    .line 621
    const/16 v35, 0x71

    .line 622
    .line 623
    const/16 v36, 0x0

    .line 624
    .line 625
    const/16 v28, 0x0

    .line 626
    .line 627
    const/16 v32, 0x0

    .line 628
    .line 629
    const/16 v33, 0x0

    .line 630
    .line 631
    const/16 v34, 0x0

    .line 632
    .line 633
    invoke-direct/range {v27 .. v36}, Landroidx/compose/foundation/text/KeyboardOptions;-><init>(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;ILkotlin/jvm/internal/k;)V

    .line 634
    .line 635
    .line 636
    invoke-virtual/range {p10 .. p10}, Landroidx/compose/material3/DatePickerColors;->getDateTextFieldColors()Landroidx/compose/material3/TextFieldColors;

    .line 637
    .line 638
    .line 639
    move-result-object v35

    .line 640
    shl-int/lit8 v0, v0, 0x6

    .line 641
    .line 642
    const/high16 v6, 0x1f80000

    .line 643
    .line 644
    and-int v37, v0, v6

    .line 645
    .line 646
    const/16 v39, 0x0

    .line 647
    .line 648
    const v40, 0x3d0f38

    .line 649
    .line 650
    .line 651
    const/16 v16, 0x0

    .line 652
    .line 653
    const/16 v17, 0x0

    .line 654
    .line 655
    const/16 v18, 0x0

    .line 656
    .line 657
    const/16 v21, 0x0

    .line 658
    .line 659
    const/16 v22, 0x0

    .line 660
    .line 661
    const/16 v23, 0x0

    .line 662
    .line 663
    const/16 v24, 0x0

    .line 664
    .line 665
    const/16 v29, 0x0

    .line 666
    .line 667
    const/16 v30, 0x1

    .line 668
    .line 669
    const/16 v31, 0x0

    .line 670
    .line 671
    const/16 v32, 0x0

    .line 672
    .line 673
    const v38, 0xc30180

    .line 674
    .line 675
    .line 676
    move-object/from16 v19, p4

    .line 677
    .line 678
    move-object/from16 v20, p5

    .line 679
    .line 680
    move-object v14, v1

    .line 681
    move-object/from16 v36, v3

    .line 682
    .line 683
    move-object/from16 v13, v25

    .line 684
    .line 685
    move-object/from16 v28, v27

    .line 686
    .line 687
    move-object/from16 v25, v4

    .line 688
    .line 689
    move-object/from16 v27, v5

    .line 690
    .line 691
    invoke-static/range {v13 .. v40}, Landroidx/compose/material3/OutlinedTextFieldKt;->OutlinedTextField(Landroidx/compose/ui/text/input/TextFieldValue;Ls9/c;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;Ls9/e;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V

    .line 692
    .line 693
    .line 694
    move-object/from16 v17, v36

    .line 695
    .line 696
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 697
    .line 698
    .line 699
    move-result v0

    .line 700
    if-eqz v0, :cond_26

    .line 701
    .line 702
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 703
    .line 704
    .line 705
    :cond_26
    :goto_1b
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 706
    .line 707
    .line 708
    move-result-object v14

    .line 709
    if-eqz v14, :cond_27

    .line 710
    .line 711
    new-instance v0, Landroidx/compose/material3/DateInputKt$DateInputTextField$4;

    .line 712
    .line 713
    move-object/from16 v1, p0

    .line 714
    .line 715
    move-object/from16 v3, p2

    .line 716
    .line 717
    move-object/from16 v4, p3

    .line 718
    .line 719
    move-object/from16 v5, p4

    .line 720
    .line 721
    move-object/from16 v6, p5

    .line 722
    .line 723
    move/from16 v7, p6

    .line 724
    .line 725
    move-object/from16 v8, p7

    .line 726
    .line 727
    move-object/from16 v10, p9

    .line 728
    .line 729
    move-object/from16 v11, p10

    .line 730
    .line 731
    move/from16 v13, p13

    .line 732
    .line 733
    invoke-direct/range {v0 .. v13}, Landroidx/compose/material3/DateInputKt$DateInputTextField$4;-><init>(Landroidx/compose/ui/Modifier;Ljava/lang/Long;Ls9/c;Landroidx/compose/material3/internal/CalendarModel;Ls9/e;Ls9/e;ILandroidx/compose/material3/DateInputValidator;Landroidx/compose/material3/internal/DateInputFormat;Ljava/util/Locale;Landroidx/compose/material3/DatePickerColors;II)V

    .line 734
    .line 735
    .line 736
    invoke-interface {v14, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 737
    .line 738
    .line 739
    :cond_27
    return-void
.end method

.method private static final DateInputTextField_tQNruF0$lambda$4(Landroidx/compose/runtime/MutableState;)Landroidx/compose/ui/text/input/TextFieldValue;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Landroidx/compose/ui/text/input/TextFieldValue;",
            ">;)",
            "Landroidx/compose/ui/text/input/TextFieldValue;"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/State;->getValue()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/ui/text/input/TextFieldValue;

    .line 6
    .line 7
    return-object p0
.end method

.method private static final DateInputTextField_tQNruF0$lambda$5(Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/text/input/TextFieldValue;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/MutableState<",
            "Landroidx/compose/ui/text/input/TextFieldValue;",
            ">;",
            "Landroidx/compose/ui/text/input/TextFieldValue;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/MutableState;->setValue(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$DateInputTextField_tQNruF0$lambda$5(Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/text/input/TextFieldValue;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/DateInputKt;->DateInputTextField_tQNruF0$lambda$5(Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/text/input/TextFieldValue;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final getInputTextFieldPadding()Landroidx/compose/foundation/layout/PaddingValues;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/DateInputKt;->InputTextFieldPadding:Landroidx/compose/foundation/layout/PaddingValues;

    .line 2
    .line 3
    return-object v0
.end method
