.class public final Lb4/n;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lretrofit2/Callback;
.implements Lcom/personal/sdk/MyCallback;


# instance fields
.field public final synthetic j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public callbackCall()V
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onFailure(Lretrofit2/Call;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lb4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 2
    .line 3
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 4
    .line 5
    iget-object p2, p2, Lq4/b;->m:Landroidx/appcompat/widget/AppCompatImageView;

    .line 6
    .line 7
    const/16 v0, 0x8

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 13
    .line 14
    iget-object p1, p1, Lq4/b;->n:Landroid/widget/LinearLayout;

    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onResponse(Lretrofit2/Call;Lretrofit2/Response;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lb4/n;->j:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;

    .line 2
    .line 3
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 4
    .line 5
    iget-object v0, v0, Lq4/b;->m:Landroidx/appcompat/widget/AppCompatImageView;

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2}, Lretrofit2/Response;->isSuccessful()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v2, 0x0

    .line 17
    if-eqz v0, :cond_f

    .line 18
    .line 19
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    goto/16 :goto_b

    .line 26
    .line 27
    :cond_0
    invoke-virtual {p2}, Lretrofit2/Response;->body()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    check-cast p2, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;

    .line 32
    .line 33
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->getStandings()Ljava/util/ArrayList;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-eqz v0, :cond_e

    .line 38
    .line 39
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->getStandings()Ljava/util/ArrayList;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_e

    .line 48
    .line 49
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 50
    .line 51
    iget-object v0, v0, Lq4/b;->p:Landroid/widget/LinearLayout;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 57
    .line 58
    iget-object v0, v0, Lq4/b;->o:Landroid/widget/LinearLayout;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->getStandingsFlag()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 68
    .line 69
    iget-object v3, v3, Lq4/b;->u:Landroidx/appcompat/widget/AppCompatTextView;

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasPlayed()Ljava/lang/Boolean;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_1

    .line 80
    .line 81
    move v4, v2

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    move v4, v1

    .line 84
    :goto_0
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 85
    .line 86
    .line 87
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 88
    .line 89
    iget-object v3, v3, Lq4/b;->z:Landroidx/appcompat/widget/AppCompatTextView;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasWon()Ljava/lang/Boolean;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 96
    .line 97
    .line 98
    move-result v4

    .line 99
    if-eqz v4, :cond_2

    .line 100
    .line 101
    move v4, v2

    .line 102
    goto :goto_1

    .line 103
    :cond_2
    move v4, v1

    .line 104
    :goto_1
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 108
    .line 109
    iget-object v3, v3, Lq4/b;->t:Landroidx/appcompat/widget/AppCompatTextView;

    .line 110
    .line 111
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasLost()Ljava/lang/Boolean;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-eqz v4, :cond_3

    .line 120
    .line 121
    move v4, v2

    .line 122
    goto :goto_2

    .line 123
    :cond_3
    move v4, v1

    .line 124
    :goto_2
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 128
    .line 129
    iget-object v3, v3, Lq4/b;->y:Landroidx/appcompat/widget/AppCompatTextView;

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasTied()Ljava/lang/Boolean;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    if-eqz v4, :cond_4

    .line 140
    .line 141
    move v4, v2

    .line 142
    goto :goto_3

    .line 143
    :cond_4
    move v4, v1

    .line 144
    :goto_3
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 145
    .line 146
    .line 147
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 148
    .line 149
    iget-object v3, v3, Lq4/b;->s:Landroidx/appcompat/widget/AppCompatTextView;

    .line 150
    .line 151
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasDrawn()Ljava/lang/Boolean;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 156
    .line 157
    .line 158
    move-result v4

    .line 159
    if-eqz v4, :cond_5

    .line 160
    .line 161
    move v4, v2

    .line 162
    goto :goto_4

    .line 163
    :cond_5
    move v4, v1

    .line 164
    :goto_4
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 165
    .line 166
    .line 167
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 168
    .line 169
    iget-object v3, v3, Lq4/b;->w:Landroidx/appcompat/widget/AppCompatTextView;

    .line 170
    .line 171
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasNoResult()Ljava/lang/Boolean;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-eqz v4, :cond_6

    .line 180
    .line 181
    move v4, v2

    .line 182
    goto :goto_5

    .line 183
    :cond_6
    move v4, v1

    .line 184
    :goto_5
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 185
    .line 186
    .line 187
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 188
    .line 189
    iget-object v3, v3, Lq4/b;->r:Landroidx/appcompat/widget/AppCompatTextView;

    .line 190
    .line 191
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasBonus()Ljava/lang/Boolean;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 196
    .line 197
    .line 198
    move-result v4

    .line 199
    if-eqz v4, :cond_7

    .line 200
    .line 201
    move v4, v2

    .line 202
    goto :goto_6

    .line 203
    :cond_7
    move v4, v1

    .line 204
    :goto_6
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 205
    .line 206
    .line 207
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 208
    .line 209
    iget-object v3, v3, Lq4/b;->x:Landroidx/appcompat/widget/AppCompatTextView;

    .line 210
    .line 211
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasPoints()Ljava/lang/Boolean;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 216
    .line 217
    .line 218
    move-result v4

    .line 219
    if-eqz v4, :cond_8

    .line 220
    .line 221
    move v4, v2

    .line 222
    goto :goto_7

    .line 223
    :cond_8
    move v4, v1

    .line 224
    :goto_7
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 225
    .line 226
    .line 227
    iget-object v3, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 228
    .line 229
    iget-object v3, v3, Lq4/b;->v:Landroidx/appcompat/widget/AppCompatTextView;

    .line 230
    .line 231
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->getHasNetRunRate()Ljava/lang/Boolean;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 236
    .line 237
    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_9

    .line 240
    .line 241
    move v1, v2

    .line 242
    :cond_9
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 243
    .line 244
    .line 245
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->o:Lh4/c;

    .line 246
    .line 247
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->getStandings()Ljava/util/ArrayList;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 252
    .line 253
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 257
    .line 258
    .line 259
    move-result v3

    .line 260
    move v4, v2

    .line 261
    :goto_8
    if-ge v4, v3, :cond_b

    .line 262
    .line 263
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    move-result-object v5

    .line 267
    add-int/lit8 v4, v4, 0x1

    .line 268
    .line 269
    check-cast v5, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;

    .line 270
    .line 271
    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getGroupingKey()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v6

    .line 275
    invoke-virtual {v1, v6}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 276
    .line 277
    .line 278
    move-result v7

    .line 279
    if-nez v7, :cond_a

    .line 280
    .line 281
    new-instance v7, Ljava/util/ArrayList;

    .line 282
    .line 283
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v1, v6, v7}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 287
    .line 288
    .line 289
    :cond_a
    invoke-virtual {v1, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v6

    .line 293
    check-cast v6, Ljava/util/ArrayList;

    .line 294
    .line 295
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 296
    .line 297
    .line 298
    goto :goto_8

    .line 299
    :cond_b
    new-instance v0, Ljava/util/ArrayList;

    .line 300
    .line 301
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 302
    .line 303
    .line 304
    move-result-object v1

    .line 305
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 306
    .line 307
    .line 308
    new-instance v1, Lb4/m;

    .line 309
    .line 310
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 311
    .line 312
    .line 313
    invoke-static {v1}, Ljava/util/Comparator;->comparing(Ljava/util/function/Function;)Ljava/util/Comparator;

    .line 314
    .line 315
    .line 316
    move-result-object v1

    .line 317
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 318
    .line 319
    .line 320
    new-instance v1, Ljava/util/LinkedHashMap;

    .line 321
    .line 322
    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 326
    .line 327
    .line 328
    move-result v3

    .line 329
    :goto_9
    if-ge v2, v3, :cond_c

    .line 330
    .line 331
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    add-int/lit8 v2, v2, 0x1

    .line 336
    .line 337
    check-cast v4, Ljava/util/Map$Entry;

    .line 338
    .line 339
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v5

    .line 343
    check-cast v5, Ljava/lang/String;

    .line 344
    .line 345
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    check-cast v4, Ljava/util/ArrayList;

    .line 350
    .line 351
    invoke-virtual {v1, v5, v4}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_c
    new-instance v0, Ljava/util/ArrayList;

    .line 356
    .line 357
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 361
    .line 362
    .line 363
    move-result-object v1

    .line 364
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    :goto_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    if-eqz v2, :cond_d

    .line 373
    .line 374
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 375
    .line 376
    .line 377
    move-result-object v2

    .line 378
    check-cast v2, Ljava/util/Map$Entry;

    .line 379
    .line 380
    new-instance v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;

    .line 381
    .line 382
    invoke-direct {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;-><init>()V

    .line 383
    .line 384
    .line 385
    const/4 v4, 0x1

    .line 386
    invoke-virtual {v3, v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->setGroup(Z)V

    .line 387
    .line 388
    .line 389
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 390
    .line 391
    .line 392
    move-result-object v4

    .line 393
    check-cast v4, Ljava/lang/String;

    .line 394
    .line 395
    invoke-virtual {v3, v4}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->setGroupName(Ljava/lang/String;)V

    .line 396
    .line 397
    .line 398
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 399
    .line 400
    .line 401
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 402
    .line 403
    .line 404
    move-result-object v2

    .line 405
    check-cast v2, Ljava/util/Collection;

    .line 406
    .line 407
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 408
    .line 409
    .line 410
    goto :goto_a

    .line 411
    :cond_d
    invoke-virtual {p2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsMain;->getStandingsFlag()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 412
    .line 413
    .line 414
    move-result-object p2

    .line 415
    iput-object p2, p1, Lh4/c;->b:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;

    .line 416
    .line 417
    iput-object v0, p1, Lh4/c;->a:Ljava/util/ArrayList;

    .line 418
    .line 419
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView$Adapter;->notifyDataSetChanged()V

    .line 420
    .line 421
    .line 422
    return-void

    .line 423
    :cond_e
    iget-object p2, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 424
    .line 425
    iget-object p2, p2, Lq4/b;->p:Landroid/widget/LinearLayout;

    .line 426
    .line 427
    invoke-virtual {p2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 428
    .line 429
    .line 430
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 431
    .line 432
    iget-object p1, p1, Lq4/b;->o:Landroid/widget/LinearLayout;

    .line 433
    .line 434
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 435
    .line 436
    .line 437
    return-void

    .line 438
    :cond_f
    :goto_b
    iget-object p1, p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/StandingsActivity;->r:Lq4/b;

    .line 439
    .line 440
    iget-object p1, p1, Lq4/b;->n:Landroid/widget/LinearLayout;

    .line 441
    .line 442
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 443
    .line 444
    .line 445
    return-void
.end method
