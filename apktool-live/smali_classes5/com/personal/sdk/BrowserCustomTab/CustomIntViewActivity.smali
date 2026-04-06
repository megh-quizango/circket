.class public Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

.field public static isCountDownTime:I

.field public static myCallback:Lcom/personal/sdk/MyCallback;

.field public static myCallback1:Lcom/personal/sdk/getDataListner;


# instance fields
.field private ImgClose:Landroid/widget/LinearLayout;

.field private intImage:Landroid/widget/ImageView;

.field private int_bg:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static closeAd(Landroid/app/Activity;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isInterstitialAdsShowing:Z

    .line 3
    .line 4
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->myCallback:Lcom/personal/sdk/MyCallback;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0}, Lcom/personal/sdk/MyCallback;->callbackCall()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    sput-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->myCallback:Lcom/personal/sdk/MyCallback;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->myCallback1:Lcom/personal/sdk/getDataListner;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-interface {v0}, Lcom/personal/sdk/getDataListner;->onSuccess()Lcom/personal/sdk/MyCallback;

    .line 20
    .line 21
    .line 22
    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :catch_0
    move-exception p0

    .line 27
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public static newIntent(Landroid/app/Activity;Lcom/personal/sdk/MyCallback;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V
    .locals 1

    .line 1
    :try_start_0
    sput-object p2, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 2
    sput-object p1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->myCallback:Lcom/personal/sdk/MyCallback;

    .line 3
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_Inter_Redirect:Ljava/lang/String;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    .line 4
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_WebView_Redirect:Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string p2, "browseUrl"

    if-ne p1, v0, :cond_0

    .line 5
    :try_start_1
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void

    .line 6
    :cond_0
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void

    .line 7
    :cond_1
    new-instance p1, Landroid/content/Intent;

    const-class p2, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 8
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public static newIntent(Landroid/app/Activity;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V
    .locals 1

    .line 9
    :try_start_0
    sput-object p2, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 10
    sput-object p1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->myCallback1:Lcom/personal/sdk/getDataListner;

    .line 11
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_Inter_Redirect:Ljava/lang/String;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    .line 12
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_WebView_Redirect:Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string p2, "browseUrl"

    if-ne p1, v0, :cond_0

    .line 13
    :try_start_1
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void

    .line 14
    :cond_0
    new-instance p1, Landroid/content/Intent;

    const-class v0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void

    .line 15
    :cond_1
    new-instance p1, Landroid/content/Intent;

    const-class p2, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public static showQurecaLink(Landroid/app/Activity;)V
    .locals 4

    .line 1
    const-string v0, "market://details?id="

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 4
    .line 5
    invoke-virtual {v1}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "http"

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    new-instance v1, Landroid/content/Intent;

    .line 28
    .line 29
    const-string v2, "android.intent.action.VIEW"

    .line 30
    .line 31
    new-instance v3, Ljava/lang/StringBuilder;

    .line 32
    .line 33
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-direct {v1, v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0, v1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catch_0
    move-exception p0

    .line 61
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 62
    .line 63
    .line 64
    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 3

    .line 1
    :try_start_0
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_Link_Showing:Ljava/lang/String;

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
    if-ne v0, v2, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_Inter_Redirect:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_WebView_Redirect:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    const-string v1, "browseUrl"

    .line 38
    .line 39
    if-ne v0, v2, :cond_0

    .line 40
    .line 41
    :try_start_1
    new-instance v0, Landroid/content/Intent;

    .line 42
    .line 43
    const-class v2, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 44
    .line 45
    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 49
    .line 50
    invoke-virtual {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception v0

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 65
    .line 66
    const-class v2, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 67
    .line 68
    invoke-direct {v0, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 69
    .line 70
    .line 71
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_1
    invoke-static {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->closeAd(Landroid/app/Activity;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 93
    .line 94
    .line 95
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
    sget p1, Lcom/personal/sdk/R$layout;->ad_custom_inter:I

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    sget-object p1, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 32
    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    :try_start_1
    sget p1, Lcom/personal/sdk/R$id;->int_bg:I

    .line 36
    .line 37
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 42
    .line 43
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->int_bg:Landroid/widget/RelativeLayout;

    .line 44
    .line 45
    sget p1, Lcom/personal/sdk/R$id;->intImage:I

    .line 46
    .line 47
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Landroid/widget/ImageView;

    .line 52
    .line 53
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->intImage:Landroid/widget/ImageView;

    .line 54
    .line 55
    sget p1, Lcom/personal/sdk/R$id;->ImgClose:I

    .line 56
    .line 57
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroid/widget/LinearLayout;

    .line 62
    .line 63
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->ImgClose:Landroid/widget/LinearLayout;

    .line 64
    .line 65
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->get_C_interstitial_image()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    sget-object v0, Ll0/p;->a:Ll0/o;

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Lcom/bumptech/glide/m;

    .line 90
    .line 91
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->intImage:Landroid/widget/ImageView;

    .line 92
    .line 93
    invoke-virtual {p1, v0}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 94
    .line 95
    .line 96
    sget p1, Lcom/personal/sdk/R$id;->int_bg:I

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    new-instance v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity$1;

    .line 103
    .line 104
    invoke-direct {v0, p0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity$1;-><init>(Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 108
    .line 109
    .line 110
    sget p1, Lcom/personal/sdk/R$id;->ImgClose:I

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    new-instance v0, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity$2;

    .line 117
    .line 118
    invoke-direct {v0, p0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity$2;-><init>(Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 122
    .line 123
    .line 124
    return-void

    .line 125
    :catch_0
    :try_start_2
    invoke-static {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->closeAd(Landroid/app/Activity;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :catch_1
    move-exception p1

    .line 130
    goto :goto_0

    .line 131
    :cond_1
    invoke-static {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomIntViewActivity;->closeAd(Landroid/app/Activity;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 136
    .line 137
    .line 138
    :goto_1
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
