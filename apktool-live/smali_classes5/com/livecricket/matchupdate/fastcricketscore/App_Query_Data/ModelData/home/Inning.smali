.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private battingTeamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingTeamId"
    .end annotation
.end field

.field private bowlingTeamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingTeamId"
    .end annotation
.end field

.field private byesRuns:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ByesRuns"
    .end annotation
.end field

.field private currentRunRate:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CurrentRunRate"
    .end annotation
.end field

.field private day:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Day"
    .end annotation
.end field

.field private duckworthLewisOvers:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DuckworthLewisOvers"
    .end annotation
.end field

.field private fixtureId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FixtureId"
    .end annotation
.end field

.field private id:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private inningNumber:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "InningNumber"
    .end annotation
.end field

.field private isDeclared:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsDeclared"
    .end annotation
.end field

.field private isFollowOn:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsFollowOn"
    .end annotation
.end field

.field private isForfeited:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsForfeited"
    .end annotation
.end field

.field private legByesRuns:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LegByesRuns"
    .end annotation
.end field

.field private noBalls:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NoBalls"
    .end annotation
.end field

.field private numberOfWicketsFallen:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NumberOfWicketsFallen"
    .end annotation
.end field

.field private overnightRuns:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "OvernightRuns"
    .end annotation
.end field

.field private overnightWickets:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "OvernightWickets"
    .end annotation
.end field

.field private oversBowled:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "OversBowled"
    .end annotation
.end field

.field private penalties:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Penalties"
    .end annotation
.end field

.field private requiredRunRate:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RequiredRunRate"
    .end annotation
.end field

.field private runsScored:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunsScored"
    .end annotation
.end field

.field private totalExtras:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TotalExtras"
    .end annotation
.end field

.field private wideBalls:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "WideBalls"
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
.method public getBattingTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getByesRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->byesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCurrentRunRate()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->currentRunRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDay()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->day:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuckworthLewisOvers()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->duckworthLewisOvers:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFixtureId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->fixtureId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInningNumber()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->inningNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsDeclared()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->isDeclared:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsFollowOn()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->isFollowOn:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsForfeited()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->isForfeited:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLegByesRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNoBalls()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->noBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumberOfWicketsFallen()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOvernightRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOvernightWickets()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOversBowled()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->oversBowled:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPenalties()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->penalties:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRequiredRunRate()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->requiredRunRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsScored()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalExtras()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->totalExtras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWideBalls()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->wideBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBattingTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setByesRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->byesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setCurrentRunRate(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->currentRunRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setDay(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->day:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setDuckworthLewisOvers(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->duckworthLewisOvers:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFixtureId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->fixtureId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setInningNumber(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->inningNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setIsDeclared(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->isDeclared:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsFollowOn(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->isFollowOn:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsForfeited(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->isForfeited:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setLegByesRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setNoBalls(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->noBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfWicketsFallen(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOvernightRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOvernightWickets(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOversBowled(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->oversBowled:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPenalties(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->penalties:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRequiredRunRate(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->requiredRunRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsScored(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalExtras(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->totalExtras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setWideBalls(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/Inning;->wideBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
