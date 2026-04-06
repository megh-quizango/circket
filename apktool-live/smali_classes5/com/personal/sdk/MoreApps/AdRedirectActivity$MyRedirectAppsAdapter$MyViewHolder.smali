.class public Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyViewHolder"
.end annotation


# instance fields
.field btnAppInstall:Landroid/widget/TextView;

.field rbAppsRating:Landroid/widget/RatingBar;

.field rvAppLogo:Lcom/makeramen/roundedimageview/RoundedImageView;

.field rvAppTitle:Landroid/widget/TextView;

.field final synthetic this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;


# direct methods
.method public constructor <init>(Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->this$1:Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget p1, Lcom/personal/sdk/R$id;->rvAppLogo:I

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/makeramen/roundedimageview/RoundedImageView;

    .line 13
    .line 14
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rvAppLogo:Lcom/makeramen/roundedimageview/RoundedImageView;

    .line 15
    .line 16
    sget p1, Lcom/personal/sdk/R$id;->rvAppTitle:I

    .line 17
    .line 18
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroid/widget/TextView;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rvAppTitle:Landroid/widget/TextView;

    .line 25
    .line 26
    sget p1, Lcom/personal/sdk/R$id;->btnAppInstall:I

    .line 27
    .line 28
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    check-cast p1, Landroid/widget/TextView;

    .line 33
    .line 34
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->btnAppInstall:Landroid/widget/TextView;

    .line 35
    .line 36
    sget p1, Lcom/personal/sdk/R$id;->rbAppsRating:I

    .line 37
    .line 38
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Landroid/widget/RatingBar;

    .line 43
    .line 44
    iput-object p1, p0, Lcom/personal/sdk/MoreApps/AdRedirectActivity$MyRedirectAppsAdapter$MyViewHolder;->rbAppsRating:Landroid/widget/RatingBar;

    .line 45
    .line 46
    return-void
.end method
