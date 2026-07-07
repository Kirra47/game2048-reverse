.class public Lh1/p$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb1/c;
.implements Lb1/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lb1/c<",
        "TData;>;",
        "Lb1/c$a<",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lb1/c<",
            "TData;>;>;"
        }
    .end annotation
.end field

.field public final g:Lf0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lf0/c<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;"
        }
    .end annotation
.end field

.field public h:I

.field public i:Lx0/f;

.field public j:Lb1/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb1/c$a<",
            "-TData;>;"
        }
    .end annotation
.end field

.field public k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/List;Lf0/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lb1/c<",
            "TData;>;>;",
            "Lf0/c<",
            "Ljava/util/List<",
            "Ljava/lang/Throwable;",
            ">;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lh1/p$a;->g:Lf0/c;

    .line 1
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_0

    .line 2
    iput-object p1, p0, Lh1/p$a;->f:Ljava/util/List;

    const/4 p1, 0x0

    iput p1, p0, Lh1/p$a;->h:I

    return-void

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Must not be empty."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "TData;>;"
        }
    .end annotation

    iget-object v0, p0, Lh1/p$a;->f:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb1/c;

    invoke-interface {v0}, Lb1/c;->a()Ljava/lang/Class;

    move-result-object v0

    return-object v0
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Lh1/p$a;->k:Ljava/util/List;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lh1/p$a;->g:Lf0/c;

    invoke-interface {v1, v0}, Lf0/c;->a(Ljava/lang/Object;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lh1/p$a;->k:Ljava/util/List;

    iget-object v0, p0, Lh1/p$a;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb1/c;

    invoke-interface {v1}, Lb1/c;->b()V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public c(Lx0/f;Lb1/c$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/f;",
            "Lb1/c$a<",
            "-TData;>;)V"
        }
    .end annotation

    iput-object p1, p0, Lh1/p$a;->i:Lx0/f;

    iput-object p2, p0, Lh1/p$a;->j:Lb1/c$a;

    iget-object p2, p0, Lh1/p$a;->g:Lf0/c;

    invoke-interface {p2}, Lf0/c;->b()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;

    iput-object p2, p0, Lh1/p$a;->k:Ljava/util/List;

    iget-object p2, p0, Lh1/p$a;->f:Ljava/util/List;

    iget v0, p0, Lh1/p$a;->h:I

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lb1/c;

    invoke-interface {p2, p1, p0}, Lb1/c;->c(Lx0/f;Lb1/c$a;)V

    return-void
.end method

.method public cancel()V
    .locals 2

    iget-object v0, p0, Lh1/p$a;->f:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb1/c;

    invoke-interface {v1}, Lb1/c;->cancel()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public d()La1/a;
    .locals 2

    iget-object v0, p0, Lh1/p$a;->f:Ljava/util/List;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb1/c;

    invoke-interface {v0}, Lb1/c;->d()La1/a;

    move-result-object v0

    return-object v0
.end method

.method public e(Ljava/lang/Exception;)V
    .locals 2

    iget-object v0, p0, Lh1/p$a;->k:Ljava/util/List;

    const-string v1, "Argument must not be null"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lh1/p$a;->g()V

    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TData;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    iget-object v0, p0, Lh1/p$a;->j:Lb1/c$a;

    invoke-interface {v0, p1}, Lb1/c$a;->f(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lh1/p$a;->g()V

    :goto_0
    return-void
.end method

.method public final g()V
    .locals 4

    iget v0, p0, Lh1/p$a;->h:I

    iget-object v1, p0, Lh1/p$a;->f:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-ge v0, v1, :cond_0

    iget v0, p0, Lh1/p$a;->h:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lh1/p$a;->h:I

    iget-object v0, p0, Lh1/p$a;->i:Lx0/f;

    iget-object v1, p0, Lh1/p$a;->j:Lb1/c$a;

    invoke-virtual {p0, v0, v1}, Lh1/p$a;->c(Lx0/f;Lb1/c$a;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lh1/p$a;->k:Ljava/util/List;

    const-string v1, "Argument must not be null"

    .line 1
    invoke-static {v0, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lh1/p$a;->j:Lb1/c$a;

    new-instance v1, Ld1/p;

    new-instance v2, Ljava/util/ArrayList;

    iget-object v3, p0, Lh1/p$a;->k:Ljava/util/List;

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const-string v3, "Fetch failed"

    invoke-direct {v1, v3, v2}, Ld1/p;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-interface {v0, v1}, Lb1/c$a;->e(Ljava/lang/Exception;)V

    :goto_0
    return-void
.end method
