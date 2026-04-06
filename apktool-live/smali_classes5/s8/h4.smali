.class public final Ls8/h4;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final j:Lg8/l;

.field public final k:J

.field public final l:Ljava/util/concurrent/TimeUnit;

.field public final m:Lg8/v;


# direct methods
.method public constructor <init>(Lg8/l;JLjava/util/concurrent/TimeUnit;Lg8/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/h4;->j:Lg8/l;

    .line 5
    .line 6
    iput-wide p2, p0, Ls8/h4;->k:J

    .line 7
    .line 8
    iput-object p4, p0, Ls8/h4;->l:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, Ls8/h4;->m:Lg8/v;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Ls8/h4;->l:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    iget-object v1, p0, Ls8/h4;->m:Lg8/v;

    .line 4
    .line 5
    iget-object v2, p0, Ls8/h4;->j:Lg8/l;

    .line 6
    .line 7
    iget-wide v3, p0, Ls8/h4;->k:J

    .line 8
    .line 9
    invoke-virtual {v2, v3, v4, v0, v1}, Lg8/l;->replay(JLjava/util/concurrent/TimeUnit;Lg8/v;)Ly8/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
