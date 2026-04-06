.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;
.super Landroid/app/Activity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static final synthetic s:I


# instance fields
.field public j:Landroidx/viewpager/widget/ViewPager;

.field public final k:[I

.field public final l:[Ljava/lang/String;

.field public final m:[Ljava/lang/String;

.field public n:Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

.field public o:Landroid/widget/TextView;

.field public p:Landroid/widget/TextView;

.field public q:I

.field public r:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_img1:I

    .line 5
    .line 6
    sget v1, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_img2:I

    .line 7
    .line 8
    sget v2, Lcom/livecricket/matchupdate/fastcricketscore/R$drawable;->ic_ad_img3:I

    .line 9
    .line 10
    filled-new-array {v0, v1, v2}, [I

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->k:[I

    .line 15
    .line 16
    const-string v0, "With our app, you\u2019re always in the know\nabout sports scores and match\ninformation"

    .line 17
    .line 18
    const-string v1, "Engage with the electrifying world of sports\nthrough our app, offering an experience\nyou won\u2019t forget."

    .line 19
    .line 20
    const-string v2, "Stay connected to the game with our real-\ntime sports score app, offering the latest\nupdates from matches worldwide."

    .line 21
    .line 22
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->l:[Ljava/lang/String;

    .line 27
    .line 28
    const-string v0, "Live sports score tracking"

    .line 29
    .line 30
    const-string v1, "Real time sports score updates"

    .line 31
    .line 32
    const-string v2, "Welcome to the sports score"

    .line 33
    .line 34
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->m:[Ljava/lang/String;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->q:I

    .line 42
    .line 43
    const-string v0, "0"

    .line 44
    .line 45
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->r:Ljava/lang/String;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final onBackPressed()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->r:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "1"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->finishAffinity()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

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
    const/16 v1, 0x1c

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
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$layout;->ad_activity_swipe_screen:I

    .line 62
    .line 63
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setContentView(I)V

    .line 64
    .line 65
    .line 66
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_container:I

    .line 71
    .line 72
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    move-object v2, p1

    .line 77
    check-cast v2, Lcom/facebook/ads/NativeAdLayout;

    .line 78
    .line 79
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->native_space_img:I

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    move-object v3, p1

    .line 86
    check-cast v3, Landroid/widget/ImageView;

    .line 87
    .line 88
    const/4 v4, 0x0

    .line 89
    sget v5, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 90
    .line 91
    move-object v1, p0

    .line 92
    invoke-virtual/range {v0 .. v5}, Lcom/personal/sdk/FlowManage;->showNativeView(Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    if-eqz p1, :cond_0

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    const-string v0, "isSwip"

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->r:Ljava/lang/String;

    .line 120
    .line 121
    :cond_0
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->innerguidePager:I

    .line 122
    .line 123
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 128
    .line 129
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 130
    .line 131
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->dots_indicator:I

    .line 132
    .line 133
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    check-cast p1, Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

    .line 138
    .line 139
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->n:Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

    .line 140
    .line 141
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tv_continue:I

    .line 142
    .line 143
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    check-cast p1, Landroid/widget/TextView;

    .line 148
    .line 149
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->o:Landroid/widget/TextView;

    .line 150
    .line 151
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvSkip:I

    .line 152
    .line 153
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    check-cast p1, Landroid/widget/TextView;

    .line 158
    .line 159
    iput-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->p:Landroid/widget/TextView;

    .line 160
    .line 161
    new-instance p1, Lo4/a;

    .line 162
    .line 163
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->l:[Ljava/lang/String;

    .line 164
    .line 165
    iget-object v2, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->m:[Ljava/lang/String;

    .line 166
    .line 167
    iget-object v3, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->k:[I

    .line 168
    .line 169
    invoke-direct {p1, p0, v3, v0, v2}, Lo4/a;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;[I[Ljava/lang/String;[Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 173
    .line 174
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Landroidx/viewpager/widget/PagerAdapter;)V

    .line 175
    .line 176
    .line 177
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 178
    .line 179
    const/4 v0, 0x0

    .line 180
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 181
    .line 182
    .line 183
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->n:Lcom/tbuonomo/viewpagerdotsindicator/DotsIndicator;

    .line 184
    .line 185
    iget-object v0, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 186
    .line 187
    invoke-virtual {p1, v0}, Lcom/tbuonomo/viewpagerdotsindicator/a;->setViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 188
    .line 189
    .line 190
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->j:Landroidx/viewpager/widget/ViewPager;

    .line 191
    .line 192
    new-instance v0, Ln4/l;

    .line 193
    .line 194
    invoke-direct {v0, p0}, Ln4/l;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;)V

    .line 198
    .line 199
    .line 200
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->o:Landroid/widget/TextView;

    .line 201
    .line 202
    new-instance v0, Ln4/m;

    .line 203
    .line 204
    const/4 v2, 0x0

    .line 205
    invoke-direct {v0, p0, v2}, Ln4/m;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;I)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 209
    .line 210
    .line 211
    iget-object p1, v1, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->p:Landroid/widget/TextView;

    .line 212
    .line 213
    new-instance v0, Ln4/m;

    .line 214
    .line 215
    const/4 v2, 0x1

    .line 216
    invoke-direct {v0, p0, v2}, Ln4/m;-><init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 220
    .line 221
    .line 222
    return-void
.end method

.method public final onResume()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/app/Activity;->onResume()V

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
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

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
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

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
