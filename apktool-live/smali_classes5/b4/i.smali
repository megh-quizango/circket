.class public final Lb4/i;
.super Lj4/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic g:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;


# direct methods
.method public constructor <init>(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lb4/i;->g:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 2
    .line 3
    const-wide/16 v1, 0x7530

    .line 4
    .line 5
    const-wide/16 v3, 0x3e8

    .line 6
    .line 7
    const/4 v5, 0x1

    .line 8
    move-object v0, p0

    .line 9
    invoke-direct/range {v0 .. v5}, Lj4/c;-><init>(JJZ)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lb4/i;->g:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->m:Lm4/c;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Lm4/c;->a()V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->n:La4/g;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v1}, La4/g;->f()V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object v1, v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->o:Lm4/a;

    .line 18
    .line 19
    if-eqz v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {v1}, Lm4/a;->a()V

    .line 22
    .line 23
    .line 24
    :cond_2
    invoke-virtual {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/Activity/MatchSummaryActivity;->r()V

    .line 25
    .line 26
    .line 27
    return-void
.end method
