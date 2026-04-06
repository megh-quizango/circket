.class public final Landroidx/navigationevent/compose/NavigationEventHandlerKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# direct methods
.method public static final NavigationBackHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V
    .locals 16
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigationevent/compose/NavigationEventState<",
            "+",
            "Landroidx/navigationevent/NavigationEventInfo;",
            ">;Z",
            "Ls9/a;",
            "Ls9/a;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const v0, 0x48bee1a3

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 9
    .line 10
    .line 11
    move-result-object v13

    .line 12
    and-int/lit8 v1, v5, 0x6

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    move-object/from16 v1, p0

    .line 17
    .line 18
    invoke-interface {v13, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v1, p0

    .line 30
    .line 31
    move v2, v5

    .line 32
    :goto_1
    and-int/lit8 v3, p6, 0x2

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 37
    .line 38
    :cond_2
    move/from16 v4, p1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v5, 0x30

    .line 42
    .line 43
    if-nez v4, :cond_2

    .line 44
    .line 45
    move/from16 v4, p1

    .line 46
    .line 47
    invoke-interface {v13, v4}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 52
    .line 53
    const/16 v6, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v2, v6

    .line 59
    :goto_3
    and-int/lit8 v6, p6, 0x4

    .line 60
    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 64
    .line 65
    :cond_5
    move-object/from16 v7, p2

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v7, v5, 0x180

    .line 69
    .line 70
    if-nez v7, :cond_5

    .line 71
    .line 72
    move-object/from16 v7, p2

    .line 73
    .line 74
    invoke-interface {v13, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_7

    .line 79
    .line 80
    const/16 v8, 0x100

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v8, 0x80

    .line 84
    .line 85
    :goto_4
    or-int/2addr v2, v8

    .line 86
    :goto_5
    and-int/lit16 v8, v5, 0xc00

    .line 87
    .line 88
    move-object/from16 v12, p3

    .line 89
    .line 90
    if-nez v8, :cond_9

    .line 91
    .line 92
    invoke-interface {v13, v12}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_8

    .line 97
    .line 98
    const/16 v8, 0x800

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_8
    const/16 v8, 0x400

    .line 102
    .line 103
    :goto_6
    or-int/2addr v2, v8

    .line 104
    :cond_9
    and-int/lit16 v8, v2, 0x493

    .line 105
    .line 106
    const/16 v9, 0x492

    .line 107
    .line 108
    const/4 v10, 0x1

    .line 109
    if-eq v8, v9, :cond_a

    .line 110
    .line 111
    move v8, v10

    .line 112
    goto :goto_7

    .line 113
    :cond_a
    const/4 v8, 0x0

    .line 114
    :goto_7
    and-int/lit8 v9, v2, 0x1

    .line 115
    .line 116
    invoke-interface {v13, v8, v9}, Landroidx/compose/runtime/Composer;->shouldExecute(ZI)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_12

    .line 121
    .line 122
    if-eqz v3, :cond_b

    .line 123
    .line 124
    goto :goto_8

    .line 125
    :cond_b
    move v10, v4

    .line 126
    :goto_8
    if-eqz v6, :cond_d

    .line 127
    .line 128
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v3

    .line 132
    sget-object v4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 133
    .line 134
    invoke-virtual {v4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    if-ne v3, v4, :cond_c

    .line 139
    .line 140
    new-instance v3, Landroidx/navigationevent/compose/b;

    .line 141
    .line 142
    const/16 v4, 0xa

    .line 143
    .line 144
    invoke-direct {v3, v4}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v13, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_c
    check-cast v3, Ls9/a;

    .line 151
    .line 152
    move-object v11, v3

    .line 153
    goto :goto_9

    .line 154
    :cond_d
    move-object v11, v7

    .line 155
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    if-eqz v3, :cond_e

    .line 160
    .line 161
    const/4 v3, -0x1

    .line 162
    const-string v4, "androidx.navigationevent.compose.NavigationBackHandler (NavigationEventHandler.kt:146)"

    .line 163
    .line 164
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 165
    .line 166
    .line 167
    :cond_e
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 172
    .line 173
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    if-ne v0, v4, :cond_f

    .line 178
    .line 179
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 180
    .line 181
    const/16 v4, 0xb

    .line 182
    .line 183
    invoke-direct {v0, v4}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    :cond_f
    move-object v8, v0

    .line 190
    check-cast v8, Ls9/a;

    .line 191
    .line 192
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v3

    .line 200
    if-ne v0, v3, :cond_10

    .line 201
    .line 202
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 203
    .line 204
    const/16 v3, 0xc

    .line 205
    .line 206
    invoke-direct {v0, v3}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 207
    .line 208
    .line 209
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 210
    .line 211
    .line 212
    :cond_10
    move-object v9, v0

    .line 213
    check-cast v9, Ls9/a;

    .line 214
    .line 215
    and-int/lit8 v0, v2, 0xe

    .line 216
    .line 217
    or-int/lit16 v0, v0, 0xdb0

    .line 218
    .line 219
    shl-int/lit8 v2, v2, 0x9

    .line 220
    .line 221
    const v3, 0xe000

    .line 222
    .line 223
    .line 224
    and-int/2addr v3, v2

    .line 225
    or-int/2addr v0, v3

    .line 226
    const/high16 v3, 0x70000

    .line 227
    .line 228
    and-int/2addr v3, v2

    .line 229
    or-int/2addr v0, v3

    .line 230
    const/high16 v3, 0x380000

    .line 231
    .line 232
    and-int/2addr v2, v3

    .line 233
    or-int v14, v0, v2

    .line 234
    .line 235
    const/4 v15, 0x0

    .line 236
    const/4 v7, 0x0

    .line 237
    move-object v6, v1

    .line 238
    invoke-static/range {v6 .. v15}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V

    .line 239
    .line 240
    .line 241
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    if-eqz v0, :cond_11

    .line 246
    .line 247
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 248
    .line 249
    .line 250
    :cond_11
    move v2, v10

    .line 251
    move-object v3, v11

    .line 252
    goto :goto_a

    .line 253
    :cond_12
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 254
    .line 255
    .line 256
    move v2, v4

    .line 257
    move-object v3, v7

    .line 258
    :goto_a
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 259
    .line 260
    .line 261
    move-result-object v8

    .line 262
    if-eqz v8, :cond_13

    .line 263
    .line 264
    new-instance v0, Landroidx/navigationevent/compose/f;

    .line 265
    .line 266
    const/4 v7, 0x1

    .line 267
    move-object/from16 v1, p0

    .line 268
    .line 269
    move-object/from16 v4, p3

    .line 270
    .line 271
    move/from16 v6, p6

    .line 272
    .line 273
    invoke-direct/range {v0 .. v7}, Landroidx/navigationevent/compose/f;-><init>(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;III)V

    .line 274
    .line 275
    .line 276
    invoke-interface {v8, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 277
    .line 278
    .line 279
    :cond_13
    return-void
.end method

.method private static final NavigationBackHandler$lambda$19$lambda$18()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationBackHandler$lambda$21$lambda$20()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationBackHandler$lambda$23$lambda$22()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationBackHandler$lambda$24(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationBackHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    return-object p0
.end method

.method public static final NavigationEventHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V
    .locals 22
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigationevent/compose/NavigationEventState<",
            "+",
            "Landroidx/navigationevent/NavigationEventInfo;",
            ">;Z",
            "Ls9/a;",
            "Ls9/a;",
            "Z",
            "Ls9/a;",
            "Ls9/a;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v8, p0

    .line 2
    .line 3
    move/from16 v9, p8

    .line 4
    .line 5
    const v0, 0x358b6fe0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p7

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v10

    .line 14
    and-int/lit8 v1, v9, 0x6

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    invoke-interface {v10, v8}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x2

    .line 27
    :goto_0
    or-int/2addr v1, v9

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v1, v9

    .line 30
    :goto_1
    and-int/lit8 v2, p9, 0x2

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    or-int/lit8 v1, v1, 0x30

    .line 35
    .line 36
    :cond_2
    move/from16 v4, p1

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v4, v9, 0x30

    .line 40
    .line 41
    if-nez v4, :cond_2

    .line 42
    .line 43
    move/from16 v4, p1

    .line 44
    .line 45
    invoke-interface {v10, v4}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_4

    .line 50
    .line 51
    const/16 v5, 0x20

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v5, 0x10

    .line 55
    .line 56
    :goto_2
    or-int/2addr v1, v5

    .line 57
    :goto_3
    and-int/lit8 v5, p9, 0x4

    .line 58
    .line 59
    if-eqz v5, :cond_6

    .line 60
    .line 61
    or-int/lit16 v1, v1, 0x180

    .line 62
    .line 63
    :cond_5
    move-object/from16 v7, p2

    .line 64
    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v7, v9, 0x180

    .line 67
    .line 68
    if-nez v7, :cond_5

    .line 69
    .line 70
    move-object/from16 v7, p2

    .line 71
    .line 72
    invoke-interface {v10, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v12

    .line 76
    if-eqz v12, :cond_7

    .line 77
    .line 78
    const/16 v12, 0x100

    .line 79
    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v12, 0x80

    .line 82
    .line 83
    :goto_4
    or-int/2addr v1, v12

    .line 84
    :goto_5
    and-int/lit8 v12, p9, 0x8

    .line 85
    .line 86
    if-eqz v12, :cond_9

    .line 87
    .line 88
    or-int/lit16 v1, v1, 0xc00

    .line 89
    .line 90
    :cond_8
    move-object/from16 v14, p3

    .line 91
    .line 92
    goto :goto_7

    .line 93
    :cond_9
    and-int/lit16 v14, v9, 0xc00

    .line 94
    .line 95
    if-nez v14, :cond_8

    .line 96
    .line 97
    move-object/from16 v14, p3

    .line 98
    .line 99
    invoke-interface {v10, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    if-eqz v15, :cond_a

    .line 104
    .line 105
    const/16 v15, 0x800

    .line 106
    .line 107
    goto :goto_6

    .line 108
    :cond_a
    const/16 v15, 0x400

    .line 109
    .line 110
    :goto_6
    or-int/2addr v1, v15

    .line 111
    :goto_7
    and-int/lit8 v15, p9, 0x10

    .line 112
    .line 113
    if-eqz v15, :cond_c

    .line 114
    .line 115
    or-int/lit16 v1, v1, 0x6000

    .line 116
    .line 117
    :cond_b
    move/from16 v13, p4

    .line 118
    .line 119
    goto :goto_9

    .line 120
    :cond_c
    and-int/lit16 v13, v9, 0x6000

    .line 121
    .line 122
    if-nez v13, :cond_b

    .line 123
    .line 124
    move/from16 v13, p4

    .line 125
    .line 126
    invoke-interface {v10, v13}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 127
    .line 128
    .line 129
    move-result v16

    .line 130
    if-eqz v16, :cond_d

    .line 131
    .line 132
    const/16 v16, 0x4000

    .line 133
    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const/16 v16, 0x2000

    .line 136
    .line 137
    :goto_8
    or-int v1, v1, v16

    .line 138
    .line 139
    :goto_9
    and-int/lit8 v16, p9, 0x20

    .line 140
    .line 141
    const/high16 v17, 0x30000

    .line 142
    .line 143
    if-eqz v16, :cond_e

    .line 144
    .line 145
    or-int v1, v1, v17

    .line 146
    .line 147
    move-object/from16 v6, p5

    .line 148
    .line 149
    goto :goto_b

    .line 150
    :cond_e
    and-int v17, v9, v17

    .line 151
    .line 152
    move-object/from16 v6, p5

    .line 153
    .line 154
    if-nez v17, :cond_10

    .line 155
    .line 156
    invoke-interface {v10, v6}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result v18

    .line 160
    if-eqz v18, :cond_f

    .line 161
    .line 162
    const/high16 v18, 0x20000

    .line 163
    .line 164
    goto :goto_a

    .line 165
    :cond_f
    const/high16 v18, 0x10000

    .line 166
    .line 167
    :goto_a
    or-int v1, v1, v18

    .line 168
    .line 169
    :cond_10
    :goto_b
    and-int/lit8 v18, p9, 0x40

    .line 170
    .line 171
    const/high16 v19, 0x180000

    .line 172
    .line 173
    if-eqz v18, :cond_11

    .line 174
    .line 175
    or-int v1, v1, v19

    .line 176
    .line 177
    move-object/from16 v3, p6

    .line 178
    .line 179
    goto :goto_d

    .line 180
    :cond_11
    and-int v19, v9, v19

    .line 181
    .line 182
    move-object/from16 v3, p6

    .line 183
    .line 184
    if-nez v19, :cond_13

    .line 185
    .line 186
    invoke-interface {v10, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    move-result v20

    .line 190
    if-eqz v20, :cond_12

    .line 191
    .line 192
    const/high16 v20, 0x100000

    .line 193
    .line 194
    goto :goto_c

    .line 195
    :cond_12
    const/high16 v20, 0x80000

    .line 196
    .line 197
    :goto_c
    or-int v1, v1, v20

    .line 198
    .line 199
    :cond_13
    :goto_d
    const v20, 0x92493

    .line 200
    .line 201
    .line 202
    and-int v11, v1, v20

    .line 203
    .line 204
    const v0, 0x92492

    .line 205
    .line 206
    .line 207
    const/4 v9, 0x0

    .line 208
    const/16 v21, 0x1

    .line 209
    .line 210
    if-eq v11, v0, :cond_14

    .line 211
    .line 212
    move/from16 v0, v21

    .line 213
    .line 214
    goto :goto_e

    .line 215
    :cond_14
    move v0, v9

    .line 216
    :goto_e
    and-int/lit8 v11, v1, 0x1

    .line 217
    .line 218
    invoke-interface {v10, v0, v11}, Landroidx/compose/runtime/Composer;->shouldExecute(ZI)Z

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_30

    .line 223
    .line 224
    if-eqz v2, :cond_15

    .line 225
    .line 226
    move/from16 v2, v21

    .line 227
    .line 228
    goto :goto_f

    .line 229
    :cond_15
    move v2, v4

    .line 230
    :goto_f
    if-eqz v5, :cond_17

    .line 231
    .line 232
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    sget-object v4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 237
    .line 238
    invoke-virtual {v4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 239
    .line 240
    .line 241
    move-result-object v4

    .line 242
    if-ne v0, v4, :cond_16

    .line 243
    .line 244
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 245
    .line 246
    const/16 v4, 0xd

    .line 247
    .line 248
    invoke-direct {v0, v4}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 249
    .line 250
    .line 251
    invoke-interface {v10, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 252
    .line 253
    .line 254
    :cond_16
    check-cast v0, Ls9/a;

    .line 255
    .line 256
    move-object v3, v0

    .line 257
    goto :goto_10

    .line 258
    :cond_17
    move-object v3, v7

    .line 259
    :goto_10
    if-eqz v12, :cond_19

    .line 260
    .line 261
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    sget-object v4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 266
    .line 267
    invoke-virtual {v4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v4

    .line 271
    if-ne v0, v4, :cond_18

    .line 272
    .line 273
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 274
    .line 275
    const/16 v4, 0xe

    .line 276
    .line 277
    invoke-direct {v0, v4}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 278
    .line 279
    .line 280
    invoke-interface {v10, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 281
    .line 282
    .line 283
    :cond_18
    check-cast v0, Ls9/a;

    .line 284
    .line 285
    move-object v4, v0

    .line 286
    goto :goto_11

    .line 287
    :cond_19
    move-object v4, v14

    .line 288
    :goto_11
    if-eqz v15, :cond_1a

    .line 289
    .line 290
    move/from16 v5, v21

    .line 291
    .line 292
    goto :goto_12

    .line 293
    :cond_1a
    move v5, v13

    .line 294
    :goto_12
    if-eqz v16, :cond_1c

    .line 295
    .line 296
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    sget-object v6, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 301
    .line 302
    invoke-virtual {v6}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 303
    .line 304
    .line 305
    move-result-object v6

    .line 306
    if-ne v0, v6, :cond_1b

    .line 307
    .line 308
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 309
    .line 310
    const/4 v6, 0x6

    .line 311
    invoke-direct {v0, v6}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v10, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 315
    .line 316
    .line 317
    :cond_1b
    check-cast v0, Ls9/a;

    .line 318
    .line 319
    move-object v6, v0

    .line 320
    :cond_1c
    if-eqz v18, :cond_1e

    .line 321
    .line 322
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    sget-object v7, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 327
    .line 328
    invoke-virtual {v7}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v7

    .line 332
    if-ne v0, v7, :cond_1d

    .line 333
    .line 334
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 335
    .line 336
    const/4 v7, 0x7

    .line 337
    invoke-direct {v0, v7}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 338
    .line 339
    .line 340
    invoke-interface {v10, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    :cond_1d
    check-cast v0, Ls9/a;

    .line 344
    .line 345
    move-object v7, v0

    .line 346
    goto :goto_13

    .line 347
    :cond_1e
    move-object/from16 v7, p6

    .line 348
    .line 349
    :goto_13
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-eqz v0, :cond_1f

    .line 354
    .line 355
    const/4 v0, -0x1

    .line 356
    const-string v11, "androidx.navigationevent.compose.NavigationEventHandler (NavigationEventHandler.kt:79)"

    .line 357
    .line 358
    const v12, 0x358b6fe0

    .line 359
    .line 360
    .line 361
    invoke-static {v12, v1, v0, v11}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 362
    .line 363
    .line 364
    :cond_1f
    sget-object v0, Landroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner;->INSTANCE:Landroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner;

    .line 365
    .line 366
    const/4 v11, 0x6

    .line 367
    invoke-virtual {v0, v10, v11}, Landroidx/navigationevent/compose/LocalNavigationEventDispatcherOwner;->getCurrent(Landroidx/compose/runtime/Composer;I)Landroidx/navigationevent/NavigationEventDispatcherOwner;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    if-eqz v0, :cond_2f

    .line 372
    .line 373
    invoke-interface {v0}, Landroidx/navigationevent/NavigationEventDispatcherOwner;->getNavigationEventDispatcher()Landroidx/navigationevent/NavigationEventDispatcher;

    .line 374
    .line 375
    .line 376
    move-result-object v11

    .line 377
    and-int/lit8 v12, v1, 0xe

    .line 378
    .line 379
    const/4 v0, 0x4

    .line 380
    if-ne v12, v0, :cond_20

    .line 381
    .line 382
    move/from16 v0, v21

    .line 383
    .line 384
    goto :goto_14

    .line 385
    :cond_20
    move v0, v9

    .line 386
    :goto_14
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v13

    .line 390
    if-nez v0, :cond_21

    .line 391
    .line 392
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 393
    .line 394
    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    if-ne v13, v0, :cond_22

    .line 399
    .line 400
    :cond_21
    new-instance v13, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

    .line 401
    .line 402
    invoke-virtual {v8}, Landroidx/navigationevent/compose/NavigationEventState;->getCurrentInfo()Landroidx/navigationevent/NavigationEventInfo;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    new-instance v14, Laa/o;

    .line 407
    .line 408
    const/4 v15, 0x4

    .line 409
    invoke-direct {v14, v8, v15}, Laa/o;-><init>(Ljava/lang/Object;I)V

    .line 410
    .line 411
    .line 412
    invoke-direct {v13, v0, v14}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;-><init>(Landroidx/navigationevent/NavigationEventInfo;Ls9/c;)V

    .line 413
    .line 414
    .line 415
    invoke-interface {v10, v13}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 416
    .line 417
    .line 418
    :cond_22
    check-cast v13, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;

    .line 419
    .line 420
    invoke-interface {v10, v13}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    and-int/lit8 v14, v1, 0x70

    .line 425
    .line 426
    const/16 v15, 0x20

    .line 427
    .line 428
    if-ne v14, v15, :cond_23

    .line 429
    .line 430
    move/from16 v14, v21

    .line 431
    .line 432
    goto :goto_15

    .line 433
    :cond_23
    move v14, v9

    .line 434
    :goto_15
    or-int/2addr v0, v14

    .line 435
    and-int/lit16 v14, v1, 0x380

    .line 436
    .line 437
    const/16 v15, 0x100

    .line 438
    .line 439
    if-ne v14, v15, :cond_24

    .line 440
    .line 441
    move/from16 v14, v21

    .line 442
    .line 443
    goto :goto_16

    .line 444
    :cond_24
    move v14, v9

    .line 445
    :goto_16
    or-int/2addr v0, v14

    .line 446
    and-int/lit16 v14, v1, 0x1c00

    .line 447
    .line 448
    const/16 v15, 0x800

    .line 449
    .line 450
    if-ne v14, v15, :cond_25

    .line 451
    .line 452
    move/from16 v14, v21

    .line 453
    .line 454
    goto :goto_17

    .line 455
    :cond_25
    move v14, v9

    .line 456
    :goto_17
    or-int/2addr v0, v14

    .line 457
    const v14, 0xe000

    .line 458
    .line 459
    .line 460
    and-int/2addr v14, v1

    .line 461
    const/16 v15, 0x4000

    .line 462
    .line 463
    if-ne v14, v15, :cond_26

    .line 464
    .line 465
    move/from16 v14, v21

    .line 466
    .line 467
    goto :goto_18

    .line 468
    :cond_26
    move v14, v9

    .line 469
    :goto_18
    or-int/2addr v0, v14

    .line 470
    const/high16 v14, 0x70000

    .line 471
    .line 472
    and-int/2addr v14, v1

    .line 473
    const/high16 v15, 0x20000

    .line 474
    .line 475
    if-ne v14, v15, :cond_27

    .line 476
    .line 477
    move/from16 v14, v21

    .line 478
    .line 479
    goto :goto_19

    .line 480
    :cond_27
    move v14, v9

    .line 481
    :goto_19
    or-int/2addr v0, v14

    .line 482
    const/high16 v14, 0x380000

    .line 483
    .line 484
    and-int/2addr v1, v14

    .line 485
    const/high16 v14, 0x100000

    .line 486
    .line 487
    if-ne v1, v14, :cond_28

    .line 488
    .line 489
    move/from16 v1, v21

    .line 490
    .line 491
    goto :goto_1a

    .line 492
    :cond_28
    move v1, v9

    .line 493
    :goto_1a
    or-int/2addr v0, v1

    .line 494
    const/4 v1, 0x4

    .line 495
    if-ne v12, v1, :cond_29

    .line 496
    .line 497
    move/from16 v1, v21

    .line 498
    .line 499
    goto :goto_1b

    .line 500
    :cond_29
    move v1, v9

    .line 501
    :goto_1b
    or-int/2addr v0, v1

    .line 502
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    move-result-object v1

    .line 506
    if-nez v0, :cond_2b

    .line 507
    .line 508
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 509
    .line 510
    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    if-ne v1, v0, :cond_2a

    .line 515
    .line 516
    goto :goto_1c

    .line 517
    :cond_2a
    move-object v0, v1

    .line 518
    move-object v1, v13

    .line 519
    goto :goto_1d

    .line 520
    :cond_2b
    :goto_1c
    new-instance v0, Landroidx/navigationevent/compose/c;

    .line 521
    .line 522
    move-object v1, v13

    .line 523
    invoke-direct/range {v0 .. v8}, Landroidx/navigationevent/compose/c;-><init>(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/navigationevent/compose/NavigationEventState;)V

    .line 524
    .line 525
    .line 526
    invoke-interface {v10, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 527
    .line 528
    .line 529
    :goto_1d
    check-cast v0, Ls9/a;

    .line 530
    .line 531
    invoke-static {v0, v10, v9}, Landroidx/compose/runtime/EffectsKt;->SideEffect(Ls9/a;Landroidx/compose/runtime/Composer;I)V

    .line 532
    .line 533
    .line 534
    const/4 v0, 0x4

    .line 535
    if-ne v12, v0, :cond_2c

    .line 536
    .line 537
    move/from16 v9, v21

    .line 538
    .line 539
    :cond_2c
    invoke-interface {v10, v1}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 540
    .line 541
    .line 542
    move-result v0

    .line 543
    or-int/2addr v0, v9

    .line 544
    invoke-interface {v10, v11}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 545
    .line 546
    .line 547
    move-result v9

    .line 548
    or-int/2addr v0, v9

    .line 549
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v9

    .line 553
    if-nez v0, :cond_2d

    .line 554
    .line 555
    sget-object v0, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 556
    .line 557
    invoke-virtual {v0}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    if-ne v9, v0, :cond_2e

    .line 562
    .line 563
    :cond_2d
    new-instance v9, Landroidx/navigationevent/compose/d;

    .line 564
    .line 565
    invoke-direct {v9, v8, v1, v11}, Landroidx/navigationevent/compose/d;-><init>(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/NavigationEventDispatcher;)V

    .line 566
    .line 567
    .line 568
    invoke-interface {v10, v9}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 569
    .line 570
    .line 571
    :cond_2e
    check-cast v9, Ls9/c;

    .line 572
    .line 573
    invoke-static {v8, v9, v10, v12}, Landroidx/compose/runtime/EffectsKt;->DisposableEffect(Ljava/lang/Object;Ls9/c;Landroidx/compose/runtime/Composer;I)V

    .line 574
    .line 575
    .line 576
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    if-eqz v0, :cond_31

    .line 581
    .line 582
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 583
    .line 584
    .line 585
    goto :goto_1e

    .line 586
    :cond_2f
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 587
    .line 588
    const-string v1, "No NavigationEventDispatcher was provided via LocalNavigationEventDispatcherOwner"

    .line 589
    .line 590
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 591
    .line 592
    .line 593
    throw v0

    .line 594
    :cond_30
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 595
    .line 596
    .line 597
    move v2, v4

    .line 598
    move-object v3, v7

    .line 599
    move v5, v13

    .line 600
    move-object v4, v14

    .line 601
    move-object/from16 v7, p6

    .line 602
    .line 603
    :cond_31
    :goto_1e
    invoke-interface {v10}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 604
    .line 605
    .line 606
    move-result-object v10

    .line 607
    if-eqz v10, :cond_32

    .line 608
    .line 609
    new-instance v0, Landroidx/navigationevent/compose/e;

    .line 610
    .line 611
    move/from16 v9, p9

    .line 612
    .line 613
    move-object v1, v8

    .line 614
    move/from16 v8, p8

    .line 615
    .line 616
    invoke-direct/range {v0 .. v9}, Landroidx/navigationevent/compose/e;-><init>(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;II)V

    .line 617
    .line 618
    .line 619
    invoke-interface {v10, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 620
    .line 621
    .line 622
    :cond_32
    return-void
.end method

.method private static final NavigationEventHandler$lambda$1$lambda$0()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationEventHandler$lambda$10$lambda$9(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/navigationevent/compose/NavigationEventState;->setTransitionState$navigationevent_compose(Landroidx/navigationevent/NavigationEventTransitionState;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Ld9/r0;->a:Ld9/r0;

    .line 5
    .line 6
    return-object p0
.end method

.method private static final NavigationEventHandler$lambda$12$lambda$11(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/navigationevent/compose/NavigationEventState;)Ld9/r0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/navigationevent/NavigationEventHandler;->setForwardEnabled(Z)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->setCurrentOnForwardCancelled(Ls9/a;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p3}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->setCurrentOnForwardCompleted(Ls9/a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p4}, Landroidx/navigationevent/NavigationEventHandler;->setBackEnabled(Z)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p5}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->setCurrentOnBackCancelled(Ls9/a;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p6}, Landroidx/navigationevent/compose/ComposeNavigationEventHandler;->setCurrentOnBackCompleted(Ls9/a;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p7}, Landroidx/navigationevent/compose/NavigationEventState;->getCurrentInfo()Landroidx/navigationevent/NavigationEventInfo;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p7}, Landroidx/navigationevent/compose/NavigationEventState;->getBackInfo()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p7}, Landroidx/navigationevent/compose/NavigationEventState;->getForwardInfo()Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p3

    .line 31
    invoke-virtual {p0, p1, p2, p3}, Landroidx/navigationevent/NavigationEventHandler;->setInfo(Landroidx/navigationevent/NavigationEventInfo;Ljava/util/List;Ljava/util/List;)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Ld9/r0;->a:Ld9/r0;

    .line 35
    .line 36
    return-object p0
.end method

.method private static final NavigationEventHandler$lambda$16$lambda$15(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/NavigationEventDispatcher;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/navigationevent/compose/NavigationEventState;->getSourceHandler$navigationevent_compose()Landroidx/navigationevent/NavigationEventHandler;

    .line 2
    .line 3
    .line 4
    move-result-object p3

    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Landroidx/navigationevent/compose/NavigationEventState;->setSourceHandler$navigationevent_compose(Landroidx/navigationevent/NavigationEventHandler;)V

    .line 8
    .line 9
    .line 10
    const/4 p3, 0x2

    .line 11
    const/4 v0, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {p2, p1, v1, p3, v0}, Landroidx/navigationevent/NavigationEventDispatcher;->addHandler$default(Landroidx/navigationevent/NavigationEventDispatcher;Landroidx/navigationevent/NavigationEventHandler;IILjava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    new-instance p2, Landroidx/navigationevent/compose/NavigationEventHandlerKt$NavigationEventHandler$lambda$16$lambda$15$$inlined$onDispose$1;

    .line 17
    .line 18
    invoke-direct {p2, p1, p0}, Landroidx/navigationevent/compose/NavigationEventHandlerKt$NavigationEventHandler$lambda$16$lambda$15$$inlined$onDispose$1;-><init>(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/compose/NavigationEventState;)V

    .line 19
    .line 20
    .line 21
    return-object p2

    .line 22
    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    const-string p3, "NavigationEventState \'"

    .line 25
    .line 26
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string p0, "\' is already registered with a NavigationEventHandler \'"

    .line 33
    .line 34
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p0, "\'."

    .line 41
    .line 42
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1
.end method

.method private static final NavigationEventHandler$lambda$17(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;
    .locals 11

    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 2
    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    .line 4
    .line 5
    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 13
    .line 14
    move-object/from16 v7, p6

    .line 15
    .line 16
    move/from16 v10, p8

    .line 17
    .line 18
    move-object/from16 v8, p9

    .line 19
    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Ld9/r0;->a:Ld9/r0;

    .line 24
    .line 25
    return-object p0
.end method

.method private static final NavigationEventHandler$lambda$3$lambda$2()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationEventHandler$lambda$5$lambda$4()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationEventHandler$lambda$7$lambda$6()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final NavigationForwardHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V
    .locals 16
    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigationevent/compose/NavigationEventState<",
            "+",
            "Landroidx/navigationevent/NavigationEventInfo;",
            ">;Z",
            "Ls9/a;",
            "Ls9/a;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v5, p5

    .line 2
    .line 3
    const v0, -0x679238f7

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p4

    .line 7
    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 9
    .line 10
    .line 11
    move-result-object v13

    .line 12
    and-int/lit8 v1, v5, 0x6

    .line 13
    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    move-object/from16 v1, p0

    .line 17
    .line 18
    invoke-interface {v13, v1}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v1, p0

    .line 30
    .line 31
    move v2, v5

    .line 32
    :goto_1
    and-int/lit8 v3, p6, 0x2

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    or-int/lit8 v2, v2, 0x30

    .line 37
    .line 38
    :cond_2
    move/from16 v4, p1

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v4, v5, 0x30

    .line 42
    .line 43
    if-nez v4, :cond_2

    .line 44
    .line 45
    move/from16 v4, p1

    .line 46
    .line 47
    invoke-interface {v13, v4}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 52
    .line 53
    const/16 v6, 0x20

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 57
    .line 58
    :goto_2
    or-int/2addr v2, v6

    .line 59
    :goto_3
    and-int/lit8 v6, p6, 0x4

    .line 60
    .line 61
    if-eqz v6, :cond_6

    .line 62
    .line 63
    or-int/lit16 v2, v2, 0x180

    .line 64
    .line 65
    :cond_5
    move-object/from16 v7, p2

    .line 66
    .line 67
    goto :goto_5

    .line 68
    :cond_6
    and-int/lit16 v7, v5, 0x180

    .line 69
    .line 70
    if-nez v7, :cond_5

    .line 71
    .line 72
    move-object/from16 v7, p2

    .line 73
    .line 74
    invoke-interface {v13, v7}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v8

    .line 78
    if-eqz v8, :cond_7

    .line 79
    .line 80
    const/16 v8, 0x100

    .line 81
    .line 82
    goto :goto_4

    .line 83
    :cond_7
    const/16 v8, 0x80

    .line 84
    .line 85
    :goto_4
    or-int/2addr v2, v8

    .line 86
    :goto_5
    and-int/lit16 v8, v5, 0xc00

    .line 87
    .line 88
    move-object/from16 v9, p3

    .line 89
    .line 90
    if-nez v8, :cond_9

    .line 91
    .line 92
    invoke-interface {v13, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v8

    .line 96
    if-eqz v8, :cond_8

    .line 97
    .line 98
    const/16 v8, 0x800

    .line 99
    .line 100
    goto :goto_6

    .line 101
    :cond_8
    const/16 v8, 0x400

    .line 102
    .line 103
    :goto_6
    or-int/2addr v2, v8

    .line 104
    :cond_9
    and-int/lit16 v8, v2, 0x493

    .line 105
    .line 106
    const/16 v10, 0x492

    .line 107
    .line 108
    const/4 v11, 0x1

    .line 109
    if-eq v8, v10, :cond_a

    .line 110
    .line 111
    move v8, v11

    .line 112
    goto :goto_7

    .line 113
    :cond_a
    const/4 v8, 0x0

    .line 114
    :goto_7
    and-int/lit8 v10, v2, 0x1

    .line 115
    .line 116
    invoke-interface {v13, v8, v10}, Landroidx/compose/runtime/Composer;->shouldExecute(ZI)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_12

    .line 121
    .line 122
    if-eqz v3, :cond_b

    .line 123
    .line 124
    move v7, v11

    .line 125
    goto :goto_8

    .line 126
    :cond_b
    move v7, v4

    .line 127
    :goto_8
    if-eqz v6, :cond_d

    .line 128
    .line 129
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    sget-object v4, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 134
    .line 135
    invoke-virtual {v4}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 136
    .line 137
    .line 138
    move-result-object v4

    .line 139
    if-ne v3, v4, :cond_c

    .line 140
    .line 141
    new-instance v3, Landroidx/navigationevent/compose/b;

    .line 142
    .line 143
    const/4 v4, 0x5

    .line 144
    invoke-direct {v3, v4}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 145
    .line 146
    .line 147
    invoke-interface {v13, v3}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_c
    check-cast v3, Ls9/a;

    .line 151
    .line 152
    move-object v8, v3

    .line 153
    goto :goto_9

    .line 154
    :cond_d
    move-object/from16 v8, p2

    .line 155
    .line 156
    :goto_9
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    if-eqz v3, :cond_e

    .line 161
    .line 162
    const/4 v3, -0x1

    .line 163
    const-string v4, "androidx.navigationevent.compose.NavigationForwardHandler (NavigationEventHandler.kt:181)"

    .line 164
    .line 165
    invoke-static {v0, v2, v3, v4}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 166
    .line 167
    .line 168
    :cond_e
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    sget-object v3, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 173
    .line 174
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    if-ne v0, v4, :cond_f

    .line 179
    .line 180
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 181
    .line 182
    const/16 v4, 0x8

    .line 183
    .line 184
    invoke-direct {v0, v4}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    :cond_f
    move-object v11, v0

    .line 191
    check-cast v11, Ls9/a;

    .line 192
    .line 193
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-virtual {v3}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    if-ne v0, v3, :cond_10

    .line 202
    .line 203
    new-instance v0, Landroidx/navigationevent/compose/b;

    .line 204
    .line 205
    const/16 v3, 0x9

    .line 206
    .line 207
    invoke-direct {v0, v3}, Landroidx/navigationevent/compose/b;-><init>(I)V

    .line 208
    .line 209
    .line 210
    invoke-interface {v13, v0}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_10
    move-object v12, v0

    .line 214
    check-cast v12, Ls9/a;

    .line 215
    .line 216
    and-int/lit8 v0, v2, 0xe

    .line 217
    .line 218
    const v3, 0x1b6000

    .line 219
    .line 220
    .line 221
    or-int/2addr v0, v3

    .line 222
    and-int/lit8 v3, v2, 0x70

    .line 223
    .line 224
    or-int/2addr v0, v3

    .line 225
    and-int/lit16 v3, v2, 0x380

    .line 226
    .line 227
    or-int/2addr v0, v3

    .line 228
    and-int/lit16 v2, v2, 0x1c00

    .line 229
    .line 230
    or-int v14, v0, v2

    .line 231
    .line 232
    const/4 v15, 0x0

    .line 233
    const/4 v10, 0x0

    .line 234
    move-object v6, v1

    .line 235
    invoke-static/range {v6 .. v15}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V

    .line 236
    .line 237
    .line 238
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 239
    .line 240
    .line 241
    move-result v0

    .line 242
    if-eqz v0, :cond_11

    .line 243
    .line 244
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 245
    .line 246
    .line 247
    :cond_11
    move v2, v7

    .line 248
    move-object v3, v8

    .line 249
    goto :goto_a

    .line 250
    :cond_12
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 251
    .line 252
    .line 253
    move-object/from16 v3, p2

    .line 254
    .line 255
    move v2, v4

    .line 256
    :goto_a
    invoke-interface {v13}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 257
    .line 258
    .line 259
    move-result-object v8

    .line 260
    if-eqz v8, :cond_13

    .line 261
    .line 262
    new-instance v0, Landroidx/navigationevent/compose/f;

    .line 263
    .line 264
    const/4 v7, 0x0

    .line 265
    move-object/from16 v1, p0

    .line 266
    .line 267
    move-object/from16 v4, p3

    .line 268
    .line 269
    move/from16 v6, p6

    .line 270
    .line 271
    invoke-direct/range {v0 .. v7}, Landroidx/navigationevent/compose/f;-><init>(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;III)V

    .line 272
    .line 273
    .line 274
    invoke-interface {v8, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 275
    .line 276
    .line 277
    :cond_13
    return-void
.end method

.method private static final NavigationForwardHandler$lambda$26$lambda$25()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationForwardHandler$lambda$28$lambda$27()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationForwardHandler$lambda$30$lambda$29()Ld9/r0;
    .locals 1

    .line 1
    sget-object v0, Ld9/r0;->a:Ld9/r0;

    .line 2
    .line 3
    return-object v0
.end method

.method private static final NavigationForwardHandler$lambda$31(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;
    .locals 7

    .line 1
    or-int/lit8 p4, p4, 0x1

    .line 2
    .line 3
    invoke-static {p4}, Landroidx/compose/runtime/RecomposeScopeImplKt;->updateChangedFlags(I)I

    .line 4
    .line 5
    .line 6
    move-result v5

    .line 7
    move-object v0, p0

    .line 8
    move v1, p1

    .line 9
    move-object v2, p2

    .line 10
    move-object v3, p3

    .line 11
    move v6, p5

    .line 12
    move-object v4, p6

    .line 13
    invoke-static/range {v0 .. v6}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationForwardHandler(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;Landroidx/compose/runtime/Composer;II)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Ld9/r0;->a:Ld9/r0;

    .line 17
    .line 18
    return-object p0
.end method

.method public static synthetic a()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationForwardHandler$lambda$28$lambda$27()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationForwardHandler$lambda$31(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$5$lambda$4()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic d(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/navigationevent/compose/NavigationEventState;)Ld9/r0;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$12$lambda$11(Landroidx/navigationevent/compose/ComposeNavigationEventHandler;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;Landroidx/navigationevent/compose/NavigationEventState;)Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationBackHandler$lambda$21$lambda$20()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic f()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationForwardHandler$lambda$26$lambda$25()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic g(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationBackHandler$lambda$24(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$1$lambda$0()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic i()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$3$lambda$2()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic j(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$10$lambda$9(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/NavigationEventTransitionState;)Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/NavigationEventDispatcher;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$16$lambda$15(Landroidx/navigationevent/compose/NavigationEventState;Landroidx/navigationevent/compose/ComposeNavigationEventHandler;Landroidx/navigationevent/NavigationEventDispatcher;Landroidx/compose/runtime/DisposableEffectScope;)Landroidx/compose/runtime/DisposableEffectResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationForwardHandler$lambda$30$lambda$29()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic m()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationBackHandler$lambda$19$lambda$18()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic n()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationBackHandler$lambda$23$lambda$22()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic o()Ld9/r0;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$7$lambda$6()Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic p(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;
    .locals 0

    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/navigationevent/compose/NavigationEventHandlerKt;->NavigationEventHandler$lambda$17(Landroidx/navigationevent/compose/NavigationEventState;ZLs9/a;Ls9/a;ZLs9/a;Ls9/a;IILandroidx/compose/runtime/Composer;I)Ld9/r0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
