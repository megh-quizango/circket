.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic m:I


# instance fields
.field public j:Ll0/h;

.field public k:Landroid/app/ProgressDialog;

.field public l:Landroid/widget/LinearLayout;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->dark_background:I

    .line 9
    .line 10
    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getSupportActionBar()Landroidx/appcompat/app/ActionBar;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getSupportActionBar()Landroidx/appcompat/app/ActionBar;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, Landroidx/appcompat/app/ActionBar;->hide()V

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const/4 v0, 0x0

    .line 35
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_activity_match_summary_tab2:I

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    invoke-virtual {p1, v1, v0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_iv_flag1:I

    .line 43
    .line 44
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Landroid/widget/ImageView;

    .line 49
    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_iv_flag2:I

    .line 53
    .line 54
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Landroid/widget/ImageView;

    .line 59
    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_result_tv:I

    .line 63
    .line 64
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 69
    .line 70
    if-eqz v1, :cond_1

    .line 71
    .line 72
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_Series_name_tv:I

    .line 73
    .line 74
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 79
    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_name:I

    .line 83
    .line 84
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 89
    .line 90
    if-eqz v1, :cond_1

    .line 91
    .line 92
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_ovs:I

    .line 93
    .line 94
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 99
    .line 100
    if-eqz v1, :cond_1

    .line 101
    .line 102
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_score:I

    .line 103
    .line 104
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 109
    .line 110
    if-eqz v1, :cond_1

    .line 111
    .line 112
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T1_score_00:I

    .line 113
    .line 114
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 119
    .line 120
    if-eqz v1, :cond_1

    .line 121
    .line 122
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_name:I

    .line 123
    .line 124
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 129
    .line 130
    if-eqz v1, :cond_1

    .line 131
    .line 132
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_ovs:I

    .line 133
    .line 134
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 139
    .line 140
    if-eqz v1, :cond_1

    .line 141
    .line 142
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_score:I

    .line 143
    .line 144
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 149
    .line 150
    if-eqz v1, :cond_1

    .line 151
    .line 152
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_T2_score_00:I

    .line 153
    .line 154
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 159
    .line 160
    if-eqz v1, :cond_1

    .line 161
    .line 162
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_type:I

    .line 163
    .line 164
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 169
    .line 170
    if-eqz v1, :cond_1

    .line 171
    .line 172
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->MT_won_tv:I

    .line 173
    .line 174
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    check-cast v1, Landroidx/appcompat/widget/AppCompatTextView;

    .line 179
    .line 180
    if-eqz v1, :cond_1

    .line 181
    .line 182
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->appbar:I

    .line 183
    .line 184
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    check-cast v1, Lcom/google/android/material/appbar/AppBarLayout;

    .line 189
    .line 190
    if-eqz v1, :cond_1

    .line 191
    .line 192
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->banner:I

    .line 193
    .line 194
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    check-cast v1, Landroid/widget/LinearLayout;

    .line 199
    .line 200
    if-eqz v1, :cond_1

    .line 201
    .line 202
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->collapsing_toolbar:I

    .line 203
    .line 204
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    check-cast v1, Lcom/google/android/material/appbar/CollapsingToolbarLayout;

    .line 209
    .line 210
    if-eqz v1, :cond_1

    .line 211
    .line 212
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_btn_back:I

    .line 213
    .line 214
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v1, Landroid/widget/LinearLayout;

    .line 219
    .line 220
    if-eqz v1, :cond_1

    .line 221
    .line 222
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_btn_refresh:I

    .line 223
    .line 224
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 225
    .line 226
    .line 227
    move-result-object v1

    .line 228
    check-cast v1, Landroid/widget/LinearLayout;

    .line 229
    .line 230
    if-eqz v1, :cond_1

    .line 231
    .line 232
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_current_mt:I

    .line 233
    .line 234
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    check-cast v1, Landroid/widget/LinearLayout;

    .line 239
    .line 240
    if-eqz v1, :cond_1

    .line 241
    .line 242
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_top:I

    .line 243
    .line 244
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    check-cast v1, Landroid/widget/LinearLayout;

    .line 249
    .line 250
    if-eqz v1, :cond_1

    .line 251
    .line 252
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->main_content:I

    .line 253
    .line 254
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 255
    .line 256
    .line 257
    move-result-object v1

    .line 258
    check-cast v1, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 259
    .line 260
    if-eqz v1, :cond_1

    .line 261
    .line 262
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tabs:I

    .line 263
    .line 264
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    check-cast v1, Lcom/google/android/material/tabs/TabLayout;

    .line 269
    .line 270
    if-eqz v1, :cond_1

    .line 271
    .line 272
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->textView_match_header:I

    .line 273
    .line 274
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 275
    .line 276
    .line 277
    move-result-object v3

    .line 278
    check-cast v3, Landroidx/appcompat/widget/AppCompatTextView;

    .line 279
    .line 280
    if-eqz v3, :cond_1

    .line 281
    .line 282
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->toolbar:I

    .line 283
    .line 284
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    check-cast v3, Landroidx/appcompat/widget/Toolbar;

    .line 289
    .line 290
    if-eqz v3, :cond_1

    .line 291
    .line 292
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->vpager:I

    .line 293
    .line 294
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    check-cast v3, Landroidx/viewpager/widget/ViewPager;

    .line 299
    .line 300
    if-eqz v3, :cond_1

    .line 301
    .line 302
    new-instance v0, Ll0/h;

    .line 303
    .line 304
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 305
    .line 306
    const/16 v4, 0x9

    .line 307
    .line 308
    invoke-direct {v0, p1, v1, v3, v4}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 309
    .line 310
    .line 311
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->j:Ll0/h;

    .line 312
    .line 313
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(Landroid/view/View;)V

    .line 314
    .line 315
    .line 316
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_btn_refresh:I

    .line 317
    .line 318
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 319
    .line 320
    .line 321
    move-result-object p1

    .line 322
    check-cast p1, Landroid/widget/LinearLayout;

    .line 323
    .line 324
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->l:Landroid/widget/LinearLayout;

    .line 325
    .line 326
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->j:Ll0/h;

    .line 327
    .line 328
    iget-object v0, p1, Ll0/h;->m:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v0, Landroidx/viewpager/widget/ViewPager;

    .line 331
    .line 332
    iget-object p1, p1, Ll0/h;->l:Ljava/lang/Object;

    .line 333
    .line 334
    check-cast p1, Lcom/google/android/material/tabs/TabLayout;

    .line 335
    .line 336
    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 337
    .line 338
    .line 339
    new-instance p1, Landroid/app/ProgressDialog;

    .line 340
    .line 341
    invoke-direct {p1, p0}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    .line 342
    .line 343
    .line 344
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->k:Landroid/app/ProgressDialog;

    .line 345
    .line 346
    const-string v0, "Loading..."

    .line 347
    .line 348
    invoke-virtual {p1, v0}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    .line 349
    .line 350
    .line 351
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->k:Landroid/app/ProgressDialog;

    .line 352
    .line 353
    invoke-virtual {p1, v2}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 354
    .line 355
    .line 356
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ly_btn_back:I

    .line 357
    .line 358
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 359
    .line 360
    .line 361
    move-result-object p1

    .line 362
    new-instance v0, Lm4/f;

    .line 363
    .line 364
    const/4 v1, 0x0

    .line 365
    invoke-direct {v0, p0, v1}, Lm4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;I)V

    .line 366
    .line 367
    .line 368
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 369
    .line 370
    .line 371
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;->l:Landroid/widget/LinearLayout;

    .line 372
    .line 373
    new-instance v0, Lm4/f;

    .line 374
    .line 375
    const/4 v1, 0x1

    .line 376
    invoke-direct {v0, p0, v1}, Lm4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/MatchSummaryTabActivity;I)V

    .line 377
    .line 378
    .line 379
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 380
    .line 381
    .line 382
    return-void

    .line 383
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object p1

    .line 391
    new-instance v0, Ljava/lang/NullPointerException;

    .line 392
    .line 393
    const-string v1, "Missing required view with ID: "

    .line 394
    .line 395
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 396
    .line 397
    .line 398
    move-result-object p1

    .line 399
    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    throw v0
.end method
