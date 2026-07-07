.class public final Lf3/b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf3/b$a;
    }
.end annotation


# instance fields
.field public final a:Lm3/b;

.field public b:Landroid/content/Context;

.field public final c:Lm3/b;

.field public final d:Lm3/b;

.field public final e:Lm3/b;

.field public final f:Lm3/b;

.field public final g:Lm3/b;

.field public final h:Lm3/b;

.field public final i:Lm3/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lf3/b$g;->g:Lf3/b$g;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->a:Lm3/b;

    sget-object v0, Lf3/b$c;->g:Lf3/b$c;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->c:Lm3/b;

    sget-object v0, Lf3/b$i;->g:Lf3/b$i;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->d:Lm3/b;

    sget-object v0, Lf3/b$f;->g:Lf3/b$f;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->e:Lm3/b;

    sget-object v0, Lf3/b$b;->g:Lf3/b$b;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->f:Lm3/b;

    sget-object v0, Lf3/b$d;->g:Lf3/b$d;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->g:Lm3/b;

    sget-object v0, Lf3/b$h;->g:Lf3/b$h;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->h:Lm3/b;

    sget-object v0, Lf3/b$e;->g:Lf3/b$e;

    invoke-static {v0}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object v0

    iput-object v0, p0, Lf3/b;->i:Lm3/b;

    return-void
.end method

.method public constructor <init>(Lv2/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object p1, Lf3/b$g;->g:Lf3/b$g;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->a:Lm3/b;

    sget-object p1, Lf3/b$c;->g:Lf3/b$c;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->c:Lm3/b;

    sget-object p1, Lf3/b$i;->g:Lf3/b$i;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->d:Lm3/b;

    sget-object p1, Lf3/b$f;->g:Lf3/b$f;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->e:Lm3/b;

    sget-object p1, Lf3/b$b;->g:Lf3/b$b;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->f:Lm3/b;

    sget-object p1, Lf3/b$d;->g:Lf3/b$d;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->g:Lm3/b;

    sget-object p1, Lf3/b$h;->g:Lf3/b$h;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->h:Lm3/b;

    sget-object p1, Lf3/b$e;->g:Lf3/b$e;

    invoke-static {p1}, Ls/d;->Q(Lr3/a;)Lm3/b;

    move-result-object p1

    iput-object p1, p0, Lf3/b;->i:Lm3/b;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/b;->f:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final b()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lf3/b;->b:Landroid/content/Context;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "context"

    invoke-static {v0}, Ls/d;->f0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final c(Landroidx/lifecycle/g;)Z
    .locals 1

    invoke-virtual {p0}, Lf3/b;->d()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final d()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/b;->g:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final e()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg3/b;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/b;->i:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final f()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/b;->e:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final g(Landroidx/lifecycle/g;)Lg3/b;
    .locals 1

    invoke-virtual {p0}, Lf3/b;->e()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lg3/b;

    if-eqz p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    new-instance p1, Lg3/b;

    invoke-direct {p1}, Lg3/b;-><init>()V

    .line 2
    iget-object v0, p1, Lg3/b;->b:Lg3/a;

    .line 3
    invoke-virtual {v0}, Lg3/a;->a()V

    .line 4
    iget-object v0, p1, Lg3/b;->d:Lg3/a;

    .line 5
    invoke-virtual {v0}, Lg3/a;->a()V

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p1, Lg3/b;->a:Z

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p1, Lg3/b;->c:Z

    :goto_0
    return-object p1
.end method

.method public final h(Landroidx/lifecycle/g;)Z
    .locals 1

    invoke-virtual {p0}, Lf3/b;->f()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final i()Lk3/c;
    .locals 1

    iget-object v0, p0, Lf3/b;->a:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk3/c;

    return-object v0
.end method

.method public final j()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lg3/b;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/b;->h:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final k()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/b;->d:Lm3/b;

    invoke-interface {v0}, Lm3/b;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final l(Landroidx/lifecycle/g;)Lg3/b;
    .locals 1

    invoke-virtual {p0}, Lf3/b;->j()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lg3/b;

    if-eqz p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    new-instance p1, Lg3/b;

    invoke-direct {p1}, Lg3/b;-><init>()V

    .line 2
    iget-object v0, p1, Lg3/b;->b:Lg3/a;

    .line 3
    invoke-virtual {v0}, Lg3/a;->a()V

    .line 4
    iget-object v0, p1, Lg3/b;->d:Lg3/a;

    .line 5
    invoke-virtual {v0}, Lg3/a;->a()V

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p1, Lg3/b;->a:Z

    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p1, Lg3/b;->c:Z

    :goto_0
    return-object p1
.end method

.method public final m(Landroidx/lifecycle/g;)Z
    .locals 1

    invoke-virtual {p0}, Lf3/b;->k()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final n(Landroidx/lifecycle/g;)V
    .locals 2

    invoke-virtual {p0}, Lf3/b;->d()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final o(Landroidx/lifecycle/g;Lg3/b;)V
    .locals 1

    invoke-virtual {p0}, Lf3/b;->e()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final p(Landroidx/lifecycle/g;)V
    .locals 2

    invoke-virtual {p0}, Lf3/b;->f()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final q(Landroidx/lifecycle/g;Lg3/b;)V
    .locals 1

    invoke-virtual {p0}, Lf3/b;->j()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final r(Landroidx/lifecycle/g;)V
    .locals 2

    invoke-virtual {p0}, Lf3/b;->k()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
