.class public final Lp8/c;
.super Lg8/f;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final k:Lg8/l;


# direct methods
.method public constructor <init>(Lg8/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lg8/f;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp8/c;->k:Lg8/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Lg8/g;)V
    .locals 1

    .line 1
    new-instance v0, Lp8/b;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lp8/b;-><init>(Lg8/g;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lp8/c;->k:Lg8/l;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
