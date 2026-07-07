.class public Lx0/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Cloneable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Cloneable;"
    }
.end annotation


# instance fields
.field public final f:Landroid/content/Context;

.field public final g:Lx0/i;

.field public final h:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public final i:Lt1/d;

.field public final j:Lx0/e;

.field public k:Lt1/d;

.field public l:Lx0/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lx0/j<",
            "*-TTranscodeType;>;"
        }
    .end annotation
.end field

.field public m:Ljava/lang/Object;

.field public n:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lt1/d;

    invoke-direct {v0}, Lt1/d;-><init>()V

    sget-object v1, Ld1/j;->b:Ld1/j;

    invoke-virtual {v0, v1}, Lt1/d;->e(Ld1/j;)Lt1/d;

    move-result-object v0

    sget-object v1, Lx0/f;->i:Lx0/f;

    invoke-virtual {v0, v1}, Lt1/d;->i(Lx0/f;)Lt1/d;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lt1/d;->m(Z)Lt1/d;

    return-void
.end method

.method public constructor <init>(Lx0/c;Lx0/i;Ljava/lang/Class;Landroid/content/Context;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx0/c;",
            "Lx0/i;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lx0/h;->g:Lx0/i;

    iput-object p3, p0, Lx0/h;->h:Ljava/lang/Class;

    .line 1
    iget-object v0, p2, Lx0/i;->j:Lt1/d;

    .line 2
    iput-object v0, p0, Lx0/h;->i:Lt1/d;

    iput-object p4, p0, Lx0/h;->f:Landroid/content/Context;

    .line 3
    iget-object p2, p2, Lx0/i;->a:Lx0/c;

    .line 4
    iget-object p2, p2, Lx0/c;->h:Lx0/e;

    .line 5
    iget-object p4, p2, Lx0/e;->e:Ljava/util/Map;

    invoke-interface {p4, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lx0/j;

    if-nez p4, :cond_1

    iget-object p2, p2, Lx0/e;->e:Ljava/util/Map;

    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Class;

    invoke-virtual {v1, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lx0/j;

    goto :goto_0

    :cond_1
    if-nez p4, :cond_2

    sget-object p4, Lx0/e;->h:Lx0/j;

    .line 6
    :cond_2
    iput-object p4, p0, Lx0/h;->l:Lx0/j;

    iget-object p2, p0, Lx0/h;->i:Lt1/d;

    iput-object p2, p0, Lx0/h;->k:Lt1/d;

    .line 7
    iget-object p1, p1, Lx0/c;->h:Lx0/e;

    .line 8
    iput-object p1, p0, Lx0/h;->j:Lx0/e;

    return-void
.end method


# virtual methods
.method public a(Lt1/d;)Lx0/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt1/d;",
            ")",
            "Lx0/h<",
            "TTranscodeType;>;"
        }
    .end annotation

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lx0/h;->i:Lt1/d;

    iget-object v1, p0, Lx0/h;->k:Lt1/d;

    if-ne v0, v1, :cond_0

    invoke-virtual {v1}, Lt1/d;->c()Lt1/d;

    move-result-object v1

    .line 3
    :cond_0
    invoke-virtual {v1, p1}, Lt1/d;->a(Lt1/d;)Lt1/d;

    move-result-object p1

    iput-object p1, p0, Lx0/h;->k:Lt1/d;

    return-object p0
.end method

.method public final b(Lu1/f;Lt1/c;Lt1/b;Lx0/j;Lx0/f;IILt1/d;)Lt1/a;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu1/f<",
            "TTranscodeType;>;",
            "Lt1/c<",
            "TTranscodeType;>;",
            "Lt1/b;",
            "Lx0/j<",
            "*-TTranscodeType;>;",
            "Lx0/f;",
            "II",
            "Lt1/d;",
            ")",
            "Lt1/a;"
        }
    .end annotation

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p8

    move-object v5, p4

    move-object v6, p5

    move v7, p6

    move/from16 v8, p7

    .line 1
    invoke-virtual/range {v0 .. v8}, Lx0/h;->d(Lu1/f;Lt1/c;Lt1/d;Lt1/b;Lx0/j;Lx0/f;II)Lt1/a;

    move-result-object v0

    return-object v0
.end method

.method public final c(Lu1/f;Lt1/c;Lt1/d;)Lu1/f;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Y::",
            "Lu1/f<",
            "TTranscodeType;>;>(TY;",
            "Lt1/c<",
            "TTranscodeType;>;",
            "Lt1/d;",
            ")TY;"
        }
    .end annotation

    invoke-static {}, Lx1/h;->a()V

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-boolean v1, p0, Lx0/h;->n:Z

    if-eqz v1, :cond_4

    invoke-virtual {p3}, Lt1/d;->b()Lt1/d;

    .line 3
    iget-object v6, p0, Lx0/h;->l:Lx0/j;

    .line 4
    iget-object v7, p3, Lt1/d;->i:Lx0/f;

    .line 5
    iget v8, p3, Lt1/d;->p:I

    .line 6
    iget v9, p3, Lt1/d;->o:I

    const/4 v5, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v10, p3

    .line 7
    invoke-virtual/range {v2 .. v10}, Lx0/h;->b(Lu1/f;Lt1/c;Lt1/b;Lx0/j;Lx0/f;IILt1/d;)Lt1/a;

    move-result-object p2

    .line 8
    invoke-interface {p1}, Lu1/f;->g()Lt1/a;

    move-result-object v1

    move-object v2, p2

    check-cast v2, Lt1/f;

    invoke-virtual {v2, v1}, Lt1/f;->m(Lt1/a;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 9
    iget-boolean p3, p3, Lt1/d;->n:Z

    if-nez p3, :cond_0

    .line 10
    invoke-interface {v1}, Lt1/a;->e()Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    if-nez p3, :cond_2

    .line 11
    invoke-virtual {v2}, Lt1/f;->a()V

    .line 12
    invoke-static {v1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    invoke-interface {v1}, Lt1/a;->isRunning()Z

    move-result p2

    if-nez p2, :cond_1

    invoke-interface {v1}, Lt1/a;->d()V

    :cond_1
    return-object p1

    :cond_2
    iget-object p3, p0, Lx0/h;->g:Lx0/i;

    invoke-virtual {p3, p1}, Lx0/i;->l(Lu1/f;)V

    invoke-interface {p1, p2}, Lu1/f;->c(Lt1/a;)V

    iget-object p3, p0, Lx0/h;->g:Lx0/i;

    .line 14
    iget-object v0, p3, Lx0/i;->f:Lq1/n;

    .line 15
    iget-object v0, v0, Lq1/n;->a:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 16
    iget-object p3, p3, Lx0/i;->d:Lq1/l;

    .line 17
    iget-object v0, p3, Lq1/l;->a:Ljava/util/Set;

    invoke-interface {v0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p3, Lq1/l;->c:Z

    if-nez v0, :cond_3

    invoke-virtual {v2}, Lt1/f;->d()V

    goto :goto_1

    :cond_3
    iget-object p3, p3, Lq1/l;->b:Ljava/util/List;

    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_1
    return-object p1

    .line 18
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "You must call #load() before calling #into()"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public clone()Ljava/lang/Object;
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx0/h;

    iget-object v1, v0, Lx0/h;->k:Lt1/d;

    invoke-virtual {v1}, Lt1/d;->c()Lt1/d;

    move-result-object v1

    iput-object v1, v0, Lx0/h;->k:Lt1/d;

    iget-object v1, v0, Lx0/h;->l:Lx0/j;

    invoke-virtual {v1}, Lx0/j;->a()Lx0/j;

    move-result-object v1

    iput-object v1, v0, Lx0/h;->l:Lx0/j;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final d(Lu1/f;Lt1/c;Lt1/d;Lt1/b;Lx0/j;Lx0/f;II)Lt1/a;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu1/f<",
            "TTranscodeType;>;",
            "Lt1/c<",
            "TTranscodeType;>;",
            "Lt1/d;",
            "Lt1/b;",
            "Lx0/j<",
            "*-TTranscodeType;>;",
            "Lx0/f;",
            "II)",
            "Lt1/a;"
        }
    .end annotation

    iget-object v0, p0, Lx0/h;->f:Landroid/content/Context;

    iget-object v1, p0, Lx0/h;->j:Lx0/e;

    iget-object v2, p0, Lx0/h;->m:Ljava/lang/Object;

    iget-object v3, p0, Lx0/h;->h:Ljava/lang/Class;

    .line 1
    iget-object v4, v1, Lx0/e;->f:Ld1/k;

    .line 2
    invoke-static {p5}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p5, Lv1/a;->b:Lv1/c;

    .line 3
    sget-object v5, Lt1/f;->F:Lf0/c;

    check-cast v5, Ly1/a$c;

    invoke-virtual {v5}, Ly1/a$c;->b()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lt1/f;

    if-nez v5, :cond_0

    new-instance v5, Lt1/f;

    invoke-direct {v5}, Lt1/f;-><init>()V

    .line 4
    :cond_0
    iput-object v0, v5, Lt1/f;->k:Landroid/content/Context;

    iput-object v1, v5, Lt1/f;->l:Lx0/e;

    iput-object v2, v5, Lt1/f;->m:Ljava/lang/Object;

    iput-object v3, v5, Lt1/f;->n:Ljava/lang/Class;

    iput-object p3, v5, Lt1/f;->o:Lt1/d;

    iput p7, v5, Lt1/f;->p:I

    iput p8, v5, Lt1/f;->q:I

    iput-object p6, v5, Lt1/f;->r:Lx0/f;

    iput-object p1, v5, Lt1/f;->s:Lu1/f;

    iput-object p2, v5, Lt1/f;->i:Lt1/c;

    const/4 p1, 0x0

    iput-object p1, v5, Lt1/f;->t:Lt1/c;

    iput-object p4, v5, Lt1/f;->j:Lt1/b;

    iput-object v4, v5, Lt1/f;->u:Ld1/k;

    iput-object p5, v5, Lt1/f;->v:Lv1/c;

    const/4 p1, 0x1

    iput p1, v5, Lt1/f;->z:I

    return-object v5
.end method
