.class public abstract Lg8/l;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Lg8/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lg8/p;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static amb(Ljava/lang/Iterable;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/r;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, v1, p0}, Ls8/r;-><init>([Lg8/p;Ljava/lang/Iterable;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public static varargs ambArray([Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "sources is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    aget-object p0, p0, v0

    .line 19
    .line 20
    invoke-static {p0}, Lg8/l;->wrap(Lg8/p;)Lg8/l;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Ls8/r;

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-direct {v0, p0, v1}, Ls8/r;-><init>([Lg8/p;Ljava/lang/Iterable;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public static bufferSize()I
    .locals 1

    .line 1
    sget v0, Lg8/f;->j:I

    .line 2
    .line 3
    return v0
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/m;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "T9:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/m;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 58
    const-string p9, "source1 is null"

    invoke-static {p0, p9}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    const-string p0, "source7 is null"

    invoke-static {p6, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    const-string p0, "source8 is null"

    invoke-static {p7, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    const-string p0, "source9 is null"

    invoke-static {p8, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/l;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/l;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 49
    const-string p8, "source1 is null"

    invoke-static {p0, p8}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    const-string p0, "source7 is null"

    invoke-static {p6, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    const-string p0, "source8 is null"

    invoke-static {p7, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/k;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/k;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 41
    const-string p7, "source1 is null"

    invoke-static {p0, p7}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    const-string p0, "source7 is null"

    invoke-static {p6, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/j;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/j;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 34
    const-string p6, "source1 is null"

    invoke-static {p0, p6}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/i;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/i;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 28
    const-string p5, "source1 is null"

    invoke-static {p0, p5}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/h;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/h;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 23
    const-string p4, "source1 is null"

    invoke-static {p0, p4}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lg8/p;Lk8/g;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/g;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 19
    const-string p3, "source1 is null"

    invoke-static {p0, p3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static combineLatest(Lg8/p;Lg8/p;Lk8/c;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 14
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "f is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    new-instance v0, La4/g;

    const/16 v1, 0x10

    invoke-direct {v0, p2, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 18
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result p2

    const/4 v1, 0x2

    new-array v1, v1, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v0, p2, v1}, Lg8/l;->combineLatest(Lk8/n;I[Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Ljava/lang/Iterable;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lg8/l;->combineLatest(Ljava/lang/Iterable;Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest(Ljava/lang/Iterable;Lk8/n;I)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 3
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    shl-int/lit8 v5, p2, 0x1

    .line 6
    new-instance v1, Ls8/t0;

    const/4 v2, 0x0

    const/4 v6, 0x0

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, Ls8/t0;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    return-object v1
.end method

.method public static varargs combineLatest(Lk8/n;I[Lg8/p;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {p2, p0, p1}, Lg8/l;->combineLatest([Lg8/p;Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest([Lg8/p;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 7
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lg8/l;->combineLatest([Lg8/p;Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatest([Lg8/p;Lk8/n;I)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 8
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    array-length v0, p0

    if-nez v0, :cond_0

    .line 10
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p0

    return-object p0

    .line 11
    :cond_0
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    shl-int/lit8 v5, p2, 0x1

    .line 13
    new-instance v1, Ls8/t0;

    const/4 v3, 0x0

    const/4 v6, 0x0

    move-object v2, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, Ls8/t0;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    return-object v1
.end method

.method public static combineLatestDelayError(Ljava/lang/Iterable;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 8
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lg8/l;->combineLatestDelayError(Ljava/lang/Iterable;Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError(Ljava/lang/Iterable;Lk8/n;I)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 9
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    shl-int/lit8 v5, p2, 0x1

    .line 12
    new-instance v1, Ls8/t0;

    const/4 v2, 0x0

    const/4 v6, 0x1

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, Ls8/t0;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    return-object v1
.end method

.method public static varargs combineLatestDelayError(Lk8/n;I[Lg8/p;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    invoke-static {p2, p0, p1}, Lg8/l;->combineLatestDelayError([Lg8/p;Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError([Lg8/p;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, v0}, Lg8/l;->combineLatestDelayError([Lg8/p;Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static combineLatestDelayError([Lg8/p;Lk8/n;I)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 3
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    const-string v0, "combiner is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    array-length v0, p0

    if-nez v0, :cond_0

    .line 6
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p0

    return-object p0

    :cond_0
    shl-int/lit8 v4, p2, 0x1

    .line 7
    new-instance v0, Ls8/t0;

    const/4 v2, 0x0

    const/4 v5, 0x1

    move-object v1, p0

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, Ls8/t0;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    return-object v0
.end method

.method public static concat(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, v0}, Lg8/l;->concat(Lg8/p;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lg8/p;I)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "prefetch"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 6
    new-instance v0, Ls8/x0;

    sget-object v1, Lm8/i;->a:Lb4/c;

    sget-object v2, Lx8/f;->j:Lx8/f;

    invoke-direct {v0, p0, v1, p1, v2}, Ls8/x0;-><init>(Lg8/p;Lk8/n;ILx8/f;)V

    return-object v0
.end method

.method public static concat(Lg8/p;Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 7
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    .line 9
    new-array v0, v0, [Lg8/p;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lg8/p;Lg8/p;Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 10
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    .line 13
    new-array v0, v0, [Lg8/p;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Lg8/p;Lg8/p;Lg8/p;Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 14
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    .line 18
    new-array v0, v0, [Lg8/p;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    const/4 p0, 0x1

    aput-object p1, v0, p0

    const/4 p0, 0x2

    aput-object p2, v0, p0

    const/4 p0, 0x3

    aput-object p3, v0, p0

    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concat(Ljava/lang/Iterable;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v1, v2}, Lg8/l;->concatMapDelayError(Lk8/n;IZ)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArray([Lg8/p;)Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 15
    .line 16
    invoke-static {p0}, Lg8/l;->wrap(Lg8/p;)Lg8/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    new-instance v0, Ls8/x0;

    .line 22
    .line 23
    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    sget-object v1, Lm8/i;->a:Lb4/c;

    .line 28
    .line 29
    invoke-static {}, Lg8/l;->bufferSize()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    sget-object v3, Lx8/f;->k:Lx8/f;

    .line 34
    .line 35
    invoke-direct {v0, p0, v1, v2, v3}, Ls8/x0;-><init>(Lg8/p;Lk8/n;ILx8/f;)V

    .line 36
    .line 37
    .line 38
    return-object v0
.end method

.method public static varargs concatArrayDelayError([Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    array-length v0, p0

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    array-length v0, p0

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    aget-object p0, p0, v0

    .line 15
    .line 16
    invoke-static {p0}, Lg8/l;->wrap(Lg8/p;)Lg8/l;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-static {p0}, Lg8/l;->concatDelayError(Lg8/p;)Lg8/l;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public static varargs concatArrayEager(II[Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p2}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p2

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x0

    invoke-virtual {p2, v0, p0, p1, v1}, Lg8/l;->concatMapEagerDelayError(Lk8/n;IIZ)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArrayEager([Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-static {v0, v1, p0}, Lg8/l;->concatArrayEager(II[Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArrayEagerDelayError(II[Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p2}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p2

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x1

    invoke-virtual {p2, v0, p0, p1, v1}, Lg8/l;->concatMapEagerDelayError(Lk8/n;IIZ)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs concatArrayEagerDelayError([Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-static {v0, v1, p0}, Lg8/l;->concatArrayEagerDelayError(II[Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatDelayError(Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lg8/l;->concatDelayError(Lg8/p;IZ)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatDelayError(Lg8/p;IZ)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "IZ)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "prefetch is null"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 6
    new-instance v0, Ls8/x0;

    sget-object v1, Lm8/i;->a:Lb4/c;

    if-eqz p2, :cond_0

    sget-object p2, Lx8/f;->l:Lx8/f;

    goto :goto_0

    :cond_0
    sget-object p2, Lx8/f;->k:Lx8/f;

    :goto_0
    invoke-direct {v0, p0, v1, p1, p2}, Ls8/x0;-><init>(Lg8/p;Lk8/n;ILx8/f;)V

    return-object v0
.end method

.method public static concatDelayError(Ljava/lang/Iterable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->concatDelayError(Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-static {p0, v0, v1}, Lg8/l;->concatEager(Lg8/p;II)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Lg8/p;II)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "II)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p0}, Lg8/l;->wrap(Lg8/p;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, v0, p1, p2}, Lg8/l;->concatMapEager(Lk8/n;II)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Ljava/lang/Iterable;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-static {p0, v0, v1}, Lg8/l;->concatEager(Ljava/lang/Iterable;II)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static concatEager(Ljava/lang/Iterable;II)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;II)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, p2, v1}, Lg8/l;->concatMapEagerDelayError(Lk8/n;IIZ)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static create(Lg8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/i1;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls8/i1;-><init>(Lg8/n;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static defer(Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "supplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/p1;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls8/p1;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static empty()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls8/s2;->j:Ls8/s2;

    .line 2
    .line 3
    return-object v0
.end method

.method public static error(Ljava/lang/Throwable;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Throwable;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "exception is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lh0/a;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 5
    invoke-static {v0}, Lg8/l;->error(Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static error(Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "errorSupplier is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/t2;

    invoke-direct {v0, p0}, Ls8/t2;-><init>(Ljava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public static varargs fromArray([Ljava/lang/Object;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "items is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    array-length v0, p0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    array-length v0, p0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    aget-object p0, p0, v0

    .line 20
    .line 21
    invoke-static {p0}, Lg8/l;->just(Ljava/lang/Object;)Lg8/l;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_1
    new-instance v0, Ls8/j3;

    .line 27
    .line 28
    invoke-direct {v0, p0}, Ls8/j3;-><init>([Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method

.method public static fromCallable(Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TT;>;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "supplier is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/k3;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls8/k3;-><init>(Ljava/util/concurrent/Callable;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;)Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "future is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/l3;

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, p0, v1, v2, v3}, Ls8/l3;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    return-object v0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "future is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/l3;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/l3;-><init>(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)V

    return-object v0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-static {p0, p1, p2, p3}, Lg8/l;->fromFuture(Ljava/util/concurrent/Future;JLjava/util/concurrent/TimeUnit;)Lg8/l;

    move-result-object p0

    .line 8
    invoke-virtual {p0, p4}, Lg8/l;->subscribeOn(Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static fromFuture(Ljava/util/concurrent/Future;Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Future<",
            "+TT;>;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    const-string v0, "scheduler is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p0}, Lg8/l;->fromFuture(Ljava/util/concurrent/Future;)Lg8/l;

    move-result-object p0

    .line 11
    invoke-virtual {p0, p1}, Lg8/l;->subscribeOn(Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static fromIterable(Ljava/lang/Iterable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/n3;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls8/n3;-><init>(Ljava/lang/Iterable;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static fromPublisher(Lza/a;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lza/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "publisher is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/p3;

    .line 7
    .line 8
    invoke-direct {v0, p0}, Ls8/p3;-><init>(Lza/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lk8/b;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "generator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v0, Lo3/x;

    const/4 v1, 0x7

    invoke-direct {v0, p1, v1}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 8
    sget-object p1, Lm8/i;->d:Lb4/c;

    invoke-static {p0, v0, p1}, Lg8/l;->generate(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lk8/b;Lk8/f;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lk8/b;",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    const-string v0, "generator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v0, Lo3/x;

    const/4 v1, 0x7

    invoke-direct {v0, p1, v1}, Lo3/x;-><init>(Ljava/lang/Object;I)V

    .line 11
    invoke-static {p0, v0, p2}, Lg8/l;->generate(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lk8/c;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 12
    sget-object v0, Lm8/i;->d:Lb4/c;

    invoke-static {p0, p1, v0}, Lg8/l;->generate(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static generate(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TS;>;",
            "Lk8/c;",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 13
    const-string v0, "initialState is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string v0, "generator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "disposeState is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Ls8/s3;

    invoke-direct {v0, p0, p1, p2}, Ls8/s3;-><init>(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)V

    return-object v0
.end method

.method public static generate(Lk8/f;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "generator is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lm8/i;->h:Lb9/b;

    .line 3
    new-instance v1, Lm8/g;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Lm8/g;-><init>(Lk8/f;I)V

    .line 4
    sget-object p0, Lm8/i;->d:Lb4/c;

    .line 5
    invoke-static {v0, v1, p0}, Lg8/l;->generate(Ljava/util/concurrent/Callable;Lk8/c;Lk8/f;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JJLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v5, Lb9/f;->a:Lg8/v;

    move-wide v0, p0

    move-wide v2, p2

    move-object v4, p4

    .line 2
    invoke-static/range {v0 .. v5}, Lg8/l;->interval(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 5
    const-string v0, "unit is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "scheduler is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v1, Ls8/j4;

    const-wide/16 v2, 0x0

    invoke-static {v2, v3, p0, p1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    invoke-static {v2, v3, p2, p3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    move-wide v2, p0

    move-object v6, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Ls8/j4;-><init>(JJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    return-object v1
.end method

.method public static interval(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 3
    sget-object v5, Lb9/f;->a:Lg8/v;

    move-wide v2, p0

    move-wide v0, p0

    move-object v4, p2

    .line 4
    invoke-static/range {v0 .. v5}, Lg8/l;->interval(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static interval(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    move-wide v2, p0

    move-wide v0, p0

    move-object v4, p2

    move-object v5, p3

    .line 8
    invoke-static/range {v0 .. v5}, Lg8/l;->interval(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static intervalRange(JJJJLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v9, Lb9/f;->a:Lg8/v;

    move-wide v0, p0

    move-wide v2, p2

    move-wide v4, p4

    move-wide/from16 v6, p6

    move-object/from16 v8, p8

    .line 2
    invoke-static/range {v0 .. v9}, Lg8/l;->intervalRange(JJJJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static intervalRange(JJJJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJJJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    move-wide/from16 v0, p2

    move-wide/from16 v2, p4

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    const-wide/16 v4, 0x0

    cmp-long v6, v0, v4

    if-ltz v6, :cond_3

    if-nez v6, :cond_0

    .line 3
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object v0

    invoke-virtual {v0, v2, v3, v9, v10}, Lg8/l;->delay(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object v0

    return-object v0

    :cond_0
    const-wide/16 v6, 0x1

    sub-long/2addr v0, v6

    add-long/2addr v0, p0

    cmp-long v6, p0, v4

    if-lez v6, :cond_2

    cmp-long v6, v0, v4

    if-ltz v6, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 5
    :cond_2
    :goto_0
    const-string v6, "unit is null"

    invoke-static {v9, v6}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v6, "scheduler is null"

    invoke-static {v10, v6}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    move-wide v6, v0

    .line 7
    new-instance v0, Ls8/l4;

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    move-wide/from16 v11, p6

    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v3

    move-wide v13, v6

    move-wide v7, v3

    move-wide v3, v13

    move-wide v5, v1

    move-wide v1, p0

    invoke-direct/range {v0 .. v10}, Ls8/l4;-><init>(JJJJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    return-object v0

    .line 8
    :cond_3
    new-instance v2, Ljava/lang/IllegalArgumentException;

    const-string v3, "count >= 0 required but it was "

    .line 9
    invoke-static {v0, v1, v3}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-direct {v2, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v2
.end method

.method public static just(Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "item is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/n4;

    invoke-direct {v0, p0}, Ls8/n4;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    filled-new-array {p0, p1, p2}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 10
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    filled-new-array {p0, p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 15
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    const-string v0, "item5 is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    filled-new-array {p0, p1, p2, p3, p4}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 21
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    const-string v0, "item5 is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    const-string v0, "item6 is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    filled-new-array/range {p0 .. p5}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 28
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    const-string v0, "item5 is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    const-string v0, "item6 is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    const-string v0, "item7 is null"

    invoke-static {p6, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    filled-new-array/range {p0 .. p6}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 36
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    const-string v0, "item5 is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    const-string v0, "item6 is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    const-string v0, "item7 is null"

    invoke-static {p6, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    const-string v0, "item8 is null"

    invoke-static {p7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    filled-new-array/range {p0 .. p7}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 45
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    const-string v0, "item5 is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    const-string v0, "item6 is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    const-string v0, "item7 is null"

    invoke-static {p6, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    const-string v0, "item8 is null"

    invoke-static {p7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    const-string v0, "item9 is null"

    invoke-static {p8, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    filled-new-array/range {p0 .. p8}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static just(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;TT;TT;TT;TT;TT;TT;TT;TT;TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 55
    const-string v0, "item1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    const-string v0, "item2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    const-string v0, "item3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    const-string v0, "item4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    const-string v0, "item5 is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    const-string v0, "item6 is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    const-string v0, "item7 is null"

    invoke-static {p6, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    const-string v0, "item8 is null"

    invoke-static {p7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    const-string v0, "item9 is null"

    invoke-static {p8, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    const-string v0, "item10 is null"

    invoke-static {p9, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    filled-new-array/range {p0 .. p9}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lg8/p;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v1, Ls8/x2;

    sget-object v3, Lm8/i;->a:Lb4/c;

    const v5, 0x7fffffff

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    const/4 v4, 0x0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Ls8/x2;-><init>(Lg8/p;Lk8/n;ZII)V

    return-object v1
.end method

.method public static merge(Lg8/p;I)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, "maxConcurrency"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 8
    new-instance v1, Ls8/x2;

    sget-object v3, Lm8/i;->a:Lb4/c;

    const/4 v4, 0x0

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v2, p0

    move v5, p1

    invoke-direct/range {v1 .. v6}, Ls8/x2;-><init>(Lg8/p;Lk8/n;ZII)V

    return-object v1
.end method

.method public static merge(Lg8/p;Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    .line 11
    new-array v1, v0, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    sget-object p1, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, p1, v2, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lg8/p;Lg8/p;Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 12
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    .line 15
    new-array v1, v0, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    invoke-static {v1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    sget-object p1, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, p1, v2, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Lg8/p;Lg8/p;Lg8/p;Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 16
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    .line 20
    new-array v1, v0, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p0, 0x2

    aput-object p2, v1, p0

    const/4 p0, 0x3

    aput-object p3, v1, p0

    invoke-static {v1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p0

    sget-object p1, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, p1, v2, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, v0}, Lg8/l;->flatMap(Lk8/n;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, v0, p1}, Lg8/l;->flatMap(Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static merge(Ljava/lang/Iterable;II)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;II)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p1, p2}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArray(II[Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p2

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x0

    invoke-virtual {p2, v0, v1, p0, p1}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArray([Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object v0

    sget-object v1, Lm8/i;->a:Lb4/c;

    array-length p0, p0

    invoke-virtual {v0, v1, p0}, Lg8/l;->flatMap(Lk8/n;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArrayDelayError(II[Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(II[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p2

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x1

    invoke-virtual {p2, v0, v1, p0, p1}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static varargs mergeArrayDelayError([Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p0}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object v0

    sget-object v1, Lm8/i;->a:Lb4/c;

    const/4 v2, 0x1

    array-length p0, p0

    invoke-virtual {v0, v1, v2, p0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lg8/p;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v1, Ls8/x2;

    sget-object v3, Lm8/i;->a:Lb4/c;

    const v5, 0x7fffffff

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    const/4 v4, 0x1

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, Ls8/x2;-><init>(Lg8/p;Lk8/n;ZII)V

    return-object v1
.end method

.method public static mergeDelayError(Lg8/p;I)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, "maxConcurrency"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 8
    new-instance v1, Ls8/x2;

    sget-object v3, Lm8/i;->a:Lb4/c;

    const/4 v4, 0x1

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v2, p0

    move v5, p1

    invoke-direct/range {v1 .. v6}, Ls8/x2;-><init>(Lg8/p;Lk8/n;ZII)V

    return-object v1
.end method

.method public static mergeDelayError(Lg8/p;Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    .line 11
    new-array v1, v0, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p1

    sget-object v1, Lm8/i;->a:Lb4/c;

    invoke-virtual {p1, v1, p0, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lg8/p;Lg8/p;Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 12
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    .line 15
    new-array v1, v0, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p1, 0x2

    aput-object p2, v1, p1

    invoke-static {v1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p1

    sget-object p2, Lm8/i;->a:Lb4/c;

    invoke-virtual {p1, p2, p0, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Lg8/p;Lg8/p;Lg8/p;Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 16
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v0, "source3 is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    const-string v0, "source4 is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x4

    .line 20
    new-array v1, v0, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    const/4 p1, 0x2

    aput-object p2, v1, p1

    const/4 p1, 0x3

    aput-object p3, v1, p1

    invoke-static {v1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    move-result-object p1

    sget-object p2, Lm8/i;->a:Lb4/c;

    invoke-virtual {p1, p2, p0, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Lg8/l;->flatMap(Lk8/n;Z)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, p1}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static mergeDelayError(Ljava/lang/Iterable;II)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;II)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p0}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p0

    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, p1, p2}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static never()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls8/c5;->j:Ls8/c5;

    .line 2
    .line 3
    return-object v0
.end method

.method public static range(II)Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lg8/l<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    if-ltz p1, :cond_3

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    if-ne p1, v0, :cond_1

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {p0}, Lg8/l;->just(Ljava/lang/Object;)Lg8/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_1
    int-to-long v0, p0

    .line 23
    add-int/lit8 v2, p1, -0x1

    .line 24
    .line 25
    int-to-long v2, v2

    .line 26
    add-long/2addr v0, v2

    .line 27
    const-wide/32 v2, 0x7fffffff

    .line 28
    .line 29
    .line 30
    cmp-long v0, v0, v2

    .line 31
    .line 32
    if-gtz v0, :cond_2

    .line 33
    .line 34
    new-instance v0, Ls8/s5;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1}, Ls8/s5;-><init>(II)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    const-string p1, "Integer overflow"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 49
    .line 50
    const-string v0, "count >= 0 required but it was "

    .line 51
    .line 52
    invoke-static {p1, v0}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw p0
.end method

.method public static rangeLong(JJ)Lg8/l;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p2, v0

    .line 4
    .line 5
    if-ltz v2, :cond_4

    .line 6
    .line 7
    if-nez v2, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-wide/16 v2, 0x1

    .line 15
    .line 16
    cmp-long v4, p2, v2

    .line 17
    .line 18
    if-nez v4, :cond_1

    .line 19
    .line 20
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    invoke-static {p0}, Lg8/l;->just(Ljava/lang/Object;)Lg8/l;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0

    .line 29
    :cond_1
    sub-long v2, p2, v2

    .line 30
    .line 31
    add-long/2addr v2, p0

    .line 32
    cmp-long v4, p0, v0

    .line 33
    .line 34
    if-lez v4, :cond_3

    .line 35
    .line 36
    cmp-long v0, v2, v0

    .line 37
    .line 38
    if-ltz v0, :cond_2

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 42
    .line 43
    const-string p1, "Overflow! start + count is bigger than Long.MAX_VALUE"

    .line 44
    .line 45
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_3
    :goto_0
    new-instance v0, Ls8/t5;

    .line 50
    .line 51
    invoke-direct {v0, p0, p1, p2, p3}, Ls8/t5;-><init>(JJ)V

    .line 52
    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 56
    .line 57
    const-string p1, "count >= 0 required but it was "

    .line 58
    .line 59
    invoke-static {p2, p3, p1}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw p0
.end method

.method public static sequenceEqual(Lg8/p;Lg8/p;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->j:Lb4/c;

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-static {p0, p1, v0, v1}, Lg8/l;->sequenceEqual(Lg8/p;Lg8/p;Lk8/d;I)Lg8/w;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lg8/p;Lg8/p;I)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "I)",
            "Lg8/w;"
        }
    .end annotation

    .line 8
    sget-object v0, Lm8/i;->j:Lb4/c;

    invoke-static {p0, p1, v0, p2}, Lg8/l;->sequenceEqual(Lg8/p;Lg8/p;Lk8/d;I)Lg8/w;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lg8/p;Lg8/p;Lk8/d;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/d;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 2
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, p1, p2, v0}, Lg8/l;->sequenceEqual(Lg8/p;Lg8/p;Lk8/d;I)Lg8/w;

    move-result-object p0

    return-object p0
.end method

.method public static sequenceEqual(Lg8/p;Lg8/p;Lk8/d;I)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/d;",
            "I)",
            "Lg8/w;"
        }
    .end annotation

    .line 3
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "isEqual is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "bufferSize"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 7
    new-instance v0, Ls8/q7;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/q7;-><init>(Lg8/p;Lg8/p;Lk8/d;I)V

    return-object v0
.end method

.method public static switchOnNext(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, v0}, Lg8/l;->switchOnNext(Lg8/p;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static switchOnNext(Lg8/p;I)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 3
    new-instance v0, Ls8/h8;

    sget-object v1, Lm8/i;->a:Lb4/c;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v1, p1, v2}, Ls8/h8;-><init>(Lg8/p;Lk8/n;IZ)V

    return-object v0
.end method

.method public static switchOnNextDelayError(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-static {p0, v0}, Lg8/l;->switchOnNextDelayError(Lg8/p;I)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static switchOnNextDelayError(Lg8/p;I)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "prefetch"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    new-instance v0, Ls8/h8;

    sget-object v1, Lm8/i;->a:Lb4/c;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v1, p1, v2}, Ls8/h8;-><init>(Lg8/p;Lk8/n;IZ)V

    return-object v0
.end method

.method public static timer(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-static {p0, p1, p2, v0}, Lg8/l;->timer(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static timer(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 3
    const-string v0, "unit is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "scheduler is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/j9;

    const-wide/16 v1, 0x0

    invoke-static {p0, p1, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/j9;-><init>(JLjava/util/concurrent/TimeUnit;Lg8/v;)V

    return-object v0
.end method

.method public static unsafeCreate(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lg8/l;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Ls8/q3;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Ls8/q3;-><init>(Lg8/p;)V

    .line 13
    .line 14
    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string v0, "unsafeCreate(Observable) should be upgraded"

    .line 19
    .line 20
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static using(Ljava/util/concurrent/Callable;Lk8/n;Lk8/f;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lk8/n;",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, p1, p2, v0}, Lg8/l;->using(Ljava/util/concurrent/Callable;Lk8/n;Lk8/f;Z)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static using(Ljava/util/concurrent/Callable;Lk8/n;Lk8/f;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "D:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TD;>;",
            "Lk8/n;",
            "Lk8/f;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    const-string v0, "resourceSupplier is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "sourceSupplier is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "disposer is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/p9;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/p9;-><init>(Ljava/util/concurrent/Callable;Lk8/n;Lk8/f;Z)V

    return-object v0
.end method

.method public static wrap(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "source is null"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p0, Lg8/l;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    check-cast p0, Lg8/l;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance v0, Ls8/q3;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Ls8/q3;-><init>(Lg8/p;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/m;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "T9:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/m;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 63
    const-string p9, "source1 is null"

    invoke-static {p0, p9}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    const-string p0, "source7 is null"

    invoke-static {p6, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    const-string p0, "source8 is null"

    invoke-static {p7, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    const-string p0, "source9 is null"

    invoke-static {p8, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 72
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/l;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "T8:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/l;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 54
    const-string p8, "source1 is null"

    invoke-static {p0, p8}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 57
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    const-string p0, "source7 is null"

    invoke-static {p6, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    const-string p0, "source8 is null"

    invoke-static {p7, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/k;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "T7:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/k;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 46
    const-string p7, "source1 is null"

    invoke-static {p0, p7}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    const-string p0, "source7 is null"

    invoke-static {p6, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/j;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "T6:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/j;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 39
    const-string p6, "source1 is null"

    invoke-static {p0, p6}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    const-string p0, "source6 is null"

    invoke-static {p5, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/i;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "T5:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/i;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 33
    const-string p5, "source1 is null"

    invoke-static {p0, p5}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    const-string p0, "source5 is null"

    invoke-static {p4, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/h;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/h;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 28
    const-string p4, "source1 is null"

    invoke-static {p0, p4}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    const-string p0, "source4 is null"

    invoke-static {p3, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lg8/p;Lk8/g;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/g;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 24
    const-string p3, "source1 is null"

    invoke-static {p0, p3}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    const-string p0, "source2 is null"

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    const-string p0, "source3 is null"

    invoke-static {p2, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    const-string p0, "f is null"

    const/4 p1, 0x0

    invoke-static {p1, p0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p1
.end method

.method public static zip(Lg8/p;Lg8/p;Lk8/c;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 9
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "f is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v0, La4/g;

    const/16 v1, 0x10

    invoke-direct {v0, p2, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 13
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result p2

    const/4 v1, 0x2

    new-array v1, v1, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v0, v2, p2, v1}, Lg8/l;->zipArray(Lk8/n;ZI[Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lg8/p;Lg8/p;Lk8/c;Z)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/c;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 14
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "f is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    new-instance v0, La4/g;

    const/16 v1, 0x10

    invoke-direct {v0, p2, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 18
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result p2

    const/4 v1, 0x2

    new-array v1, v1, [Lg8/p;

    const/4 v2, 0x0

    aput-object p0, v1, v2

    const/4 p0, 0x1

    aput-object p1, v1, p0

    invoke-static {v0, p3, p2, v1}, Lg8/l;->zipArray(Lk8/n;ZI[Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lg8/p;Lg8/p;Lk8/c;ZI)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/c;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 19
    const-string v0, "source1 is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string v0, "source2 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string v0, "f is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    new-instance v0, La4/g;

    const/16 v1, 0x10

    invoke-direct {v0, p2, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    const/4 p2, 0x2

    .line 23
    new-array p2, p2, [Lg8/p;

    const/4 v1, 0x0

    aput-object p0, p2, v1

    const/4 p0, 0x1

    aput-object p1, p2, p0

    invoke-static {v0, p3, p4, p2}, Lg8/l;->zipArray(Lk8/n;ZI[Lg8/p;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Lg8/p;Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 4
    const-string v0, "zipper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ls8/k9;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, Ls8/k9;-><init>(Lg8/p;I)V

    .line 7
    new-instance p0, Lm8/h;

    const/4 v1, 0x3

    invoke-direct {p0, p1, v1}, Lm8/h;-><init>(Lk8/n;I)V

    .line 8
    invoke-virtual {v0, p0}, Lg8/l;->flatMap(Lk8/n;)Lg8/l;

    move-result-object p0

    return-object p0
.end method

.method public static zip(Ljava/lang/Iterable;Lk8/n;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "zipper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "sources is null"

    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v1, Ls8/oa;

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    const/4 v6, 0x0

    const/4 v2, 0x0

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v6}, Ls8/oa;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    return-object v1
.end method

.method public static varargs zipArray(Lk8/n;ZI[Lg8/p;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "ZI[",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    array-length v0, p3

    .line 2
    if-nez v0, :cond_0

    .line 3
    .line 4
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0

    .line 9
    :cond_0
    const-string v0, "zipper is null"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v0, "bufferSize"

    .line 15
    .line 16
    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance v1, Ls8/oa;

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    move-object v4, p0

    .line 23
    move v6, p1

    .line 24
    move v5, p2

    .line 25
    move-object v2, p3

    .line 26
    invoke-direct/range {v1 .. v6}, Ls8/oa;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method

.method public static zipIterable(Ljava/lang/Iterable;Lk8/n;ZI)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "zipper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sources is null"

    .line 7
    .line 8
    invoke-static {p0, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "bufferSize"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ls8/oa;

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    move-object v3, p0

    .line 20
    move-object v4, p1

    .line 21
    move v6, p2

    .line 22
    move v5, p3

    .line 23
    invoke-direct/range {v1 .. v6}, Ls8/oa;-><init>([Lg8/p;Ljava/lang/Iterable;Lk8/n;IZ)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method


# virtual methods
.method public final all(Lk8/o;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/o;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/o;-><init>(Lg8/p;Lk8/o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final ambWith(Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [Lg8/p;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aput-object p1, v0, v1

    .line 14
    .line 15
    invoke-static {v0}, Lg8/l;->ambArray([Lg8/p;)Lg8/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final any(Lk8/o;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/t;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/t;-><init>(Lg8/p;Lk8/o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final as(Lg8/m;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/m;",
            ")TR;"
        }
    .end annotation

    .line 1
    const-string v0, "converter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/ClassCastException;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p1
.end method

.method public final b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;
    .locals 7

    .line 1
    const-string v0, "onNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onError is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "onComplete is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, Ls8/k2;

    .line 17
    .line 18
    move-object v2, p0

    .line 19
    move-object v3, p1

    .line 20
    move-object v4, p2

    .line 21
    move-object v5, p3

    .line 22
    move-object v6, p4

    .line 23
    invoke-direct/range {v1 .. v6}, Ls8/k2;-><init>(Lg8/p;Lk8/f;Lk8/f;Lk8/a;Lk8/a;)V

    .line 24
    .line 25
    .line 26
    return-object v1
.end method

.method public final blockingFirst()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    new-instance v0, Lo8/e;

    invoke-direct {v0}, Lo8/e;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 3
    invoke-virtual {v0}, Lo8/d;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final blockingFirst(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .line 5
    new-instance v0, Lo8/e;

    invoke-direct {v0}, Lo8/e;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 7
    invoke-virtual {v0}, Lo8/d;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    return-object p1
.end method

.method public final blockingForEach(Lk8/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lg8/l;->blockingIterable()Ljava/lang/Iterable;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    :try_start_0
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p1, v1}, Lk8/f;->accept(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    check-cast v0, Li8/b;

    .line 28
    .line 29
    invoke-interface {v0}, Li8/b;->dispose()V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    throw p1

    .line 37
    :cond_0
    return-void
.end method

.method public final blockingIterable()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, v0}, Lg8/l;->blockingIterable(I)Ljava/lang/Iterable;

    move-result-object v0

    return-object v0
.end method

.method public final blockingIterable(I)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .line 2
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 3
    new-instance v0, Ls8/c;

    invoke-direct {v0, p0, p1}, Ls8/c;-><init>(Lg8/p;I)V

    return-object v0
.end method

.method public final blockingLast()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    new-instance v0, Lo8/f;

    invoke-direct {v0}, Lo8/f;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 3
    invoke-virtual {v0}, Lo8/d;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final blockingLast(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .line 5
    new-instance v0, Lo8/f;

    invoke-direct {v0}, Lo8/f;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 7
    invoke-virtual {v0}, Lo8/d;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    return-object p1
.end method

.method public final blockingLatest()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/e;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/e;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final blockingMostRecent(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/h;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ls8/h;-><init>(Lg8/p;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final blockingNext()Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/k;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/k;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final blockingSingle()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lg8/l;->singleElement()Lg8/h;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    new-instance v1, Lo8/g;

    invoke-direct {v1}, Lo8/g;-><init>()V

    .line 3
    invoke-virtual {v0, v1}, Lg8/h;->b(Lg8/i;)V

    .line 4
    invoke-virtual {v1}, Lo8/g;->a()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    .line 5
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public final blockingSingle(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)TT;"
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1}, Lg8/l;->single(Ljava/lang/Object;)Lg8/w;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    new-instance v0, Lo8/g;

    invoke-direct {v0}, Lo8/g;-><init>()V

    .line 8
    invoke-virtual {p1, v0}, Lg8/w;->b(Lg8/x;)V

    .line 9
    invoke-virtual {v0}, Lo8/g;->a()Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final blockingSubscribe()V
    .locals 6

    .line 1
    new-instance v0, Lx8/d;

    invoke-direct {v0}, Lx8/d;-><init>()V

    .line 2
    new-instance v1, Lo8/o;

    sget-object v2, Lm8/i;->d:Lb4/c;

    .line 3
    invoke-direct {v1, v2, v0, v0, v2}, Lo8/o;-><init>(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)V

    .line 4
    invoke-interface {p0, v1}, Lg8/p;->subscribe(Lg8/r;)V

    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->getCount()J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    if-nez v2, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :goto_0
    iget-object v0, v0, Lx8/d;->j:Ljava/lang/Throwable;

    if-nez v0, :cond_1

    return-void

    .line 8
    :cond_1
    invoke-static {v0}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object v0

    throw v0

    :catch_0
    move-exception v0

    .line 9
    invoke-static {v1}, Ll8/c;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 10
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 11
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Interrupted while waiting for subscription to complete."

    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final blockingSubscribe(Lg8/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/r;",
            ")V"
        }
    .end annotation

    .line 15
    invoke-static {p0, p1}, Lpa/e;->L(Lg8/l;Lg8/r;)V

    return-void
.end method

.method public final blockingSubscribe(Lk8/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")V"
        }
    .end annotation

    .line 12
    sget-object v0, Lm8/i;->e:Lb4/c;

    sget-object v1, Lm8/i;->c:Lb4/c;

    invoke-static {p0, p1, v0, v1}, Lpa/e;->M(Lg8/l;Lk8/f;Lk8/f;Lk8/a;)V

    return-void
.end method

.method public final blockingSubscribe(Lk8/f;Lk8/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            "Lk8/f;",
            ")V"
        }
    .end annotation

    .line 13
    sget-object v0, Lm8/i;->c:Lb4/c;

    invoke-static {p0, p1, p2, v0}, Lpa/e;->M(Lg8/l;Lk8/f;Lk8/f;Lk8/a;)V

    return-void
.end method

.method public final blockingSubscribe(Lk8/f;Lk8/f;Lk8/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            "Lk8/f;",
            "Lk8/a;",
            ")V"
        }
    .end annotation

    .line 14
    invoke-static {p0, p1, p2, p3}, Lpa/e;->M(Lg8/l;Lk8/f;Lk8/f;Lk8/a;)V

    return-void
.end method

.method public final buffer(I)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 7
    invoke-virtual {p0, p1, p1}, Lg8/l;->buffer(II)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(II)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 8
    sget-object v0, Lx8/b;->j:Lx8/b;

    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->buffer(IILjava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(IILjava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(II",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 9
    const-string v0, "count"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 10
    const-string v0, "skip"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 11
    const-string v0, "bufferSupplier is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v0, Ls8/w;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/w;-><init>(Lg8/p;IILjava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public final buffer(ILjava/util/concurrent/Callable;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 13
    invoke-virtual {p0, p1, p1, p2}, Lg8/l;->buffer(IILjava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JJLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    sget-object v6, Lb9/f;->a:Lg8/v;

    .line 2
    sget-object v7, Lx8/b;->j:Lx8/b;

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lg8/l;->buffer(JJLjava/util/concurrent/TimeUnit;Lg8/v;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 14
    sget-object v7, Lx8/b;->j:Lx8/b;

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v7}, Lg8/l;->buffer(JJLjava/util/concurrent/TimeUnit;Lg8/v;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JJLjava/util/concurrent/TimeUnit;Lg8/v;Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 15
    const-string v0, "unit is null"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "scheduler is null"

    move-object/from16 v8, p6

    invoke-static {v8, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "bufferSupplier is null"

    move-object/from16 v9, p7

    invoke-static {v9, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    new-instance v1, Ls8/l0;

    const v10, 0x7fffffff

    const/4 v11, 0x0

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p3

    invoke-direct/range {v1 .. v11}, Ls8/l0;-><init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;Ljava/util/concurrent/Callable;IZ)V

    return-object v1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->a:Lg8/v;

    const v5, 0x7fffffff

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    .line 4
    invoke-virtual/range {v0 .. v5}, Lg8/l;->buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;I)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "I)",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 5
    sget-object v4, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    .line 6
    invoke-virtual/range {v0 .. v5}, Lg8/l;->buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 25
    sget-object v6, Lx8/b;->j:Lx8/b;

    const/4 v7, 0x0

    const v5, 0x7fffffff

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v7}, Lg8/l;->buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;ILjava/util/concurrent/Callable;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;I)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "I)",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 19
    sget-object v6, Lx8/b;->j:Lx8/b;

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v7}, Lg8/l;->buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;ILjava/util/concurrent/Callable;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(JLjava/util/concurrent/TimeUnit;Lg8/v;ILjava/util/concurrent/Callable;Z)Lg8/l;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "I",
            "Ljava/util/concurrent/Callable<",
            "TU;>;Z)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 20
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    const-string v0, "scheduler is null"

    move-object/from16 v8, p4

    invoke-static {v8, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    const-string v0, "bufferSupplier is null"

    move-object/from16 v9, p6

    invoke-static {v9, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    const-string v0, "count"

    move/from16 v10, p5

    invoke-static {v10, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 24
    new-instance v1, Ls8/l0;

    move-wide v5, p1

    move-object v2, p0

    move-wide v3, p1

    move-object v7, p3

    move/from16 v11, p7

    invoke-direct/range {v1 .. v11}, Ls8/l0;-><init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;Ljava/util/concurrent/Callable;IZ)V

    return-object v1
.end method

.method public final buffer(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 31
    sget-object v0, Lx8/b;->j:Lx8/b;

    invoke-virtual {p0, p1, v0}, Lg8/l;->buffer(Lg8/p;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lg8/p;I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 32
    const-string v0, "initialCapacity"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 33
    new-instance v0, Lm8/a;

    invoke-direct {v0, p2}, Lm8/a;-><init>(I)V

    .line 34
    invoke-virtual {p0, p1, v0}, Lg8/l;->buffer(Lg8/p;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lg8/p;Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lg8/p;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 35
    const-string v0, "boundary is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    const-string v0, "bufferSupplier is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    new-instance v0, Ls8/f0;

    invoke-direct {v0, p0, p1, p2}, Ls8/f0;-><init>(Lg8/p;Lg8/p;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public final buffer(Lg8/p;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 26
    sget-object v0, Lx8/b;->j:Lx8/b;

    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->buffer(Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TOpening:",
            "Ljava/lang/Object;",
            "TClosing:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Lg8/p;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 27
    const-string v0, "openingIndicator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    const-string v0, "closingIndicator is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    const-string v0, "bufferSupplier is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    new-instance v0, Ls8/a0;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/a0;-><init>(Lg8/p;Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public final buffer(Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "Ljava/util/List<",
            "TT;>;>;"
        }
    .end annotation

    .line 38
    sget-object v0, Lx8/b;->j:Lx8/b;

    invoke-virtual {p0, p1, v0}, Lg8/l;->buffer(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final buffer(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            "U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 39
    const-string v0, "boundarySupplier is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    const-string v0, "bufferSupplier is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    new-instance v0, Ls8/d0;

    invoke-direct {v0, p0, p1, p2}, Ls8/d0;-><init>(Lg8/p;Ljava/util/concurrent/Callable;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public final c(JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)Ls8/h9;
    .locals 8

    .line 1
    const-string v0, "timeUnit is null"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scheduler is null"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Ls8/h9;

    .line 12
    .line 13
    move-object v2, p0

    .line 14
    move-wide v3, p1

    .line 15
    move-object v5, p3

    .line 16
    move-object v6, p4

    .line 17
    move-object v7, p5

    .line 18
    invoke-direct/range {v1 .. v7}, Ls8/h9;-><init>(Lg8/l;JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)V

    .line 19
    .line 20
    .line 21
    return-object v1
.end method

.method public final cache()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lg8/l;->cacheWithInitialCapacity(I)Lg8/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final cacheWithInitialCapacity(I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "initialCapacity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/n0;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/n0;-><init>(Lg8/l;I)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final cast(Ljava/lang/Class;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 1
    const-string v0, "clazz is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lm8/b;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lm8/b;-><init>(Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg8/l;->map(Lk8/n;)Lg8/l;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final collect(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+TU;>;",
            "Lk8/b;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "initialValueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "collector is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ls8/q0;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Ls8/q0;-><init>(Lg8/p;Ljava/util/concurrent/Callable;Lk8/b;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final collectInto(Ljava/lang/Object;Lk8/b;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(TU;",
            "Lk8/b;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "initialValue is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh0/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p1, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0, p2}, Lg8/l;->collect(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/w;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final compose(Lg8/q;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/q;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "composer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/ClassCastException;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 9
    .line 10
    .line 11
    throw p1
.end method

.method public final concatMap(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->concatMap(Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMap(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    instance-of v0, p0, Ln8/d;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Ln8/d;

    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    new-instance v0, Ls8/k6;

    const/4 v1, 0x1

    invoke-direct {v0, p2, p1, v1}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object v0

    .line 8
    :cond_1
    new-instance v0, Ls8/x0;

    sget-object v1, Lx8/f;->j:Lx8/f;

    invoke-direct {v0, p0, p1, p2, v1}, Ls8/x0;-><init>(Lg8/p;Lk8/n;ILx8/f;)V

    return-object v0
.end method

.method public final concatMapCompletable(Lk8/n;)Lg8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/b;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->concatMapCompletable(Lk8/n;I)Lg8/b;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletable(Lk8/n;I)Lg8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            "I)",
            "Lg8/b;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "capacityHint"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    new-instance v0, Lr8/c;

    sget-object v1, Lx8/f;->j:Lx8/f;

    invoke-direct {v0, p0, p1, v1, p2}, Lr8/c;-><init>(Lg8/l;Lk8/n;Lx8/f;I)V

    return-object v0
.end method

.method public final concatMapCompletableDelayError(Lk8/n;)Lg8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/b;"
        }
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x2

    .line 1
    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->concatMapCompletableDelayError(Lk8/n;ZI)Lg8/b;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletableDelayError(Lk8/n;Z)Lg8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            "Z)",
            "Lg8/b;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->concatMapCompletableDelayError(Lk8/n;ZI)Lg8/b;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapCompletableDelayError(Lk8/n;ZI)Lg8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            "ZI)",
            "Lg8/b;"
        }
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v0, Lr8/c;

    if-eqz p2, :cond_0

    sget-object p2, Lx8/f;->l:Lx8/f;

    goto :goto_0

    :cond_0
    sget-object p2, Lx8/f;->k:Lx8/f;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lr8/c;-><init>(Lg8/l;Lk8/n;Lx8/f;I)V

    return-object v0
.end method

.method public final concatMapDelayError(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    const/4 v1, 0x1

    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->concatMapDelayError(Lk8/n;IZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapDelayError(Lk8/n;IZ)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "IZ)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    instance-of v0, p0, Ln8/d;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Ln8/d;

    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    new-instance p3, Ls8/k6;

    const/4 v0, 0x1

    invoke-direct {p3, p2, p1, v0}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p3

    .line 8
    :cond_1
    new-instance v0, Ls8/x0;

    if-eqz p3, :cond_2

    sget-object p3, Lx8/f;->l:Lx8/f;

    goto :goto_0

    :cond_2
    sget-object p3, Lx8/f;->k:Lx8/f;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Ls8/x0;-><init>(Lg8/p;Lk8/n;ILx8/f;)V

    return-object v0
.end method

.method public final concatMapEager(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const v0, 0x7fffffff

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->concatMapEager(Lk8/n;II)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapEager(Lk8/n;II)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "II)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "maxConcurrency"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v1, Ls8/z0;

    sget-object v4, Lx8/f;->j:Lx8/f;

    move-object v2, p0

    move-object v3, p1

    move v5, p2

    move v6, p3

    invoke-direct/range {v1 .. v6}, Ls8/z0;-><init>(Lg8/p;Lk8/n;Lx8/f;II)V

    return-object v1
.end method

.method public final concatMapEagerDelayError(Lk8/n;IIZ)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "IIZ)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "maxConcurrency"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v1, Ls8/z0;

    if-eqz p4, :cond_0

    sget-object p4, Lx8/f;->l:Lx8/f;

    :goto_0
    move-object v2, p0

    move-object v3, p1

    move v5, p2

    move v6, p3

    move-object v4, p4

    goto :goto_1

    :cond_0
    sget-object p4, Lx8/f;->k:Lx8/f;

    goto :goto_0

    :goto_1
    invoke-direct/range {v1 .. v6}, Ls8/z0;-><init>(Lg8/p;Lk8/n;Lx8/f;II)V

    return-object v1
.end method

.method public final concatMapEagerDelayError(Lk8/n;Z)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const v0, 0x7fffffff

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1, p2}, Lg8/l;->concatMapEagerDelayError(Lk8/n;IIZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapIterable(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/h3;

    invoke-direct {v0, p0, p1}, Ls8/h3;-><init>(Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final concatMapIterable(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v0, Lm8/h;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lm8/h;-><init>(Lk8/n;I)V

    .line 6
    invoke-virtual {p0, v0, p2}, Lg8/l;->concatMap(Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybe(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->concatMapMaybe(Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybe(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    new-instance v0, Lr8/e;

    sget-object v1, Lx8/f;->j:Lx8/f;

    invoke-direct {v0, p0, p1, v1, p2}, Lr8/e;-><init>(Lg8/l;Lk8/n;Lx8/f;I)V

    return-object v0
.end method

.method public final concatMapMaybeDelayError(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x2

    .line 1
    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->concatMapMaybeDelayError(Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybeDelayError(Lk8/n;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->concatMapMaybeDelayError(Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapMaybeDelayError(Lk8/n;ZI)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v0, Lr8/e;

    if-eqz p2, :cond_0

    sget-object p2, Lx8/f;->l:Lx8/f;

    goto :goto_0

    :cond_0
    sget-object p2, Lx8/f;->k:Lx8/f;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lr8/e;-><init>(Lg8/l;Lk8/n;Lx8/f;I)V

    return-object v0
.end method

.method public final concatMapSingle(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->concatMapSingle(Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingle(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "prefetch"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    new-instance v0, Lr8/f;

    sget-object v1, Lx8/f;->j:Lx8/f;

    invoke-direct {v0, p0, p1, v1, p2}, Lr8/f;-><init>(Lg8/l;Lk8/n;Lx8/f;I)V

    return-object v0
.end method

.method public final concatMapSingleDelayError(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x1

    const/4 v1, 0x2

    .line 1
    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->concatMapSingleDelayError(Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingleDelayError(Lk8/n;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->concatMapSingleDelayError(Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatMapSingleDelayError(Lk8/n;ZI)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "prefetch"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v0, Lr8/f;

    if-eqz p2, :cond_0

    sget-object p2, Lx8/f;->l:Lx8/f;

    goto :goto_0

    :cond_0
    sget-object p2, Lx8/f;->k:Lx8/f;

    :goto_0
    invoke-direct {v0, p0, p1, p2, p3}, Lr8/f;-><init>(Lg8/l;Lk8/n;Lx8/f;I)V

    return-object v0
.end method

.method public final concatWith(Lg8/d;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/d;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 7
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v0, Ls8/b1;

    invoke-direct {v0, p0, p1}, Ls8/b1;-><init>(Lg8/l;Lg8/d;)V

    return-object v0
.end method

.method public final concatWith(Lg8/j;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/j;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ls8/c1;

    invoke-direct {v0, p0, p1}, Ls8/c1;-><init>(Lg8/l;Lg8/j;)V

    return-object v0
.end method

.method public final concatWith(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p0, p1}, Lg8/l;->concat(Lg8/p;Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final concatWith(Lg8/y;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/y;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ls8/d1;

    invoke-direct {v0, p0, p1}, Ls8/d1;-><init>(Lg8/l;Lg8/y;)V

    return-object v0
.end method

.method public final contains(Ljava/lang/Object;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "element is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/bumptech/glide/load/data/i;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lcom/bumptech/glide/load/data/i;-><init>(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg8/l;->any(Lk8/o;)Lg8/w;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final count()Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/g1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/g1;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final debounce(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->debounce(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final debounce(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v1, Ls8/o1;

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Ls8/o1;-><init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;)V

    return-object v1
.end method

.method public final debounce(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "debounceSelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ls8/l1;

    invoke-direct {v0, p0, p1}, Ls8/l1;-><init>(Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final defaultIfEmpty(Ljava/lang/Object;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lg8/l;->just(Ljava/lang/Object;)Lg8/l;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lg8/l;->switchIfEmpty(Lg8/p;)Lg8/l;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v4, Lb9/f;->a:Lg8/v;

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    .line 2
    invoke-virtual/range {v0 .. v5}, Lg8/l;->delay(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 8
    invoke-virtual/range {v0 .. v5}, Lg8/l;->delay(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v1, Ls8/t1;

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v7}, Ls8/t1;-><init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;Z)V

    return-object v1
.end method

.method public final delay(JLjava/util/concurrent/TimeUnit;Z)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    .line 4
    invoke-virtual/range {v0 .. v5}, Lg8/l;->delay(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delay(Lg8/p;Lk8/n;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 12
    invoke-virtual {p0, p1}, Lg8/l;->delaySubscription(Lg8/p;)Lg8/l;

    move-result-object p1

    invoke-virtual {p1, p2}, Lg8/l;->delay(Lk8/n;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delay(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    const-string v0, "itemDelay is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lm8/h;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Lm8/h;-><init>(Lk8/n;I)V

    .line 7
    invoke-virtual {p0, v0}, Lg8/l;->flatMap(Lk8/n;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->delaySubscription(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    invoke-static {p1, p2, p3, p4}, Lg8/l;->timer(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    invoke-virtual {p0, p1}, Lg8/l;->delaySubscription(Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final delaySubscription(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ls8/w1;

    invoke-direct {v0, p0, p1}, Ls8/w1;-><init>(Lg8/p;Lg8/p;)V

    return-object v0
.end method

.method public final dematerialize()Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T2:",
            "Ljava/lang/Object;",
            ">()",
            "Lg8/l<",
            "TT2;>;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    new-instance v0, Ls8/y1;

    sget-object v1, Lm8/i;->a:Lb4/c;

    invoke-direct {v0, p0, v1}, Ls8/y1;-><init>(Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final dematerialize(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/y1;

    invoke-direct {v0, p0, p1}, Ls8/y1;-><init>(Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final distinct()Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->a:Lb4/c;

    sget-object v1, Lm8/d;->j:Lm8/d;

    invoke-virtual {p0, v0, v1}, Lg8/l;->distinct(Lk8/n;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final distinct(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    sget-object v0, Lm8/d;->j:Lm8/d;

    invoke-virtual {p0, p1, v0}, Lg8/l;->distinct(Lk8/n;Ljava/util/concurrent/Callable;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final distinct(Lk8/n;Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Collection<",
            "-TK;>;>;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "collectionSupplier is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/c2;

    invoke-direct {v0, p0, p1, p2}, Ls8/c2;-><init>(Lg8/p;Lk8/n;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public final distinctUntilChanged()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-virtual {p0, v0}, Lg8/l;->distinctUntilChanged(Lk8/n;)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final distinctUntilChanged(Lk8/d;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/d;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    const-string v0, "comparer is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/e2;

    sget-object v1, Lm8/i;->a:Lb4/c;

    invoke-direct {v0, p0, v1, p1}, Ls8/e2;-><init>(Lg8/p;Lk8/n;Lk8/d;)V

    return-object v0
.end method

.method public final distinctUntilChanged(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/e2;

    sget-object v1, Lm8/i;->j:Lb4/c;

    invoke-direct {v0, p0, p1, v1}, Ls8/e2;-><init>(Lg8/p;Lk8/n;Lk8/d;)V

    return-object v0
.end method

.method public final doAfterNext(Lk8/f;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onAfterNext is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/g2;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/g2;-><init>(Lg8/p;Lk8/f;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final doAfterTerminate(Lk8/a;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lm8/i;->d:Lb4/c;

    .line 7
    .line 8
    sget-object v1, Lm8/i;->c:Lb4/c;

    .line 9
    .line 10
    invoke-virtual {p0, v0, v0, v1, p1}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final doFinally(Lk8/a;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onFinally is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/i2;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/i2;-><init>(Lg8/p;Lk8/a;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final doOnComplete(Lk8/a;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->d:Lb4/c;

    .line 2
    .line 3
    sget-object v1, Lm8/i;->c:Lb4/c;

    .line 4
    .line 5
    invoke-virtual {p0, v0, v0, p1, v1}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final doOnDispose(Lk8/a;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->d:Lb4/c;

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1}, Lg8/l;->doOnLifecycle(Lk8/f;Lk8/a;)Lg8/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final doOnEach(Lg8/r;)Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/r;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 7
    const-string v0, "observer is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v0, Ls8/g4;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Ls8/g4;-><init>(Lg8/r;I)V

    .line 9
    new-instance v1, Ls8/g4;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, Ls8/g4;-><init>(Lg8/r;I)V

    .line 10
    new-instance v2, Ls8/g4;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v3}, Ls8/g4;-><init>(Lg8/r;I)V

    .line 11
    sget-object p1, Lm8/i;->c:Lb4/c;

    .line 12
    invoke-virtual {p0, v0, v1, v2, p1}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    move-result-object p1

    return-object p1
.end method

.method public final doOnEach(Lk8/f;)Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onNotification is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lm8/g;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Lm8/g;-><init>(Lk8/f;I)V

    .line 3
    new-instance v1, Lm8/g;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, Lm8/g;-><init>(Lk8/f;I)V

    .line 4
    new-instance v2, Lm8/g;

    const/4 v3, 0x0

    invoke-direct {v2, p1, v3}, Lm8/g;-><init>(Lk8/f;I)V

    .line 5
    sget-object p1, Lm8/i;->c:Lb4/c;

    .line 6
    invoke-virtual {p0, v0, v1, v2, p1}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    move-result-object p1

    return-object p1
.end method

.method public final doOnError(Lk8/f;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->d:Lb4/c;

    .line 2
    .line 3
    sget-object v1, Lm8/i;->c:Lb4/c;

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1, v1, v1}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final doOnLifecycle(Lk8/f;Lk8/a;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            "Lk8/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onSubscribe is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "onDispose is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ls8/l2;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Ls8/l2;-><init>(Lg8/l;Lk8/f;Lk8/a;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final doOnNext(Lk8/f;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->d:Lb4/c;

    .line 2
    .line 3
    sget-object v1, Lm8/i;->c:Lb4/c;

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0, v1, v1}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final doOnSubscribe(Lk8/f;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->c:Lb4/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Lg8/l;->doOnLifecycle(Lk8/f;Lk8/a;)Lg8/l;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final doOnTerminate(Lk8/a;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/a;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "onTerminate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lm8/i;->d:Lb4/c;

    .line 7
    .line 8
    new-instance v1, La4/g;

    .line 9
    .line 10
    const/16 v2, 0xf

    .line 11
    .line 12
    invoke-direct {v1, p1, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    sget-object v2, Lm8/i;->c:Lb4/c;

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1, p1, v2}, Lg8/l;->b(Lk8/f;Lk8/f;Lk8/a;Lk8/a;)Ls8/k2;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final elementAt(J)Lg8/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/h;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    .line 1
    new-instance v0, Ls8/p2;

    invoke-direct {v0, p0, p1, p2}, Ls8/p2;-><init>(Lg8/p;J)V

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "index >= 0 required but it was "

    .line 3
    invoke-static {p1, p2, v1}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final elementAt(JLjava/lang/Object;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JTT;)",
            "Lg8/w;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    .line 9
    const-string v0, "defaultItem is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v0, Ls8/r2;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/r2;-><init>(Lg8/p;JLjava/lang/Object;)V

    return-object v0

    .line 11
    :cond_0
    new-instance p3, Ljava/lang/IndexOutOfBoundsException;

    const-string v0, "index >= 0 required but it was "

    .line 12
    invoke-static {p1, p2, v0}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-direct {p3, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public final elementAtOrError(J)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ls8/r2;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, p0, p1, p2, v1}, Ls8/r2;-><init>(Lg8/p;JLjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 15
    .line 16
    const-string v1, "index >= 0 required but it was "

    .line 17
    .line 18
    invoke-static {p1, p2, v1}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0
.end method

.method public final filter(Lk8/o;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/u2;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/u2;-><init>(Lg8/p;Lk8/o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final first(Ljava/lang/Object;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1, p1}, Lg8/l;->elementAt(JLjava/lang/Object;)Lg8/w;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final firstElement()Lg8/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/h;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lg8/l;->elementAt(J)Lg8/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final firstOrError()Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    invoke-virtual {p0, v0, v1}, Lg8/l;->elementAtOrError(J)Lg8/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final flatMap(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->flatMap(Lk8/n;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 20
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, p2, v1}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/c;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 21
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v4

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Lg8/l;->flatMap(Lk8/n;Lk8/c;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/c;I)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/c;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v3, 0x0

    .line 28
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v4, p3

    invoke-virtual/range {v0 .. v5}, Lg8/l;->flatMap(Lk8/n;Lk8/c;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/c;Z)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/c;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 22
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v4

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    invoke-virtual/range {v0 .. v5}, Lg8/l;->flatMap(Lk8/n;Lk8/c;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/c;ZI)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/c;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 23
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, Lg8/l;->flatMap(Lk8/n;Lk8/c;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/c;ZII)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/c;",
            "ZII)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 24
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    new-instance v0, Ld0/c;

    const/16 v1, 0x1a

    invoke-direct {v0, v1, p2, p1}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 27
    invoke-virtual {p0, v0, p3, p4, p5}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 12
    const-string v0, "onNextMapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "onErrorMapper is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string v0, "onCompleteSupplier is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    new-instance v0, Ls8/v4;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/v4;-><init>(Lg8/p;Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)V

    invoke-static {v0}, Lg8/l;->merge(Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 16
    const-string v0, "onNextMapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "onErrorMapper is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v0, "onCompleteSupplier is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    new-instance v0, Ls8/v4;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/v4;-><init>(Lg8/p;Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)V

    invoke-static {v0, p4}, Lg8/l;->merge(Lg8/p;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const v0, 0x7fffffff

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->flatMap(Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;ZI)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 3
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->flatMap(Lk8/n;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMap(Lk8/n;ZII)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "ZII)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 4
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "maxConcurrency"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 6
    const-string v0, "bufferSize"

    invoke-static {p4, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 7
    instance-of v0, p0, Ln8/d;

    if-eqz v0, :cond_1

    .line 8
    move-object p2, p0

    check-cast p2, Ln8/d;

    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 9
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p1

    return-object p1

    .line 10
    :cond_0
    new-instance p3, Ls8/k6;

    const/4 p4, 0x1

    invoke-direct {p3, p2, p1, p4}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p3

    .line 11
    :cond_1
    new-instance v0, Ls8/x2;

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, Ls8/x2;-><init>(Lg8/p;Lk8/n;ZII)V

    return-object v0
.end method

.method public final flatMapCompletable(Lk8/n;)Lg8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/b;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->flatMapCompletable(Lk8/n;Z)Lg8/b;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapCompletable(Lk8/n;Z)Lg8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            "Z)",
            "Lg8/b;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/c3;

    invoke-direct {v0, p0, p1, p2}, Ls8/c3;-><init>(Lg8/p;Lk8/n;Z)V

    return-object v0
.end method

.method public final flatMapIterable(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/h3;

    invoke-direct {v0, p0, p1}, Ls8/h3;-><init>(Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final flatMapIterable(Lk8/n;Lk8/c;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TV;>;"
        }
    .end annotation

    .line 3
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "resultSelector is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v2, Lm8/h;

    const/4 v0, 0x1

    invoke-direct {v2, p1, v0}, Lm8/h;-><init>(Lk8/n;I)V

    .line 6
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    const/4 v4, 0x0

    move-object v1, p0

    move-object v3, p2

    invoke-virtual/range {v1 .. v6}, Lg8/l;->flatMap(Lk8/n;Lk8/c;ZII)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapMaybe(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->flatMapMaybe(Lk8/n;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapMaybe(Lk8/n;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/e3;

    invoke-direct {v0, p0, p1, p2}, Ls8/e3;-><init>(Lg8/p;Lk8/n;Z)V

    return-object v0
.end method

.method public final flatMapSingle(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lg8/l;->flatMapSingle(Lk8/n;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final flatMapSingle(Lk8/n;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/f3;

    invoke-direct {v0, p0, p1, p2}, Ls8/f3;-><init>(Lg8/p;Lk8/n;Z)V

    return-object v0
.end method

.method public final forEach(Lk8/f;)Li8/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lg8/l;->subscribe(Lk8/f;)Li8/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final forEachWhile(Lk8/o;)Li8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->e:Lb4/c;

    sget-object v1, Lm8/i;->c:Lb4/c;

    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->forEachWhile(Lk8/o;Lk8/f;Lk8/a;)Li8/b;

    move-result-object p1

    return-object p1
.end method

.method public final forEachWhile(Lk8/o;Lk8/f;)Li8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            "Lk8/f;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 2
    sget-object v0, Lm8/i;->c:Lb4/c;

    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->forEachWhile(Lk8/o;Lk8/f;Lk8/a;)Li8/b;

    move-result-object p1

    return-object p1
.end method

.method public final forEachWhile(Lk8/o;Lk8/f;Lk8/a;)Li8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            "Lk8/f;",
            "Lk8/a;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 3
    const-string v0, "onNext is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "onError is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "onComplete is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lo8/k;

    invoke-direct {v0, p1, p2, p3}, Lo8/k;-><init>(Lk8/o;Lk8/f;Lk8/a;)V

    .line 7
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    return-object v0
.end method

.method public final groupBy(Lk8/n;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "Ls8/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->a:Lb4/c;

    const/4 v1, 0x0

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v2

    invoke-virtual {p0, p1, v0, v1, v2}, Lg8/l;->groupBy(Lk8/n;Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lk8/n;Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "Ls8/a;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 3
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, p2, v0, v1}, Lg8/l;->groupBy(Lk8/n;Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lk8/n;Lk8/n;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "Ls8/a;",
            ">;"
        }
    .end annotation

    .line 4
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->groupBy(Lk8/n;Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final groupBy(Lk8/n;Lk8/n;ZI)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "ZI)",
            "Lg8/l<",
            "Ls8/a;",
            ">;"
        }
    .end annotation

    .line 5
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, "bufferSize"

    invoke-static {p4, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 8
    new-instance v1, Ls8/t3;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v6, p3

    move v5, p4

    invoke-direct/range {v1 .. v6}, Ls8/t3;-><init>(Lg8/p;Lk8/n;Lk8/n;IZ)V

    return-object v1
.end method

.method public final groupBy(Lk8/n;Z)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Z)",
            "Lg8/l<",
            "Ls8/a;",
            ">;"
        }
    .end annotation

    .line 2
    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, p2, v1}, Lg8/l;->groupBy(Lk8/n;Lk8/n;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final groupJoin(Lg8/p;Lk8/n;Lk8/n;Lk8/c;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            "Lk8/n;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "leftEnd is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "rightEnd is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "resultSelector is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ls8/a4;

    .line 22
    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object v6, p4

    .line 28
    invoke-direct/range {v1 .. v6}, Ls8/a4;-><init>(Lg8/p;Lg8/p;Lk8/n;Lk8/n;Lk8/c;)V

    .line 29
    .line 30
    .line 31
    return-object v1
.end method

.method public final hide()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/b4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/b4;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final ignoreElements()Lg8/b;
    .locals 1

    .line 1
    new-instance v0, Ls8/d4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/d4;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final isEmpty()Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->g:Lb4/c;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lg8/l;->all(Lk8/o;)Lg8/w;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final join(Lg8/p;Lk8/n;Lk8/n;Lk8/c;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<TRight:",
            "Ljava/lang/Object;",
            "T",
            "LeftEnd:Ljava/lang/Object;",
            "TRightEnd:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            "Lk8/n;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "leftEnd is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "rightEnd is null"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "resultSelector is null"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v1, Ls8/m4;

    .line 22
    .line 23
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    move-object v6, p4

    .line 28
    invoke-direct/range {v1 .. v6}, Ls8/m4;-><init>(Lg8/p;Lg8/p;Lk8/n;Lk8/n;Lk8/c;)V

    .line 29
    .line 30
    .line 31
    return-object v1
.end method

.method public final last(Ljava/lang/Object;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/r4;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/r4;-><init>(Lg8/p;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final lastElement()Lg8/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/h;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/p4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/p4;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final lastOrError()Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/r4;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls8/r4;-><init>(Lg8/p;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final lift(Lg8/o;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/o;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "lifter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/s4;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/s4;-><init>(Lg8/p;Lg8/o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final map(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/t4;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/t4;-><init>(Lg8/p;Lk8/n;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final materialize()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "Lg8/k;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/w4;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/w4;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final mergeWith(Lg8/d;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/d;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 7
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v0, Ls8/y4;

    invoke-direct {v0, p0, p1}, Ls8/y4;-><init>(Lg8/l;Lg8/d;)V

    return-object v0
.end method

.method public final mergeWith(Lg8/j;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/j;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ls8/a5;

    invoke-direct {v0, p0, p1}, Ls8/a5;-><init>(Lg8/l;Lg8/j;)V

    return-object v0
.end method

.method public final mergeWith(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p0, p1}, Lg8/l;->merge(Lg8/p;Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final mergeWith(Lg8/y;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/y;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ls8/b5;

    invoke-direct {v0, p0, p1}, Ls8/b5;-><init>(Lg8/l;Lg8/y;)V

    return-object v0
.end method

.method public final observeOn(Lg8/v;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Lg8/l;->observeOn(Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final observeOn(Lg8/v;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->observeOn(Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final observeOn(Lg8/v;ZI)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            "ZI)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "scheduler is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "bufferSize"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 5
    new-instance v0, Ls8/e5;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/e5;-><init>(Lg8/p;Lg8/v;ZI)V

    return-object v0
.end method

.method public final ofType(Ljava/lang/Class;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TU;>;)",
            "Lg8/l<",
            "TU;>;"
        }
    .end annotation

    .line 1
    const-string v0, "clazz is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lm8/b;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Lm8/b;-><init>(Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Lg8/l;->filter(Lk8/o;)Lg8/l;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Lg8/l;->cast(Ljava/lang/Class;)Lg8/l;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public final onErrorResumeNext(Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "next is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lh0/a;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 5
    invoke-virtual {p0, v0}, Lg8/l;->onErrorResumeNext(Lk8/n;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final onErrorResumeNext(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "resumeFunction is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/g5;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Ls8/g5;-><init>(Lg8/p;Lk8/n;Z)V

    return-object v0
.end method

.method public final onErrorReturn(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "valueSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/h5;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/h5;-><init>(Lg8/p;Lk8/n;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final onErrorReturnItem(Ljava/lang/Object;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "item is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lh0/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p1, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lg8/l;->onErrorReturn(Lk8/n;)Lg8/l;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final onExceptionResumeNext(Lg8/p;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "next is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/g5;

    .line 7
    .line 8
    new-instance v1, Lh0/a;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, p1, v2}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    invoke-direct {v0, p0, v1, p1}, Ls8/g5;-><init>(Lg8/p;Lk8/n;Z)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final onTerminateDetach()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/a2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/a2;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final publish(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 4
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/q5;

    invoke-direct {v0, p0, p1}, Ls8/q5;-><init>(Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final publish()Ly8/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly8/a;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 2
    new-instance v1, Ls8/k5;

    invoke-direct {v1, v0}, Ls8/k5;-><init>(Ljava/util/concurrent/atomic/AtomicReference;)V

    .line 3
    new-instance v2, Ls8/l5;

    invoke-direct {v2, v1, p0, v0}, Ls8/l5;-><init>(Ls8/k5;Lg8/l;Ljava/util/concurrent/atomic/AtomicReference;)V

    return-object v2
.end method

.method public final reduce(Lk8/c;)Lg8/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/c;",
            ")",
            "Lg8/h;"
        }
    .end annotation

    .line 1
    const-string v0, "reducer is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/u5;

    invoke-direct {v0, p0, p1}, Ls8/u5;-><init>(Lg8/p;Lk8/c;)V

    return-object v0
.end method

.method public final reduce(Ljava/lang/Object;Lk8/c;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lk8/c;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 3
    const-string v0, "seed is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "reducer is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/v5;

    invoke-direct {v0, p0, p1, p2}, Ls8/v5;-><init>(Lg8/p;Ljava/lang/Object;Lk8/c;)V

    return-object v0
.end method

.method public final reduceWith(Ljava/util/concurrent/Callable;Lk8/c;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lk8/c;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "seedSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "reducer is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ls8/w5;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Ls8/w5;-><init>(Lg8/p;Ljava/util/concurrent/Callable;Lk8/c;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final repeat()Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide v0, 0x7fffffffffffffffL

    .line 1
    invoke-virtual {p0, v0, v1}, Lg8/l;->repeat(J)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final repeat(J)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_1

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance v0, Ls8/b6;

    invoke-direct {v0, p0, p1, p2}, Ls8/b6;-><init>(Lg8/l;J)V

    return-object v0

    .line 4
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "times >= 0 required but it was "

    .line 5
    invoke-static {p1, p2, v1}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 6
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final repeatUntil(Lk8/e;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/e;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "stop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/d6;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/d6;-><init>(Lg8/l;Lk8/e;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final repeatWhen(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "handler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/g6;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/g6;-><init>(Lg8/p;Lk8/n;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final replay(Lk8/n;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 10
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Lh0/a;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 12
    new-instance v1, Ls8/k6;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object v1
.end method

.method public final replay(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 13
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 15
    new-instance v0, Ls8/e4;

    invoke-direct {v0, p0, p2}, Ls8/e4;-><init>(Lg8/l;I)V

    .line 16
    new-instance p2, Ls8/k6;

    const/4 v1, 0x0

    invoke-direct {p2, v0, p1, v1}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p2
.end method

.method public final replay(Lk8/n;IJLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    sget-object v6, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move-wide v3, p3

    move-object v5, p5

    .line 3
    invoke-virtual/range {v0 .. v6}, Lg8/l;->replay(Lk8/n;IJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lk8/n;IJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 17
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 19
    const-string v0, "unit is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string v0, "scheduler is null"

    invoke-static {p6, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v1, Ls8/f4;

    move-object v2, p0

    move v3, p2

    move-wide v4, p3

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Ls8/f4;-><init>(Lg8/l;IJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    .line 22
    new-instance p2, Ls8/k6;

    const/4 p3, 0x0

    invoke-direct {p2, v1, p1, p3}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p2
.end method

.method public final replay(Lk8/n;ILg8/v;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 23
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    const-string v0, "scheduler is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 26
    new-instance v0, Ls8/e4;

    invoke-direct {v0, p0, p2}, Ls8/e4;-><init>(Lg8/l;I)V

    .line 27
    new-instance p2, Ld0/c;

    const/16 v1, 0x1b

    invoke-direct {p2, v1, p1, p3}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 28
    new-instance p1, Ls8/k6;

    const/4 p3, 0x0

    invoke-direct {p1, v0, p2, p3}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p1
.end method

.method public final replay(Lk8/n;JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 4
    sget-object v5, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v4, p4

    .line 5
    invoke-virtual/range {v0 .. v5}, Lg8/l;->replay(Lk8/n;JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lk8/n;JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 29
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    const-string v0, "unit is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    const-string v0, "scheduler is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    new-instance v1, Ls8/h4;

    move-object v2, p0

    move-wide v3, p2

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Ls8/h4;-><init>(Lg8/l;JLjava/util/concurrent/TimeUnit;Lg8/v;)V

    .line 33
    new-instance p2, Ls8/k6;

    const/4 p3, 0x0

    invoke-direct {p2, v1, p1, p3}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p2
.end method

.method public final replay(Lk8/n;Lg8/v;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 34
    const-string v0, "selector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    const-string v0, "scheduler is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    new-instance v0, Lh0/a;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 37
    new-instance v1, Ld0/c;

    const/16 v2, 0x1b

    invoke-direct {v1, v2, p1, p2}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 38
    new-instance p1, Ls8/k6;

    const/4 p2, 0x0

    invoke-direct {p1, v0, v1, p2}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object p1
.end method

.method public final replay()Ly8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly8/a;"
        }
    .end annotation

    .line 1
    sget-object v0, Ls8/v6;->n:Ls0/m0;

    invoke-static {p0, v0}, Ls8/v6;->e(Lg8/l;Ls8/i6;)Ls8/v6;

    move-result-object v0

    return-object v0
.end method

.method public final replay(I)Ly8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ly8/a;"
        }
    .end annotation

    .line 39
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    const v0, 0x7fffffff

    if-ne p1, v0, :cond_0

    .line 40
    sget-object p1, Ls8/v6;->n:Ls0/m0;

    invoke-static {p0, p1}, Ls8/v6;->e(Lg8/l;Ls8/i6;)Ls8/v6;

    move-result-object p1

    return-object p1

    .line 41
    :cond_0
    new-instance v0, Ls8/o6;

    invoke-direct {v0, p1}, Ls8/o6;-><init>(I)V

    invoke-static {p0, v0}, Ls8/v6;->e(Lg8/l;Ls8/i6;)Ls8/v6;

    move-result-object p1

    return-object p1
.end method

.method public final replay(IJLjava/util/concurrent/TimeUnit;)Ly8/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Ly8/a;"
        }
    .end annotation

    .line 6
    sget-object v5, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    move-object v4, p4

    .line 7
    invoke-virtual/range {v0 .. v5}, Lg8/l;->replay(IJLjava/util/concurrent/TimeUnit;Lg8/v;)Ly8/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(IJLjava/util/concurrent/TimeUnit;Lg8/v;)Ly8/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Ly8/a;"
        }
    .end annotation

    .line 42
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 43
    const-string v0, "unit is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 44
    const-string v0, "scheduler is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    new-instance v1, Ls8/r6;

    move v2, p1

    move-wide v3, p2

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Ls8/r6;-><init>(IJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    invoke-static {p0, v1}, Ls8/v6;->e(Lg8/l;Ls8/i6;)Ls8/v6;

    move-result-object p1

    return-object p1
.end method

.method public final replay(ILg8/v;)Ly8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lg8/v;",
            ")",
            "Ly8/a;"
        }
    .end annotation

    .line 46
    const-string v0, "bufferSize"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 47
    invoke-virtual {p0, p1}, Lg8/l;->replay(I)Ly8/a;

    move-result-object p1

    .line 48
    invoke-virtual {p1, p2}, Lg8/l;->observeOn(Lg8/v;)Lg8/l;

    move-result-object p2

    .line 49
    new-instance v0, Ls8/m6;

    invoke-direct {v0, p1, p2}, Ls8/m6;-><init>(Ly8/a;Lg8/l;)V

    return-object v0
.end method

.method public final replay(JLjava/util/concurrent/TimeUnit;)Ly8/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Ly8/a;"
        }
    .end annotation

    .line 8
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 9
    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->replay(JLjava/util/concurrent/TimeUnit;Lg8/v;)Ly8/a;

    move-result-object p1

    return-object p1
.end method

.method public final replay(JLjava/util/concurrent/TimeUnit;Lg8/v;)Ly8/a;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Ly8/a;"
        }
    .end annotation

    .line 50
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    new-instance v1, Ls8/r6;

    const v2, 0x7fffffff

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Ls8/r6;-><init>(IJLjava/util/concurrent/TimeUnit;Lg8/v;)V

    invoke-static {p0, v1}, Ls8/v6;->e(Lg8/l;Ls8/i6;)Ls8/v6;

    move-result-object p1

    return-object p1
.end method

.method public final replay(Lg8/v;)Ly8/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            ")",
            "Ly8/a;"
        }
    .end annotation

    .line 53
    const-string v0, "scheduler is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    invoke-virtual {p0}, Lg8/l;->replay()Ly8/a;

    move-result-object v0

    .line 55
    invoke-virtual {v0, p1}, Lg8/l;->observeOn(Lg8/v;)Lg8/l;

    move-result-object p1

    .line 56
    new-instance v1, Ls8/m6;

    invoke-direct {v1, v0, p1}, Ls8/m6;-><init>(Ly8/a;Lg8/l;)V

    return-object v1
.end method

.method public final retry()Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide v0, 0x7fffffffffffffffL

    .line 1
    sget-object v2, Lm8/i;->f:Lb4/c;

    invoke-virtual {p0, v0, v1, v2}, Lg8/l;->retry(JLk8/o;)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final retry(J)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    sget-object v0, Lm8/i;->f:Lb4/c;

    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->retry(JLk8/o;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final retry(JLk8/o;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lk8/o;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    .line 5
    const-string v0, "predicate is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ls8/z6;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/z6;-><init>(Lg8/l;JLk8/o;)V

    return-object v0

    .line 7
    :cond_0
    new-instance p3, Ljava/lang/IllegalArgumentException;

    const-string v0, "times >= 0 required but it was "

    .line 8
    invoke-static {p1, p2, v0}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 9
    invoke-direct {p3, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public final retry(Lk8/d;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/d;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    const-string v0, "predicate is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/x6;

    invoke-direct {v0, p0, p1}, Ls8/x6;-><init>(Lg8/l;Lk8/d;)V

    return-object v0
.end method

.method public final retry(Lk8/o;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide v0, 0x7fffffffffffffffL

    .line 14
    invoke-virtual {p0, v0, v1, p1}, Lg8/l;->retry(JLk8/o;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final retryUntil(Lk8/e;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/e;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "stop is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lb4/c;

    .line 7
    .line 8
    const/16 v0, 0x12

    .line 9
    .line 10
    invoke-direct {p1, v0}, Lb4/c;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const-wide v0, 0x7fffffffffffffffL

    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0, v1, p1}, Lg8/l;->retry(JLk8/o;)Lg8/l;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public final retryWhen(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "handler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/a7;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/a7;-><init>(Lg8/p;Lk8/n;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final safeSubscribe(Lg8/r;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/r;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "observer is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of v0, p1, Lz8/d;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lg8/l;->subscribe(Lg8/r;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Lz8/d;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lz8/d;-><init>(Lg8/r;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->sample(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    new-instance v1, Ls8/e7;

    const/4 v7, 0x0

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, Ls8/e7;-><init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;Z)V

    return-object v1
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 8
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    new-instance v1, Ls8/e7;

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v7}, Ls8/e7;-><init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;Z)V

    return-object v1
.end method

.method public final sample(JLjava/util/concurrent/TimeUnit;Z)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    .line 4
    invoke-virtual/range {v0 .. v5}, Lg8/l;->sample(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final sample(Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 11
    const-string v0, "sampler is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v0, Ls8/i7;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Ls8/i7;-><init>(Lg8/p;Lg8/p;Z)V

    return-object v0
.end method

.method public final sample(Lg8/p;Z)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 13
    const-string v0, "sampler is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    new-instance v0, Ls8/i7;

    invoke-direct {v0, p0, p1, p2}, Ls8/i7;-><init>(Lg8/p;Lg8/p;Z)V

    return-object v0
.end method

.method public final scan(Ljava/lang/Object;Lk8/c;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 3
    const-string v0, "initialValue is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Lh0/a;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lh0/a;-><init>(Ljava/lang/Object;I)V

    .line 5
    invoke-virtual {p0, v0, p2}, Lg8/l;->scanWith(Ljava/util/concurrent/Callable;Lk8/c;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final scan(Lk8/c;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "accumulator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/l7;

    invoke-direct {v0, p0, p1}, Ls8/l7;-><init>(Lg8/p;Lk8/c;)V

    return-object v0
.end method

.method public final scanWith(Ljava/util/concurrent/Callable;Lk8/c;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "TR;>;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "seedSupplier is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "accumulator is null"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Ls8/m7;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Ls8/m7;-><init>(Lg8/p;Ljava/util/concurrent/Callable;Lk8/c;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public final serialize()Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/r7;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/r7;-><init>(Lg8/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final share()Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lg8/l;->publish()Ly8/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, Ls8/z5;

    .line 9
    .line 10
    instance-of v2, v0, Ls8/l5;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    new-instance v2, Ls8/o5;

    .line 15
    .line 16
    check-cast v0, Ls8/l5;

    .line 17
    .line 18
    iget-object v0, v0, Ls8/l5;->j:Lg8/l;

    .line 19
    .line 20
    invoke-direct {v2, v0}, Ls8/o5;-><init>(Lg8/p;)V

    .line 21
    .line 22
    .line 23
    move-object v0, v2

    .line 24
    :cond_0
    invoke-direct {v1, v0}, Ls8/z5;-><init>(Ly8/a;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method

.method public final single(Ljava/lang/Object;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "defaultItem is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/t7;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/t7;-><init>(Lg8/p;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final singleElement()Lg8/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/h;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/s7;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ls8/s7;-><init>(Lg8/p;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final singleOrError()Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    new-instance v0, Ls8/t7;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Ls8/t7;-><init>(Lg8/p;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public final skip(J)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-gtz v0, :cond_0

    return-object p0

    .line 1
    :cond_0
    new-instance v0, Ls8/u7;

    invoke-direct {v0, p0, p1, p2}, Ls8/u7;-><init>(Lg8/p;J)V

    return-object v0
.end method

.method public final skip(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-static {p1, p2, p3}, Lg8/l;->timer(JLjava/util/concurrent/TimeUnit;)Lg8/l;

    move-result-object p1

    invoke-virtual {p0, p1}, Lg8/l;->skipUntil(Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final skip(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    invoke-static {p1, p2, p3, p4}, Lg8/l;->timer(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    invoke-virtual {p0, p1}, Lg8/l;->skipUntil(Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    if-ltz p1, :cond_1

    if-nez p1, :cond_0

    return-object p0

    .line 5
    :cond_0
    new-instance v0, Ls8/w7;

    invoke-direct {v0, p0, p1}, Ls8/w7;-><init>(Lg8/p;I)V

    return-object v0

    .line 6
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "count >= 0 required but it was "

    .line 7
    invoke-static {p1, v1}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 8
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v4, Lb9/f;->c:Lv8/w;

    const/4 v5, 0x0

    .line 2
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v6}, Lg8/l;->skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v5, 0x0

    .line 13
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v6}, Lg8/l;->skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 14
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v6}, Lg8/l;->skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "ZI)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 15
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "bufferSize"

    invoke-static {p6, v0}, Lm8/i;->c(ILjava/lang/String;)V

    shl-int/lit8 v7, p6, 0x1

    .line 18
    new-instance v1, Ls8/y7;

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v8, p5

    invoke-direct/range {v1 .. v8}, Ls8/y7;-><init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;IZ)V

    return-object v1
.end method

.method public final skipLast(JLjava/util/concurrent/TimeUnit;Z)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->c:Lv8/w;

    .line 4
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v6}, Lg8/l;->skipLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final skipUntil(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/b8;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/b8;-><init>(Lg8/p;Lg8/p;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final skipWhile(Lk8/o;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/c8;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/c8;-><init>(Lg8/p;Lk8/o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final sorted()Lg8/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lg8/l;->toList()Lg8/w;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    instance-of v1, v0, Ln8/a;

    if-eqz v1, :cond_0

    .line 3
    check-cast v0, Ln8/a;

    invoke-interface {v0}, Ln8/a;->a()Lg8/l;

    move-result-object v0

    goto :goto_0

    .line 4
    :cond_0
    new-instance v1, Lt8/b;

    invoke-direct {v1, v0}, Lt8/b;-><init>(Lg8/y;)V

    move-object v0, v1

    .line 5
    :goto_0
    new-instance v1, La4/g;

    const/16 v2, 0x11

    sget-object v3, Lm8/e;->j:Lm8/e;

    invoke-direct {v1, v3, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 6
    invoke-virtual {v0, v1}, Lg8/l;->map(Lk8/n;)Lg8/l;

    move-result-object v0

    sget-object v1, Lm8/i;->a:Lb4/c;

    invoke-virtual {v0, v1}, Lg8/l;->flatMapIterable(Lk8/n;)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final sorted(Ljava/util/Comparator;)Lg8/l;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 7
    const-string v0, "sortFunction is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lg8/l;->toList()Lg8/w;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    instance-of v1, v0, Ln8/a;

    if-eqz v1, :cond_0

    .line 10
    check-cast v0, Ln8/a;

    invoke-interface {v0}, Ln8/a;->a()Lg8/l;

    move-result-object v0

    goto :goto_0

    .line 11
    :cond_0
    new-instance v1, Lt8/b;

    invoke-direct {v1, v0}, Lt8/b;-><init>(Lg8/y;)V

    move-object v0, v1

    .line 12
    :goto_0
    new-instance v1, La4/g;

    const/16 v2, 0x11

    invoke-direct {v1, p1, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 13
    invoke-virtual {v0, v1}, Lg8/l;->map(Lk8/n;)Lg8/l;

    move-result-object p1

    sget-object v0, Lm8/i;->a:Lb4/c;

    invoke-virtual {p1, v0}, Lg8/l;->flatMapIterable(Lk8/n;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final startWith(Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    .line 3
    new-array v0, v0, [Lg8/p;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p0, v0, p1

    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final startWith(Ljava/lang/Iterable;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "+TT;>;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lg8/l;->fromIterable(Ljava/lang/Iterable;)Lg8/l;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Lg8/p;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p0, v0, p1

    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final startWith(Ljava/lang/Object;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 4
    const-string v0, "item is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-static {p1}, Lg8/l;->just(Ljava/lang/Object;)Lg8/l;

    move-result-object p1

    const/4 v0, 0x2

    new-array v0, v0, [Lg8/p;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const/4 p1, 0x1

    aput-object p0, v0, p1

    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final varargs startWithArray([Ljava/lang/Object;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lg8/l;->fromArray([Ljava/lang/Object;)Lg8/l;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 v0, 0x2

    .line 13
    new-array v0, v0, [Lg8/p;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aput-object p1, v0, v1

    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    aput-object p0, v0, p1

    .line 20
    .line 21
    invoke-static {v0}, Lg8/l;->concatArray([Lg8/p;)Lg8/l;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public final subscribe()Li8/b;
    .locals 3

    .line 1
    sget-object v0, Lm8/i;->d:Lb4/c;

    sget-object v1, Lm8/i;->e:Lb4/c;

    sget-object v2, Lm8/i;->c:Lb4/c;

    invoke-virtual {p0, v0, v1, v2, v0}, Lg8/l;->subscribe(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)Li8/b;

    move-result-object v0

    return-object v0
.end method

.method public final subscribe(Lk8/f;)Li8/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 2
    sget-object v0, Lm8/i;->e:Lb4/c;

    sget-object v1, Lm8/i;->c:Lb4/c;

    sget-object v2, Lm8/i;->d:Lb4/c;

    invoke-virtual {p0, p1, v0, v1, v2}, Lg8/l;->subscribe(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)Li8/b;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lk8/f;Lk8/f;)Li8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            "Lk8/f;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 3
    sget-object v0, Lm8/i;->c:Lb4/c;

    sget-object v1, Lm8/i;->d:Lb4/c;

    invoke-virtual {p0, p1, p2, v0, v1}, Lg8/l;->subscribe(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)Li8/b;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lk8/f;Lk8/f;Lk8/a;)Li8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            "Lk8/f;",
            "Lk8/a;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 4
    sget-object v0, Lm8/i;->d:Lb4/c;

    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->subscribe(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)Li8/b;

    move-result-object p1

    return-object p1
.end method

.method public final subscribe(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)Li8/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/f;",
            "Lk8/f;",
            "Lk8/a;",
            "Lk8/f;",
            ")",
            "Li8/b;"
        }
    .end annotation

    .line 5
    const-string v0, "onNext is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "onError is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, "onComplete is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "onSubscribe is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v0, Lo8/o;

    invoke-direct {v0, p1, p2, p3, p4}, Lo8/o;-><init>(Lk8/f;Lk8/f;Lk8/a;Lk8/f;)V

    .line 10
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    return-object v0
.end method

.method public final subscribe(Lg8/r;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/r;",
            ")V"
        }
    .end annotation

    .line 11
    const-string v0, "observer is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    :try_start_0
    invoke-virtual {p0, p1}, Lg8/l;->subscribeActual(Lg8/r;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 13
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 14
    invoke-static {p1}, Lcom/bumptech/glide/d;->d0(Ljava/lang/Throwable;)V

    .line 15
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Actually not, but can\'t throw other exceptions due to RS"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 17
    throw v0

    :catch_0
    move-exception p1

    .line 18
    throw p1
.end method

.method public abstract subscribeActual(Lg8/r;)V
.end method

.method public final subscribeOn(Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/d8;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/d8;-><init>(Lg8/p;Lg8/v;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final subscribeWith(Lg8/r;)Lg8/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lg8/r;",
            ">(TE;)TE;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lg8/l;->subscribe(Lg8/r;)V

    .line 2
    .line 3
    .line 4
    return-object p1
.end method

.method public final switchIfEmpty(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/e8;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/e8;-><init>(Lg8/p;Lg8/p;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final switchMap(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lg8/l;->switchMap(Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final switchMap(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    instance-of v0, p0, Ln8/d;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Ln8/d;

    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    new-instance v0, Ls8/k6;

    const/4 v1, 0x1

    invoke-direct {v0, p2, p1, v1}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object v0

    .line 8
    :cond_1
    new-instance v0, Ls8/h8;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Ls8/h8;-><init>(Lg8/p;Lk8/n;IZ)V

    return-object v0
.end method

.method public final switchMapCompletable(Lk8/n;)Lg8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/b;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr8/i;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lr8/i;-><init>(Lg8/l;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final switchMapCompletableDelayError(Lk8/n;)Lg8/b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/n;",
            ")",
            "Lg8/b;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr8/i;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lr8/i;-><init>(Lg8/l;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final switchMapDelayError(Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lg8/l;->switchMapDelayError(Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final switchMapDelayError(Lk8/n;I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 2
    const-string v0, "mapper is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 4
    instance-of v0, p0, Ln8/d;

    if-eqz v0, :cond_1

    .line 5
    move-object p2, p0

    check-cast p2, Ln8/d;

    invoke-interface {p2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object p2

    if-nez p2, :cond_0

    .line 6
    invoke-static {}, Lg8/l;->empty()Lg8/l;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    new-instance v0, Ls8/k6;

    const/4 v1, 0x1

    invoke-direct {v0, p2, p1, v1}, Ls8/k6;-><init>(Ljava/lang/Object;Lk8/n;I)V

    return-object v0

    .line 8
    :cond_1
    new-instance v0, Ls8/h8;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p2, v1}, Ls8/h8;-><init>(Lg8/p;Lk8/n;IZ)V

    return-object v0
.end method

.method public final switchMapMaybe(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr8/l;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lr8/l;-><init>(Lg8/l;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final switchMapMaybeDelayError(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr8/l;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lr8/l;-><init>(Lg8/l;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final switchMapSingle(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr8/o;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lr8/o;-><init>(Lg8/l;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final switchMapSingleDelayError(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "mapper is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lr8/o;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lr8/o;-><init>(Lg8/l;Lk8/n;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final take(J)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    .line 1
    new-instance v0, Ls8/j8;

    invoke-direct {v0, p0, p1, p2}, Ls8/j8;-><init>(Lg8/p;J)V

    return-object v0

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "count >= 0 required but it was "

    .line 3
    invoke-static {p1, p2, v1}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final take(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    invoke-static {p1, p2, p3}, Lg8/l;->timer(JLjava/util/concurrent/TimeUnit;)Lg8/l;

    move-result-object p1

    invoke-virtual {p0, p1}, Lg8/l;->takeUntil(Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final take(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 10
    invoke-static {p1, p2, p3, p4}, Lg8/l;->timer(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    invoke-virtual {p0, p1}, Lg8/l;->takeUntil(Lg8/p;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(I)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    if-ltz p1, :cond_2

    if-nez p1, :cond_0

    .line 7
    new-instance p1, Ls8/c4;

    invoke-direct {p1, p0}, Ls8/c4;-><init>(Lg8/p;)V

    return-object p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    .line 8
    new-instance p1, Ls8/m8;

    invoke-direct {p1, p0}, Ls8/m8;-><init>(Lg8/p;)V

    return-object p1

    .line 9
    :cond_1
    new-instance v0, Ls8/l8;

    invoke-direct {v0, p0, p1}, Ls8/l8;-><init>(Lg8/p;I)V

    return-object v0

    .line 10
    :cond_2
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "count >= 0 required but it was "

    .line 11
    invoke-static {p1, v1}, La5/a;->h(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 12
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final takeLast(JJLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v6, Lb9/f;->c:Lv8/w;

    const/4 v7, 0x0

    .line 2
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v8

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v8}, Lg8/l;->takeLast(JJLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v7, 0x0

    .line 17
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v8

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v8}, Lg8/l;->takeLast(JJLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JJLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "ZI)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 18
    const-string v0, "unit is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    const-string v0, "scheduler is null"

    move-object/from16 v7, p6

    invoke-static {v7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string v0, "bufferSize"

    move/from16 v8, p8

    invoke-static {v8, v0}, Lm8/i;->c(ILjava/lang/String;)V

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    .line 21
    new-instance v0, Ls8/o8;

    move-object v1, p0

    move-wide v2, p1

    move-wide v4, p3

    move-object v6, p5

    move/from16 v9, p7

    invoke-direct/range {v0 .. v9}, Ls8/o8;-><init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;IZ)V

    return-object v0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    const-string v1, "count >= 0 required but it was "

    .line 23
    invoke-static {p1, p2, v1}, Landroidx/compose/foundation/b;->q(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 24
    invoke-direct {v0, v1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->c:Lv8/w;

    const/4 v5, 0x0

    .line 4
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    invoke-virtual/range {v0 .. v6}, Lg8/l;->takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v5, 0x0

    .line 29
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    invoke-virtual/range {v0 .. v6}, Lg8/l;->takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 30
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-virtual/range {v0 .. v6}, Lg8/l;->takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "ZI)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const-wide v1, 0x7fffffffffffffffL

    move-object v0, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    move v8, p6

    .line 31
    invoke-virtual/range {v0 .. v8}, Lg8/l;->takeLast(JJLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeLast(JLjava/util/concurrent/TimeUnit;Z)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 5
    sget-object v4, Lb9/f;->c:Lv8/w;

    .line 6
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v6

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    invoke-virtual/range {v0 .. v6}, Lg8/l;->takeLast(JLjava/util/concurrent/TimeUnit;Lg8/v;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final takeUntil(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Ls8/q8;

    invoke-direct {v0, p0, p1}, Ls8/q8;-><init>(Lg8/p;Lg8/p;)V

    return-object v0
.end method

.method public final takeUntil(Lk8/o;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "stopPredicate is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ls8/r8;

    invoke-direct {v0, p0, p1}, Ls8/r8;-><init>(Lg8/p;Lk8/o;)V

    return-object v0
.end method

.method public final takeWhile(Lk8/o;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk8/o;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "predicate is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/s8;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/s8;-><init>(Lg8/p;Lk8/o;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final test()Lz8/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lz8/g;"
        }
    .end annotation

    .line 1
    new-instance v0, Lz8/g;

    invoke-direct {v0}, Lz8/g;-><init>()V

    .line 2
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    return-object v0
.end method

.method public final test(Z)Lz8/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lz8/g;"
        }
    .end annotation

    .line 3
    new-instance v0, Lz8/g;

    invoke-direct {v0}, Lz8/g;-><init>()V

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {v0}, Lz8/g;->dispose()V

    .line 5
    :cond_0
    invoke-virtual {p0, v0}, Lg8/l;->subscribe(Lg8/r;)V

    return-object v0
.end method

.method public final throttleFirst(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->throttleFirst(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleFirst(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v1, Ls8/u8;

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Ls8/u8;-><init>(Lg8/p;JLjava/util/concurrent/TimeUnit;Lg8/v;)V

    return-object v1
.end method

.method public final throttleLast(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lg8/l;->sample(JLjava/util/concurrent/TimeUnit;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLast(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2, p3, p4}, Lg8/l;->sample(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v4, Lb9/f;->a:Lg8/v;

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    .line 2
    invoke-virtual/range {v0 .. v5}, Lg8/l;->throttleLatest(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 5
    invoke-virtual/range {v0 .. v5}, Lg8/l;->throttleLatest(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "unit is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string v0, "scheduler is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v1, Ls8/w8;

    move-object v2, p0

    move-wide v3, p1

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-direct/range {v1 .. v7}, Ls8/w8;-><init>(Lg8/l;JLjava/util/concurrent/TimeUnit;Lg8/v;Z)V

    return-object v1
.end method

.method public final throttleLatest(JLjava/util/concurrent/TimeUnit;Z)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Z)",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move v5, p4

    .line 4
    invoke-virtual/range {v0 .. v5}, Lg8/l;->throttleLatest(JLjava/util/concurrent/TimeUnit;Lg8/v;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleWithTimeout(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lg8/l;->debounce(JLjava/util/concurrent/TimeUnit;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final throttleWithTimeout(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 2
    invoke-virtual {p0, p1, p2, p3, p4}, Lg8/l;->debounce(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final timeInterval()Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 3
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    sget-object v1, Lb9/f;->a:Lg8/v;

    .line 5
    invoke-virtual {p0, v0, v1}, Lg8/l;->timeInterval(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final timeInterval(Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 6
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p0, v0, p1}, Lg8/l;->timeInterval(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final timeInterval(Ljava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-virtual {p0, p1, v0}, Lg8/l;->timeInterval(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final timeInterval(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 7
    const-string v0, "unit is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "scheduler is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v0, Ls8/y8;

    invoke-direct {v0, p0, p1, p2}, Ls8/y8;-><init>(Lg8/p;Ljava/util/concurrent/TimeUnit;Lg8/v;)V

    return-object v0
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v5, 0x0

    .line 1
    sget-object v4, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    .line 2
    invoke-virtual/range {v0 .. v5}, Lg8/l;->c(JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)Ls8/h9;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lg8/p;)Lg8/l;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 6
    const-string v0, "other is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    sget-object v5, Lb9/f;->a:Lg8/v;

    move-object v1, p0

    move-wide v2, p1

    move-object v4, p3

    move-object v6, p4

    .line 8
    invoke-virtual/range {v1 .. v6}, Lg8/l;->c(JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)Ls8/h9;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 11
    invoke-virtual/range {v0 .. v5}, Lg8/l;->c(JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)Ls8/h9;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 9
    const-string v0, "other is null"

    invoke-static {p5, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-virtual/range {p0 .. p5}, Lg8/l;->c(JLjava/util/concurrent/TimeUnit;Lg8/v;Lg8/p;)Ls8/h9;

    move-result-object p1

    return-object p1
.end method

.method public final timeout(Lg8/p;Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 12
    const-string v0, "firstTimeoutIndicator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string v0, "itemTimeoutIndicator is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    new-instance v0, Ls8/c9;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Ls8/c9;-><init>(Lg8/l;Lg8/p;Lk8/n;Lg8/p;)V

    return-object v0
.end method

.method public final timeout(Lg8/p;Lk8/n;Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 15
    const-string v0, "firstTimeoutIndicator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string v0, "other is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string v0, "itemTimeoutIndicator is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    new-instance v0, Ls8/c9;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/c9;-><init>(Lg8/l;Lg8/p;Lk8/n;Lg8/p;)V

    return-object v0
.end method

.method public final timeout(Lk8/n;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 19
    const-string v0, "itemTimeoutIndicator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    new-instance v0, Ls8/c9;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, v1}, Ls8/c9;-><init>(Lg8/l;Lg8/p;Lk8/n;Lg8/p;)V

    return-object v0
.end method

.method public final timeout(Lk8/n;Lg8/p;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 3
    const-string v0, "other is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    const-string v0, "itemTimeoutIndicator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/c9;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1, p1, p2}, Ls8/c9;-><init>(Lg8/l;Lg8/p;Lk8/n;Lg8/p;)V

    return-object v0
.end method

.method public final timestamp()Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 3
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 4
    sget-object v1, Lb9/f;->a:Lg8/v;

    .line 5
    invoke-virtual {p0, v0, v1}, Lg8/l;->timestamp(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object v0

    return-object v0
.end method

.method public final timestamp(Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 6
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p0, v0, p1}, Lg8/l;->timestamp(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final timestamp(Ljava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-virtual {p0, p1, v0}, Lg8/l;->timestamp(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final timestamp(Ljava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Lb9/g;",
            ">;"
        }
    .end annotation

    .line 7
    const-string v0, "unit is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    const-string v0, "scheduler is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    new-instance v0, Ld0/c;

    const/16 v1, 0xb

    invoke-direct {v0, v1, p1, p2}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 10
    invoke-virtual {p0, v0}, Lg8/l;->map(Lk8/n;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final to(Lk8/n;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")TR;"
        }
    .end annotation

    .line 1
    :try_start_0
    const-string v0, "converter is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, p0}, Lk8/n;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    return-object p1

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    invoke-static {p1}, Lea/f0;->b0(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    invoke-static {p1}, Lx8/h;->d(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    throw p1
.end method

.method public final toFlowable(Lg8/a;)Lg8/f;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/a;",
            ")",
            "Lg8/f;"
        }
    .end annotation

    .line 1
    new-instance v1, Lp8/c;

    .line 2
    .line 3
    invoke-direct {v1, p0}, Lp8/c;-><init>(Lg8/l;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_3

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    if-eq p1, v0, :cond_2

    .line 14
    .line 15
    const/4 v0, 0x3

    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/4 v0, 0x4

    .line 19
    if-eq p1, v0, :cond_0

    .line 20
    .line 21
    sget v2, Lg8/f;->j:I

    .line 22
    .line 23
    const-string p1, "capacity"

    .line 24
    .line 25
    invoke-static {v2, p1}, Lm8/i;->c(ILjava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance v0, Lp8/e;

    .line 29
    .line 30
    sget-object v5, Lm8/i;->c:Lb4/c;

    .line 31
    .line 32
    const/4 v3, 0x1

    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct/range {v0 .. v5}, Lp8/e;-><init>(Lg8/f;IZZLk8/a;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_0
    new-instance p1, Lp8/k;

    .line 39
    .line 40
    invoke-direct {p1, v1}, Lp8/k;-><init>(Lg8/f;)V

    .line 41
    .line 42
    .line 43
    return-object p1

    .line 44
    :cond_1
    new-instance p1, Lp8/g;

    .line 45
    .line 46
    invoke-direct {p1, v1}, Lp8/g;-><init>(Lg8/f;)V

    .line 47
    .line 48
    .line 49
    return-object p1

    .line 50
    :cond_2
    new-instance p1, Lp8/i;

    .line 51
    .line 52
    invoke-direct {p1, v1}, Lp8/i;-><init>(Lg8/f;)V

    .line 53
    .line 54
    .line 55
    return-object p1

    .line 56
    :cond_3
    return-object v1
.end method

.method public final toFuture()Ljava/util/concurrent/Future;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/Future<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lo8/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lo8/l;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lg8/l;->subscribeWith(Lg8/r;)Lg8/r;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/concurrent/Future;

    .line 11
    .line 12
    return-object v0
.end method

.method public final toList()Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    const/16 v0, 0x10

    .line 1
    invoke-virtual {p0, v0}, Lg8/l;->toList(I)Lg8/w;

    move-result-object v0

    return-object v0
.end method

.method public final toList(I)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lg8/w;"
        }
    .end annotation

    .line 2
    const-string v0, "capacityHint"

    invoke-static {p1, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 3
    new-instance v0, Ls8/l9;

    invoke-direct {v0, p0, p1}, Ls8/l9;-><init>(Lg8/p;I)V

    return-object v0
.end method

.method public final toList(Ljava/util/concurrent/Callable;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U::",
            "Ljava/util/Collection<",
            "-TT;>;>(",
            "Ljava/util/concurrent/Callable<",
            "TU;>;)",
            "Lg8/w;"
        }
    .end annotation

    .line 4
    const-string v0, "collectionSupplier is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v0, Ls8/l9;

    invoke-direct {v0, p0, p1}, Ls8/l9;-><init>(Lg8/p;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method

.method public final toMap(Lk8/n;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v0, Lm8/h;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lm8/h;-><init>(Lk8/n;I)V

    .line 3
    sget-object p1, Lx8/i;->j:Lx8/i;

    invoke-virtual {p0, p1, v0}, Lg8/l;->collect(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toMap(Lk8/n;Lk8/n;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 4
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ld0/c;

    const/16 v1, 0xc

    invoke-direct {v0, v1, p2, p1}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 7
    sget-object p1, Lx8/i;->j:Lx8/i;

    invoke-virtual {p0, p1, v0}, Lg8/l;->collect(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toMap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;TV;>;>;)",
            "Lg8/w;"
        }
    .end annotation

    .line 8
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "mapSupplier is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Ld0/c;

    const/16 v1, 0xc

    invoke-direct {v0, v1, p2, p1}, Ld0/c;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p0, p3, v0}, Lg8/l;->collect(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lk8/n;)Lg8/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->a:Lb4/c;

    .line 2
    sget-object v1, Lx8/i;->j:Lx8/i;

    .line 3
    sget-object v2, Lx8/b;->j:Lx8/b;

    .line 4
    invoke-virtual {p0, p1, v0, v1, v2}, Lg8/l;->toMultimap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;Lk8/n;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lk8/n;Lk8/n;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 5
    sget-object v0, Lx8/i;->j:Lx8/i;

    .line 6
    sget-object v1, Lx8/b;->j:Lx8/b;

    .line 7
    invoke-virtual {p0, p1, p2, v0, v1}, Lg8/l;->toMultimap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;Lk8/n;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;)",
            "Lg8/w;"
        }
    .end annotation

    .line 14
    sget-object v0, Lx8/b;->j:Lx8/b;

    invoke-virtual {p0, p1, p2, p3, v0}, Lg8/l;->toMultimap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;Lk8/n;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toMultimap(Lk8/n;Lk8/n;Ljava/util/concurrent/Callable;Lk8/n;)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<K:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lk8/n;",
            "Lk8/n;",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/util/Collection<",
            "TV;>;>;>;",
            "Lk8/n;",
            ")",
            "Lg8/w;"
        }
    .end annotation

    .line 8
    const-string v0, "keySelector is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    const-string v0, "valueSelector is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string v0, "mapSupplier is null"

    invoke-static {p3, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "collectionFactory is null"

    invoke-static {p4, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v0, Ll0/h;

    const/4 v1, 0x5

    invoke-direct {v0, p4, p2, p1, v1}, Ll0/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 13
    invoke-virtual {p0, p3, v0}, Lg8/l;->collect(Ljava/util/concurrent/Callable;Lk8/b;)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toSortedList()Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg8/w;"
        }
    .end annotation

    .line 1
    sget-object v0, Lm8/i;->i:Lm8/f;

    invoke-virtual {p0, v0}, Lg8/l;->toSortedList(Ljava/util/Comparator;)Lg8/w;

    move-result-object v0

    return-object v0
.end method

.method public final toSortedList(I)Lg8/w;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lg8/w;"
        }
    .end annotation

    .line 12
    sget-object v0, Lm8/i;->i:Lm8/f;

    invoke-virtual {p0, v0, p1}, Lg8/l;->toSortedList(Ljava/util/Comparator;I)Lg8/w;

    move-result-object p1

    return-object p1
.end method

.method public final toSortedList(Ljava/util/Comparator;)Lg8/w;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;)",
            "Lg8/w;"
        }
    .end annotation

    .line 2
    const-string v0, "comparator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p0}, Lg8/l;->toList()Lg8/w;

    move-result-object v0

    .line 4
    new-instance v1, La4/g;

    const/16 v2, 0x11

    invoke-direct {v1, p1, v2}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    new-instance p1, Lt8/a;

    invoke-direct {p1, v0, v1}, Lt8/a;-><init>(Lg8/y;Lk8/n;)V

    return-object p1
.end method

.method public final toSortedList(Ljava/util/Comparator;I)Lg8/w;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Comparator<",
            "-TT;>;I)",
            "Lg8/w;"
        }
    .end annotation

    .line 7
    const-string v0, "comparator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0, p2}, Lg8/l;->toList(I)Lg8/w;

    move-result-object p2

    .line 9
    new-instance v0, La4/g;

    const/16 v1, 0x11

    invoke-direct {v0, p1, v1}, La4/g;-><init>(Ljava/lang/Object;I)V

    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    new-instance p1, Lt8/a;

    invoke-direct {p1, p2, v0}, Lt8/a;-><init>(Lg8/y;Lk8/n;)V

    return-object p1
.end method

.method public final unsubscribeOn(Lg8/v;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "scheduler is null"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ls8/n9;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, Ls8/n9;-><init>(Lg8/p;Lg8/v;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final window(J)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 9
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    move-wide v3, p1

    move-object v0, p0

    move-wide v1, p1

    invoke-virtual/range {v0 .. v5}, Lg8/l;->window(JJI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJ)Lg8/l;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 10
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v5

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    invoke-virtual/range {v0 .. v5}, Lg8/l;->window(JJI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJI)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJI)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 11
    const-string v0, "count"

    invoke-static {p1, p2, v0}, Lm8/i;->d(JLjava/lang/String;)V

    .line 12
    const-string v0, "skip"

    invoke-static {p3, p4, v0}, Lm8/i;->d(JLjava/lang/String;)V

    .line 13
    const-string v0, "bufferSize"

    invoke-static {p5, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 14
    new-instance v1, Ls8/s9;

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p3

    move v7, p5

    invoke-direct/range {v1 .. v7}, Ls8/s9;-><init>(Lg8/p;JJI)V

    return-object v1
.end method

.method public final window(JJLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 1
    sget-object v6, Lb9/f;->a:Lg8/v;

    .line 2
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v7

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JJLjava/util/concurrent/TimeUnit;Lg8/v;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 15
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v7

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JJLjava/util/concurrent/TimeUnit;Lg8/v;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JJLjava/util/concurrent/TimeUnit;Lg8/v;I)Lg8/l;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "I)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 16
    const-string v0, "timespan"

    invoke-static {p1, p2, v0}, Lm8/i;->d(JLjava/lang/String;)V

    .line 17
    const-string v0, "timeskip"

    move-wide/from16 v5, p3

    invoke-static {v5, v6, v0}, Lm8/i;->d(JLjava/lang/String;)V

    .line 18
    const-string v0, "bufferSize"

    move/from16 v11, p7

    invoke-static {v11, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 19
    const-string v0, "scheduler is null"

    move-object/from16 v8, p6

    invoke-static {v8, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string v0, "unit is null"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v1, Ls8/ga;

    const-wide v9, 0x7fffffffffffffffL

    const/4 v12, 0x0

    move-object v2, p0

    move-wide v3, p1

    invoke-direct/range {v1 .. v12}, Ls8/ga;-><init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;JIZ)V

    return-object v1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 3
    sget-object v4, Lb9/f;->a:Lg8/v;

    const-wide v5, 0x7fffffffffffffffL

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    .line 4
    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;J)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "J)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 5
    sget-object v4, Lb9/f;->a:Lg8/v;

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-wide v5, p4

    .line 6
    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;JZ)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "JZ)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 7
    sget-object v4, Lb9/f;->a:Lg8/v;

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-wide v5, p4

    move v7, p6

    .line 8
    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lg8/v;)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            ")",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    const-wide v5, 0x7fffffffffffffffL

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    .line 22
    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lg8/v;J)Lg8/l;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "J)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    const/4 v7, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move-wide v5, p5

    .line 23
    invoke-virtual/range {v0 .. v7}, Lg8/l;->window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZ)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZ)Lg8/l;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "JZ)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 24
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v8

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move-wide v5, p5

    move/from16 v7, p7

    invoke-virtual/range {v0 .. v8}, Lg8/l;->window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(JLjava/util/concurrent/TimeUnit;Lg8/v;JZI)Lg8/l;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lg8/v;",
            "JZI)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 25
    const-string v0, "bufferSize"

    move/from16 v11, p8

    invoke-static {v11, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 26
    const-string v0, "scheduler is null"

    move-object/from16 v8, p4

    invoke-static {v8, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    const-string v0, "unit is null"

    move-object/from16 v7, p3

    invoke-static {v7, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    const-string v0, "count"

    move-wide/from16 v9, p5

    invoke-static {v9, v10, v0}, Lm8/i;->d(JLjava/lang/String;)V

    .line 29
    new-instance v1, Ls8/ga;

    move-wide v5, p1

    move-object v2, p0

    move-wide v3, p1

    move/from16 v12, p7

    invoke-direct/range {v1 .. v12}, Ls8/ga;-><init>(Lg8/p;JJLjava/util/concurrent/TimeUnit;Lg8/v;JIZ)V

    return-object v1
.end method

.method public final window(Lg8/p;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            ")",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 30
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lg8/l;->window(Lg8/p;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(Lg8/p;I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "I)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 31
    const-string v0, "boundary is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 33
    new-instance v0, Ls8/u9;

    invoke-direct {v0, p0, p1, p2}, Ls8/u9;-><init>(Lg8/p;Lg8/p;I)V

    return-object v0
.end method

.method public final window(Lg8/p;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 34
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, v0}, Lg8/l;->window(Lg8/p;Lk8/n;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(Lg8/p;Lk8/n;I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "V:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/n;",
            "I)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 35
    const-string v0, "openingIndicator is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    const-string v0, "closingIndicator is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    const-string v0, "bufferSize"

    invoke-static {p3, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 38
    new-instance v0, Ls8/y9;

    invoke-direct {v0, p0, p1, p2, p3}, Ls8/y9;-><init>(Lg8/p;Lg8/p;Lk8/n;I)V

    return-object v0
.end method

.method public final window(Ljava/util/concurrent/Callable;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 39
    invoke-static {}, Lg8/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, v0}, Lg8/l;->window(Ljava/util/concurrent/Callable;I)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final window(Ljava/util/concurrent/Callable;I)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<B:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lg8/p;",
            ">;I)",
            "Lg8/l<",
            "Lg8/l<",
            "TT;>;>;"
        }
    .end annotation

    .line 40
    const-string v0, "boundary is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    const-string v0, "bufferSize"

    invoke-static {p2, v0}, Lm8/i;->c(ILjava/lang/String;)V

    .line 42
    new-instance v0, Ls8/aa;

    invoke-direct {v0, p0, p1, p2}, Ls8/aa;-><init>(Lg8/p;Ljava/util/concurrent/Callable;I)V

    return-object v0
.end method

.method public final withLatestFrom(Lg8/p;Lg8/p;Lg8/p;Lg8/p;Lk8/i;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "T4:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/i;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 13
    const-string v0, "o1 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    const-string p1, "o2 is null"

    invoke-static {p2, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    const-string p1, "o3 is null"

    invoke-static {p3, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    const-string p1, "o4 is null"

    invoke-static {p4, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    const-string p1, "combiner is null"

    invoke-static {p5, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    const-string p1, "f is null"

    const/4 p2, 0x0

    invoke-static {p2, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p2
.end method

.method public final withLatestFrom(Lg8/p;Lg8/p;Lg8/p;Lk8/h;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "T3:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/h;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 8
    const-string v0, "o1 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    const-string p1, "o2 is null"

    invoke-static {p2, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    const-string p1, "o3 is null"

    invoke-static {p3, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string p1, "combiner is null"

    invoke-static {p4, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    const-string p1, "f is null"

    const/4 p2, 0x0

    invoke-static {p2, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p2
.end method

.method public final withLatestFrom(Lg8/p;Lg8/p;Lk8/g;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T1:",
            "Ljava/lang/Object;",
            "T2:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lg8/p;",
            "Lk8/g;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 4
    const-string v0, "o1 is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    const-string p1, "o2 is null"

    invoke-static {p2, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "combiner is null"

    invoke-static {p3, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    const-string p1, "f is null"

    const/4 p2, 0x0

    invoke-static {p2, p1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    throw p2
.end method

.method public final withLatestFrom(Lg8/p;Lk8/c;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/ia;

    invoke-direct {v0, p0, p2, p1}, Ls8/ia;-><init>(Lg8/p;Lk8/c;Lg8/p;)V

    return-object v0
.end method

.method public final withLatestFrom(Ljava/lang/Iterable;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+",
            "Lg8/p;",
            ">;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 22
    const-string v0, "others is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    new-instance v0, Ls8/la;

    invoke-direct {v0, p0, p1, p2}, Ls8/la;-><init>(Lg8/p;Ljava/lang/Iterable;Lk8/n;)V

    return-object v0
.end method

.method public final withLatestFrom([Lg8/p;Lk8/n;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">([",
            "Lg8/p;",
            "Lk8/n;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 19
    const-string v0, "others is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    const-string v0, "combiner is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    new-instance v0, Ls8/la;

    invoke-direct {v0, p0, p1, p2}, Ls8/la;-><init>(Lg8/p;[Lg8/p;Lk8/n;)V

    return-object v0
.end method

.method public final zipWith(Lg8/p;Lk8/c;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 4
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-static {p0, p1, p2}, Lg8/l;->zip(Lg8/p;Lg8/p;Lk8/c;)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Lg8/p;Lk8/c;Z)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/c;",
            "Z)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 6
    invoke-static {p0, p1, p2, p3}, Lg8/l;->zip(Lg8/p;Lg8/p;Lk8/c;Z)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Lg8/p;Lk8/c;ZI)Lg8/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lg8/p;",
            "Lk8/c;",
            "ZI)",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 7
    invoke-static {p0, p1, p2, p3, p4}, Lg8/l;->zip(Lg8/p;Lg8/p;Lk8/c;ZI)Lg8/l;

    move-result-object p1

    return-object p1
.end method

.method public final zipWith(Ljava/lang/Iterable;Lk8/c;)Lg8/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<U:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "TU;>;",
            "Lk8/c;",
            ")",
            "Lg8/l<",
            "TR;>;"
        }
    .end annotation

    .line 1
    const-string v0, "other is null"

    invoke-static {p1, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    const-string v0, "zipper is null"

    invoke-static {p2, v0}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ls8/pa;

    invoke-direct {v0, p0, p1, p2}, Ls8/pa;-><init>(Lg8/l;Ljava/lang/Iterable;Lk8/c;)V

    return-object v0
.end method
