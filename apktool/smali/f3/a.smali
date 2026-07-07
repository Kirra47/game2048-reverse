.class public final Lf3/a;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public static final a()I
    .locals 3

    .line 1
    sget-object v0, Lf3/b$a;->b:Lf3/b$a;

    .line 2
    sget-object v0, Lf3/b$a;->a:Lf3/b;

    .line 3
    invoke-virtual {v0}, Lf3/b;->i()Lk3/c;

    move-result-object v1

    invoke-virtual {v0}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v2

    invoke-interface {v1, v2}, Lk3/c;->a(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-virtual {v0}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v0

    const-string v1, "$this$navigationBarHeight"

    .line 4
    invoke-static {v0, v1}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "navigation_bar_height"

    invoke-static {v0, v1}, Lv2/e;->w(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method public static final b()I
    .locals 2

    .line 1
    sget-object v0, Lf3/b$a;->b:Lf3/b$a;

    .line 2
    sget-object v0, Lf3/b$a;->a:Lf3/b;

    .line 3
    invoke-virtual {v0}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v0

    const-string v1, "$this$statusBarHeight"

    .line 4
    invoke-static {v0, v1}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "status_bar_height"

    invoke-static {v0, v1}, Lv2/e;->w(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method public static final c(Landroidx/fragment/app/m;Lg3/b;Lr3/b;)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    const-string v0, "$this$navigationBar"

    invoke-static {p0, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p1, v0}, Ls/d;->A(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    invoke-interface {p2, p1}, Lr3/b;->m(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object p2

    invoke-static {p2}, Lh3/c;->j(Landroidx/fragment/app/p;)V

    invoke-static {p0}, Lh3/c;->i(Landroidx/fragment/app/m;)V

    .line 2
    sget-object p2, Lf3/b$a;->b:Lf3/b$a;

    .line 3
    sget-object p2, Lf3/b$a;->a:Lf3/b;

    .line 4
    invoke-virtual {p2, p0}, Lf3/b;->l(Landroidx/lifecycle/g;)Lg3/b;

    move-result-object p2

    .line 5
    iget-boolean p2, p2, Lg3/b;->c:Z

    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v0

    .line 7
    iget-boolean v1, p1, Lg3/b;->c:Z

    .line 8
    invoke-static {v0, p2, v1}, Ls/d;->b0(Landroidx/fragment/app/p;ZZ)V

    .line 9
    new-instance p2, Lg3/b;

    invoke-direct {p2}, Lg3/b;-><init>()V

    .line 10
    iget-object v0, p2, Lg3/b;->b:Lg3/a;

    .line 11
    invoke-virtual {v0}, Lg3/a;->a()V

    .line 12
    iget-object v0, p2, Lg3/b;->d:Lg3/a;

    .line 13
    invoke-virtual {v0}, Lg3/a;->a()V

    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p2, Lg3/b;->a:Z

    const/4 v0, 0x0

    .line 15
    iput-boolean v0, p2, Lg3/b;->c:Z

    .line 16
    invoke-virtual {p2}, Lg3/b;->a()Lg3/b;

    .line 17
    iget-boolean v0, p1, Lg3/b;->c:Z

    .line 18
    iput-boolean v0, p2, Lg3/b;->c:Z

    .line 19
    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v0

    invoke-static {v0, p2}, Lh3/c;->m(Landroidx/fragment/app/p;Lg3/b;)V

    .line 20
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object p2

    invoke-virtual {p2}, Lf3/b;->i()Lk3/c;

    move-result-object p2

    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object v0

    invoke-interface {p2, v0}, Lk3/c;->a(Landroid/content/Context;)Z

    move-result p2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {p0}, Lh3/c;->a(Landroidx/fragment/app/m;)Landroid/view/ViewGroup;

    move-result-object p2

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object v0

    invoke-virtual {v0}, Lf3/b;->b()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lv2/e;->E(Landroid/content/Context;)Z

    move-result v0

    .line 21
    iget-boolean v1, p1, Lg3/b;->a:Z

    .line 22
    invoke-static {p2, v0, v1}, Lh3/c;->g(Landroid/view/ViewGroup;ZZ)V

    sget-object v1, Ll3/d$a;->a:Ll3/d;

    invoke-static {p2, v1, v0}, Lh3/c;->e(Landroid/view/ViewGroup;Ll3/f;Z)Ll3/c;

    move-result-object p2

    if-eqz p2, :cond_2

    invoke-virtual {p0}, Landroidx/fragment/app/m;->W()Landroid/content/Context;

    move-result-object v0

    .line 23
    iget-boolean v1, p1, Lg3/b;->a:Z

    .line 24
    check-cast p2, Ll3/e;

    invoke-virtual {p2, v0, v1}, Ll3/e;->a(Landroid/content/Context;Z)Landroid/view/View;

    move-result-object p2

    goto :goto_0

    :cond_2
    const/4 p2, 0x0

    :goto_0
    if-eqz p2, :cond_3

    const/16 v0, 0x1a

    invoke-static {p2, p1, v0}, Lh3/c;->k(Landroid/view/View;Lg3/b;I)V

    .line 25
    :cond_3
    :goto_1
    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object p2

    invoke-virtual {p2, p0}, Lf3/b;->p(Landroidx/lifecycle/g;)V

    invoke-static {}, Lh3/c;->f()Lf3/b;

    move-result-object p2

    invoke-virtual {p2, p0, p1}, Lf3/b;->o(Landroidx/lifecycle/g;Lg3/b;)V

    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object p1

    invoke-static {p1}, Lh3/c;->c(Landroidx/fragment/app/p;)V

    invoke-static {p0}, Lh3/c;->b(Landroidx/lifecycle/g;)V

    invoke-virtual {p0}, Landroidx/fragment/app/m;->V()Landroidx/fragment/app/p;

    move-result-object p0

    invoke-static {p0}, Lh3/c;->b(Landroidx/lifecycle/g;)V

    return-void
.end method
