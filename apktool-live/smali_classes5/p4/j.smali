.class public Lp4/j;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static a:Z = false

.field public static b:Z = false

.field public static c:Z = false


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Landroid/app/Activity;Lp4/i;Z)V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const-string v0, "android.permission.POST_NOTIFICATIONS"

    .line 8
    .line 9
    filled-new-array {v0}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Lcom/nabinbhandari/android/permissions/a$a;

    .line 14
    .line 15
    invoke-direct {v1}, Lcom/nabinbhandari/android/permissions/a$a;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "Info"

    .line 19
    .line 20
    iput-object v2, v1, Lcom/nabinbhandari/android/permissions/a$a;->j:Ljava/lang/String;

    .line 21
    .line 22
    const-string v2, "Warning"

    .line 23
    .line 24
    iput-object v2, v1, Lcom/nabinbhandari/android/permissions/a$a;->k:Ljava/lang/String;

    .line 25
    .line 26
    new-instance v2, Lp4/f;

    .line 27
    .line 28
    invoke-direct {v2, p0, p1, p2}, Lp4/f;-><init>(Landroid/app/Activity;Lp4/i;Z)V

    .line 29
    .line 30
    .line 31
    const-string p1, "Please provide permission..."

    .line 32
    .line 33
    invoke-static {p0, v0, p1, v1, v2}, Lcom/nabinbhandari/android/permissions/a;->a(Landroid/app/Activity;[Ljava/lang/String;Ljava/lang/String;Lcom/nabinbhandari/android/permissions/a$a;Ls4/a;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-interface {p1}, Lp4/i;->d()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static b(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Landroid/app/Dialog;

    .line 4
    .line 5
    sget v2, Lcom/personal/sdk/R$style;->AD_CustomBottomSheetDialogTheme:I

    .line 6
    .line 7
    invoke-direct {v1, v0, v2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ad_rating_dialog:I

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-virtual {v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-nez v2, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/app/Dialog;->show()V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-virtual {v1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const/4 v3, -0x1

    .line 45
    const/4 v4, -0x2

    .line 46
    invoke-virtual {v2, v3, v4}, Landroid/view/Window;->setLayout(II)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    const/16 v4, 0x50

    .line 54
    .line 55
    iput v4, v3, Landroid/view/WindowManager$LayoutParams;->gravity:I

    .line 56
    .line 57
    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    .line 58
    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-direct {v3, v4}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2, v3}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 64
    .line 65
    .line 66
    new-instance v2, Lp4/g;

    .line 67
    .line 68
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 72
    .line 73
    .line 74
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivEmoji:I

    .line 75
    .line 76
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    move-object v4, v2

    .line 81
    check-cast v4, Landroid/widget/ImageView;

    .line 82
    .line 83
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivRating1:I

    .line 84
    .line 85
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    move-object v10, v2

    .line 90
    check-cast v10, Landroid/widget/ImageView;

    .line 91
    .line 92
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivRating2:I

    .line 93
    .line 94
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    move-object v11, v2

    .line 99
    check-cast v11, Landroid/widget/ImageView;

    .line 100
    .line 101
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivRating3:I

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    move-object v12, v2

    .line 108
    check-cast v12, Landroid/widget/ImageView;

    .line 109
    .line 110
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivRating4:I

    .line 111
    .line 112
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    move-object v13, v2

    .line 117
    check-cast v13, Landroid/widget/ImageView;

    .line 118
    .line 119
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivRating5:I

    .line 120
    .line 121
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    move-object v14, v2

    .line 126
    check-cast v14, Landroid/widget/ImageView;

    .line 127
    .line 128
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvTitle:I

    .line 129
    .line 130
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    move-object v9, v2

    .line 135
    check-cast v9, Landroid/widget/TextView;

    .line 136
    .line 137
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->card1:I

    .line 138
    .line 139
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    move-object v7, v2

    .line 144
    check-cast v7, Landroidx/cardview/widget/CardView;

    .line 145
    .line 146
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llRatingFeedBack:I

    .line 147
    .line 148
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    move-object v5, v2

    .line 153
    check-cast v5, Landroid/widget/LinearLayout;

    .line 154
    .line 155
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llRating1:I

    .line 156
    .line 157
    invoke-virtual {v1, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    check-cast v2, Landroid/widget/LinearLayout;

    .line 162
    .line 163
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llRating2:I

    .line 164
    .line 165
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    check-cast v3, Landroid/widget/LinearLayout;

    .line 170
    .line 171
    sget v6, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llRating3:I

    .line 172
    .line 173
    invoke-virtual {v1, v6}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 174
    .line 175
    .line 176
    move-result-object v6

    .line 177
    check-cast v6, Landroid/widget/LinearLayout;

    .line 178
    .line 179
    sget v8, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llRating4:I

    .line 180
    .line 181
    invoke-virtual {v1, v8}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    check-cast v8, Landroid/widget/LinearLayout;

    .line 186
    .line 187
    sget v15, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llRating5:I

    .line 188
    .line 189
    invoke-virtual {v1, v15}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 190
    .line 191
    .line 192
    move-result-object v15

    .line 193
    check-cast v15, Landroid/widget/LinearLayout;

    .line 194
    .line 195
    move-object/from16 v16, v3

    .line 196
    .line 197
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->etFeedBack:I

    .line 198
    .line 199
    invoke-virtual {v1, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    check-cast v3, Landroid/widget/EditText;

    .line 204
    .line 205
    move-object/from16 v17, v4

    .line 206
    .line 207
    sget v4, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btnSubmit:I

    .line 208
    .line 209
    invoke-virtual {v1, v4}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    check-cast v4, Landroid/widget/Button;

    .line 214
    .line 215
    move-object/from16 v18, v5

    .line 216
    .line 217
    sget v5, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->iv_rating_close:I

    .line 218
    .line 219
    invoke-virtual {v1, v5}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    move-object/from16 v19, v6

    .line 224
    .line 225
    new-instance v6, Lb4/a;

    .line 226
    .line 227
    move-object/from16 v20, v7

    .line 228
    .line 229
    const/4 v7, 0x6

    .line 230
    invoke-direct {v6, v1, v7}, Lb4/a;-><init>(Ljava/lang/Object;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 234
    .line 235
    .line 236
    new-instance v5, Lp4/h;

    .line 237
    .line 238
    invoke-direct {v5, v4, v3, v1, v0}, Lp4/h;-><init>(Landroid/widget/Button;Landroid/widget/EditText;Landroid/app/Dialog;Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 242
    .line 243
    .line 244
    move-object v6, v3

    .line 245
    new-instance v3, Lp4/e;

    .line 246
    .line 247
    move-object v0, v15

    .line 248
    const/4 v15, 0x1

    .line 249
    move-object/from16 v22, v0

    .line 250
    .line 251
    move-object/from16 v21, v8

    .line 252
    .line 253
    move-object v8, v9

    .line 254
    move-object/from16 v0, v16

    .line 255
    .line 256
    move-object/from16 v5, v18

    .line 257
    .line 258
    move-object/from16 v1, v19

    .line 259
    .line 260
    move-object/from16 v7, v20

    .line 261
    .line 262
    move-object v9, v4

    .line 263
    move-object/from16 v4, v17

    .line 264
    .line 265
    invoke-direct/range {v3 .. v15}, Lp4/e;-><init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 266
    .line 267
    .line 268
    move-object/from16 v23, v9

    .line 269
    .line 270
    move-object v9, v8

    .line 271
    move-object/from16 v8, v23

    .line 272
    .line 273
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 274
    .line 275
    .line 276
    new-instance v3, Lp4/e;

    .line 277
    .line 278
    const/4 v15, 0x2

    .line 279
    invoke-direct/range {v3 .. v15}, Lp4/e;-><init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/Button;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 283
    .line 284
    .line 285
    new-instance v3, Lp4/e;

    .line 286
    .line 287
    const/4 v15, 0x3

    .line 288
    invoke-direct/range {v3 .. v15}, Lp4/e;-><init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/Button;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 292
    .line 293
    .line 294
    new-instance v3, Lp4/e;

    .line 295
    .line 296
    const/4 v15, 0x4

    .line 297
    invoke-direct/range {v3 .. v15}, Lp4/e;-><init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/Button;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 298
    .line 299
    .line 300
    move-object v0, v8

    .line 301
    move-object/from16 v8, v21

    .line 302
    .line 303
    invoke-virtual {v8, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 304
    .line 305
    .line 306
    new-instance v3, Lp4/e;

    .line 307
    .line 308
    const/4 v15, 0x0

    .line 309
    move-object v8, v9

    .line 310
    move-object v9, v0

    .line 311
    invoke-direct/range {v3 .. v15}, Lp4/e;-><init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V

    .line 312
    .line 313
    .line 314
    move-object/from16 v0, v22

    .line 315
    .line 316
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 317
    .line 318
    .line 319
    return-void
.end method
