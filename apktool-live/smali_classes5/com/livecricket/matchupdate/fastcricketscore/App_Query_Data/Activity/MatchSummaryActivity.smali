.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "SetTextI18n"
    }
.end annotation


# static fields
.field public static p:Z = false


# instance fields
.field public j:Lq4/c;

.field public k:Lc4/a;

.field public l:Lb4/i;

.field public m:Lm4/c;

.field public n:La4/g;

.field public o:Lm4/a;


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
    .locals 2

    .line 1
    new-instance v0, Lb4/h;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, p0, v1}, Lb4/h;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;I)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 12

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_activity_summary:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_back:I

    .line 17
    .line 18
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    move-object v6, v3

    .line 23
    check-cast v6, Landroid/widget/LinearLayout;

    .line 24
    .line 25
    if-eqz v6, :cond_1

    .line 26
    .line 27
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_point_table:I

    .line 28
    .line 29
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    move-object v7, v3

    .line 34
    check-cast v7, Landroid/widget/LinearLayout;

    .line 35
    .line 36
    if-eqz v7, :cond_1

    .line 37
    .line 38
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_refresh:I

    .line 39
    .line 40
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    move-object v8, v3

    .line 45
    check-cast v8, Landroid/widget/LinearLayout;

    .line 46
    .line 47
    if-eqz v8, :cond_1

    .line 48
    .line 49
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->match_title:I

    .line 50
    .line 51
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    move-object v9, v3

    .line 56
    check-cast v9, Landroid/widget/TextView;

    .line 57
    .line 58
    if-eqz v9, :cond_1

    .line 59
    .line 60
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->small_native:I

    .line 61
    .line 62
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    check-cast v3, Landroid/widget/LinearLayout;

    .line 67
    .line 68
    if-eqz v3, :cond_1

    .line 69
    .line 70
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tabs_home:I

    .line 71
    .line 72
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v3

    .line 76
    move-object v10, v3

    .line 77
    check-cast v10, Lcom/google/android/material/tabs/TabLayout;

    .line 78
    .line 79
    if-eqz v10, :cond_1

    .line 80
    .line 81
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->viewPager_summary:I

    .line 82
    .line 83
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    move-object v11, v3

    .line 88
    check-cast v11, Landroidx/viewpager/widget/ViewPager;

    .line 89
    .line 90
    if-eqz v11, :cond_1

    .line 91
    .line 92
    new-instance v4, Lq4/c;

    .line 93
    .line 94
    move-object v5, p1

    .line 95
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 96
    .line 97
    invoke-direct/range {v4 .. v11}, Lq4/c;-><init>(Landroid/widget/RelativeLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/TextView;Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager/widget/ViewPager;)V

    .line 98
    .line 99
    .line 100
    iput-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 101
    .line 102
    invoke-virtual {p0, v5}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(Landroid/view/View;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string v0, "MatchId"

    .line 110
    .line 111
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    sput-object p1, Lj4/a;->b:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const-string v0, "CompetitionId"

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    sput-object p1, Lj4/a;->a:Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    const-string v0, "title"

    .line 134
    .line 135
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    sput-object p1, Lj4/a;->d:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    const-string v0, "series_name"

    .line 146
    .line 147
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    sput-object p1, Lj4/a;->c:Ljava/lang/String;

    .line 152
    .line 153
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    const-string v0, "isLiveMatch"

    .line 158
    .line 159
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    sput-boolean p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->p:Z

    .line 164
    .line 165
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 166
    .line 167
    iget-object p1, p1, Lq4/c;->o:Landroid/widget/TextView;

    .line 168
    .line 169
    sget-object v0, Lj4/a;->d:Ljava/lang/String;

    .line 170
    .line 171
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 179
    .line 180
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 181
    .line 182
    .line 183
    move-result-object p1

    .line 184
    move-object v5, p1

    .line 185
    check-cast v5, Lcom/facebook/ads/NativeAdLayout;

    .line 186
    .line 187
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 188
    .line 189
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    move-object v6, p1

    .line 194
    check-cast v6, Landroid/widget/ImageView;

    .line 195
    .line 196
    const/4 v7, 0x0

    .line 197
    sget v8, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 198
    .line 199
    move-object v4, p0

    .line 200
    invoke-virtual/range {v3 .. v8}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 201
    .line 202
    .line 203
    new-instance p1, Lc4/a;

    .line 204
    .line 205
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-direct {p1, v0}, Lc4/a;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 210
    .line 211
    .line 212
    iput-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->k:Lc4/a;

    .line 213
    .line 214
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 215
    .line 216
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;-><init>()V

    .line 217
    .line 218
    .line 219
    const-string v3, "Summary"

    .line 220
    .line 221
    invoke-virtual {p1, v0, v3}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->k:Lc4/a;

    .line 225
    .line 226
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;

    .line 227
    .line 228
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentScoreCard;-><init>()V

    .line 229
    .line 230
    .line 231
    const-string v5, "Scorecard"

    .line 232
    .line 233
    invoke-virtual {p1, v0, v5}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->k:Lc4/a;

    .line 237
    .line 238
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;

    .line 239
    .line 240
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentCommentary;-><init>()V

    .line 241
    .line 242
    .line 243
    const-string v6, "Commentary"

    .line 244
    .line 245
    invoke-virtual {p1, v0, v6}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 246
    .line 247
    .line 248
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 249
    .line 250
    iget-object p1, p1, Lq4/c;->q:Landroid/view/View;

    .line 251
    .line 252
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 253
    .line 254
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->k:Lc4/a;

    .line 255
    .line 256
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 257
    .line 258
    .line 259
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 260
    .line 261
    iget-object p1, p1, Lq4/c;->q:Landroid/view/View;

    .line 262
    .line 263
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 264
    .line 265
    const/4 v0, 0x3

    .line 266
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 267
    .line 268
    .line 269
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 270
    .line 271
    iget-object v7, p1, Lq4/c;->p:Landroid/view/View;

    .line 272
    .line 273
    check-cast v7, Lcom/google/android/material/tabs/TabLayout;

    .line 274
    .line 275
    iget-object p1, p1, Lq4/c;->q:Landroid/view/View;

    .line 276
    .line 277
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 278
    .line 279
    invoke-virtual {v7, p1}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 280
    .line 281
    .line 282
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$font;->google_sans_medium:I

    .line 283
    .line 284
    invoke-static {p0, p1}, Landroidx/core/content/res/ResourcesCompat;->getFont(Landroid/content/Context;I)Landroid/graphics/Typeface;

    .line 285
    .line 286
    .line 287
    move-result-object p1

    .line 288
    filled-new-array {v3, v5, v6}, [Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v3

    .line 292
    :goto_0
    if-ge v2, v0, :cond_0

    .line 293
    .line 294
    sget v5, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_col_typeface:I

    .line 295
    .line 296
    invoke-static {p0, v5, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    check-cast v5, Landroid/widget/TextView;

    .line 301
    .line 302
    aget-object v6, v3, v2

    .line 303
    .line 304
    invoke-virtual {v5, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 308
    .line 309
    .line 310
    iget-object v6, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 311
    .line 312
    iget-object v6, v6, Lq4/c;->p:Landroid/view/View;

    .line 313
    .line 314
    check-cast v6, Lcom/google/android/material/tabs/TabLayout;

    .line 315
    .line 316
    invoke-virtual {v6, v2}, Lcom/google/android/material/tabs/TabLayout;->h(I)Lcom/google/android/material/tabs/TabLayout$a;

    .line 317
    .line 318
    .line 319
    move-result-object v6

    .line 320
    iput-object v5, v6, Lcom/google/android/material/tabs/TabLayout$a;->e:Landroid/view/View;

    .line 321
    .line 322
    invoke-virtual {v6}, Lcom/google/android/material/tabs/TabLayout$a;->a()V

    .line 323
    .line 324
    .line 325
    add-int/lit8 v2, v2, 0x1

    .line 326
    .line 327
    goto :goto_0

    .line 328
    :cond_0
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 329
    .line 330
    iget-object p1, p1, Lq4/c;->q:Landroid/view/View;

    .line 331
    .line 332
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 333
    .line 334
    new-instance v0, Lb4/g;

    .line 335
    .line 336
    invoke-direct {v0, p0}, Lb4/g;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    .line 340
    .line 341
    .line 342
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 343
    .line 344
    iget-object p1, p1, Lq4/c;->k:Landroid/widget/LinearLayout;

    .line 345
    .line 346
    new-instance v0, Lb4/f;

    .line 347
    .line 348
    const/4 v1, 0x0

    .line 349
    invoke-direct {v0, p0, v1}, Lb4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;I)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 353
    .line 354
    .line 355
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 356
    .line 357
    iget-object p1, p1, Lq4/c;->m:Landroid/view/View;

    .line 358
    .line 359
    check-cast p1, Landroid/widget/LinearLayout;

    .line 360
    .line 361
    new-instance v0, Lb4/f;

    .line 362
    .line 363
    const/4 v1, 0x1

    .line 364
    invoke-direct {v0, p0, v1}, Lb4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;I)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 368
    .line 369
    .line 370
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->j:Lq4/c;

    .line 371
    .line 372
    iget-object p1, p1, Lq4/c;->n:Landroid/view/View;

    .line 373
    .line 374
    check-cast p1, Landroid/widget/LinearLayout;

    .line 375
    .line 376
    new-instance v0, Lb4/f;

    .line 377
    .line 378
    const/4 v1, 0x2

    .line 379
    invoke-direct {v0, p0, v1}, Lb4/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->r()V

    .line 386
    .line 387
    .line 388
    return-void

    .line 389
    :cond_1
    move-object v4, p0

    .line 390
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 391
    .line 392
    .line 393
    move-result-object p1

    .line 394
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object p1

    .line 398
    new-instance v0, Ljava/lang/NullPointerException;

    .line 399
    .line 400
    const-string v1, "Missing required view with ID: "

    .line 401
    .line 402
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object p1

    .line 406
    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 407
    .line 408
    .line 409
    throw v0
.end method

.method public final onPause()V
    .locals 7

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->l:Lb4/i;

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-wide v1, v0, Lj4/c;->d:J

    .line 9
    .line 10
    const-wide/16 v3, 0x0

    .line 11
    .line 12
    cmp-long v5, v1, v3

    .line 13
    .line 14
    if-lez v5, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    cmp-long v5, v1, v3

    .line 18
    .line 19
    if-lez v5, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-wide v1, v0, Lj4/c;->f:J

    .line 23
    .line 24
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 25
    .line 26
    .line 27
    move-result-wide v5

    .line 28
    sub-long/2addr v1, v5

    .line 29
    cmp-long v5, v1, v3

    .line 30
    .line 31
    if-gez v5, :cond_2

    .line 32
    .line 33
    move-wide v1, v3

    .line 34
    :cond_2
    :goto_0
    iput-wide v1, v0, Lj4/c;->d:J

    .line 35
    .line 36
    iget-object v0, v0, Lj4/c;->b:Lj4/b;

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 40
    .line 41
    .line 42
    :cond_3
    return-void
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
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->l:Lb4/i;

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v0}, Lj4/c;->b()V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method

.method public final r()V
    .locals 5

    .line 1
    sget-boolean v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->p:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->l:Lb4/i;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    iget-object v0, v0, Lj4/c;->b:Lj4/b;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->l:Lb4/i;

    .line 18
    .line 19
    :cond_1
    new-instance v0, Lb4/i;

    .line 20
    .line 21
    invoke-direct {v0, p0}, Lb4/i;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->l:Lb4/i;

    .line 25
    .line 26
    monitor-enter v0

    .line 27
    :try_start_0
    iget-wide v1, v0, Lj4/c;->c:J

    .line 28
    .line 29
    const-wide/16 v3, 0x0

    .line 30
    .line 31
    cmp-long v3, v1, v3

    .line 32
    .line 33
    if-gtz v3, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Lb4/i;->a()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    iput-wide v1, v0, Lj4/c;->d:J

    .line 42
    .line 43
    :goto_0
    iget-boolean v1, v0, Lj4/c;->e:Z

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0}, Lj4/c;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    :cond_3
    monitor-exit v0

    .line 51
    return-void

    .line 52
    :goto_1
    :try_start_1
    throw v1

    .line 53
    :catchall_1
    move-exception v1

    .line 54
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 55
    throw v1
.end method
