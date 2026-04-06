.class public Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;
.super Landroidx/recyclerview/widget/RecyclerView$ViewHolder;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;Landroid/view/View;)V
    .locals 0
    .param p1    # Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$ViewHolder;-><init>(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    sget p1, Lcom/livecricket/matchupdate/fastcricketscore/R$id;->tvCountryName:I

    .line 5
    .line 6
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroid/widget/TextView;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/SplashExit/SelectTournamentActivity$a$a;->a:Landroid/widget/TextView;

    .line 13
    .line 14
    return-void
.end method
