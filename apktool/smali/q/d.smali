.class public Lq/d;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public A:Z

.field public B:I

.field public C:I

.field public D:Lq/c;

.field public E:Lq/c;

.field public F:Lq/c;

.field public G:Lq/c;

.field public H:Lq/c;

.field public I:Lq/c;

.field public J:Lq/c;

.field public K:Lq/c;

.field public L:[Lq/c;

.field public M:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lq/c;",
            ">;"
        }
    .end annotation
.end field

.field public N:[Z

.field public O:[I

.field public P:Lq/d;

.field public Q:I

.field public R:I

.field public S:F

.field public T:I

.field public U:I

.field public V:I

.field public W:I

.field public X:I

.field public Y:I

.field public Z:F

.field public a:Z

.field public a0:F

.field public b:Lr/c;

.field public b0:Ljava/lang/Object;

.field public c:Lr/c;

.field public c0:I

.field public d:Lr/l;

.field public d0:Ljava/lang/String;

.field public e:Lr/n;

.field public e0:I

.field public f:[Z

.field public f0:I

.field public g:Z

.field public g0:[F

.field public h:Z

.field public h0:[Lq/d;

.field public i:Z

.field public i0:[Lq/d;

.field public j:I

.field public j0:I

.field public k:I

.field public k0:I

.field public l:I

.field public m:I

.field public n:[I

.field public o:I

.field public p:I

.field public q:F

.field public r:I

.field public s:I

.field public t:F

.field public u:I

.field public v:F

.field public w:[I

.field public x:F

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>()V
    .locals 13

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lq/d;->a:Z

    const/4 v1, 0x0

    iput-object v1, p0, Lq/d;->d:Lr/l;

    iput-object v1, p0, Lq/d;->e:Lr/n;

    const/4 v2, 0x2

    new-array v3, v2, [Z

    fill-array-data v3, :array_0

    iput-object v3, p0, Lq/d;->f:[Z

    const/4 v3, 0x1

    iput-boolean v3, p0, Lq/d;->g:Z

    iput-boolean v0, p0, Lq/d;->h:Z

    iput-boolean v0, p0, Lq/d;->i:Z

    const/4 v4, -0x1

    iput v4, p0, Lq/d;->j:I

    iput v4, p0, Lq/d;->k:I

    iput v0, p0, Lq/d;->l:I

    iput v0, p0, Lq/d;->m:I

    new-array v5, v2, [I

    iput-object v5, p0, Lq/d;->n:[I

    iput v0, p0, Lq/d;->o:I

    iput v0, p0, Lq/d;->p:I

    const/high16 v5, 0x3f800000    # 1.0f

    iput v5, p0, Lq/d;->q:F

    iput v0, p0, Lq/d;->r:I

    iput v0, p0, Lq/d;->s:I

    iput v5, p0, Lq/d;->t:F

    iput v4, p0, Lq/d;->u:I

    iput v5, p0, Lq/d;->v:F

    new-array v5, v2, [I

    fill-array-data v5, :array_1

    iput-object v5, p0, Lq/d;->w:[I

    const/4 v5, 0x0

    iput v5, p0, Lq/d;->x:F

    iput-boolean v0, p0, Lq/d;->y:Z

    iput-boolean v0, p0, Lq/d;->A:Z

    iput v0, p0, Lq/d;->B:I

    iput v0, p0, Lq/d;->C:I

    new-instance v6, Lq/c;

    sget-object v7, Lq/c$a;->f:Lq/c$a;

    invoke-direct {v6, p0, v7}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v6, p0, Lq/d;->D:Lq/c;

    new-instance v7, Lq/c;

    sget-object v8, Lq/c$a;->g:Lq/c$a;

    invoke-direct {v7, p0, v8}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v7, p0, Lq/d;->E:Lq/c;

    new-instance v8, Lq/c;

    sget-object v9, Lq/c$a;->h:Lq/c$a;

    invoke-direct {v8, p0, v9}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v8, p0, Lq/d;->F:Lq/c;

    new-instance v9, Lq/c;

    sget-object v10, Lq/c$a;->i:Lq/c$a;

    invoke-direct {v9, p0, v10}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v9, p0, Lq/d;->G:Lq/c;

    new-instance v10, Lq/c;

    sget-object v11, Lq/c$a;->j:Lq/c$a;

    invoke-direct {v10, p0, v11}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v10, p0, Lq/d;->H:Lq/c;

    new-instance v11, Lq/c;

    sget-object v12, Lq/c$a;->l:Lq/c$a;

    invoke-direct {v11, p0, v12}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v11, p0, Lq/d;->I:Lq/c;

    new-instance v11, Lq/c;

    sget-object v12, Lq/c$a;->m:Lq/c$a;

    invoke-direct {v11, p0, v12}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v11, p0, Lq/d;->J:Lq/c;

    new-instance v11, Lq/c;

    sget-object v12, Lq/c$a;->k:Lq/c$a;

    invoke-direct {v11, p0, v12}, Lq/c;-><init>(Lq/d;Lq/c$a;)V

    iput-object v11, p0, Lq/d;->K:Lq/c;

    const/4 v12, 0x6

    new-array v12, v12, [Lq/c;

    aput-object v6, v12, v0

    aput-object v8, v12, v3

    aput-object v7, v12, v2

    const/4 v6, 0x3

    aput-object v9, v12, v6

    const/4 v6, 0x4

    aput-object v10, v12, v6

    const/4 v6, 0x5

    aput-object v11, v12, v6

    iput-object v12, p0, Lq/d;->L:[Lq/c;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, p0, Lq/d;->M:Ljava/util/ArrayList;

    new-array v7, v2, [Z

    iput-object v7, p0, Lq/d;->N:[Z

    new-array v7, v2, [I

    fill-array-data v7, :array_2

    iput-object v7, p0, Lq/d;->O:[I

    iput-object v1, p0, Lq/d;->P:Lq/d;

    iput v0, p0, Lq/d;->Q:I

    iput v0, p0, Lq/d;->R:I

    iput v5, p0, Lq/d;->S:F

    iput v4, p0, Lq/d;->T:I

    iput v0, p0, Lq/d;->U:I

    iput v0, p0, Lq/d;->V:I

    iput v0, p0, Lq/d;->W:I

    const/high16 v5, 0x3f000000    # 0.5f

    iput v5, p0, Lq/d;->Z:F

    iput v5, p0, Lq/d;->a0:F

    iput v0, p0, Lq/d;->c0:I

    iput-object v1, p0, Lq/d;->d0:Ljava/lang/String;

    iput v0, p0, Lq/d;->e0:I

    iput v0, p0, Lq/d;->f0:I

    new-array v5, v2, [F

    fill-array-data v5, :array_3

    iput-object v5, p0, Lq/d;->g0:[F

    new-array v5, v2, [Lq/d;

    aput-object v1, v5, v0

    aput-object v1, v5, v3

    iput-object v5, p0, Lq/d;->h0:[Lq/d;

    new-array v2, v2, [Lq/d;

    aput-object v1, v2, v0

    aput-object v1, v2, v3

    iput-object v2, p0, Lq/d;->i0:[Lq/d;

    iput v4, p0, Lq/d;->j0:I

    iput v4, p0, Lq/d;->k0:I

    .line 1
    iget-object v0, p0, Lq/d;->D:Lq/c;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->E:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->F:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->G:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->I:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->J:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->K:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/d;->M:Ljava/util/ArrayList;

    iget-object v1, p0, Lq/d;->H:Lq/c;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    nop

    :array_0
    .array-data 1
        0x1t
        0x1t
    .end array-data

    nop

    :array_1
    .array-data 4
        0x7fffffff
        0x7fffffff
    .end array-data

    :array_2
    .array-data 4
        0x1
        0x1
    .end array-data

    :array_3
    .array-data 4
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
    .end array-data
.end method


# virtual methods
.method public A()Z
    .locals 1

    iget-boolean v0, p0, Lq/d;->i:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lq/d;->E:Lq/c;

    .line 1
    iget-boolean v0, v0, Lq/c;->c:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lq/d;->G:Lq/c;

    .line 3
    iget-boolean v0, v0, Lq/c;->c:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public B()V
    .locals 5

    iget-object v0, p0, Lq/d;->D:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->E:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->F:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->G:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->H:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->I:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->J:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    iget-object v0, p0, Lq/d;->K:Lq/c;

    invoke-virtual {v0}, Lq/c;->h()V

    const/4 v0, 0x0

    iput-object v0, p0, Lq/d;->P:Lq/d;

    const/4 v1, 0x0

    iput v1, p0, Lq/d;->x:F

    const/4 v2, 0x0

    iput v2, p0, Lq/d;->Q:I

    iput v2, p0, Lq/d;->R:I

    iput v1, p0, Lq/d;->S:F

    const/4 v1, -0x1

    iput v1, p0, Lq/d;->T:I

    iput v2, p0, Lq/d;->U:I

    iput v2, p0, Lq/d;->V:I

    iput v2, p0, Lq/d;->W:I

    iput v2, p0, Lq/d;->X:I

    iput v2, p0, Lq/d;->Y:I

    const/high16 v3, 0x3f000000    # 0.5f

    iput v3, p0, Lq/d;->Z:F

    iput v3, p0, Lq/d;->a0:F

    iget-object v3, p0, Lq/d;->O:[I

    const/4 v4, 0x1

    aput v4, v3, v2

    aput v4, v3, v4

    iput-object v0, p0, Lq/d;->b0:Ljava/lang/Object;

    iput v2, p0, Lq/d;->c0:I

    iput v2, p0, Lq/d;->e0:I

    iput v2, p0, Lq/d;->f0:I

    iget-object v0, p0, Lq/d;->g0:[F

    const/high16 v3, -0x40800000    # -1.0f

    aput v3, v0, v2

    aput v3, v0, v4

    iput v1, p0, Lq/d;->j:I

    iput v1, p0, Lq/d;->k:I

    iget-object v0, p0, Lq/d;->w:[I

    const v3, 0x7fffffff

    aput v3, v0, v2

    aput v3, v0, v4

    iput v2, p0, Lq/d;->l:I

    iput v2, p0, Lq/d;->m:I

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lq/d;->q:F

    iput v0, p0, Lq/d;->t:F

    iput v3, p0, Lq/d;->p:I

    iput v3, p0, Lq/d;->s:I

    iput v2, p0, Lq/d;->o:I

    iput v2, p0, Lq/d;->r:I

    iput v1, p0, Lq/d;->u:I

    iput v0, p0, Lq/d;->v:F

    iget-object v0, p0, Lq/d;->f:[Z

    aput-boolean v4, v0, v2

    aput-boolean v4, v0, v4

    iput-boolean v2, p0, Lq/d;->A:Z

    iget-object v0, p0, Lq/d;->N:[Z

    aput-boolean v2, v0, v2

    aput-boolean v2, v0, v4

    iput-boolean v4, p0, Lq/d;->g:Z

    return-void
.end method

.method public C()V
    .locals 4

    const/4 v0, 0x0

    iput-boolean v0, p0, Lq/d;->h:Z

    iput-boolean v0, p0, Lq/d;->i:Z

    iget-object v1, p0, Lq/d;->M:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    iget-object v3, p0, Lq/d;->M:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq/c;

    .line 1
    iput-boolean v0, v3, Lq/c;->c:Z

    iput v0, v3, Lq/c;->b:I

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public D(Lp/c;)V
    .locals 0

    iget-object p1, p0, Lq/d;->D:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->E:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->F:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->G:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->H:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->K:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->I:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    iget-object p1, p0, Lq/d;->J:Lq/c;

    invoke-virtual {p1}, Lq/c;->i()V

    return-void
.end method

.method public E(I)V
    .locals 0

    iput p1, p0, Lq/d;->W:I

    if-lez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lq/d;->y:Z

    return-void
.end method

.method public F(II)V
    .locals 2

    iget-object v0, p0, Lq/d;->D:Lq/c;

    .line 1
    iput p1, v0, Lq/c;->b:I

    const/4 v1, 0x1

    iput-boolean v1, v0, Lq/c;->c:Z

    .line 2
    iget-object v0, p0, Lq/d;->F:Lq/c;

    .line 3
    iput p2, v0, Lq/c;->b:I

    iput-boolean v1, v0, Lq/c;->c:Z

    .line 4
    iput p1, p0, Lq/d;->U:I

    sub-int/2addr p2, p1

    iput p2, p0, Lq/d;->Q:I

    iput-boolean v1, p0, Lq/d;->h:Z

    return-void
.end method

.method public G(II)V
    .locals 2

    iget-object v0, p0, Lq/d;->E:Lq/c;

    .line 1
    iput p1, v0, Lq/c;->b:I

    const/4 v1, 0x1

    iput-boolean v1, v0, Lq/c;->c:Z

    .line 2
    iget-object v0, p0, Lq/d;->G:Lq/c;

    .line 3
    iput p2, v0, Lq/c;->b:I

    iput-boolean v1, v0, Lq/c;->c:Z

    .line 4
    iput p1, p0, Lq/d;->V:I

    sub-int/2addr p2, p1

    iput p2, p0, Lq/d;->R:I

    iget-boolean p2, p0, Lq/d;->y:Z

    if-eqz p2, :cond_0

    iget-object p2, p0, Lq/d;->H:Lq/c;

    iget v0, p0, Lq/d;->W:I

    add-int/2addr p1, v0

    invoke-virtual {p2, p1}, Lq/c;->j(I)V

    :cond_0
    iput-boolean v1, p0, Lq/d;->i:Z

    return-void
.end method

.method public H(I)V
    .locals 1

    iput p1, p0, Lq/d;->R:I

    iget v0, p0, Lq/d;->Y:I

    if-ge p1, v0, :cond_0

    iput v0, p0, Lq/d;->R:I

    :cond_0
    return-void
.end method

.method public I(I)V
    .locals 2

    iget-object v0, p0, Lq/d;->O:[I

    const/4 v1, 0x0

    aput p1, v0, v1

    return-void
.end method

.method public J(I)V
    .locals 0

    if-gez p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    iput p1, p0, Lq/d;->Y:I

    return-void
.end method

.method public K(I)V
    .locals 0

    if-gez p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    iput p1, p0, Lq/d;->X:I

    return-void
.end method

.method public L(I)V
    .locals 2

    iget-object v0, p0, Lq/d;->O:[I

    const/4 v1, 0x1

    aput p1, v0, v1

    return-void
.end method

.method public M(I)V
    .locals 1

    iput p1, p0, Lq/d;->Q:I

    iget v0, p0, Lq/d;->X:I

    if-ge p1, v0, :cond_0

    iput v0, p0, Lq/d;->Q:I

    :cond_0
    return-void
.end method

.method public N(ZZ)V
    .locals 7

    iget-object v0, p0, Lq/d;->d:Lr/l;

    .line 1
    iget-boolean v1, v0, Lr/p;->g:Z

    and-int/2addr p1, v1

    .line 2
    iget-object v1, p0, Lq/d;->e:Lr/n;

    .line 3
    iget-boolean v2, v1, Lr/p;->g:Z

    and-int/2addr p2, v2

    .line 4
    iget-object v2, v0, Lr/p;->h:Lr/f;

    iget v2, v2, Lr/f;->g:I

    iget-object v3, v1, Lr/p;->h:Lr/f;

    iget v3, v3, Lr/f;->g:I

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget v0, v0, Lr/f;->g:I

    iget-object v1, v1, Lr/p;->i:Lr/f;

    iget v1, v1, Lr/f;->g:I

    sub-int v4, v0, v2

    sub-int v5, v1, v3

    const/4 v6, 0x0

    if-ltz v4, :cond_0

    if-ltz v5, :cond_0

    const/high16 v4, -0x80000000

    if-eq v2, v4, :cond_0

    const v5, 0x7fffffff

    if-eq v2, v5, :cond_0

    if-eq v3, v4, :cond_0

    if-eq v3, v5, :cond_0

    if-eq v0, v4, :cond_0

    if-eq v0, v5, :cond_0

    if-eq v1, v4, :cond_0

    if-ne v1, v5, :cond_1

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :cond_1
    sub-int/2addr v0, v2

    sub-int/2addr v1, v3

    if-eqz p1, :cond_2

    iput v2, p0, Lq/d;->U:I

    :cond_2
    if-eqz p2, :cond_3

    iput v3, p0, Lq/d;->V:I

    :cond_3
    iget v2, p0, Lq/d;->c0:I

    const/16 v3, 0x8

    if-ne v2, v3, :cond_4

    iput v6, p0, Lq/d;->Q:I

    iput v6, p0, Lq/d;->R:I

    return-void

    :cond_4
    const/4 v2, 0x1

    if-eqz p1, :cond_6

    iget-object p1, p0, Lq/d;->O:[I

    aget p1, p1, v6

    if-ne p1, v2, :cond_5

    iget p1, p0, Lq/d;->Q:I

    if-ge v0, p1, :cond_5

    move v0, p1

    :cond_5
    iput v0, p0, Lq/d;->Q:I

    iget p1, p0, Lq/d;->X:I

    if-ge v0, p1, :cond_6

    iput p1, p0, Lq/d;->Q:I

    :cond_6
    if-eqz p2, :cond_8

    iget-object p1, p0, Lq/d;->O:[I

    aget p1, p1, v2

    if-ne p1, v2, :cond_7

    iget p1, p0, Lq/d;->R:I

    if-ge v1, p1, :cond_7

    move v1, p1

    :cond_7
    iput v1, p0, Lq/d;->R:I

    iget p1, p0, Lq/d;->Y:I

    if-ge v1, p1, :cond_8

    iput p1, p0, Lq/d;->R:I

    :cond_8
    return-void
.end method

.method public O(Lp/d;Z)V
    .locals 6

    iget-object v0, p0, Lq/d;->D:Lq/c;

    invoke-virtual {p1, v0}, Lp/d;->o(Ljava/lang/Object;)I

    move-result v0

    iget-object v1, p0, Lq/d;->E:Lq/c;

    invoke-virtual {p1, v1}, Lp/d;->o(Ljava/lang/Object;)I

    move-result v1

    iget-object v2, p0, Lq/d;->F:Lq/c;

    invoke-virtual {p1, v2}, Lp/d;->o(Ljava/lang/Object;)I

    move-result v2

    iget-object v3, p0, Lq/d;->G:Lq/c;

    invoke-virtual {p1, v3}, Lp/d;->o(Ljava/lang/Object;)I

    move-result p1

    if-eqz p2, :cond_0

    iget-object v3, p0, Lq/d;->d:Lr/l;

    if-eqz v3, :cond_0

    iget-object v4, v3, Lr/p;->h:Lr/f;

    iget-boolean v5, v4, Lr/f;->j:Z

    if-eqz v5, :cond_0

    iget-object v3, v3, Lr/p;->i:Lr/f;

    iget-boolean v5, v3, Lr/f;->j:Z

    if-eqz v5, :cond_0

    iget v0, v4, Lr/f;->g:I

    iget v2, v3, Lr/f;->g:I

    :cond_0
    if-eqz p2, :cond_1

    iget-object p2, p0, Lq/d;->e:Lr/n;

    if-eqz p2, :cond_1

    iget-object v3, p2, Lr/p;->h:Lr/f;

    iget-boolean v4, v3, Lr/f;->j:Z

    if-eqz v4, :cond_1

    iget-object p2, p2, Lr/p;->i:Lr/f;

    iget-boolean v4, p2, Lr/f;->j:Z

    if-eqz v4, :cond_1

    iget v1, v3, Lr/f;->g:I

    iget p1, p2, Lr/f;->g:I

    :cond_1
    sub-int p2, v2, v0

    sub-int v3, p1, v1

    const/4 v4, 0x0

    if-ltz p2, :cond_2

    if-ltz v3, :cond_2

    const/high16 p2, -0x80000000

    if-eq v0, p2, :cond_2

    const v3, 0x7fffffff

    if-eq v0, v3, :cond_2

    if-eq v1, p2, :cond_2

    if-eq v1, v3, :cond_2

    if-eq v2, p2, :cond_2

    if-eq v2, v3, :cond_2

    if-eq p1, p2, :cond_2

    if-ne p1, v3, :cond_3

    :cond_2
    const/4 p1, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :cond_3
    sub-int/2addr v2, v0

    sub-int/2addr p1, v1

    .line 1
    iput v0, p0, Lq/d;->U:I

    iput v1, p0, Lq/d;->V:I

    iget p2, p0, Lq/d;->c0:I

    const/16 v0, 0x8

    if-ne p2, v0, :cond_4

    iput v4, p0, Lq/d;->Q:I

    iput v4, p0, Lq/d;->R:I

    goto :goto_0

    :cond_4
    iget-object p2, p0, Lq/d;->O:[I

    aget v0, p2, v4

    const/4 v1, 0x1

    if-ne v0, v1, :cond_5

    iget v0, p0, Lq/d;->Q:I

    if-ge v2, v0, :cond_5

    move v2, v0

    :cond_5
    aget p2, p2, v1

    if-ne p2, v1, :cond_6

    iget p2, p0, Lq/d;->R:I

    if-ge p1, p2, :cond_6

    move p1, p2

    :cond_6
    iput v2, p0, Lq/d;->Q:I

    iput p1, p0, Lq/d;->R:I

    iget p2, p0, Lq/d;->Y:I

    if-ge p1, p2, :cond_7

    iput p2, p0, Lq/d;->R:I

    :cond_7
    iget p1, p0, Lq/d;->X:I

    if-ge v2, p1, :cond_8

    iput p1, p0, Lq/d;->Q:I

    :cond_8
    :goto_0
    return-void
.end method

.method public b(Lq/e;Lp/d;Ljava/util/HashSet;IZ)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq/e;",
            "Lp/d;",
            "Ljava/util/HashSet<",
            "Lq/d;",
            ">;IZ)V"
        }
    .end annotation

    if-eqz p5, :cond_1

    invoke-virtual {p3, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p5

    if-nez p5, :cond_0

    return-void

    :cond_0
    invoke-static {p1, p2, p0}, Ls/d;->w(Lq/e;Lp/d;Lq/d;)V

    invoke-virtual {p3, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    const/16 p5, 0x40

    invoke-virtual {p1, p5}, Lq/e;->Y(I)Z

    move-result p5

    invoke-virtual {p0, p2, p5}, Lq/d;->d(Lp/d;Z)V

    :cond_1
    if-nez p4, :cond_3

    iget-object p5, p0, Lq/d;->D:Lq/c;

    .line 1
    iget-object p5, p5, Lq/c;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_2

    .line 2
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_0
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq/c;

    iget-object v1, v0, Lq/c;->d:Lq/d;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lq/d;->b(Lq/e;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_0

    :cond_2
    iget-object p5, p0, Lq/d;->F:Lq/c;

    .line 3
    iget-object p5, p5, Lq/c;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_6

    .line 4
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_1
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq/c;

    iget-object v1, v0, Lq/c;->d:Lq/d;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lq/d;->b(Lq/e;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_1

    :cond_3
    iget-object p5, p0, Lq/d;->E:Lq/c;

    .line 5
    iget-object p5, p5, Lq/c;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_4

    .line 6
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_2
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq/c;

    iget-object v1, v0, Lq/c;->d:Lq/d;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lq/d;->b(Lq/e;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_2

    :cond_4
    iget-object p5, p0, Lq/d;->G:Lq/c;

    .line 7
    iget-object p5, p5, Lq/c;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_5

    .line 8
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_3
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq/c;

    iget-object v1, v0, Lq/c;->d:Lq/d;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-virtual/range {v1 .. v6}, Lq/d;->b(Lq/e;Lp/d;Ljava/util/HashSet;IZ)V

    goto :goto_3

    :cond_5
    iget-object p5, p0, Lq/d;->H:Lq/c;

    .line 9
    iget-object p5, p5, Lq/c;->a:Ljava/util/HashSet;

    if-eqz p5, :cond_6

    .line 10
    invoke-virtual {p5}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p5

    :goto_4
    invoke-interface {p5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq/c;

    iget-object v1, v0, Lq/c;->d:Lq/d;

    const/4 v6, 0x1

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    :try_start_0
    invoke-virtual/range {v1 .. v6}, Lq/d;->b(Lq/e;Lp/d;Ljava/util/HashSet;IZ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :cond_6
    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public c()Z
    .locals 1

    instance-of v0, p0, Lq/i;

    if-nez v0, :cond_1

    instance-of v0, p0, Lq/f;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public d(Lp/d;Z)V
    .locals 49

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    iget-object v0, v15, Lq/d;->D:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v13

    iget-object v0, v15, Lq/d;->F:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v12

    iget-object v0, v15, Lq/d;->E:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v11

    iget-object v0, v15, Lq/d;->G:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v10

    iget-object v0, v15, Lq/d;->H:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v9

    iget-object v0, v15, Lq/d;->P:Lq/d;

    const/4 v8, 0x2

    const/4 v7, 0x1

    const/4 v6, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Lq/d;->O:[I

    aget v1, v0, v6

    if-ne v1, v8, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    aget v0, v0, v7

    if-ne v0, v8, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    move/from16 v28, v0

    move/from16 v29, v1

    goto :goto_2

    :cond_2
    const/16 v28, 0x0

    const/16 v29, 0x0

    :goto_2
    iget v0, v15, Lq/d;->c0:I

    const/16 v5, 0x8

    if-ne v0, v5, :cond_5

    .line 1
    iget-object v0, v15, Lq/d;->M:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_3
    if-ge v1, v0, :cond_4

    iget-object v2, v15, Lq/d;->M:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq/c;

    invoke-virtual {v2}, Lq/c;->f()Z

    move-result v2

    if-eqz v2, :cond_3

    const/4 v0, 0x1

    goto :goto_4

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_4
    const/4 v0, 0x0

    :goto_4
    if-nez v0, :cond_5

    .line 2
    iget-object v0, v15, Lq/d;->N:[Z

    aget-boolean v1, v0, v6

    if-nez v1, :cond_5

    aget-boolean v0, v0, v7

    if-nez v0, :cond_5

    return-void

    :cond_5
    iget-boolean v0, v15, Lq/d;->h:Z

    if-nez v0, :cond_6

    iget-boolean v1, v15, Lq/d;->i:Z

    if-eqz v1, :cond_a

    :cond_6
    if-eqz v0, :cond_7

    iget v0, v15, Lq/d;->U:I

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    iget v0, v15, Lq/d;->U:I

    iget v1, v15, Lq/d;->Q:I

    add-int/2addr v0, v1

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    if-eqz v29, :cond_7

    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_7

    check-cast v0, Lq/e;

    iget-object v1, v15, Lq/d;->D:Lq/c;

    invoke-virtual {v0, v1}, Lq/e;->U(Lq/c;)V

    iget-object v1, v15, Lq/d;->F:Lq/c;

    invoke-virtual {v0, v1}, Lq/e;->S(Lq/c;)V

    :cond_7
    iget-boolean v0, v15, Lq/d;->i:Z

    if-eqz v0, :cond_9

    iget v0, v15, Lq/d;->V:I

    invoke-virtual {v14, v11, v0}, Lp/d;->e(Lp/h;I)V

    iget v0, v15, Lq/d;->V:I

    iget v1, v15, Lq/d;->R:I

    add-int/2addr v0, v1

    invoke-virtual {v14, v10, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->H:Lq/c;

    invoke-virtual {v0}, Lq/c;->f()Z

    move-result v0

    if-eqz v0, :cond_8

    iget v0, v15, Lq/d;->V:I

    iget v1, v15, Lq/d;->W:I

    add-int/2addr v0, v1

    invoke-virtual {v14, v9, v0}, Lp/d;->e(Lp/h;I)V

    :cond_8
    if-eqz v28, :cond_9

    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_9

    check-cast v0, Lq/e;

    iget-object v1, v15, Lq/d;->E:Lq/c;

    invoke-virtual {v0, v1}, Lq/e;->U(Lq/c;)V

    iget-object v1, v15, Lq/d;->G:Lq/c;

    invoke-virtual {v0, v1}, Lq/e;->T(Lq/c;)V

    :cond_9
    iget-boolean v0, v15, Lq/d;->h:Z

    if-eqz v0, :cond_a

    iget-boolean v0, v15, Lq/d;->i:Z

    if-eqz v0, :cond_a

    iput-boolean v6, v15, Lq/d;->h:Z

    iput-boolean v6, v15, Lq/d;->i:Z

    return-void

    :cond_a
    if-eqz p2, :cond_d

    iget-object v0, v15, Lq/d;->d:Lr/l;

    if-eqz v0, :cond_d

    iget-object v1, v15, Lq/d;->e:Lr/n;

    if-eqz v1, :cond_d

    iget-object v2, v0, Lr/p;->h:Lr/f;

    iget-boolean v3, v2, Lr/f;->j:Z

    if-eqz v3, :cond_d

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-boolean v0, v0, Lr/f;->j:Z

    if-eqz v0, :cond_d

    iget-object v0, v1, Lr/p;->h:Lr/f;

    iget-boolean v0, v0, Lr/f;->j:Z

    if-eqz v0, :cond_d

    iget-object v0, v1, Lr/p;->i:Lr/f;

    iget-boolean v0, v0, Lr/f;->j:Z

    if-eqz v0, :cond_d

    iget v0, v2, Lr/f;->g:I

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget v0, v0, Lr/f;->g:I

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->h:Lr/f;

    iget v0, v0, Lr/f;->g:I

    invoke-virtual {v14, v11, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget v0, v0, Lr/f;->g:I

    invoke-virtual {v14, v10, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/n;->k:Lr/f;

    iget v0, v0, Lr/f;->g:I

    invoke-virtual {v14, v9, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_c

    if-eqz v29, :cond_b

    iget-object v0, v15, Lq/d;->f:[Z

    aget-boolean v0, v0, v6

    if-eqz v0, :cond_b

    invoke-virtual/range {p0 .. p0}, Lq/d;->w()Z

    move-result v0

    if-nez v0, :cond_b

    iget-object v0, v15, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->F:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    invoke-virtual {v14, v0, v12, v6, v5}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_b
    if-eqz v28, :cond_c

    iget-object v0, v15, Lq/d;->f:[Z

    aget-boolean v0, v0, v7

    if-eqz v0, :cond_c

    invoke-virtual/range {p0 .. p0}, Lq/d;->x()Z

    move-result v0

    if-nez v0, :cond_c

    iget-object v0, v15, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->G:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    invoke-virtual {v14, v0, v10, v6, v5}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_c
    iput-boolean v6, v15, Lq/d;->h:Z

    iput-boolean v6, v15, Lq/d;->i:Z

    return-void

    :cond_d
    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_12

    invoke-virtual {v15, v6}, Lq/d;->v(I)Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object v0, v15, Lq/d;->P:Lq/d;

    check-cast v0, Lq/e;

    invoke-virtual {v0, v15, v6}, Lq/e;->Q(Lq/d;I)V

    const/4 v0, 0x1

    goto :goto_5

    :cond_e
    invoke-virtual/range {p0 .. p0}, Lq/d;->w()Z

    move-result v0

    :goto_5
    invoke-virtual {v15, v7}, Lq/d;->v(I)Z

    move-result v1

    if-eqz v1, :cond_f

    iget-object v1, v15, Lq/d;->P:Lq/d;

    check-cast v1, Lq/e;

    invoke-virtual {v1, v15, v7}, Lq/e;->Q(Lq/d;I)V

    const/4 v1, 0x1

    goto :goto_6

    :cond_f
    invoke-virtual/range {p0 .. p0}, Lq/d;->x()Z

    move-result v1

    :goto_6
    if-nez v0, :cond_10

    if-eqz v29, :cond_10

    iget v2, v15, Lq/d;->c0:I

    if-eq v2, v5, :cond_10

    iget-object v2, v15, Lq/d;->D:Lq/c;

    iget-object v2, v2, Lq/c;->f:Lq/c;

    if-nez v2, :cond_10

    iget-object v2, v15, Lq/d;->F:Lq/c;

    iget-object v2, v2, Lq/c;->f:Lq/c;

    if-nez v2, :cond_10

    iget-object v2, v15, Lq/d;->P:Lq/d;

    iget-object v2, v2, Lq/d;->F:Lq/c;

    invoke-virtual {v14, v2}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v2

    invoke-virtual {v14, v2, v12, v6, v7}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_10
    if-nez v1, :cond_11

    if-eqz v28, :cond_11

    iget v2, v15, Lq/d;->c0:I

    if-eq v2, v5, :cond_11

    iget-object v2, v15, Lq/d;->E:Lq/c;

    iget-object v2, v2, Lq/c;->f:Lq/c;

    if-nez v2, :cond_11

    iget-object v2, v15, Lq/d;->G:Lq/c;

    iget-object v2, v2, Lq/c;->f:Lq/c;

    if-nez v2, :cond_11

    iget-object v2, v15, Lq/d;->H:Lq/c;

    if-nez v2, :cond_11

    iget-object v2, v15, Lq/d;->P:Lq/d;

    iget-object v2, v2, Lq/d;->G:Lq/c;

    invoke-virtual {v14, v2}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v2

    invoke-virtual {v14, v2, v10, v6, v7}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_11
    move/from16 v31, v0

    move/from16 v30, v1

    goto :goto_7

    :cond_12
    const/16 v30, 0x0

    const/16 v31, 0x0

    :goto_7
    iget v0, v15, Lq/d;->Q:I

    iget v1, v15, Lq/d;->X:I

    if-ge v0, v1, :cond_13

    goto :goto_8

    :cond_13
    move v1, v0

    :goto_8
    iget v2, v15, Lq/d;->R:I

    iget v3, v15, Lq/d;->Y:I

    if-ge v2, v3, :cond_14

    goto :goto_9

    :cond_14
    move v3, v2

    :goto_9
    iget-object v4, v15, Lq/d;->O:[I

    aget v8, v4, v6

    const/4 v6, 0x3

    if-eq v8, v6, :cond_15

    const/4 v8, 0x1

    goto :goto_a

    :cond_15
    const/4 v8, 0x0

    :goto_a
    aget v5, v4, v7

    if-eq v5, v6, :cond_16

    const/4 v5, 0x1

    goto :goto_b

    :cond_16
    const/4 v5, 0x0

    :goto_b
    iget v7, v15, Lq/d;->T:I

    iput v7, v15, Lq/d;->u:I

    iget v6, v15, Lq/d;->S:F

    iput v6, v15, Lq/d;->v:F

    move/from16 v21, v1

    iget v1, v15, Lq/d;->l:I

    move/from16 v22, v3

    iget v3, v15, Lq/d;->m:I

    const/16 v23, 0x0

    const/16 v24, 0x4

    move-object/from16 v27, v9

    cmpl-float v23, v6, v23

    if-lez v23, :cond_29

    iget v9, v15, Lq/d;->c0:I

    move-object/from16 v32, v10

    const/16 v10, 0x8

    if-eq v9, v10, :cond_2a

    const/4 v9, 0x0

    aget v10, v4, v9

    const/4 v9, 0x3

    if-ne v10, v9, :cond_17

    if-nez v1, :cond_17

    move-object/from16 v33, v11

    const/4 v1, 0x3

    goto :goto_c

    :cond_17
    move-object/from16 v33, v11

    :goto_c
    const/4 v10, 0x1

    aget v11, v4, v10

    if-ne v11, v9, :cond_18

    if-nez v3, :cond_18

    const/4 v3, 0x3

    :cond_18
    const/4 v11, 0x0

    aget v10, v4, v11

    const/high16 v25, 0x3f800000    # 1.0f

    if-ne v10, v9, :cond_23

    const/4 v10, 0x1

    aget v11, v4, v10

    if-ne v11, v9, :cond_23

    if-ne v1, v9, :cond_23

    if-ne v3, v9, :cond_23

    const/4 v9, -0x1

    if-ne v7, v9, :cond_1a

    if-eqz v8, :cond_19

    if-nez v5, :cond_19

    const/4 v0, 0x0

    .line 3
    iput v0, v15, Lq/d;->u:I

    goto :goto_d

    :cond_19
    if-nez v8, :cond_1a

    if-eqz v5, :cond_1a

    const/4 v0, 0x1

    iput v0, v15, Lq/d;->u:I

    if-ne v7, v9, :cond_1a

    div-float v0, v25, v6

    iput v0, v15, Lq/d;->v:F

    :cond_1a
    :goto_d
    iget v0, v15, Lq/d;->u:I

    if-nez v0, :cond_1c

    iget-object v0, v15, Lq/d;->E:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_1b

    iget-object v0, v15, Lq/d;->G:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-nez v0, :cond_1c

    :cond_1b
    const/4 v0, 0x1

    goto :goto_e

    :cond_1c
    iget v0, v15, Lq/d;->u:I

    const/4 v2, 0x1

    if-ne v0, v2, :cond_1e

    iget-object v0, v15, Lq/d;->D:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_1d

    iget-object v0, v15, Lq/d;->F:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-nez v0, :cond_1e

    :cond_1d
    const/4 v0, 0x0

    :goto_e
    iput v0, v15, Lq/d;->u:I

    :cond_1e
    iget v0, v15, Lq/d;->u:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_21

    iget-object v0, v15, Lq/d;->E:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v0, v15, Lq/d;->G:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v0, v15, Lq/d;->D:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v0, v15, Lq/d;->F:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-nez v0, :cond_21

    :cond_1f
    iget-object v0, v15, Lq/d;->E:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_20

    iget-object v0, v15, Lq/d;->G:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_20

    const/4 v0, 0x0

    goto :goto_f

    :cond_20
    iget-object v0, v15, Lq/d;->D:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_21

    iget-object v0, v15, Lq/d;->F:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_21

    iget v0, v15, Lq/d;->v:F

    div-float v0, v25, v0

    iput v0, v15, Lq/d;->v:F

    const/4 v0, 0x1

    :goto_f
    iput v0, v15, Lq/d;->u:I

    :cond_21
    iget v0, v15, Lq/d;->u:I

    const/4 v2, -0x1

    if-ne v0, v2, :cond_28

    iget v0, v15, Lq/d;->o:I

    if-lez v0, :cond_22

    iget v2, v15, Lq/d;->r:I

    if-nez v2, :cond_22

    const/4 v2, 0x0

    iput v2, v15, Lq/d;->u:I

    goto :goto_10

    :cond_22
    if-nez v0, :cond_28

    iget v0, v15, Lq/d;->r:I

    if-lez v0, :cond_28

    iget v0, v15, Lq/d;->v:F

    div-float v0, v25, v0

    iput v0, v15, Lq/d;->v:F

    const/4 v0, 0x1

    iput v0, v15, Lq/d;->u:I

    goto :goto_10

    :cond_23
    const/4 v5, 0x0

    .line 4
    aget v8, v4, v5

    const/4 v9, 0x3

    if-ne v8, v9, :cond_25

    if-ne v1, v9, :cond_25

    iput v5, v15, Lq/d;->u:I

    int-to-float v0, v2

    mul-float v6, v6, v0

    float-to-int v0, v6

    const/4 v2, 0x1

    aget v4, v4, v2

    if-eq v4, v9, :cond_24

    move v1, v0

    move/from16 v36, v3

    move/from16 v34, v22

    const/16 v35, 0x0

    const/16 v37, 0x4

    goto :goto_11

    :cond_24
    move/from16 v21, v0

    goto :goto_10

    :cond_25
    const/4 v2, 0x1

    aget v5, v4, v2

    if-ne v5, v9, :cond_28

    if-ne v3, v9, :cond_28

    iput v2, v15, Lq/d;->u:I

    const/4 v2, -0x1

    if-ne v7, v2, :cond_26

    div-float v2, v25, v6

    iput v2, v15, Lq/d;->v:F

    :cond_26
    iget v2, v15, Lq/d;->v:F

    int-to-float v0, v0

    mul-float v2, v2, v0

    float-to-int v0, v2

    const/4 v2, 0x0

    aget v4, v4, v2

    const/4 v2, 0x3

    if-eq v4, v2, :cond_27

    move/from16 v34, v0

    move/from16 v37, v1

    move/from16 v1, v21

    const/16 v35, 0x0

    const/16 v36, 0x4

    goto :goto_11

    :cond_27
    move/from16 v22, v0

    :cond_28
    :goto_10
    move/from16 v37, v1

    move/from16 v36, v3

    move/from16 v1, v21

    move/from16 v34, v22

    const/16 v35, 0x1

    goto :goto_11

    :cond_29
    move-object/from16 v32, v10

    :cond_2a
    move-object/from16 v33, v11

    move/from16 v37, v1

    move/from16 v36, v3

    move/from16 v1, v21

    move/from16 v34, v22

    const/16 v35, 0x0

    :goto_11
    iget-object v0, v15, Lq/d;->n:[I

    const/4 v2, 0x0

    aput v37, v0, v2

    const/4 v2, 0x1

    aput v36, v0, v2

    if-eqz v35, :cond_2c

    iget v0, v15, Lq/d;->u:I

    const/4 v2, -0x1

    if-eqz v0, :cond_2b

    if-ne v0, v2, :cond_2d

    :cond_2b
    const/16 v21, 0x1

    goto :goto_12

    :cond_2c
    const/4 v2, -0x1

    :cond_2d
    const/16 v21, 0x0

    :goto_12
    if-eqz v35, :cond_2f

    iget v0, v15, Lq/d;->u:I

    const/4 v3, 0x1

    if-eq v0, v3, :cond_2e

    if-ne v0, v2, :cond_2f

    :cond_2e
    const/16 v38, 0x1

    goto :goto_13

    :cond_2f
    const/16 v38, 0x0

    :goto_13
    iget-object v0, v15, Lq/d;->O:[I

    const/4 v2, 0x0

    aget v0, v0, v2

    const/4 v2, 0x2

    if-ne v0, v2, :cond_30

    instance-of v0, v15, Lq/e;

    if-eqz v0, :cond_30

    const/4 v9, 0x1

    goto :goto_14

    :cond_30
    const/4 v9, 0x0

    :goto_14
    if-eqz v9, :cond_31

    const/16 v22, 0x0

    goto :goto_15

    :cond_31
    move/from16 v22, v1

    :goto_15
    iget-object v0, v15, Lq/d;->K:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/lit8 v39, v0, 0x1

    iget-object v0, v15, Lq/d;->N:[Z

    const/4 v2, 0x0

    aget-boolean v23, v0, v2

    aget-boolean v40, v0, v1

    iget v0, v15, Lq/d;->j:I

    const/16 v41, 0x0

    const/4 v8, 0x2

    if-eq v0, v8, :cond_38

    iget-boolean v0, v15, Lq/d;->h:Z

    if-nez v0, :cond_38

    if-eqz p2, :cond_34

    iget-object v0, v15, Lq/d;->d:Lr/l;

    if-eqz v0, :cond_34

    iget-object v1, v0, Lr/p;->h:Lr/f;

    iget-boolean v2, v1, Lr/f;->j:Z

    if-eqz v2, :cond_34

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-boolean v0, v0, Lr/f;->j:Z

    if-nez v0, :cond_32

    goto :goto_16

    :cond_32
    if-eqz p2, :cond_38

    iget v0, v1, Lr/f;->g:I

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->d:Lr/l;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget v0, v0, Lr/f;->g:I

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_33

    if-eqz v29, :cond_33

    iget-object v0, v15, Lq/d;->f:[Z

    const/4 v1, 0x0

    aget-boolean v0, v0, v1

    if-eqz v0, :cond_33

    invoke-virtual/range {p0 .. p0}, Lq/d;->w()Z

    move-result v0

    if-nez v0, :cond_33

    iget-object v0, v15, Lq/d;->P:Lq/d;

    iget-object v0, v0, Lq/d;->F:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    const/16 v5, 0x8

    invoke-virtual {v14, v0, v12, v1, v5}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto/16 :goto_1a

    :cond_33
    const/16 v5, 0x8

    goto/16 :goto_1a

    :cond_34
    :goto_16
    const/16 v5, 0x8

    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_35

    iget-object v0, v0, Lq/d;->F:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v7, v0

    goto :goto_17

    :cond_35
    move-object/from16 v7, v41

    :goto_17
    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_36

    iget-object v0, v0, Lq/d;->D:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v6, v0

    goto :goto_18

    :cond_36
    move-object/from16 v6, v41

    :goto_18
    iget-object v0, v15, Lq/d;->f:[Z

    const/4 v10, 0x0

    aget-boolean v11, v0, v10

    iget-object v0, v15, Lq/d;->O:[I

    aget v16, v0, v10

    iget-object v4, v15, Lq/d;->D:Lq/c;

    iget-object v3, v15, Lq/d;->F:Lq/c;

    iget v1, v15, Lq/d;->U:I

    iget v2, v15, Lq/d;->X:I

    iget-object v5, v15, Lq/d;->w:[I

    aget v17, v5, v10

    iget v5, v15, Lq/d;->Z:F

    const/16 v19, 0x1

    aget v0, v0, v19

    const/4 v8, 0x3

    if-ne v0, v8, :cond_37

    const/16 v20, 0x1

    goto :goto_19

    :cond_37
    const/16 v20, 0x0

    :goto_19
    iget v0, v15, Lq/d;->o:I

    move/from16 v24, v0

    iget v0, v15, Lq/d;->p:I

    move/from16 v25, v0

    iget v0, v15, Lq/d;->q:F

    move/from16 v26, v0

    const/4 v0, 0x1

    move/from16 v42, v2

    move v2, v0

    move-object/from16 v0, p0

    move/from16 v43, v1

    move-object/from16 v1, p1

    move-object/from16 v44, v3

    move/from16 v3, v29

    move-object/from16 v45, v4

    move/from16 v4, v28

    move/from16 v18, v5

    move v5, v11

    const/4 v10, 0x3

    const/4 v11, 0x0

    const/4 v8, 0x1

    move/from16 v8, v16

    move-object/from16 v46, v27

    move-object/from16 v47, v32

    move-object/from16 v10, v45

    move-object/from16 v48, v33

    move-object/from16 v11, v44

    move-object/from16 v32, v12

    move/from16 v12, v43

    move-object/from16 v33, v13

    move/from16 v13, v22

    move/from16 v14, v42

    move/from16 v15, v17

    move/from16 v16, v18

    move/from16 v17, v21

    move/from16 v18, v20

    move/from16 v19, v31

    move/from16 v20, v30

    move/from16 v21, v23

    move/from16 v22, v37

    move/from16 v23, v36

    move/from16 v27, v39

    invoke-virtual/range {v0 .. v27}, Lq/d;->f(Lp/d;ZZZZLp/h;Lp/h;IZLq/c;Lq/c;IIIIFZZZZZIIIIFZ)V

    goto :goto_1b

    :cond_38
    :goto_1a
    move-object/from16 v46, v27

    move-object/from16 v47, v32

    move-object/from16 v48, v33

    move-object/from16 v32, v12

    move-object/from16 v33, v13

    :goto_1b
    if-eqz p2, :cond_3c

    move-object/from16 v15, p0

    iget-object v0, v15, Lq/d;->e:Lr/n;

    if-eqz v0, :cond_3b

    iget-object v1, v0, Lr/p;->h:Lr/f;

    iget-boolean v2, v1, Lr/f;->j:Z

    if-eqz v2, :cond_3b

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget-boolean v0, v0, Lr/f;->j:Z

    if-eqz v0, :cond_3b

    iget v0, v1, Lr/f;->g:I

    move-object/from16 v14, p1

    move-object/from16 v13, v48

    invoke-virtual {v14, v13, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/p;->i:Lr/f;

    iget v0, v0, Lr/f;->g:I

    move-object/from16 v12, v47

    invoke-virtual {v14, v12, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->e:Lr/n;

    iget-object v0, v0, Lr/n;->k:Lr/f;

    iget v0, v0, Lr/f;->g:I

    move-object/from16 v1, v46

    invoke-virtual {v14, v1, v0}, Lp/d;->e(Lp/h;I)V

    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_3a

    if-nez v30, :cond_3a

    if-eqz v28, :cond_3a

    iget-object v2, v15, Lq/d;->f:[Z

    const/4 v11, 0x1

    aget-boolean v2, v2, v11

    if-eqz v2, :cond_39

    iget-object v0, v0, Lq/d;->G:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    const/16 v2, 0x8

    const/4 v10, 0x0

    invoke-virtual {v14, v0, v12, v10, v2}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_1c

    :cond_39
    const/16 v2, 0x8

    const/4 v10, 0x0

    goto :goto_1c

    :cond_3a
    const/16 v2, 0x8

    const/4 v10, 0x0

    const/4 v11, 0x1

    :goto_1c
    const/4 v7, 0x0

    goto :goto_1e

    :cond_3b
    move-object/from16 v14, p1

    move-object/from16 v1, v46

    move-object/from16 v12, v47

    move-object/from16 v13, v48

    const/16 v2, 0x8

    const/4 v10, 0x0

    const/4 v11, 0x1

    goto :goto_1d

    :cond_3c
    const/16 v2, 0x8

    const/4 v10, 0x0

    const/4 v11, 0x1

    move-object/from16 v15, p0

    move-object/from16 v14, p1

    move-object/from16 v1, v46

    move-object/from16 v12, v47

    move-object/from16 v13, v48

    :goto_1d
    const/4 v7, 0x1

    :goto_1e
    iget v0, v15, Lq/d;->k:I

    const/4 v3, 0x2

    if-ne v0, v3, :cond_3d

    const/4 v6, 0x0

    goto :goto_1f

    :cond_3d
    move v6, v7

    :goto_1f
    if-eqz v6, :cond_48

    iget-boolean v0, v15, Lq/d;->i:Z

    if-nez v0, :cond_48

    iget-object v0, v15, Lq/d;->O:[I

    aget v0, v0, v11

    if-ne v0, v3, :cond_3e

    instance-of v0, v15, Lq/e;

    if-eqz v0, :cond_3e

    const/4 v9, 0x1

    goto :goto_20

    :cond_3e
    const/4 v9, 0x0

    :goto_20
    if-eqz v9, :cond_3f

    const/16 v34, 0x0

    :cond_3f
    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_40

    iget-object v0, v0, Lq/d;->G:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v7, v0

    goto :goto_21

    :cond_40
    move-object/from16 v7, v41

    :goto_21
    iget-object v0, v15, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_41

    iget-object v0, v0, Lq/d;->E:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    move-object v6, v0

    goto :goto_22

    :cond_41
    move-object/from16 v6, v41

    :goto_22
    iget v0, v15, Lq/d;->W:I

    if-gtz v0, :cond_42

    iget v3, v15, Lq/d;->c0:I

    if-ne v3, v2, :cond_46

    :cond_42
    iget-object v3, v15, Lq/d;->H:Lq/c;

    iget-object v3, v3, Lq/c;->f:Lq/c;

    if-eqz v3, :cond_44

    invoke-virtual {v14, v1, v13, v0, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    iget-object v0, v15, Lq/d;->H:Lq/c;

    iget-object v0, v0, Lq/c;->f:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    invoke-virtual {v14, v1, v0, v10, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    if-eqz v28, :cond_43

    iget-object v0, v15, Lq/d;->G:Lq/c;

    invoke-virtual {v14, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v0

    const/4 v1, 0x5

    invoke-virtual {v14, v7, v0, v10, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_43
    const/16 v27, 0x0

    goto :goto_24

    :cond_44
    iget v3, v15, Lq/d;->c0:I

    if-ne v3, v2, :cond_45

    invoke-virtual {v14, v1, v13, v10, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_23

    :cond_45
    invoke-virtual {v14, v1, v13, v0, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_46
    :goto_23
    move/from16 v27, v39

    :goto_24
    iget-object v0, v15, Lq/d;->f:[Z

    aget-boolean v5, v0, v11

    iget-object v0, v15, Lq/d;->O:[I

    aget v8, v0, v11

    iget-object v4, v15, Lq/d;->E:Lq/c;

    iget-object v3, v15, Lq/d;->G:Lq/c;

    iget v1, v15, Lq/d;->V:I

    iget v2, v15, Lq/d;->Y:I

    iget-object v10, v15, Lq/d;->w:[I

    aget v16, v10, v11

    iget v10, v15, Lq/d;->a0:F

    const/16 v17, 0x0

    aget v0, v0, v17

    const/4 v11, 0x3

    if-ne v0, v11, :cond_47

    const/16 v18, 0x1

    goto :goto_25

    :cond_47
    const/16 v18, 0x0

    :goto_25
    iget v0, v15, Lq/d;->r:I

    move/from16 v24, v0

    iget v0, v15, Lq/d;->s:I

    move/from16 v25, v0

    iget v0, v15, Lq/d;->t:F

    move/from16 v26, v0

    const/4 v0, 0x0

    move/from16 v20, v2

    move v2, v0

    move-object/from16 v0, p0

    move/from16 v21, v1

    move-object/from16 v1, p1

    move-object v11, v3

    move/from16 v3, v28

    move-object/from16 v22, v4

    move/from16 v4, v29

    move/from16 v17, v10

    move-object/from16 v10, v22

    move-object/from16 v28, v12

    move/from16 v12, v21

    move-object/from16 v29, v13

    move/from16 v13, v34

    move/from16 v14, v20

    move/from16 v15, v16

    move/from16 v16, v17

    move/from16 v17, v38

    move/from16 v19, v30

    move/from16 v20, v31

    move/from16 v21, v40

    move/from16 v22, v36

    move/from16 v23, v37

    invoke-virtual/range {v0 .. v27}, Lq/d;->f(Lp/d;ZZZZLp/h;Lp/h;IZLq/c;Lq/c;IIIIFZZZZZIIIIFZ)V

    goto :goto_26

    :cond_48
    move-object/from16 v28, v12

    move-object/from16 v29, v13

    :goto_26
    move-object/from16 v7, p0

    if-eqz v35, :cond_4a

    iget v0, v7, Lq/d;->u:I

    iget v5, v7, Lq/d;->v:F

    const/4 v1, 0x1

    if-ne v0, v1, :cond_49

    move-object/from16 v1, v28

    move-object/from16 v2, v29

    move-object/from16 v3, v32

    move-object/from16 v4, v33

    goto :goto_27

    :cond_49
    move-object/from16 v3, v28

    move-object/from16 v4, v29

    move-object/from16 v1, v32

    move-object/from16 v2, v33

    :goto_27
    const/16 v6, 0x8

    move-object/from16 v0, p1

    invoke-virtual/range {v0 .. v6}, Lp/d;->h(Lp/h;Lp/h;Lp/h;Lp/h;FI)V

    :cond_4a
    iget-object v0, v7, Lq/d;->K:Lq/c;

    invoke-virtual {v0}, Lq/c;->g()Z

    move-result v0

    if-eqz v0, :cond_4b

    iget-object v0, v7, Lq/d;->K:Lq/c;

    .line 5
    iget-object v0, v0, Lq/c;->f:Lq/c;

    .line 6
    iget-object v0, v0, Lq/c;->d:Lq/d;

    .line 7
    iget v1, v7, Lq/d;->x:F

    const/high16 v2, 0x42b40000    # 90.0f

    add-float/2addr v1, v2

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide v1

    double-to-float v1, v1

    iget-object v2, v7, Lq/d;->K:Lq/c;

    invoke-virtual {v2}, Lq/c;->d()I

    move-result v2

    .line 8
    sget-object v3, Lq/c$a;->f:Lq/c$a;

    invoke-virtual {v7, v3}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v4

    move-object/from16 v5, p1

    invoke-virtual {v5, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v9

    sget-object v4, Lq/c$a;->g:Lq/c$a;

    invoke-virtual {v7, v4}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v6

    invoke-virtual {v5, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v11

    sget-object v6, Lq/c$a;->h:Lq/c$a;

    invoke-virtual {v7, v6}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v8

    invoke-virtual {v5, v8}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v16

    sget-object v8, Lq/c$a;->i:Lq/c$a;

    invoke-virtual {v7, v8}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v10

    invoke-virtual {v5, v10}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v12

    invoke-virtual {v0, v3}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v3

    invoke-virtual {v5, v3}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v3

    invoke-virtual {v0, v4}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v4

    invoke-virtual {v5, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v13

    invoke-virtual {v0, v6}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v4

    invoke-virtual {v5, v4}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v4

    invoke-virtual {v0, v8}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v0

    invoke-virtual {v5, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v14

    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v0

    float-to-double v6, v1

    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    move-result-wide v17

    int-to-double v1, v2

    move-object/from16 p2, v3

    move-object/from16 v19, v4

    mul-double v3, v17, v1

    double-to-float v15, v3

    move-object v10, v0

    invoke-virtual/range {v10 .. v15}, Lp/b;->g(Lp/h;Lp/h;Lp/h;Lp/h;F)Lp/b;

    invoke-virtual {v5, v0}, Lp/d;->c(Lp/b;)V

    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v0

    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    mul-double v3, v3, v1

    double-to-float v13, v3

    move-object v8, v0

    move-object/from16 v10, v16

    move-object/from16 v11, p2

    move-object/from16 v12, v19

    invoke-virtual/range {v8 .. v13}, Lp/b;->g(Lp/h;Lp/h;Lp/h;Lp/h;F)Lp/b;

    invoke-virtual {v5, v0}, Lp/d;->c(Lp/b;)V

    :cond_4b
    const/4 v1, 0x0

    move-object/from16 v0, p0

    .line 9
    iput-boolean v1, v0, Lq/d;->h:Z

    iput-boolean v1, v0, Lq/d;->i:Z

    return-void
.end method

.method public e()Z
    .locals 2

    iget v0, p0, Lq/d;->c0:I

    const/16 v1, 0x8

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final f(Lp/d;ZZZZLp/h;Lp/h;IZLq/c;Lq/c;IIIIFZZZZZIIIIFZ)V
    .locals 32

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move-object/from16 v11, p6

    move-object/from16 v12, p7

    move-object/from16 v13, p10

    move-object/from16 v14, p11

    move/from16 v15, p14

    move/from16 v1, p15

    move/from16 v2, p23

    move/from16 v3, p24

    move/from16 v4, p25

    sget-object v5, Lq/c$a;->i:Lq/c$a;

    invoke-virtual {v10, v13}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v9

    invoke-virtual {v10, v14}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v8

    .line 1
    iget-object v6, v13, Lq/c;->f:Lq/c;

    .line 2
    invoke-virtual {v10, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v7

    .line 3
    iget-object v6, v14, Lq/c;->f:Lq/c;

    .line 4
    invoke-virtual {v10, v6}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v6

    invoke-virtual/range {p10 .. p10}, Lq/c;->g()Z

    move-result v22

    invoke-virtual/range {p11 .. p11}, Lq/c;->g()Z

    move-result v23

    iget-object v12, v0, Lq/d;->K:Lq/c;

    invoke-virtual {v12}, Lq/c;->g()Z

    move-result v12

    if-eqz v23, :cond_0

    add-int/lit8 v16, v22, 0x1

    goto :goto_0

    :cond_0
    move/from16 v16, v22

    :goto_0
    if-eqz v12, :cond_1

    add-int/lit8 v16, v16, 0x1

    :cond_1
    move/from16 v2, v16

    if-eqz p17, :cond_2

    const/4 v14, 0x3

    goto :goto_1

    :cond_2
    move/from16 v14, p22

    :goto_1
    if-eqz p8, :cond_56

    const/4 v11, -0x1

    move-object/from16 v24, v6

    add-int/lit8 v6, p8, -0x1

    const/4 v11, 0x1

    if-eqz v6, :cond_4

    if-eq v6, v11, :cond_4

    const/4 v11, 0x2

    if-eq v6, v11, :cond_3

    goto :goto_2

    :cond_3
    const/4 v11, 0x4

    if-eq v14, v11, :cond_4

    const/4 v6, 0x1

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v6, 0x0

    :goto_3
    iget v11, v0, Lq/d;->c0:I

    move/from16 v16, v6

    const/16 v6, 0x8

    if-ne v11, v6, :cond_5

    const/4 v11, 0x0

    const/16 v16, 0x0

    goto :goto_4

    :cond_5
    move/from16 v11, p13

    :goto_4
    if-eqz p27, :cond_7

    if-nez v22, :cond_6

    if-nez v23, :cond_6

    if-nez v12, :cond_6

    move/from16 v6, p12

    invoke-virtual {v10, v9, v6}, Lp/d;->e(Lp/h;I)V

    goto :goto_5

    :cond_6
    if-eqz v22, :cond_7

    if-nez v23, :cond_7

    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v6

    move/from16 v26, v12

    const/16 v12, 0x8

    invoke-virtual {v10, v9, v7, v6, v12}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_6

    :cond_7
    :goto_5
    move/from16 v26, v12

    const/16 v12, 0x8

    :goto_6
    if-nez v16, :cond_b

    const/4 v5, 0x3

    if-eqz p9, :cond_9

    const/4 v6, 0x0

    invoke-virtual {v10, v8, v9, v6, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    if-lez v15, :cond_8

    invoke-virtual {v10, v8, v9, v15, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_8
    const v6, 0x7fffffff

    if-ge v1, v6, :cond_a

    invoke-virtual {v10, v8, v9, v1, v12}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_7

    :cond_9
    invoke-virtual {v10, v8, v9, v11, v12}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_a
    :goto_7
    move/from16 v11, p5

    move v12, v3

    const/4 v6, 0x3

    goto/16 :goto_f

    :cond_b
    const/4 v1, 0x2

    const/4 v6, 0x3

    if-eq v2, v1, :cond_e

    if-nez p17, :cond_e

    const/4 v1, 0x1

    if-eq v14, v1, :cond_c

    if-nez v14, :cond_e

    :cond_c
    invoke-static {v3, v11}, Ljava/lang/Math;->max(II)I

    move-result v1

    if-lez v4, :cond_d

    invoke-static {v4, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    :cond_d
    const/16 v5, 0x8

    invoke-virtual {v10, v8, v9, v1, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :goto_8
    move/from16 v11, p5

    move v12, v3

    const/16 v16, 0x0

    goto/16 :goto_f

    :cond_e
    const/4 v1, -0x2

    if-ne v3, v1, :cond_f

    move v3, v11

    :cond_f
    if-ne v4, v1, :cond_10

    move v4, v11

    :cond_10
    if-lez v11, :cond_11

    const/4 v1, 0x1

    if-eq v14, v1, :cond_11

    const/4 v11, 0x0

    :cond_11
    if-lez v3, :cond_12

    const/16 v1, 0x8

    invoke-virtual {v10, v8, v9, v3, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    invoke-static {v11, v3}, Ljava/lang/Math;->max(II)I

    move-result v11

    :cond_12
    if-lez v4, :cond_15

    if-eqz p3, :cond_13

    const/4 v1, 0x1

    if-ne v14, v1, :cond_13

    const/4 v1, 0x0

    goto :goto_9

    :cond_13
    const/4 v1, 0x1

    :goto_9
    if-eqz v1, :cond_14

    const/16 v1, 0x8

    invoke-virtual {v10, v8, v9, v4, v1}, Lp/d;->g(Lp/h;Lp/h;II)V

    goto :goto_a

    :cond_14
    const/16 v1, 0x8

    :goto_a
    invoke-static {v11, v4}, Ljava/lang/Math;->min(II)I

    move-result v11

    goto :goto_b

    :cond_15
    const/16 v1, 0x8

    :goto_b
    const/4 v12, 0x1

    if-ne v14, v12, :cond_17

    if-eqz p3, :cond_16

    invoke-virtual {v10, v8, v9, v11, v1}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    goto :goto_c

    :cond_16
    const/4 v5, 0x5

    invoke-virtual {v10, v8, v9, v11, v5}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    invoke-virtual {v10, v8, v9, v11, v1}, Lp/d;->g(Lp/h;Lp/h;II)V

    :goto_c
    move/from16 v11, p5

    move v12, v3

    goto :goto_f

    :cond_17
    const/4 v1, 0x2

    if-ne v14, v1, :cond_1a

    .line 5
    iget-object v1, v13, Lq/c;->e:Lq/c$a;

    .line 6
    sget-object v11, Lq/c$a;->g:Lq/c$a;

    if-eq v1, v11, :cond_19

    if-ne v1, v5, :cond_18

    goto :goto_d

    :cond_18
    iget-object v1, v0, Lq/d;->P:Lq/d;

    sget-object v5, Lq/c$a;->f:Lq/c$a;

    invoke-virtual {v1, v5}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v1

    invoke-virtual {v10, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v1

    iget-object v5, v0, Lq/d;->P:Lq/d;

    sget-object v11, Lq/c$a;->h:Lq/c$a;

    invoke-virtual {v5, v11}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v5

    goto :goto_e

    :cond_19
    :goto_d
    iget-object v1, v0, Lq/d;->P:Lq/d;

    invoke-virtual {v1, v11}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v1

    invoke-virtual {v10, v1}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v1

    iget-object v11, v0, Lq/d;->P:Lq/d;

    invoke-virtual {v11, v5}, Lq/d;->i(Lq/c$a;)Lq/c;

    move-result-object v5

    :goto_e
    invoke-virtual {v10, v5}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    move-result-object v5

    move-object/from16 v20, v1

    move-object/from16 v19, v5

    invoke-virtual/range {p1 .. p1}, Lp/d;->m()Lp/b;

    move-result-object v1

    move-object/from16 v16, v1

    move-object/from16 v17, v8

    move-object/from16 v18, v9

    move/from16 v21, p26

    invoke-virtual/range {v16 .. v21}, Lp/b;->d(Lp/h;Lp/h;Lp/h;Lp/h;F)Lp/b;

    invoke-virtual {v10, v1}, Lp/d;->c(Lp/b;)V

    goto/16 :goto_8

    :cond_1a
    move v12, v3

    const/4 v11, 0x1

    :goto_f
    if-eqz p27, :cond_50

    if-eqz p19, :cond_1b

    move-object/from16 v1, p7

    move-object v6, v8

    move-object v5, v9

    move/from16 p5, v11

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/16 v12, 0x8

    move-object/from16 v11, p6

    goto/16 :goto_2b

    :cond_1b
    if-nez v22, :cond_1c

    if-nez v23, :cond_1c

    if-nez v26, :cond_1c

    goto :goto_10

    :cond_1c
    if-eqz v22, :cond_1d

    if-nez v23, :cond_1d

    :goto_10
    move-object v6, v8

    move/from16 p5, v11

    move-object/from16 v2, v24

    goto/16 :goto_28

    :cond_1d
    if-nez v22, :cond_1e

    if-eqz v23, :cond_1e

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v1

    neg-int v1, v1

    move-object/from16 v5, v24

    const/16 v2, 0x8

    invoke-virtual {v10, v8, v5, v1, v2}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    if-eqz p3, :cond_4c

    move-object/from16 v3, p6

    const/4 v1, 0x5

    const/4 v2, 0x0

    invoke-virtual {v10, v9, v3, v2, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto/16 :goto_27

    :cond_1e
    move-object/from16 v3, p6

    move-object/from16 v5, v24

    const/4 v1, -0x1

    if-eqz v22, :cond_4c

    if-eqz v23, :cond_4c

    iget-object v2, v13, Lq/c;->f:Lq/c;

    iget-object v2, v2, Lq/c;->d:Lq/d;

    move-object/from16 v6, p11

    iget-object v1, v6, Lq/c;->f:Lq/c;

    iget-object v1, v1, Lq/c;->d:Lq/d;

    .line 7
    iget-object v13, v0, Lq/d;->P:Lq/d;

    const/16 v17, 0x6

    if-eqz v16, :cond_31

    if-nez v14, :cond_23

    if-nez v4, :cond_20

    if-nez v12, :cond_20

    .line 8
    iget-boolean v4, v7, Lp/h;->f:Z

    if-eqz v4, :cond_1f

    iget-boolean v4, v5, Lp/h;->f:Z

    if-eqz v4, :cond_1f

    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v1

    const/16 v4, 0x8

    invoke-virtual {v10, v9, v7, v1, v4}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v1

    neg-int v1, v1

    invoke-virtual {v10, v8, v5, v1, v4}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    return-void

    :cond_1f
    const/16 v4, 0x8

    const/16 v18, 0x8

    const/16 v19, 0x8

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    goto :goto_11

    :cond_20
    const/16 v4, 0x8

    const/16 v18, 0x5

    const/16 v19, 0x5

    const/16 v20, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x1

    :goto_11
    instance-of v4, v2, Lq/a;

    if-nez v4, :cond_22

    instance-of v4, v1, Lq/a;

    if-eqz v4, :cond_21

    goto :goto_12

    :cond_21
    move/from16 v24, v21

    move/from16 v23, v22

    const/4 v4, 0x6

    const/4 v15, 0x5

    move/from16 v21, v18

    move/from16 v22, v20

    const/16 v18, 0x8

    move/from16 v20, v19

    move/from16 v19, v14

    goto :goto_13

    :cond_22
    :goto_12
    move/from16 v19, v14

    move/from16 v24, v21

    move/from16 v23, v22

    const/4 v4, 0x6

    const/4 v15, 0x5

    move-object/from16 v14, p7

    move/from16 v21, v18

    move/from16 v22, v20

    const/16 v18, 0x8

    const/16 v20, 0x4

    goto/16 :goto_1d

    :cond_23
    const/4 v15, 0x1

    const/16 v18, 0x8

    if-ne v14, v15, :cond_24

    move/from16 v19, v14

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v20, 0x4

    const/16 v21, 0x8

    const/16 v22, 0x1

    const/16 v23, 0x1

    const/16 v24, 0x0

    :goto_13
    move-object/from16 v14, p7

    goto/16 :goto_1d

    :cond_24
    const/4 v15, 0x3

    if-ne v14, v15, :cond_30

    iget v15, v0, Lq/d;->u:I

    move/from16 v19, v14

    const/4 v14, -0x1

    if-ne v15, v14, :cond_27

    move-object/from16 v14, p7

    if-eqz p20, :cond_26

    if-eqz p3, :cond_25

    const/4 v4, 0x5

    goto :goto_14

    :cond_25
    const/4 v4, 0x4

    goto :goto_14

    :cond_26
    const/16 v4, 0x8

    :goto_14
    const/4 v15, 0x5

    const/16 v20, 0x5

    const/16 v21, 0x8

    :goto_15
    const/16 v22, 0x1

    const/16 v23, 0x1

    const/16 v24, 0x1

    goto/16 :goto_1d

    :cond_27
    if-eqz p17, :cond_2b

    move/from16 v14, p23

    const/4 v15, 0x2

    if-eq v14, v15, :cond_29

    const/4 v4, 0x1

    if-ne v14, v4, :cond_28

    goto :goto_16

    :cond_28
    const/4 v4, 0x0

    goto :goto_17

    :cond_29
    :goto_16
    const/4 v4, 0x1

    :goto_17
    if-nez v4, :cond_2a

    const/16 v4, 0x8

    const/4 v14, 0x5

    goto :goto_18

    :cond_2a
    const/4 v4, 0x5

    const/4 v14, 0x4

    :goto_18
    move/from16 v21, v4

    move/from16 v20, v14

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v22, 0x1

    const/16 v23, 0x1

    const/16 v24, 0x1

    goto :goto_13

    :cond_2b
    if-lez v4, :cond_2c

    move-object/from16 v14, p7

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v20, 0x5

    :goto_19
    const/16 v21, 0x5

    goto :goto_15

    :cond_2c
    if-nez v4, :cond_2f

    if-nez v12, :cond_2f

    if-nez p20, :cond_2d

    move-object/from16 v14, p7

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v20, 0x8

    goto :goto_19

    :cond_2d
    if-eq v2, v13, :cond_2e

    if-eq v1, v13, :cond_2e

    const/4 v4, 0x4

    goto :goto_1a

    :cond_2e
    const/4 v4, 0x5

    :goto_1a
    move-object/from16 v14, p7

    move/from16 v21, v4

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v20, 0x4

    goto :goto_15

    :cond_2f
    move-object/from16 v14, p7

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v20, 0x4

    goto :goto_19

    :cond_30
    move/from16 v19, v14

    move-object/from16 v14, p7

    const/4 v4, 0x6

    const/4 v15, 0x5

    const/16 v20, 0x4

    const/16 v21, 0x5

    const/16 v22, 0x0

    const/16 v23, 0x0

    goto :goto_1c

    :cond_31
    move/from16 v19, v14

    const/16 v18, 0x8

    iget-boolean v4, v7, Lp/h;->f:Z

    if-eqz v4, :cond_34

    iget-boolean v4, v5, Lp/h;->f:Z

    if-eqz v4, :cond_34

    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v1

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v2

    const/16 v3, 0x8

    move-object/from16 p17, p1

    move-object/from16 p18, v9

    move-object/from16 p19, v7

    move/from16 p20, v1

    move/from16 p21, p16

    move-object/from16 p22, v5

    move-object/from16 p23, v8

    move/from16 p24, v2

    move/from16 p25, v3

    invoke-virtual/range {p17 .. p25}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    if-eqz p3, :cond_33

    if-eqz v11, :cond_33

    iget-object v1, v6, Lq/c;->f:Lq/c;

    if-eqz v1, :cond_32

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v11

    move-object/from16 v14, p7

    goto :goto_1b

    :cond_32
    move-object/from16 v14, p7

    const/4 v11, 0x0

    :goto_1b
    if-eq v5, v14, :cond_33

    const/4 v15, 0x5

    invoke-virtual {v10, v14, v8, v11, v15}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_33
    return-void

    :cond_34
    move-object/from16 v14, p7

    const/4 v15, 0x5

    const/4 v4, 0x6

    const/16 v20, 0x4

    const/16 v21, 0x5

    const/16 v22, 0x1

    const/16 v23, 0x1

    :goto_1c
    const/16 v24, 0x0

    :goto_1d
    if-eqz v22, :cond_35

    if-ne v7, v5, :cond_35

    if-eq v2, v13, :cond_35

    const/16 v22, 0x0

    const/16 v25, 0x0

    goto :goto_1e

    :cond_35
    move/from16 v25, v22

    const/16 v22, 0x1

    :goto_1e
    if-eqz v23, :cond_37

    if-nez v16, :cond_36

    if-nez p18, :cond_36

    if-nez p20, :cond_36

    if-ne v7, v3, :cond_36

    if-ne v5, v14, :cond_36

    const/16 v21, 0x0

    const/16 v22, 0x8

    const/16 v23, 0x8

    const/16 v26, 0x0

    goto :goto_1f

    :cond_36
    move/from16 v23, v21

    move/from16 v26, v22

    move/from16 v21, p3

    move/from16 v22, v4

    :goto_1f
    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v4

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v27

    move-object v15, v1

    const/4 v14, 0x3

    move-object/from16 v1, p1

    move-object v14, v2

    move-object v2, v9

    move/from16 p5, v11

    move-object v11, v3

    move-object v3, v7

    move-object/from16 v28, v5

    move/from16 v5, p16

    move/from16 p8, v12

    const/16 v12, 0x8

    move-object/from16 v6, v28

    move-object/from16 v29, v7

    move-object v7, v8

    move-object/from16 v30, v8

    move/from16 v8, v27

    move-object/from16 v31, v9

    move/from16 v9, v22

    invoke-virtual/range {v1 .. v9}, Lp/d;->b(Lp/h;Lp/h;IFLp/h;Lp/h;II)V

    move/from16 v22, v26

    goto :goto_20

    :cond_37
    move-object v15, v1

    move-object v14, v2

    move-object/from16 v28, v5

    move-object/from16 v29, v7

    move-object/from16 v30, v8

    move-object/from16 v31, v9

    move/from16 p5, v11

    move/from16 p8, v12

    const/16 v12, 0x8

    move-object v11, v3

    move/from16 v23, v21

    move/from16 v21, p3

    :goto_20
    iget v1, v0, Lq/d;->c0:I

    if-ne v1, v12, :cond_38

    invoke-virtual/range {p11 .. p11}, Lq/c;->f()Z

    move-result v1

    if-nez v1, :cond_38

    return-void

    :cond_38
    move-object/from16 v2, v28

    move-object/from16 v1, v29

    if-eqz v25, :cond_3b

    if-eqz v21, :cond_3a

    if-eq v1, v2, :cond_3a

    if-nez v16, :cond_3a

    instance-of v3, v14, Lq/a;

    if-nez v3, :cond_39

    instance-of v3, v15, Lq/a;

    if-eqz v3, :cond_3a

    :cond_39
    const/4 v3, 0x6

    goto :goto_21

    :cond_3a
    move/from16 v3, v23

    :goto_21
    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v4

    move-object/from16 v5, v31

    invoke-virtual {v10, v5, v1, v4, v3}, Lp/d;->f(Lp/h;Lp/h;II)V

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v4

    neg-int v4, v4

    move-object/from16 v6, v30

    invoke-virtual {v10, v6, v2, v4, v3}, Lp/d;->g(Lp/h;Lp/h;II)V

    move/from16 v23, v3

    goto :goto_22

    :cond_3b
    move-object/from16 v6, v30

    move-object/from16 v5, v31

    :goto_22
    if-eqz v21, :cond_3c

    if-eqz p21, :cond_3c

    instance-of v3, v14, Lq/a;

    if-nez v3, :cond_3c

    instance-of v3, v15, Lq/a;

    if-nez v3, :cond_3c

    const/4 v3, 0x6

    const/4 v4, 0x6

    const/16 v22, 0x1

    goto :goto_23

    :cond_3c
    move/from16 v3, v20

    move/from16 v4, v23

    :goto_23
    if-eqz v22, :cond_48

    if-eqz v24, :cond_45

    if-eqz p20, :cond_3d

    if-eqz p4, :cond_45

    :cond_3d
    if-eq v14, v13, :cond_3f

    if-ne v15, v13, :cond_3e

    goto :goto_24

    :cond_3e
    move/from16 v17, v3

    :cond_3f
    :goto_24
    instance-of v7, v14, Lq/f;

    if-nez v7, :cond_40

    instance-of v7, v15, Lq/f;

    if-eqz v7, :cond_41

    :cond_40
    const/16 v17, 0x5

    :cond_41
    instance-of v7, v14, Lq/a;

    if-nez v7, :cond_42

    instance-of v7, v15, Lq/a;

    if-eqz v7, :cond_43

    :cond_42
    const/16 v17, 0x5

    :cond_43
    if-eqz p20, :cond_44

    const/4 v7, 0x5

    goto :goto_25

    :cond_44
    move/from16 v7, v17

    :goto_25
    invoke-static {v7, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    :cond_45
    if-eqz v21, :cond_47

    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    if-eqz p17, :cond_47

    if-nez p20, :cond_47

    if-eq v14, v13, :cond_46

    if-ne v15, v13, :cond_47

    :cond_46
    const/4 v3, 0x4

    :cond_47
    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v4

    invoke-virtual {v10, v5, v1, v4, v3}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v4

    neg-int v4, v4

    invoke-virtual {v10, v6, v2, v4, v3}, Lp/d;->d(Lp/h;Lp/h;II)Lp/b;

    :cond_48
    if-eqz v21, :cond_4a

    if-ne v11, v1, :cond_49

    invoke-virtual/range {p10 .. p10}, Lq/c;->d()I

    move-result v3

    goto :goto_26

    :cond_49
    const/4 v3, 0x0

    :goto_26
    if-eq v1, v11, :cond_4a

    const/4 v1, 0x5

    invoke-virtual {v10, v5, v11, v3, v1}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_4a
    if-eqz v21, :cond_4d

    if-eqz v16, :cond_4d

    if-nez p14, :cond_4d

    if-nez p8, :cond_4d

    if-eqz v16, :cond_4b

    move/from16 v14, v19

    const/4 v1, 0x3

    if-ne v14, v1, :cond_4b

    const/4 v1, 0x0

    invoke-virtual {v10, v6, v5, v1, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_29

    :cond_4b
    const/4 v1, 0x0

    const/4 v3, 0x5

    invoke-virtual {v10, v6, v5, v1, v3}, Lp/d;->f(Lp/h;Lp/h;II)V

    goto :goto_29

    :cond_4c
    :goto_27
    move-object v2, v5

    move-object v6, v8

    move/from16 p5, v11

    :goto_28
    move/from16 v21, p3

    :cond_4d
    :goto_29
    if-eqz v21, :cond_4f

    if-eqz p5, :cond_4f

    move-object/from16 v1, p11

    iget-object v3, v1, Lq/c;->f:Lq/c;

    if-eqz v3, :cond_4e

    invoke-virtual/range {p11 .. p11}, Lq/c;->d()I

    move-result v11

    move-object/from16 v1, p7

    goto :goto_2a

    :cond_4e
    move-object/from16 v1, p7

    const/4 v11, 0x0

    :goto_2a
    if-eq v2, v1, :cond_4f

    const/4 v2, 0x5

    invoke-virtual {v10, v1, v6, v11, v2}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_4f
    return-void

    :cond_50
    move-object/from16 v1, p7

    move-object v6, v8

    move-object v5, v9

    move/from16 p5, v11

    const/4 v3, 0x3

    const/16 v12, 0x8

    move-object/from16 v11, p6

    const/4 v4, 0x2

    :goto_2b
    if-ge v2, v4, :cond_55

    if-eqz p3, :cond_55

    if-eqz p5, :cond_55

    const/4 v2, 0x0

    invoke-virtual {v10, v5, v11, v2, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    if-nez p2, :cond_52

    iget-object v2, v0, Lq/d;->H:Lq/c;

    iget-object v2, v2, Lq/c;->f:Lq/c;

    if-nez v2, :cond_51

    goto :goto_2c

    :cond_51
    const/4 v2, 0x0

    goto :goto_2d

    :cond_52
    :goto_2c
    const/4 v2, 0x1

    :goto_2d
    if-nez p2, :cond_54

    iget-object v4, v0, Lq/d;->H:Lq/c;

    iget-object v4, v4, Lq/c;->f:Lq/c;

    if-eqz v4, :cond_54

    iget-object v2, v4, Lq/c;->d:Lq/d;

    iget v4, v2, Lq/d;->S:F

    const/4 v5, 0x0

    cmpl-float v4, v4, v5

    if-eqz v4, :cond_53

    iget-object v2, v2, Lq/d;->O:[I

    const/4 v4, 0x0

    aget v5, v2, v4

    if-ne v5, v3, :cond_53

    const/4 v4, 0x1

    aget v2, v2, v4

    if-ne v2, v3, :cond_53

    const/4 v11, 0x1

    goto :goto_2e

    :cond_53
    const/4 v11, 0x0

    goto :goto_2e

    :cond_54
    move v11, v2

    :goto_2e
    if-eqz v11, :cond_55

    const/4 v2, 0x0

    invoke-virtual {v10, v1, v6, v2, v12}, Lp/d;->f(Lp/h;Lp/h;II)V

    :cond_55
    return-void

    :cond_56
    const/4 v1, 0x0

    throw v1
.end method

.method public g(Lp/d;)V
    .locals 1

    iget-object v0, p0, Lq/d;->D:Lq/c;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    iget-object v0, p0, Lq/d;->E:Lq/c;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    iget-object v0, p0, Lq/d;->F:Lq/c;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    iget-object v0, p0, Lq/d;->G:Lq/c;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    iget v0, p0, Lq/d;->W:I

    if-lez v0, :cond_0

    iget-object v0, p0, Lq/d;->H:Lq/c;

    invoke-virtual {p1, v0}, Lp/d;->l(Ljava/lang/Object;)Lp/h;

    :cond_0
    return-void
.end method

.method public h()V
    .locals 1

    iget-object v0, p0, Lq/d;->d:Lr/l;

    if-nez v0, :cond_0

    new-instance v0, Lr/l;

    invoke-direct {v0, p0}, Lr/l;-><init>(Lq/d;)V

    iput-object v0, p0, Lq/d;->d:Lr/l;

    :cond_0
    iget-object v0, p0, Lq/d;->e:Lr/n;

    if-nez v0, :cond_1

    new-instance v0, Lr/n;

    invoke-direct {v0, p0}, Lr/n;-><init>(Lq/d;)V

    iput-object v0, p0, Lq/d;->e:Lr/n;

    :cond_1
    return-void
.end method

.method public i(Lq/c$a;)Lq/c;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/AssertionError;

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :pswitch_0
    iget-object p1, p0, Lq/d;->J:Lq/c;

    return-object p1

    :pswitch_1
    iget-object p1, p0, Lq/d;->I:Lq/c;

    return-object p1

    :pswitch_2
    iget-object p1, p0, Lq/d;->K:Lq/c;

    return-object p1

    :pswitch_3
    iget-object p1, p0, Lq/d;->H:Lq/c;

    return-object p1

    :pswitch_4
    iget-object p1, p0, Lq/d;->G:Lq/c;

    return-object p1

    :pswitch_5
    iget-object p1, p0, Lq/d;->F:Lq/c;

    return-object p1

    :pswitch_6
    iget-object p1, p0, Lq/d;->E:Lq/c;

    return-object p1

    :pswitch_7
    iget-object p1, p0, Lq/d;->D:Lq/c;

    return-object p1

    :pswitch_8
    const/4 p1, 0x0

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public j()I
    .locals 2

    invoke-virtual {p0}, Lq/d;->t()I

    move-result v0

    iget v1, p0, Lq/d;->R:I

    add-int/2addr v0, v1

    return v0
.end method

.method public k(I)I
    .locals 1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lq/d;->m()I

    move-result p1

    return p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    invoke-virtual {p0}, Lq/d;->q()I

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public l()I
    .locals 2

    iget v0, p0, Lq/d;->c0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, Lq/d;->R:I

    return v0
.end method

.method public m()I
    .locals 2

    iget-object v0, p0, Lq/d;->O:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method

.method public n(I)Lq/d;
    .locals 2

    if-nez p1, :cond_0

    iget-object p1, p0, Lq/d;->F:Lq/c;

    iget-object v0, p1, Lq/c;->f:Lq/c;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-ne v1, p1, :cond_1

    iget-object p1, v0, Lq/c;->d:Lq/d;

    return-object p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lq/d;->G:Lq/c;

    iget-object v0, p1, Lq/c;->f:Lq/c;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-ne v1, p1, :cond_1

    iget-object p1, v0, Lq/c;->d:Lq/d;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public o(I)Lq/d;
    .locals 2

    if-nez p1, :cond_0

    iget-object p1, p0, Lq/d;->D:Lq/c;

    iget-object v0, p1, Lq/c;->f:Lq/c;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-ne v1, p1, :cond_1

    iget-object p1, v0, Lq/c;->d:Lq/d;

    return-object p1

    :cond_0
    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lq/d;->E:Lq/c;

    iget-object v0, p1, Lq/c;->f:Lq/c;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-ne v1, p1, :cond_1

    iget-object p1, v0, Lq/c;->d:Lq/d;

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public p()I
    .locals 2

    invoke-virtual {p0}, Lq/d;->s()I

    move-result v0

    iget v1, p0, Lq/d;->Q:I

    add-int/2addr v0, v1

    return v0
.end method

.method public q()I
    .locals 2

    iget-object v0, p0, Lq/d;->O:[I

    const/4 v1, 0x1

    aget v0, v0, v1

    return v0
.end method

.method public r()I
    .locals 2

    iget v0, p0, Lq/d;->c0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, Lq/d;->Q:I

    return v0
.end method

.method public s()I
    .locals 2

    iget-object v0, p0, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lq/e;

    if-eqz v1, :cond_0

    check-cast v0, Lq/e;

    iget v0, v0, Lq/e;->r0:I

    iget v1, p0, Lq/d;->U:I

    add-int/2addr v0, v1

    return v0

    :cond_0
    iget v0, p0, Lq/d;->U:I

    return v0
.end method

.method public t()I
    .locals 2

    iget-object v0, p0, Lq/d;->P:Lq/d;

    if-eqz v0, :cond_0

    instance-of v1, v0, Lq/e;

    if-eqz v1, :cond_0

    check-cast v0, Lq/e;

    iget v0, v0, Lq/e;->s0:I

    iget v1, p0, Lq/d;->V:I

    add-int/2addr v0, v1

    return v0

    :cond_0
    iget v0, p0, Lq/d;->V:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    const-string v0, ""

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lq/d;->d0:Ljava/lang/String;

    if-eqz v2, :cond_0

    const-string v0, "id: "

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v2, p0, Lq/d;->d0:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "("

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lq/d;->U:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lq/d;->V:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ") - ("

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lq/d;->Q:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " x "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p0, Lq/d;->R:I

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(I)Z
    .locals 4

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez p1, :cond_3

    iget-object p1, p0, Lq/d;->D:Lq/c;

    iget-object p1, p1, Lq/c;->f:Lq/c;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v3, p0, Lq/d;->F:Lq/c;

    iget-object v3, v3, Lq/c;->f:Lq/c;

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    add-int/2addr p1, v3

    if-ge p1, v0, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    return v1

    :cond_3
    iget-object p1, p0, Lq/d;->E:Lq/c;

    iget-object p1, p1, Lq/c;->f:Lq/c;

    if-eqz p1, :cond_4

    const/4 p1, 0x1

    goto :goto_3

    :cond_4
    const/4 p1, 0x0

    :goto_3
    iget-object v3, p0, Lq/d;->G:Lq/c;

    iget-object v3, v3, Lq/c;->f:Lq/c;

    if-eqz v3, :cond_5

    const/4 v3, 0x1

    goto :goto_4

    :cond_5
    const/4 v3, 0x0

    :goto_4
    add-int/2addr p1, v3

    iget-object v3, p0, Lq/d;->H:Lq/c;

    iget-object v3, v3, Lq/c;->f:Lq/c;

    if-eqz v3, :cond_6

    const/4 v3, 0x1

    goto :goto_5

    :cond_6
    const/4 v3, 0x0

    :goto_5
    add-int/2addr p1, v3

    if-ge p1, v0, :cond_7

    goto :goto_6

    :cond_7
    const/4 v1, 0x0

    :goto_6
    return v1
.end method

.method public final v(I)Z
    .locals 4

    mul-int/lit8 p1, p1, 0x2

    iget-object v0, p0, Lq/d;->L:[Lq/c;

    aget-object v1, v0, p1

    iget-object v1, v1, Lq/c;->f:Lq/c;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    aget-object v1, v0, p1

    iget-object v1, v1, Lq/c;->f:Lq/c;

    iget-object v1, v1, Lq/c;->f:Lq/c;

    aget-object v3, v0, p1

    if-eq v1, v3, :cond_0

    add-int/2addr p1, v2

    aget-object v1, v0, p1

    iget-object v1, v1, Lq/c;->f:Lq/c;

    if-eqz v1, :cond_0

    aget-object v1, v0, p1

    iget-object v1, v1, Lq/c;->f:Lq/c;

    iget-object v1, v1, Lq/c;->f:Lq/c;

    aget-object p1, v0, p1

    if-ne v1, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    return v2
.end method

.method public w()Z
    .locals 2

    iget-object v0, p0, Lq/d;->D:Lq/c;

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lq/c;->f:Lq/c;

    if-eq v1, v0, :cond_1

    :cond_0
    iget-object v0, p0, Lq/d;->F:Lq/c;

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-eqz v1, :cond_2

    iget-object v1, v1, Lq/c;->f:Lq/c;

    if-ne v1, v0, :cond_2

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public x()Z
    .locals 2

    iget-object v0, p0, Lq/d;->E:Lq/c;

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-eqz v1, :cond_0

    iget-object v1, v1, Lq/c;->f:Lq/c;

    if-eq v1, v0, :cond_1

    :cond_0
    iget-object v0, p0, Lq/d;->G:Lq/c;

    iget-object v1, v0, Lq/c;->f:Lq/c;

    if-eqz v1, :cond_2

    iget-object v1, v1, Lq/c;->f:Lq/c;

    if-ne v1, v0, :cond_2

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public y()Z
    .locals 2

    iget-boolean v0, p0, Lq/d;->g:Z

    if-eqz v0, :cond_0

    iget v0, p0, Lq/d;->c0:I

    const/16 v1, 0x8

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public z()Z
    .locals 1

    iget-boolean v0, p0, Lq/d;->h:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lq/d;->D:Lq/c;

    .line 1
    iget-boolean v0, v0, Lq/c;->c:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lq/d;->F:Lq/c;

    .line 3
    iget-boolean v0, v0, Lq/c;->c:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method
