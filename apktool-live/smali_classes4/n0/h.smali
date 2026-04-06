.class public Ln0/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ln0/a;


# instance fields
.field public final a:J

.field public final b:Ln0/g;


# direct methods
.method public constructor <init>(Ljava/lang/String;J)V
    .locals 1

    .line 1
    new-instance v0, Ln0/f;

    invoke-direct {v0, p1}, Ln0/f;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0, p2, p3}, Ln0/h;-><init>(Ln0/g;J)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;J)V
    .locals 1

    .line 2
    new-instance v0, Lg0/n;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p1, v0, Lg0/n;->j:Ljava/lang/String;

    iput-object p2, v0, Lg0/n;->k:Ljava/lang/String;

    .line 4
    invoke-direct {p0, v0, p3, p4}, Ln0/h;-><init>(Ln0/g;J)V

    return-void
.end method

.method public constructor <init>(Ln0/g;J)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-wide p2, p0, Ln0/h;->a:J

    .line 7
    iput-object p1, p0, Ln0/h;->b:Ln0/g;

    return-void
.end method
