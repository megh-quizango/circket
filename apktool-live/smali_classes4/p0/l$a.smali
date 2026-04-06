.class public final Lp0/l$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lp0/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lp0/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final j:Lp0/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lp0/k;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lp0/l$a;->j:Lp0/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Lp0/k0;)Lp0/d0;
    .locals 1

    .line 1
    new-instance p1, Lp0/l;

    .line 2
    .line 3
    iget-object v0, p0, Lp0/l$a;->j:Lp0/k;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Lp0/l;-><init>(Lp0/j;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method
