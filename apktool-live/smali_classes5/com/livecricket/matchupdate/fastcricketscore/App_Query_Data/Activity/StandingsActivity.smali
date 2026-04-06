.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic s:I


# instance fields
.field public j:Ljava/util/ArrayList;

.field public k:Ljava/util/ArrayList;

.field public l:Landroid/widget/ImageView;

.field public m:J

.field public n:Landroid/widget/RelativeLayout;

.field public o:Lh4/c;

.field public p:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

.field public q:Ljava/lang/String;

.field public r:Lq4/b;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->m:J

    .line 7
    .line 8
    const-string v0, ""

    .line 9
    .line 10
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->q:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 1

    .line 1
    new-instance v0, Lb4/n;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb4/n;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_activity_standings:I

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-virtual {v0, v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_try_again:I

    .line 19
    .line 20
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    move-object v7, v3

    .line 25
    check-cast v7, Landroidx/appcompat/widget/AppCompatButton;

    .line 26
    .line 27
    if-eqz v7, :cond_4

    .line 28
    .line 29
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->card_match_item:I

    .line 30
    .line 31
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroidx/cardview/widget/CardView;

    .line 36
    .line 37
    if-eqz v3, :cond_4

    .line 38
    .line 39
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_back:I

    .line 40
    .line 41
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    move-object v8, v3

    .line 46
    check-cast v8, Landroid/widget/ImageView;

    .line 47
    .line 48
    if-eqz v8, :cond_4

    .line 49
    .line 50
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_loading_spinner:I

    .line 51
    .line 52
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    move-object v9, v3

    .line 57
    check-cast v9, Landroidx/appcompat/widget/AppCompatImageView;

    .line 58
    .line 59
    if-eqz v9, :cond_4

    .line 60
    .line 61
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 62
    .line 63
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Landroid/widget/ImageView;

    .line 68
    .line 69
    if-eqz v3, :cond_4

    .line 70
    .line 71
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_action_bar:I

    .line 72
    .line 73
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 78
    .line 79
    if-eqz v3, :cond_4

    .line 80
    .line 81
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_no_internet:I

    .line 82
    .line 83
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    move-object v10, v3

    .line 88
    check-cast v10, Landroid/widget/LinearLayout;

    .line 89
    .line 90
    if-eqz v10, :cond_4

    .line 91
    .line 92
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_not_available:I

    .line 93
    .line 94
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    move-object v11, v3

    .line 99
    check-cast v11, Landroid/widget/LinearLayout;

    .line 100
    .line 101
    if-eqz v11, :cond_4

    .line 102
    .line 103
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->layout_point_table:I

    .line 104
    .line 105
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    move-object v12, v3

    .line 110
    check-cast v12, Landroid/widget/LinearLayout;

    .line 111
    .line 112
    if-eqz v12, :cond_4

    .line 113
    .line 114
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 115
    .line 116
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 121
    .line 122
    if-eqz v3, :cond_4

    .line 123
    .line 124
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->recyclerView_standings:I

    .line 125
    .line 126
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    move-object v13, v3

    .line 131
    check-cast v13, Landroidx/recyclerview/widget/RecyclerView;

    .line 132
    .line 133
    if-eqz v13, :cond_4

    .line 134
    .line 135
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->small_native:I

    .line 136
    .line 137
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Landroid/widget/LinearLayout;

    .line 142
    .line 143
    if-eqz v3, :cond_4

    .line 144
    .line 145
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_bounce_point:I

    .line 146
    .line 147
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    move-object v14, v3

    .line 152
    check-cast v14, Landroidx/appcompat/widget/AppCompatTextView;

    .line 153
    .line 154
    if-eqz v14, :cond_4

    .line 155
    .line 156
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_draw:I

    .line 157
    .line 158
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    move-object v15, v3

    .line 163
    check-cast v15, Landroidx/appcompat/widget/AppCompatTextView;

    .line 164
    .line 165
    if-eqz v15, :cond_4

    .line 166
    .line 167
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_lost:I

    .line 168
    .line 169
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    move-object/from16 v16, v3

    .line 174
    .line 175
    check-cast v16, Landroidx/appcompat/widget/AppCompatTextView;

    .line 176
    .line 177
    if-eqz v16, :cond_4

    .line 178
    .line 179
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_matches:I

    .line 180
    .line 181
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v3

    .line 185
    move-object/from16 v17, v3

    .line 186
    .line 187
    check-cast v17, Landroidx/appcompat/widget/AppCompatTextView;

    .line 188
    .line 189
    if-eqz v17, :cond_4

    .line 190
    .line 191
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_net_runrate:I

    .line 192
    .line 193
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 194
    .line 195
    .line 196
    move-result-object v3

    .line 197
    move-object/from16 v18, v3

    .line 198
    .line 199
    check-cast v18, Landroidx/appcompat/widget/AppCompatTextView;

    .line 200
    .line 201
    if-eqz v18, :cond_4

    .line 202
    .line 203
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_no_result:I

    .line 204
    .line 205
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v3

    .line 209
    move-object/from16 v19, v3

    .line 210
    .line 211
    check-cast v19, Landroidx/appcompat/widget/AppCompatTextView;

    .line 212
    .line 213
    if-eqz v19, :cond_4

    .line 214
    .line 215
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_team_nm:I

    .line 216
    .line 217
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v3

    .line 221
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 222
    .line 223
    if-eqz v3, :cond_4

    .line 224
    .line 225
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_team_point:I

    .line 226
    .line 227
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v3

    .line 231
    move-object/from16 v20, v3

    .line 232
    .line 233
    check-cast v20, Landroidx/appcompat/widget/AppCompatTextView;

    .line 234
    .line 235
    if-eqz v20, :cond_4

    .line 236
    .line 237
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_tied:I

    .line 238
    .line 239
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 240
    .line 241
    .line 242
    move-result-object v3

    .line 243
    move-object/from16 v21, v3

    .line 244
    .line 245
    check-cast v21, Landroidx/appcompat/widget/AppCompatTextView;

    .line 246
    .line 247
    if-eqz v21, :cond_4

    .line 248
    .line 249
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_won:I

    .line 250
    .line 251
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    move-object/from16 v22, v3

    .line 256
    .line 257
    check-cast v22, Landroidx/appcompat/widget/AppCompatTextView;

    .line 258
    .line 259
    if-eqz v22, :cond_4

    .line 260
    .line 261
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->txt_title:I

    .line 262
    .line 263
    invoke-static {v0, v2}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 264
    .line 265
    .line 266
    move-result-object v3

    .line 267
    move-object/from16 v23, v3

    .line 268
    .line 269
    check-cast v23, Landroid/widget/TextView;

    .line 270
    .line 271
    if-eqz v23, :cond_4

    .line 272
    .line 273
    new-instance v5, Lq4/b;

    .line 274
    .line 275
    move-object v6, v0

    .line 276
    check-cast v6, Landroid/widget/RelativeLayout;

    .line 277
    .line 278
    invoke-direct/range {v5 .. v23}, Lq4/b;-><init>(Landroid/widget/RelativeLayout;Landroidx/appcompat/widget/AppCompatButton;Landroid/widget/ImageView;Landroidx/appcompat/widget/AppCompatImageView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroidx/recyclerview/widget/RecyclerView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroidx/appcompat/widget/AppCompatTextView;Landroid/widget/TextView;)V

    .line 279
    .line 280
    .line 281
    iput-object v5, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 282
    .line 283
    invoke-virtual {v1, v6}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(Landroid/view/View;)V

    .line 284
    .line 285
    .line 286
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 287
    .line 288
    .line 289
    move-result-object v0

    .line 290
    const-class v2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 291
    .line 292
    invoke-virtual {v0, v2}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v0

    .line 296
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 297
    .line 298
    iput-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->p:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 299
    .line 300
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 301
    .line 302
    .line 303
    move-result-object v0

    .line 304
    const-string v2, "competitionId"

    .line 305
    .line 306
    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    iput-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->q:Ljava/lang/String;

    .line 311
    .line 312
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 313
    .line 314
    iget-object v0, v0, Lq4/b;->A:Landroid/widget/TextView;

    .line 315
    .line 316
    invoke-virtual {v1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    const-string v3, "series_name"

    .line 321
    .line 322
    invoke-virtual {v2, v3}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 327
    .line 328
    .line 329
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 330
    .line 331
    iget-object v0, v0, Lq4/b;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 332
    .line 333
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 334
    .line 335
    const/4 v3, 0x1

    .line 336
    invoke-direct {v2, v1, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    .line 340
    .line 341
    .line 342
    new-instance v2, Landroidx/recyclerview/widget/DefaultItemAnimator;

    .line 343
    .line 344
    invoke-direct {v2}, Landroidx/recyclerview/widget/DefaultItemAnimator;-><init>()V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {v0, v3}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 351
    .line 352
    .line 353
    new-instance v2, Lh4/c;

    .line 354
    .line 355
    invoke-direct {v2, v1}, Lh4/c;-><init>(Landroid/app/Activity;)V

    .line 356
    .line 357
    .line 358
    iput-object v2, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->o:Lh4/c;

    .line 359
    .line 360
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    .line 361
    .line 362
    .line 363
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 364
    .line 365
    iget-object v0, v0, Lq4/b;->l:Landroid/widget/ImageView;

    .line 366
    .line 367
    new-instance v2, Lb4/l;

    .line 368
    .line 369
    const/4 v5, 0x0

    .line 370
    invoke-direct {v2, v1, v5}, Lb4/l;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;I)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 374
    .line 375
    .line 376
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 377
    .line 378
    iget-object v0, v0, Lq4/b;->k:Landroidx/appcompat/widget/AppCompatButton;

    .line 379
    .line 380
    new-instance v2, Lb4/l;

    .line 381
    .line 382
    const/4 v5, 0x1

    .line 383
    invoke-direct {v2, v1, v5}, Lb4/l;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;I)V

    .line 384
    .line 385
    .line 386
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 387
    .line 388
    .line 389
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 390
    .line 391
    iget-object v0, v0, Lq4/b;->n:Landroid/widget/LinearLayout;

    .line 392
    .line 393
    const/16 v2, 0x8

    .line 394
    .line 395
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r()V

    .line 399
    .line 400
    .line 401
    new-instance v0, Ljava/util/ArrayList;

    .line 402
    .line 403
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 404
    .line 405
    .line 406
    iput-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 407
    .line 408
    new-instance v0, Ljava/util/ArrayList;

    .line 409
    .line 410
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 411
    .line 412
    .line 413
    iput-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->k:Ljava/util/ArrayList;

    .line 414
    .line 415
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 416
    .line 417
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    check-cast v0, Landroid/widget/ImageView;

    .line 422
    .line 423
    iput-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->l:Landroid/widget/ImageView;

    .line 424
    .line 425
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 426
    .line 427
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 432
    .line 433
    iput-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->n:Landroid/widget/RelativeLayout;

    .line 434
    .line 435
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 436
    .line 437
    invoke-static {v0, v4}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 442
    .line 443
    .line 444
    move-result v0

    .line 445
    const/4 v2, 0x4

    .line 446
    if-ne v0, v3, :cond_3

    .line 447
    .line 448
    sget-object v0, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 449
    .line 450
    if-eqz v0, :cond_3

    .line 451
    .line 452
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 453
    .line 454
    .line 455
    move-result v0

    .line 456
    if-nez v0, :cond_3

    .line 457
    .line 458
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->n:Landroid/widget/RelativeLayout;

    .line 459
    .line 460
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 461
    .line 462
    .line 463
    :cond_0
    :goto_0
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 464
    .line 465
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 466
    .line 467
    .line 468
    move-result v0

    .line 469
    if-ge v0, v2, :cond_2

    .line 470
    .line 471
    sget-object v0, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 472
    .line 473
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 474
    .line 475
    .line 476
    move-result v3

    .line 477
    move v5, v4

    .line 478
    :cond_1
    if-ge v5, v3, :cond_0

    .line 479
    .line 480
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v6

    .line 484
    add-int/lit8 v5, v5, 0x1

    .line 485
    .line 486
    check-cast v6, Lcom/personal/sdk/AnimationViewModel;

    .line 487
    .line 488
    iget-object v7, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 489
    .line 490
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    iget-object v6, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 494
    .line 495
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 496
    .line 497
    .line 498
    move-result v6

    .line 499
    if-lt v6, v2, :cond_1

    .line 500
    .line 501
    goto :goto_0

    .line 502
    :cond_2
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 503
    .line 504
    invoke-static {v0}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 505
    .line 506
    .line 507
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->k:Ljava/util/ArrayList;

    .line 508
    .line 509
    iget-object v2, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 510
    .line 511
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 512
    .line 513
    .line 514
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 515
    .line 516
    .line 517
    move-result-object v0

    .line 518
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    iget-object v2, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->j:Ljava/util/ArrayList;

    .line 523
    .line 524
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    check-cast v2, Lcom/personal/sdk/AnimationViewModel;

    .line 529
    .line 530
    invoke-virtual {v2}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v2

    .line 534
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    iget-object v2, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->l:Landroid/widget/ImageView;

    .line 539
    .line 540
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 541
    .line 542
    .line 543
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->l:Landroid/widget/ImageView;

    .line 544
    .line 545
    new-instance v2, Lb4/b;

    .line 546
    .line 547
    const/4 v3, 0x2

    .line 548
    invoke-direct {v2, v1, v3, v1}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 552
    .line 553
    .line 554
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->k:Ljava/util/ArrayList;

    .line 555
    .line 556
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 557
    .line 558
    .line 559
    goto :goto_1

    .line 560
    :cond_3
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->n:Landroid/widget/RelativeLayout;

    .line 561
    .line 562
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 563
    .line 564
    .line 565
    :goto_1
    invoke-static {v1}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 566
    .line 567
    .line 568
    move-result-object v0

    .line 569
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 570
    .line 571
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 572
    .line 573
    .line 574
    move-result-object v2

    .line 575
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 576
    .line 577
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 578
    .line 579
    invoke-virtual {v1, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 580
    .line 581
    .line 582
    move-result-object v3

    .line 583
    check-cast v3, Landroid/widget/ImageView;

    .line 584
    .line 585
    const/4 v4, 0x0

    .line 586
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 587
    .line 588
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 589
    .line 590
    .line 591
    return-void

    .line 592
    :cond_4
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    new-instance v1, Ljava/lang/NullPointerException;

    .line 601
    .line 602
    const-string v2, "Missing required view with ID: "

    .line 603
    .line 604
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object v0

    .line 608
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 609
    .line 610
    .line 611
    throw v1
.end method

.method public final onResume()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    move-object v2, v1

    .line 15
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 16
    .line 17
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    move-object v3, v1

    .line 24
    check-cast v3, Landroid/widget/ImageView;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 28
    .line 29
    move-object v1, p0

    .line 30
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final r()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 2
    .line 3
    iget-object v0, v0, Lq4/b;->m:Landroidx/appcompat/widget/AppCompatImageView;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->loading_spinner:I

    .line 18
    .line 19
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sget-object v1, Ll0/p;->a:Ll0/o;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lcom/bumptech/glide/m;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 36
    .line 37
    iget-object v1, v1, Lq4/b;->m:Landroidx/appcompat/widget/AppCompatImageView;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->p:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 43
    .line 44
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->q:Ljava/lang/String;

    .line 45
    .line 46
    invoke-interface {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getStandings(Ljava/lang/String;)Lretrofit2/Call;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lb4/n;

    .line 51
    .line 52
    invoke-direct {v1, p0}, Lb4/n;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;)V

    .line 53
    .line 54
    .line 55
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method
