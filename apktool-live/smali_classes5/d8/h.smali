.class public abstract Ld8/h;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:I

.field public b:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Ld8/h;->a:I

    .line 6
    .line 7
    iput v0, p0, Ld8/h;->b:I

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public final b(FI)V
    .locals 4

    .line 1
    int-to-float p2, p2

    .line 2
    add-float/2addr p2, p1

    .line 3
    invoke-virtual {p0}, Ld8/h;->a()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x1

    .line 8
    sub-int/2addr p1, v0

    .line 9
    int-to-float p1, p1

    .line 10
    cmpg-float v1, p2, p1

    .line 11
    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const p2, 0x38d1b717    # 1.0E-4f

    .line 15
    .line 16
    .line 17
    sub-float p2, p1, p2

    .line 18
    .line 19
    :cond_0
    float-to-int v1, p2

    .line 20
    add-int/lit8 v2, v1, 0x1

    .line 21
    .line 22
    int-to-float v3, v2

    .line 23
    cmpl-float p1, v3, p1

    .line 24
    .line 25
    if-gtz p1, :cond_4

    .line 26
    .line 27
    if-gez v1, :cond_1

    .line 28
    .line 29
    goto :goto_2

    .line 30
    :cond_1
    int-to-float p1, v0

    .line 31
    rem-float/2addr p2, p1

    .line 32
    invoke-virtual {p0, p2, v1, v2}, Ld8/h;->c(FII)V

    .line 33
    .line 34
    .line 35
    iget p1, p0, Ld8/h;->a:I

    .line 36
    .line 37
    const/4 p2, -0x1

    .line 38
    if-eq p1, p2, :cond_3

    .line 39
    .line 40
    if-le v1, p1, :cond_2

    .line 41
    .line 42
    invoke-static {p1, v1}, Ly9/h;->h(II)Ly9/f;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-virtual {p1}, Ly9/d;->a()Ly9/e;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    :goto_0
    iget-boolean p2, p1, Ly9/e;->l:Z

    .line 51
    .line 52
    if-eqz p2, :cond_2

    .line 53
    .line 54
    invoke-virtual {p1}, Le9/w0;->nextInt()I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    invoke-virtual {p0, p2}, Ld8/h;->d(I)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    iget p1, p0, Ld8/h;->b:I

    .line 63
    .line 64
    if-ge v2, p1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p0, p1}, Ld8/h;->d(I)V

    .line 67
    .line 68
    .line 69
    new-instance p1, Ly9/f;

    .line 70
    .line 71
    add-int/lit8 p2, v1, 0x2

    .line 72
    .line 73
    iget v0, p0, Ld8/h;->b:I

    .line 74
    .line 75
    invoke-direct {p1, p2, v0}, Ly9/f;-><init>(II)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Ly9/d;->a()Ly9/e;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    :goto_1
    iget-boolean p2, p1, Ly9/e;->l:Z

    .line 83
    .line 84
    if-eqz p2, :cond_3

    .line 85
    .line 86
    invoke-virtual {p1}, Le9/w0;->nextInt()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    invoke-virtual {p0, p2}, Ld8/h;->d(I)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    iput v1, p0, Ld8/h;->a:I

    .line 95
    .line 96
    iput v2, p0, Ld8/h;->b:I

    .line 97
    .line 98
    :cond_4
    :goto_2
    return-void
.end method

.method public abstract c(FII)V
.end method

.method public abstract d(I)V
.end method
