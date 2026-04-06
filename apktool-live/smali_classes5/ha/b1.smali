.class public final Lha/b1;
.super Lia/d;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:J

.field public b:Lea/k;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lia/d;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lha/b1;->a:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lia/b;)Z
    .locals 4

    .line 1
    check-cast p1, Lha/y0;

    .line 2
    .line 3
    iget-wide v0, p0, Lha/b1;->a:J

    .line 4
    .line 5
    const-wide/16 v2, 0x0

    .line 6
    .line 7
    cmp-long v0, v0, v2

    .line 8
    .line 9
    if-ltz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    iget-wide v0, p1, Lha/y0;->r:J

    .line 14
    .line 15
    iget-wide v2, p1, Lha/y0;->s:J

    .line 16
    .line 17
    cmp-long v2, v0, v2

    .line 18
    .line 19
    if-gez v2, :cond_1

    .line 20
    .line 21
    iput-wide v0, p1, Lha/y0;->s:J

    .line 22
    .line 23
    :cond_1
    iput-wide v0, p0, Lha/b1;->a:J

    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1
.end method

.method public final b(Lia/b;)[Li9/e;
    .locals 4

    .line 1
    check-cast p1, Lha/y0;

    .line 2
    .line 3
    iget-wide v0, p0, Lha/b1;->a:J

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    iput-wide v2, p0, Lha/b1;->a:J

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    iput-object v2, p0, Lha/b1;->b:Lea/k;

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1}, Lha/y0;->v(J)[Li9/e;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
