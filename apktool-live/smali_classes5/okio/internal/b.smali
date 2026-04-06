.class public final synthetic Lokio/internal/b;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:Lkotlin/jvm/internal/h0;

.field public final synthetic k:J

.field public final synthetic l:Lkotlin/jvm/internal/k0;

.field public final synthetic m:Lokio/BufferedSource;

.field public final synthetic n:Lkotlin/jvm/internal/k0;

.field public final synthetic o:Lkotlin/jvm/internal/k0;

.field public final synthetic p:Lkotlin/jvm/internal/l0;

.field public final synthetic q:Lkotlin/jvm/internal/l0;

.field public final synthetic r:Lkotlin/jvm/internal/l0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/h0;JLkotlin/jvm/internal/k0;Lokio/BufferedSource;Lkotlin/jvm/internal/k0;Lkotlin/jvm/internal/k0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lokio/internal/b;->j:Lkotlin/jvm/internal/h0;

    .line 5
    .line 6
    iput-wide p2, p0, Lokio/internal/b;->k:J

    .line 7
    .line 8
    iput-object p4, p0, Lokio/internal/b;->l:Lkotlin/jvm/internal/k0;

    .line 9
    .line 10
    iput-object p5, p0, Lokio/internal/b;->m:Lokio/BufferedSource;

    .line 11
    .line 12
    iput-object p6, p0, Lokio/internal/b;->n:Lkotlin/jvm/internal/k0;

    .line 13
    .line 14
    iput-object p7, p0, Lokio/internal/b;->o:Lkotlin/jvm/internal/k0;

    .line 15
    .line 16
    iput-object p8, p0, Lokio/internal/b;->p:Lkotlin/jvm/internal/l0;

    .line 17
    .line 18
    iput-object p9, p0, Lokio/internal/b;->q:Lkotlin/jvm/internal/l0;

    .line 19
    .line 20
    iput-object p10, p0, Lokio/internal/b;->r:Lkotlin/jvm/internal/l0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result v10

    .line 7
    check-cast p2, Ljava/lang/Long;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v11

    .line 13
    iget-object v0, p0, Lokio/internal/b;->j:Lkotlin/jvm/internal/h0;

    .line 14
    .line 15
    iget-wide v1, p0, Lokio/internal/b;->k:J

    .line 16
    .line 17
    iget-object v3, p0, Lokio/internal/b;->l:Lkotlin/jvm/internal/k0;

    .line 18
    .line 19
    iget-object v4, p0, Lokio/internal/b;->m:Lokio/BufferedSource;

    .line 20
    .line 21
    iget-object v5, p0, Lokio/internal/b;->n:Lkotlin/jvm/internal/k0;

    .line 22
    .line 23
    iget-object v6, p0, Lokio/internal/b;->o:Lkotlin/jvm/internal/k0;

    .line 24
    .line 25
    iget-object v7, p0, Lokio/internal/b;->p:Lkotlin/jvm/internal/l0;

    .line 26
    .line 27
    iget-object v8, p0, Lokio/internal/b;->q:Lkotlin/jvm/internal/l0;

    .line 28
    .line 29
    iget-object v9, p0, Lokio/internal/b;->r:Lkotlin/jvm/internal/l0;

    .line 30
    .line 31
    invoke-static/range {v0 .. v12}, Lokio/internal/ZipFilesKt;->d(Lkotlin/jvm/internal/h0;JLkotlin/jvm/internal/k0;Lokio/BufferedSource;Lkotlin/jvm/internal/k0;Lkotlin/jvm/internal/k0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;IJ)Ld9/r0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method
