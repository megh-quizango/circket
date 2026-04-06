.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field private static final serialVersionUID:J = -0x1aaff70da6adc02eL


# instance fields
.field private battingBonus:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingBonus"
    .end annotation
.end field

.field private bonus:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Bonus"
    .end annotation
.end field

.field private bowlingBonus:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingBonus"
    .end annotation
.end field

.field private competitionId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "CompetitionId"
    .end annotation
.end field

.field private deductions:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Deductions"
    .end annotation
.end field

.field private drawn:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Drawn"
    .end annotation
.end field

.field private groupName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "GroupName"
    .end annotation
.end field

.field private isGroup:Z

.field private legacyTeamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LegacyTeamId"
    .end annotation
.end field

.field private lost:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Lost"
    .end annotation
.end field

.field private matchTied:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MatchTied"
    .end annotation
.end field

.field private netRunRate:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NetRunRate"
    .end annotation
.end field

.field private noResult:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NoResult"
    .end annotation
.end field

.field private played:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Played"
    .end annotation
.end field

.field private points:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Points"
    .end annotation
.end field

.field private position:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Position"
    .end annotation
.end field

.field private roundType:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RoundType"
    .end annotation
.end field

.field private team:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Team"
    .end annotation
.end field

.field private teamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeamId"
    .end annotation
.end field

.field private teamName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeamName"
    .end annotation
.end field

.field private won:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Won"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->isGroup:Z

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getBattingBonus()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->battingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBonus()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->bonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingBonus()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->bowlingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getCompetitionId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->competitionId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDeductions()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->deductions:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDrawn()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->drawn:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGroupName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->groupName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getGroupingKey()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->getGroupName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getLegacyTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->legacyTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLost()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->lost:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMatchTied()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->matchTied:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNetRunRate()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->netRunRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNoResult()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->noResult:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayed()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->played:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPoints()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->points:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPosition()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->position:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRoundType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->roundType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeam()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->team:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->teamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->teamName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWon()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->won:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public isGroup()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->isGroup:Z

    .line 2
    .line 3
    return v0
.end method

.method public setBattingBonus(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->battingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setBonus(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->bonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingBonus(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->bowlingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setCompetitionId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->competitionId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setDeductions(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->deductions:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setDrawn(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->drawn:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setGroup(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->isGroup:Z

    .line 2
    .line 3
    return-void
.end method

.method public setGroupName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->groupName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLegacyTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->legacyTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setLost(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->lost:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setMatchTied(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->matchTied:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setNetRunRate(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->netRunRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setNoResult(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->noResult:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayed(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->played:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setPoints(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->points:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setPosition(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->position:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRoundType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->roundType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeam(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->team:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Team;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->teamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->teamName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setWon(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/standings/Standing;->won:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
