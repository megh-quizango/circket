.class public final Ls8/r6;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls8/i6;


# instance fields
.field public final j:I

.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;


# direct methods
.method public constructor <init>(IJLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Ls8/r6;->j:I

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/r6;->k:J

    .line 7
    .line 8
    iput-object p4, p0, Ls8/r6;->l:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, Ls8/r6;->m:Lg8/v;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ls8/n6;
    .locals 6

    .line 1
    new-instance v0, Ls8/s6;

    .line 2
    .line 3
    iget-object v4, p0, Ls8/r6;->l:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    iget-object v5, p0, Ls8/r6;->m:Lg8/v;

    .line 6
    .line 7
    iget v1, p0, Ls8/r6;->j:I

    .line 8
    .line 9
    iget-wide v2, p0, Ls8/r6;->k:J

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Ls8/s6;-><init>(IJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
