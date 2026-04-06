.class public final Lx2/f;
.super Lx2/h;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Landroid/text/TextPaint;

.field public final synthetic c:Lx2/h;

.field public final synthetic d:Lx2/g;


# direct methods
.method public constructor <init>(Lx2/g;Landroid/content/Context;Landroid/text/TextPaint;Lx2/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lx2/f;->d:Lx2/g;

    .line 2
    .line 3
    iput-object p2, p0, Lx2/f;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lx2/f;->b:Landroid/text/TextPaint;

    .line 6
    .line 7
    iput-object p4, p0, Lx2/f;->c:Lx2/h;

    .line 8
    .line 9
    invoke-direct {p0}, Lx2/h;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lx2/f;->c:Lx2/h;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lx2/h;->a(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final b(Landroid/graphics/Typeface;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lx2/f;->a:Landroid/content/Context;

    .line 2
    .line 3
    iget-object v1, p0, Lx2/f;->b:Landroid/text/TextPaint;

    .line 4
    .line 5
    iget-object v2, p0, Lx2/f;->d:Lx2/g;

    .line 6
    .line 7
    invoke-virtual {v2, v0, v1, p1}, Lx2/g;->f(Landroid/content/Context;Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lx2/f;->c:Lx2/h;

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2}, Lx2/h;->b(Landroid/graphics/Typeface;Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
