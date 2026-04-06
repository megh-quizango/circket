.class public final Lea/z1;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final j:Lea/y;

.field public final k:Lea/i;


# direct methods
.method public constructor <init>(Lea/y;Lea/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lea/y;",
            "Lea/i;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lea/z1;->j:Lea/y;

    .line 5
    .line 6
    iput-object p2, p0, Lea/z1;->k:Lea/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lea/z1;->k:Lea/i;

    .line 2
    .line 3
    iget-object v1, p0, Lea/z1;->j:Lea/y;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lea/i;->m(Lea/y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
