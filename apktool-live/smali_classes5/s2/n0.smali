.class public Ls2/n0;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:I

.field public final b:I

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Ls2/n0;->a:I

    .line 3
    iput p2, p0, Ls2/n0;->b:I

    .line 4
    iput p3, p0, Ls2/n0;->c:I

    .line 5
    iput p4, p0, Ls2/n0;->d:I

    return-void
.end method

.method public constructor <init>(Ls2/n0;)V
    .locals 1
    .param p1    # Ls2/n0;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iget v0, p1, Ls2/n0;->a:I

    iput v0, p0, Ls2/n0;->a:I

    .line 8
    iget v0, p1, Ls2/n0;->b:I

    iput v0, p0, Ls2/n0;->b:I

    .line 9
    iget v0, p1, Ls2/n0;->c:I

    iput v0, p0, Ls2/n0;->c:I

    .line 10
    iget p1, p1, Ls2/n0;->d:I

    iput p1, p0, Ls2/n0;->d:I

    return-void
.end method
