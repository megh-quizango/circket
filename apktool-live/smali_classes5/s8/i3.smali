.class public final Ls8/i3;
.super Lo8/c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final j:Lg8/r;

.field public final k:[Ljava/lang/Object;

.field public l:I

.field public m:Z

.field public volatile n:Z


# direct methods
.method public constructor <init>(Lg8/r;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo8/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls8/i3;->j:Lg8/r;

    .line 5
    .line 6
    iput-object p2, p0, Ls8/i3;->k:[Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(I)I
    .locals 0

    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Ls8/i3;->m:Z

    .line 3
    .line 4
    return p1
.end method

.method public final clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Ls8/i3;->k:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    iput v0, p0, Ls8/i3;->l:I

    .line 5
    .line 6
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Ls8/i3;->n:Z

    .line 3
    .line 4
    return-void
.end method

.method public final isEmpty()Z
    .locals 2

    .line 1
    iget v0, p0, Ls8/i3;->l:I

    .line 2
    .line 3
    iget-object v1, p0, Ls8/i3;->k:[Ljava/lang/Object;

    .line 4
    .line 5
    array-length v1, v1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    return v0
.end method

.method public final poll()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Ls8/i3;->l:I

    .line 2
    .line 3
    iget-object v1, p0, Ls8/i3;->k:[Ljava/lang/Object;

    .line 4
    .line 5
    array-length v2, v1

    .line 6
    if-eq v0, v2, :cond_0

    .line 7
    .line 8
    add-int/lit8 v2, v0, 0x1

    .line 9
    .line 10
    iput v2, p0, Ls8/i3;->l:I

    .line 11
    .line 12
    aget-object v0, v1, v0

    .line 13
    .line 14
    const-string v1, "The array element is null"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lm8/i;->b(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return-object v0
.end method
