.class public final Lcom/personal/sdk/e1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lcom/google/android/gms/ads/nativead/NativeAd$OnNativeAdLoadedListener;


# instance fields
.field public final synthetic a:Landroid/widget/ImageView;

.field public final synthetic b:I

.field public final synthetic c:Landroid/app/Activity;

.field public final synthetic d:Lcom/facebook/ads/NativeAdLayout;

.field public final synthetic e:Z

.field public final synthetic f:Lcom/personal/sdk/FlowManage;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/FlowManage;Landroid/app/Activity;Lcom/facebook/ads/NativeAdLayout;Landroid/widget/ImageView;ZI)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/e1;->f:Lcom/personal/sdk/FlowManage;

    .line 2
    .line 3
    iput-object p4, p0, Lcom/personal/sdk/e1;->a:Landroid/widget/ImageView;

    .line 4
    .line 5
    iput p6, p0, Lcom/personal/sdk/e1;->b:I

    .line 6
    .line 7
    iput-object p2, p0, Lcom/personal/sdk/e1;->c:Landroid/app/Activity;

    .line 8
    .line 9
    iput-object p3, p0, Lcom/personal/sdk/e1;->d:Lcom/facebook/ads/NativeAdLayout;

    .line 10
    .line 11
    iput-boolean p5, p0, Lcom/personal/sdk/e1;->e:Z

    .line 12
    .line 13
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onNativeAdLoaded(Lcom/google/android/gms/ads/nativead/NativeAd;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-boolean v0, Lcom/personal/sdk/FlowManage;->isNativeOrRectangleAdAlternative:Z

    .line 3
    .line 4
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 5
    .line 6
    iget-object v1, p0, Lcom/personal/sdk/e1;->a:Landroid/widget/ImageView;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_BIG:I

    .line 16
    .line 17
    const/4 v2, -0x1

    .line 18
    iget v3, p0, Lcom/personal/sdk/e1;->b:I

    .line 19
    .line 20
    iget-object v4, p0, Lcom/personal/sdk/e1;->d:Lcom/facebook/ads/NativeAdLayout;

    .line 21
    .line 22
    iget-object v5, p0, Lcom/personal/sdk/e1;->c:Landroid/app/Activity;

    .line 23
    .line 24
    if-ne v3, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v5}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    .line 31
    .line 32
    invoke-virtual {v1, v6, v4, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/LinearLayout;

    .line 37
    .line 38
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 39
    .line 40
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 49
    .line 50
    sget v6, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 51
    .line 52
    mul-int/2addr v5, v6

    .line 53
    div-int/lit8 v5, v5, 0x64

    .line 54
    .line 55
    invoke-direct {v1, v2, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_MEDIUM:I

    .line 63
    .line 64
    if-ne v3, v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v5}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_admob_medium_native:I

    .line 71
    .line 72
    invoke-virtual {v1, v2, v4, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, Landroid/widget/LinearLayout;

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_2
    sget v1, Lcom/personal/sdk/FlowManage;->NATIVE_SMALL:I

    .line 80
    .line 81
    if-ne v3, v1, :cond_3

    .line 82
    .line 83
    invoke-virtual {v5}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    sget v2, Lcom/personal/sdk/R$layout;->ad_layout_admob_small_native:I

    .line 88
    .line 89
    invoke-virtual {v1, v2, v4, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroid/widget/LinearLayout;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-virtual {v5}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    sget v6, Lcom/personal/sdk/R$layout;->ad_layout_admob_big_native:I

    .line 101
    .line 102
    invoke-virtual {v1, v6, v4, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    check-cast v0, Landroid/widget/LinearLayout;

    .line 107
    .line 108
    new-instance v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 109
    .line 110
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    iget v5, v5, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 119
    .line 120
    sget v6, Lcom/personal/sdk/FlowManage;->isNativeHeight:I

    .line 121
    .line 122
    mul-int/2addr v5, v6

    .line 123
    div-int/lit8 v5, v5, 0x64

    .line 124
    .line 125
    invoke-direct {v1, v2, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 129
    .line 130
    .line 131
    :goto_0
    sget v1, Lcom/personal/sdk/R$id;->adview_card:I

    .line 132
    .line 133
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Landroidx/cardview/widget/CardView;

    .line 138
    .line 139
    new-instance v2, Ljava/lang/StringBuilder;

    .line 140
    .line 141
    const-string v5, "#"

    .line 142
    .line 143
    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    sget-object v5, Lcom/personal/sdk/AdConstValue;->app_nativeBGColor:Ljava/lang/String;

    .line 147
    .line 148
    const-string v6, "FFFFFF"

    .line 149
    .line 150
    invoke-static {v5, v6}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v2

    .line 161
    invoke-static {v2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    invoke-virtual {v1, v2}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 166
    .line 167
    .line 168
    sget v1, Lcom/personal/sdk/R$id;->adview:I

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    check-cast v1, Lcom/google/android/gms/ads/nativead/NativeAdView;

    .line 175
    .line 176
    iget-boolean v2, p0, Lcom/personal/sdk/e1;->e:Z

    .line 177
    .line 178
    iget-object v5, p0, Lcom/personal/sdk/e1;->f:Lcom/personal/sdk/FlowManage;

    .line 179
    .line 180
    invoke-static {v5, p1, v1, v2, v3}, Lcom/personal/sdk/FlowManage;->access$900(Lcom/personal/sdk/FlowManage;Lcom/google/android/gms/ads/nativead/NativeAd;Lcom/google/android/gms/ads/nativead/NativeAdView;ZI)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v4, v0}, Lcom/facebook/ads/internal/api/AdComponentFrameLayout;->addView(Landroid/view/View;)V

    .line 187
    .line 188
    .line 189
    const-string p1, "showing"

    .line 190
    .line 191
    sput-object p1, Lcom/personal/sdk/FlowManage;->isNativeLoading:Ljava/lang/String;

    .line 192
    .line 193
    const/4 p1, 0x0

    .line 194
    sput-object p1, Lcom/personal/sdk/FlowManage;->preloadNative:Lcom/google/android/gms/ads/nativead/NativeAd;

    .line 195
    .line 196
    return-void
.end method
