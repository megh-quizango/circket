.class public final Lea/l0;
.super Lk9/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public synthetic j:Ljava/lang/Object;

.field public k:I


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lea/l0;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lea/l0;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lea/l0;->k:I

    .line 9
    .line 10
    invoke-static {p0}, Lea/f0;->h(Lk9/c;)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lj9/a;->j:Lj9/a;

    .line 14
    .line 15
    return-object p1
.end method
