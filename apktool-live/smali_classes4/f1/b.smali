.class public final Lf1/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:I

.field public b:I

.field public c:Ljava/io/Serializable;


# virtual methods
.method public a()Lg0/h;
    .locals 2

    .line 1
    new-instance v0, Lg0/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lg0/h;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lf1/b;->a:I

    .line 7
    .line 8
    iput v1, v0, Lg0/h;->a:I

    .line 9
    .line 10
    iget v1, p0, Lf1/b;->b:I

    .line 11
    .line 12
    iput v1, v0, Lg0/h;->b:I

    .line 13
    .line 14
    iget-object v1, p0, Lf1/b;->c:Ljava/io/Serializable;

    .line 15
    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    iput-object v1, v0, Lg0/h;->c:Ljava/lang/String;

    .line 19
    .line 20
    return-object v0
.end method
