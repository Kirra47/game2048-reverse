.class public final Ll3/e;
.super Ll3/b;
.source ""


# instance fields
.field public final synthetic c:I

.field public final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/widget/FrameLayout;Ll3/f;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Ll3/e;->c:I

    const-string v0, "frameLayout"

    .line 1
    invoke-static {p1, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2, p3}, Ll3/b;-><init>(Ll3/f;Z)V

    iput-object p1, p0, Ll3/e;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/widget/RelativeLayout;Ll3/f;Z)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Ll3/e;->c:I

    const-string v0, "relativeLayout"

    .line 2
    invoke-static {p1, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    invoke-static {p2, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2, p3}, Ll3/b;-><init>(Ll3/f;Z)V

    iput-object p1, p0, Ll3/e;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(Landroid/content/Context;Z)Landroid/view/View;
    .locals 5

    iget v0, p0, Ll3/e;->c:I

    const/4 v1, -0x1

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    goto :goto_2

    .line 1
    :pswitch_0
    iget-object v0, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast v0, Landroid/widget/FrameLayout;

    .line 2
    iget-object v3, p0, Ll3/b;->a:Ll3/f;

    .line 3
    invoke-interface {v3}, Ll3/f;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/widget/FrameLayout;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    move-result-object v0

    .line 4
    iget-boolean v3, p0, Ll3/b;->b:Z

    if-eqz v3, :cond_0

    .line 5
    invoke-static {}, Lf3/a;->a()I

    move-result v3

    const/4 v4, 0x5

    move v1, v3

    const/4 v3, -0x1

    goto :goto_0

    :cond_0
    invoke-static {}, Lf3/a;->a()I

    move-result v3

    const/16 v4, 0x50

    :goto_0
    if-nez v0, :cond_1

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-direct {p1, v1, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    iput v4, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 6
    iget-object p1, p0, Ll3/b;->a:Ll3/f;

    .line 7
    invoke-interface {p1}, Ll3/f;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    if-eqz p1, :cond_5

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 8
    iget-boolean v1, p0, Ll3/b;->b:Z

    if-eqz v1, :cond_3

    if-eqz p2, :cond_2

    .line 9
    invoke-static {}, Lf3/a;->a()I

    move-result p2

    neg-int v2, p2

    :cond_2
    iput v2, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    goto :goto_1

    :cond_3
    if-eqz p2, :cond_4

    invoke-static {}, Lf3/a;->a()I

    move-result p2

    neg-int v2, p2

    :cond_4
    iput v2, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    :goto_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0

    :cond_5
    new-instance p1, Lm3/e;

    const-string p2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"

    invoke-direct {p1, p2}, Lm3/e;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :goto_2
    iget-object v0, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast v0, Landroid/widget/RelativeLayout;

    .line 11
    iget-object v3, p0, Ll3/b;->a:Ll3/f;

    .line 12
    invoke-interface {v3}, Ll3/f;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    move-result-object v0

    .line 13
    iget-boolean v3, p0, Ll3/b;->b:Z

    if-eqz v3, :cond_6

    .line 14
    invoke-static {}, Lf3/a;->a()I

    move-result v3

    const/16 v4, 0xb

    move v1, v3

    const/4 v3, -0x1

    goto :goto_3

    :cond_6
    invoke-static {}, Lf3/a;->a()I

    move-result v3

    const/16 v4, 0xc

    :goto_3
    if-nez v0, :cond_7

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {p1, v1, v3}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    invoke-virtual {p1, v4}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 15
    iget-object p1, p0, Ll3/b;->a:Ll3/f;

    .line 16
    invoke-interface {p1}, Ll3/f;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;)V

    :cond_7
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    if-eqz p1, :cond_b

    check-cast p1, Landroid/widget/RelativeLayout$LayoutParams;

    .line 17
    iget-boolean v1, p0, Ll3/b;->b:Z

    if-eqz v1, :cond_9

    if-eqz p2, :cond_8

    .line 18
    invoke-static {}, Lf3/a;->a()I

    move-result p2

    neg-int v2, p2

    :cond_8
    iput v2, p1, Landroid/widget/RelativeLayout$LayoutParams;->rightMargin:I

    goto :goto_4

    :cond_9
    if-eqz p2, :cond_a

    invoke-static {}, Lf3/a;->a()I

    move-result p2

    neg-int v2, p2

    :cond_a
    iput v2, p1, Landroid/widget/RelativeLayout$LayoutParams;->bottomMargin:I

    :goto_4
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0

    :cond_b
    new-instance p1, Lm3/e;

    const-string p2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams"

    invoke-direct {p1, p2}, Lm3/e;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public b(Landroid/content/Context;Z)Landroid/view/View;
    .locals 4

    iget v0, p0, Ll3/e;->c:I

    const/4 v1, 0x0

    const/4 v2, -0x1

    packed-switch v0, :pswitch_data_0

    goto :goto_0

    .line 1
    :pswitch_0
    iget-object v0, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast v0, Landroid/widget/FrameLayout;

    .line 2
    iget-object v3, p0, Ll3/b;->a:Ll3/f;

    .line 3
    invoke-interface {v3}, Ll3/f;->b()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/widget/FrameLayout;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    invoke-static {}, Lf3/a;->b()I

    move-result v3

    invoke-direct {p1, v2, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v2, 0x30

    iput v2, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 4
    iget-object p1, p0, Ll3/b;->a:Ll3/f;

    .line 5
    invoke-interface {p1}, Ll3/f;->b()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/FrameLayout;

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    if-eqz p1, :cond_2

    check-cast p1, Landroid/widget/FrameLayout$LayoutParams;

    if-eqz p2, :cond_1

    invoke-static {}, Lf3/a;->b()I

    move-result p2

    neg-int v1, p2

    :cond_1
    iput v1, p1, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0

    :cond_2
    new-instance p1, Lm3/e;

    const-string p2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams"

    invoke-direct {p1, p2}, Lm3/e;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :goto_0
    iget-object v0, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast v0, Landroid/widget/RelativeLayout;

    .line 7
    iget-object v3, p0, Ll3/b;->a:Ll3/f;

    .line 8
    invoke-interface {v3}, Ll3/f;->b()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout;->findViewWithTag(Ljava/lang/Object;)Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_3

    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-static {}, Lf3/a;->b()I

    move-result v3

    invoke-direct {p1, v2, v3}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    const/16 v2, 0xa

    invoke-virtual {p1, v2}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 9
    iget-object p1, p0, Ll3/b;->a:Ll3/f;

    .line 10
    invoke-interface {p1}, Ll3/f;->b()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    iget-object p1, p0, Ll3/e;->d:Ljava/lang/Object;

    check-cast p1, Landroid/widget/RelativeLayout;

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;)V

    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p1

    if-eqz p1, :cond_5

    check-cast p1, Landroid/widget/RelativeLayout$LayoutParams;

    if-eqz p2, :cond_4

    invoke-static {}, Lf3/a;->b()I

    move-result p2

    neg-int v1, p2

    :cond_4
    iput v1, p1, Landroid/widget/RelativeLayout$LayoutParams;->topMargin:I

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    return-object v0

    :cond_5
    new-instance p1, Lm3/e;

    const-string p2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams"

    invoke-direct {p1, p2}, Lm3/e;-><init>(Ljava/lang/String;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
