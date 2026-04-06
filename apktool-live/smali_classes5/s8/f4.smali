.class public final Ls8/f4;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final j:Lg8/l;

.field public final k:I

.field public final l:J

.field public final m:Ljava/util/concurrent/TimeUnit;

.field public final n:Lg8/v;


# direct methods
.method public constructor <init>(Lg8/l;IJLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/f4;->j:Lg8/l;

    .line 5
    .line 6
    iput p2, p0, Ls8/f4;->k:I

    .line 7
    .line 8
    iput-wide p3, p0, Ls8/f4;->l:J

    .line 9
    .line 10
    iput-object p5, p0, Ls8/f4;->m:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iput-object p6, p0, Ls8/f4;->n:Lg8/v;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 6

    .line 1
    iget-object v4, p0, Ls8/f4;->m:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    iget-object v5, p0, Ls8/f4;->n:Lg8/v;

    .line 4
    .line 5
    iget-object v0, p0, Ls8/f4;->j:Lg8/l;

    .line 6
    .line 7
    iget v1, p0, Ls8/f4;->k:I

    .line 8
    .line 9
    iget-wide v2, p0, Ls8/f4;->l:J

    .line 10
    .line 11
    invoke-virtual/range {v0 .. v5}, Lg8/l;->replay(IJLjava/util/concurrent/TimeUnit;Lg8/v;)Ly8/a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
