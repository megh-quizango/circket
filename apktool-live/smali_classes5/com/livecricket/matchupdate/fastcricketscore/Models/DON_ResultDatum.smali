.class public Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private aId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "a_id"
    .end annotation
.end field

.field private categoryName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "category_name"
    .end annotation
.end field

.field private localId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "local_id"
    .end annotation
.end field

.field private matchCategory:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "match_category"
    .end annotation
.end field

.field private matchDate:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "match_date"
    .end annotation
.end field

.field private matchId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "match_id"
    .end annotation
.end field

.field private predictionImg:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "prediction_img"
    .end annotation
.end field

.field private team1data:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "team1data"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;",
            ">;"
        }
    .end annotation
.end field

.field private team2data:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "team2data"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;",
            ">;"
        }
    .end annotation
.end field

.field private tournamentName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "tournament_name"
    .end annotation
.end field

.field private visitorId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "visitor_id"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getCategoryName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->categoryName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLocalId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->localId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMatchCategory()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->matchCategory:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMatchDate()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->matchDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMatchId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->matchId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPredictionImg()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->predictionImg:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeam1data()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->team1data:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeam2data()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->team2data:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTournamentName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->tournamentName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVisitorId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->visitorId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getaId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->aId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCategoryName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->categoryName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLocalId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->localId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setMatchCategory(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->matchCategory:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMatchDate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->matchDate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMatchId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->matchId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPredictionImg(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->predictionImg:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeam1data(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team1datum;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->team1data:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTeam2data(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->team2data:Ljava/util/List;

    .line 2
    .line 3
    return-void
.end method

.method public setTournamentName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->tournamentName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setVisitorId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->visitorId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setaId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_ResultDatum;->aId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
