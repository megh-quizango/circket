.class public interface abstract Landroidx/compose/ui/graphics/GraphicsContext;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# virtual methods
.method public abstract createGraphicsLayer()Landroidx/compose/ui/graphics/layer/GraphicsLayer;
.end method

.method public getShadowContext()Landroidx/compose/ui/graphics/shadow/ShadowContext;
    .locals 1

    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/GraphicsContext$shadowContext$1;

    .line 2
    .line 3
    invoke-direct {v0}, Landroidx/compose/ui/graphics/GraphicsContext$shadowContext$1;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract releaseGraphicsLayer(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V
.end method
