.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = 0x53e5130581d1c1ecL


# instance fields
.field private competitionId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CompetitionId"
    .end annotation
.end field

.field private hasBonus:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasBonus"
    .end annotation
.end field

.field private hasDeductedPoints:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasDeductedPoints"
    .end annotation
.end field

.field private hasDrawn:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasDrawn"
    .end annotation
.end field

.field private hasLost:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasLost"
    .end annotation
.end field

.field private hasNetRunRate:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasNetRunRate"
    .end annotation
.end field

.field private hasNoResult:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasNoResult"
    .end annotation
.end field

.field private hasPlayed:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasPlayed"
    .end annotation
.end field

.field private hasPoints:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasPoints"
    .end annotation
.end field

.field private hasTied:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasTied"
    .end annotation
.end field

.field private hasWon:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "HasWon"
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
.method public getCompetitionId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->competitionId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasBonus()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasBonus:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasDeductedPoints()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasDeductedPoints:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasDrawn()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasDrawn:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasLost()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasLost:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasNetRunRate()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasNetRunRate:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasNoResult()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasNoResult:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasPlayed()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasPlayed:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasPoints()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasPoints:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasTied()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasTied:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHasWon()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasWon:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setCompetitionId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->competitionId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setHasBonus(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasBonus:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasDeductedPoints(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasDeductedPoints:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasDrawn(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasDrawn:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasLost(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasLost:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasNetRunRate(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasNetRunRate:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasNoResult(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasNoResult:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasPlayed(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasPlayed:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasPoints(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasPoints:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasTied(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasTied:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setHasWon(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/StandingsFlag;->hasWon:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method
