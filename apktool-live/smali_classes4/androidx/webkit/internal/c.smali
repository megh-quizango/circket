.class public final synthetic Landroidx/webkit/internal/c;
.super Ljava/lang/Object;
.source "r8-map-id-1cdea2d7cdaf432cd336c8aa041c3f2a307c99eeb401a626c83d7a1f50d8d04a"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic j:I

.field public final synthetic k:Landroidx/webkit/WebViewRenderProcessClient;

.field public final synthetic l:Landroid/webkit/WebView;

.field public final synthetic m:Landroidx/webkit/WebViewRenderProcess;


# direct methods
.method public synthetic constructor <init>(Landroidx/webkit/WebViewRenderProcessClient;Landroid/webkit/WebView;Landroidx/webkit/internal/WebViewRenderProcessImpl;I)V
    .locals 0

    .line 1
    iput p4, p0, Landroidx/webkit/internal/c;->j:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/webkit/internal/c;->k:Landroidx/webkit/WebViewRenderProcessClient;

    .line 4
    .line 5
    iput-object p2, p0, Landroidx/webkit/internal/c;->l:Landroid/webkit/WebView;

    .line 6
    .line 7
    iput-object p3, p0, Landroidx/webkit/internal/c;->m:Landroidx/webkit/WebViewRenderProcess;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Landroidx/webkit/internal/c;->j:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Landroidx/webkit/internal/c;->l:Landroid/webkit/WebView;

    .line 7
    .line 8
    iget-object v1, p0, Landroidx/webkit/internal/c;->m:Landroidx/webkit/WebViewRenderProcess;

    .line 9
    .line 10
    iget-object v2, p0, Landroidx/webkit/internal/c;->k:Landroidx/webkit/WebViewRenderProcessClient;

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, Landroidx/webkit/internal/WebViewRenderProcessClientAdapter;->a(Landroidx/webkit/WebViewRenderProcessClient;Landroid/webkit/WebView;Landroidx/webkit/WebViewRenderProcess;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    iget-object v0, p0, Landroidx/webkit/internal/c;->l:Landroid/webkit/WebView;

    .line 17
    .line 18
    iget-object v1, p0, Landroidx/webkit/internal/c;->m:Landroidx/webkit/WebViewRenderProcess;

    .line 19
    .line 20
    iget-object v2, p0, Landroidx/webkit/internal/c;->k:Landroidx/webkit/WebViewRenderProcessClient;

    .line 21
    .line 22
    invoke-static {v2, v0, v1}, Landroidx/webkit/internal/WebViewRenderProcessClientAdapter;->b(Landroidx/webkit/WebViewRenderProcessClient;Landroid/webkit/WebView;Landroidx/webkit/WebViewRenderProcess;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    nop

    .line 27
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
