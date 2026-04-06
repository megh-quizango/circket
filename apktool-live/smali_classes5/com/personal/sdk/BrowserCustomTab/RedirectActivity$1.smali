.class Lcom/personal/sdk/BrowserCustomTab/RedirectActivity$1;
.super Landroid/content/BroadcastReceiver;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;->onActivityResult(IILandroid/content/Intent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/RedirectActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/BrowserCustomTab/RedirectActivity$1;->this$0:Lcom/personal/sdk/BrowserCustomTab/RedirectActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
