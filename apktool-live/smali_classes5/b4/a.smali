.class public final Lb4/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lb4/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    iget v0, p0, Lb4/a;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionViewActivity;->onBackPressed()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/PredictionListActivity;->onBackPressed()V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;

    .line 25
    .line 26
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/Activity/FantasyActivity;->onBackPressed()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :pswitch_2
    check-cast p1, Lv2/f;

    .line 31
    .line 32
    invoke-virtual {p1}, Lv2/f;->getItemData()Landroidx/appcompat/view/menu/MenuItemImpl;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iget-object v0, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Lv2/j;

    .line 39
    .line 40
    iget-object v1, v0, Lv2/j;->V:Lv2/h;

    .line 41
    .line 42
    iget-object v2, v0, Lv2/j;->U:Lv2/l;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    iget-object v1, v1, Lv2/h;->a:Landroidx/appcompat/view/menu/MenuBuilder;

    .line 46
    .line 47
    invoke-virtual {v1, p1, v2, v3}, Landroidx/appcompat/view/menu/MenuBuilder;->performItemAction(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/MenuPresenter;I)Z

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    invoke-interface {p1}, Landroid/view/MenuItem;->isCheckable()Z

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    if-eqz v2, :cond_1

    .line 58
    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    invoke-interface {p1}, Landroid/view/MenuItem;->isChecked()Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    :cond_0
    invoke-virtual {v0, p1}, Lv2/j;->setCheckedItem(Landroid/view/MenuItem;)V

    .line 68
    .line 69
    .line 70
    :cond_1
    return-void

    .line 71
    :pswitch_3
    check-cast p1, Lcom/google/android/material/internal/NavigationMenuItemView;

    .line 72
    .line 73
    iget-object v0, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Ls2/o;

    .line 76
    .line 77
    iget-object v1, v0, Ls2/o;->o:Ls2/q;

    .line 78
    .line 79
    const/4 v2, 0x1

    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    iput-boolean v2, v1, Ls2/q;->c:Z

    .line 83
    .line 84
    :cond_2
    invoke-virtual {p1}, Lcom/google/android/material/internal/NavigationMenuItemView;->getItemData()Landroidx/appcompat/view/menu/MenuItemImpl;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    iget-object v1, v0, Ls2/o;->m:Landroidx/appcompat/view/menu/MenuBuilder;

    .line 89
    .line 90
    const/4 v3, 0x0

    .line 91
    invoke-virtual {v1, p1, v0, v3}, Landroidx/appcompat/view/menu/MenuBuilder;->performItemAction(Landroid/view/MenuItem;Landroidx/appcompat/view/menu/MenuPresenter;I)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz p1, :cond_3

    .line 96
    .line 97
    invoke-virtual {p1}, Landroidx/appcompat/view/menu/MenuItemImpl;->isCheckable()Z

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    if-eqz v1, :cond_3

    .line 104
    .line 105
    iget-object v1, v0, Ls2/o;->o:Ls2/q;

    .line 106
    .line 107
    invoke-virtual {v1, p1}, Ls2/q;->b(Landroidx/appcompat/view/menu/MenuItemImpl;)V

    .line 108
    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    move v2, v3

    .line 112
    :goto_0
    iget-object p1, v0, Ls2/o;->o:Ls2/q;

    .line 113
    .line 114
    if-eqz p1, :cond_4

    .line 115
    .line 116
    iput-boolean v3, p1, Ls2/q;->c:Z

    .line 117
    .line 118
    :cond_4
    if-eqz v2, :cond_5

    .line 119
    .line 120
    invoke-virtual {v0, v3}, Ls2/o;->updateMenuView(Z)V

    .line 121
    .line 122
    .line 123
    :cond_5
    return-void

    .line 124
    :pswitch_4
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p1, Landroid/app/Dialog;

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 129
    .line 130
    .line 131
    return-void

    .line 132
    :pswitch_5
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 135
    .line 136
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->l:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 139
    .line 140
    .line 141
    move-result v0

    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    const-string v0, "Please choose your tournament..!!"

    .line 145
    .line 146
    const/4 v1, 0x0

    .line 147
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_6
    new-instance v0, La4/g;

    .line 156
    .line 157
    const/16 v1, 0x1b

    .line 158
    .line 159
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 160
    .line 161
    .line 162
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 163
    .line 164
    .line 165
    :goto_1
    return-void

    .line 166
    :pswitch_6
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 169
    .line 170
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->l:Ljava/lang/String;

    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-eqz v0, :cond_7

    .line 177
    .line 178
    const-string v0, "Please choose your player..!!"

    .line 179
    .line 180
    const/4 v1, 0x0

    .line 181
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 186
    .line 187
    .line 188
    goto :goto_2

    .line 189
    :cond_7
    new-instance v0, La4/g;

    .line 190
    .line 191
    const/16 v1, 0x1a

    .line 192
    .line 193
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 194
    .line 195
    .line 196
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 197
    .line 198
    .line 199
    :goto_2
    return-void

    .line 200
    :pswitch_7
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 201
    .line 202
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 203
    .line 204
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->showPrivacyPolicyLink(Landroid/content/Context;)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :pswitch_8
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;

    .line 211
    .line 212
    iget-object v0, p1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->l:Ljava/lang/String;

    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_8

    .line 219
    .line 220
    const-string v0, "Please choose your country..!!"

    .line 221
    .line 222
    const/4 v1, 0x0

    .line 223
    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 228
    .line 229
    .line 230
    goto :goto_3

    .line 231
    :cond_8
    new-instance v0, Ln4/a;

    .line 232
    .line 233
    const/4 v1, 0x1

    .line 234
    invoke-direct {v0, p1, v1}, Ln4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;I)V

    .line 235
    .line 236
    .line 237
    invoke-static {p1, v0}, Lcom/personal/sdk/FlowManage;->showInterstitialView(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;)V

    .line 238
    .line 239
    .line 240
    :goto_3
    return-void

    .line 241
    :pswitch_9
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 242
    .line 243
    check-cast p1, Lcom/google/android/material/datepicker/MaterialCalendar;

    .line 244
    .line 245
    iget v0, p1, Lcom/google/android/material/datepicker/MaterialCalendar;->o:I

    .line 246
    .line 247
    const/4 v1, 0x1

    .line 248
    const/4 v2, 0x2

    .line 249
    if-ne v0, v2, :cond_9

    .line 250
    .line 251
    invoke-virtual {p1, v1}, Lcom/google/android/material/datepicker/MaterialCalendar;->c(I)V

    .line 252
    .line 253
    .line 254
    iget-object v0, p1, Lcom/google/android/material/datepicker/MaterialCalendar;->r:Landroidx/recyclerview/widget/RecyclerView;

    .line 255
    .line 256
    sget v1, Lcom/google/android/material/R$string;->mtrl_picker_toggled_to_day_selection:I

    .line 257
    .line 258
    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 263
    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_9
    if-ne v0, v1, :cond_a

    .line 267
    .line 268
    invoke-virtual {p1, v2}, Lcom/google/android/material/datepicker/MaterialCalendar;->c(I)V

    .line 269
    .line 270
    .line 271
    iget-object v0, p1, Lcom/google/android/material/datepicker/MaterialCalendar;->q:Landroidx/recyclerview/widget/RecyclerView;

    .line 272
    .line 273
    sget v1, Lcom/google/android/material/R$string;->mtrl_picker_toggled_to_year_selection:I

    .line 274
    .line 275
    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    invoke-virtual {v0, p1}, Landroid/view/View;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 280
    .line 281
    .line 282
    :cond_a
    :goto_4
    return-void

    .line 283
    :pswitch_a
    iget-object p1, p0, Lb4/a;->k:Ljava/lang/Object;

    .line 284
    .line 285
    check-cast p1, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;

    .line 286
    .line 287
    invoke-virtual {p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/HomeCricActivity;->onBackPressed()V

    .line 288
    .line 289
    .line 290
    return-void

    .line 291
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
