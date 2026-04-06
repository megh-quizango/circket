.class public final Ls8/u3;
.super Ls8/a;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Ls8/v3;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ls8/v3;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ls8/a;-><init>(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ls8/u3;->k:Ls8/v3;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final subscribeActual(Lg8/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/u3;->k:Ls8/v3;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ls8/v3;->subscribe(Lg8/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
