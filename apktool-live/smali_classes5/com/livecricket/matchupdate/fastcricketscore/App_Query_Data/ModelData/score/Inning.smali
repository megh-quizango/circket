.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/io/Serializable;
.implements Landroid/os/Parcelable;


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private batsmen:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Batsmen"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Batsman;",
            ">;"
        }
    .end annotation
.end field

.field private battingTeamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingTeamId"
    .end annotation
.end field

.field private bowlers:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Bowlers"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Bowler;",
            ">;"
        }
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

.field private partnership:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Partnership;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Partnership"
    .end annotation
.end field

.field private penalties:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Penalties"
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

.field private wickets:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Wickets"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Wicket;",
            ">;"
        }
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
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->batsmen:Ljava/util/ArrayList;

    .line 3
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlers:Ljava/util/ArrayList;

    .line 4
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wickets:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 4

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->batsmen:Ljava/util/ArrayList;

    .line 7
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlers:Ljava/util/ArrayList;

    .line 8
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wickets:Ljava/util/ArrayList;

    .line 9
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_0

    .line 10
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->id:Ljava/lang/Integer;

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->id:Ljava/lang/Integer;

    .line 12
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_1

    .line 13
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->fixtureId:Ljava/lang/Integer;

    goto :goto_1

    .line 14
    :cond_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->fixtureId:Ljava/lang/Integer;

    .line 15
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_2

    .line 16
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->inningNumber:Ljava/lang/Integer;

    goto :goto_2

    .line 17
    :cond_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->inningNumber:Ljava/lang/Integer;

    .line 18
    :goto_2
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_3

    .line 19
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->battingTeamId:Ljava/lang/Integer;

    goto :goto_3

    .line 20
    :cond_3
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 21
    :goto_3
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_4

    .line 22
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlingTeamId:Ljava/lang/Integer;

    goto :goto_4

    .line 23
    :cond_4
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 24
    :goto_4
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_5

    move-object v1, v0

    goto :goto_6

    :cond_5
    if-ne v1, v3, :cond_6

    move v1, v3

    goto :goto_5

    :cond_6
    move v1, v2

    .line 25
    :goto_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 26
    :goto_6
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isDeclared:Ljava/lang/Boolean;

    .line 27
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_7

    move-object v1, v0

    goto :goto_8

    :cond_7
    if-ne v1, v3, :cond_8

    move v1, v3

    goto :goto_7

    :cond_8
    move v1, v2

    .line 28
    :goto_7
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 29
    :goto_8
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isFollowOn:Ljava/lang/Boolean;

    .line 30
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_9

    move-object v1, v0

    goto :goto_9

    :cond_9
    if-ne v1, v3, :cond_a

    move v2, v3

    .line 31
    :cond_a
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 32
    :goto_9
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isForfeited:Ljava/lang/Boolean;

    .line 33
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_b

    .line 34
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightRuns:Ljava/lang/Integer;

    goto :goto_a

    .line 35
    :cond_b
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 36
    :goto_a
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_c

    .line 37
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightWickets:Ljava/lang/Integer;

    goto :goto_b

    .line 38
    :cond_c
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 39
    :goto_b
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_d

    .line 40
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->byesRuns:Ljava/lang/Integer;

    goto :goto_c

    .line 41
    :cond_d
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->byesRuns:Ljava/lang/Integer;

    .line 42
    :goto_c
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_e

    .line 43
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->legByesRuns:Ljava/lang/Integer;

    goto :goto_d

    .line 44
    :cond_e
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 45
    :goto_d
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_f

    .line 46
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->noBalls:Ljava/lang/Integer;

    goto :goto_e

    .line 47
    :cond_f
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->noBalls:Ljava/lang/Integer;

    .line 48
    :goto_e
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_10

    .line 49
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->penalties:Ljava/lang/Integer;

    goto :goto_f

    .line 50
    :cond_10
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->penalties:Ljava/lang/Integer;

    .line 51
    :goto_f
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_11

    .line 52
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->totalExtras:Ljava/lang/Integer;

    goto :goto_10

    .line 53
    :cond_11
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->totalExtras:Ljava/lang/Integer;

    .line 54
    :goto_10
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_12

    .line 55
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wideBalls:Ljava/lang/Integer;

    goto :goto_11

    .line 56
    :cond_12
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wideBalls:Ljava/lang/Integer;

    .line 57
    :goto_11
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->oversBowled:Ljava/lang/String;

    .line 58
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_13

    .line 59
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->runsScored:Ljava/lang/Integer;

    goto :goto_12

    .line 60
    :cond_13
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->runsScored:Ljava/lang/Integer;

    .line 61
    :goto_12
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_14

    .line 62
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    goto :goto_13

    .line 63
    :cond_14
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 64
    :goto_13
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_15

    .line 65
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->day:Ljava/lang/Integer;

    goto :goto_14

    .line 66
    :cond_15
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->day:Ljava/lang/Integer;

    .line 67
    :goto_14
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->duckworthLewisOvers:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public describeContents()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public getBatsmen()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Batsman;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->batsmen:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlers()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Bowler;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlers:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getByesRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->byesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDay()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->day:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDuckworthLewisOvers()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->duckworthLewisOvers:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFixtureId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->fixtureId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInningNumber()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->inningNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsDeclared()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isDeclared:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsFollowOn()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isFollowOn:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsForfeited()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isForfeited:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLegByesRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNoBalls()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->noBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getNumberOfWicketsFallen()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOvernightRuns()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOvernightWickets()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOversBowled()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->oversBowled:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPartnership()Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Partnership;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->partnership:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Partnership;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPenalties()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->penalties:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getRunsScored()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTotalExtras()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->totalExtras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWickets()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Wicket;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wickets:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWideBalls()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wideBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBatsmen(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Batsman;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->batsmen:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlers(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Bowler;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlers:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setByesRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->byesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setDay(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->day:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setDuckworthLewisOvers(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->duckworthLewisOvers:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFixtureId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->fixtureId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setInningNumber(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->inningNumber:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setIsDeclared(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isDeclared:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsFollowOn(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isFollowOn:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsForfeited(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isForfeited:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setLegByesRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setNoBalls(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->noBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setNumberOfWicketsFallen(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOvernightRuns(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOvernightWickets(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setOversBowled(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->oversBowled:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPartnership(Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Partnership;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->partnership:Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Partnership;

    .line 2
    .line 3
    return-void
.end method

.method public setPenalties(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->penalties:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setRunsScored(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->runsScored:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setTotalExtras(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->totalExtras:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setWickets(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Wicket;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wickets:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setWideBalls(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wideBalls:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v1, 0x0

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 12
    .line 13
    .line 14
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->id:Ljava/lang/Integer;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->fixtureId:Ljava/lang/Integer;

    .line 24
    .line 25
    if-nez p2, :cond_1

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->fixtureId:Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 41
    .line 42
    .line 43
    :goto_1
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->inningNumber:Ljava/lang/Integer;

    .line 44
    .line 45
    if-nez p2, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 48
    .line 49
    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 52
    .line 53
    .line 54
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->inningNumber:Ljava/lang/Integer;

    .line 55
    .line 56
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 61
    .line 62
    .line 63
    :goto_2
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 64
    .line 65
    if-nez p2, :cond_3

    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 68
    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_3
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 72
    .line 73
    .line 74
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->battingTeamId:Ljava/lang/Integer;

    .line 75
    .line 76
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 81
    .line 82
    .line 83
    :goto_3
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 84
    .line 85
    if-nez p2, :cond_4

    .line 86
    .line 87
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 88
    .line 89
    .line 90
    goto :goto_4

    .line 91
    :cond_4
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 92
    .line 93
    .line 94
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->bowlingTeamId:Ljava/lang/Integer;

    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 101
    .line 102
    .line 103
    :goto_4
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isDeclared:Ljava/lang/Boolean;

    .line 104
    .line 105
    const/4 v2, 0x2

    .line 106
    if-nez p2, :cond_5

    .line 107
    .line 108
    move p2, v1

    .line 109
    goto :goto_5

    .line 110
    :cond_5
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-eqz p2, :cond_6

    .line 115
    .line 116
    move p2, v0

    .line 117
    goto :goto_5

    .line 118
    :cond_6
    move p2, v2

    .line 119
    :goto_5
    int-to-byte p2, p2

    .line 120
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 121
    .line 122
    .line 123
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isFollowOn:Ljava/lang/Boolean;

    .line 124
    .line 125
    if-nez p2, :cond_7

    .line 126
    .line 127
    move p2, v1

    .line 128
    goto :goto_6

    .line 129
    :cond_7
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 130
    .line 131
    .line 132
    move-result p2

    .line 133
    if-eqz p2, :cond_8

    .line 134
    .line 135
    move p2, v0

    .line 136
    goto :goto_6

    .line 137
    :cond_8
    move p2, v2

    .line 138
    :goto_6
    int-to-byte p2, p2

    .line 139
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 140
    .line 141
    .line 142
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->isForfeited:Ljava/lang/Boolean;

    .line 143
    .line 144
    if-nez p2, :cond_9

    .line 145
    .line 146
    move v2, v1

    .line 147
    goto :goto_7

    .line 148
    :cond_9
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 149
    .line 150
    .line 151
    move-result p2

    .line 152
    if-eqz p2, :cond_a

    .line 153
    .line 154
    move v2, v0

    .line 155
    :cond_a
    :goto_7
    int-to-byte p2, v2

    .line 156
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 157
    .line 158
    .line 159
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 160
    .line 161
    if-nez p2, :cond_b

    .line 162
    .line 163
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 164
    .line 165
    .line 166
    goto :goto_8

    .line 167
    :cond_b
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 168
    .line 169
    .line 170
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightRuns:Ljava/lang/Integer;

    .line 171
    .line 172
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 173
    .line 174
    .line 175
    move-result p2

    .line 176
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 177
    .line 178
    .line 179
    :goto_8
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 180
    .line 181
    if-nez p2, :cond_c

    .line 182
    .line 183
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 184
    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_c
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 188
    .line 189
    .line 190
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->overnightWickets:Ljava/lang/Integer;

    .line 191
    .line 192
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 193
    .line 194
    .line 195
    move-result p2

    .line 196
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 197
    .line 198
    .line 199
    :goto_9
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->byesRuns:Ljava/lang/Integer;

    .line 200
    .line 201
    if-nez p2, :cond_d

    .line 202
    .line 203
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 204
    .line 205
    .line 206
    goto :goto_a

    .line 207
    :cond_d
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 208
    .line 209
    .line 210
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->byesRuns:Ljava/lang/Integer;

    .line 211
    .line 212
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 213
    .line 214
    .line 215
    move-result p2

    .line 216
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 217
    .line 218
    .line 219
    :goto_a
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 220
    .line 221
    if-nez p2, :cond_e

    .line 222
    .line 223
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 224
    .line 225
    .line 226
    goto :goto_b

    .line 227
    :cond_e
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 228
    .line 229
    .line 230
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->legByesRuns:Ljava/lang/Integer;

    .line 231
    .line 232
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 233
    .line 234
    .line 235
    move-result p2

    .line 236
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 237
    .line 238
    .line 239
    :goto_b
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->noBalls:Ljava/lang/Integer;

    .line 240
    .line 241
    if-nez p2, :cond_f

    .line 242
    .line 243
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 244
    .line 245
    .line 246
    goto :goto_c

    .line 247
    :cond_f
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 248
    .line 249
    .line 250
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->noBalls:Ljava/lang/Integer;

    .line 251
    .line 252
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 253
    .line 254
    .line 255
    move-result p2

    .line 256
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 257
    .line 258
    .line 259
    :goto_c
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->penalties:Ljava/lang/Integer;

    .line 260
    .line 261
    if-nez p2, :cond_10

    .line 262
    .line 263
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 264
    .line 265
    .line 266
    goto :goto_d

    .line 267
    :cond_10
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 268
    .line 269
    .line 270
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->penalties:Ljava/lang/Integer;

    .line 271
    .line 272
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 273
    .line 274
    .line 275
    move-result p2

    .line 276
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 277
    .line 278
    .line 279
    :goto_d
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->totalExtras:Ljava/lang/Integer;

    .line 280
    .line 281
    if-nez p2, :cond_11

    .line 282
    .line 283
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 284
    .line 285
    .line 286
    goto :goto_e

    .line 287
    :cond_11
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 288
    .line 289
    .line 290
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->totalExtras:Ljava/lang/Integer;

    .line 291
    .line 292
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 293
    .line 294
    .line 295
    move-result p2

    .line 296
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 297
    .line 298
    .line 299
    :goto_e
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wideBalls:Ljava/lang/Integer;

    .line 300
    .line 301
    if-nez p2, :cond_12

    .line 302
    .line 303
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 304
    .line 305
    .line 306
    goto :goto_f

    .line 307
    :cond_12
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 308
    .line 309
    .line 310
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->wideBalls:Ljava/lang/Integer;

    .line 311
    .line 312
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 313
    .line 314
    .line 315
    move-result p2

    .line 316
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 317
    .line 318
    .line 319
    :goto_f
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->oversBowled:Ljava/lang/String;

    .line 320
    .line 321
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->runsScored:Ljava/lang/Integer;

    .line 325
    .line 326
    if-nez p2, :cond_13

    .line 327
    .line 328
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 329
    .line 330
    .line 331
    goto :goto_10

    .line 332
    :cond_13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 333
    .line 334
    .line 335
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->runsScored:Ljava/lang/Integer;

    .line 336
    .line 337
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 338
    .line 339
    .line 340
    move-result p2

    .line 341
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 342
    .line 343
    .line 344
    :goto_10
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 345
    .line 346
    if-nez p2, :cond_14

    .line 347
    .line 348
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 349
    .line 350
    .line 351
    goto :goto_11

    .line 352
    :cond_14
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 353
    .line 354
    .line 355
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->numberOfWicketsFallen:Ljava/lang/Integer;

    .line 356
    .line 357
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 358
    .line 359
    .line 360
    move-result p2

    .line 361
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 362
    .line 363
    .line 364
    :goto_11
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->day:Ljava/lang/Integer;

    .line 365
    .line 366
    if-nez p2, :cond_15

    .line 367
    .line 368
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 369
    .line 370
    .line 371
    goto :goto_12

    .line 372
    :cond_15
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 373
    .line 374
    .line 375
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->day:Ljava/lang/Integer;

    .line 376
    .line 377
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 378
    .line 379
    .line 380
    move-result p2

    .line 381
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 382
    .line 383
    .line 384
    :goto_12
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Inning;->duckworthLewisOvers:Ljava/lang/String;

    .line 385
    .line 386
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 387
    .line 388
    .line 389
    return-void
.end method
