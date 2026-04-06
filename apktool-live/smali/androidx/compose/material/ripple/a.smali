.class public final synthetic Landroidx/compose/material/ripple/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/compose/material/ripple/a;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/compose/material/ripple/a;->k:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Landroidx/compose/material/ripple/a;->j:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, p0, Landroidx/compose/material/ripple/a;->k:Ljava/lang/Object;

    .line 5
    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast v2, Lp5/c;

    .line 10
    .line 11
    invoke-static {v2}, Lp5/c;->a(Lp5/c;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :pswitch_0
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;

    .line 16
    .line 17
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SwipeScreenActivity;->s:I

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_1
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;

    .line 24
    .line 25
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity;->r:I

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :pswitch_2
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;

    .line 32
    .line 33
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectPlayersActivity;->r:I

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_3
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;

    .line 40
    .line 41
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Privacy_Policy_Activity;->u:I

    .line 42
    .line 43
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 44
    .line 45
    .line 46
    return-void

    .line 47
    :pswitch_4
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;

    .line 48
    .line 49
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/OneStartActivity;->m:I

    .line 50
    .line 51
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :pswitch_5
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;

    .line 56
    .line 57
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/InApp_Purchase_Activity;->m:I

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :pswitch_6
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;

    .line 64
    .line 65
    sget v0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Extra_Country;->r:I

    .line 66
    .line 67
    invoke-virtual {v2, v1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :pswitch_7
    check-cast v2, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;

    .line 72
    .line 73
    invoke-static {v2}, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;->r(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/Ad_SplashActivity;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :pswitch_8
    check-cast v2, Lcom/google/android/material/carousel/CarouselLayoutManager;

    .line 78
    .line 79
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$LayoutManager;->requestLayout()V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :pswitch_9
    check-cast v2, Lcom/google/android/material/textfield/TextInputLayout;

    .line 84
    .line 85
    iget-object v0, v2, Lcom/google/android/material/textfield/TextInputLayout;->n:Landroid/widget/EditText;

    .line 86
    .line 87
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_a
    check-cast v2, Lg3/l;

    .line 92
    .line 93
    iget-object v0, v2, Lg3/l;->h:Landroid/widget/AutoCompleteTextView;

    .line 94
    .line 95
    invoke-virtual {v0}, Landroid/widget/AutoCompleteTextView;->isPopupShowing()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    invoke-virtual {v2, v0}, Lg3/l;->s(Z)V

    .line 100
    .line 101
    .line 102
    iput-boolean v0, v2, Lg3/l;->m:Z

    .line 103
    .line 104
    return-void

    .line 105
    :pswitch_b
    check-cast v2, Lg3/d;

    .line 106
    .line 107
    invoke-virtual {v2, v1}, Lg3/d;->s(Z)V

    .line 108
    .line 109
    .line 110
    return-void

    .line 111
    :pswitch_c
    check-cast v2, Lcom/google/android/material/button/MaterialButton;

    .line 112
    .line 113
    invoke-static {v2}, Lcom/google/android/material/button/MaterialButton;->a(Lcom/google/android/material/button/MaterialButton;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_d
    check-cast v2, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;

    .line 118
    .line 119
    invoke-static {v2}, Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase$b;->a(Lcom/onesignal/notifications/activities/NotificationOpenedActivityBase;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_e
    check-cast v2, Lcom/onesignal/core/internal/purchases/impl/a;

    .line 124
    .line 125
    invoke-static {v2}, Lcom/onesignal/core/internal/purchases/impl/a;->a(Lcom/onesignal/core/internal/purchases/impl/a;)V

    .line 126
    .line 127
    .line 128
    return-void

    .line 129
    :pswitch_f
    check-cast v2, Lcom/onesignal/common/threading/c;

    .line 130
    .line 131
    invoke-static {v2}, Lcom/onesignal/core/internal/application/impl/a;->a(Lcom/onesignal/common/threading/c;)V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :pswitch_10
    check-cast v2, Lcom/google/firebase/installations/FirebaseInstallations;

    .line 136
    .line 137
    invoke-static {v2}, Lcom/google/firebase/installations/FirebaseInstallations;->d(Lcom/google/firebase/installations/FirebaseInstallations;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :pswitch_11
    check-cast v2, Lc3/d;

    .line 142
    .line 143
    const/4 v0, 0x0

    .line 144
    iput-boolean v0, v2, Lc3/d;->c:Z

    .line 145
    .line 146
    iget-object v0, v2, Lc3/d;->e:Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;

    .line 147
    .line 148
    check-cast v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;

    .line 149
    .line 150
    iget-object v3, v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->r:Landroidx/customview/widget/ViewDragHelper;

    .line 151
    .line 152
    if-eqz v3, :cond_0

    .line 153
    .line 154
    invoke-virtual {v3, v1}, Landroidx/customview/widget/ViewDragHelper;->continueSettling(Z)Z

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    if-eqz v1, :cond_0

    .line 159
    .line 160
    iget v0, v2, Lc3/d;->b:I

    .line 161
    .line 162
    invoke-virtual {v2, v0}, Lc3/d;->a(I)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_0
    iget v1, v0, Lcom/google/android/material/sidesheet/SideSheetBehavior;->q:I

    .line 167
    .line 168
    const/4 v3, 0x2

    .line 169
    if-ne v1, v3, :cond_1

    .line 170
    .line 171
    iget v1, v2, Lc3/d;->b:I

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Lcom/google/android/material/sidesheet/SideSheetBehavior;->f(I)V

    .line 174
    .line 175
    .line 176
    :cond_1
    :goto_0
    return-void

    .line 177
    :pswitch_12
    check-cast v2, Landroidx/work/CoroutineWorker;

    .line 178
    .line 179
    invoke-static {v2}, Landroidx/work/CoroutineWorker;->a(Landroidx/work/CoroutineWorker;)V

    .line 180
    .line 181
    .line 182
    return-void

    .line 183
    :pswitch_13
    check-cast v2, Landroidx/room/InvalidationTracker;

    .line 184
    .line 185
    invoke-virtual {v2}, Landroidx/room/InvalidationTracker;->onAutoCloseCallback$room_runtime_release()V

    .line 186
    .line 187
    .line 188
    return-void

    .line 189
    :pswitch_14
    check-cast v2, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;

    .line 190
    .line 191
    invoke-static {v2}, Landroidx/media3/exoplayer/source/ads/AdsMediaSource;->d(Landroidx/media3/exoplayer/source/ads/AdsMediaSource;)V

    .line 192
    .line 193
    .line 194
    return-void

    .line 195
    :pswitch_15
    check-cast v2, Landroidx/media3/exoplayer/analytics/DefaultAnalyticsCollector;

    .line 196
    .line 197
    invoke-static {v2}, Landroidx/media3/exoplayer/analytics/DefaultAnalyticsCollector;->R(Landroidx/media3/exoplayer/analytics/DefaultAnalyticsCollector;)V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :pswitch_16
    check-cast v2, Landroidx/fragment/app/Fragment;

    .line 202
    .line 203
    invoke-static {v2}, Landroidx/fragment/app/Fragment;->a(Landroidx/fragment/app/Fragment;)V

    .line 204
    .line 205
    .line 206
    return-void

    .line 207
    :pswitch_17
    check-cast v2, Ljava/util/ArrayList;

    .line 208
    .line 209
    invoke-static {v2}, Landroidx/fragment/app/DefaultSpecialEffectsController;->g(Ljava/util/ArrayList;)V

    .line 210
    .line 211
    .line 212
    return-void

    .line 213
    :pswitch_18
    check-cast v2, Landroidx/constraintlayout/helper/widget/Carousel;

    .line 214
    .line 215
    invoke-static {v2}, Landroidx/constraintlayout/helper/widget/Carousel;->a(Landroidx/constraintlayout/helper/widget/Carousel;)V

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :pswitch_19
    check-cast v2, Landroidx/compose/ui/text/input/TextInputServiceAndroid;

    .line 220
    .line 221
    invoke-static {v2}, Landroidx/compose/ui/text/input/TextInputServiceAndroid;->a(Landroidx/compose/ui/text/input/TextInputServiceAndroid;)V

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :pswitch_1a
    check-cast v2, Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;

    .line 226
    .line 227
    invoke-static {v2}, Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;->a(Landroidx/compose/ui/contentcapture/AndroidContentCaptureManager;)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :pswitch_1b
    check-cast v2, Ls9/a;

    .line 232
    .line 233
    invoke-static {v2}, Landroidx/compose/ui/Actual_androidKt;->a(Ls9/a;)V

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :pswitch_1c
    check-cast v2, Landroidx/compose/material/ripple/RippleHostView;

    .line 238
    .line 239
    invoke-static {v2}, Landroidx/compose/material/ripple/RippleHostView;->a(Landroidx/compose/material/ripple/RippleHostView;)V

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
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
