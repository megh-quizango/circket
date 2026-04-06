.class public final Landroidx/compose/material3/ExpressiveNavigationBarKt;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field private static final ActiveIconColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

.field private static final ActiveIndicatorColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

.field private static final ActiveIndicatorShape:Landroidx/compose/material3/tokens/ShapeKeyTokens;

.field private static final ActiveLabelTextColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

.field private static final IconSize:F

.field private static final InactiveIconColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

.field private static final InactiveLabelTextColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

.field private static final LabelTextFont:Landroidx/compose/material3/tokens/TypographyKeyTokens;

.field private static final NavigationBarHeight:F

.field private static final StartIconIndicatorHorizontalPadding:F

.field private static final StartIconIndicatorVerticalPadding:F

.field private static final StartIconItemActiveIndicatorHeight:F

.field private static final StartIconToLabelPadding:F

.field private static final TopIconIndicatorHorizontalPadding:F

.field private static final TopIconIndicatorToLabelPadding:F

.field private static final TopIconIndicatorVerticalPadding:F

.field private static final TopIconItemActiveIndicatorHeight:F

.field private static final TopIconItemActiveIndicatorWidth:F

.field private static final TopIconItemVerticalPadding:F


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-wide/high16 v0, 0x4038000000000000L    # 24.0

    .line 2
    .line 3
    double-to-float v0, v0

    .line 4
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    sput v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->IconSize:F

    .line 9
    .line 10
    const/16 v1, 0x38

    .line 11
    .line 12
    int-to-float v1, v1

    .line 13
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    sput v1, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconItemActiveIndicatorWidth:F

    .line 18
    .line 19
    const/16 v2, 0x20

    .line 20
    .line 21
    int-to-float v2, v2

    .line 22
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    sput v2, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconItemActiveIndicatorHeight:F

    .line 27
    .line 28
    const/16 v3, 0x28

    .line 29
    .line 30
    int-to-float v3, v3

    .line 31
    invoke-static {v3}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    sput v3, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconItemActiveIndicatorHeight:F

    .line 36
    .line 37
    sget-object v4, Landroidx/compose/material3/tokens/TypographyKeyTokens;->LabelMedium:Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 38
    .line 39
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->LabelTextFont:Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 40
    .line 41
    sget-object v4, Landroidx/compose/material3/tokens/ShapeKeyTokens;->CornerFull:Landroidx/compose/material3/tokens/ShapeKeyTokens;

    .line 42
    .line 43
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveIndicatorShape:Landroidx/compose/material3/tokens/ShapeKeyTokens;

    .line 44
    .line 45
    sget-object v4, Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;->Secondary:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 46
    .line 47
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveIconColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 48
    .line 49
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveLabelTextColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 50
    .line 51
    sget-object v4, Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;->SecondaryContainer:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 52
    .line 53
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveIndicatorColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 54
    .line 55
    sget-object v4, Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;->OnSurfaceVariant:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 56
    .line 57
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->InactiveIconColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 58
    .line 59
    sput-object v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->InactiveLabelTextColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 60
    .line 61
    const/16 v4, 0x40

    .line 62
    .line 63
    int-to-float v4, v4

    .line 64
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    sput v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->NavigationBarHeight:F

    .line 69
    .line 70
    const/4 v4, 0x6

    .line 71
    int-to-float v4, v4

    .line 72
    invoke-static {v4}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    sput v4, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconItemVerticalPadding:F

    .line 77
    .line 78
    sub-float/2addr v2, v0

    .line 79
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const/4 v4, 0x2

    .line 84
    int-to-float v4, v4

    .line 85
    div-float/2addr v2, v4

    .line 86
    invoke-static {v2}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    sput v2, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorVerticalPadding:F

    .line 91
    .line 92
    sub-float/2addr v1, v0

    .line 93
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    div-float/2addr v1, v4

    .line 98
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    sput v1, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorHorizontalPadding:F

    .line 103
    .line 104
    sub-float/2addr v3, v0

    .line 105
    invoke-static {v3}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    div-float/2addr v0, v4

    .line 110
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    sput v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconIndicatorVerticalPadding:F

    .line 115
    .line 116
    const/4 v0, 0x4

    .line 117
    int-to-float v0, v0

    .line 118
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    sput v1, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorToLabelPadding:F

    .line 123
    .line 124
    const/16 v1, 0x10

    .line 125
    .line 126
    int-to-float v1, v1

    .line 127
    invoke-static {v1}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    sput v1, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconIndicatorHorizontalPadding:F

    .line 132
    .line 133
    invoke-static {v0}, Landroidx/compose/ui/unit/Dp;->constructor-impl(F)F

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    sput v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconToLabelPadding:F

    .line 138
    .line 139
    return-void
.end method

.method public static final ExpressiveNavigationBar-NiJtXQ4(Landroidx/compose/ui/Modifier;JJLandroidx/compose/foundation/layout/WindowInsets;ILs9/e;Landroidx/compose/runtime/Composer;II)V
    .locals 23
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/Modifier;",
            "JJ",
            "Landroidx/compose/foundation/layout/WindowInsets;",
            "I",
            "Ls9/e;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move-object/from16 v8, p7

    .line 2
    .line 3
    move/from16 v9, p9

    .line 4
    .line 5
    const v0, -0x45cda6bb

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p8

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p10, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v3, v9, 0x6

    .line 19
    .line 20
    move v4, v3

    .line 21
    move-object/from16 v3, p0

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v9, 0x6

    .line 25
    .line 26
    if-nez v3, :cond_2

    .line 27
    .line 28
    move-object/from16 v3, p0

    .line 29
    .line 30
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 35
    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v9

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move-object/from16 v3, p0

    .line 42
    .line 43
    move v4, v9

    .line 44
    :goto_1
    and-int/lit8 v5, v9, 0x30

    .line 45
    .line 46
    if-nez v5, :cond_5

    .line 47
    .line 48
    and-int/lit8 v5, p10, 0x2

    .line 49
    .line 50
    if-nez v5, :cond_3

    .line 51
    .line 52
    move-wide/from16 v5, p1

    .line 53
    .line 54
    invoke-interface {v1, v5, v6}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-eqz v7, :cond_4

    .line 59
    .line 60
    const/16 v7, 0x20

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    move-wide/from16 v5, p1

    .line 64
    .line 65
    :cond_4
    const/16 v7, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v4, v7

    .line 68
    goto :goto_3

    .line 69
    :cond_5
    move-wide/from16 v5, p1

    .line 70
    .line 71
    :goto_3
    and-int/lit16 v7, v9, 0x180

    .line 72
    .line 73
    if-nez v7, :cond_7

    .line 74
    .line 75
    and-int/lit8 v7, p10, 0x4

    .line 76
    .line 77
    move-wide/from16 v10, p3

    .line 78
    .line 79
    if-nez v7, :cond_6

    .line 80
    .line 81
    invoke-interface {v1, v10, v11}, Landroidx/compose/runtime/Composer;->changed(J)Z

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_6

    .line 86
    .line 87
    const/16 v7, 0x100

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/16 v7, 0x80

    .line 91
    .line 92
    :goto_4
    or-int/2addr v4, v7

    .line 93
    goto :goto_5

    .line 94
    :cond_7
    move-wide/from16 v10, p3

    .line 95
    .line 96
    :goto_5
    and-int/lit16 v7, v9, 0xc00

    .line 97
    .line 98
    if-nez v7, :cond_a

    .line 99
    .line 100
    and-int/lit8 v7, p10, 0x8

    .line 101
    .line 102
    if-nez v7, :cond_8

    .line 103
    .line 104
    move-object/from16 v7, p5

    .line 105
    .line 106
    invoke-interface {v1, v7}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v12

    .line 110
    if-eqz v12, :cond_9

    .line 111
    .line 112
    const/16 v12, 0x800

    .line 113
    .line 114
    goto :goto_6

    .line 115
    :cond_8
    move-object/from16 v7, p5

    .line 116
    .line 117
    :cond_9
    const/16 v12, 0x400

    .line 118
    .line 119
    :goto_6
    or-int/2addr v4, v12

    .line 120
    goto :goto_7

    .line 121
    :cond_a
    move-object/from16 v7, p5

    .line 122
    .line 123
    :goto_7
    and-int/lit16 v12, v9, 0x6000

    .line 124
    .line 125
    if-nez v12, :cond_d

    .line 126
    .line 127
    and-int/lit8 v12, p10, 0x10

    .line 128
    .line 129
    if-nez v12, :cond_b

    .line 130
    .line 131
    move/from16 v12, p6

    .line 132
    .line 133
    invoke-interface {v1, v12}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 134
    .line 135
    .line 136
    move-result v13

    .line 137
    if-eqz v13, :cond_c

    .line 138
    .line 139
    const/16 v13, 0x4000

    .line 140
    .line 141
    goto :goto_8

    .line 142
    :cond_b
    move/from16 v12, p6

    .line 143
    .line 144
    :cond_c
    const/16 v13, 0x2000

    .line 145
    .line 146
    :goto_8
    or-int/2addr v4, v13

    .line 147
    goto :goto_9

    .line 148
    :cond_d
    move/from16 v12, p6

    .line 149
    .line 150
    :goto_9
    and-int/lit8 v13, p10, 0x20

    .line 151
    .line 152
    const/high16 v14, 0x30000

    .line 153
    .line 154
    if-eqz v13, :cond_e

    .line 155
    .line 156
    or-int/2addr v4, v14

    .line 157
    goto :goto_b

    .line 158
    :cond_e
    and-int v13, v9, v14

    .line 159
    .line 160
    if-nez v13, :cond_10

    .line 161
    .line 162
    invoke-interface {v1, v8}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    if-eqz v13, :cond_f

    .line 167
    .line 168
    const/high16 v13, 0x20000

    .line 169
    .line 170
    goto :goto_a

    .line 171
    :cond_f
    const/high16 v13, 0x10000

    .line 172
    .line 173
    :goto_a
    or-int/2addr v4, v13

    .line 174
    :cond_10
    :goto_b
    const v13, 0x12493

    .line 175
    .line 176
    .line 177
    and-int/2addr v13, v4

    .line 178
    const v14, 0x12492

    .line 179
    .line 180
    .line 181
    if-ne v13, v14, :cond_12

    .line 182
    .line 183
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 184
    .line 185
    .line 186
    move-result v13

    .line 187
    if-nez v13, :cond_11

    .line 188
    .line 189
    goto :goto_c

    .line 190
    :cond_11
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 191
    .line 192
    .line 193
    move-object/from16 v20, v1

    .line 194
    .line 195
    move-object v1, v3

    .line 196
    move-wide v2, v5

    .line 197
    move-object v6, v7

    .line 198
    move-wide v4, v10

    .line 199
    move v7, v12

    .line 200
    goto/16 :goto_10

    .line 201
    .line 202
    :cond_12
    :goto_c
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 203
    .line 204
    .line 205
    and-int/lit8 v13, v9, 0x1

    .line 206
    .line 207
    const v14, -0xe001

    .line 208
    .line 209
    .line 210
    if-eqz v13, :cond_19

    .line 211
    .line 212
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 213
    .line 214
    .line 215
    move-result v13

    .line 216
    if-eqz v13, :cond_13

    .line 217
    .line 218
    goto :goto_d

    .line 219
    :cond_13
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 220
    .line 221
    .line 222
    and-int/lit8 v2, p10, 0x2

    .line 223
    .line 224
    if-eqz v2, :cond_14

    .line 225
    .line 226
    and-int/lit8 v4, v4, -0x71

    .line 227
    .line 228
    :cond_14
    and-int/lit8 v2, p10, 0x4

    .line 229
    .line 230
    if-eqz v2, :cond_15

    .line 231
    .line 232
    and-int/lit16 v4, v4, -0x381

    .line 233
    .line 234
    :cond_15
    and-int/lit8 v2, p10, 0x8

    .line 235
    .line 236
    if-eqz v2, :cond_16

    .line 237
    .line 238
    and-int/lit16 v4, v4, -0x1c01

    .line 239
    .line 240
    :cond_16
    and-int/lit8 v2, p10, 0x10

    .line 241
    .line 242
    if-eqz v2, :cond_17

    .line 243
    .line 244
    and-int/2addr v4, v14

    .line 245
    :cond_17
    move-object v2, v3

    .line 246
    :cond_18
    move-wide v14, v10

    .line 247
    move v3, v12

    .line 248
    move-wide v12, v5

    .line 249
    goto :goto_f

    .line 250
    :cond_19
    :goto_d
    if-eqz v2, :cond_1a

    .line 251
    .line 252
    sget-object v2, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 253
    .line 254
    goto :goto_e

    .line 255
    :cond_1a
    move-object v2, v3

    .line 256
    :goto_e
    and-int/lit8 v3, p10, 0x2

    .line 257
    .line 258
    const/4 v13, 0x6

    .line 259
    if-eqz v3, :cond_1b

    .line 260
    .line 261
    sget-object v3, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->INSTANCE:Landroidx/compose/material3/ExpressiveNavigationBarDefaults;

    .line 262
    .line 263
    invoke-virtual {v3, v1, v13}, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->getContainerColor(Landroidx/compose/runtime/Composer;I)J

    .line 264
    .line 265
    .line 266
    move-result-wide v5

    .line 267
    and-int/lit8 v4, v4, -0x71

    .line 268
    .line 269
    :cond_1b
    and-int/lit8 v3, p10, 0x4

    .line 270
    .line 271
    if-eqz v3, :cond_1c

    .line 272
    .line 273
    sget-object v3, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->INSTANCE:Landroidx/compose/material3/ExpressiveNavigationBarDefaults;

    .line 274
    .line 275
    invoke-virtual {v3, v1, v13}, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->getContentColor(Landroidx/compose/runtime/Composer;I)J

    .line 276
    .line 277
    .line 278
    move-result-wide v10

    .line 279
    and-int/lit16 v4, v4, -0x381

    .line 280
    .line 281
    :cond_1c
    and-int/lit8 v3, p10, 0x8

    .line 282
    .line 283
    if-eqz v3, :cond_1d

    .line 284
    .line 285
    sget-object v3, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->INSTANCE:Landroidx/compose/material3/ExpressiveNavigationBarDefaults;

    .line 286
    .line 287
    invoke-virtual {v3, v1, v13}, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->getWindowInsets(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    and-int/lit16 v4, v4, -0x1c01

    .line 292
    .line 293
    move-object v7, v3

    .line 294
    :cond_1d
    and-int/lit8 v3, p10, 0x10

    .line 295
    .line 296
    if-eqz v3, :cond_18

    .line 297
    .line 298
    sget-object v3, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->INSTANCE:Landroidx/compose/material3/ExpressiveNavigationBarDefaults;

    .line 299
    .line 300
    invoke-virtual {v3}, Landroidx/compose/material3/ExpressiveNavigationBarDefaults;->getArrangement-Ebr7WPU()I

    .line 301
    .line 302
    .line 303
    move-result v3

    .line 304
    and-int/2addr v4, v14

    .line 305
    move-wide v12, v5

    .line 306
    move-wide v14, v10

    .line 307
    :goto_f
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 308
    .line 309
    .line 310
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 311
    .line 312
    .line 313
    move-result v5

    .line 314
    if-eqz v5, :cond_1e

    .line 315
    .line 316
    const/4 v5, -0x1

    .line 317
    const-string v6, "androidx.compose.material3.ExpressiveNavigationBar (ExpressiveNavigationBar.kt:88)"

    .line 318
    .line 319
    invoke-static {v0, v4, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 320
    .line 321
    .line 322
    :cond_1e
    new-instance v0, Landroidx/compose/material3/ExpressiveNavigationBarKt$ExpressiveNavigationBar$1;

    .line 323
    .line 324
    invoke-direct {v0, v2, v7, v3, v8}, Landroidx/compose/material3/ExpressiveNavigationBarKt$ExpressiveNavigationBar$1;-><init>(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/WindowInsets;ILs9/e;)V

    .line 325
    .line 326
    .line 327
    const/16 v5, 0x36

    .line 328
    .line 329
    const v6, 0x5dccb94a

    .line 330
    .line 331
    .line 332
    const/4 v10, 0x1

    .line 333
    invoke-static {v6, v10, v0, v1, v5}, Landroidx/compose/runtime/internal/ComposableLambdaKt;->rememberComposableLambda(IZLjava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/internal/ComposableLambda;

    .line 334
    .line 335
    .line 336
    move-result-object v19

    .line 337
    shl-int/lit8 v0, v4, 0x3

    .line 338
    .line 339
    and-int/lit16 v4, v0, 0x380

    .line 340
    .line 341
    const/high16 v5, 0xc00000

    .line 342
    .line 343
    or-int/2addr v4, v5

    .line 344
    and-int/lit16 v0, v0, 0x1c00

    .line 345
    .line 346
    or-int v21, v4, v0

    .line 347
    .line 348
    const/16 v22, 0x73

    .line 349
    .line 350
    const/4 v10, 0x0

    .line 351
    const/4 v11, 0x0

    .line 352
    const/16 v16, 0x0

    .line 353
    .line 354
    const/16 v17, 0x0

    .line 355
    .line 356
    const/16 v18, 0x0

    .line 357
    .line 358
    move-object/from16 v20, v1

    .line 359
    .line 360
    invoke-static/range {v10 .. v22}, Landroidx/compose/material3/SurfaceKt;->Surface-T9BRK9s(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Ls9/e;Landroidx/compose/runtime/Composer;II)V

    .line 361
    .line 362
    .line 363
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 364
    .line 365
    .line 366
    move-result v0

    .line 367
    if-eqz v0, :cond_1f

    .line 368
    .line 369
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 370
    .line 371
    .line 372
    :cond_1f
    move-object v1, v2

    .line 373
    move-object v6, v7

    .line 374
    move-wide v4, v14

    .line 375
    move v7, v3

    .line 376
    move-wide v2, v12

    .line 377
    :goto_10
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 378
    .line 379
    .line 380
    move-result-object v11

    .line 381
    if-eqz v11, :cond_20

    .line 382
    .line 383
    new-instance v0, Landroidx/compose/material3/ExpressiveNavigationBarKt$ExpressiveNavigationBar$2;

    .line 384
    .line 385
    move/from16 v10, p10

    .line 386
    .line 387
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/ExpressiveNavigationBarKt$ExpressiveNavigationBar$2;-><init>(Landroidx/compose/ui/Modifier;JJLandroidx/compose/foundation/layout/WindowInsets;ILs9/e;II)V

    .line 388
    .line 389
    .line 390
    invoke-interface {v11, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 391
    .line 392
    .line 393
    :cond_20
    return-void
.end method

.method public static final ExpressiveNavigationBarItem-pli-t6k(ZLs9/a;Ls9/e;Landroidx/compose/ui/Modifier;ZLs9/e;Ls9/e;ILandroidx/compose/material3/NavigationItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V
    .locals 34
    .annotation build Landroidx/compose/material3/ExperimentalMaterial3Api;
    .end annotation

    .annotation build Landroidx/compose/runtime/Composable;
    .end annotation

    .annotation build Landroidx/compose/runtime/ComposableInferredTarget;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ls9/a;",
            "Ls9/e;",
            "Landroidx/compose/ui/Modifier;",
            "Z",
            "Ls9/e;",
            "Ls9/e;",
            "I",
            "Landroidx/compose/material3/NavigationItemColors;",
            "Landroidx/compose/foundation/interaction/MutableInteractionSource;",
            "Landroidx/compose/runtime/Composer;",
            "II)V"
        }
    .end annotation

    .line 1
    move/from16 v11, p11

    .line 2
    .line 3
    move/from16 v12, p12

    .line 4
    .line 5
    const v0, 0x4a88bb72    # 4480441.0f

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p10

    .line 9
    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->startRestartGroup(I)Landroidx/compose/runtime/Composer;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v12, 0x1

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    or-int/lit8 v2, v11, 0x6

    .line 19
    .line 20
    move/from16 v13, p0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v11, 0x6

    .line 24
    .line 25
    move/from16 v13, p0

    .line 26
    .line 27
    if-nez v2, :cond_2

    .line 28
    .line 29
    invoke-interface {v1, v13}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v11

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v11

    .line 41
    :goto_1
    and-int/lit8 v3, v12, 0x2

    .line 42
    .line 43
    if-eqz v3, :cond_3

    .line 44
    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 46
    .line 47
    move-object/from16 v14, p1

    .line 48
    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v11, 0x30

    .line 51
    .line 52
    move-object/from16 v14, p1

    .line 53
    .line 54
    if-nez v3, :cond_5

    .line 55
    .line 56
    invoke-interface {v1, v14}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 61
    .line 62
    const/16 v3, 0x20

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 66
    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v12, 0x4

    .line 69
    .line 70
    if-eqz v3, :cond_7

    .line 71
    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 73
    .line 74
    :cond_6
    move-object/from16 v3, p2

    .line 75
    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v3, v11, 0x180

    .line 78
    .line 79
    if-nez v3, :cond_6

    .line 80
    .line 81
    move-object/from16 v3, p2

    .line 82
    .line 83
    invoke-interface {v1, v3}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    if-eqz v4, :cond_8

    .line 88
    .line 89
    const/16 v4, 0x100

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v4, 0x80

    .line 93
    .line 94
    :goto_4
    or-int/2addr v2, v4

    .line 95
    :goto_5
    and-int/lit8 v4, v12, 0x8

    .line 96
    .line 97
    if-eqz v4, :cond_a

    .line 98
    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 100
    .line 101
    :cond_9
    move-object/from16 v5, p3

    .line 102
    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v5, v11, 0xc00

    .line 105
    .line 106
    if-nez v5, :cond_9

    .line 107
    .line 108
    move-object/from16 v5, p3

    .line 109
    .line 110
    invoke-interface {v1, v5}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    if-eqz v6, :cond_b

    .line 115
    .line 116
    const/16 v6, 0x800

    .line 117
    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v6, 0x400

    .line 120
    .line 121
    :goto_6
    or-int/2addr v2, v6

    .line 122
    :goto_7
    and-int/lit8 v6, v12, 0x10

    .line 123
    .line 124
    if-eqz v6, :cond_d

    .line 125
    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 127
    .line 128
    :cond_c
    move/from16 v7, p4

    .line 129
    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v7, v11, 0x6000

    .line 132
    .line 133
    if-nez v7, :cond_c

    .line 134
    .line 135
    move/from16 v7, p4

    .line 136
    .line 137
    invoke-interface {v1, v7}, Landroidx/compose/runtime/Composer;->changed(Z)Z

    .line 138
    .line 139
    .line 140
    move-result v8

    .line 141
    if-eqz v8, :cond_e

    .line 142
    .line 143
    const/16 v8, 0x4000

    .line 144
    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v8, 0x2000

    .line 147
    .line 148
    :goto_8
    or-int/2addr v2, v8

    .line 149
    :goto_9
    and-int/lit8 v8, v12, 0x20

    .line 150
    .line 151
    const/high16 v9, 0x30000

    .line 152
    .line 153
    if-eqz v8, :cond_10

    .line 154
    .line 155
    or-int/2addr v2, v9

    .line 156
    :cond_f
    move-object/from16 v9, p5

    .line 157
    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v9, v11

    .line 160
    if-nez v9, :cond_f

    .line 161
    .line 162
    move-object/from16 v9, p5

    .line 163
    .line 164
    invoke-interface {v1, v9}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    if-eqz v10, :cond_11

    .line 169
    .line 170
    const/high16 v10, 0x20000

    .line 171
    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v10, 0x10000

    .line 174
    .line 175
    :goto_a
    or-int/2addr v2, v10

    .line 176
    :goto_b
    and-int/lit8 v10, v12, 0x40

    .line 177
    .line 178
    const/high16 v15, 0x180000

    .line 179
    .line 180
    if-eqz v10, :cond_13

    .line 181
    .line 182
    or-int/2addr v2, v15

    .line 183
    :cond_12
    move-object/from16 v15, p6

    .line 184
    .line 185
    goto :goto_d

    .line 186
    :cond_13
    and-int/2addr v15, v11

    .line 187
    if-nez v15, :cond_12

    .line 188
    .line 189
    move-object/from16 v15, p6

    .line 190
    .line 191
    invoke-interface {v1, v15}, Landroidx/compose/runtime/Composer;->changedInstance(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v16

    .line 195
    if-eqz v16, :cond_14

    .line 196
    .line 197
    const/high16 v16, 0x100000

    .line 198
    .line 199
    goto :goto_c

    .line 200
    :cond_14
    const/high16 v16, 0x80000

    .line 201
    .line 202
    :goto_c
    or-int v2, v2, v16

    .line 203
    .line 204
    :goto_d
    and-int/lit16 v0, v12, 0x80

    .line 205
    .line 206
    const/high16 v17, 0xc00000

    .line 207
    .line 208
    if-eqz v0, :cond_16

    .line 209
    .line 210
    or-int v2, v2, v17

    .line 211
    .line 212
    :cond_15
    move/from16 v17, v0

    .line 213
    .line 214
    move/from16 v0, p7

    .line 215
    .line 216
    goto :goto_f

    .line 217
    :cond_16
    and-int v17, v11, v17

    .line 218
    .line 219
    if-nez v17, :cond_15

    .line 220
    .line 221
    move/from16 v17, v0

    .line 222
    .line 223
    move/from16 v0, p7

    .line 224
    .line 225
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(I)Z

    .line 226
    .line 227
    .line 228
    move-result v18

    .line 229
    if-eqz v18, :cond_17

    .line 230
    .line 231
    const/high16 v18, 0x800000

    .line 232
    .line 233
    goto :goto_e

    .line 234
    :cond_17
    const/high16 v18, 0x400000

    .line 235
    .line 236
    :goto_e
    or-int v2, v2, v18

    .line 237
    .line 238
    :goto_f
    const/high16 v18, 0x6000000

    .line 239
    .line 240
    and-int v18, v11, v18

    .line 241
    .line 242
    if-nez v18, :cond_1a

    .line 243
    .line 244
    and-int/lit16 v0, v12, 0x100

    .line 245
    .line 246
    if-nez v0, :cond_18

    .line 247
    .line 248
    move-object/from16 v0, p8

    .line 249
    .line 250
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    move-result v18

    .line 254
    if-eqz v18, :cond_19

    .line 255
    .line 256
    const/high16 v18, 0x4000000

    .line 257
    .line 258
    goto :goto_10

    .line 259
    :cond_18
    move-object/from16 v0, p8

    .line 260
    .line 261
    :cond_19
    const/high16 v18, 0x2000000

    .line 262
    .line 263
    :goto_10
    or-int v2, v2, v18

    .line 264
    .line 265
    goto :goto_11

    .line 266
    :cond_1a
    move-object/from16 v0, p8

    .line 267
    .line 268
    :goto_11
    and-int/lit16 v0, v12, 0x200

    .line 269
    .line 270
    const/high16 v18, 0x30000000

    .line 271
    .line 272
    if-eqz v0, :cond_1c

    .line 273
    .line 274
    or-int v2, v2, v18

    .line 275
    .line 276
    :cond_1b
    move/from16 v18, v0

    .line 277
    .line 278
    move-object/from16 v0, p9

    .line 279
    .line 280
    goto :goto_13

    .line 281
    :cond_1c
    and-int v18, v11, v18

    .line 282
    .line 283
    if-nez v18, :cond_1b

    .line 284
    .line 285
    move/from16 v18, v0

    .line 286
    .line 287
    move-object/from16 v0, p9

    .line 288
    .line 289
    invoke-interface {v1, v0}, Landroidx/compose/runtime/Composer;->changed(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    move-result v19

    .line 293
    if-eqz v19, :cond_1d

    .line 294
    .line 295
    const/high16 v19, 0x20000000

    .line 296
    .line 297
    goto :goto_12

    .line 298
    :cond_1d
    const/high16 v19, 0x10000000

    .line 299
    .line 300
    :goto_12
    or-int v2, v2, v19

    .line 301
    .line 302
    :goto_13
    const v19, 0x12492493

    .line 303
    .line 304
    .line 305
    and-int v0, v2, v19

    .line 306
    .line 307
    move/from16 p10, v2

    .line 308
    .line 309
    const v2, 0x12492492

    .line 310
    .line 311
    .line 312
    if-ne v0, v2, :cond_1f

    .line 313
    .line 314
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getSkipping()Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-nez v0, :cond_1e

    .line 319
    .line 320
    goto :goto_14

    .line 321
    :cond_1e
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 322
    .line 323
    .line 324
    move/from16 v8, p7

    .line 325
    .line 326
    move-object/from16 v10, p9

    .line 327
    .line 328
    move-object/from16 v31, v1

    .line 329
    .line 330
    move-object v4, v5

    .line 331
    move v5, v7

    .line 332
    move-object v6, v9

    .line 333
    move-object v7, v15

    .line 334
    move-object/from16 v9, p8

    .line 335
    .line 336
    goto/16 :goto_20

    .line 337
    .line 338
    :cond_1f
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->startDefaults()V

    .line 339
    .line 340
    .line 341
    and-int/lit8 v0, v11, 0x1

    .line 342
    .line 343
    const v19, -0xe000001

    .line 344
    .line 345
    .line 346
    const/4 v2, 0x6

    .line 347
    if-eqz v0, :cond_22

    .line 348
    .line 349
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->getDefaultsInvalid()Z

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    if-eqz v0, :cond_20

    .line 354
    .line 355
    goto :goto_16

    .line 356
    :cond_20
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->skipToGroupEnd()V

    .line 357
    .line 358
    .line 359
    and-int/lit16 v0, v12, 0x100

    .line 360
    .line 361
    if-eqz v0, :cond_21

    .line 362
    .line 363
    and-int v0, p10, v19

    .line 364
    .line 365
    move/from16 v4, p7

    .line 366
    .line 367
    move-object/from16 v24, p8

    .line 368
    .line 369
    move v8, v0

    .line 370
    move-object/from16 v25, v5

    .line 371
    .line 372
    move/from16 v26, v7

    .line 373
    .line 374
    move-object/from16 v27, v9

    .line 375
    .line 376
    move-object/from16 v28, v15

    .line 377
    .line 378
    move-object/from16 v0, p9

    .line 379
    .line 380
    goto :goto_1a

    .line 381
    :cond_21
    move/from16 v4, p7

    .line 382
    .line 383
    move-object/from16 v24, p8

    .line 384
    .line 385
    move-object/from16 v0, p9

    .line 386
    .line 387
    move/from16 v8, p10

    .line 388
    .line 389
    move-object/from16 v25, v5

    .line 390
    .line 391
    :goto_15
    move/from16 v26, v7

    .line 392
    .line 393
    move-object/from16 v27, v9

    .line 394
    .line 395
    move-object/from16 v28, v15

    .line 396
    .line 397
    goto :goto_1a

    .line 398
    :cond_22
    :goto_16
    if-eqz v4, :cond_23

    .line 399
    .line 400
    sget-object v0, Landroidx/compose/ui/Modifier;->Companion:Landroidx/compose/ui/Modifier$Companion;

    .line 401
    .line 402
    move-object v5, v0

    .line 403
    :cond_23
    if-eqz v6, :cond_24

    .line 404
    .line 405
    const/4 v0, 0x1

    .line 406
    move v7, v0

    .line 407
    :cond_24
    const/4 v0, 0x0

    .line 408
    if-eqz v8, :cond_25

    .line 409
    .line 410
    move-object v9, v0

    .line 411
    :cond_25
    if-eqz v10, :cond_26

    .line 412
    .line 413
    move-object v15, v0

    .line 414
    :cond_26
    if-eqz v17, :cond_27

    .line 415
    .line 416
    sget-object v4, Landroidx/compose/material3/NavigationItemIconPosition;->Companion:Landroidx/compose/material3/NavigationItemIconPosition$Companion;

    .line 417
    .line 418
    invoke-virtual {v4}, Landroidx/compose/material3/NavigationItemIconPosition$Companion;->getTop--xw1Ddg()I

    .line 419
    .line 420
    .line 421
    move-result v4

    .line 422
    goto :goto_17

    .line 423
    :cond_27
    move/from16 v4, p7

    .line 424
    .line 425
    :goto_17
    and-int/lit16 v6, v12, 0x100

    .line 426
    .line 427
    if-eqz v6, :cond_28

    .line 428
    .line 429
    sget-object v6, Landroidx/compose/material3/ExpressiveNavigationBarItemDefaults;->INSTANCE:Landroidx/compose/material3/ExpressiveNavigationBarItemDefaults;

    .line 430
    .line 431
    invoke-virtual {v6, v1, v2}, Landroidx/compose/material3/ExpressiveNavigationBarItemDefaults;->colors(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/NavigationItemColors;

    .line 432
    .line 433
    .line 434
    move-result-object v6

    .line 435
    and-int v8, p10, v19

    .line 436
    .line 437
    goto :goto_18

    .line 438
    :cond_28
    move-object/from16 v6, p8

    .line 439
    .line 440
    move/from16 v8, p10

    .line 441
    .line 442
    :goto_18
    if-eqz v18, :cond_29

    .line 443
    .line 444
    :goto_19
    move-object/from16 v25, v5

    .line 445
    .line 446
    move-object/from16 v24, v6

    .line 447
    .line 448
    goto :goto_15

    .line 449
    :cond_29
    move-object/from16 v0, p9

    .line 450
    .line 451
    goto :goto_19

    .line 452
    :goto_1a
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endDefaults()V

    .line 453
    .line 454
    .line 455
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 456
    .line 457
    .line 458
    move-result v5

    .line 459
    if-eqz v5, :cond_2a

    .line 460
    .line 461
    const/4 v5, -0x1

    .line 462
    const-string v6, "androidx.compose.material3.ExpressiveNavigationBarItem (ExpressiveNavigationBar.kt:197)"

    .line 463
    .line 464
    const v7, 0x4a88bb72    # 4480441.0f

    .line 465
    .line 466
    .line 467
    invoke-static {v7, v8, v5, v6}, Landroidx/compose/runtime/ComposerKt;->traceEventStart(IIILjava/lang/String;)V

    .line 468
    .line 469
    .line 470
    :cond_2a
    const v5, -0x3acd5a1d

    .line 471
    .line 472
    .line 473
    invoke-interface {v1, v5}, Landroidx/compose/runtime/Composer;->startReplaceGroup(I)V

    .line 474
    .line 475
    .line 476
    if-nez v0, :cond_2c

    .line 477
    .line 478
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->rememberedValue()Ljava/lang/Object;

    .line 479
    .line 480
    .line 481
    move-result-object v5

    .line 482
    sget-object v6, Landroidx/compose/runtime/Composer;->Companion:Landroidx/compose/runtime/Composer$Companion;

    .line 483
    .line 484
    invoke-virtual {v6}, Landroidx/compose/runtime/Composer$Companion;->getEmpty()Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v6

    .line 488
    if-ne v5, v6, :cond_2b

    .line 489
    .line 490
    invoke-static {}, Landroidx/compose/foundation/interaction/InteractionSourceKt;->MutableInteractionSource()Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 491
    .line 492
    .line 493
    move-result-object v5

    .line 494
    invoke-interface {v1, v5}, Landroidx/compose/runtime/Composer;->updateRememberedValue(Ljava/lang/Object;)V

    .line 495
    .line 496
    .line 497
    :cond_2b
    check-cast v5, Landroidx/compose/foundation/interaction/MutableInteractionSource;

    .line 498
    .line 499
    move-object/from16 v30, v5

    .line 500
    .line 501
    goto :goto_1b

    .line 502
    :cond_2c
    move-object/from16 v30, v0

    .line 503
    .line 504
    :goto_1b
    invoke-interface {v1}, Landroidx/compose/runtime/Composer;->endReplaceGroup()V

    .line 505
    .line 506
    .line 507
    sget-object v5, Landroidx/compose/material3/NavigationItemIconPosition;->Companion:Landroidx/compose/material3/NavigationItemIconPosition$Companion;

    .line 508
    .line 509
    invoke-virtual {v5}, Landroidx/compose/material3/NavigationItemIconPosition$Companion;->getTop--xw1Ddg()I

    .line 510
    .line 511
    .line 512
    move-result v5

    .line 513
    invoke-static {v4, v5}, Landroidx/compose/material3/NavigationItemIconPosition;->equals-impl0(II)Z

    .line 514
    .line 515
    .line 516
    move-result v5

    .line 517
    if-eqz v5, :cond_2d

    .line 518
    .line 519
    sget v6, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorHorizontalPadding:F

    .line 520
    .line 521
    :goto_1c
    move/from16 v19, v6

    .line 522
    .line 523
    goto :goto_1d

    .line 524
    :cond_2d
    sget v6, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconIndicatorHorizontalPadding:F

    .line 525
    .line 526
    goto :goto_1c

    .line 527
    :goto_1d
    if-eqz v5, :cond_2e

    .line 528
    .line 529
    sget v5, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorVerticalPadding:F

    .line 530
    .line 531
    :goto_1e
    move/from16 v20, v5

    .line 532
    .line 533
    goto :goto_1f

    .line 534
    :cond_2e
    sget v5, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconIndicatorVerticalPadding:F

    .line 535
    .line 536
    goto :goto_1e

    .line 537
    :goto_1f
    sget-object v5, Landroidx/compose/material3/ExpressiveNavigationBarKt;->LabelTextFont:Landroidx/compose/material3/tokens/TypographyKeyTokens;

    .line 538
    .line 539
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/TypographyKt;->getValue(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;

    .line 540
    .line 541
    .line 542
    move-result-object v16

    .line 543
    sget-object v5, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveIndicatorShape:Landroidx/compose/material3/tokens/ShapeKeyTokens;

    .line 544
    .line 545
    invoke-static {v5, v1, v2}, Landroidx/compose/material3/ShapesKt;->getValue(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;

    .line 546
    .line 547
    .line 548
    move-result-object v17

    .line 549
    sget v18, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconItemActiveIndicatorWidth:F

    .line 550
    .line 551
    sget v21, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorToLabelPadding:F

    .line 552
    .line 553
    sget v22, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconToLabelPadding:F

    .line 554
    .line 555
    sget v23, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconItemVerticalPadding:F

    .line 556
    .line 557
    and-int/lit8 v5, v8, 0xe

    .line 558
    .line 559
    const/high16 v6, 0x36030000

    .line 560
    .line 561
    or-int/2addr v5, v6

    .line 562
    and-int/lit8 v6, v8, 0x70

    .line 563
    .line 564
    or-int/2addr v5, v6

    .line 565
    and-int/lit16 v6, v8, 0x380

    .line 566
    .line 567
    or-int v32, v5, v6

    .line 568
    .line 569
    shr-int/lit8 v5, v8, 0x15

    .line 570
    .line 571
    and-int/lit8 v5, v5, 0x70

    .line 572
    .line 573
    or-int/2addr v2, v5

    .line 574
    shr-int/lit8 v5, v8, 0x3

    .line 575
    .line 576
    and-int/lit16 v6, v5, 0x380

    .line 577
    .line 578
    or-int/2addr v2, v6

    .line 579
    and-int/lit16 v6, v5, 0x1c00

    .line 580
    .line 581
    or-int/2addr v2, v6

    .line 582
    const v6, 0xe000

    .line 583
    .line 584
    .line 585
    and-int/2addr v6, v5

    .line 586
    or-int/2addr v2, v6

    .line 587
    const/high16 v6, 0x70000

    .line 588
    .line 589
    and-int/2addr v6, v5

    .line 590
    or-int/2addr v2, v6

    .line 591
    const/high16 v6, 0x380000

    .line 592
    .line 593
    and-int/2addr v5, v6

    .line 594
    or-int v33, v2, v5

    .line 595
    .line 596
    move-object/from16 v31, v1

    .line 597
    .line 598
    move-object v15, v3

    .line 599
    move/from16 v29, v4

    .line 600
    .line 601
    invoke-static/range {v13 .. v33}, Landroidx/compose/material3/NavigationItemKt;->NavigationItem-SHbi2eg(ZLs9/a;Ls9/e;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/graphics/Shape;FFFFFFLandroidx/compose/material3/NavigationItemColors;Landroidx/compose/ui/Modifier;ZLs9/e;Ls9/e;ILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;II)V

    .line 602
    .line 603
    .line 604
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->isTraceInProgress()Z

    .line 605
    .line 606
    .line 607
    move-result v1

    .line 608
    if-eqz v1, :cond_2f

    .line 609
    .line 610
    invoke-static {}, Landroidx/compose/runtime/ComposerKt;->traceEventEnd()V

    .line 611
    .line 612
    .line 613
    :cond_2f
    move-object v10, v0

    .line 614
    move-object/from16 v9, v24

    .line 615
    .line 616
    move-object/from16 v4, v25

    .line 617
    .line 618
    move/from16 v5, v26

    .line 619
    .line 620
    move-object/from16 v6, v27

    .line 621
    .line 622
    move-object/from16 v7, v28

    .line 623
    .line 624
    move/from16 v8, v29

    .line 625
    .line 626
    :goto_20
    invoke-interface/range {v31 .. v31}, Landroidx/compose/runtime/Composer;->endRestartGroup()Landroidx/compose/runtime/ScopeUpdateScope;

    .line 627
    .line 628
    .line 629
    move-result-object v13

    .line 630
    if-eqz v13, :cond_30

    .line 631
    .line 632
    new-instance v0, Landroidx/compose/material3/ExpressiveNavigationBarKt$ExpressiveNavigationBarItem$1;

    .line 633
    .line 634
    move/from16 v1, p0

    .line 635
    .line 636
    move-object/from16 v2, p1

    .line 637
    .line 638
    move-object/from16 v3, p2

    .line 639
    .line 640
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/ExpressiveNavigationBarKt$ExpressiveNavigationBarItem$1;-><init>(ZLs9/a;Ls9/e;Landroidx/compose/ui/Modifier;ZLs9/e;Ls9/e;ILandroidx/compose/material3/NavigationItemColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;II)V

    .line 641
    .line 642
    .line 643
    invoke-interface {v13, v0}, Landroidx/compose/runtime/ScopeUpdateScope;->updateScope(Ls9/e;)V

    .line 644
    .line 645
    .line 646
    :cond_30
    return-void
.end method

.method public static final synthetic access$calculateCenteredContentHorizontalPadding(II)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/ExpressiveNavigationBarKt;->calculateCenteredContentHorizontalPadding(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic access$getActiveIconColor$p()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveIconColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getActiveIndicatorColor$p()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveIndicatorColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getActiveLabelTextColor$p()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->ActiveLabelTextColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getInactiveIconColor$p()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->InactiveIconColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getInactiveLabelTextColor$p()Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;
    .locals 1

    .line 1
    sget-object v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->InactiveLabelTextColor:Landroidx/compose/material3/tokens/ColorSchemeKeyTokens;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getNavigationBarHeight$p()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->NavigationBarHeight:F

    .line 2
    .line 3
    return v0
.end method

.method private static final calculateCenteredContentHorizontalPadding(II)I
    .locals 2

    .line 1
    const/4 v0, 0x6

    .line 2
    if-le p0, v0, :cond_0

    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0

    .line 6
    :cond_0
    add-int/lit8 p0, p0, 0x3

    .line 7
    .line 8
    mul-int/lit8 p0, p0, 0xa

    .line 9
    .line 10
    const/16 v0, 0x64

    .line 11
    .line 12
    rsub-int/lit8 p0, p0, 0x64

    .line 13
    .line 14
    int-to-float p0, p0

    .line 15
    const/high16 v1, 0x40000000    # 2.0f

    .line 16
    .line 17
    div-float/2addr p0, v1

    .line 18
    int-to-float v0, v0

    .line 19
    div-float/2addr p0, v0

    .line 20
    int-to-float p1, p1

    .line 21
    mul-float/2addr p0, p1

    .line 22
    invoke-static {p0}, Lu9/c;->b(F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static final getStartIconIndicatorHorizontalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconIndicatorHorizontalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getStartIconIndicatorVerticalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconIndicatorVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getStartIconToLabelPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->StartIconToLabelPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getTopIconIndicatorHorizontalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorHorizontalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getTopIconIndicatorToLabelPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorToLabelPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getTopIconIndicatorVerticalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconIndicatorVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method

.method public static final getTopIconItemVerticalPadding()F
    .locals 1

    .line 1
    sget v0, Landroidx/compose/material3/ExpressiveNavigationBarKt;->TopIconItemVerticalPadding:F

    .line 2
    .line 3
    return v0
.end method
