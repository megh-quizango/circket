.class public Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private ImgClose:Landroid/widget/LinearLayout;

.field private browseUrl:Ljava/lang/String;

.field private isCountDown:Z

.field private isCountDownFinish:Z

.field private isMoveToNext:Z

.field private ivClose:Landroid/widget/ImageView;

.field private llClose:Landroid/widget/LinearLayout;

.field private rlClose:Landroid/widget/RelativeLayout;

.field private textViewTimer:Landroid/widget/TextView;

.field private webView:Landroid/webkit/WebView;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->browseUrl:Ljava/lang/String;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDown:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDownFinish:Z

    .line 12
    .line 13
    iput-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 14
    .line 15
    return-void
.end method

.method public static synthetic access$000(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/LinearLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->ImgClose:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->startCountdown()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$200(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->closeAd()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$302(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDown:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$402(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDownFinish:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic access$500(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->textViewTimer:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->ivClose:Landroid/widget/ImageView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$700(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/RelativeLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->rlClose:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/LinearLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->llClose:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method private closeAd()V
    .locals 4

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDownFinish:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_Countdown:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void

    .line 20
    :catch_0
    move-exception v0

    .line 21
    goto :goto_2

    .line 22
    :cond_1
    :goto_0
    iget-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 23
    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    sput v1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 29
    .line 30
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 31
    .line 32
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 33
    .line 34
    sput-boolean v1, Lcom/personal/sdk/MyFileApp;->visibleCustomView:Z

    .line 35
    .line 36
    sget-object v0, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-interface {v0}, Lcom/personal/sdk/MyCallback;->callbackCall()V

    .line 42
    .line 43
    .line 44
    sput-object v1, Lcom/personal/sdk/FlowManage;->myCallback1:Lcom/personal/sdk/MyCallback;

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_2
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 48
    .line 49
    if-eqz v0, :cond_5

    .line 50
    .line 51
    invoke-static {p0}, Lcom/personal/sdk/r0;->b(Landroid/content/Context;)V

    .line 52
    .line 53
    .line 54
    sget-object v0, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 55
    .line 56
    invoke-interface {v0}, Lcom/personal/sdk/getDataListner;->onSuccess()Lcom/personal/sdk/MyCallback;

    .line 57
    .line 58
    .line 59
    sput-object v1, Lcom/personal/sdk/BaseSplashActivity;->mmyCallback1:Lcom/personal/sdk/getDataListner;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    invoke-static {}, Lcom/personal/sdk/FlowManage;->getMyCustomView()Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 63
    .line 64
    .line 65
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    const-string v1, "browseUrl"

    .line 67
    .line 68
    const-class v2, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 69
    .line 70
    if-eqz v0, :cond_4

    .line 71
    .line 72
    :try_start_1
    new-instance v3, Landroid/content/Intent;

    .line 73
    .line 74
    invoke-direct {v3, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    new-instance v0, Landroid/content/Intent;

    .line 90
    .line 91
    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 92
    .line 93
    .line 94
    iget-object v2, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->browseUrl:Ljava/lang/String;

    .line 95
    .line 96
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 101
    .line 102
    .line 103
    :cond_5
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 104
    .line 105
    .line 106
    return-void

    .line 107
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 108
    .line 109
    .line 110
    return-void
.end method

.method private initView()V
    .locals 6

    .line 1
    const-string v0, "FFFFFF"

    .line 2
    .line 3
    const-string v1, "000000"

    .line 4
    .line 5
    const-string v2, "#"

    .line 6
    .line 7
    :try_start_0
    sget v3, Lcom/personal/sdk/R$id;->ImgClose:I

    .line 8
    .line 9
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    check-cast v3, Landroid/widget/LinearLayout;

    .line 14
    .line 15
    iput-object v3, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->ImgClose:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    sget v3, Lcom/personal/sdk/R$id;->webView:I

    .line 18
    .line 19
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    check-cast v3, Landroid/webkit/WebView;

    .line 24
    .line 25
    iput-object v3, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->webView:Landroid/webkit/WebView;

    .line 26
    .line 27
    sget v3, Lcom/personal/sdk/R$id;->textViewTimer:I

    .line 28
    .line 29
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object v3, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->textViewTimer:Landroid/widget/TextView;

    .line 36
    .line 37
    sget v3, Lcom/personal/sdk/R$id;->ivClose:I

    .line 38
    .line 39
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/widget/ImageView;

    .line 44
    .line 45
    iput-object v3, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->ivClose:Landroid/widget/ImageView;

    .line 46
    .line 47
    sget v3, Lcom/personal/sdk/R$id;->llClose:I

    .line 48
    .line 49
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Landroid/widget/LinearLayout;

    .line 54
    .line 55
    iput-object v3, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->llClose:Landroid/widget/LinearLayout;

    .line 56
    .line 57
    sget v3, Lcom/personal/sdk/R$id;->rlClose:I

    .line 58
    .line 59
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object v3

    .line 63
    check-cast v3, Landroid/widget/RelativeLayout;

    .line 64
    .line 65
    iput-object v3, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->rlClose:Landroid/widget/RelativeLayout;

    .line 66
    .line 67
    new-instance v3, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    sget-object v4, Lcom/personal/sdk/AdConstValue;->Qureca_Background_Color:Ljava/lang/String;

    .line 73
    .line 74
    invoke-static {v4, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    invoke-static {v3}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    sget v4, Lcom/personal/sdk/R$id;->tvAd:I

    .line 94
    .line 95
    invoke-virtual {p0, v4}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Landroid/widget/TextView;

    .line 100
    .line 101
    invoke-virtual {v4, v3}, Landroid/view/View;->setBackgroundTintList(Landroid/content/res/ColorStateList;)V

    .line 102
    .line 103
    .line 104
    sget v3, Lcom/personal/sdk/R$id;->Card1:I

    .line 105
    .line 106
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    check-cast v3, Landroidx/cardview/widget/CardView;

    .line 111
    .line 112
    new-instance v4, Ljava/lang/StringBuilder;

    .line 113
    .line 114
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    sget-object v5, Lcom/personal/sdk/AdConstValue;->Qureca_Background_Color:Ljava/lang/String;

    .line 118
    .line 119
    invoke-static {v5, v0}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    invoke-virtual {v3, v0}, Landroidx/cardview/widget/CardView;->setCardBackgroundColor(I)V

    .line 135
    .line 136
    .line 137
    sget v0, Lcom/personal/sdk/R$id;->tvAd:I

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Landroid/widget/TextView;

    .line 144
    .line 145
    new-instance v3, Ljava/lang/StringBuilder;

    .line 146
    .line 147
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    sget-object v4, Lcom/personal/sdk/AdConstValue;->Qureca_Text_Color:Ljava/lang/String;

    .line 151
    .line 152
    invoke-static {v4, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v4

    .line 156
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v3

    .line 163
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    move-result v3

    .line 167
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 168
    .line 169
    .line 170
    sget v0, Lcom/personal/sdk/R$id;->textViewTimer:I

    .line 171
    .line 172
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    check-cast v0, Landroid/widget/TextView;

    .line 177
    .line 178
    new-instance v3, Ljava/lang/StringBuilder;

    .line 179
    .line 180
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    sget-object v4, Lcom/personal/sdk/AdConstValue;->Qureca_Text_Color:Ljava/lang/String;

    .line 184
    .line 185
    invoke-static {v4, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v4

    .line 189
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 201
    .line 202
    .line 203
    sget v0, Lcom/personal/sdk/R$id;->tvSkip:I

    .line 204
    .line 205
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    check-cast v0, Landroid/widget/TextView;

    .line 210
    .line 211
    new-instance v3, Ljava/lang/StringBuilder;

    .line 212
    .line 213
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    sget-object v4, Lcom/personal/sdk/AdConstValue;->Qureca_Text_Color:Ljava/lang/String;

    .line 217
    .line 218
    invoke-static {v4, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 223
    .line 224
    .line 225
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 234
    .line 235
    .line 236
    sget v0, Lcom/personal/sdk/R$id;->ivClose:I

    .line 237
    .line 238
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    check-cast v0, Landroid/widget/ImageView;

    .line 243
    .line 244
    new-instance v3, Ljava/lang/StringBuilder;

    .line 245
    .line 246
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    sget-object v2, Lcom/personal/sdk/AdConstValue;->Qureca_Text_Color:Ljava/lang/String;

    .line 250
    .line 251
    invoke-static {v2, v1}, Lcom/personal/sdk/Ad_SharedPref;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 267
    .line 268
    invoke-virtual {v0, v1, v2}, Landroid/widget/ImageView;->setColorFilter(ILandroid/graphics/PorterDuff$Mode;)V

    .line 269
    .line 270
    .line 271
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_Countdown:Ljava/lang/String;

    .line 272
    .line 273
    const/4 v1, 0x0

    .line 274
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 275
    .line 276
    .line 277
    move-result-object v0

    .line 278
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 279
    .line 280
    .line 281
    move-result v0

    .line 282
    const/16 v2, 0x8

    .line 283
    .line 284
    if-eqz v0, :cond_0

    .line 285
    .line 286
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->rlClose:Landroid/widget/RelativeLayout;

    .line 287
    .line 288
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 289
    .line 290
    .line 291
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->llClose:Landroid/widget/LinearLayout;

    .line 292
    .line 293
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 294
    .line 295
    .line 296
    goto :goto_0

    .line 297
    :catch_0
    move-exception v0

    .line 298
    goto/16 :goto_3

    .line 299
    .line 300
    :cond_0
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->rlClose:Landroid/widget/RelativeLayout;

    .line 301
    .line 302
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 303
    .line 304
    .line 305
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->llClose:Landroid/widget/LinearLayout;

    .line 306
    .line 307
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 308
    .line 309
    .line 310
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    const/4 v2, 0x1

    .line 319
    if-eqz v0, :cond_3

    .line 320
    .line 321
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    const-string v3, "browseUrl"

    .line 330
    .line 331
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v0

    .line 335
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->browseUrl:Ljava/lang/String;

    .line 336
    .line 337
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_PageShowCount:Ljava/lang/String;

    .line 338
    .line 339
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    if-eqz v0, :cond_2

    .line 348
    .line 349
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_PageShowCount:Ljava/lang/String;

    .line 350
    .line 351
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 352
    .line 353
    .line 354
    move-result-object v0

    .line 355
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    sget v3, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 360
    .line 361
    if-ne v0, v3, :cond_1

    .line 362
    .line 363
    sput v1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 364
    .line 365
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 366
    .line 367
    goto :goto_1

    .line 368
    :cond_1
    add-int/2addr v3, v2

    .line 369
    sput v3, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 370
    .line 371
    iput-boolean v1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 372
    .line 373
    goto :goto_1

    .line 374
    :cond_2
    sput v1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 375
    .line 376
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 377
    .line 378
    :goto_1
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->webView:Landroid/webkit/WebView;

    .line 379
    .line 380
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    .line 381
    .line 382
    .line 383
    move-result-object v0

    .line 384
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 385
    .line 386
    .line 387
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setUseWideViewPort(Z)V

    .line 388
    .line 389
    .line 390
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setLoadWithOverviewMode(Z)V

    .line 391
    .line 392
    .line 393
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setBuiltInZoomControls(Z)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v0, v1}, Landroid/webkit/WebSettings;->setDisplayZoomControls(Z)V

    .line 397
    .line 398
    .line 399
    invoke-virtual {v0, v2}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 400
    .line 401
    .line 402
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->webView:Landroid/webkit/WebView;

    .line 403
    .line 404
    new-instance v1, Landroid/webkit/WebViewClient;

    .line 405
    .line 406
    invoke-direct {v1}, Landroid/webkit/WebViewClient;-><init>()V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 410
    .line 411
    .line 412
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->webView:Landroid/webkit/WebView;

    .line 413
    .line 414
    iget-object v1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->browseUrl:Ljava/lang/String;

    .line 415
    .line 416
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 417
    .line 418
    .line 419
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->webView:Landroid/webkit/WebView;

    .line 420
    .line 421
    new-instance v1, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;

    .line 422
    .line 423
    invoke-direct {v1, p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;-><init>(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v0, v1}, Landroid/webkit/WebView;->setWebChromeClient(Landroid/webkit/WebChromeClient;)V

    .line 427
    .line 428
    .line 429
    goto :goto_2

    .line 430
    :cond_3
    sput v1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->isCountDownTime:I

    .line 431
    .line 432
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isMoveToNext:Z

    .line 433
    .line 434
    iput-boolean v2, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDownFinish:Z

    .line 435
    .line 436
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->closeAd()V

    .line 437
    .line 438
    .line 439
    :goto_2
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->ImgClose:Landroid/widget/LinearLayout;

    .line 440
    .line 441
    new-instance v1, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$2;

    .line 442
    .line 443
    invoke-direct {v1, p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$2;-><init>(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 447
    .line 448
    .line 449
    return-void

    .line 450
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 451
    .line 452
    .line 453
    return-void
.end method

.method private startCountdown()V
    .locals 9

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDown:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->isCountDownFinish:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_Countdown:Ljava/lang/String;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->ivClose:Landroid/widget/ImageView;

    .line 23
    .line 24
    const/16 v2, 0x8

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->textViewTimer:Landroid/widget/TextView;

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->rlClose:Landroid/widget/RelativeLayout;

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->llClose:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 42
    .line 43
    .line 44
    new-instance v3, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;

    .line 45
    .line 46
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_Countdown:Ljava/lang/String;

    .line 47
    .line 48
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    mul-int/lit16 v0, v0, 0x3e8

    .line 57
    .line 58
    int-to-long v5, v0

    .line 59
    const-wide/16 v7, 0x3e8

    .line 60
    .line 61
    move-object v4, p0

    .line 62
    invoke-direct/range {v3 .. v8}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;-><init>(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;JJ)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v3}, Landroid/os/CountDownTimer;->start()Landroid/os/CountDownTimer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :catch_0
    move-exception v0

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    return-void

    .line 72
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 73
    .line 74
    .line 75
    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->closeAd()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Landroid/app/Activity;->requestWindowFeature(I)Z

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/16 v1, 0x400

    .line 13
    .line 14
    invoke-virtual {v0, v1, v1}, Landroid/view/Window;->setFlags(II)V

    .line 15
    .line 16
    .line 17
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 18
    .line 19
    const/16 v1, 0x1a

    .line 20
    .line 21
    if-ge v0, v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    sget p1, Lcom/personal/sdk/R$layout;->activity_web_view_custom_ad:I

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 29
    .line 30
    .line 31
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->initView()V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public onDestroy()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    :try_start_0
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    return-void

    .line 8
    :catch_0
    move-exception v0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
