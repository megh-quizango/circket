.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public j:Lc4/a;

.field public k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

.field public l:Ld0/c;

.field public m:Lretrofit2/Call;

.field public n:La4/g;

.field public o:La4/g;

.field public p:La4/g;

.field public q:Ljava/lang/String;

.field public r:Ljava/util/ArrayList;

.field public s:Ljava/util/ArrayList;

.field public t:Ljava/util/ArrayList;

.field public u:Ljava/util/ArrayList;

.field public v:Ljava/util/ArrayList;

.field public w:Landroid/widget/ImageView;

.field public x:J

.field public y:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->r:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->s:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->t:Ljava/util/ArrayList;

    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->x:J

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 1

    .line 1
    new-instance v0, Lb4/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lb4/e;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;)V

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
    .locals 13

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_activity_cric_start:I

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
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->app_bar_start:I

    .line 17
    .line 18
    invoke-static {p1, v0}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-string v4, "Missing required view with ID: "

    .line 23
    .line 24
    if-eqz v3, :cond_a

    .line 25
    .line 26
    move-object v0, v3

    .line 27
    check-cast v0, Landroidx/coordinatorlayout/widget/CoordinatorLayout;

    .line 28
    .line 29
    sget v5, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->contain_cric_start:I

    .line 30
    .line 31
    invoke-static {v3, v5}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    if-eqz v6, :cond_9

    .line 36
    .line 37
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->img_loading_spinner:I

    .line 38
    .line 39
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    move-object v9, v5

    .line 44
    check-cast v9, Landroid/widget/ImageView;

    .line 45
    .line 46
    if-eqz v9, :cond_8

    .line 47
    .line 48
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 49
    .line 50
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    check-cast v5, Landroid/widget/ImageView;

    .line 55
    .line 56
    if-eqz v5, :cond_8

    .line 57
    .line 58
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivBack:I

    .line 59
    .line 60
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, Landroid/widget/ImageView;

    .line 65
    .line 66
    if-eqz v5, :cond_8

    .line 67
    .line 68
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 69
    .line 70
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 75
    .line 76
    if-eqz v5, :cond_8

    .line 77
    .line 78
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->small_native:I

    .line 79
    .line 80
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    check-cast v5, Landroid/widget/LinearLayout;

    .line 85
    .line 86
    if-eqz v5, :cond_8

    .line 87
    .line 88
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tabs_home:I

    .line 89
    .line 90
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    move-object v10, v5

    .line 95
    check-cast v10, Lcom/google/android/material/tabs/TabLayout;

    .line 96
    .line 97
    if-eqz v10, :cond_8

    .line 98
    .line 99
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->titlename:I

    .line 100
    .line 101
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    check-cast v5, Landroid/widget/TextView;

    .line 106
    .line 107
    if-eqz v5, :cond_8

    .line 108
    .line 109
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->toolbar:I

    .line 110
    .line 111
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 116
    .line 117
    if-eqz v5, :cond_8

    .line 118
    .line 119
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->viewPager:I

    .line 120
    .line 121
    invoke-static {v6, v3}, Landroidx/viewbinding/ViewBindings;->findChildViewById(Landroid/view/View;I)Landroid/view/View;

    .line 122
    .line 123
    .line 124
    move-result-object v5

    .line 125
    move-object v11, v5

    .line 126
    check-cast v11, Landroidx/viewpager/widget/ViewPager;

    .line 127
    .line 128
    if-eqz v11, :cond_8

    .line 129
    .line 130
    new-instance v7, Lq4/a;

    .line 131
    .line 132
    move-object v8, v6

    .line 133
    check-cast v8, Landroid/widget/RelativeLayout;

    .line 134
    .line 135
    const/4 v12, 0x1

    .line 136
    invoke-direct/range {v7 .. v12}, Lq4/a;-><init>(Landroid/widget/RelativeLayout;Landroid/widget/ImageView;Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager/widget/ViewPager;I)V

    .line 137
    .line 138
    .line 139
    new-instance v3, Ld0/c;

    .line 140
    .line 141
    const/16 v4, 0x12

    .line 142
    .line 143
    invoke-direct {v3, v4, v0, v7}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 147
    .line 148
    new-instance v0, Ld0/c;

    .line 149
    .line 150
    const/16 v4, 0x11

    .line 151
    .line 152
    invoke-direct {v0, v4, p1, v3}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 156
    .line 157
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(Landroid/view/View;)V

    .line 158
    .line 159
    .line 160
    new-instance p1, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 163
    .line 164
    .line 165
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 166
    .line 167
    new-instance p1, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->v:Ljava/util/ArrayList;

    .line 173
    .line 174
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 175
    .line 176
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    check-cast p1, Landroid/widget/ImageView;

    .line 181
    .line 182
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->w:Landroid/widget/ImageView;

    .line 183
    .line 184
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 185
    .line 186
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 191
    .line 192
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->y:Landroid/widget/RelativeLayout;

    .line 193
    .line 194
    sget-object p1, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 195
    .line 196
    invoke-static {p1, v2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result p1

    .line 204
    const/4 v0, 0x4

    .line 205
    const/4 v3, 0x1

    .line 206
    if-ne p1, v3, :cond_3

    .line 207
    .line 208
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 209
    .line 210
    if-eqz p1, :cond_3

    .line 211
    .line 212
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    if-nez p1, :cond_3

    .line 217
    .line 218
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->y:Landroid/widget/RelativeLayout;

    .line 219
    .line 220
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 221
    .line 222
    .line 223
    :cond_0
    :goto_0
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 224
    .line 225
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 226
    .line 227
    .line 228
    move-result p1

    .line 229
    if-ge p1, v0, :cond_2

    .line 230
    .line 231
    sget-object p1, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 232
    .line 233
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    move v5, v2

    .line 238
    :cond_1
    if-ge v5, v4, :cond_0

    .line 239
    .line 240
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v6

    .line 244
    add-int/lit8 v5, v5, 0x1

    .line 245
    .line 246
    check-cast v6, Lcom/personal/sdk/AnimationViewModel;

    .line 247
    .line 248
    iget-object v7, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 249
    .line 250
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 251
    .line 252
    .line 253
    iget-object v6, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 254
    .line 255
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 256
    .line 257
    .line 258
    move-result v6

    .line 259
    if-lt v6, v0, :cond_1

    .line 260
    .line 261
    goto :goto_0

    .line 262
    :cond_2
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 263
    .line 264
    invoke-static {p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 265
    .line 266
    .line 267
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->v:Ljava/util/ArrayList;

    .line 268
    .line 269
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 270
    .line 271
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 272
    .line 273
    .line 274
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-static {p1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->u:Ljava/util/ArrayList;

    .line 283
    .line 284
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    check-cast v0, Lcom/personal/sdk/AnimationViewModel;

    .line 289
    .line 290
    invoke-virtual {v0}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v0

    .line 294
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->w:Landroid/widget/ImageView;

    .line 299
    .line 300
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 301
    .line 302
    .line 303
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->w:Landroid/widget/ImageView;

    .line 304
    .line 305
    new-instance v0, Lb4/b;

    .line 306
    .line 307
    const/4 v4, 0x0

    .line 308
    invoke-direct {v0, p0, v4, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 312
    .line 313
    .line 314
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->v:Ljava/util/ArrayList;

    .line 315
    .line 316
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    goto :goto_1

    .line 320
    :cond_3
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->y:Landroid/widget/RelativeLayout;

    .line 321
    .line 322
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 323
    .line 324
    .line 325
    :goto_1
    invoke-static {}, Li4/a;->a()Lretrofit2/Retrofit;

    .line 326
    .line 327
    .line 328
    move-result-object p1

    .line 329
    const-class v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 330
    .line 331
    invoke-virtual {p1, v0}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object p1

    .line 335
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 336
    .line 337
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 338
    .line 339
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 340
    .line 341
    .line 342
    move-result-object p1

    .line 343
    const-string v0, "type"

    .line 344
    .line 345
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->q:Ljava/lang/String;

    .line 350
    .line 351
    new-instance p1, Lc4/a;

    .line 352
    .line 353
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-direct {p1, v0}, Lc4/a;-><init>(Landroidx/fragment/app/FragmentManager;)V

    .line 358
    .line 359
    .line 360
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->j:Lc4/a;

    .line 361
    .line 362
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentRecentMatch;

    .line 363
    .line 364
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentRecentMatch;-><init>()V

    .line 365
    .line 366
    .line 367
    const-string v4, "Recent"

    .line 368
    .line 369
    invoke-virtual {p1, v0, v4}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->j:Lc4/a;

    .line 373
    .line 374
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentLiveMatch;

    .line 375
    .line 376
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentLiveMatch;-><init>()V

    .line 377
    .line 378
    .line 379
    const-string v5, "Live"

    .line 380
    .line 381
    invoke-virtual {p1, v0, v5}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->j:Lc4/a;

    .line 385
    .line 386
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;

    .line 387
    .line 388
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/home/FragmentUpcomingMatch;-><init>()V

    .line 389
    .line 390
    .line 391
    const-string v6, "Upcoming"

    .line 392
    .line 393
    invoke-virtual {p1, v0, v6}, Lc4/a;->a(Landroidx/fragment/app/Fragment;Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 397
    .line 398
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 399
    .line 400
    check-cast p1, Ld0/c;

    .line 401
    .line 402
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 403
    .line 404
    check-cast p1, Lq4/a;

    .line 405
    .line 406
    iget-object v0, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 407
    .line 408
    iget-object v7, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->j:Lc4/a;

    .line 409
    .line 410
    invoke-virtual {v0, v7}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 411
    .line 412
    .line 413
    const/4 v7, 0x3

    .line 414
    invoke-virtual {v0, v7}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 415
    .line 416
    .line 417
    iget-object p1, p1, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 418
    .line 419
    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->setupWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 420
    .line 421
    .line 422
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$font;->google_sans_medium:I

    .line 423
    .line 424
    invoke-static {p0, p1}, Landroidx/core/content/res/ResourcesCompat;->getFont(Landroid/content/Context;I)Landroid/graphics/Typeface;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    filled-new-array {v4, v5, v6}, [Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v4

    .line 432
    move v5, v2

    .line 433
    :goto_2
    if-ge v5, v7, :cond_4

    .line 434
    .line 435
    sget v6, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ipl_col_typeface:I

    .line 436
    .line 437
    invoke-static {p0, v6, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 438
    .line 439
    .line 440
    move-result-object v6

    .line 441
    check-cast v6, Landroid/widget/TextView;

    .line 442
    .line 443
    aget-object v8, v4, v5

    .line 444
    .line 445
    invoke-virtual {v6, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v6, p1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 449
    .line 450
    .line 451
    iget-object v8, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 452
    .line 453
    iget-object v8, v8, Ld0/c;->l:Ljava/lang/Object;

    .line 454
    .line 455
    check-cast v8, Ld0/c;

    .line 456
    .line 457
    iget-object v8, v8, Ld0/c;->l:Ljava/lang/Object;

    .line 458
    .line 459
    check-cast v8, Lq4/a;

    .line 460
    .line 461
    iget-object v8, v8, Lq4/a;->m:Lcom/google/android/material/tabs/TabLayout;

    .line 462
    .line 463
    invoke-virtual {v8, v5}, Lcom/google/android/material/tabs/TabLayout;->h(I)Lcom/google/android/material/tabs/TabLayout$a;

    .line 464
    .line 465
    .line 466
    move-result-object v8

    .line 467
    iput-object v6, v8, Lcom/google/android/material/tabs/TabLayout$a;->e:Landroid/view/View;

    .line 468
    .line 469
    invoke-virtual {v8}, Lcom/google/android/material/tabs/TabLayout$a;->a()V

    .line 470
    .line 471
    .line 472
    add-int/lit8 v5, v5, 0x1

    .line 473
    .line 474
    goto :goto_2

    .line 475
    :cond_4
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->r()V

    .line 476
    .line 477
    .line 478
    new-instance p1, Lb4/d;

    .line 479
    .line 480
    invoke-direct {p1, p0}, Lb4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;)V

    .line 481
    .line 482
    .line 483
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    .line 484
    .line 485
    .line 486
    const-string p1, "score"

    .line 487
    .line 488
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->q:Ljava/lang/String;

    .line 489
    .line 490
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    move-result p1

    .line 494
    if-eqz p1, :cond_5

    .line 495
    .line 496
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 497
    .line 498
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 499
    .line 500
    check-cast p1, Ld0/c;

    .line 501
    .line 502
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 503
    .line 504
    check-cast p1, Lq4/a;

    .line 505
    .line 506
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 507
    .line 508
    invoke-virtual {p1, v2}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 509
    .line 510
    .line 511
    goto :goto_3

    .line 512
    :cond_5
    const-string p1, "live"

    .line 513
    .line 514
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->q:Ljava/lang/String;

    .line 515
    .line 516
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result p1

    .line 520
    if-eqz p1, :cond_6

    .line 521
    .line 522
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 523
    .line 524
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 525
    .line 526
    check-cast p1, Ld0/c;

    .line 527
    .line 528
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 529
    .line 530
    check-cast p1, Lq4/a;

    .line 531
    .line 532
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 533
    .line 534
    invoke-virtual {p1, v3}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 535
    .line 536
    .line 537
    goto :goto_3

    .line 538
    :cond_6
    const-string p1, "upcoming"

    .line 539
    .line 540
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->q:Ljava/lang/String;

    .line 541
    .line 542
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 543
    .line 544
    .line 545
    move-result p1

    .line 546
    if-eqz p1, :cond_7

    .line 547
    .line 548
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 549
    .line 550
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 551
    .line 552
    check-cast p1, Ld0/c;

    .line 553
    .line 554
    iget-object p1, p1, Ld0/c;->l:Ljava/lang/Object;

    .line 555
    .line 556
    check-cast p1, Lq4/a;

    .line 557
    .line 558
    iget-object p1, p1, Lq4/a;->n:Landroidx/viewpager/widget/ViewPager;

    .line 559
    .line 560
    const/4 v0, 0x2

    .line 561
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 562
    .line 563
    .line 564
    :cond_7
    :goto_3
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->r()V

    .line 565
    .line 566
    .line 567
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivBack:I

    .line 568
    .line 569
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 570
    .line 571
    .line 572
    move-result-object p1

    .line 573
    new-instance v0, Lb4/a;

    .line 574
    .line 575
    const/4 v1, 0x0

    .line 576
    invoke-direct {v0, p0, v1}, Lb4/a;-><init>(Ljava/lang/Object;I)V

    .line 577
    .line 578
    .line 579
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 580
    .line 581
    .line 582
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 583
    .line 584
    .line 585
    move-result-object v2

    .line 586
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 587
    .line 588
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 589
    .line 590
    .line 591
    move-result-object p1

    .line 592
    move-object v4, p1

    .line 593
    check-cast v4, Lcom/facebook/ads/NativeAdLayout;

    .line 594
    .line 595
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 596
    .line 597
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 598
    .line 599
    .line 600
    move-result-object p1

    .line 601
    move-object v5, p1

    .line 602
    check-cast v5, Landroid/widget/ImageView;

    .line 603
    .line 604
    const/4 v6, 0x0

    .line 605
    sget v7, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 606
    .line 607
    move-object v3, p0

    .line 608
    invoke-virtual/range {v2 .. v7}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 609
    .line 610
    .line 611
    return-void

    .line 612
    :cond_8
    invoke-virtual {v6}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 613
    .line 614
    .line 615
    move-result-object p1

    .line 616
    invoke-virtual {p1, v3}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 617
    .line 618
    .line 619
    move-result-object p1

    .line 620
    new-instance v0, Ljava/lang/NullPointerException;

    .line 621
    .line 622
    invoke-virtual {v4, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object p1

    .line 626
    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 627
    .line 628
    .line 629
    throw v0

    .line 630
    :cond_9
    invoke-virtual {v3}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 631
    .line 632
    .line 633
    move-result-object p1

    .line 634
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 635
    .line 636
    .line 637
    move-result-object p1

    .line 638
    new-instance v0, Ljava/lang/NullPointerException;

    .line 639
    .line 640
    invoke-virtual {v4, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object p1

    .line 644
    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 645
    .line 646
    .line 647
    throw v0

    .line 648
    :cond_a
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 649
    .line 650
    .line 651
    move-result-object p1

    .line 652
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 653
    .line 654
    .line 655
    move-result-object p1

    .line 656
    new-instance v0, Ljava/lang/NullPointerException;

    .line 657
    .line 658
    invoke-virtual {v4, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object p1

    .line 662
    invoke-direct {v0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 663
    .line 664
    .line 665
    throw v0
.end method

.method public final onCreateOptionsMenu(Landroid/view/Menu;)Z
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getMenuInflater()Landroid/view/MenuInflater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$menu;->cric_start:I

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    return p1
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->m:Lretrofit2/Call;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Lretrofit2/Call;->cancel()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->action_refresh:I

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->r()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    return p1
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
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 2
    .line 3
    iget-object v0, v0, Ld0/c;->l:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Ld0/c;

    .line 6
    .line 7
    iget-object v0, v0, Ld0/c;->l:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lq4/a;

    .line 10
    .line 11
    iget-object v0, v0, Lq4/a;->l:Landroid/widget/ImageView;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->loading_spinner:I

    .line 26
    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sget-object v1, Ll0/p;->a:Ll0/o;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/bumptech/glide/m;

    .line 42
    .line 43
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->l:Ld0/c;

    .line 44
    .line 45
    iget-object v1, v1, Ld0/c;->l:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v1, Ld0/c;

    .line 48
    .line 49
    iget-object v1, v1, Ld0/c;->l:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, Lq4/a;

    .line 52
    .line 53
    iget-object v1, v1, Lq4/a;->l:Landroid/widget/ImageView;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;

    .line 59
    .line 60
    const-string v1, "30"

    .line 61
    .line 62
    invoke-interface {v0, v1, v1, v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ApiClient/ApiInterface;->getFixturesList(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lretrofit2/Call;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->m:Lretrofit2/Call;

    .line 67
    .line 68
    new-instance v1, Lb4/e;

    .line 69
    .line 70
    invoke-direct {v1, p0}, Lb4/e;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v0, v1}, Lretrofit2/Call;->enqueue(Lretrofit2/Callback;)V

    .line 74
    .line 75
    .line 76
    return-void
.end method
