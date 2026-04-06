.class public final Lp4/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroid/widget/ImageView;

.field public final synthetic l:Landroid/widget/LinearLayout;

.field public final synthetic m:Landroid/widget/EditText;

.field public final synthetic n:Landroidx/cardview/widget/CardView;

.field public final synthetic o:Landroid/widget/TextView;

.field public final synthetic p:Landroid/widget/Button;

.field public final synthetic q:Landroid/widget/ImageView;

.field public final synthetic r:Landroid/widget/ImageView;

.field public final synthetic s:Landroid/widget/ImageView;

.field public final synthetic t:Landroid/widget/ImageView;

.field public final synthetic u:Landroid/widget/ImageView;


# direct methods
.method public synthetic constructor <init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/Button;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V
    .locals 0

    .line 1
    iput p12, p0, Lp4/e;->j:I

    iput-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    iput-object p2, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    iput-object p3, p0, Lp4/e;->m:Landroid/widget/EditText;

    iput-object p4, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    iput-object p5, p0, Lp4/e;->p:Landroid/widget/Button;

    iput-object p6, p0, Lp4/e;->o:Landroid/widget/TextView;

    iput-object p7, p0, Lp4/e;->q:Landroid/widget/ImageView;

    iput-object p8, p0, Lp4/e;->r:Landroid/widget/ImageView;

    iput-object p9, p0, Lp4/e;->s:Landroid/widget/ImageView;

    iput-object p10, p0, Lp4/e;->t:Landroid/widget/ImageView;

    iput-object p11, p0, Lp4/e;->u:Landroid/widget/ImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/EditText;Landroidx/cardview/widget/CardView;Landroid/widget/TextView;Landroid/widget/Button;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;I)V
    .locals 0

    .line 2
    iput p12, p0, Lp4/e;->j:I

    iput-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    iput-object p2, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    iput-object p3, p0, Lp4/e;->m:Landroid/widget/EditText;

    iput-object p4, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    iput-object p5, p0, Lp4/e;->o:Landroid/widget/TextView;

    iput-object p6, p0, Lp4/e;->p:Landroid/widget/Button;

    iput-object p7, p0, Lp4/e;->q:Landroid/widget/ImageView;

    iput-object p8, p0, Lp4/e;->r:Landroid/widget/ImageView;

    iput-object p9, p0, Lp4/e;->s:Landroid/widget/ImageView;

    iput-object p10, p0, Lp4/e;->t:Landroid/widget/ImageView;

    iput-object p11, p0, Lp4/e;->u:Landroid/widget/ImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget p1, p0, Lp4/e;->j:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    .line 7
    .line 8
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_rating_5:I

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lp4/e;->m:Landroid/widget/EditText;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lp4/e;->p:Landroid/widget/Button;

    .line 30
    .line 31
    const-string v1, "Submit"

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lp4/e;->o:Landroid/widget/TextView;

    .line 37
    .line 38
    const-string v1, "share your ideas on how we\ncan improve?"

    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    sget-boolean p1, Lp4/j;->c:Z

    .line 44
    .line 45
    if-nez p1, :cond_0

    .line 46
    .line 47
    const/4 p1, 0x1

    .line 48
    sput-boolean p1, Lp4/j;->c:Z

    .line 49
    .line 50
    sput-boolean p1, Lp4/j;->a:Z

    .line 51
    .line 52
    sput-boolean p1, Lp4/j;->b:Z

    .line 53
    .line 54
    iget-object p1, p0, Lp4/e;->q:Landroid/widget/ImageView;

    .line 55
    .line 56
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lp4/e;->r:Landroid/widget/ImageView;

    .line 62
    .line 63
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lp4/e;->s:Landroid/widget/ImageView;

    .line 69
    .line 70
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 73
    .line 74
    .line 75
    iget-object p1, p0, Lp4/e;->t:Landroid/widget/ImageView;

    .line 76
    .line 77
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 78
    .line 79
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_0
    sput-boolean v0, Lp4/j;->c:Z

    .line 84
    .line 85
    iget-object p1, p0, Lp4/e;->u:Landroid/widget/ImageView;

    .line 86
    .line 87
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 90
    .line 91
    .line 92
    :goto_0
    return-void

    .line 93
    :pswitch_0
    iget-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    .line 94
    .line 95
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_rating_4:I

    .line 96
    .line 97
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 98
    .line 99
    .line 100
    iget-object p1, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    .line 101
    .line 102
    const/4 v0, 0x0

    .line 103
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 104
    .line 105
    .line 106
    iget-object p1, p0, Lp4/e;->m:Landroid/widget/EditText;

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    .line 112
    .line 113
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    iget-object p1, p0, Lp4/e;->p:Landroid/widget/Button;

    .line 117
    .line 118
    const-string v1, "Submit"

    .line 119
    .line 120
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    iget-object p1, p0, Lp4/e;->o:Landroid/widget/TextView;

    .line 124
    .line 125
    const-string v1, "share your ideas on how we\ncan improve?"

    .line 126
    .line 127
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    sget-boolean p1, Lp4/j;->b:Z

    .line 131
    .line 132
    if-nez p1, :cond_1

    .line 133
    .line 134
    const/4 p1, 0x1

    .line 135
    sput-boolean p1, Lp4/j;->b:Z

    .line 136
    .line 137
    sput-boolean p1, Lp4/j;->a:Z

    .line 138
    .line 139
    iget-object p1, p0, Lp4/e;->q:Landroid/widget/ImageView;

    .line 140
    .line 141
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 144
    .line 145
    .line 146
    iget-object p1, p0, Lp4/e;->r:Landroid/widget/ImageView;

    .line 147
    .line 148
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 149
    .line 150
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lp4/e;->s:Landroid/widget/ImageView;

    .line 154
    .line 155
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_1
    sput-boolean v0, Lp4/j;->b:Z

    .line 162
    .line 163
    sput-boolean v0, Lp4/j;->c:Z

    .line 164
    .line 165
    iget-object p1, p0, Lp4/e;->t:Landroid/widget/ImageView;

    .line 166
    .line 167
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 168
    .line 169
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 170
    .line 171
    .line 172
    iget-object p1, p0, Lp4/e;->u:Landroid/widget/ImageView;

    .line 173
    .line 174
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 175
    .line 176
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 177
    .line 178
    .line 179
    :goto_1
    return-void

    .line 180
    :pswitch_1
    iget-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    .line 181
    .line 182
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_rating_3:I

    .line 183
    .line 184
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 185
    .line 186
    .line 187
    iget-object p1, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    .line 188
    .line 189
    const/4 v0, 0x0

    .line 190
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 191
    .line 192
    .line 193
    iget-object p1, p0, Lp4/e;->m:Landroid/widget/EditText;

    .line 194
    .line 195
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 196
    .line 197
    .line 198
    iget-object p1, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    .line 199
    .line 200
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 201
    .line 202
    .line 203
    iget-object p1, p0, Lp4/e;->p:Landroid/widget/Button;

    .line 204
    .line 205
    const-string v1, "Submit"

    .line 206
    .line 207
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lp4/e;->o:Landroid/widget/TextView;

    .line 211
    .line 212
    const-string v1, "share your ideas on how we\ncan improve?"

    .line 213
    .line 214
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 215
    .line 216
    .line 217
    sget-boolean p1, Lp4/j;->a:Z

    .line 218
    .line 219
    if-nez p1, :cond_2

    .line 220
    .line 221
    const/4 p1, 0x1

    .line 222
    sput-boolean p1, Lp4/j;->a:Z

    .line 223
    .line 224
    iget-object p1, p0, Lp4/e;->q:Landroid/widget/ImageView;

    .line 225
    .line 226
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 227
    .line 228
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 229
    .line 230
    .line 231
    iget-object p1, p0, Lp4/e;->r:Landroid/widget/ImageView;

    .line 232
    .line 233
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 234
    .line 235
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 236
    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_2
    sput-boolean v0, Lp4/j;->a:Z

    .line 240
    .line 241
    sput-boolean v0, Lp4/j;->b:Z

    .line 242
    .line 243
    sput-boolean v0, Lp4/j;->c:Z

    .line 244
    .line 245
    iget-object p1, p0, Lp4/e;->s:Landroid/widget/ImageView;

    .line 246
    .line 247
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 248
    .line 249
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 250
    .line 251
    .line 252
    iget-object p1, p0, Lp4/e;->t:Landroid/widget/ImageView;

    .line 253
    .line 254
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 255
    .line 256
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 257
    .line 258
    .line 259
    iget-object p1, p0, Lp4/e;->u:Landroid/widget/ImageView;

    .line 260
    .line 261
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 262
    .line 263
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 264
    .line 265
    .line 266
    :goto_2
    return-void

    .line 267
    :pswitch_2
    iget-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    .line 268
    .line 269
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_rating_2:I

    .line 270
    .line 271
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 272
    .line 273
    .line 274
    iget-object p1, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    .line 275
    .line 276
    const/16 v0, 0x8

    .line 277
    .line 278
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 279
    .line 280
    .line 281
    iget-object p1, p0, Lp4/e;->m:Landroid/widget/EditText;

    .line 282
    .line 283
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 284
    .line 285
    .line 286
    iget-object p1, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    .line 287
    .line 288
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    iget-object p1, p0, Lp4/e;->o:Landroid/widget/TextView;

    .line 292
    .line 293
    const-string v0, "Rate Your Experience With Us!"

    .line 294
    .line 295
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 296
    .line 297
    .line 298
    iget-object p1, p0, Lp4/e;->p:Landroid/widget/Button;

    .line 299
    .line 300
    const-string v0, "Submit"

    .line 301
    .line 302
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 303
    .line 304
    .line 305
    const/4 p1, 0x0

    .line 306
    sput-boolean p1, Lp4/j;->a:Z

    .line 307
    .line 308
    sput-boolean p1, Lp4/j;->b:Z

    .line 309
    .line 310
    sput-boolean p1, Lp4/j;->c:Z

    .line 311
    .line 312
    iget-object p1, p0, Lp4/e;->q:Landroid/widget/ImageView;

    .line 313
    .line 314
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 315
    .line 316
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 317
    .line 318
    .line 319
    iget-object p1, p0, Lp4/e;->r:Landroid/widget/ImageView;

    .line 320
    .line 321
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 322
    .line 323
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 324
    .line 325
    .line 326
    iget-object p1, p0, Lp4/e;->s:Landroid/widget/ImageView;

    .line 327
    .line 328
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 329
    .line 330
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 331
    .line 332
    .line 333
    iget-object p1, p0, Lp4/e;->t:Landroid/widget/ImageView;

    .line 334
    .line 335
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 336
    .line 337
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 338
    .line 339
    .line 340
    iget-object p1, p0, Lp4/e;->u:Landroid/widget/ImageView;

    .line 341
    .line 342
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_unselected:I

    .line 343
    .line 344
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 345
    .line 346
    .line 347
    return-void

    .line 348
    :pswitch_3
    iget-object p1, p0, Lp4/e;->k:Landroid/widget/ImageView;

    .line 349
    .line 350
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_rating_1:I

    .line 351
    .line 352
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 353
    .line 354
    .line 355
    iget-object p1, p0, Lp4/e;->l:Landroid/widget/LinearLayout;

    .line 356
    .line 357
    const/4 v0, 0x0

    .line 358
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 359
    .line 360
    .line 361
    iget-object p1, p0, Lp4/e;->m:Landroid/widget/EditText;

    .line 362
    .line 363
    const/16 v0, 0x8

    .line 364
    .line 365
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 366
    .line 367
    .line 368
    iget-object p1, p0, Lp4/e;->n:Landroidx/cardview/widget/CardView;

    .line 369
    .line 370
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 371
    .line 372
    .line 373
    iget-object p1, p0, Lp4/e;->o:Landroid/widget/TextView;

    .line 374
    .line 375
    const-string v0, "Excellent!\nThanks for loving Us!"

    .line 376
    .line 377
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 378
    .line 379
    .line 380
    iget-object p1, p0, Lp4/e;->p:Landroid/widget/Button;

    .line 381
    .line 382
    const-string v0, "Rate us"

    .line 383
    .line 384
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 385
    .line 386
    .line 387
    iget-object p1, p0, Lp4/e;->q:Landroid/widget/ImageView;

    .line 388
    .line 389
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 390
    .line 391
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 392
    .line 393
    .line 394
    iget-object p1, p0, Lp4/e;->r:Landroid/widget/ImageView;

    .line 395
    .line 396
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 397
    .line 398
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 399
    .line 400
    .line 401
    iget-object p1, p0, Lp4/e;->s:Landroid/widget/ImageView;

    .line 402
    .line 403
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 404
    .line 405
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 406
    .line 407
    .line 408
    iget-object p1, p0, Lp4/e;->t:Landroid/widget/ImageView;

    .line 409
    .line 410
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 411
    .line 412
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 413
    .line 414
    .line 415
    iget-object p1, p0, Lp4/e;->u:Landroid/widget/ImageView;

    .line 416
    .line 417
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ad_star_selected:I

    .line 418
    .line 419
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 420
    .line 421
    .line 422
    const/4 p1, 0x1

    .line 423
    sput-boolean p1, Lp4/j;->a:Z

    .line 424
    .line 425
    sput-boolean p1, Lp4/j;->b:Z

    .line 426
    .line 427
    sput-boolean p1, Lp4/j;->c:Z

    .line 428
    .line 429
    return-void

    .line 430
    nop

    .line 431
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
