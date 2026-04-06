.class Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;
.super Landroid/os/CountDownTimer;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->startCountdown()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;JJ)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4, p5}, Landroid/os/CountDownTimer;-><init>(JJ)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onFinish()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$302(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-static {v0, v2}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$402(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;Z)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$600(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/ImageView;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$500(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/TextView;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const/16 v2, 0x8

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 34
    .line 35
    invoke-static {v0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$700(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 43
    .line 44
    invoke-static {v0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$800(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/LinearLayout;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public onTick(J)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$302(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {v0, v1}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$402(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;Z)Z

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity$3;->this$0:Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;->access$500(Lcom/personal/sdk/BrowserCustomTab/WebViewCustomAdActivity;)Landroid/widget/TextView;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-wide/16 v1, 0x3e8

    .line 20
    .line 21
    div-long/2addr p1, v1

    .line 22
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
