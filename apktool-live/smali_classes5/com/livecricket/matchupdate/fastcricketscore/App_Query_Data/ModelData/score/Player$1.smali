.class Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player$1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroid/os/Parcelable$Creator<",
        "Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;",
        ">;"
    }
.end annotation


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
.method public createFromParcel(Landroid/os/Parcel;)Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;
    .locals 1

    .line 2
    new-instance v0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;

    invoke-direct {v0, p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;-><init>(Landroid/os/Parcel;)V

    return-object v0
.end method

.method public bridge synthetic createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player$1;->createFromParcel(Landroid/os/Parcel;)Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;

    move-result-object p1

    return-object p1
.end method

.method public newArray(I)[Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;
    .locals 0

    .line 2
    new-array p1, p1, [Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;

    return-object p1
.end method

.method public bridge synthetic newArray(I)[Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player$1;->newArray(I)[Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/score/Player;

    move-result-object p1

    return-object p1
.end method
