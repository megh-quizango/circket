.class public final Lb3/a0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:I

.field public b:Lb3/n;

.field public c:[[I

.field public d:[Lb3/n;

.field public e:Lb3/z;

.field public f:Lb3/z;

.field public g:Lb3/z;

.field public h:Lb3/z;


# direct methods
.method public constructor <init>(Lb3/b0;)V
    .locals 5
    .param p1    # Lb3/b0;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget v0, p1, Lb3/b0;->a:I

    iput v0, p0, Lb3/a0;->a:I

    .line 3
    iget-object v1, p1, Lb3/b0;->b:Lb3/n;

    iput-object v1, p0, Lb3/a0;->b:Lb3/n;

    .line 4
    iget-object v1, p1, Lb3/b0;->c:[[I

    array-length v2, v1

    new-array v2, v2, [[I

    iput-object v2, p0, Lb3/a0;->c:[[I

    .line 5
    iget-object v3, p1, Lb3/b0;->d:[Lb3/n;

    array-length v4, v3

    new-array v4, v4, [Lb3/n;

    iput-object v4, p0, Lb3/a0;->d:[Lb3/n;

    const/4 v4, 0x0

    .line 6
    invoke-static {v1, v4, v2, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 7
    iget-object v0, p0, Lb3/a0;->d:[Lb3/n;

    iget v1, p0, Lb3/a0;->a:I

    invoke-static {v3, v4, v0, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 8
    iget-object v0, p1, Lb3/b0;->e:Lb3/z;

    iput-object v0, p0, Lb3/a0;->e:Lb3/z;

    .line 9
    iget-object v0, p1, Lb3/b0;->f:Lb3/z;

    iput-object v0, p0, Lb3/a0;->f:Lb3/z;

    .line 10
    iget-object v0, p1, Lb3/b0;->g:Lb3/z;

    iput-object v0, p0, Lb3/a0;->g:Lb3/z;

    .line 11
    iget-object p1, p1, Lb3/b0;->h:Lb3/z;

    iput-object p1, p0, Lb3/a0;->h:Lb3/z;

    return-void
.end method

.method public constructor <init>(Lb3/n;)V
    .locals 1
    .param p1    # Lb3/n;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-virtual {p0}, Lb3/a0;->b()V

    .line 14
    sget-object v0, Landroid/util/StateSet;->WILD_CARD:[I

    invoke-virtual {p0, v0, p1}, Lb3/a0;->a([ILb3/n;)V

    return-void
.end method


# virtual methods
.method public final a([ILb3/n;)V
    .locals 5

    .line 1
    iget v0, p0, Lb3/a0;->a:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    array-length v1, p1

    .line 6
    if-nez v1, :cond_1

    .line 7
    .line 8
    :cond_0
    iput-object p2, p0, Lb3/a0;->b:Lb3/n;

    .line 9
    .line 10
    :cond_1
    iget-object v1, p0, Lb3/a0;->c:[[I

    .line 11
    .line 12
    array-length v2, v1

    .line 13
    if-lt v0, v2, :cond_2

    .line 14
    .line 15
    add-int/lit8 v2, v0, 0xa

    .line 16
    .line 17
    new-array v3, v2, [[I

    .line 18
    .line 19
    const/4 v4, 0x0

    .line 20
    invoke-static {v1, v4, v3, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    iput-object v3, p0, Lb3/a0;->c:[[I

    .line 24
    .line 25
    new-array v1, v2, [Lb3/n;

    .line 26
    .line 27
    iget-object v2, p0, Lb3/a0;->d:[Lb3/n;

    .line 28
    .line 29
    invoke-static {v2, v4, v1, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lb3/a0;->d:[Lb3/n;

    .line 33
    .line 34
    :cond_2
    iget-object v0, p0, Lb3/a0;->c:[[I

    .line 35
    .line 36
    iget v1, p0, Lb3/a0;->a:I

    .line 37
    .line 38
    aput-object p1, v0, v1

    .line 39
    .line 40
    iget-object p1, p0, Lb3/a0;->d:[Lb3/n;

    .line 41
    .line 42
    aput-object p2, p1, v1

    .line 43
    .line 44
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    iput v1, p0, Lb3/a0;->a:I

    .line 47
    .line 48
    return-void
.end method

.method public final b()V
    .locals 2

    .line 1
    new-instance v0, Lb3/n;

    .line 2
    .line 3
    invoke-direct {v0}, Lb3/n;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lb3/a0;->b:Lb3/n;

    .line 7
    .line 8
    const/16 v0, 0xa

    .line 9
    .line 10
    new-array v1, v0, [[I

    .line 11
    .line 12
    iput-object v1, p0, Lb3/a0;->c:[[I

    .line 13
    .line 14
    new-array v0, v0, [Lb3/n;

    .line 15
    .line 16
    iput-object v0, p0, Lb3/a0;->d:[Lb3/n;

    .line 17
    .line 18
    return-void
.end method
