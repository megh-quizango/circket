.class public Lk2/g;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public a:F

.field public b:F

.field public c:F


# direct methods
.method public constructor <init>(FFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lk2/g;->a:F

    .line 3
    iput p2, p0, Lk2/g;->b:F

    .line 4
    iput p3, p0, Lk2/g;->c:F

    return-void
.end method

.method public constructor <init>(Lk2/g;)V
    .locals 2
    .param p1    # Lk2/g;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    .line 5
    iget v0, p1, Lk2/g;->a:F

    iget v1, p1, Lk2/g;->b:F

    iget p1, p1, Lk2/g;->c:F

    invoke-direct {p0, v0, v1, p1}, Lk2/g;-><init>(FFF)V

    return-void
.end method
