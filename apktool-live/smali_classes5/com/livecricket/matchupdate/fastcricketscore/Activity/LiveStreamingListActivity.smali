.class public Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;
.super Landroid/app/Activity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic e0:I


# instance fields
.field public A:Landroid/widget/TextView;

.field public B:Landroid/widget/TextView;

.field public C:Landroid/widget/TextView;

.field public D:Landroid/widget/TextView;

.field public E:Landroid/widget/TextView;

.field public F:Landroid/widget/TextView;

.field public G:Landroid/widget/TextView;

.field public H:Landroid/widget/TextView;

.field public I:Landroid/widget/TextView;

.field public J:J

.field public K:Landroid/widget/ImageView;

.field public L:Landroid/widget/ImageView;

.field public M:Landroid/widget/ImageView;

.field public N:Landroid/widget/ImageView;

.field public O:Landroid/widget/ImageView;

.field public P:Landroid/widget/ProgressBar;

.field public Q:Landroid/widget/LinearLayout;

.field public R:Ljava/lang/String;

.field public S:Ljava/lang/String;

.field public T:Landroid/widget/LinearLayout;

.field public U:Landroid/widget/TextView;

.field public V:Ljava/util/ArrayList;

.field public W:Landroid/widget/RelativeLayout;

.field public X:Landroidx/media3/ui/PlayerView;

.field public Y:Landroidx/media3/exoplayer/ExoPlayer;

.field public Z:Ljava/util/ArrayList;

.field public a0:Ljava/util/ArrayList;

.field public b0:Landroid/widget/ImageView;

.field public c0:J

.field public d0:Landroid/widget/RelativeLayout;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:Z

.field public o:Landroid/webkit/WebView;

.field public p:Landroid/widget/ProgressBar;

.field public q:Landroid/widget/VideoView;

.field public r:Landroid/widget/LinearLayout;

.field public s:Landroid/widget/RelativeLayout;

.field public t:Landroid/widget/ImageView;

.field public u:Landroid/widget/ImageView;

.field public v:Landroid/widget/LinearLayout;

.field public w:Landroid/widget/LinearLayout;

.field public x:Landroid/widget/TextView;

.field public y:Landroid/widget/TextView;

.field public z:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 10
    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->J:J

    .line 14
    .line 15
    new-instance v2, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 21
    .line 22
    new-instance v2, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->a0:Ljava/util/ArrayList;

    .line 28
    .line 29
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->c0:J

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 11

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->J:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    const-wide/16 v2, 0x3e8

    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    if-gez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->J:J

    .line 20
    .line 21
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Common_Streaming_Link:Ljava/lang/String;

    .line 22
    .line 23
    const-string v1, ""

    .line 24
    .line 25
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getLink()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Common_Streaming_Link:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_0
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 57
    .line 58
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getHideLogo()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->k:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getHideBottomLogo()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->l:Ljava/lang/String;

    .line 83
    .line 84
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 91
    .line 92
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->m:Ljava/lang/String;

    .line 97
    .line 98
    sget-object p1, Lcom/personal/sdk/AdConstValue;->App_Direct_TV_Mode:Ljava/lang/String;

    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    const/4 v2, 0x1

    .line 110
    if-ne p1, v2, :cond_15

    .line 111
    .line 112
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->j:Ljava/lang/String;

    .line 113
    .line 114
    iget-boolean v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 115
    .line 116
    if-nez v3, :cond_14

    .line 117
    .line 118
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->t:Landroid/widget/ImageView;

    .line 119
    .line 120
    const/16 v4, 0x8

    .line 121
    .line 122
    invoke-virtual {v3, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->u:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    sget-object v3, Lcom/personal/sdk/AdConstValue;->Image_Hide_Logo:Ljava/lang/String;

    .line 131
    .line 132
    invoke-static {v3, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    const-string v3, "0"

    .line 137
    .line 138
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    if-nez v3, :cond_2

    .line 143
    .line 144
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-static {v3}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 149
    .line 150
    .line 151
    move-result-object v3

    .line 152
    invoke-virtual {v3, v1}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    iget-object v5, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 157
    .line 158
    invoke-virtual {v3, v5}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 162
    .line 163
    .line 164
    move-result-object v3

    .line 165
    invoke-static {v3}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 166
    .line 167
    .line 168
    move-result-object v3

    .line 169
    invoke-virtual {v3, v1}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 170
    .line 171
    .line 172
    move-result-object v3

    .line 173
    iget-object v5, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 174
    .line 175
    invoke-virtual {v3, v5}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-static {v3}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 183
    .line 184
    .line 185
    move-result-object v3

    .line 186
    invoke-virtual {v3, v1}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 187
    .line 188
    .line 189
    move-result-object v3

    .line 190
    iget-object v5, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 191
    .line 192
    invoke-virtual {v3, v5}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-static {v3}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v3, v1}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 208
    .line 209
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 210
    .line 211
    .line 212
    goto :goto_1

    .line 213
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 214
    .line 215
    .line 216
    move-result-object v1

    .line 217
    invoke-static {v1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 218
    .line 219
    .line 220
    move-result-object v1

    .line 221
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 222
    .line 223
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 232
    .line 233
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    invoke-static {v1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 245
    .line 246
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 251
    .line 252
    .line 253
    move-result-object v1

    .line 254
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 255
    .line 256
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    invoke-static {v1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 268
    .line 269
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 270
    .line 271
    .line 272
    move-result-object v3

    .line 273
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 278
    .line 279
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 283
    .line 284
    .line 285
    move-result-object v1

    .line 286
    invoke-static {v1}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 287
    .line 288
    .line 289
    move-result-object v1

    .line 290
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->hide_2:I

    .line 291
    .line 292
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object v3

    .line 296
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 297
    .line 298
    .line 299
    move-result-object v1

    .line 300
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 301
    .line 302
    invoke-virtual {v1, v3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 303
    .line 304
    .line 305
    :goto_1
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide:Ljava/lang/String;

    .line 306
    .line 307
    invoke-static {v1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 312
    .line 313
    .line 314
    move-result v1

    .line 315
    const-string v3, "3"

    .line 316
    .line 317
    const-string v5, "2"

    .line 318
    .line 319
    const-string v6, "1"

    .line 320
    .line 321
    const/4 v7, -0x1

    .line 322
    const/4 v8, 0x2

    .line 323
    const/4 v9, 0x3

    .line 324
    if-ne v1, v2, :cond_3

    .line 325
    .line 326
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 327
    .line 328
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 329
    .line 330
    .line 331
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 332
    .line 333
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 334
    .line 335
    .line 336
    goto/16 :goto_4

    .line 337
    .line 338
    :cond_3
    if-ne v1, v8, :cond_4

    .line 339
    .line 340
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 341
    .line 342
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 343
    .line 344
    .line 345
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 346
    .line 347
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 348
    .line 349
    .line 350
    goto/16 :goto_4

    .line 351
    .line 352
    :cond_4
    if-ne v1, v9, :cond_5

    .line 353
    .line 354
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 355
    .line 356
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 357
    .line 358
    .line 359
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 360
    .line 361
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 362
    .line 363
    .line 364
    goto :goto_4

    .line 365
    :cond_5
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->k:Ljava/lang/String;

    .line 366
    .line 367
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 368
    .line 369
    .line 370
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 371
    .line 372
    .line 373
    move-result v10

    .line 374
    packed-switch v10, :pswitch_data_0

    .line 375
    .line 376
    .line 377
    :goto_2
    move v1, v7

    .line 378
    goto :goto_3

    .line 379
    :pswitch_0
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 380
    .line 381
    .line 382
    move-result v1

    .line 383
    if-nez v1, :cond_6

    .line 384
    .line 385
    goto :goto_2

    .line 386
    :cond_6
    move v1, v8

    .line 387
    goto :goto_3

    .line 388
    :pswitch_1
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    if-nez v1, :cond_7

    .line 393
    .line 394
    goto :goto_2

    .line 395
    :cond_7
    move v1, v2

    .line 396
    goto :goto_3

    .line 397
    :pswitch_2
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    if-nez v1, :cond_8

    .line 402
    .line 403
    goto :goto_2

    .line 404
    :cond_8
    move v1, v0

    .line 405
    :goto_3
    packed-switch v1, :pswitch_data_1

    .line 406
    .line 407
    .line 408
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 409
    .line 410
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 411
    .line 412
    .line 413
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 414
    .line 415
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 416
    .line 417
    .line 418
    goto :goto_4

    .line 419
    :pswitch_3
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 420
    .line 421
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 422
    .line 423
    .line 424
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 425
    .line 426
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 427
    .line 428
    .line 429
    goto :goto_4

    .line 430
    :pswitch_4
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 431
    .line 432
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 433
    .line 434
    .line 435
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 436
    .line 437
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 438
    .line 439
    .line 440
    goto :goto_4

    .line 441
    :pswitch_5
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 442
    .line 443
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 444
    .line 445
    .line 446
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 447
    .line 448
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 449
    .line 450
    .line 451
    :goto_4
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Channel_Logo_Hide_Bottom:Ljava/lang/String;

    .line 452
    .line 453
    invoke-static {v1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 454
    .line 455
    .line 456
    move-result-object v1

    .line 457
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 458
    .line 459
    .line 460
    move-result v1

    .line 461
    if-ne v1, v2, :cond_9

    .line 462
    .line 463
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 464
    .line 465
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 466
    .line 467
    .line 468
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 469
    .line 470
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 471
    .line 472
    .line 473
    goto/16 :goto_6

    .line 474
    .line 475
    :cond_9
    if-ne v1, v8, :cond_a

    .line 476
    .line 477
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 478
    .line 479
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 480
    .line 481
    .line 482
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 483
    .line 484
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 485
    .line 486
    .line 487
    goto/16 :goto_6

    .line 488
    .line 489
    :cond_a
    if-ne v1, v9, :cond_b

    .line 490
    .line 491
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 492
    .line 493
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 494
    .line 495
    .line 496
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 497
    .line 498
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 499
    .line 500
    .line 501
    goto :goto_6

    .line 502
    :cond_b
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->l:Ljava/lang/String;

    .line 503
    .line 504
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 505
    .line 506
    .line 507
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 508
    .line 509
    .line 510
    move-result v9

    .line 511
    packed-switch v9, :pswitch_data_2

    .line 512
    .line 513
    .line 514
    goto :goto_5

    .line 515
    :pswitch_6
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v1

    .line 519
    if-nez v1, :cond_c

    .line 520
    .line 521
    goto :goto_5

    .line 522
    :cond_c
    move v7, v8

    .line 523
    goto :goto_5

    .line 524
    :pswitch_7
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    move-result v1

    .line 528
    if-nez v1, :cond_d

    .line 529
    .line 530
    goto :goto_5

    .line 531
    :cond_d
    move v7, v2

    .line 532
    goto :goto_5

    .line 533
    :pswitch_8
    invoke-virtual {v1, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 534
    .line 535
    .line 536
    move-result v1

    .line 537
    if-nez v1, :cond_e

    .line 538
    .line 539
    goto :goto_5

    .line 540
    :cond_e
    move v7, v0

    .line 541
    :goto_5
    packed-switch v7, :pswitch_data_3

    .line 542
    .line 543
    .line 544
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 545
    .line 546
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 547
    .line 548
    .line 549
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 550
    .line 551
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 552
    .line 553
    .line 554
    goto :goto_6

    .line 555
    :pswitch_9
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 556
    .line 557
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 558
    .line 559
    .line 560
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 561
    .line 562
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 563
    .line 564
    .line 565
    goto :goto_6

    .line 566
    :pswitch_a
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 567
    .line 568
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 569
    .line 570
    .line 571
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 572
    .line 573
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 574
    .line 575
    .line 576
    goto :goto_6

    .line 577
    :pswitch_b
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 578
    .line 579
    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 580
    .line 581
    .line 582
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 583
    .line 584
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 585
    .line 586
    .line 587
    :goto_6
    sget-object v1, Lcom/personal/sdk/AdConstValue;->App_Streaming_Player_Status:Ljava/lang/String;

    .line 588
    .line 589
    invoke-static {v1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 590
    .line 591
    .line 592
    move-result-object v1

    .line 593
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 594
    .line 595
    .line 596
    move-result v1

    .line 597
    if-ne v1, v2, :cond_10

    .line 598
    .line 599
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 600
    .line 601
    if-eqz v1, :cond_f

    .line 602
    .line 603
    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 604
    .line 605
    .line 606
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 607
    .line 608
    invoke-virtual {v1}, Landroid/webkit/WebView;->clearFormData()V

    .line 609
    .line 610
    .line 611
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 612
    .line 613
    invoke-virtual {v1}, Landroid/webkit/WebView;->clearHistory()V

    .line 614
    .line 615
    .line 616
    :cond_f
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->r:Landroid/widget/LinearLayout;

    .line 617
    .line 618
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 619
    .line 620
    .line 621
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->s:Landroid/widget/RelativeLayout;

    .line 622
    .line 623
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 624
    .line 625
    .line 626
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->W:Landroid/widget/RelativeLayout;

    .line 627
    .line 628
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 629
    .line 630
    .line 631
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 632
    .line 633
    invoke-virtual {v1}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 634
    .line 635
    .line 636
    move-result-object v1

    .line 637
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 638
    .line 639
    .line 640
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 641
    .line 642
    new-instance v2, Lz3/i;

    .line 643
    .line 644
    invoke-direct {v2, p0, v0}, Lz3/i;-><init>(Landroid/app/Activity;I)V

    .line 645
    .line 646
    .line 647
    invoke-virtual {v1, v2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 648
    .line 649
    .line 650
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 651
    .line 652
    invoke-virtual {v0, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 653
    .line 654
    .line 655
    return-void

    .line 656
    :cond_10
    if-ne v1, v8, :cond_12

    .line 657
    .line 658
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 659
    .line 660
    if-eqz v1, :cond_11

    .line 661
    .line 662
    invoke-interface {v1}, Landroidx/media3/exoplayer/ExoPlayer;->release()V

    .line 663
    .line 664
    .line 665
    const/4 v1, 0x0

    .line 666
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 667
    .line 668
    :cond_11
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->r:Landroid/widget/LinearLayout;

    .line 669
    .line 670
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 671
    .line 672
    .line 673
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->W:Landroid/widget/RelativeLayout;

    .line 674
    .line 675
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 676
    .line 677
    .line 678
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->s:Landroid/widget/RelativeLayout;

    .line 679
    .line 680
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 681
    .line 682
    .line 683
    new-instance v0, Landroidx/media3/exoplayer/ExoPlayer$Builder;

    .line 684
    .line 685
    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;-><init>(Landroid/content/Context;)V

    .line 686
    .line 687
    .line 688
    invoke-virtual {v0}, Landroidx/media3/exoplayer/ExoPlayer$Builder;->build()Landroidx/media3/exoplayer/ExoPlayer;

    .line 689
    .line 690
    .line 691
    move-result-object v0

    .line 692
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 693
    .line 694
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->X:Landroidx/media3/ui/PlayerView;

    .line 695
    .line 696
    invoke-virtual {v1, v0}, Landroidx/media3/ui/PlayerView;->setPlayer(Landroidx/media3/common/Player;)V

    .line 697
    .line 698
    .line 699
    new-instance v0, Landroidx/media3/common/MediaItem$Builder;

    .line 700
    .line 701
    invoke-direct {v0}, Landroidx/media3/common/MediaItem$Builder;-><init>()V

    .line 702
    .line 703
    .line 704
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 705
    .line 706
    .line 707
    move-result-object p1

    .line 708
    invoke-virtual {v0, p1}, Landroidx/media3/common/MediaItem$Builder;->setUri(Landroid/net/Uri;)Landroidx/media3/common/MediaItem$Builder;

    .line 709
    .line 710
    .line 711
    move-result-object p1

    .line 712
    invoke-virtual {p1}, Landroidx/media3/common/MediaItem$Builder;->build()Landroidx/media3/common/MediaItem;

    .line 713
    .line 714
    .line 715
    move-result-object p1

    .line 716
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 717
    .line 718
    invoke-interface {v0, p1}, Landroidx/media3/common/Player;->setMediaItem(Landroidx/media3/common/MediaItem;)V

    .line 719
    .line 720
    .line 721
    iput-boolean v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 722
    .line 723
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 724
    .line 725
    new-instance v0, Lz3/j;

    .line 726
    .line 727
    invoke-direct {v0, p0}, Lz3/j;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;)V

    .line 728
    .line 729
    .line 730
    invoke-interface {p1, v0}, Landroidx/media3/common/Player;->addListener(Landroidx/media3/common/Player$Listener;)V

    .line 731
    .line 732
    .line 733
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 734
    .line 735
    invoke-interface {p1}, Landroidx/media3/common/Player;->prepare()V

    .line 736
    .line 737
    .line 738
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 739
    .line 740
    invoke-interface {p1, v2}, Landroidx/media3/common/Player;->setPlayWhenReady(Z)V

    .line 741
    .line 742
    .line 743
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 744
    .line 745
    invoke-interface {p1}, Landroidx/media3/common/Player;->play()V

    .line 746
    .line 747
    .line 748
    return-void

    .line 749
    :cond_12
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 750
    .line 751
    invoke-virtual {v1}, Landroid/widget/VideoView;->isPlaying()Z

    .line 752
    .line 753
    .line 754
    move-result v1

    .line 755
    if-eqz v1, :cond_13

    .line 756
    .line 757
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 758
    .line 759
    invoke-virtual {v1}, Landroid/widget/VideoView;->stopPlayback()V

    .line 760
    .line 761
    .line 762
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 763
    .line 764
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 765
    .line 766
    .line 767
    :cond_13
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->r:Landroid/widget/LinearLayout;

    .line 768
    .line 769
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 770
    .line 771
    .line 772
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->W:Landroid/widget/RelativeLayout;

    .line 773
    .line 774
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 775
    .line 776
    .line 777
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->s:Landroid/widget/RelativeLayout;

    .line 778
    .line 779
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 780
    .line 781
    .line 782
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 783
    .line 784
    .line 785
    move-result-object p1

    .line 786
    new-instance v1, Landroid/widget/MediaController;

    .line 787
    .line 788
    invoke-direct {v1, p0}, Landroid/widget/MediaController;-><init>(Landroid/content/Context;)V

    .line 789
    .line 790
    .line 791
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 792
    .line 793
    invoke-virtual {v1, v3}, Landroid/widget/MediaController;->setAnchorView(Landroid/view/View;)V

    .line 794
    .line 795
    .line 796
    iget-object v3, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 797
    .line 798
    invoke-virtual {v3, v1}, Landroid/widget/VideoView;->setMediaController(Landroid/widget/MediaController;)V

    .line 799
    .line 800
    .line 801
    iget-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 802
    .line 803
    invoke-virtual {v1, p1}, Landroid/widget/VideoView;->setVideoURI(Landroid/net/Uri;)V

    .line 804
    .line 805
    .line 806
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 807
    .line 808
    invoke-virtual {p1}, Landroid/view/View;->requestFocus()Z

    .line 809
    .line 810
    .line 811
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->p:Landroid/widget/ProgressBar;

    .line 812
    .line 813
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 814
    .line 815
    .line 816
    iput-boolean v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->n:Z

    .line 817
    .line 818
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 819
    .line 820
    new-instance v1, Lz3/d;

    .line 821
    .line 822
    invoke-direct {v1, p0, v0}, Lz3/d;-><init>(Landroid/app/Activity;I)V

    .line 823
    .line 824
    .line 825
    invoke-virtual {p1, v1}, Landroid/widget/VideoView;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V

    .line 826
    .line 827
    .line 828
    iget-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 829
    .line 830
    new-instance v1, Lz3/e;

    .line 831
    .line 832
    invoke-direct {v1, p0, v0}, Lz3/e;-><init>(Landroid/app/Activity;I)V

    .line 833
    .line 834
    .line 835
    invoke-virtual {p1, v1}, Landroid/widget/VideoView;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V

    .line 836
    .line 837
    .line 838
    return-void

    .line 839
    :cond_14
    new-instance p1, Ljava/lang/StringBuilder;

    .line 840
    .line 841
    const-string v0, "Please wait... Because previous "

    .line 842
    .line 843
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 844
    .line 845
    .line 846
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->m:Ljava/lang/String;

    .line 847
    .line 848
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 849
    .line 850
    .line 851
    const-string v0, "... is loading...!!"

    .line 852
    .line 853
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 854
    .line 855
    .line 856
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 857
    .line 858
    .line 859
    move-result-object p1

    .line 860
    invoke-static {p0, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 861
    .line 862
    .line 863
    move-result-object p1

    .line 864
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 865
    .line 866
    .line 867
    return-void

    .line 868
    :cond_15
    new-instance p1, Lz3/g;

    .line 869
    .line 870
    invoke-direct {p1, p0, v2}, Lz3/g;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 871
    .line 872
    .line 873
    invoke-static {p0, p1}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 874
    .line 875
    .line 876
    return-void

    .line 877
    :pswitch_data_0
    .packed-switch 0x31
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch

    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    :pswitch_data_2
    .packed-switch 0x31
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public final b()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 2
    .line 3
    const-string v1, "(function() { var videos = document.querySelectorAll(\'video\');for(var i=0;i<videos.length;i++){videos[i].pause();}})()"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-virtual {v0, v1, v2}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/webkit/WebView;->canGoBack()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/webkit/WebView;->goBack()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/widget/VideoView;->isPlaying()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/widget/VideoView;->pause()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void

    .line 39
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final c()V
    .locals 6

    .line 1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Review_Complete:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    :try_start_0
    new-instance v0, Landroid/app/Dialog;

    .line 11
    .line 12
    sget v1, Lcom/personal/sdk/R$style;->AD_CustomBottomSheetDialogTheme:I

    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 15
    .line 16
    .line 17
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->custom_dialog:I

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setContentView(I)V

    .line 20
    .line 21
    .line 22
    new-instance v1, Landroid/view/WindowManager$LayoutParams;

    .line 23
    .line 24
    invoke-direct {v1}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v1, v2}, Landroid/view/WindowManager$LayoutParams;->copyFrom(Landroid/view/WindowManager$LayoutParams;)I

    .line 36
    .line 37
    .line 38
    const/4 v2, -0x1

    .line 39
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 40
    .line 41
    const/4 v2, -0x2

    .line 42
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 43
    .line 44
    sget v2, Lcom/personal/sdk/R$style;->AD_DialogAnimation:I

    .line 45
    .line 46
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 53
    .line 54
    .line 55
    const/4 v1, 0x1

    .line 56
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    const v2, 0x106000d

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, v2}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 67
    .line 68
    .line 69
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_share:I

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, Landroid/widget/Button;

    .line 76
    .line 77
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_rate:I

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    check-cast v2, Landroid/widget/Button;

    .line 84
    .line 85
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivClose:I

    .line 86
    .line 87
    invoke-virtual {v0, v3}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    check-cast v3, Landroid/widget/ImageView;

    .line 92
    .line 93
    new-instance v4, Lz3/f;

    .line 94
    .line 95
    const/4 v5, 0x0

    .line 96
    invoke-direct {v4, p0, v0, v5}, Lz3/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;Landroid/app/Dialog;I)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 100
    .line 101
    .line 102
    new-instance v1, Lz3/f;

    .line 103
    .line 104
    const/4 v4, 0x1

    .line 105
    invoke-direct {v1, p0, v0, v4}, Lz3/f;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;Landroid/app/Dialog;I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 109
    .line 110
    .line 111
    new-instance v1, Lb4/b;

    .line 112
    .line 113
    const/16 v2, 0x8

    .line 114
    .line 115
    invoke-direct {v1, v0, v2, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v3, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-nez v1, :cond_0

    .line 126
    .line 127
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_0

    .line 132
    .line 133
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :catch_0
    move-exception v0

    .line 138
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 139
    .line 140
    .line 141
    :cond_0
    return-void
.end method

.method public final onBackPressed()V
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->clearCache(Z)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearFormData()V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/webkit/WebView;->clearHistory()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-exception v0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/widget/VideoView;->isPlaying()Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/widget/VideoView;->stopPlayback()V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    invoke-interface {v0}, Landroidx/media3/common/Player;->stop()V

    .line 48
    .line 49
    .line 50
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 51
    .line 52
    invoke-interface {v0}, Landroidx/media3/exoplayer/ExoPlayer;->release()V

    .line 53
    .line 54
    .line 55
    :cond_2
    new-instance v0, Lz3/g;

    .line 56
    .line 57
    const/4 v1, 0x2

    .line 58
    invoke-direct {v0, p0, v1}, Lz3/g;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialBackView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    const/high16 v0, -0x80000000

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/Window;->addFlags(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/high16 v0, 0x4000000

    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/Window;->clearFlags(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->colorSub:I

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 37
    .line 38
    .line 39
    const/4 p1, 0x1

    .line 40
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Lq/a;

    .line 52
    .line 53
    const/4 v2, 0x7

    .line 54
    invoke-direct {v1, p0, v2}, Lq/a;-><init>(Ljava/lang/Object;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 58
    .line 59
    .line 60
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_live_streaming_list:I

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setContentView(I)V

    .line 63
    .line 64
    .line 65
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->titlename:I

    .line 66
    .line 67
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/widget/TextView;

    .line 72
    .line 73
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->U:Landroid/widget/TextView;

    .line 74
    .line 75
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBanner:I

    .line 76
    .line 77
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    check-cast v0, Landroid/widget/LinearLayout;

    .line 82
    .line 83
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->T:Landroid/widget/LinearLayout;

    .line 84
    .line 85
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivMoreAppBanner:I

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Landroid/widget/ImageView;

    .line 92
    .line 93
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->O:Landroid/widget/ImageView;

    .line 94
    .line 95
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->probar:I

    .line 96
    .line 97
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    check-cast v0, Landroid/widget/ProgressBar;

    .line 102
    .line 103
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->P:Landroid/widget/ProgressBar;

    .line 104
    .line 105
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->lltop:I

    .line 106
    .line 107
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    check-cast v0, Landroid/widget/LinearLayout;

    .line 112
    .line 113
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Q:Landroid/widget/LinearLayout;

    .line 114
    .line 115
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivBg:I

    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroid/widget/ImageView;

    .line 122
    .line 123
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->t:Landroid/widget/ImageView;

    .line 124
    .line 125
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llLiveTvScreen:I

    .line 126
    .line 127
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    check-cast v0, Landroid/widget/LinearLayout;

    .line 132
    .line 133
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->w:Landroid/widget/LinearLayout;

    .line 134
    .line 135
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llDefault1:I

    .line 136
    .line 137
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    check-cast v0, Landroid/widget/LinearLayout;

    .line 142
    .line 143
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->v:Landroid/widget/LinearLayout;

    .line 144
    .line 145
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->webview:I

    .line 146
    .line 147
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    check-cast v0, Landroid/webkit/WebView;

    .line 152
    .line 153
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->o:Landroid/webkit/WebView;

    .line 154
    .line 155
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->progressBar:I

    .line 156
    .line 157
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Landroid/widget/ProgressBar;

    .line 162
    .line 163
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->p:Landroid/widget/ProgressBar;

    .line 164
    .line 165
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->videoView:I

    .line 166
    .line 167
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Landroid/widget/VideoView;

    .line 172
    .line 173
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->q:Landroid/widget/VideoView;

    .line 174
    .line 175
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llWebView:I

    .line 176
    .line 177
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    check-cast v0, Landroid/widget/LinearLayout;

    .line 182
    .line 183
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->r:Landroid/widget/LinearLayout;

    .line 184
    .line 185
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llVideoView:I

    .line 186
    .line 187
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 192
    .line 193
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->s:Landroid/widget/RelativeLayout;

    .line 194
    .line 195
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivFullScreenView:I

    .line 196
    .line 197
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    check-cast v0, Landroid/widget/ImageView;

    .line 202
    .line 203
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->u:Landroid/widget/ImageView;

    .line 204
    .line 205
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llExoPlayer:I

    .line 206
    .line 207
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 208
    .line 209
    .line 210
    move-result-object v0

    .line 211
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 212
    .line 213
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->W:Landroid/widget/RelativeLayout;

    .line 214
    .line 215
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->exoplayerView:I

    .line 216
    .line 217
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    check-cast v0, Landroidx/media3/ui/PlayerView;

    .line 222
    .line 223
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->X:Landroidx/media3/ui/PlayerView;

    .line 224
    .line 225
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvHD1:I

    .line 226
    .line 227
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    check-cast v0, Landroid/widget/TextView;

    .line 232
    .line 233
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->x:Landroid/widget/TextView;

    .line 234
    .line 235
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvHD2:I

    .line 236
    .line 237
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    check-cast v0, Landroid/widget/TextView;

    .line 242
    .line 243
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->y:Landroid/widget/TextView;

    .line 244
    .line 245
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvHD3:I

    .line 246
    .line 247
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    check-cast v0, Landroid/widget/TextView;

    .line 252
    .line 253
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->z:Landroid/widget/TextView;

    .line 254
    .line 255
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvHD4:I

    .line 256
    .line 257
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    check-cast v0, Landroid/widget/TextView;

    .line 262
    .line 263
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->A:Landroid/widget/TextView;

    .line 264
    .line 265
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvHD5:I

    .line 266
    .line 267
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    check-cast v0, Landroid/widget/TextView;

    .line 272
    .line 273
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->B:Landroid/widget/TextView;

    .line 274
    .line 275
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvHD6:I

    .line 276
    .line 277
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    check-cast v0, Landroid/widget/TextView;

    .line 282
    .line 283
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->C:Landroid/widget/TextView;

    .line 284
    .line 285
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSD1:I

    .line 286
    .line 287
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    check-cast v0, Landroid/widget/TextView;

    .line 292
    .line 293
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->D:Landroid/widget/TextView;

    .line 294
    .line 295
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSD2:I

    .line 296
    .line 297
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 298
    .line 299
    .line 300
    move-result-object v0

    .line 301
    check-cast v0, Landroid/widget/TextView;

    .line 302
    .line 303
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->E:Landroid/widget/TextView;

    .line 304
    .line 305
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSD3:I

    .line 306
    .line 307
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    check-cast v0, Landroid/widget/TextView;

    .line 312
    .line 313
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->F:Landroid/widget/TextView;

    .line 314
    .line 315
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSD4:I

    .line 316
    .line 317
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    check-cast v0, Landroid/widget/TextView;

    .line 322
    .line 323
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->G:Landroid/widget/TextView;

    .line 324
    .line 325
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSD5:I

    .line 326
    .line 327
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 328
    .line 329
    .line 330
    move-result-object v0

    .line 331
    check-cast v0, Landroid/widget/TextView;

    .line 332
    .line 333
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->H:Landroid/widget/TextView;

    .line 334
    .line 335
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSD6:I

    .line 336
    .line 337
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    check-cast v0, Landroid/widget/TextView;

    .line 342
    .line 343
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->I:Landroid/widget/TextView;

    .line 344
    .line 345
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoRight:I

    .line 346
    .line 347
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    check-cast v0, Landroid/widget/ImageView;

    .line 352
    .line 353
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->K:Landroid/widget/ImageView;

    .line 354
    .line 355
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoLeft:I

    .line 356
    .line 357
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    check-cast v0, Landroid/widget/ImageView;

    .line 362
    .line 363
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->L:Landroid/widget/ImageView;

    .line 364
    .line 365
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoLeftBottom:I

    .line 366
    .line 367
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 368
    .line 369
    .line 370
    move-result-object v0

    .line 371
    check-cast v0, Landroid/widget/ImageView;

    .line 372
    .line 373
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->M:Landroid/widget/ImageView;

    .line 374
    .line 375
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivHideChannelLogoRightBottom:I

    .line 376
    .line 377
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 378
    .line 379
    .line 380
    move-result-object v0

    .line 381
    check-cast v0, Landroid/widget/ImageView;

    .line 382
    .line 383
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->N:Landroid/widget/ImageView;

    .line 384
    .line 385
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 386
    .line 387
    const/4 v1, 0x0

    .line 388
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    const/16 v2, 0x8

    .line 397
    .line 398
    if-eqz v0, :cond_0

    .line 399
    .line 400
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 401
    .line 402
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-nez v0, :cond_1

    .line 411
    .line 412
    :cond_0
    move-object v4, p0

    .line 413
    goto :goto_0

    .line 414
    :cond_1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Q:Landroid/widget/LinearLayout;

    .line 415
    .line 416
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 417
    .line 418
    .line 419
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 420
    .line 421
    .line 422
    move-result-object v3

    .line 423
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 424
    .line 425
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    move-object v5, v0

    .line 430
    check-cast v5, Lcom/facebook/ads/NativeAdLayout;

    .line 431
    .line 432
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 433
    .line 434
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    move-object v6, v0

    .line 439
    check-cast v6, Landroid/widget/ImageView;

    .line 440
    .line 441
    const/4 v7, 0x1

    .line 442
    sget v8, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 443
    .line 444
    move-object v4, p0

    .line 445
    invoke-virtual/range {v3 .. v8}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 446
    .line 447
    .line 448
    goto :goto_1

    .line 449
    :goto_0
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Q:Landroid/widget/LinearLayout;

    .line 450
    .line 451
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 452
    .line 453
    .line 454
    :goto_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 455
    .line 456
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 457
    .line 458
    .line 459
    move-result-object v0

    .line 460
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 461
    .line 462
    .line 463
    move-result v0

    .line 464
    if-eqz v0, :cond_3

    .line 465
    .line 466
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 467
    .line 468
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 469
    .line 470
    .line 471
    move-result-object v0

    .line 472
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 473
    .line 474
    .line 475
    move-result v0

    .line 476
    if-nez v0, :cond_2

    .line 477
    .line 478
    goto :goto_2

    .line 479
    :cond_2
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->T:Landroid/widget/LinearLayout;

    .line 480
    .line 481
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 482
    .line 483
    .line 484
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 489
    .line 490
    invoke-virtual {p0, v3}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 491
    .line 492
    .line 493
    move-result-object v3

    .line 494
    check-cast v3, Lcom/facebook/ads/NativeAdLayout;

    .line 495
    .line 496
    invoke-virtual {v0, p0, v3}, Lcom/personal/sdk/FlowManage;->showBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 497
    .line 498
    .line 499
    goto :goto_3

    .line 500
    :cond_3
    :goto_2
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->T:Landroid/widget/LinearLayout;

    .line 501
    .line 502
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 503
    .line 504
    .line 505
    :goto_3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 506
    .line 507
    .line 508
    move-result-object v0

    .line 509
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    if-eqz v0, :cond_5

    .line 514
    .line 515
    new-instance v0, Ljava/lang/StringBuilder;

    .line 516
    .line 517
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 518
    .line 519
    .line 520
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 521
    .line 522
    .line 523
    move-result-object v3

    .line 524
    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 525
    .line 526
    .line 527
    move-result-object v3

    .line 528
    const-string v5, "league_name"

    .line 529
    .line 530
    invoke-virtual {v3, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 535
    .line 536
    .line 537
    const-string v3, ""

    .line 538
    .line 539
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 540
    .line 541
    .line 542
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->R:Ljava/lang/String;

    .line 547
    .line 548
    new-instance v0, Ljava/lang/StringBuilder;

    .line 549
    .line 550
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 551
    .line 552
    .line 553
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 554
    .line 555
    .line 556
    move-result-object v5

    .line 557
    invoke-virtual {v5}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 558
    .line 559
    .line 560
    move-result-object v5

    .line 561
    const-string v6, "league_banner"

    .line 562
    .line 563
    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v5

    .line 567
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 568
    .line 569
    .line 570
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 571
    .line 572
    .line 573
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 574
    .line 575
    .line 576
    move-result-object v0

    .line 577
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->S:Ljava/lang/String;

    .line 578
    .line 579
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->U:Landroid/widget/TextView;

    .line 580
    .line 581
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->R:Ljava/lang/String;

    .line 582
    .line 583
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 584
    .line 585
    .line 586
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 587
    .line 588
    const/16 v3, 0x21

    .line 589
    .line 590
    if-lt v0, v3, :cond_4

    .line 591
    .line 592
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 593
    .line 594
    .line 595
    move-result-object v0

    .line 596
    invoke-static {v0}, Landroidx/core/text/util/b;->o(Landroid/content/Intent;)Ljava/util/ArrayList;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 601
    .line 602
    goto :goto_4

    .line 603
    :cond_4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 604
    .line 605
    .line 606
    move-result-object v0

    .line 607
    const-string v3, "url_list"

    .line 608
    .line 609
    invoke-virtual {v0, v3}, Landroid/content/Intent;->getParcelableArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 614
    .line 615
    :cond_5
    :goto_4
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->backapp:I

    .line 616
    .line 617
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    new-instance v3, Lz3/c;

    .line 622
    .line 623
    const/16 v5, 0xd

    .line 624
    .line 625
    invoke-direct {v3, p0, v5}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 629
    .line 630
    .line 631
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->U:Landroid/widget/TextView;

    .line 632
    .line 633
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 634
    .line 635
    .line 636
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->x:Landroid/widget/TextView;

    .line 637
    .line 638
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 639
    .line 640
    .line 641
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->y:Landroid/widget/TextView;

    .line 642
    .line 643
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 644
    .line 645
    .line 646
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->z:Landroid/widget/TextView;

    .line 647
    .line 648
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 649
    .line 650
    .line 651
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->A:Landroid/widget/TextView;

    .line 652
    .line 653
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 654
    .line 655
    .line 656
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->B:Landroid/widget/TextView;

    .line 657
    .line 658
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 659
    .line 660
    .line 661
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->C:Landroid/widget/TextView;

    .line 662
    .line 663
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 664
    .line 665
    .line 666
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->D:Landroid/widget/TextView;

    .line 667
    .line 668
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 669
    .line 670
    .line 671
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->E:Landroid/widget/TextView;

    .line 672
    .line 673
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 674
    .line 675
    .line 676
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->F:Landroid/widget/TextView;

    .line 677
    .line 678
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 679
    .line 680
    .line 681
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->G:Landroid/widget/TextView;

    .line 682
    .line 683
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 684
    .line 685
    .line 686
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->H:Landroid/widget/TextView;

    .line 687
    .line 688
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 689
    .line 690
    .line 691
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->I:Landroid/widget/TextView;

    .line 692
    .line 693
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setSelected(Z)V

    .line 694
    .line 695
    .line 696
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->x:Landroid/widget/TextView;

    .line 697
    .line 698
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 699
    .line 700
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 701
    .line 702
    .line 703
    move-result-object v3

    .line 704
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 705
    .line 706
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 707
    .line 708
    .line 709
    move-result-object v3

    .line 710
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 711
    .line 712
    .line 713
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->y:Landroid/widget/TextView;

    .line 714
    .line 715
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 716
    .line 717
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 718
    .line 719
    .line 720
    move-result-object v3

    .line 721
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 722
    .line 723
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 724
    .line 725
    .line 726
    move-result-object v3

    .line 727
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 728
    .line 729
    .line 730
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->z:Landroid/widget/TextView;

    .line 731
    .line 732
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 733
    .line 734
    const/4 v5, 0x2

    .line 735
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    move-result-object v3

    .line 739
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 740
    .line 741
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 742
    .line 743
    .line 744
    move-result-object v3

    .line 745
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 746
    .line 747
    .line 748
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->A:Landroid/widget/TextView;

    .line 749
    .line 750
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 751
    .line 752
    const/4 v6, 0x3

    .line 753
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 754
    .line 755
    .line 756
    move-result-object v3

    .line 757
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 758
    .line 759
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v3

    .line 763
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 764
    .line 765
    .line 766
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->B:Landroid/widget/TextView;

    .line 767
    .line 768
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 769
    .line 770
    const/4 v7, 0x4

    .line 771
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 772
    .line 773
    .line 774
    move-result-object v3

    .line 775
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 776
    .line 777
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 778
    .line 779
    .line 780
    move-result-object v3

    .line 781
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 782
    .line 783
    .line 784
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->C:Landroid/widget/TextView;

    .line 785
    .line 786
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 787
    .line 788
    const/4 v8, 0x5

    .line 789
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v3

    .line 793
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 794
    .line 795
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 796
    .line 797
    .line 798
    move-result-object v3

    .line 799
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 800
    .line 801
    .line 802
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->D:Landroid/widget/TextView;

    .line 803
    .line 804
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 805
    .line 806
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 807
    .line 808
    .line 809
    move-result-object v3

    .line 810
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 811
    .line 812
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 813
    .line 814
    .line 815
    move-result-object v3

    .line 816
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 817
    .line 818
    .line 819
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->E:Landroid/widget/TextView;

    .line 820
    .line 821
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 822
    .line 823
    invoke-virtual {v3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 824
    .line 825
    .line 826
    move-result-object v3

    .line 827
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 828
    .line 829
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 830
    .line 831
    .line 832
    move-result-object v3

    .line 833
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 834
    .line 835
    .line 836
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->F:Landroid/widget/TextView;

    .line 837
    .line 838
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 839
    .line 840
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 841
    .line 842
    .line 843
    move-result-object v3

    .line 844
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 845
    .line 846
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v3

    .line 850
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 851
    .line 852
    .line 853
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->G:Landroid/widget/TextView;

    .line 854
    .line 855
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 856
    .line 857
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 858
    .line 859
    .line 860
    move-result-object v3

    .line 861
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 862
    .line 863
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 864
    .line 865
    .line 866
    move-result-object v3

    .line 867
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 868
    .line 869
    .line 870
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->H:Landroid/widget/TextView;

    .line 871
    .line 872
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 873
    .line 874
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    move-result-object v3

    .line 878
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 879
    .line 880
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v3

    .line 884
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 885
    .line 886
    .line 887
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->I:Landroid/widget/TextView;

    .line 888
    .line 889
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->V:Ljava/util/ArrayList;

    .line 890
    .line 891
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 892
    .line 893
    .line 894
    move-result-object v3

    .line 895
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;

    .line 896
    .line 897
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/Models/UrlModel;->getName()Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v3

    .line 901
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 902
    .line 903
    .line 904
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->x:Landroid/widget/TextView;

    .line 905
    .line 906
    new-instance v3, Lz3/c;

    .line 907
    .line 908
    const/4 v8, 0x0

    .line 909
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 910
    .line 911
    .line 912
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 913
    .line 914
    .line 915
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->y:Landroid/widget/TextView;

    .line 916
    .line 917
    new-instance v3, Lz3/c;

    .line 918
    .line 919
    const/4 v8, 0x1

    .line 920
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 921
    .line 922
    .line 923
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 924
    .line 925
    .line 926
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->z:Landroid/widget/TextView;

    .line 927
    .line 928
    new-instance v3, Lz3/c;

    .line 929
    .line 930
    const/4 v8, 0x2

    .line 931
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 932
    .line 933
    .line 934
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 935
    .line 936
    .line 937
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->A:Landroid/widget/TextView;

    .line 938
    .line 939
    new-instance v3, Lz3/c;

    .line 940
    .line 941
    const/4 v8, 0x3

    .line 942
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 946
    .line 947
    .line 948
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->B:Landroid/widget/TextView;

    .line 949
    .line 950
    new-instance v3, Lz3/c;

    .line 951
    .line 952
    const/4 v8, 0x4

    .line 953
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 954
    .line 955
    .line 956
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 957
    .line 958
    .line 959
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->C:Landroid/widget/TextView;

    .line 960
    .line 961
    new-instance v3, Lz3/c;

    .line 962
    .line 963
    const/4 v8, 0x5

    .line 964
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 965
    .line 966
    .line 967
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 968
    .line 969
    .line 970
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->D:Landroid/widget/TextView;

    .line 971
    .line 972
    new-instance v3, Lz3/c;

    .line 973
    .line 974
    const/4 v8, 0x6

    .line 975
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 976
    .line 977
    .line 978
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 979
    .line 980
    .line 981
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->E:Landroid/widget/TextView;

    .line 982
    .line 983
    new-instance v3, Lz3/c;

    .line 984
    .line 985
    const/4 v8, 0x7

    .line 986
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 990
    .line 991
    .line 992
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->F:Landroid/widget/TextView;

    .line 993
    .line 994
    new-instance v3, Lz3/c;

    .line 995
    .line 996
    const/16 v8, 0x8

    .line 997
    .line 998
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 999
    .line 1000
    .line 1001
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1002
    .line 1003
    .line 1004
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->G:Landroid/widget/TextView;

    .line 1005
    .line 1006
    new-instance v3, Lz3/c;

    .line 1007
    .line 1008
    const/16 v8, 0x9

    .line 1009
    .line 1010
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 1011
    .line 1012
    .line 1013
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1014
    .line 1015
    .line 1016
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->H:Landroid/widget/TextView;

    .line 1017
    .line 1018
    new-instance v3, Lz3/c;

    .line 1019
    .line 1020
    const/16 v8, 0xa

    .line 1021
    .line 1022
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 1023
    .line 1024
    .line 1025
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1026
    .line 1027
    .line 1028
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->I:Landroid/widget/TextView;

    .line 1029
    .line 1030
    new-instance v3, Lz3/c;

    .line 1031
    .line 1032
    const/16 v8, 0xb

    .line 1033
    .line 1034
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 1035
    .line 1036
    .line 1037
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1038
    .line 1039
    .line 1040
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->u:Landroid/widget/ImageView;

    .line 1041
    .line 1042
    new-instance v3, Lz3/c;

    .line 1043
    .line 1044
    const/16 v8, 0xc

    .line 1045
    .line 1046
    invoke-direct {v3, p0, v8}, Lz3/c;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;I)V

    .line 1047
    .line 1048
    .line 1049
    invoke-virtual {v0, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1050
    .line 1051
    .line 1052
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_Direct_TV_Mode:Ljava/lang/String;

    .line 1053
    .line 1054
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v0

    .line 1058
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1059
    .line 1060
    .line 1061
    move-result v0

    .line 1062
    if-ne v0, p1, :cond_6

    .line 1063
    .line 1064
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1065
    .line 1066
    .line 1067
    move-result-object v0

    .line 1068
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 1069
    .line 1070
    .line 1071
    move-result-object v0

    .line 1072
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->dk_no_more_banner:I

    .line 1073
    .line 1074
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1075
    .line 1076
    .line 1077
    move-result-object v3

    .line 1078
    invoke-virtual {v0, v3}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 1079
    .line 1080
    .line 1081
    move-result-object v0

    .line 1082
    iget-object v3, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->t:Landroid/widget/ImageView;

    .line 1083
    .line 1084
    invoke-virtual {v0, v3}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 1085
    .line 1086
    .line 1087
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->w:Landroid/widget/LinearLayout;

    .line 1088
    .line 1089
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 1090
    .line 1091
    .line 1092
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->v:Landroid/widget/LinearLayout;

    .line 1093
    .line 1094
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1095
    .line 1096
    .line 1097
    goto :goto_5

    .line 1098
    :cond_6
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->w:Landroid/widget/LinearLayout;

    .line 1099
    .line 1100
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1101
    .line 1102
    .line 1103
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->v:Landroid/widget/LinearLayout;

    .line 1104
    .line 1105
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 1106
    .line 1107
    .line 1108
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->S:Ljava/lang/String;

    .line 1109
    .line 1110
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 1111
    .line 1112
    .line 1113
    move-result v0

    .line 1114
    if-nez v0, :cond_7

    .line 1115
    .line 1116
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 1121
    .line 1122
    .line 1123
    move-result-object v0

    .line 1124
    iget-object v2, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->S:Ljava/lang/String;

    .line 1125
    .line 1126
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 1127
    .line 1128
    .line 1129
    move-result-object v0

    .line 1130
    new-instance v2, Lz3/h;

    .line 1131
    .line 1132
    const/4 v3, 0x0

    .line 1133
    invoke-direct {v2, p0, v3}, Lz3/h;-><init>(Landroid/app/Activity;I)V

    .line 1134
    .line 1135
    .line 1136
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->z(Lb1/f;)Lcom/bumptech/glide/m;

    .line 1137
    .line 1138
    .line 1139
    move-result-object v0

    .line 1140
    iget-object v2, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->O:Landroid/widget/ImageView;

    .line 1141
    .line 1142
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 1143
    .line 1144
    .line 1145
    goto :goto_5

    .line 1146
    :cond_7
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->P:Landroid/widget/ProgressBar;

    .line 1147
    .line 1148
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 1149
    .line 1150
    .line 1151
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1152
    .line 1153
    .line 1154
    move-result-object v0

    .line 1155
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 1156
    .line 1157
    .line 1158
    move-result-object v0

    .line 1159
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->dk_no_more_banner:I

    .line 1160
    .line 1161
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1162
    .line 1163
    .line 1164
    move-result-object v2

    .line 1165
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/p;->l(Ljava/lang/Integer;)Lcom/bumptech/glide/m;

    .line 1166
    .line 1167
    .line 1168
    move-result-object v0

    .line 1169
    iget-object v2, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->O:Landroid/widget/ImageView;

    .line 1170
    .line 1171
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 1172
    .line 1173
    .line 1174
    :goto_5
    new-instance v0, Ljava/util/ArrayList;

    .line 1175
    .line 1176
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1177
    .line 1178
    .line 1179
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1180
    .line 1181
    new-instance v0, Ljava/util/ArrayList;

    .line 1182
    .line 1183
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 1184
    .line 1185
    .line 1186
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->a0:Ljava/util/ArrayList;

    .line 1187
    .line 1188
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 1189
    .line 1190
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1191
    .line 1192
    .line 1193
    move-result-object v0

    .line 1194
    check-cast v0, Landroid/widget/ImageView;

    .line 1195
    .line 1196
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->b0:Landroid/widget/ImageView;

    .line 1197
    .line 1198
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 1199
    .line 1200
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 1201
    .line 1202
    .line 1203
    move-result-object v0

    .line 1204
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 1205
    .line 1206
    iput-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->d0:Landroid/widget/RelativeLayout;

    .line 1207
    .line 1208
    sget-object v0, Lcom/personal/sdk/AdConstValue;->AnimationAdStatus:Ljava/lang/String;

    .line 1209
    .line 1210
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 1211
    .line 1212
    .line 1213
    move-result-object v0

    .line 1214
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1215
    .line 1216
    .line 1217
    move-result v0

    .line 1218
    if-ne v0, p1, :cond_b

    .line 1219
    .line 1220
    sget-object v0, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 1221
    .line 1222
    if-eqz v0, :cond_b

    .line 1223
    .line 1224
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1225
    .line 1226
    .line 1227
    move-result v0

    .line 1228
    if-nez v0, :cond_b

    .line 1229
    .line 1230
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->d0:Landroid/widget/RelativeLayout;

    .line 1231
    .line 1232
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 1233
    .line 1234
    .line 1235
    :cond_8
    :goto_6
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1236
    .line 1237
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1238
    .line 1239
    .line 1240
    move-result v0

    .line 1241
    if-ge v0, v7, :cond_a

    .line 1242
    .line 1243
    sget-object v0, Lcom/personal/sdk/FlowManage;->myAnimationViewList:Ljava/util/ArrayList;

    .line 1244
    .line 1245
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 1246
    .line 1247
    .line 1248
    move-result v2

    .line 1249
    move v3, v1

    .line 1250
    :cond_9
    if-ge v3, v2, :cond_8

    .line 1251
    .line 1252
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1253
    .line 1254
    .line 1255
    move-result-object v8

    .line 1256
    add-int/lit8 v3, v3, 0x1

    .line 1257
    .line 1258
    check-cast v8, Lcom/personal/sdk/AnimationViewModel;

    .line 1259
    .line 1260
    iget-object v9, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1261
    .line 1262
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1263
    .line 1264
    .line 1265
    iget-object v8, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1266
    .line 1267
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1268
    .line 1269
    .line 1270
    move-result v8

    .line 1271
    if-lt v8, v7, :cond_9

    .line 1272
    .line 1273
    goto :goto_6

    .line 1274
    :cond_a
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1275
    .line 1276
    invoke-static {v0}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    .line 1277
    .line 1278
    .line 1279
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->a0:Ljava/util/ArrayList;

    .line 1280
    .line 1281
    iget-object v2, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1282
    .line 1283
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 1284
    .line 1285
    .line 1286
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 1287
    .line 1288
    .line 1289
    move-result-object v0

    .line 1290
    invoke-static {v0}, Lcom/bumptech/glide/c;->e(Landroid/content/Context;)Lcom/bumptech/glide/p;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v0

    .line 1294
    iget-object v2, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Z:Ljava/util/ArrayList;

    .line 1295
    .line 1296
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1297
    .line 1298
    .line 1299
    move-result-object v2

    .line 1300
    check-cast v2, Lcom/personal/sdk/AnimationViewModel;

    .line 1301
    .line 1302
    invoke-virtual {v2}, Lcom/personal/sdk/AnimationViewModel;->getAnima_logourl()Ljava/lang/String;

    .line 1303
    .line 1304
    .line 1305
    move-result-object v2

    .line 1306
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v0

    .line 1310
    iget-object v2, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->b0:Landroid/widget/ImageView;

    .line 1311
    .line 1312
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 1313
    .line 1314
    .line 1315
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->b0:Landroid/widget/ImageView;

    .line 1316
    .line 1317
    new-instance v2, Lb4/b;

    .line 1318
    .line 1319
    const/16 v3, 0x9

    .line 1320
    .line 1321
    invoke-direct {v2, p0, v3, p0}, Lb4/b;-><init>(Ljava/lang/Object;ILandroid/app/Activity;)V

    .line 1322
    .line 1323
    .line 1324
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 1325
    .line 1326
    .line 1327
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->a0:Ljava/util/ArrayList;

    .line 1328
    .line 1329
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 1330
    .line 1331
    .line 1332
    goto :goto_7

    .line 1333
    :cond_b
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->d0:Landroid/widget/RelativeLayout;

    .line 1334
    .line 1335
    invoke-virtual {v0, v7}, Landroid/view/View;->setVisibility(I)V

    .line 1336
    .line 1337
    .line 1338
    :goto_7
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Review_Status:Ljava/lang/String;

    .line 1339
    .line 1340
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 1341
    .line 1342
    .line 1343
    move-result-object v0

    .line 1344
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1345
    .line 1346
    .line 1347
    move-result v0

    .line 1348
    if-ne v0, v5, :cond_c

    .line 1349
    .line 1350
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Dialog_Rating_Shown_Count:Ljava/lang/String;

    .line 1351
    .line 1352
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 1353
    .line 1354
    .line 1355
    move-result-object v0

    .line 1356
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 1357
    .line 1358
    .line 1359
    move-result v0

    .line 1360
    if-ge v0, v6, :cond_d

    .line 1361
    .line 1362
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->c()V

    .line 1363
    .line 1364
    .line 1365
    sget-object v1, Lcom/personal/sdk/AdConstValue;->Dialog_Rating_Shown_Count:Ljava/lang/String;

    .line 1366
    .line 1367
    add-int/2addr v0, p1

    .line 1368
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1369
    .line 1370
    .line 1371
    move-result-object p1

    .line 1372
    invoke-static {v1, p1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 1373
    .line 1374
    .line 1375
    return-void

    .line 1376
    :catch_0
    move-exception v0

    .line 1377
    move-object p1, v0

    .line 1378
    goto :goto_8

    .line 1379
    :cond_c
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Review_Status:Ljava/lang/String;

    .line 1380
    .line 1381
    invoke-static {p1, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 1382
    .line 1383
    .line 1384
    move-result-object p1

    .line 1385
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 1386
    .line 1387
    .line 1388
    move-result p1

    .line 1389
    if-ne p1, v6, :cond_d

    .line 1390
    .line 1391
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->c()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 1392
    .line 1393
    .line 1394
    :cond_d
    return-void

    .line 1395
    :goto_8
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 1396
    .line 1397
    .line 1398
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Landroidx/media3/exoplayer/ExoPlayer;->release()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 10
    .line 11
    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final onPause()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Y:Landroidx/media3/exoplayer/ExoPlayer;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Landroidx/media3/common/Player;->pause()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onResume()V
    .locals 9

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->b()V

    .line 5
    .line 6
    .line 7
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/16 v2, 0x8

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Native_Status:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_1

    .line 33
    .line 34
    :cond_0
    move-object v4, p0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Q:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    move-object v5, v0

    .line 52
    check-cast v5, Lcom/facebook/ads/NativeAdLayout;

    .line 53
    .line 54
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    move-object v6, v0

    .line 61
    check-cast v6, Landroid/widget/ImageView;

    .line 62
    .line 63
    const/4 v7, 0x1

    .line 64
    sget v8, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 65
    .line 66
    move-object v4, p0

    .line 67
    invoke-virtual/range {v3 .. v8}, Lcom/personal/sdk/FlowManage;->showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 68
    .line 69
    .line 70
    goto :goto_1

    .line 71
    :goto_0
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->Q:Landroid/widget/LinearLayout;

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    :goto_1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->app_adShowStatus:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Banner_Status:Ljava/lang/String;

    .line 89
    .line 90
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_2

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->T:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llBannerAd:I

    .line 111
    .line 112
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    check-cast v1, Lcom/facebook/ads/NativeAdLayout;

    .line 117
    .line 118
    invoke-virtual {v0, p0, v1}, Lcom/personal/sdk/FlowManage;->showOnResumeBannerAds(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;)V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    :cond_3
    :goto_2
    iget-object v0, v4, Lcom/livecricket/matchupdate/fastcricketscore/Activity/LiveStreamingListActivity;->T:Landroid/widget/LinearLayout;

    .line 123
    .line 124
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    return-void
.end method
