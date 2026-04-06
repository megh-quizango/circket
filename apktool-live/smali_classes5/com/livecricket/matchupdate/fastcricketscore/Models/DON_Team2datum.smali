.class public Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private teamLogo:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "team_logo"
    .end annotation
.end field

.field private teamName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "team_name"
    .end annotation
.end field

.field private teamShortName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "team_short_name"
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
.method public getTeamLogo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->teamLogo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->teamName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamShortName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->teamShortName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setTeamLogo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->teamLogo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->teamName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamShortName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/Models/DON_Team2datum;->teamShortName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
