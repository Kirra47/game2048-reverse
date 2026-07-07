.class public Ld1/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/f;
.implements Lb1/c$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ld1/f;",
        "Lb1/c$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "La1/h;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ld1/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ld1/g<",
            "*>;"
        }
    .end annotation
.end field

.field public final h:Ld1/f$a;

.field public i:I

.field public j:La1/h;

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lh1/m<",
            "Ljava/io/File;",
            "*>;>;"
        }
    .end annotation
.end field

.field public l:I

.field public volatile m:Lh1/m$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/m$a<",
            "*>;"
        }
    .end annotation
.end field

.field public n:Ljava/io/File;


# direct methods
.method public constructor <init>(Ld1/g;Ld1/f$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ld1/g<",
            "*>;",
            "Ld1/f$a;",
            ")V"
        }
    .end annotation

    invoke-virtual {p1}, Ld1/g;->a()Ljava/util/List;

    move-result-object v0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    iput v1, p0, Ld1/c;->i:I

    iput-object v0, p0, Ld1/c;->f:Ljava/util/List;

    iput-object p1, p0, Ld1/c;->g:Ld1/g;

    iput-object p2, p0, Ld1/c;->h:Ld1/f$a;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ld1/g;Ld1/f$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "La1/h;",
            ">;",
            "Ld1/g<",
            "*>;",
            "Ld1/f$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Ld1/c;->i:I

    iput-object p1, p0, Ld1/c;->f:Ljava/util/List;

    iput-object p2, p0, Ld1/c;->g:Ld1/g;

    iput-object p3, p0, Ld1/c;->h:Ld1/f$a;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 8

    :cond_0
    :goto_0
    iget-object v0, p0, Ld1/c;->k:Ljava/util/List;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_6

    .line 1
    iget v3, p0, Ld1/c;->l:I

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v3, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_2

    goto :goto_4

    :cond_2
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ld1/c;->m:Lh1/m$a;

    const/4 v0, 0x0

    :cond_3
    :goto_2
    if-nez v0, :cond_5

    .line 3
    iget v3, p0, Ld1/c;->l:I

    iget-object v4, p0, Ld1/c;->k:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_4

    const/4 v3, 0x1

    goto :goto_3

    :cond_4
    const/4 v3, 0x0

    :goto_3
    if-eqz v3, :cond_5

    .line 4
    iget-object v3, p0, Ld1/c;->k:Ljava/util/List;

    iget v4, p0, Ld1/c;->l:I

    add-int/lit8 v5, v4, 0x1

    iput v5, p0, Ld1/c;->l:I

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh1/m;

    iget-object v4, p0, Ld1/c;->n:Ljava/io/File;

    iget-object v5, p0, Ld1/c;->g:Ld1/g;

    .line 5
    iget v6, v5, Ld1/g;->e:I

    .line 6
    iget v7, v5, Ld1/g;->f:I

    .line 7
    iget-object v5, v5, Ld1/g;->i:La1/j;

    .line 8
    invoke-interface {v3, v4, v6, v7, v5}, Lh1/m;->a(Ljava/lang/Object;IILa1/j;)Lh1/m$a;

    move-result-object v3

    iput-object v3, p0, Ld1/c;->m:Lh1/m$a;

    iget-object v3, p0, Ld1/c;->m:Lh1/m$a;

    if-eqz v3, :cond_3

    iget-object v3, p0, Ld1/c;->g:Ld1/g;

    iget-object v4, p0, Ld1/c;->m:Lh1/m$a;

    iget-object v4, v4, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v4}, Lb1/c;->a()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v3, v4}, Ld1/g;->g(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v0, p0, Ld1/c;->m:Lh1/m$a;

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    iget-object v3, p0, Ld1/c;->g:Ld1/g;

    .line 9
    iget-object v3, v3, Ld1/g;->o:Lx0/f;

    .line 10
    invoke-interface {v0, v3, p0}, Lb1/c;->c(Lx0/f;Lb1/c$a;)V

    const/4 v0, 0x1

    goto :goto_2

    :cond_5
    return v0

    :cond_6
    :goto_4
    iget v0, p0, Ld1/c;->i:I

    add-int/2addr v0, v2

    iput v0, p0, Ld1/c;->i:I

    iget-object v2, p0, Ld1/c;->f:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-lt v0, v2, :cond_7

    return v1

    :cond_7
    iget-object v0, p0, Ld1/c;->f:Ljava/util/List;

    iget v2, p0, Ld1/c;->i:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La1/h;

    new-instance v2, Ld1/d;

    iget-object v3, p0, Ld1/c;->g:Ld1/g;

    .line 11
    iget-object v4, v3, Ld1/g;->n:La1/h;

    .line 12
    invoke-direct {v2, v0, v4}, Ld1/d;-><init>(La1/h;La1/h;)V

    invoke-virtual {v3}, Ld1/g;->b()Lf1/a;

    move-result-object v3

    invoke-interface {v3, v2}, Lf1/a;->a(La1/h;)Ljava/io/File;

    move-result-object v2

    iput-object v2, p0, Ld1/c;->n:Ljava/io/File;

    if-eqz v2, :cond_0

    iput-object v0, p0, Ld1/c;->j:La1/h;

    iget-object v0, p0, Ld1/c;->g:Ld1/g;

    .line 13
    iget-object v0, v0, Ld1/g;->c:Lx0/e;

    .line 14
    iget-object v0, v0, Lx0/e;->b:Lx0/g;

    .line 15
    invoke-virtual {v0, v2}, Lx0/g;->f(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 16
    iput-object v0, p0, Ld1/c;->k:Ljava/util/List;

    iput v1, p0, Ld1/c;->l:I

    goto/16 :goto_0
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, Ld1/c;->m:Lh1/m$a;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lh1/m$a;->c:Lb1/c;

    invoke-interface {v0}, Lb1/c;->cancel()V

    :cond_0
    return-void
.end method

.method public e(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Ld1/c;->h:Ld1/f$a;

    iget-object v1, p0, Ld1/c;->j:La1/h;

    iget-object v2, p0, Ld1/c;->m:Lh1/m$a;

    iget-object v2, v2, Lh1/m$a;->c:Lb1/c;

    sget-object v3, La1/a;->h:La1/a;

    invoke-interface {v0, v1, p1, v2, v3}, Ld1/f$a;->c(La1/h;Ljava/lang/Exception;Lb1/c;La1/a;)V

    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Ld1/c;->h:Ld1/f$a;

    iget-object v1, p0, Ld1/c;->j:La1/h;

    iget-object v2, p0, Ld1/c;->m:Lh1/m$a;

    iget-object v3, v2, Lh1/m$a;->c:Lb1/c;

    sget-object v4, La1/a;->h:La1/a;

    iget-object v5, p0, Ld1/c;->j:La1/h;

    move-object v2, p1

    invoke-interface/range {v0 .. v5}, Ld1/f$a;->d(La1/h;Ljava/lang/Object;Lb1/c;La1/a;La1/h;)V

    return-void
.end method
