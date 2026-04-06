.class public final Ls8/p4;
.super Lg8/h;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lg8/p;


# direct methods
.method public constructor <init>(Lg8/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/h;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/p4;->a:Lg8/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Lg8/i;)V
    .locals 2

    .line 1
    new-instance v0, Ls8/o4;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, v1}, Ls8/o4;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Ls8/p4;->a:Lg8/p;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Lg8/p;->subscribe(Lg8/r;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
