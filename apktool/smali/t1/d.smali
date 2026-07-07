.class public Lt1/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:Z

.field public E:Z

.field public f:I

.field public g:F

.field public h:Ld1/j;

.field public i:Lx0/f;

.field public j:Landroid/graphics/drawable/Drawable;

.field public k:I

.field public l:Landroid/graphics/drawable/Drawable;

.field public m:I

.field public n:Z

.field public o:I

.field public p:I

.field public q:La1/h;

.field public r:Z

.field public s:Z

.field public t:Landroid/graphics/drawable/Drawable;

.field public u:I

.field public v:La1/j;

.field public w:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "La1/m<",
            "*>;>;"
        }
    .end annotation
.end field

.field public x:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public y:Z

.field public z:Landroid/content/res/Resources$Theme;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, Lt1/d;->g:F

    sget-object v0, Ld1/j;->c:Ld1/j;

    iput-object v0, p0, Lt1/d;->h:Ld1/j;

    sget-object v0, Lx0/f;->h:Lx0/f;

    iput-object v0, p0, Lt1/d;->i:Lx0/f;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lt1/d;->n:Z

    const/4 v1, -0x1

    iput v1, p0, Lt1/d;->o:I

    iput v1, p0, Lt1/d;->p:I

    sget-object v1, Lw1/a;->b:Lw1/a;

    iput-object v1, p0, Lt1/d;->q:La1/h;

    iput-boolean v0, p0, Lt1/d;->s:Z

    new-instance v1, La1/j;

    invoke-direct {v1}, La1/j;-><init>()V

    iput-object v1, p0, Lt1/d;->v:La1/j;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lt1/d;->w:Ljava/util/Map;

    const-class v1, Ljava/lang/Object;

    iput-object v1, p0, Lt1/d;->x:Ljava/lang/Class;

    iput-boolean v0, p0, Lt1/d;->D:Z

    return-void
.end method

.method public static f(II)Z
    .locals 0

    and-int/2addr p0, p1

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method public a(Lt1/d;)Lt1/d;
    .locals 2

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt1/d;->a(Lt1/d;)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    iget v0, p1, Lt1/d;->f:I

    const/4 v1, 0x2

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p1, Lt1/d;->g:F

    iput v0, p0, Lt1/d;->g:F

    :cond_1
    iget v0, p1, Lt1/d;->f:I

    const/high16 v1, 0x40000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, p1, Lt1/d;->B:Z

    iput-boolean v0, p0, Lt1/d;->B:Z

    :cond_2
    iget v0, p1, Lt1/d;->f:I

    const/high16 v1, 0x100000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p1, Lt1/d;->E:Z

    iput-boolean v0, p0, Lt1/d;->E:Z

    :cond_3
    iget v0, p1, Lt1/d;->f:I

    const/4 v1, 0x4

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p1, Lt1/d;->h:Ld1/j;

    iput-object v0, p0, Lt1/d;->h:Ld1/j;

    :cond_4
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x8

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p1, Lt1/d;->i:Lx0/f;

    iput-object v0, p0, Lt1/d;->i:Lx0/f;

    :cond_5
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x10

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p1, Lt1/d;->j:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lt1/d;->j:Landroid/graphics/drawable/Drawable;

    :cond_6
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x20

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_7

    iget v0, p1, Lt1/d;->k:I

    iput v0, p0, Lt1/d;->k:I

    :cond_7
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x40

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_8

    iget-object v0, p1, Lt1/d;->l:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lt1/d;->l:Landroid/graphics/drawable/Drawable;

    :cond_8
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x80

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_9

    iget v0, p1, Lt1/d;->m:I

    iput v0, p0, Lt1/d;->m:I

    :cond_9
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x100

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_a

    iget-boolean v0, p1, Lt1/d;->n:Z

    iput-boolean v0, p0, Lt1/d;->n:Z

    :cond_a
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x200

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_b

    iget v0, p1, Lt1/d;->p:I

    iput v0, p0, Lt1/d;->p:I

    iget v0, p1, Lt1/d;->o:I

    iput v0, p0, Lt1/d;->o:I

    :cond_b
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x400

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_c

    iget-object v0, p1, Lt1/d;->q:La1/h;

    iput-object v0, p0, Lt1/d;->q:La1/h;

    :cond_c
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x1000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p1, Lt1/d;->x:Ljava/lang/Class;

    iput-object v0, p0, Lt1/d;->x:Ljava/lang/Class;

    :cond_d
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x2000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_e

    iget-object v0, p1, Lt1/d;->t:Landroid/graphics/drawable/Drawable;

    iput-object v0, p0, Lt1/d;->t:Landroid/graphics/drawable/Drawable;

    :cond_e
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x4000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_f

    iget v0, p1, Lt1/d;->u:I

    iput v0, p0, Lt1/d;->u:I

    :cond_f
    iget v0, p1, Lt1/d;->f:I

    const v1, 0x8000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_10

    iget-object v0, p1, Lt1/d;->z:Landroid/content/res/Resources$Theme;

    iput-object v0, p0, Lt1/d;->z:Landroid/content/res/Resources$Theme;

    :cond_10
    iget v0, p1, Lt1/d;->f:I

    const/high16 v1, 0x10000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_11

    iget-boolean v0, p1, Lt1/d;->s:Z

    iput-boolean v0, p0, Lt1/d;->s:Z

    :cond_11
    iget v0, p1, Lt1/d;->f:I

    const/high16 v1, 0x20000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_12

    iget-boolean v0, p1, Lt1/d;->r:Z

    iput-boolean v0, p0, Lt1/d;->r:Z

    :cond_12
    iget v0, p1, Lt1/d;->f:I

    const/16 v1, 0x800

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_13

    iget-object v0, p0, Lt1/d;->w:Ljava/util/Map;

    iget-object v1, p1, Lt1/d;->w:Ljava/util/Map;

    invoke-interface {v0, v1}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    iget-boolean v0, p1, Lt1/d;->D:Z

    iput-boolean v0, p0, Lt1/d;->D:Z

    :cond_13
    iget v0, p1, Lt1/d;->f:I

    const/high16 v1, 0x80000

    invoke-static {v0, v1}, Lt1/d;->f(II)Z

    move-result v0

    if-eqz v0, :cond_14

    iget-boolean v0, p1, Lt1/d;->C:Z

    iput-boolean v0, p0, Lt1/d;->C:Z

    :cond_14
    iget-boolean v0, p0, Lt1/d;->s:Z

    if-nez v0, :cond_15

    iget-object v0, p0, Lt1/d;->w:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iget v0, p0, Lt1/d;->f:I

    and-int/lit16 v0, v0, -0x801

    iput v0, p0, Lt1/d;->f:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Lt1/d;->r:Z

    const v1, -0x20001

    and-int/2addr v0, v1

    iput v0, p0, Lt1/d;->f:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lt1/d;->D:Z

    :cond_15
    iget v0, p0, Lt1/d;->f:I

    iget v1, p1, Lt1/d;->f:I

    or-int/2addr v0, v1

    iput v0, p0, Lt1/d;->f:I

    iget-object v0, p0, Lt1/d;->v:La1/j;

    iget-object p1, p1, Lt1/d;->v:La1/j;

    invoke-virtual {v0, p1}, La1/j;->d(La1/j;)V

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public b()Lt1/d;
    .locals 2

    iget-boolean v0, p0, Lt1/d;->y:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You cannot auto lock an already locked options object, try clone() first"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lt1/d;->A:Z

    .line 1
    iput-boolean v0, p0, Lt1/d;->y:Z

    return-object p0
.end method

.method public c()Lt1/d;
    .locals 3

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lt1/d;

    new-instance v1, La1/j;

    invoke-direct {v1}, La1/j;-><init>()V

    iput-object v1, v0, Lt1/d;->v:La1/j;

    iget-object v2, p0, Lt1/d;->v:La1/j;

    invoke-virtual {v1, v2}, La1/j;->d(La1/j;)V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, v0, Lt1/d;->w:Ljava/util/Map;

    iget-object v2, p0, Lt1/d;->w:Ljava/util/Map;

    invoke-interface {v1, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, Lt1/d;->y:Z

    iput-boolean v1, v0, Lt1/d;->A:Z
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    return-object v0
.end method

.method public d(Ljava/lang/Class;)Lt1/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lt1/d;"
        }
    .end annotation

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt1/d;->d(Ljava/lang/Class;)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lt1/d;->x:Ljava/lang/Class;

    iget p1, p0, Lt1/d;->f:I

    or-int/lit16 p1, p1, 0x1000

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public e(Ld1/j;)Lt1/d;
    .locals 1

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt1/d;->e(Ld1/j;)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lt1/d;->h:Ld1/j;

    iget p1, p0, Lt1/d;->f:I

    or-int/lit8 p1, p1, 0x4

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lt1/d;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lt1/d;

    iget v0, p1, Lt1/d;->g:F

    iget v2, p0, Lt1/d;->g:F

    invoke-static {v0, v2}, Ljava/lang/Float;->compare(FF)I

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lt1/d;->k:I

    iget v2, p1, Lt1/d;->k:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lt1/d;->j:Landroid/graphics/drawable/Drawable;

    iget-object v2, p1, Lt1/d;->j:Landroid/graphics/drawable/Drawable;

    invoke-static {v0, v2}, Lx1/h;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lt1/d;->m:I

    iget v2, p1, Lt1/d;->m:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lt1/d;->l:Landroid/graphics/drawable/Drawable;

    iget-object v2, p1, Lt1/d;->l:Landroid/graphics/drawable/Drawable;

    invoke-static {v0, v2}, Lx1/h;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lt1/d;->u:I

    iget v2, p1, Lt1/d;->u:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lt1/d;->t:Landroid/graphics/drawable/Drawable;

    iget-object v2, p1, Lt1/d;->t:Landroid/graphics/drawable/Drawable;

    invoke-static {v0, v2}, Lx1/h;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lt1/d;->n:Z

    iget-boolean v2, p1, Lt1/d;->n:Z

    if-ne v0, v2, :cond_0

    iget v0, p0, Lt1/d;->o:I

    iget v2, p1, Lt1/d;->o:I

    if-ne v0, v2, :cond_0

    iget v0, p0, Lt1/d;->p:I

    iget v2, p1, Lt1/d;->p:I

    if-ne v0, v2, :cond_0

    iget-boolean v0, p0, Lt1/d;->r:Z

    iget-boolean v2, p1, Lt1/d;->r:Z

    if-ne v0, v2, :cond_0

    iget-boolean v0, p0, Lt1/d;->s:Z

    iget-boolean v2, p1, Lt1/d;->s:Z

    if-ne v0, v2, :cond_0

    iget-boolean v0, p0, Lt1/d;->B:Z

    iget-boolean v2, p1, Lt1/d;->B:Z

    if-ne v0, v2, :cond_0

    iget-boolean v0, p0, Lt1/d;->C:Z

    iget-boolean v2, p1, Lt1/d;->C:Z

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lt1/d;->h:Ld1/j;

    iget-object v2, p1, Lt1/d;->h:Ld1/j;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lt1/d;->i:Lx0/f;

    iget-object v2, p1, Lt1/d;->i:Lx0/f;

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lt1/d;->v:La1/j;

    iget-object v2, p1, Lt1/d;->v:La1/j;

    invoke-virtual {v0, v2}, La1/j;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lt1/d;->w:Ljava/util/Map;

    iget-object v2, p1, Lt1/d;->w:Ljava/util/Map;

    invoke-interface {v0, v2}, Ljava/util/Map;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lt1/d;->x:Ljava/lang/Class;

    iget-object v2, p1, Lt1/d;->x:Ljava/lang/Class;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lt1/d;->q:La1/h;

    iget-object v2, p1, Lt1/d;->q:La1/h;

    invoke-static {v0, v2}, Lx1/h;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lt1/d;->z:Landroid/content/res/Resources$Theme;

    iget-object p1, p1, Lt1/d;->z:Landroid/content/res/Resources$Theme;

    invoke-static {v0, p1}, Lx1/h;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public final g(Lk1/i;La1/m;)Lt1/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lk1/i;",
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;)",
            "Lt1/d;"
        }
    .end annotation

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lt1/d;->g(Lk1/i;La1/m;)Lt1/d;

    move-result-object p1

    return-object p1

    .line 1
    :cond_0
    sget-object v0, Lk1/j;->g:La1/i;

    const-string v1, "Argument must not be null"

    .line 2
    invoke-static {p1, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    invoke-virtual {p0, v0, p1}, Lt1/d;->k(La1/i;Ljava/lang/Object;)Lt1/d;

    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p2, p1}, Lt1/d;->n(La1/m;Z)Lt1/d;

    move-result-object p1

    return-object p1
.end method

.method public h(II)Lt1/d;
    .locals 1

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lt1/d;->h(II)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    iput p1, p0, Lt1/d;->p:I

    iput p2, p0, Lt1/d;->o:I

    iget p1, p0, Lt1/d;->f:I

    or-int/lit16 p1, p1, 0x200

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Lt1/d;->g:F

    sget-object v1, Lx1/h;->a:[C

    .line 1
    invoke-static {v0}, Ljava/lang/Float;->floatToIntBits(F)I

    move-result v0

    add-int/lit16 v0, v0, 0x20f

    .line 2
    iget v1, p0, Lt1/d;->k:I

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-object v1, p0, Lt1/d;->j:Landroid/graphics/drawable/Drawable;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget v1, p0, Lt1/d;->m:I

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-object v1, p0, Lt1/d;->l:Landroid/graphics/drawable/Drawable;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget v1, p0, Lt1/d;->u:I

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-object v1, p0, Lt1/d;->t:Landroid/graphics/drawable/Drawable;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-boolean v1, p0, Lt1/d;->n:Z

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget v1, p0, Lt1/d;->o:I

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget v1, p0, Lt1/d;->p:I

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-boolean v1, p0, Lt1/d;->r:Z

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-boolean v1, p0, Lt1/d;->s:Z

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-boolean v1, p0, Lt1/d;->B:Z

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-boolean v1, p0, Lt1/d;->C:Z

    mul-int/lit8 v0, v0, 0x1f

    add-int/2addr v0, v1

    iget-object v1, p0, Lt1/d;->h:Ld1/j;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-object v1, p0, Lt1/d;->i:Lx0/f;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-object v1, p0, Lt1/d;->v:La1/j;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-object v1, p0, Lt1/d;->w:Ljava/util/Map;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-object v1, p0, Lt1/d;->x:Ljava/lang/Class;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-object v1, p0, Lt1/d;->q:La1/h;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    iget-object v1, p0, Lt1/d;->z:Landroid/content/res/Resources$Theme;

    invoke-static {v1, v0}, Lx1/h;->f(Ljava/lang/Object;I)I

    move-result v0

    return v0
.end method

.method public i(Lx0/f;)Lt1/d;
    .locals 1

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt1/d;->i(Lx0/f;)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lt1/d;->i:Lx0/f;

    iget p1, p0, Lt1/d;->f:I

    or-int/lit8 p1, p1, 0x8

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public final j()Lt1/d;
    .locals 2

    iget-boolean v0, p0, Lt1/d;->y:Z

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "You cannot modify locked RequestOptions, consider clone()"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public k(La1/i;Ljava/lang/Object;)Lt1/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "La1/i<",
            "TT;>;TT;)",
            "Lt1/d;"
        }
    .end annotation

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lt1/d;->k(La1/i;Ljava/lang/Object;)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lt1/d;->v:La1/j;

    .line 3
    iget-object v0, v0, La1/j;->b:Ln/a;

    invoke-virtual {v0, p1, p2}, Ln/g;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public l(La1/h;)Lt1/d;
    .locals 1

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt1/d;->l(La1/h;)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lt1/d;->q:La1/h;

    iget p1, p0, Lt1/d;->f:I

    or-int/lit16 p1, p1, 0x400

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public m(Z)Lt1/d;
    .locals 2

    iget-boolean v0, p0, Lt1/d;->A:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object p1

    invoke-virtual {p1, v1}, Lt1/d;->m(Z)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    xor-int/2addr p1, v1

    iput-boolean p1, p0, Lt1/d;->n:Z

    iget p1, p0, Lt1/d;->f:I

    or-int/lit16 p1, p1, 0x100

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public final n(La1/m;Z)Lt1/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/m<",
            "Landroid/graphics/Bitmap;",
            ">;Z)",
            "Lt1/d;"
        }
    .end annotation

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lt1/d;->n(La1/m;Z)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    new-instance v0, Lk1/l;

    invoke-direct {v0, p1, p2}, Lk1/l;-><init>(La1/m;Z)V

    const-class v1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, v1, p1, p2}, Lt1/d;->o(Ljava/lang/Class;La1/m;Z)Lt1/d;

    const-class v1, Landroid/graphics/drawable/Drawable;

    invoke-virtual {p0, v1, v0, p2}, Lt1/d;->o(Ljava/lang/Class;La1/m;Z)Lt1/d;

    const-class v1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p0, v1, v0, p2}, Lt1/d;->o(Ljava/lang/Class;La1/m;Z)Lt1/d;

    const-class v0, Lo1/c;

    new-instance v1, Lo1/d;

    invoke-direct {v1, p1}, Lo1/d;-><init>(La1/m;)V

    invoke-virtual {p0, v0, v1, p2}, Lt1/d;->o(Ljava/lang/Class;La1/m;Z)Lt1/d;

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public final o(Ljava/lang/Class;La1/m;Z)Lt1/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "La1/m<",
            "TT;>;Z)",
            "Lt1/d;"
        }
    .end annotation

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3}, Lt1/d;->o(Ljava/lang/Class;La1/m;Z)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lt1/d;->w:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget p1, p0, Lt1/d;->f:I

    or-int/lit16 p1, p1, 0x800

    iput p1, p0, Lt1/d;->f:I

    const/4 p2, 0x1

    iput-boolean p2, p0, Lt1/d;->s:Z

    const/high16 v0, 0x10000

    or-int/2addr p1, v0

    iput p1, p0, Lt1/d;->f:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Lt1/d;->D:Z

    if-eqz p3, :cond_1

    const/high16 p3, 0x20000

    or-int/2addr p1, p3

    iput p1, p0, Lt1/d;->f:I

    iput-boolean p2, p0, Lt1/d;->r:Z

    :cond_1
    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method

.method public p(Z)Lt1/d;
    .locals 1

    iget-boolean v0, p0, Lt1/d;->A:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lt1/d;->c()Lt1/d;

    move-result-object v0

    invoke-virtual {v0, p1}, Lt1/d;->p(Z)Lt1/d;

    move-result-object p1

    return-object p1

    :cond_0
    iput-boolean p1, p0, Lt1/d;->E:Z

    iget p1, p0, Lt1/d;->f:I

    const/high16 v0, 0x100000

    or-int/2addr p1, v0

    iput p1, p0, Lt1/d;->f:I

    invoke-virtual {p0}, Lt1/d;->j()Lt1/d;

    return-object p0
.end method
