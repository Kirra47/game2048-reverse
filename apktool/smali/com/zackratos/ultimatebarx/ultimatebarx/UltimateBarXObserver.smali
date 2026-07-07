.class public final Lcom/zackratos/ultimatebarx/ultimatebarx/UltimateBarXObserver;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroidx/lifecycle/f;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onDestroy(Landroidx/lifecycle/g;)V
    .locals 2
    .annotation runtime Landroidx/lifecycle/m;
        value = .enum Landroidx/lifecycle/d$b;->ON_DESTROY:Landroidx/lifecycle/d$b;
    .end annotation

    const-string v0, "owner"

    invoke-static {p1, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lf3/b$a;->b:Lf3/b$a;

    .line 2
    sget-object v0, Lf3/b$a;->a:Lf3/b;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Lf3/b;->k()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lf3/b;->f()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lf3/b;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lf3/b;->d()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lf3/b;->j()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lf3/b;->e()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final onResume(Landroidx/lifecycle/g;)V
    .locals 9
    .annotation runtime Landroidx/lifecycle/m;
        value = .enum Landroidx/lifecycle/d$b;->ON_RESUME:Landroidx/lifecycle/d$b;
    .end annotation

    const-string v0, "owner"

    invoke-static {p1, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Landroidx/fragment/app/m;

    if-eqz v0, :cond_4

    .line 1
    sget-object v0, Lf3/b$a;->b:Lf3/b$a;

    .line 2
    sget-object v0, Lf3/b$a;->a:Lf3/b;

    .line 3
    invoke-virtual {v0, p1}, Lf3/b;->m(Landroidx/lifecycle/g;)Z

    move-result v1

    invoke-virtual {v0, p1}, Lf3/b;->h(Landroidx/lifecycle/g;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    move-object v1, p1

    check-cast v1, Landroidx/fragment/app/m;

    const/4 v4, 0x1

    .line 4
    invoke-virtual {v0, v1}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v5

    .line 5
    invoke-virtual {v1}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v6

    invoke-static {v6}, Lh3/c;->j(Landroidx/fragment/app/p;)V

    invoke-static {v1}, Lh3/c;->i(Landroidx/fragment/app/m;)V

    invoke-virtual {v0, v1}, Lf3/b;->g(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v6

    .line 6
    iget-boolean v6, v6, Lg3/b;->c:Z

    .line 7
    invoke-virtual {v1}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v7

    .line 8
    iget-boolean v8, v5, Lg3/b;->c:Z

    .line 9
    invoke-static {v7, v8, v6}, Ls/d;->b0(Landroidx/fragment/app/p;ZZ)V

    .line 10
    new-instance v6, Lg3/b;

    invoke-direct {v6}, Lg3/b;-><init>()V

    .line 11
    iget-object v7, v6, Lg3/b;->b:Lg3/a;

    .line 12
    invoke-virtual {v7}, Lg3/a;->a()V

    .line 13
    iget-object v7, v6, Lg3/b;->d:Lg3/a;

    .line 14
    invoke-virtual {v7}, Lg3/a;->a()V

    .line 15
    iput-boolean v4, v6, Lg3/b;->a:Z

    const/4 v4, 0x0

    .line 16
    iput-boolean v4, v6, Lg3/b;->c:Z

    .line 17
    invoke-virtual {v6}, Lg3/b;->a()Lg3/b;

    .line 18
    iget-boolean v4, v5, Lg3/b;->c:Z

    .line 19
    iput-boolean v4, v6, Lg3/b;->c:Z

    .line 20
    invoke-virtual {v1}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v4

    invoke-static {v4, v6}, Lh3/c;->n(Landroidx/fragment/app/p;Lg3/b;)V

    .line 21
    invoke-static {v1}, Lh3/c;->a(Landroidx/fragment/app/m;)Landroid/view/ViewGroup;

    move-result-object v4

    .line 22
    iget-boolean v6, v5, Lg3/b;->a:Z

    .line 23
    invoke-static {v4, v6}, Lh3/c;->h(Landroid/view/ViewGroup;Z)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v6

    invoke-virtual {v6}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, Lv2/e;->E(Landroid/content/Context;)Z

    move-result v6

    sget-object v7, Ll3/d$a;->a:Ll3/d;

    invoke-static {v4, v7, v6}, Lh3/c;->e(Landroid/view/ViewGroup;Ll3/f;Z)Ll3/c;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v1}, Landroidx/fragment/app/m;->W()Landroid/content/Context;

    move-result-object v6

    .line 24
    iget-boolean v7, v5, Lg3/b;->a:Z

    .line 25
    check-cast v4, Ll3/e;

    invoke-virtual {v4, v6, v7}, Ll3/e;->b(Landroid/content/Context;Z)Landroid/view/View;

    move-result-object v4

    goto :goto_0

    :cond_0
    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_1

    const/16 v6, 0x17

    invoke-static {v4, v5, v6}, Lh3/c;->k(Landroid/view/View;Lg3/b;I)V

    .line 26
    :cond_1
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v4

    invoke-virtual {v4, v1}, Lf3/b;->r(Landroidx/lifecycle/g;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v4

    invoke-virtual {v4, v1, v5}, Lf3/b;->q(Landroidx/lifecycle/g;Lg3/b;)V

    .line 27
    invoke-virtual {v1}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v4

    .line 28
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v5

    invoke-virtual {v5, v4}, Lf3/b;->h(Landroidx/lifecycle/g;)Z

    move-result v5

    if-eqz v5, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v5

    invoke-virtual {v5, v4}, Lf3/b;->g(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v5

    invoke-static {v4, v5}, Lh3/c;->m(Landroidx/fragment/app/p;Lg3/b;)V

    .line 29
    :goto_1
    invoke-static {v1}, Lh3/c;->b(Landroidx/lifecycle/g;)V

    invoke-virtual {v1}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v1

    invoke-static {v1}, Lh3/c;->b(Landroidx/lifecycle/g;)V

    :cond_3
    if-eqz v2, :cond_4

    .line 30
    check-cast p1, Landroidx/fragment/app/m;

    .line 31
    invoke-virtual {v0, p1}, Lf3/b;->g(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object v0

    .line 32
    invoke-static {p1, v0, v3}, Lf3/a;->c(Landroidx/fragment/app/m;Lg3/b;Lr3/b;)V

    :cond_4
    return-void
.end method
