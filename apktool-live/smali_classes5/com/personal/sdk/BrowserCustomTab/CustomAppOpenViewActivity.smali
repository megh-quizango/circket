.class public Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# static fields
.field public static activity:Landroid/app/Activity;

.field private static callback:Ljava/lang/Boolean;

.field public static customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

.field public static myCallback:Lcom/personal/sdk/MyCallback;

.field private static myCallback1:Lcom/personal/sdk/getDataListner;


# instance fields
.field private ResentAdShowing:I

.field private appOpenImg:Landroid/widget/ImageView;

.field private appOpen_bg:Landroid/widget/LinearLayout;

.field private iv_myapp_logo:Landroid/widget/ImageView;

.field private ll_continue_app:Landroid/widget/LinearLayout;

.field private txt_myapp_name:Landroid/widget/TextView;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    .line 3
    sput-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->callback:Ljava/lang/Boolean;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->ResentAdShowing:I

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic access$000(Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->closeAd()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private closeAd()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z

    .line 3
    .line 4
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->visibleCustomView:Z

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->ResentAdShowing:I

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->callback:Ljava/lang/Boolean;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->myCallback1:Lcom/personal/sdk/getDataListner;

    .line 23
    .line 24
    invoke-interface {v0}, Lcom/personal/sdk/getDataListner;->onSuccess()Lcom/personal/sdk/MyCallback;

    .line 25
    .line 26
    .line 27
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 28
    .line 29
    sput-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->callback:Ljava/lang/Boolean;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catch_0
    move-exception v0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->myCallback:Lcom/personal/sdk/MyCallback;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-interface {v0}, Lcom/personal/sdk/MyCallback;->callbackCall()V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x0

    .line 42
    sput-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->myCallback:Lcom/personal/sdk/MyCallback;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    :cond_1
    return-void

    .line 45
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public static newIntent(Landroid/app/Activity;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;I)V
    .locals 2

    .line 11
    :try_start_0
    sput-object p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->activity:Landroid/app/Activity;

    .line 12
    sput-object p1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 13
    new-instance p1, Landroid/content/Intent;

    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->activity:Landroid/app/Activity;

    const-class v1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "ResentAdShowing"

    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public static newIntent(Landroid/app/Activity;Ljava/lang/Boolean;Lcom/personal/sdk/getDataListner;Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;)V
    .locals 1

    .line 1
    :try_start_0
    sput-object p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->activity:Landroid/app/Activity;

    .line 2
    sput-object p3, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 3
    sput-object p2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->myCallback1:Lcom/personal/sdk/getDataListner;

    .line 4
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sput-object p1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->callback:Ljava/lang/Boolean;

    .line 5
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_AppOpen_Redirect:Ljava/lang/String;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/4 p3, 0x1

    if-ne p1, p3, :cond_1

    .line 6
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_WebView_Redirect:Ljava/lang/String;

    invoke-static {p1, p2}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string p2, "browseUrl"

    if-ne p1, p3, :cond_0

    .line 7
    :try_start_1
    new-instance p1, Landroid/content/Intent;

    const-class p3, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    invoke-direct {p1, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget-object p3, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    invoke-virtual {p3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void

    .line 8
    :cond_0
    new-instance p1, Landroid/content/Intent;

    const-class p3, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    invoke-direct {p1, p0, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    sget-object p3, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    invoke-virtual {p3}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    return-void

    .line 9
    :cond_1
    sget-object p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->activity:Landroid/app/Activity;

    new-instance p1, Landroid/content/Intent;

    sget-object p3, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->activity:Landroid/app/Activity;

    const-class v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    invoke-direct {p1, p3, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p3, "ResentAdShowing"

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 10
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-void
.end method

.method public static showQrecaLink(Landroid/app/Activity;)V
    .locals 4

    .line 1
    const-string v0, "market://details?id="

    .line 2
    .line 3
    :try_start_0
    sget-object v1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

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
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-static {p0}, Lcom/personal/sdk/FlowManage;->getInstance(Landroid/app/Activity;)Lcom/personal/sdk/FlowManage;

    .line 18
    .line 19
    .line 20
    sget-object v0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {p0, v0}, Lcom/personal/sdk/FlowManage;->openChromeCustomTabUrl(Landroid/content/Context;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    new-instance v2, Landroid/content/Intent;

    .line 31
    .line 32
    const-string v3, "android.intent.action.VIEW"

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-direct {v2, v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catch_0
    move-exception p0

    .line 50
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 51
    .line 52
    .line 53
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
    sget-object v0, Lcom/personal/sdk/AdConstValue;->Qureca_AppOpen_Redirect:Ljava/lang/String;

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
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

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
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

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
    invoke-direct {p0}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->closeAd()V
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
    .locals 3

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
    sget v0, Lcom/personal/sdk/R$layout;->ad_custom_appopen:I

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 29
    .line 30
    .line 31
    :try_start_0
    sget v0, Lcom/personal/sdk/R$id;->appOpen_bg:I

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/LinearLayout;

    .line 38
    .line 39
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->appOpen_bg:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    sget v0, Lcom/personal/sdk/R$id;->ll_continue_app:I

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/LinearLayout;

    .line 48
    .line 49
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->ll_continue_app:Landroid/widget/LinearLayout;

    .line 50
    .line 51
    sget v0, Lcom/personal/sdk/R$id;->iv_myapp_logo:I

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/ImageView;

    .line 58
    .line 59
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->iv_myapp_logo:Landroid/widget/ImageView;

    .line 60
    .line 61
    sget v0, Lcom/personal/sdk/R$id;->txt_myapp_name:I

    .line 62
    .line 63
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Landroid/widget/TextView;

    .line 68
    .line 69
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->txt_myapp_name:Landroid/widget/TextView;

    .line 70
    .line 71
    sget v0, Lcom/personal/sdk/R$id;->appOpenImg:I

    .line 72
    .line 73
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->appOpenImg:Landroid/widget/ImageView;

    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_1

    .line 90
    .line 91
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    const-string v1, "ResentAdShowing"

    .line 100
    .line 101
    const/4 v2, 0x0

    .line 102
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    iput v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->ResentAdShowing:I

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :catch_0
    move-exception p1

    .line 110
    goto :goto_1

    .line 111
    :cond_1
    :goto_0
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v0, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sget-object v1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->get_app_logo()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sget-object v1, Ll0/p;->a:Ll0/o;

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lcom/bumptech/glide/m;

    .line 136
    .line 137
    iget-object v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->iv_myapp_logo:Landroid/widget/ImageView;

    .line 138
    .line 139
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->txt_myapp_name:Landroid/widget/TextView;

    .line 143
    .line 144
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 145
    .line 146
    invoke-virtual {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_Name()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    invoke-static {p0}, Lcom/bumptech/glide/c;->b(Landroid/content/Context;)Ly0/o;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-virtual {v0, p0}, Ly0/o;->c(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/p;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 162
    .line 163
    invoke-virtual {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_appopen_image()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/p;->m(Ljava/lang/String;)Lcom/bumptech/glide/m;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0, v1}, Lb1/a;->d(Ll0/p;)Lb1/a;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    check-cast v0, Lcom/bumptech/glide/m;

    .line 176
    .line 177
    iget-object v1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->appOpenImg:Landroid/widget/ImageView;

    .line 178
    .line 179
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->x(Landroid/widget/ImageView;)V

    .line 180
    .line 181
    .line 182
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->appOpen_bg:Landroid/widget/LinearLayout;

    .line 183
    .line 184
    new-instance v1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$1;

    .line 185
    .line 186
    invoke-direct {v1, p0}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$1;-><init>(Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 190
    .line 191
    .line 192
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->ll_continue_app:Landroid/widget/LinearLayout;

    .line 193
    .line 194
    new-instance v1, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;

    .line 195
    .line 196
    invoke-direct {v1, p0}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;-><init>(Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 200
    .line 201
    .line 202
    sput-boolean p1, Lcom/personal/sdk/MyFileApp;->visibleCustomView:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 203
    .line 204
    return-void

    .line 205
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 206
    .line 207
    .line 208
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
    sput-boolean v0, Lcom/personal/sdk/MyFileApp;->isSplashAppOpenIsShowing:Z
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
