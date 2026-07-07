.class public final Lh3/c;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lm3/b;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    sget-object v0, Lh3/c$b;->g:Lh3/c$b;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    sput-object v0, Lh3/c;->a:Lm3/b;

    return-void
.end method

.method public static final a(Landroidx/fragment/app/m;)Landroid/view/ViewGroup;
    .locals 5

    invoke-virtual {p0}, Landroidx/fragment/app/m;->X()Landroid/view/View;

    move-result-object v0

    instance-of v1, v0, Landroid/widget/FrameLayout;

    const-string v2, "com.zackratos.ultimatebarx.ultimatebarx_fragment_wrapper"

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Landroid/widget/FrameLayout;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getTag()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4, v2}, Ls/d;->q(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    check-cast v0, Landroid/view/ViewGroup;

    return-object v0

    :cond_0
    new-instance v1, Landroid/widget/FrameLayout;

    invoke-virtual {p0}, Landroidx/fragment/app/m;->W()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v1, v4}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v3}, Landroid/widget/FrameLayout;->setClipToPadding(Z)V

    invoke-virtual {v1, v2}, Landroid/widget/FrameLayout;->setTag(Ljava/lang/Object;)V

    const v2, 0x7f0800ad

    invoke-virtual {v1, v2, p0}, Landroid/widget/FrameLayout;->setTag(ILjava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    instance-of v3, v2, Landroid/view/ViewGroup;

    if-eqz v3, :cond_1

    check-cast v2, Landroid/view/ViewGroup;

    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/view/ViewGroup;->removeViewAt(I)V

    invoke-virtual {v2, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    :cond_1
    invoke-virtual {v1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lf3/b;->c:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/reflect/Field;

    .line 2
    invoke-virtual {v0, p0, v1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v1
.end method

.method public static final b(Landroidx/lifecycle/g;)V
    .locals 2

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-virtual {v0}, Lf3/b;->a()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-void

    .line 2
    :cond_1
    invoke-interface {p0}, Landroidx/lifecycle/g;->a()Landroidx/lifecycle/d;

    move-result-object v0

    new-instance v1, Lcom/zackratos/ultimatebarx/ultimatebarx/UltimateBarXObserver;

    invoke-direct {v1}, Lcom/zackratos/ultimatebarx/ultimatebarx/UltimateBarXObserver;-><init>()V

    invoke-virtual {v0, v1}, Landroidx/lifecycle/d;->a(Landroidx/lifecycle/f;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-virtual {v0}, Lf3/b;->a()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static final c(Landroidx/fragment/app/p;)V
    .locals 1

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->m(Landroidx/lifecycle/g;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v0

    invoke-static {p0, v0}, Lh3/c;->n(Landroidx/fragment/app/p;Lg3/b;)V

    return-void
.end method

.method public static final d(Landroid/view/View;)V
    .locals 3

    invoke-static {p0}, Lv2/e;->y(Landroid/view/View;)Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    instance-of v1, v0, Ld2/a;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ld2/a;

    invoke-virtual {v1}, Landroid/widget/FrameLayout;->getPaddingBottom()I

    move-result v1

    new-instance v2, Lh3/c$a;

    invoke-direct {v2, v0, v1}, Lh3/c$a;-><init>(Landroid/view/View;I)V

    invoke-virtual {v0, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final e(Landroid/view/ViewGroup;Ll3/f;Z)Ll3/c;
    .locals 1

    instance-of v0, p0, Landroid/widget/FrameLayout;

    if-eqz v0, :cond_0

    new-instance v0, Ll3/e;

    check-cast p0, Landroid/widget/FrameLayout;

    invoke-direct {v0, p0, p1, p2}, Ll3/e;-><init>(Landroid/widget/FrameLayout;Ll3/f;Z)V

    goto :goto_0

    :cond_0
    instance-of v0, p0, Landroid/widget/RelativeLayout;

    if-eqz v0, :cond_1

    new-instance v0, Ll3/e;

    check-cast p0, Landroid/widget/RelativeLayout;

    invoke-direct {v0, p0, p1, p2}, Ll3/e;-><init>(Landroid/widget/RelativeLayout;Ll3/f;Z)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public static final f()Lf3/b;
    .locals 1

    sget-object v0, Lh3/c;->a:Lm3/b;

    check-cast v0, Lm3/d;

    invoke-virtual {v0}, Lm3/d;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf3/b;

    return-object v0
.end method

.method public static final g(Landroid/view/ViewGroup;ZZ)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingLeft()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v1

    if-eqz p2, :cond_0

    invoke-static {}, Lf3/a;->a()I

    move-result v0

    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result p2

    invoke-virtual {p0, p1, v1, v0, p2}, Landroid/view/ViewGroup;->setPadding(IIII)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingLeft()I

    move-result p1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingTop()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingRight()I

    move-result v2

    if-eqz p2, :cond_2

    invoke-static {}, Lf3/a;->a()I

    move-result v0

    :cond_2
    invoke-virtual {p0, p1, v1, v2, v0}, Landroid/view/ViewGroup;->setPadding(IIII)V

    :goto_0
    return-void
.end method

.method public static final h(Landroid/view/ViewGroup;Z)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingLeft()I

    move-result v0

    if-eqz p1, :cond_0

    invoke-static {}, Lf3/a;->b()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingRight()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getPaddingBottom()I

    move-result v2

    invoke-virtual {p0, v0, p1, v1, v2}, Landroid/view/ViewGroup;->setPadding(IIII)V

    return-void
.end method

.method public static final i(Landroidx/fragment/app/m;)V
    .locals 2

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->c(Landroidx/lifecycle/g;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {p0}, Lh3/c;->a(Landroidx/fragment/app/m;)Landroid/view/ViewGroup;

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v1

    invoke-virtual {v0, v1}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v0

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v1

    invoke-virtual {v1, p0}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v1

    .line 1
    iget-boolean v0, v0, Lg3/b;->c:Z

    .line 2
    iput-boolean v0, v1, Lg3/b;->c:Z

    .line 3
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0, v1}, Lf3/b;->q(Landroidx/lifecycle/g;Lg3/b;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v1

    invoke-virtual {v0, v1}, Lf3/b;->g(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v0

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v1

    invoke-virtual {v1, p0}, Lf3/b;->g(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v1

    .line 4
    iget-boolean v0, v0, Lg3/b;->c:Z

    .line 5
    iput-boolean v0, v1, Lg3/b;->c:Z

    .line 6
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0, v1}, Lf3/b;->o(Landroidx/lifecycle/g;Lg3/b;)V

    .line 7
    iget-object v0, p0, Landroidx/fragment/app/m;->J:Landroid/view/View;

    if-eqz v0, :cond_1

    .line 8
    invoke-static {v0}, Lh3/c;->d(Landroid/view/View;)V

    .line 9
    :cond_1
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->n(Landroidx/lifecycle/g;)V

    return-void
.end method

.method public static final j(Landroidx/fragment/app/p;)V
    .locals 7

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->c(Landroidx/lifecycle/g;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/view/Window;->getStatusBarColor()I

    move-result v1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Landroid/view/Window;->getNavigationBarColor()I

    move-result v3

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    invoke-virtual {v0, p0}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v4

    .line 2
    iget-object v5, v4, Lg3/b;->b:Lg3/a;

    const/4 v6, -0x1

    .line 3
    iput v6, v5, Lg3/a;->b:I

    iput v6, v5, Lg3/a;->c:I

    iput v1, v5, Lg3/a;->a:I

    .line 4
    invoke-virtual {v0, p0, v4}, Lf3/b;->q(Landroidx/lifecycle/g;Lg3/b;)V

    invoke-virtual {v0, p0}, Lf3/b;->g(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v1

    .line 5
    iget-object v4, v1, Lg3/b;->b:Lg3/a;

    .line 6
    iput v6, v4, Lg3/a;->b:I

    iput v6, v4, Lg3/a;->c:I

    iput v3, v4, Lg3/a;->a:I

    const/high16 v4, -0x1000000

    if-le v3, v4, :cond_3

    const/4 v3, 0x1

    goto :goto_2

    :cond_3
    const/4 v3, 0x0

    .line 7
    :goto_2
    iput-boolean v3, v1, Lg3/b;->c:Z

    .line 8
    invoke-virtual {v0, p0, v1}, Lf3/b;->o(Landroidx/lifecycle/g;Lg3/b;)V

    .line 9
    invoke-static {p0}, Ls/d;->K(Landroidx/fragment/app/p;)Landroid/view/ViewGroup;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    :cond_4
    invoke-static {p0}, Ls/d;->M(Landroidx/fragment/app/p;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0, v2}, Landroid/view/View;->setFitsSystemWindows(Z)V

    .line 10
    :cond_5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v1, "window"

    const/16 v3, 0x1d

    if-lt v0, v3, :cond_6

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v1}, Ls/d;->v(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarContrastEnforced(Z)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v1}, Ls/d;->v(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarContrastEnforced(Z)V

    :cond_6
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v1}, Ls/d;->v(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-static {v0, v1}, Ls/d;->v(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 11
    invoke-static {p0}, Ls/d;->M(Landroidx/fragment/app/p;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-static {v0}, Lh3/c;->d(Landroid/view/View;)V

    .line 12
    :cond_7
    invoke-static {p0}, Ls/d;->M(Landroidx/fragment/app/p;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v1, Lh3/a;

    invoke-direct {v1, v0, p0}, Lh3/a;-><init>(Landroid/view/View;Landroidx/fragment/app/p;)V

    .line 13
    invoke-static {v0}, Le3/a;->d(Landroid/view/View;)V

    const v2, 0x7f0800d1

    .line 14
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 15
    new-instance v1, Lh3/b;

    invoke-direct {v1, v0, p0}, Lh3/b;-><init>(Landroid/view/View;Landroidx/fragment/app/p;)V

    .line 16
    invoke-static {v0}, Le3/a;->d(Landroid/view/View;)V

    const v2, 0x7f0800ce

    .line 17
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 18
    :cond_8
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->n(Landroidx/lifecycle/g;)V

    return-void
.end method

.method public static final k(Landroid/view/View;Lg3/b;I)V
    .locals 1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-ge v0, p2, :cond_0

    .line 1
    iget-boolean p2, p1, Lg3/b;->c:Z

    if-eqz p2, :cond_0

    .line 2
    iget-object p2, p1, Lg3/b;->d:Lg3/a;

    .line 3
    invoke-static {p0, p2}, Lh3/c;->l(Landroid/view/View;Lg3/a;)Z

    move-result p2

    if-eqz p2, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object p1, p1, Lg3/b;->b:Lg3/a;

    .line 5
    invoke-static {p0, p1}, Lh3/c;->l(Landroid/view/View;Lg3/a;)Z

    return-void
.end method

.method public static final l(Landroid/view/View;Lg3/a;)Z
    .locals 3

    .line 1
    iget v0, p1, Lg3/a;->c:I

    const/4 v1, 0x1

    if-lez v0, :cond_0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackgroundResource(I)V

    return v1

    .line 3
    :cond_0
    iget v0, p1, Lg3/a;->b:I

    if-lez v0, :cond_1

    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v2, "context"

    invoke-static {v0, v2}, Ls/d;->v(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    iget p1, p1, Lg3/a;->b:I

    .line 6
    invoke-static {v0, p1}, Lx/a;->b(Landroid/content/Context;I)I

    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    return v1

    .line 8
    :cond_1
    iget p1, p1, Lg3/a;->a:I

    const v0, -0x1000001

    if-le p1, v0, :cond_2

    .line 9
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    return v1

    :cond_2
    const/4 p1, 0x0

    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    return p1
.end method

.method public static final m(Landroidx/fragment/app/p;Lg3/b;)V
    .locals 3

    .line 1
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0}, Lf3/b;->i()Lk3/c;

    move-result-object v0

    invoke-interface {v0, p0}, Lk3/c;->a(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lv2/e;->E(Landroid/content/Context;)Z

    move-result v0

    invoke-static {p0}, Ls/d;->K(Landroidx/fragment/app/p;)Landroid/view/ViewGroup;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 2
    iget-boolean v2, p1, Lg3/b;->a:Z

    .line 3
    invoke-static {v1, v0, v2}, Lh3/c;->g(Landroid/view/ViewGroup;ZZ)V

    :cond_1
    invoke-static {p0}, Ls/d;->K(Landroidx/fragment/app/p;)Landroid/view/ViewGroup;

    move-result-object v1

    if-eqz v1, :cond_2

    sget-object v2, Ll3/a$a;->a:Ll3/a;

    invoke-static {v1, v2, v0}, Lh3/c;->e(Landroid/view/ViewGroup;Ll3/f;Z)Ll3/c;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 4
    iget-boolean v1, p1, Lg3/b;->a:Z

    .line 5
    check-cast v0, Ll3/e;

    invoke-virtual {v0, p0, v1}, Ll3/e;->a(Landroid/content/Context;Z)Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_3

    const/16 v1, 0x1a

    invoke-static {v0, p1, v1}, Lh3/c;->k(Landroid/view/View;Lg3/b;I)V

    .line 6
    :cond_3
    :goto_1
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->p(Landroidx/lifecycle/g;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lf3/b;->o(Landroidx/lifecycle/g;Lg3/b;)V

    return-void
.end method

.method public static final n(Landroidx/fragment/app/p;Lg3/b;)V
    .locals 3

    .line 1
    invoke-static {p0}, Ls/d;->K(Landroidx/fragment/app/p;)Landroid/view/ViewGroup;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-boolean v1, p1, Lg3/b;->a:Z

    .line 3
    invoke-static {v0, v1}, Lh3/c;->h(Landroid/view/ViewGroup;Z)V

    :cond_0
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lv2/e;->E(Landroid/content/Context;)Z

    move-result v0

    invoke-static {p0}, Ls/d;->K(Landroidx/fragment/app/p;)Landroid/view/ViewGroup;

    move-result-object v1

    if-eqz v1, :cond_1

    sget-object v2, Ll3/a$a;->a:Ll3/a;

    invoke-static {v1, v2, v0}, Lh3/c;->e(Landroid/view/ViewGroup;Ll3/f;Z)Ll3/c;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    iget-boolean v1, p1, Lg3/b;->a:Z

    .line 5
    check-cast v0, Ll3/e;

    invoke-virtual {v0, p0, v1}, Ll3/e;->b(Landroid/content/Context;Z)Landroid/view/View;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    const/16 v1, 0x17

    invoke-static {v0, p1, v1}, Lh3/c;->k(Landroid/view/View;Lg3/b;I)V

    .line 6
    :cond_2
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0}, Lf3/b;->r(Landroidx/lifecycle/g;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lf3/b;->q(Landroidx/lifecycle/g;Lg3/b;)V

    return-void
.end method
