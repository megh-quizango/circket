.class final Landroidx/compose/ui/layout/InnermostAnimationProperties;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Landroidx/compose/ui/layout/WindowInsetsAnimation;


# instance fields
.field private final rulers:[Landroidx/compose/ui/layout/WindowInsetsRulers;

.field private final scope:Landroidx/compose/ui/layout/Placeable$PlacementScope;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/layout/Placeable$PlacementScope;[Landroidx/compose/ui/layout/WindowInsetsRulers;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->scope:Landroidx/compose/ui/layout/Placeable$PlacementScope;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->rulers:[Landroidx/compose/ui/layout/WindowInsetsRulers;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getAlpha()F
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    return v0
.end method

.method public getDurationMillis()J
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFraction()F
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public final getRulers()[Landroidx/compose/ui/layout/WindowInsetsRulers;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->rulers:[Landroidx/compose/ui/layout/WindowInsetsRulers;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getScope()Landroidx/compose/ui/layout/Placeable$PlacementScope;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->scope:Landroidx/compose/ui/layout/Placeable$PlacementScope;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSource()Landroidx/compose/ui/layout/RectRulers;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/compose/ui/layout/WindowInsetsRulersKt;->getNeverProvidedRectRulers()Landroidx/compose/ui/layout/RectRulers;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getTarget()Landroidx/compose/ui/layout/RectRulers;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/compose/ui/layout/WindowInsetsRulersKt;->getNeverProvidedRectRulers()Landroidx/compose/ui/layout/RectRulers;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public isAnimating()Z
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->rulers:[Landroidx/compose/ui/layout/WindowInsetsRulers;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    iget-object v5, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->scope:Landroidx/compose/ui/layout/Placeable$PlacementScope;

    .line 11
    .line 12
    invoke-interface {v4, v5}, Landroidx/compose/ui/layout/WindowInsetsRulers;->getAnimation(Landroidx/compose/ui/layout/Placeable$PlacementScope;)Landroidx/compose/ui/layout/WindowInsetsAnimation;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-interface {v4}, Landroidx/compose/ui/layout/WindowInsetsAnimation;->isAnimating()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return v2
.end method

.method public isVisible()Z
    .locals 6

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->rulers:[Landroidx/compose/ui/layout/WindowInsetsRulers;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_1

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    iget-object v5, p0, Landroidx/compose/ui/layout/InnermostAnimationProperties;->scope:Landroidx/compose/ui/layout/Placeable$PlacementScope;

    .line 11
    .line 12
    invoke-interface {v4, v5}, Landroidx/compose/ui/layout/WindowInsetsRulers;->getAnimation(Landroidx/compose/ui/layout/Placeable$PlacementScope;)Landroidx/compose/ui/layout/WindowInsetsAnimation;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-interface {v4}, Landroidx/compose/ui/layout/WindowInsetsAnimation;->isVisible()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x1

    .line 23
    return v0

    .line 24
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return v2
.end method
