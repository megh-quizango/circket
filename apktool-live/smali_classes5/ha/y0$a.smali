.class public final Lha/y0$a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lea/r0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lha/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final j:Lha/y0;

.field public final k:J

.field public final l:Ljava/lang/Object;

.field public final m:Li9/e;


# direct methods
.method public constructor <init>(Lha/y0;JLjava/lang/Object;Li9/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lha/y0;",
            "J",
            "Ljava/lang/Object;",
            "Li9/e<",
            "-",
            "Ld9/r0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lha/y0$a;->j:Lha/y0;

    .line 5
    .line 6
    iput-wide p2, p0, Lha/y0$a;->k:J

    .line 7
    .line 8
    iput-object p4, p0, Lha/y0$a;->l:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p5, p0, Lha/y0$a;->m:Li9/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 6

    .line 1
    iget-object v0, p0, Lha/y0$a;->j:Lha/y0;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-wide v1, p0, Lha/y0$a;->k:J

    .line 5
    .line 6
    invoke-virtual {v0}, Lha/y0;->o()J

    .line 7
    .line 8
    .line 9
    move-result-wide v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    cmp-long v1, v1, v3

    .line 11
    .line 12
    if-gez v1, :cond_0

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-void

    .line 16
    :cond_0
    :try_start_1
    iget-object v1, v0, Lha/y0;->q:[Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {v1}, Lkotlin/jvm/internal/s;->d(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-wide v2, p0, Lha/y0$a;->k:J

    .line 22
    .line 23
    sget-object v4, Lha/a1;->a:Lja/x;

    .line 24
    .line 25
    long-to-int v4, v2

    .line 26
    array-length v5, v1

    .line 27
    add-int/lit8 v5, v5, -0x1

    .line 28
    .line 29
    and-int/2addr v4, v5

    .line 30
    aget-object v4, v1, v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    .line 32
    if-eq v4, p0, :cond_1

    .line 33
    .line 34
    monitor-exit v0

    .line 35
    return-void

    .line 36
    :cond_1
    :try_start_2
    sget-object v4, Lha/a1;->a:Lja/x;

    .line 37
    .line 38
    invoke-static {v1, v2, v3, v4}, Lha/a1;->b([Ljava/lang/Object;JLjava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Lha/y0;->j()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 42
    .line 43
    .line 44
    monitor-exit v0

    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v1

    .line 47
    monitor-exit v0

    .line 48
    throw v1
.end method
