.class Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$2;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;->onBindViewHolder(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

.field final synthetic val$holder:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$2;->this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$2;->val$holder:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$2;->val$holder:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;

    .line 2
    .line 3
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;->itemView:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->performClick()Z

    .line 6
    .line 7
    .line 8
    return-void
.end method
