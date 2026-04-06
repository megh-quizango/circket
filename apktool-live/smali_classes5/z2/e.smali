.class public final synthetic Lz2/e;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls2/m0;
.implements Landroidx/core/view/OnApplyWindowInsetsListener;


# instance fields
.field public final synthetic j:Lcom/google/android/material/search/SearchView;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/material/search/SearchView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz2/e;->j:Lcom/google/android/material/search/SearchView;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;Ls2/n0;)Landroidx/core/view/WindowInsetsCompat;
    .locals 4

    .line 1
    iget-object p1, p0, Lz2/e;->j:Lcom/google/android/material/search/SearchView;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/material/search/SearchView;->p:Lcom/google/android/material/appbar/MaterialToolbar;

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget v0, p3, Ls2/n0;->c:I

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    iget v0, p3, Ls2/n0;->a:I

    .line 20
    .line 21
    :goto_1
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget v1, p3, Ls2/n0;->a:I

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    iget v1, p3, Ls2/n0;->c:I

    .line 27
    .line 28
    :goto_2
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->systemBars()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    invoke-static {}, Landroidx/core/view/WindowInsetsCompat$Type;->displayCutout()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    or-int/2addr v2, v3

    .line 37
    invoke-virtual {p2, v2}, Landroidx/core/view/WindowInsetsCompat;->getInsets(I)Landroidx/core/graphics/Insets;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    iget v3, v2, Landroidx/core/graphics/Insets;->left:I

    .line 42
    .line 43
    add-int/2addr v0, v3

    .line 44
    iget v2, v2, Landroidx/core/graphics/Insets;->right:I

    .line 45
    .line 46
    add-int/2addr v1, v2

    .line 47
    iget v2, p3, Ls2/n0;->b:I

    .line 48
    .line 49
    iget p3, p3, Ls2/n0;->d:I

    .line 50
    .line 51
    invoke-virtual {p1, v0, v2, v1, p3}, Landroid/view/View;->setPadding(IIII)V

    .line 52
    .line 53
    .line 54
    return-object p2
.end method

.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat;
    .locals 0

    .line 1
    iget-object p1, p0, Lz2/e;->j:Lcom/google/android/material/search/SearchView;

    .line 2
    .line 3
    invoke-static {p1, p2}, Lcom/google/android/material/search/SearchView;->e(Lcom/google/android/material/search/SearchView;Landroidx/core/view/WindowInsetsCompat;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
