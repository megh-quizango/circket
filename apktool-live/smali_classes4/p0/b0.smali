.class public Lp0/b0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final a:Lp0/z;


# direct methods
.method public constructor <init>()V
    .locals 2

    const-wide/16 v0, 0xfa

    .line 1
    invoke-direct {p0, v0, v1}, Lp0/b0;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lp0/z;

    .line 4
    invoke-direct {v0, p1, p2}, Lf1/m;-><init>(J)V

    .line 5
    iput-object v0, p0, Lp0/b0;->a:Lp0/z;

    return-void
.end method
