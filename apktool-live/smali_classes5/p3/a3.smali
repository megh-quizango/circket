.class public final Lp3/a3;
.super Lp3/p;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lp3/i2;

.field public final k:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lp3/i2;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp3/a3;->j:Lp3/i2;

    .line 5
    .line 6
    iput-object p2, p0, Lp3/a3;->k:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getKey()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/a3;->j:Lp3/i2;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lp3/a3;->k:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
