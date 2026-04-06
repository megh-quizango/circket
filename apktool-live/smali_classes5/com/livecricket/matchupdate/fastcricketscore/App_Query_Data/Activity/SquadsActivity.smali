.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic v:I


# instance fields
.field public j:Ljava/util/ArrayList;

.field public k:Ljava/util/ArrayList;

.field public l:Landroid/widget/ImageView;

.field public m:J

.field public n:Landroid/widget/RelativeLayout;

.field public o:I

.field public p:I

.field public q:Ljava/lang/String;

.field public r:Ljava/lang/String;

.field public s:Ljava/util/ArrayList;

.field public t:Lc4/a;

.field public u:Lq4/a;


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
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->m:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 2

    .line 1
    new-instance v0, La4/g;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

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
    .locals 10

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_activity_squads:I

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->banner:I

    .line 17
    .line 18
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroid/widget/LinearLayout;

    .line 23
    .line 24
    if-eqz v3, :cond_4

    .line 25
    .line 26
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_back:I

    .line 27
    .line 28
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    move-object v6, v3

    .line 33
    check-cast v6, Landroid/widget/ImageView;

    .line 34
    .line 35
    if-eqz v6, :cond_4

    .line 36
    .line 37
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 38
    .line 39
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/widget/ImageView;

    .line 44
    .line 45
    if-eqz v3, :cond_4

    .line 46
    .line 47
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 48
    .line 49
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 54
    .line 55
    if-eqz v3, :cond_4

    .line 56
    .line 57
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tabs_home:I

    .line 58
    .line 59
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    move-object v7, v3

    .line 64
    check-cast v7, Lcom/google/android/material/tabs/TabLayout;

    .line 65
    .line 66
    if-eqz v7, :cond_4

    .line 67
    .line 68
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->toolbar:I

    .line 69
    .line 70
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 75
    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->txt_title:I

    .line 79
    .line 80
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Landroid/widget/TextView;

    .line 85
    .line 86
    if-eqz v3, :cond_4

    .line 87
    .line 88
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->viewPager_summary:I

    .line 89
    .line 90
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    move-object v8, v3

    .line 95
    check-cast v8, Landroidx/viewpager/widget/ViewPager;

    .line 96
    .line 97
    if-eqz v8, :cond_4

    .line 98
    .line 99
    new-instance v4, Lq4/a;

    .line 100
    .line 101
    move-object v5, p1

    .line 102
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 103
    .line 104
    const/4 v9, 0x0

    .line 105
    invoke-direct/range {v4 .. v9}, Lq4/a;-><init>(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager/widget/ViewPager;I)V

    .line 106
    .line 107
    .line 108
    iput-object v4, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 109
    .line 110
    invoke-virtual {p0, v5}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(Landroid/view/View;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string v0, "HomeName"

    .line 118
    .line 119
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->q:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    const-string v0, "AwayName"

    .line 130
    .line 131
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->r:Ljava/lang/String;

    .line 136
    .line 137
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    const-string v0, "HomeId"

    .line 142
    .line 143
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 144
    .line 145
    .line 146
    move-result p1

    .line 147
    iput p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->o:I

    .line 148
    .line 149
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    const-string v0, "AwayId"

    .line 154
    .line 155
    invoke-virtual {p1, v0, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    iput p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->p:I

    .line 160
    .line 161
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    const-string v0, "PlayerList"

    .line 166
    .line 167
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    check-cast p1, Ljava/util/ArrayList;

    .line 172
    .line 173
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->s:Ljava/util/ArrayList;

    .line 174
    .line 175
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 180
    .line 181
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    move-object v5, p1

    .line 186
    check-cast v5, Lcom/facebook/ads/NativeAdLayout;

    .line 187
    .line 188
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 189
    .line 190
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    move-object v6, p1

    .line 195
    check-cast v6, Landroid/widget/ImageView;

    .line 196
    .line 197
    const/4 v7, 0x0

    .line 198
    sget v8, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 199
    .line 200
    move-object v4, p0

    .line 201
    invoke-virtual/range {v3 .. v8}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 202
    .line 203
    .line 204
    new-instance p1, Lc4/a;

    .line 205
    .line 206
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-direct {p1, v0}, Lc4/a;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 211
    .line 212
    .line 213
    iput-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->t:Lc4/a;

    .line 214
    .line 215
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/squads/FragmentHomeSquad;

    .line 216
    .line 217
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/squads/FragmentHomeSquad;-><init>()V

    .line 218
    .line 219
    .line 220
    new-instance v3, Landroid/os/Bundle;

    .line 221
    .line 222
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 223
    .line 224
    .line 225
    const-string v5, "homeId"

    .line 226
    .line 227
    iget v6, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->o:I

    .line 228
    .line 229
    invoke-virtual {v3, v5, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 230
    .line 231
    .line 232
    iget-object v5, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->s:Ljava/util/ArrayList;

    .line 233
    .line 234
    const-string v6, "playerList"

    .line 235
    .line 236
    invoke-virtual {v3, v6, v5}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 240
    .line 241
    .line 242
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->q:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {p1, v0, v3}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->t:Lc4/a;

    .line 248
    .line 249
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/squads/FragmentAwaySquad;

    .line 250
    .line 251
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/squads/FragmentAwaySquad;-><init>()V

    .line 252
    .line 253
    .line 254
    new-instance v3, Landroid/os/Bundle;

    .line 255
    .line 256
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 257
    .line 258
    .line 259
    const-string v5, "awayId"

    .line 260
    .line 261
    iget v7, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->p:I

    .line 262
    .line 263
    invoke-virtual {v3, v5, v7}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 264
    .line 265
    .line 266
    iget-object v5, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->s:Ljava/util/ArrayList;

    .line 267
    .line 268
    invoke-virtual {v3, v6, v5}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v0, v3}, Landroidx/fragment/app/Fragment;->setArguments(Landroid/os/Bundle;)V

    .line 272
    .line 273
    .line 274
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->r:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {p1, v0, v3}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 280
    .line 281
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 282
    .line 283
    const/4 v0, 0x2

    .line 284
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 285
    .line 286
    .line 287
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 288
    .line 289
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 290
    .line 291
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->t:Lc4/a;

    .line 292
    .line 293
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 294
    .line 295
    .line 296
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 297
    .line 298
    iget-object v0, p1, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 299
    .line 300
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 301
    .line 302
    invoke-virtual {v0, p1}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 303
    .line 304
    .line 305
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 306
    .line 307
    iget-object p1, p1, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 308
    .line 309
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 310
    .line 311
    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->white:I

    .line 316
    .line 317
    invoke-static {p0, v3}, Landroidx/core/content/ContextCompat;->getColor(Landroid/content/Context;I)I

    .line 318
    .line 319
    .line 320
    move-result v3

    .line 321
    invoke-static {v0, v3}, Lcom/google/android/material/tabs/TabLayout;->f(II)Landroid/content/res/ColorStateList;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->setTabTextColors(Landroid/content/res/ColorStateList;)V

    .line 326
    .line 327
    .line 328
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 329
    .line 330
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 331
    .line 332
    new-instance v0, Lb4/k;

    .line 333
    .line 334
    invoke-direct {v0, p0}, Lb4/k;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    .line 338
    .line 339
    .line 340
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 341
    .line 342
    iget-object p1, p1, Lq4/a;->l:Landroid/widget/ImageView;

    .line 343
    .line 344
    new-instance v0, Lb4/j;

    .line 345
    .line 346
    const/4 v3, 0x0

    .line 347
    invoke-direct {v0, p0, v3}, Lb4/j;-><init>(Ljava/lang/Object;I)V

    .line 348
    .line 349
    .line 350
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 351
    .line 352
    .line 353
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$font;->google_sans_medium:I

    .line 354
    .line 355
    invoke-static {p0, p1}, Landroidx/core/content/res/ResourcesCompat;->getFont(Landroid/content/Context;I)Landroid/graphics/Typeface;

    .line 356
    .line 357
    .line 358
    move-result-object p1

    .line 359
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 360
    .line 361
    .line 362
    move-result-object v0

    .line 363
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_col_typeface:I

    .line 364
    .line 365
    invoke-virtual {v0, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    check-cast v0, Landroid/widget/TextView;

    .line 370
    .line 371
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->q:Ljava/lang/String;

    .line 372
    .line 373
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 377
    .line 378
    .line 379
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 380
    .line 381
    iget-object v3, v3, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 382
    .line 383
    invoke-virtual {v3, v2}, Lcom/google/android/material/tabs/TabLayout;->h(I)Lcom/google/android/material/tabs/TabLayout$a;

    .line 384
    .line 385
    .line 386
    move-result-object v3

    .line 387
    iput-object v0, v3, Lcom/google/android/material/tabs/TabLayout$a;->e:Landroid/view/View;

    .line 388
    .line 389
    invoke-virtual {v3}, Lcom/google/android/material/tabs/TabLayout$a;->a()V

    .line 390
    .line 391
    .line 392
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_col_typeface:I

    .line 397
    .line 398
    invoke-virtual {v0, v3, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    check-cast v0, Landroid/widget/TextView;

    .line 403
    .line 404
    iget-object v1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->r:Ljava/lang/String;

    .line 405
    .line 406
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 410
    .line 411
    .line 412
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->u:Lq4/a;

    .line 413
    .line 414
    iget-object p1, p1, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 415
    .line 416
    const/4 v1, 0x1

    .line 417
    invoke-virtual {p1, v1}, Lcom/google/android/material/tabs/TabLayout;->h(I)Lcom/google/android/material/tabs/TabLayout$a;

    .line 418
    .line 419
    .line 420
    move-result-object p1

    .line 421
    iput-object v0, p1, Lcom/google/android/material/tabs/TabLayout$a;->e:Landroid/view/View;

    .line 422
    .line 423
    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$a;->a()V

    .line 424
    .line 425
    .line 426
    new-instance p1, Ljava/util/ArrayList;

    .line 427
    .line 428
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 429
    .line 430
    .line 431
    iput-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 432
    .line 433
    new-instance p1, Ljava/util/ArrayList;

    .line 434
    .line 435
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 436
    .line 437
    .line 438
    iput-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->k:Ljava/util/ArrayList;

    .line 439
    .line 440
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 441
    .line 442
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 443
    .line 444
    .line 445
    move-result-object p1

    .line 446
    check-cast p1, Landroid/widget/ImageView;

    .line 447
    .line 448
    iput-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->l:Landroid/widget/ImageView;

    .line 449
    .line 450
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 451
    .line 452
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 453
    .line 454
    .line 455
    move-result-object p1

    .line 456
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 457
    .line 458
    iput-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->n:Landroid/widget/RelativeLayout;

    .line 459
    .line 460
    sget-object p1, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 461
    .line 462
    invoke-static {p1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 463
    .line 464
    .line 465
    move-result-object p1

    .line 466
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 467
    .line 468
    .line 469
    move-result p1

    .line 470
    const/4 v0, 0x4

    .line 471
    if-ne p1, v1, :cond_3

    .line 472
    .line 473
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 474
    .line 475
    if-eqz p1, :cond_3

    .line 476
    .line 477
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 478
    .line 479
    .line 480
    move-result p1

    .line 481
    if-nez p1, :cond_3

    .line 482
    .line 483
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->n:Landroid/widget/RelativeLayout;

    .line 484
    .line 485
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 486
    .line 487
    .line 488
    :cond_0
    :goto_0
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 489
    .line 490
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 491
    .line 492
    .line 493
    move-result p1

    .line 494
    if-ge p1, v0, :cond_2

    .line 495
    .line 496
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 497
    .line 498
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 499
    .line 500
    .line 501
    move-result v1

    .line 502
    move v3, v2

    .line 503
    :cond_1
    if-ge v3, v1, :cond_0

    .line 504
    .line 505
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 506
    .line 507
    .line 508
    move-result-object v5

    .line 509
    add-int/lit8 v3, v3, 0x1

    .line 510
    .line 511
    check-cast v5, Lcom/personal/sdk/AnimationViewModel;

    .line 512
    .line 513
    iget-object v6, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 514
    .line 515
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    iget-object v5, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 519
    .line 520
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 521
    .line 522
    .line 523
    move-result v5

    .line 524
    if-lt v5, v0, :cond_1

    .line 525
    .line 526
    goto :goto_0

    .line 527
    :cond_2
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 528
    .line 529
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 530
    .line 531
    .line 532
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->k:Ljava/util/ArrayList;

    .line 533
    .line 534
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 535
    .line 536
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 537
    .line 538
    .line 539
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 540
    .line 541
    .line 542
    move-result-object p1

    .line 543
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 544
    .line 545
    .line 546
    move-result-object p1

    .line 547
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->j:Ljava/util/ArrayList;

    .line 548
    .line 549
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 550
    .line 551
    .line 552
    move-result-object v0

    .line 553
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 554
    .line 555
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 560
    .line 561
    .line 562
    move-result-object p1

    .line 563
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->l:Landroid/widget/ImageView;

    .line 564
    .line 565
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 566
    .line 567
    .line 568
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->l:Landroid/widget/ImageView;

    .line 569
    .line 570
    new-instance v0, Lb4/b;

    .line 571
    .line 572
    const/4 v1, 0x1

    .line 573
    invoke-direct {v0, p0, v1, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 574
    .line 575
    .line 576
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 577
    .line 578
    .line 579
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->k:Ljava/util/ArrayList;

    .line 580
    .line 581
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    return-void

    .line 585
    :cond_3
    iget-object p1, v4, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/SquadsActivity;->n:Landroid/widget/RelativeLayout;

    .line 586
    .line 587
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 588
    .line 589
    .line 590
    return-void

    .line 591
    :cond_4
    move-object v4, p0

    .line 592
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 593
    .line 594
    .line 595
    move-result-object p1

    .line 596
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 597
    .line 598
    .line 599
    move-result-object p1

    .line 600
    new-instance v0, Ljava/lang/NullPointerException;

    .line 601
    .line 602
    const-string v1, "Missing required view with ID: "

    .line 603
    .line 604
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 605
    .line 606
    .line 607
    move-result-object p1

    .line 608
    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 609
    .line 610
    .line 611
    throw v0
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
