.class public final Le9/f;
.super Le9/g;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/util/RandomAccess;


# instance fields
.field public final j:Le9/g;

.field public final k:I

.field public final l:I


# direct methods
.method public constructor <init>(Le9/g;II)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le9/g;",
            "II)V"
        }
    .end annotation

    .line 1
    const-string v0, "list"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/s;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Le9/f;->j:Le9/g;

    .line 10
    .line 11
    iput p2, p0, Le9/f;->k:I

    .line 12
    .line 13
    sget-object v0, Le9/g;->Companion:Le9/c;

    .line 14
    .line 15
    invoke-virtual {p1}, Le9/a;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    invoke-static {p2, p3, p1}, Le9/c;->d(III)V

    .line 23
    .line 24
    .line 25
    sub-int/2addr p3, p2

    .line 26
    iput p3, p0, Le9/f;->l:I

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final get(I)Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Le9/g;->Companion:Le9/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, p0, Le9/f;->l:I

    .line 7
    .line 8
    invoke-static {p1, v0}, Le9/c;->b(II)V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Le9/f;->k:I

    .line 12
    .line 13
    add-int/2addr v0, p1

    .line 14
    iget-object p1, p0, Le9/f;->j:Le9/g;

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Le9/g;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public final getSize()I
    .locals 1

    .line 1
    iget v0, p0, Le9/f;->l:I

    .line 2
    .line 3
    return v0
.end method

.method public final subList(II)Ljava/util/List;
    .locals 2

    .line 1
    sget-object v0, Le9/g;->Companion:Le9/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget v0, p0, Le9/f;->l:I

    .line 7
    .line 8
    invoke-static {p1, p2, v0}, Le9/c;->d(III)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Le9/f;

    .line 12
    .line 13
    iget v1, p0, Le9/f;->k:I

    .line 14
    .line 15
    add-int/2addr p1, v1

    .line 16
    add-int/2addr v1, p2

    .line 17
    iget-object p2, p0, Le9/f;->j:Le9/g;

    .line 18
    .line 19
    invoke-direct {v0, p2, p1, v1}, Le9/f;-><init>(Le9/g;II)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method
