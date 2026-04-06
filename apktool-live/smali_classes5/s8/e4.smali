.class public final Ls8/e4;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final j:Lg8/l;

.field public final k:I


# direct methods
.method public constructor <init>(Lg8/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/e4;->j:Lg8/l;

    .line 5
    .line 6
    iput p2, p0, Ls8/e4;->k:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Ls8/e4;->j:Lg8/l;

    .line 2
    .line 3
    iget v1, p0, Ls8/e4;->k:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lg8/l;->replay(I)Ly8/a;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
