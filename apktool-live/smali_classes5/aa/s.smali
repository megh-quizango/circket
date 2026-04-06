.class public final Laa/s;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lt9/a;


# instance fields
.field public final synthetic j:Laa/h;


# direct methods
.method public constructor <init>(Laa/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Laa/s;->j:Laa/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, Laa/s;->j:Laa/h;

    .line 2
    .line 3
    invoke-interface {v0}, Laa/h;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
