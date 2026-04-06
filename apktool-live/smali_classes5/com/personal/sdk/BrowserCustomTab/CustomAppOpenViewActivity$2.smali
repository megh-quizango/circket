.class Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_Link_Showing:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne p1, v1, :cond_1

    .line 14
    .line 15
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_AppOpen_Redirect:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    sget-object p1, Lcom/personal/sdk/AdConstValue;->Qureca_WebView_Redirect:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {p1, v0}, Lcom/personal/sdk/Ad_SharedPref;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    const-string v0, "browseUrl"

    .line 38
    .line 39
    if-ne p1, v1, :cond_0

    .line 40
    .line 41
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 42
    .line 43
    new-instance v1, Landroid/content/Intent;

    .line 44
    .line 45
    iget-object v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 46
    .line 47
    const-class v3, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 48
    .line 49
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 67
    .line 68
    new-instance v1, Landroid/content/Intent;

    .line 69
    .line 70
    iget-object v2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 71
    .line 72
    const-class v3, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 73
    .line 74
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 75
    .line 76
    .line 77
    sget-object v2, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->customViewModel:Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;

    .line 78
    .line 79
    invoke-virtual {v2}, Lcom/personal/sdk/BrowserCustomTab/CustomViewModel;->getC_url()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 88
    .line 89
    .line 90
    :goto_0
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :cond_1
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity$2;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;

    .line 97
    .line 98
    invoke-static {p1}, Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;->access$000(Lcom/personal/sdk/BrowserCustomTab/CustomAppOpenViewActivity;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method
