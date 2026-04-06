.class public final synthetic Lokio/internal/a;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ls9/e;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Lokio/BufferedSource;

.field public final synthetic l:Lkotlin/jvm/internal/l0;

.field public final synthetic m:Lkotlin/jvm/internal/l0;

.field public final synthetic n:Lkotlin/jvm/internal/l0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/l0;Lokio/BufferedSource;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lokio/internal/a;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokio/internal/a;->l:Lkotlin/jvm/internal/l0;

    iput-object p2, p0, Lokio/internal/a;->k:Lokio/BufferedSource;

    iput-object p3, p0, Lokio/internal/a;->m:Lkotlin/jvm/internal/l0;

    iput-object p4, p0, Lokio/internal/a;->n:Lkotlin/jvm/internal/l0;

    return-void
.end method

.method public synthetic constructor <init>(Lokio/BufferedSource;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lokio/internal/a;->j:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokio/internal/a;->k:Lokio/BufferedSource;

    iput-object p2, p0, Lokio/internal/a;->l:Lkotlin/jvm/internal/l0;

    iput-object p3, p0, Lokio/internal/a;->m:Lkotlin/jvm/internal/l0;

    iput-object p4, p0, Lokio/internal/a;->n:Lkotlin/jvm/internal/l0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lokio/internal/a;->j:I

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v4

    .line 9
    check-cast p2, Ljava/lang/Long;

    .line 10
    .line 11
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 12
    .line 13
    .line 14
    move-result-wide v5

    .line 15
    packed-switch v0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lokio/internal/a;->l:Lkotlin/jvm/internal/l0;

    .line 19
    .line 20
    iget-object v1, p0, Lokio/internal/a;->k:Lokio/BufferedSource;

    .line 21
    .line 22
    iget-object v2, p0, Lokio/internal/a;->m:Lkotlin/jvm/internal/l0;

    .line 23
    .line 24
    iget-object v3, p0, Lokio/internal/a;->n:Lkotlin/jvm/internal/l0;

    .line 25
    .line 26
    invoke-static/range {v0 .. v6}, Lokio/internal/ZipFilesKt;->a(Lkotlin/jvm/internal/l0;Lokio/BufferedSource;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;IJ)Ld9/r0;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    return-object p1

    .line 31
    :pswitch_0
    iget-object v0, p0, Lokio/internal/a;->l:Lkotlin/jvm/internal/l0;

    .line 32
    .line 33
    iget-object v1, p0, Lokio/internal/a;->k:Lokio/BufferedSource;

    .line 34
    .line 35
    iget-object v2, p0, Lokio/internal/a;->m:Lkotlin/jvm/internal/l0;

    .line 36
    .line 37
    iget-object v3, p0, Lokio/internal/a;->n:Lkotlin/jvm/internal/l0;

    .line 38
    .line 39
    invoke-static/range {v0 .. v6}, Lokio/internal/ZipFilesKt;->c(Lkotlin/jvm/internal/l0;Lokio/BufferedSource;Lkotlin/jvm/internal/l0;Lkotlin/jvm/internal/l0;IJ)Ld9/r0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
