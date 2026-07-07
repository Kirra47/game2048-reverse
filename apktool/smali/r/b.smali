.class public Lr/b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr/b$a;,
        Lr/b$b;
    }
.end annotation


# instance fields
.field public final a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lq/d;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lr/b$a;

.field public c:Lq/e;


# direct methods
.method public constructor <init>(Lq/e;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lr/b;->a:Ljava/util/ArrayList;

    new-instance v0, Lr/b$a;

    invoke-direct {v0}, Lr/b$a;-><init>()V

    iput-object v0, p0, Lr/b;->b:Lr/b$a;

    iput-object p1, p0, Lr/b;->c:Lq/e;

    return-void
.end method


# virtual methods
.method public final a(Lr/b$b;Lq/d;I)Z
    .locals 5

    iget-object v0, p0, Lr/b;->b:Lr/b$a;

    invoke-virtual {p2}, Lq/d;->m()I

    move-result v1

    iput v1, v0, Lr/b$a;->a:I

    iget-object v0, p0, Lr/b;->b:Lr/b$a;

    invoke-virtual {p2}, Lq/d;->q()I

    move-result v1

    iput v1, v0, Lr/b$a;->b:I

    iget-object v0, p0, Lr/b;->b:Lr/b$a;

    invoke-virtual {p2}, Lq/d;->r()I

    move-result v1

    iput v1, v0, Lr/b$a;->c:I

    iget-object v0, p0, Lr/b;->b:Lr/b$a;

    invoke-virtual {p2}, Lq/d;->l()I

    move-result v1

    iput v1, v0, Lr/b$a;->d:I

    iget-object v0, p0, Lr/b;->b:Lr/b$a;

    const/4 v1, 0x0

    iput-boolean v1, v0, Lr/b$a;->i:Z

    iput p3, v0, Lr/b$a;->j:I

    iget p3, v0, Lr/b$a;->a:I

    const/4 v2, 0x1

    const/4 v3, 0x3

    if-ne p3, v3, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    iget v4, v0, Lr/b$a;->b:I

    if-ne v4, v3, :cond_1

    const/4 v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    const/4 v4, 0x0

    if-eqz p3, :cond_2

    iget p3, p2, Lq/d;->S:F

    cmpl-float p3, p3, v4

    if-lez p3, :cond_2

    const/4 p3, 0x1

    goto :goto_2

    :cond_2
    const/4 p3, 0x0

    :goto_2
    if-eqz v3, :cond_3

    iget v3, p2, Lq/d;->S:F

    cmpl-float v3, v3, v4

    if-lez v3, :cond_3

    const/4 v3, 0x1

    goto :goto_3

    :cond_3
    const/4 v3, 0x0

    :goto_3
    const/4 v4, 0x4

    if-eqz p3, :cond_4

    iget-object p3, p2, Lq/d;->n:[I

    aget p3, p3, v1

    if-ne p3, v4, :cond_4

    iput v2, v0, Lr/b$a;->a:I

    :cond_4
    if-eqz v3, :cond_5

    iget-object p3, p2, Lq/d;->n:[I

    aget p3, p3, v2

    if-ne p3, v4, :cond_5

    iput v2, v0, Lr/b$a;->b:I

    :cond_5
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    invoke-virtual {p1, p2, v0}, Landroidx/constraintlayout/widget/ConstraintLayout$b;->b(Lq/d;Lr/b$a;)V

    iget-object p1, p0, Lr/b;->b:Lr/b$a;

    iget p1, p1, Lr/b$a;->e:I

    invoke-virtual {p2, p1}, Lq/d;->M(I)V

    iget-object p1, p0, Lr/b;->b:Lr/b$a;

    iget p1, p1, Lr/b$a;->f:I

    invoke-virtual {p2, p1}, Lq/d;->H(I)V

    iget-object p1, p0, Lr/b;->b:Lr/b$a;

    iget-boolean p3, p1, Lr/b$a;->h:Z

    .line 1
    iput-boolean p3, p2, Lq/d;->y:Z

    .line 2
    iget p1, p1, Lr/b$a;->g:I

    invoke-virtual {p2, p1}, Lq/d;->E(I)V

    iget-object p1, p0, Lr/b;->b:Lr/b$a;

    iput v1, p1, Lr/b$a;->j:I

    iget-boolean p1, p1, Lr/b$a;->i:Z

    return p1
.end method

.method public final b(Lq/e;II)V
    .locals 3

    .line 1
    iget v0, p1, Lq/d;->X:I

    .line 2
    iget v1, p1, Lq/d;->Y:I

    const/4 v2, 0x0

    .line 3
    invoke-virtual {p1, v2}, Lq/d;->K(I)V

    invoke-virtual {p1, v2}, Lq/d;->J(I)V

    .line 4
    iput p2, p1, Lq/d;->Q:I

    iget v2, p1, Lq/d;->X:I

    if-ge p2, v2, :cond_0

    iput v2, p1, Lq/d;->Q:I

    .line 5
    :cond_0
    iput p3, p1, Lq/d;->R:I

    iget p2, p1, Lq/d;->Y:I

    if-ge p3, p2, :cond_1

    iput p2, p1, Lq/d;->R:I

    .line 6
    :cond_1
    invoke-virtual {p1, v0}, Lq/d;->K(I)V

    invoke-virtual {p1, v1}, Lq/d;->J(I)V

    iget-object p1, p0, Lr/b;->c:Lq/e;

    invoke-virtual {p1}, Lq/e;->P()V

    return-void
.end method

.method public c(Lq/e;)V
    .locals 5

    iget-object v0, p0, Lr/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    iget-object v0, p1, Lq/j;->l0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    iget-object v2, p1, Lq/j;->l0:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq/d;

    invoke-virtual {v2}, Lq/d;->m()I

    move-result v3

    const/4 v4, 0x3

    if-eq v3, v4, :cond_0

    invoke-virtual {v2}, Lq/d;->q()I

    move-result v3

    if-ne v3, v4, :cond_1

    :cond_0
    iget-object v3, p0, Lr/b;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Lq/e;->W()V

    return-void
.end method
