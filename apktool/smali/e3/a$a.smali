.class public final Le3/a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le3/a;->d(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic f:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 8

    iget-object v0, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-static {v0}, Le3/a;->a(Landroid/view/View;)I

    move-result v0

    if-gez v0, :cond_0

    iget-object v0, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v1

    .line 1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const v2, 0x7f0800d2

    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 2
    :cond_0
    iget-object v0, p0, Le3/a$a;->f:Landroid/view/View;

    .line 3
    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {v0, v1}, Landroid/view/View;->getWindowVisibleDisplayFrame(Landroid/graphics/Rect;)V

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v0

    .line 4
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-static {v1}, Le3/a;->b(Landroid/view/View;)I

    move-result v1

    if-gez v1, :cond_1

    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const v3, 0x7f0800d3

    invoke-virtual {v1, v3, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 6
    :cond_1
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-static {v1}, Le3/a;->b(Landroid/view/View;)I

    move-result v1

    sub-int/2addr v1, v0

    iget-object v2, p0, Le3/a$a;->f:Landroid/view/View;

    const v3, 0x7f0800d0

    .line 7
    invoke-virtual {v2, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v5, 0x1

    const/16 v6, 0x64

    if-nez v2, :cond_3

    .line 8
    invoke-static {v6}, Lv2/e;->C(I)I

    move-result v2

    if-le v1, v2, :cond_3

    iget-object v2, p0, Le3/a$a;->f:Landroid/view/View;

    const v7, 0x7f0800d1

    .line 9
    invoke-virtual {v2, v7}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v5}, Ls3/h;->a(Ljava/lang/Object;I)Ljava/lang/Object;

    check-cast v2, Lr3/b;

    if-eqz v2, :cond_2

    .line 10
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v2, v1}, Lr3/b;->m(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm3/g;

    :cond_2
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    .line 11
    invoke-virtual {v1, v3, v4}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 12
    :cond_3
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    .line 13
    invoke-virtual {v1, v3}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v4}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 14
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-static {v1}, Le3/a;->c(Landroid/view/View;)I

    move-result v1

    if-lez v1, :cond_5

    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-static {v1}, Le3/a;->c(Landroid/view/View;)I

    move-result v1

    sub-int v1, v0, v1

    invoke-static {v6}, Lv2/e;->C(I)I

    move-result v2

    if-le v1, v2, :cond_5

    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    const v2, 0x7f0800ce

    .line 15
    invoke-virtual {v1, v2}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v5}, Ls3/h;->a(Ljava/lang/Object;I)Ljava/lang/Object;

    check-cast v1, Lr3/b;

    if-eqz v1, :cond_4

    .line 16
    iget-object v2, p0, Le3/a$a;->f:Landroid/view/View;

    invoke-static {v2}, Le3/a;->a(Landroid/view/View;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Lr3/b;->m(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm3/g;

    :cond_4
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    .line 17
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v3, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 18
    :cond_5
    iget-object v1, p0, Le3/a$a;->f:Landroid/view/View;

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const v2, 0x7f0800d4

    invoke-virtual {v1, v2, v0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    return-void
.end method
