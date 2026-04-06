.class public Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field private picture:I

.field private winnername:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;->picture:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;->winnername:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getPicture()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;->picture:I

    .line 2
    .line 3
    return v0
.end method

.method public getWinnername()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;->winnername:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setPicture(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;->picture:I

    .line 2
    .line 3
    return-void
.end method

.method public setWinnername(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/livecricket/matchupdate/fastcricketscore/App_Query_Data/ModelData/WinnerListModel;->winnername:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
