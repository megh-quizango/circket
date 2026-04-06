.class public Lp0/o$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final j:Lp0/q;


# direct methods
.method public constructor <init>(Lp0/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp0/q;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lp0/o$a;->j:Lp0/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 1

    .line 1
    new-instance p1, Lp0/o;

    .line 2
    .line 3
    iget-object v0, p0, Lp0/o$a;->j:Lp0/q;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lp0/o;-><init>(Lp0/q;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
