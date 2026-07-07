.class public Lr/j;
.super Lr/p;
.source ""


# direct methods
.method public constructor <init>(Lq/d;)V
    .locals 1

    invoke-direct {p0, p1}, Lr/p;-><init>(Lq/d;)V

    iget-object v0, p1, Lq/d;->d:Lr/l;

    invoke-virtual {v0}, Lr/l;->f()V

    iget-object v0, p1, Lq/d;->e:Lr/n;

    invoke-virtual {v0}, Lr/n;->f()V

    check-cast p1, Lq/f;

    .line 1
    iget p1, p1, Lq/f;->p0:I

    .line 2
    iput p1, p0, Lr/p;->f:I

    return-void
.end method


# virtual methods
.method public a(Lr/d;)V
    .locals 2

    iget-object p1, p0, Lr/p;->h:Lr/f;

    iget-boolean v0, p1, Lr/f;->c:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p1, Lr/f;->j:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object p1, p1, Lr/f;->l:Ljava/util/List;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lr/f;

    iget-object v0, p0, Lr/p;->b:Lq/d;

    check-cast v0, Lq/f;

    const/high16 v1, 0x3f000000    # 0.5f

    iget p1, p1, Lr/f;->g:I

    int-to-float p1, p1

    .line 1
    iget v0, v0, Lq/f;->l0:F

    mul-float p1, p1, v0

    add-float/2addr p1, v1

    float-to-int p1, p1

    .line 2
    iget-object v0, p0, Lr/p;->h:Lr/f;

    invoke-virtual {v0, p1}, Lr/f;->c(I)V

    return-void
.end method

.method public d()V
    .locals 6

    iget-object v0, p0, Lr/p;->b:Lq/d;

    move-object v1, v0

    check-cast v1, Lq/f;

    .line 1
    iget v2, v1, Lq/f;->m0:I

    .line 2
    iget v3, v1, Lq/f;->n0:I

    .line 3
    iget v1, v1, Lq/f;->p0:I

    const/4 v4, 0x1

    const/4 v5, -0x1

    if-ne v1, v4, :cond_2

    .line 4
    iget-object v1, p0, Lr/p;->h:Lr/f;

    if-eq v2, v5, :cond_0

    iget-object v1, v1, Lr/f;->l:Ljava/util/List;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    iget-object v1, p0, Lr/p;->h:Lr/f;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->h:Lr/f;

    iput v2, v0, Lr/f;->f:I

    goto :goto_0

    :cond_0
    if-eq v3, v5, :cond_1

    iget-object v1, v1, Lr/f;->l:Ljava/util/List;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    iget-object v1, p0, Lr/p;->h:Lr/f;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->h:Lr/f;

    neg-int v1, v3

    iput v1, v0, Lr/f;->f:I

    goto :goto_0

    :cond_1
    iput-boolean v4, v1, Lr/f;->b:Z

    iget-object v1, v1, Lr/f;->l:Ljava/util/List;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    iget-object v1, p0, Lr/p;->h:Lr/f;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_0
    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    invoke-virtual {p0, v0}, Lr/j;->m(Lr/f;)V

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->d:Lr/l;

    goto :goto_2

    :cond_2
    iget-object v1, p0, Lr/p;->h:Lr/f;

    if-eq v2, v5, :cond_3

    iget-object v1, v1, Lr/f;->l:Ljava/util/List;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    iget-object v1, p0, Lr/p;->h:Lr/f;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->h:Lr/f;

    iput v2, v0, Lr/f;->f:I

    goto :goto_1

    :cond_3
    if-eq v3, v5, :cond_4

    iget-object v1, v1, Lr/f;->l:Ljava/util/List;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    iget-object v1, p0, Lr/p;->h:Lr/f;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->h:Lr/f;

    neg-int v1, v3

    iput v1, v0, Lr/f;->f:I

    goto :goto_1

    :cond_4
    iput-boolean v4, v1, Lr/f;->b:Z

    iget-object v1, v1, Lr/f;->l:Ljava/util/List;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    iget-object v1, p0, Lr/p;->h:Lr/f;

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1
    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    invoke-virtual {p0, v0}, Lr/j;->m(Lr/f;)V

    iget-object v0, p0, Lr/p;->b:Lq/d;

    iget-object v0, v0, Lq/d;->e:Lr/n;

    :goto_2
    iget-object v0, v0, Lr/p;->i:Lr/f;

    invoke-virtual {p0, v0}, Lr/j;->m(Lr/f;)V

    return-void
.end method

.method public e()V
    .locals 3

    iget-object v0, p0, Lr/p;->b:Lq/d;

    move-object v1, v0

    check-cast v1, Lq/f;

    .line 1
    iget v1, v1, Lq/f;->p0:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    .line 2
    iget-object v1, p0, Lr/p;->h:Lr/f;

    iget v1, v1, Lr/f;->g:I

    .line 3
    iput v1, v0, Lq/d;->U:I

    goto :goto_0

    .line 4
    :cond_0
    iget-object v1, p0, Lr/p;->h:Lr/f;

    iget v1, v1, Lr/f;->g:I

    .line 5
    iput v1, v0, Lq/d;->V:I

    :goto_0
    return-void
.end method

.method public f()V
    .locals 1

    iget-object v0, p0, Lr/p;->h:Lr/f;

    invoke-virtual {v0}, Lr/f;->b()V

    return-void
.end method

.method public k()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final m(Lr/f;)V
    .locals 1

    iget-object v0, p0, Lr/p;->h:Lr/f;

    iget-object v0, v0, Lr/f;->k:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p1, Lr/f;->l:Ljava/util/List;

    iget-object v0, p0, Lr/p;->h:Lr/f;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method
