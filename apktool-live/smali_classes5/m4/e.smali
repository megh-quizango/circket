.class public final synthetic Lm4/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;

.field public final synthetic l:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;II)V
    .locals 0

    .line 1
    iput p4, p0, Lm4/e;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lm4/e;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;

    .line 4
    .line 5
    iput-object p2, p0, Lm4/e;->l:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

    .line 6
    .line 7
    iput p3, p0, Lm4/e;->m:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lm4/e;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lm4/e;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;

    .line 7
    .line 8
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;->a:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 9
    .line 10
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 11
    .line 12
    iget-object v1, v1, Lq4/d;->z:Landroidx/appcompat/widget/AppCompatTextView;

    .line 13
    .line 14
    iget-object v2, p0, Lm4/e;->l:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    iget v4, p0, Lm4/e;->m:I

    .line 21
    .line 22
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 27
    .line 28
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getPlayerId()Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getSecondPlayerIsOnStrike()Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-static {v3, v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->c(Ljava/lang/Integer;Ljava/lang/Boolean;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 48
    .line 49
    iget-object v1, v1, Lq4/d;->B:Landroidx/appcompat/widget/AppCompatTextView;

    .line 50
    .line 51
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 60
    .line 61
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getRunsScored()Ljava/lang/Integer;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 73
    .line 74
    iget-object v1, v1, Lq4/d;->x:Landroidx/appcompat/widget/AppCompatTextView;

    .line 75
    .line 76
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 85
    .line 86
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getBallsFaced()Ljava/lang/Integer;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 98
    .line 99
    iget-object v1, v1, Lq4/d;->t:Landroidx/appcompat/widget/AppCompatTextView;

    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getFoursScored()Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 120
    .line 121
    .line 122
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 123
    .line 124
    iget-object v1, v1, Lq4/d;->v:Landroidx/appcompat/widget/AppCompatTextView;

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 127
    .line 128
    .line 129
    move-result-object v3

    .line 130
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 135
    .line 136
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getSixesScored()Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v3

    .line 144
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 148
    .line 149
    iget-object v0, v0, Lq4/d;->D:Landroidx/appcompat/widget/AppCompatTextView;

    .line 150
    .line 151
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 160
    .line 161
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getStrikeRate()Ljava/lang/Double;

    .line 162
    .line 163
    .line 164
    move-result-object v1

    .line 165
    invoke-virtual {v1}, Ljava/lang/Double;->toString()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :pswitch_0
    iget-object v0, p0, Lm4/e;->k:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;

    .line 174
    .line 175
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary$a;->a:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;

    .line 176
    .line 177
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 178
    .line 179
    iget-object v1, v1, Lq4/d;->y:Landroidx/appcompat/widget/AppCompatTextView;

    .line 180
    .line 181
    iget-object v2, p0, Lm4/e;->l:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;

    .line 182
    .line 183
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 184
    .line 185
    .line 186
    move-result-object v3

    .line 187
    iget v4, p0, Lm4/e;->m:I

    .line 188
    .line 189
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 190
    .line 191
    .line 192
    move-result-object v3

    .line 193
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 194
    .line 195
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getPlayerId()Ljava/lang/Integer;

    .line 196
    .line 197
    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-virtual {v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Partnership;->getFirstPlayerIsOnStrike()Ljava/lang/Boolean;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    invoke-static {v3, v5}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->c(Ljava/lang/Integer;Ljava/lang/Boolean;)Ljava/lang/String;

    .line 208
    .line 209
    .line 210
    move-result-object v3

    .line 211
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 212
    .line 213
    .line 214
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 215
    .line 216
    iget-object v1, v1, Lq4/d;->A:Landroidx/appcompat/widget/AppCompatTextView;

    .line 217
    .line 218
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 219
    .line 220
    .line 221
    move-result-object v3

    .line 222
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v3

    .line 226
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 227
    .line 228
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getRunsScored()Ljava/lang/Integer;

    .line 229
    .line 230
    .line 231
    move-result-object v3

    .line 232
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 237
    .line 238
    .line 239
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 240
    .line 241
    iget-object v1, v1, Lq4/d;->w:Landroidx/appcompat/widget/AppCompatTextView;

    .line 242
    .line 243
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 244
    .line 245
    .line 246
    move-result-object v3

    .line 247
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v3

    .line 251
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 252
    .line 253
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getBallsFaced()Ljava/lang/Integer;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v3

    .line 261
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 262
    .line 263
    .line 264
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 265
    .line 266
    iget-object v1, v1, Lq4/d;->s:Landroidx/appcompat/widget/AppCompatTextView;

    .line 267
    .line 268
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 277
    .line 278
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getFoursScored()Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v3

    .line 282
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v3

    .line 286
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 287
    .line 288
    .line 289
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 290
    .line 291
    iget-object v1, v1, Lq4/d;->u:Landroidx/appcompat/widget/AppCompatTextView;

    .line 292
    .line 293
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 298
    .line 299
    .line 300
    move-result-object v3

    .line 301
    check-cast v3, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 302
    .line 303
    invoke-virtual {v3}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getSixesScored()Ljava/lang/Integer;

    .line 304
    .line 305
    .line 306
    move-result-object v3

    .line 307
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 312
    .line 313
    .line 314
    iget-object v0, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Fragment/summary/FragmentSummary;->m:Lq4/d;

    .line 315
    .line 316
    iget-object v0, v0, Lq4/d;->C:Landroidx/appcompat/widget/AppCompatTextView;

    .line 317
    .line 318
    invoke-virtual {v2}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Inning;->getBatsmen()Ljava/util/ArrayList;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    check-cast v1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;

    .line 327
    .line 328
    invoke-virtual {v1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->getStrikeRate()Ljava/lang/Double;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-virtual {v1}, Ljava/lang/Double;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v1

    .line 336
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 337
    .line 338
    .line 339
    return-void

    .line 340
    nop

    .line 341
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
