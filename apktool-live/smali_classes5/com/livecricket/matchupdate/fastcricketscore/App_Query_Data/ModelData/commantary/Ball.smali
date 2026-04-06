.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private ballDateTime:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BallDateTime"
    .end annotation
.end field

.field private ballNumber:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BallNumber"
    .end annotation
.end field

.field private battingHandId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingHandId"
    .end annotation
.end field

.field private battingPlayerId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingPlayerId"
    .end annotation
.end field

.field private bowlerPlayerId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlerPlayerId"
    .end annotation
.end field

.field private comments:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Comments"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Comment;",
            ">;"
        }
    .end annotation
.end field

.field private extras:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Extras"
    .end annotation
.end field

.field private fieldingPosition:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FieldingPosition"
    .end annotation
.end field

.field private isWicket:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsWicket"
    .end annotation
.end field

.field private nonStrikeBattingPlayerId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "NonStrikeBattingPlayerId"
    .end annotation
.end field

.field private runs:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Runs"
    .end annotation
.end field

.field private runsConceded:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunsConceded"
    .end annotation
.end field

.field private runsScored:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "RunsScored"
    .end annotation
.end field

.field private shotAngle:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ShotAngle"
    .end annotation
.end field

.field private shotMagnitude:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ShotMagnitude"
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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->comments:Ljava/util/ArrayList;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public getBallDateTime()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->ballDateTime:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBallNumber()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->ballNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingHandId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->battingHandId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingPlayerId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->battingPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlerPlayerId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->bowlerPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getComments()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Comment;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->comments:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getExtras()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->extras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFieldingPosition()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->fieldingPosition:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsWicket()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->isWicket:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNonStrikeBattingPlayerId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->nonStrikeBattingPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->runs:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsConceded()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->runsConceded:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsScored()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShotAngle()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->shotAngle:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getShotMagnitude()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->shotMagnitude:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBallDateTime(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->ballDateTime:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBallNumber(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->ballNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingHandId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->battingHandId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingPlayerId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->battingPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlerPlayerId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->bowlerPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setComments(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Comment;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->comments:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setExtras(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->extras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setFieldingPosition(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->fieldingPosition:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIsWicket(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->isWicket:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setNonStrikeBattingPlayerId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->nonStrikeBattingPlayerId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->runs:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsConceded(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->runsConceded:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsScored(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setShotAngle(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->shotAngle:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setShotMagnitude(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/commantary/Ball;->shotMagnitude:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
