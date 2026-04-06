.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic m:I


# instance fields
.field public j:Z

.field public k:Lcom/airbnb/lottie/LottieAnimationView;

.field public l:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->j:Z

    .line 6
    .line 7
    return-void
.end method

.method public static r(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V
    .locals 11

    .line 1
    new-instance v6, Lcom/google/android/material/bottomsheet/e;

    .line 2
    .line 3
    sget v0, Lcom/personal/sdk/R$style;->AD_CustomBottomSheetDialogTheme:I

    .line 4
    .line 5
    invoke-direct {v6, p0, v0}, Lcom/google/android/material/bottomsheet/e;-><init>(Landroid/content/Context;I)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Landroid/view/WindowManager$LayoutParams;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/view/WindowManager$LayoutParams;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v6}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v2}, Landroid/view/WindowManager$LayoutParams;->copyFrom(Landroid/view/WindowManager$LayoutParams;)I

    .line 22
    .line 23
    .line 24
    const/4 v2, -0x1

    .line 25
    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->width:I

    .line 26
    .line 27
    const/4 v2, -0x2

    .line 28
    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 29
    .line 30
    sget v2, Lcom/personal/sdk/R$style;->AD_DialogAnimation:I

    .line 31
    .line 32
    iput v2, v0, Landroid/view/WindowManager$LayoutParams;->windowAnimations:I

    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    invoke-virtual {v6, v0}, Lcom/google/android/material/bottomsheet/e;->setCancelable(Z)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6, v0}, Lcom/google/android/material/bottomsheet/e;->setCancelable(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v6}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    const v3, 0x106000d

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v3}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 56
    .line 57
    .line 58
    iget-object v2, v6, Lcom/google/android/material/bottomsheet/e;->j:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 59
    .line 60
    if-nez v2, :cond_0

    .line 61
    .line 62
    invoke-virtual {v6}, Lcom/google/android/material/bottomsheet/e;->d()V

    .line 63
    .line 64
    .line 65
    :cond_0
    iget-object v2, v6, Lcom/google/android/material/bottomsheet/e;->j:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 66
    .line 67
    const/4 v3, 0x3

    .line 68
    invoke-virtual {v2, v3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->q(I)V

    .line 69
    .line 70
    .line 71
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ad_exit_dialog:I

    .line 72
    .line 73
    invoke-virtual {v6, v2}, Lcom/google/android/material/bottomsheet/e;->setContentView(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    if-nez v2, :cond_1

    .line 81
    .line 82
    invoke-virtual {v6}, Landroid/app/Dialog;->show()V

    .line 83
    .line 84
    .line 85
    :cond_1
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvExit:I

    .line 86
    .line 87
    invoke-virtual {v6, v2}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    move-object v7, v2

    .line 92
    check-cast v7, Landroid/widget/TextView;

    .line 93
    .line 94
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->btn_exit:I

    .line 95
    .line 96
    invoke-virtual {v6, v2}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v2

    .line 100
    move-object v8, v2

    .line 101
    check-cast v8, Landroid/widget/TextView;

    .line 102
    .line 103
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->no:I

    .line 104
    .line 105
    invoke-virtual {v6, v2}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    move-object v9, v2

    .line 110
    check-cast v9, Landroid/widget/TextView;

    .line 111
    .line 112
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llExit1:I

    .line 113
    .line 114
    invoke-virtual {v6, v2}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    check-cast v2, Landroid/widget/LinearLayout;

    .line 119
    .line 120
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llExit:I

    .line 121
    .line 122
    invoke-virtual {v6, v3}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 123
    .line 124
    .line 125
    move-result-object v3

    .line 126
    check-cast v3, Landroid/widget/LinearLayout;

    .line 127
    .line 128
    const/16 v4, 0x8

    .line 129
    .line 130
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 131
    .line 132
    .line 133
    const/4 v5, 0x0

    .line 134
    invoke-virtual {v3, v5}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    sget-object v10, Lcom/personal/sdk/AdConstValue;->Exit_Dialog_Ads_Status:Ljava/lang/String;

    .line 138
    .line 139
    invoke-static {v10, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 140
    .line 141
    .line 142
    move-result-object v10

    .line 143
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 144
    .line 145
    .line 146
    move-result v10

    .line 147
    if-ne v10, v0, :cond_3

    .line 148
    .line 149
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Native_Banner_OnCreate_Resume_Status:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v2, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 156
    .line 157
    .line 158
    move-result v2

    .line 159
    if-ne v2, v0, :cond_2

    .line 160
    .line 161
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 166
    .line 167
    invoke-virtual {v6, v2}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 172
    .line 173
    sget v3, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 174
    .line 175
    invoke-virtual {v6, v3}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    check-cast v3, Landroid/widget/ImageView;

    .line 180
    .line 181
    const/4 v4, 0x0

    .line 182
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 183
    .line 184
    move-object v1, p0

    .line 185
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showOnResumeNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 186
    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_2
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 194
    .line 195
    invoke-virtual {v6, v1}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    move-object v2, v1

    .line 200
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 201
    .line 202
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 203
    .line 204
    invoke-virtual {v6, v1}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 205
    .line 206
    .line 207
    move-result-object v1

    .line 208
    move-object v3, v1

    .line 209
    check-cast v3, Landroid/widget/ImageView;

    .line 210
    .line 211
    const/4 v4, 0x0

    .line 212
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 213
    .line 214
    move-object v1, p0

    .line 215
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 216
    .line 217
    .line 218
    goto :goto_0

    .line 219
    :cond_3
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Exit_Dialog_Ads_Status:Ljava/lang/String;

    .line 220
    .line 221
    invoke-static {v0, v5}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 222
    .line 223
    .line 224
    move-result-object v0

    .line 225
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 226
    .line 227
    .line 228
    move-result v0

    .line 229
    const/4 v10, 0x2

    .line 230
    if-ne v0, v10, :cond_4

    .line 231
    .line 232
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 233
    .line 234
    invoke-virtual {v6, v0}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 235
    .line 236
    .line 237
    move-result-object v0

    .line 238
    check-cast v0, Lcom/facebook/ads/NativeAdLayout;

    .line 239
    .line 240
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 241
    .line 242
    invoke-virtual {v6, v2}, Landroidx/appcompat/app/AppCompatDialog;->findViewById(I)Landroid/view/View;

    .line 243
    .line 244
    .line 245
    move-result-object v2

    .line 246
    check-cast v2, Landroid/widget/ImageView;

    .line 247
    .line 248
    sget v3, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 249
    .line 250
    invoke-static {p0, v0, v2, v5, v3}, Lcom/personal/sdk/FlowManage;->showMoreAppsCustomNativeAd(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 251
    .line 252
    .line 253
    goto :goto_0

    .line 254
    :cond_4
    invoke-virtual {v2, v5}, Landroid/view/View;->setVisibility(I)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 258
    .line 259
    .line 260
    :goto_0
    new-instance v0, Ln4/e;

    .line 261
    .line 262
    const/4 v2, 0x0

    .line 263
    invoke-direct {v0, v6, p0, v2}, Ln4/e;-><init>(Lcom/google/android/material/bottomsheet/e;Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v8, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 267
    .line 268
    .line 269
    new-instance v0, Le2/e;

    .line 270
    .line 271
    const/4 v2, 0x1

    .line 272
    invoke-direct {v0, v6, v2}, Le2/e;-><init>(Lcom/google/android/material/bottomsheet/e;I)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v9, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 276
    .line 277
    .line 278
    new-instance v0, Ln4/e;

    .line 279
    .line 280
    invoke-direct {v0, v6, p0, v2}, Ln4/e;-><init>(Lcom/google/android/material/bottomsheet/e;Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v7, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 284
    .line 285
    .line 286
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->j:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isPlayStoreRateDialogCheck:Ljava/lang/String;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->j:Z

    .line 16
    .line 17
    sget-object v1, Lcom/personal/sdk/AdConstValue;->isPlayStoreRateDialogCheck:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {v1, v0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putBoolean(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    new-instance v0, La4/g;

    .line 23
    .line 24
    const/16 v1, 0x17

    .line 25
    .line 26
    invoke-direct {v0, p0, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v1, p0

    .line 37
    :goto_0
    new-instance v2, Ld0/c;

    .line 38
    .line 39
    new-instance v3, Lk3/h;

    .line 40
    .line 41
    invoke-direct {v3, v1}, Lk3/h;-><init>(Landroid/content/Context;)V

    .line 42
    .line 43
    .line 44
    invoke-direct {v2, v3}, Ld0/c;-><init>(Lk3/h;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ld0/c;->q()Lcom/google/android/gms/tasks/Task;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    new-instance v3, Ll0/h;

    .line 52
    .line 53
    const/16 v4, 0x8

    .line 54
    .line 55
    invoke-direct {v3, v2, p0, v0, v4}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, v3}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_1
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->s()V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :cond_2
    invoke-static {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->r(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V

    .line 67
    .line 68
    .line 69
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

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
    invoke-virtual {p0}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$color;->status_bar_color:I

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
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v0, Landroidx/compose/material/ripple/a;

    .line 52
    .line 53
    const/16 v1, 0x18

    .line 54
    .line 55
    invoke-direct {v0, p0, v1}, Landroidx/compose/material/ripple/a;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 59
    .line 60
    .line 61
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->activity_one_start:I

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lp4/c;->b(Landroid/app/Activity;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    move-object v2, p1

    .line 80
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 81
    .line 82
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    move-object v3, p1

    .line 89
    check-cast v3, Landroid/widget/ImageView;

    .line 90
    .line 91
    const/4 v4, 0x1

    .line 92
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 93
    .line 94
    move-object v1, p0

    .line 95
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 96
    .line 97
    .line 98
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivAnimationAd:I

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/airbnb/lottie/LottieAnimationView;

    .line 105
    .line 106
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->k:Lcom/airbnb/lottie/LottieAnimationView;

    .line 107
    .line 108
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->llAnimationAd:I

    .line 109
    .line 110
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 115
    .line 116
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->l:Landroid/widget/RelativeLayout;

    .line 117
    .line 118
    sget-object p1, Lcom/personal/sdk/AdConstValue;->InApp_Purchase_Status:Ljava/lang/String;

    .line 119
    .line 120
    const-string v0, "0"

    .line 121
    .line 122
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    const-string v0, "1"

    .line 127
    .line 128
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eqz p1, :cond_0

    .line 133
    .line 134
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->l:Landroid/widget/RelativeLayout;

    .line 135
    .line 136
    const/4 v0, 0x0

    .line 137
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_0
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->l:Landroid/widget/RelativeLayout;

    .line 142
    .line 143
    const/4 v0, 0x4

    .line 144
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 145
    .line 146
    .line 147
    :goto_0
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->k:Lcom/airbnb/lottie/LottieAnimationView;

    .line 148
    .line 149
    new-instance v0, Ln4/d;

    .line 150
    .line 151
    const/4 v2, 0x0

    .line 152
    invoke-direct {v0, p0, v2}, Ln4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 156
    .line 157
    .line 158
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivStart:I

    .line 159
    .line 160
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object p1

    .line 164
    new-instance v0, Ln4/d;

    .line 165
    .line 166
    const/4 v2, 0x1

    .line 167
    invoke-direct {v0, p0, v2}, Ln4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 171
    .line 172
    .line 173
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivRate:I

    .line 174
    .line 175
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    new-instance v0, Ln4/d;

    .line 180
    .line 181
    const/4 v2, 0x2

    .line 182
    invoke-direct {v0, p0, v2}, Ln4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 186
    .line 187
    .line 188
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivPrivacy:I

    .line 189
    .line 190
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    new-instance v0, Ln4/d;

    .line 195
    .line 196
    const/4 v2, 0x3

    .line 197
    invoke-direct {v0, p0, v2}, Ln4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 201
    .line 202
    .line 203
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->ivShare:I

    .line 204
    .line 205
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    new-instance v0, Ln4/d;

    .line 210
    .line 211
    const/4 v2, 0x4

    .line 212
    invoke-direct {v0, p0, v2}, Ln4/d;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 216
    .line 217
    .line 218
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
    const/4 v4, 0x1

    .line 27
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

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

.method public final s()V
    .locals 4

    .line 1
    sget-object v0, Lcom/personal/sdk/AdConstValue;->RatingDialog_Count:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/personal/sdk/AdConstValue;->isRateDialogCheck:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getBoolean(Ljava/lang/String;Z)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    iput-boolean v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->j:Z

    .line 24
    .line 25
    sget-object v0, Lcom/personal/sdk/AdConstValue;->RatingDialog_Count:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    sget-object v3, Lcom/personal/sdk/AdConstValue;->App_RatingDialogCurrentCount:Ljava/lang/String;

    .line 36
    .line 37
    invoke-static {v3, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-lez v3, :cond_0

    .line 46
    .line 47
    rem-int v0, v3, v0

    .line 48
    .line 49
    if-nez v0, :cond_0

    .line 50
    .line 51
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_RatingDialogCurrentCount:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 58
    .line 59
    .line 60
    invoke-static {p0}, Lp4/j;->b(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    .line 62
    .line 63
    :catch_0
    return-void

    .line 64
    :cond_0
    add-int/2addr v3, v2

    .line 65
    sget-object v0, Lcom/personal/sdk/AdConstValue;->App_RatingDialogCurrentCount:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v0, v1}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/X_Utils/AppSharedPref;->putInteger(Ljava/lang/String;Ljava/lang/Integer;)V

    .line 72
    .line 73
    .line 74
    invoke-static {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->r(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    iput-boolean v2, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->j:Z

    .line 79
    .line 80
    invoke-static {p0}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->r(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method
