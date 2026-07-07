.class public Lt0/k$a$a;
.super Lt0/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt0/k$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ln/a;

.field public final synthetic b:Lt0/k$a;


# direct methods
.method public constructor <init>(Lt0/k$a;Ln/a;)V
    .locals 0

    iput-object p1, p0, Lt0/k$a$a;->b:Lt0/k$a;

    iput-object p2, p0, Lt0/k$a$a;->a:Ln/a;

    invoke-direct {p0}, Lt0/j;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Lt0/g;)V
    .locals 2

    iget-object v0, p0, Lt0/k$a$a;->a:Ln/a;

    iget-object v1, p0, Lt0/k$a$a;->b:Lt0/k$a;

    iget-object v1, v1, Lt0/k$a;->g:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Ln/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1, p0}, Lt0/g;->v(Lt0/g$d;)Lt0/g;

    return-void
.end method
