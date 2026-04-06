.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private backgroundImageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BackgroundImageUrl"
    .end annotation
.end field

.field private battingBonus:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingBonus"
    .end annotation
.end field

.field private bowlingBonus:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingBonus"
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

.field private isActive:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsActive"
    .end annotation
.end field

.field private isHomeTeam:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsHomeTeam"
    .end annotation
.end field

.field private isMatchWinner:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsMatchWinner"
    .end annotation
.end field

.field private isTossWinner:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsTossWinner"
    .end annotation
.end field

.field private legacyTeamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LegacyTeamId"
    .end annotation
.end field

.field private logoUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LogoUrl"
    .end annotation
.end field

.field private name:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Name"
    .end annotation
.end field

.field private shortName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ShortName"
    .end annotation
.end field

.field private teamColor:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeamColor"
    .end annotation
.end field

.field private teambadgeImageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeambadgeImageUrl"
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
.method public getBackgroundImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->backgroundImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingBonus()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->battingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingBonus()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->bowlingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFixtureId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->fixtureId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsActive()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isActive:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsHomeTeam()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isHomeTeam:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsMatchWinner()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isMatchWinner:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsTossWinner()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isTossWinner:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLegacyTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->legacyTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLogoUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->logoUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShortName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->shortName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamColor()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->teamColor:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeambadgeImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->teambadgeImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBackgroundImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->backgroundImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingBonus(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->battingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingBonus(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->bowlingBonus:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setFixtureId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->fixtureId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setIsActive(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isActive:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsHomeTeam(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isHomeTeam:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsMatchWinner(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isMatchWinner:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsTossWinner(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->isTossWinner:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setLegacyTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->legacyTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setLogoUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->logoUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setShortName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->shortName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamColor(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->teamColor:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeambadgeImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/home/HomeTeam;->teambadgeImageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
