.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private ballsFaced:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BallsFaced"
    .end annotation
.end field

.field private battingMinutes:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingMinutes"
    .end annotation
.end field

.field private battingOrder:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingOrder"
    .end annotation
.end field

.field private battingStartDay:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingStartDay"
    .end annotation
.end field

.field private bowledByPlayerId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowledByPlayerId"
    .end annotation
.end field

.field private dismissalText:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DismissalText"
    .end annotation
.end field

.field private dismissalTypeId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DismissalTypeId"
    .end annotation
.end field

.field private dismissedByPlayerId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DismissedByPlayerId"
    .end annotation
.end field

.field private foursScored:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FoursScored"
    .end annotation
.end field

.field private isBatting:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsBatting"
    .end annotation
.end field

.field private isOnStrike:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsOnStrike"
    .end annotation
.end field

.field private isOut:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsOut"
    .end annotation
.end field

.field private playerId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "PlayerId"
    .end annotation
.end field

.field private runsScored:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunsScored"
    .end annotation
.end field

.field private sixesScored:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SixesScored"
    .end annotation
.end field

.field private strikeRate:Ljava/lang/Double;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "StrikeRate"
    .end annotation
.end field

.field private videos:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Videos"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Video;",
            ">;"
        }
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->videos:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getBallsFaced()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->ballsFaced:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingMinutes()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->battingMinutes:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingOrder()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->battingOrder:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingStartDay()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->battingStartDay:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowledByPlayerId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->bowledByPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDismissalText()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->dismissalText:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDismissalTypeId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->dismissalTypeId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDismissedByPlayerId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->dismissedByPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFoursScored()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->foursScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsBatting()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->isBatting:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsOnStrike()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->isOnStrike:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsOut()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->isOut:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayerId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->playerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsScored()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSixesScored()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->sixesScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getStrikeRate()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->strikeRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-object v0
.end method

.method public getVideos()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Video;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->videos:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBallsFaced(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->ballsFaced:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingMinutes(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->battingMinutes:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingOrder(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->battingOrder:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingStartDay(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->battingStartDay:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBowledByPlayerId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->bowledByPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setDismissalText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->dismissalText:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDismissalTypeId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->dismissalTypeId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDismissedByPlayerId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->dismissedByPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setFoursScored(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->foursScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setIsBatting(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->isBatting:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsOnStrike(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->isOnStrike:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsOut(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->isOut:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayerId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->playerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsScored(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setSixesScored(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->sixesScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setStrikeRate(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->strikeRate:Ljava/lang/Double;

    .line 2
    .line 3
    return-void
.end method

.method public setVideos(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Video;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/summary/Batsman;->videos:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method
