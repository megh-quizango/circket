.class Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;
.super Landroid/webkit/WebChromeClient;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->initView()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/webkit/WebChromeClient;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/webkit/WebView;I)V
    .locals 0

    .line 1
    const/16 p1, 0x64

    .line 2
    .line 3
    if-ne p2, p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isDismissInterstitialAdDialog(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 11
    .line 12
    invoke-static {p1}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$000(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/LinearLayout;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    const/4 p2, 0x0

    .line 17
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 21
    .line 22
    invoke-static {p1}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$100(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 27
    .line 28
    invoke-static {p1}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$000(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/LinearLayout;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 p2, 0x4

    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/personal/sdk/FlowManage;->isShowingInterstitialAdDialog(Landroid/app/Activity;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method
