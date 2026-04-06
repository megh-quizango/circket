.class public final Lea/w0$a;
.super Lea/w0$c;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lea/w0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final l:Lea/i;

.field public final synthetic m:Lea/w0;


# direct methods
.method public constructor <init>(Lea/w0;JLea/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lea/i;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lea/w0$a;->m:Lea/w0;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3}, Lea/w0$c;-><init>(J)V

    .line 4
    .line 5
    .line 6
    iput-object p4, p0, Lea/w0$a;->l:Lea/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lea/w0$a;->l:Lea/i;

    .line 2
    .line 3
    iget-object v1, p0, Lea/w0$a;->m:Lea/w0;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lea/i;->m(Lea/y;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lea/w0$c;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, Lea/w0$a;->l:Lea/i;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method
