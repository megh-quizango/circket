.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;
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
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private battingHand:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingHand"
    .end annotation
.end field

.field private battingHandId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BattingHandId"
    .end annotation
.end field

.field private bio:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Bio"
    .end annotation
.end field

.field private birthPlace:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BirthPlace"
    .end annotation
.end field

.field private bowlingHand:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingHand"
    .end annotation
.end field

.field private bowlingHandId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingHandId"
    .end annotation
.end field

.field private bowlingType:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingType"
    .end annotation
.end field

.field private bowlingTypeId:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "BowlingTypeId"
    .end annotation
.end field

.field private dOB:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DOB"
    .end annotation
.end field

.field private didyouKnow:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DidyouKnow"
    .end annotation
.end field

.field private displayName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "DisplayName"
    .end annotation
.end field

.field private firstName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "FirstName"
    .end annotation
.end field

.field private height:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Height"
    .end annotation
.end field

.field private id:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Id"
    .end annotation
.end field

.field private imageUrl:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ImageUrl"
    .end annotation
.end field

.field private initials:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Initials"
    .end annotation
.end field

.field private isActive:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsActive"
    .end annotation
.end field

.field private isCaptain:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsCaptain"
    .end annotation
.end field

.field private isManOfTheMatch:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsManOfTheMatch"
    .end annotation
.end field

.field private isManOfTheSeries:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsManOfTheSeries"
    .end annotation
.end field

.field private isTwelthMan:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsTwelthMan"
    .end annotation
.end field

.field private isWicketKeeper:Ljava/lang/Boolean;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "IsWicketKeeper"
    .end annotation
.end field

.field private lastName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "LastName"
    .end annotation
.end field

.field private manOfTheMatchOrder:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ManOfTheMatchOrder"
    .end annotation
.end field

.field private manOfTheSeriesOrder:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ManOfTheSeriesOrder"
    .end annotation
.end field

.field private middleName:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "MiddleName"
    .end annotation
.end field

.field private order:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Order"
    .end annotation
.end field

.field private playerDetails:Ljava/util/ArrayList;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "PlayerDetails"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/PlayerDetail;",
            ">;"
        }
    .end annotation
.end field

.field private sitecoreShortGUID:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SitecoreShortGUID"
    .end annotation
.end field

.field private teamId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TeamId"
    .end annotation
.end field

.field private type:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/Expose;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Type"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player$1;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player$1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->CREATOR:Landroid/os/Parcelable$Creator;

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
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->playerDetails:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Landroid/os/Parcel;)V
    .locals 4

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->playerDetails:Ljava/util/ArrayList;

    .line 5
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_0

    .line 6
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->id:Ljava/lang/Integer;

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->id:Ljava/lang/Integer;

    .line 8
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_1

    .line 9
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->teamId:Ljava/lang/Integer;

    goto :goto_1

    .line 10
    :cond_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->teamId:Ljava/lang/Integer;

    .line 11
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_2

    move-object v1, v0

    goto :goto_3

    :cond_2
    if-ne v1, v3, :cond_3

    move v1, v3

    goto :goto_2

    :cond_3
    move v1, v2

    .line 12
    :goto_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 13
    :goto_3
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isCaptain:Ljava/lang/Boolean;

    .line 14
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_4

    move-object v1, v0

    goto :goto_5

    :cond_4
    if-ne v1, v3, :cond_5

    move v1, v3

    goto :goto_4

    :cond_5
    move v1, v2

    .line 15
    :goto_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 16
    :goto_5
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isWicketKeeper:Ljava/lang/Boolean;

    .line 17
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_6

    move-object v1, v0

    goto :goto_7

    :cond_6
    if-ne v1, v3, :cond_7

    move v1, v3

    goto :goto_6

    :cond_7
    move v1, v2

    .line 18
    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 19
    :goto_7
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isTwelthMan:Ljava/lang/Boolean;

    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_8

    move-object v1, v0

    goto :goto_9

    :cond_8
    if-ne v1, v3, :cond_9

    move v1, v3

    goto :goto_8

    :cond_9
    move v1, v2

    .line 21
    :goto_8
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 22
    :goto_9
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheMatch:Ljava/lang/Boolean;

    .line 23
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_a

    move-object v1, v0

    goto :goto_b

    :cond_a
    if-ne v1, v3, :cond_b

    move v1, v3

    goto :goto_a

    :cond_b
    move v1, v2

    .line 24
    :goto_a
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 25
    :goto_b
    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheSeries:Ljava/lang/Boolean;

    .line 26
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_c

    .line 27
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheMatchOrder:Ljava/lang/Integer;

    goto :goto_c

    .line 28
    :cond_c
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheMatchOrder:Ljava/lang/Integer;

    .line 29
    :goto_c
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_d

    .line 30
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheSeriesOrder:Ljava/lang/Integer;

    goto :goto_d

    .line 31
    :cond_d
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheSeriesOrder:Ljava/lang/Integer;

    .line 32
    :goto_d
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-nez v1, :cond_e

    .line 33
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->order:Ljava/lang/Integer;

    goto :goto_e

    .line 34
    :cond_e
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->order:Ljava/lang/Integer;

    .line 35
    :goto_e
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->firstName:Ljava/lang/String;

    .line 36
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->lastName:Ljava/lang/String;

    .line 37
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->middleName:Ljava/lang/String;

    .line 38
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->initials:Ljava/lang/String;

    .line 39
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->displayName:Ljava/lang/String;

    .line 40
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->type:Ljava/lang/String;

    .line 41
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHandId:Ljava/lang/String;

    .line 42
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHandId:Ljava/lang/String;

    .line 43
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingTypeId:Ljava/lang/String;

    .line 44
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHand:Ljava/lang/String;

    .line 45
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHand:Ljava/lang/String;

    .line 46
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingType:Ljava/lang/String;

    .line 47
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->dOB:Ljava/lang/String;

    .line 48
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->birthPlace:Ljava/lang/String;

    .line 49
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->imageUrl:Ljava/lang/String;

    .line 50
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->height:Ljava/lang/String;

    .line 51
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->didyouKnow:Ljava/lang/String;

    .line 52
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bio:Ljava/lang/String;

    .line 53
    invoke-virtual {p1}, Landroid/os/Parcel;->readByte()B

    move-result v1

    if-eqz v1, :cond_10

    if-ne v1, v3, :cond_f

    move v2, v3

    .line 54
    :cond_f
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 55
    :cond_10
    iput-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isActive:Ljava/lang/Boolean;

    .line 56
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->sitecoreShortGUID:Ljava/lang/String;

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

.method public getBattingHand()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHand:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBattingHandId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHandId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBio()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bio:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBirthPlace()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->birthPlace:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingHand()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHand:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingHandId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHandId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingType:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getBowlingTypeId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingTypeId:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDOB()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->dOB:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDidyouKnow()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->didyouKnow:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getDisplayName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->displayName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getFirstName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->firstName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getHeight()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->height:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getInitials()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->initials:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsActive()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isActive:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsCaptain()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isCaptain:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsManOfTheMatch()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheMatch:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsManOfTheSeries()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheSeries:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsTwelthMan()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isTwelthMan:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getIsWicketKeeper()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isWicketKeeper:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public getLastName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->lastName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getManOfTheMatchOrder()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheMatchOrder:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getManOfTheSeriesOrder()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheSeriesOrder:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMiddleName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->middleName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getOrder()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->order:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPlayerDetails()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/PlayerDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->playerDetails:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSitecoreShortGUID()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->sitecoreShortGUID:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getTeamId()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->teamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setBattingHand(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHand:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBattingHandId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHandId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBio(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bio:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBirthPlace(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->birthPlace:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingHand(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHand:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingHandId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHandId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setBowlingTypeId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingTypeId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDOB(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->dOB:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDidyouKnow(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->didyouKnow:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDisplayName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->displayName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFirstName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->firstName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setHeight(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->height:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->id:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setImageUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->imageUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setInitials(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->initials:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setIsActive(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isActive:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsCaptain(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isCaptain:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsManOfTheMatch(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheMatch:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsManOfTheSeries(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheSeries:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsTwelthMan(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isTwelthMan:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setIsWicketKeeper(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isWicketKeeper:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method

.method public setLastName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->lastName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setManOfTheMatchOrder(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheMatchOrder:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setManOfTheSeriesOrder(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheSeriesOrder:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setMiddleName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->middleName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setOrder(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->order:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setPlayerDetails(Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/PlayerDetail;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->playerDetails:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-void
.end method

.method public setSitecoreShortGUID(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->sitecoreShortGUID:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setTeamId(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->teamId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    .line 1
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->id:Ljava/lang/Integer;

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
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->id:Ljava/lang/Integer;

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
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->teamId:Ljava/lang/Integer;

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
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->teamId:Ljava/lang/Integer;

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
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isCaptain:Ljava/lang/Boolean;

    .line 44
    .line 45
    const/4 v2, 0x2

    .line 46
    if-nez p2, :cond_2

    .line 47
    .line 48
    move p2, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_2
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    if-eqz p2, :cond_3

    .line 55
    .line 56
    move p2, v0

    .line 57
    goto :goto_2

    .line 58
    :cond_3
    move p2, v2

    .line 59
    :goto_2
    int-to-byte p2, p2

    .line 60
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isWicketKeeper:Ljava/lang/Boolean;

    .line 64
    .line 65
    if-nez p2, :cond_4

    .line 66
    .line 67
    move p2, v1

    .line 68
    goto :goto_3

    .line 69
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 70
    .line 71
    .line 72
    move-result p2

    .line 73
    if-eqz p2, :cond_5

    .line 74
    .line 75
    move p2, v0

    .line 76
    goto :goto_3

    .line 77
    :cond_5
    move p2, v2

    .line 78
    :goto_3
    int-to-byte p2, p2

    .line 79
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 80
    .line 81
    .line 82
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isTwelthMan:Ljava/lang/Boolean;

    .line 83
    .line 84
    if-nez p2, :cond_6

    .line 85
    .line 86
    move p2, v1

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    if-eqz p2, :cond_7

    .line 93
    .line 94
    move p2, v0

    .line 95
    goto :goto_4

    .line 96
    :cond_7
    move p2, v2

    .line 97
    :goto_4
    int-to-byte p2, p2

    .line 98
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 99
    .line 100
    .line 101
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheMatch:Ljava/lang/Boolean;

    .line 102
    .line 103
    if-nez p2, :cond_8

    .line 104
    .line 105
    move p2, v1

    .line 106
    goto :goto_5

    .line 107
    :cond_8
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 108
    .line 109
    .line 110
    move-result p2

    .line 111
    if-eqz p2, :cond_9

    .line 112
    .line 113
    move p2, v0

    .line 114
    goto :goto_5

    .line 115
    :cond_9
    move p2, v2

    .line 116
    :goto_5
    int-to-byte p2, p2

    .line 117
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 118
    .line 119
    .line 120
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isManOfTheSeries:Ljava/lang/Boolean;

    .line 121
    .line 122
    if-nez p2, :cond_a

    .line 123
    .line 124
    move p2, v1

    .line 125
    goto :goto_6

    .line 126
    :cond_a
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 127
    .line 128
    .line 129
    move-result p2

    .line 130
    if-eqz p2, :cond_b

    .line 131
    .line 132
    move p2, v0

    .line 133
    goto :goto_6

    .line 134
    :cond_b
    move p2, v2

    .line 135
    :goto_6
    int-to-byte p2, p2

    .line 136
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 137
    .line 138
    .line 139
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheMatchOrder:Ljava/lang/Integer;

    .line 140
    .line 141
    if-nez p2, :cond_c

    .line 142
    .line 143
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 144
    .line 145
    .line 146
    goto :goto_7

    .line 147
    :cond_c
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 148
    .line 149
    .line 150
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheMatchOrder:Ljava/lang/Integer;

    .line 151
    .line 152
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 157
    .line 158
    .line 159
    :goto_7
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheSeriesOrder:Ljava/lang/Integer;

    .line 160
    .line 161
    if-nez p2, :cond_d

    .line 162
    .line 163
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 164
    .line 165
    .line 166
    goto :goto_8

    .line 167
    :cond_d
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 168
    .line 169
    .line 170
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->manOfTheSeriesOrder:Ljava/lang/Integer;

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
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->order:Ljava/lang/Integer;

    .line 180
    .line 181
    if-nez p2, :cond_e

    .line 182
    .line 183
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeByte(B)V

    .line 184
    .line 185
    .line 186
    goto :goto_9

    .line 187
    :cond_e
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeByte(B)V

    .line 188
    .line 189
    .line 190
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->order:Ljava/lang/Integer;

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
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->firstName:Ljava/lang/String;

    .line 200
    .line 201
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->lastName:Ljava/lang/String;

    .line 205
    .line 206
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 207
    .line 208
    .line 209
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->middleName:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->initials:Ljava/lang/String;

    .line 215
    .line 216
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->displayName:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->type:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHandId:Ljava/lang/String;

    .line 230
    .line 231
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHandId:Ljava/lang/String;

    .line 235
    .line 236
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingTypeId:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->battingHand:Ljava/lang/String;

    .line 245
    .line 246
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingHand:Ljava/lang/String;

    .line 250
    .line 251
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 252
    .line 253
    .line 254
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bowlingType:Ljava/lang/String;

    .line 255
    .line 256
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->dOB:Ljava/lang/String;

    .line 260
    .line 261
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->birthPlace:Ljava/lang/String;

    .line 265
    .line 266
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->imageUrl:Ljava/lang/String;

    .line 270
    .line 271
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 272
    .line 273
    .line 274
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->height:Ljava/lang/String;

    .line 275
    .line 276
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->didyouKnow:Ljava/lang/String;

    .line 280
    .line 281
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->bio:Ljava/lang/String;

    .line 285
    .line 286
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 287
    .line 288
    .line 289
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->isActive:Ljava/lang/Boolean;

    .line 290
    .line 291
    if-eqz p2, :cond_10

    .line 292
    .line 293
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    if-nez p2, :cond_f

    .line 298
    .line 299
    move v0, v2

    .line 300
    :cond_f
    move v1, v0

    .line 301
    :cond_10
    int-to-byte p2, v1

    .line 302
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeByte(B)V

    .line 303
    .line 304
    .line 305
    iget-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;->sitecoreShortGUID:Ljava/lang/String;

    .line 306
    .line 307
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    return-void
.end method
