.class Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity$1;
.super Landroid/content/BroadcastReceiver;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 4
    .line 5
    const-class v0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 6
    .line 7
    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    sget-object p2, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;->REFRESH_ACTION:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    const/high16 p2, 0x24000000

    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/CustomTabActivity;

    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
