.class public final synthetic Landroidx/lifecycle/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/lifecycle/Observer;


# instance fields
.field public final synthetic j:Lga/w;


# direct methods
.method public synthetic constructor <init>(Lga/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/lifecycle/e;->j:Lga/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/e;->j:Lga/w;

    .line 2
    .line 3
    invoke-static {v0, p1}, Landroidx/lifecycle/FlowLiveDataConversions$asFlow$1;->b(Lga/w;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
