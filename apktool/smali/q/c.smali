.class public Lq/c;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq/c$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lq/c;",
            ">;"
        }
    .end annotation
.end field

.field public b:I

.field public c:Z

.field public final d:Lq/d;

.field public final e:Lq/c$a;

.field public f:Lq/c;

.field public g:I

.field public h:I

.field public i:Lp/h;


# direct methods
.method public constructor <init>(Lq/d;Lq/c$a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lq/c;->a:Ljava/util/HashSet;

    const/4 v0, 0x0

    iput v0, p0, Lq/c;->g:I

    const/4 v0, -0x1

    iput v0, p0, Lq/c;->h:I

    iput-object p1, p0, Lq/c;->d:Lq/d;

    iput-object p2, p0, Lq/c;->e:Lq/c$a;

    return-void
.end method


# virtual methods
.method public a(Lq/c;IIZ)Z
    .locals 6

    const/4 v0, 0x1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lq/c;->h()V

    return v0

    :cond_0
    const/4 v1, 0x0

    if-nez p4, :cond_a

    .line 1
    sget-object p4, Lq/c$a;->m:Lq/c$a;

    sget-object v2, Lq/c$a;->l:Lq/c$a;

    sget-object v3, Lq/c$a;->j:Lq/c$a;

    .line 2
    iget-object v4, p1, Lq/c;->e:Lq/c$a;

    .line 3
    iget-object v5, p0, Lq/c;->e:Lq/c$a;

    if-ne v4, v5, :cond_2

    if-ne v5, v3, :cond_1

    .line 4
    iget-object p4, p1, Lq/c;->d:Lq/d;

    .line 5
    iget-boolean p4, p4, Lq/d;->y:Z

    if-eqz p4, :cond_8

    .line 6
    iget-object p4, p0, Lq/c;->d:Lq/d;

    .line 7
    iget-boolean p4, p4, Lq/d;->y:Z

    if-nez p4, :cond_1

    goto :goto_5

    :cond_1
    :goto_0
    const/4 v2, 0x1

    goto :goto_6

    .line 8
    :cond_2
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    packed-switch v5, :pswitch_data_0

    new-instance p1, Ljava/lang/AssertionError;

    iget-object p2, p0, Lq/c;->e:Lq/c$a;

    invoke-virtual {p2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    :pswitch_0
    if-eq v4, v3, :cond_8

    if-eq v4, v2, :cond_8

    if-eq v4, p4, :cond_8

    goto :goto_0

    :pswitch_1
    sget-object v2, Lq/c$a;->g:Lq/c$a;

    if-eq v4, v2, :cond_4

    sget-object v2, Lq/c$a;->i:Lq/c$a;

    if-ne v4, v2, :cond_3

    goto :goto_1

    :cond_3
    const/4 v2, 0x0

    goto :goto_2

    :cond_4
    :goto_1
    const/4 v2, 0x1

    .line 9
    :goto_2
    iget-object v3, p1, Lq/c;->d:Lq/d;

    .line 10
    instance-of v3, v3, Lq/f;

    if-eqz v3, :cond_9

    if-nez v2, :cond_1

    if-ne v4, p4, :cond_8

    goto :goto_0

    :pswitch_2
    sget-object p4, Lq/c$a;->f:Lq/c$a;

    if-eq v4, p4, :cond_6

    sget-object p4, Lq/c$a;->h:Lq/c$a;

    if-ne v4, p4, :cond_5

    goto :goto_3

    :cond_5
    const/4 p4, 0x0

    goto :goto_4

    :cond_6
    :goto_3
    const/4 p4, 0x1

    .line 11
    :goto_4
    iget-object v3, p1, Lq/c;->d:Lq/d;

    .line 12
    instance-of v3, v3, Lq/f;

    if-eqz v3, :cond_7

    if-nez p4, :cond_1

    if-ne v4, v2, :cond_8

    goto :goto_0

    :cond_7
    move v2, p4

    goto :goto_6

    :cond_8
    :goto_5
    :pswitch_3
    const/4 v2, 0x0

    :cond_9
    :goto_6
    if-nez v2, :cond_a

    return v1

    .line 13
    :cond_a
    iput-object p1, p0, Lq/c;->f:Lq/c;

    iget-object p4, p1, Lq/c;->a:Ljava/util/HashSet;

    if-nez p4, :cond_b

    new-instance p4, Ljava/util/HashSet;

    invoke-direct {p4}, Ljava/util/HashSet;-><init>()V

    iput-object p4, p1, Lq/c;->a:Ljava/util/HashSet;

    :cond_b
    iget-object p1, p0, Lq/c;->f:Lq/c;

    iget-object p1, p1, Lq/c;->a:Ljava/util/HashSet;

    if-eqz p1, :cond_c

    invoke-virtual {p1, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_c
    if-lez p2, :cond_d

    iput p2, p0, Lq/c;->g:I

    goto :goto_7

    :cond_d
    iput v1, p0, Lq/c;->g:I

    :goto_7
    iput p3, p0, Lq/c;->h:I

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_3
        :pswitch_0
        :pswitch_3
        :pswitch_3
    .end packed-switch
.end method

.method public b(ILjava/util/ArrayList;Lr/o;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/ArrayList<",
            "Lr/o;",
            ">;",
            "Lr/o;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lq/c;->a:Ljava/util/HashSet;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lq/c;

    iget-object v1, v1, Lq/c;->d:Lq/d;

    invoke-static {v1, p1, p2, p3}, Lr/i;->a(Lq/d;ILjava/util/ArrayList;Lr/o;)Lr/o;

    goto :goto_0

    :cond_0
    return-void
.end method

.method public c()I
    .locals 1

    iget-boolean v0, p0, Lq/c;->c:Z

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v0, p0, Lq/c;->b:I

    return v0
.end method

.method public d()I
    .locals 3

    iget-object v0, p0, Lq/c;->d:Lq/d;

    .line 1
    iget v0, v0, Lq/d;->c0:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    iget v0, p0, Lq/c;->h:I

    const/4 v2, -0x1

    if-le v0, v2, :cond_1

    iget-object v2, p0, Lq/c;->f:Lq/c;

    if-eqz v2, :cond_1

    iget-object v2, v2, Lq/c;->d:Lq/d;

    .line 3
    iget v2, v2, Lq/d;->c0:I

    if-ne v2, v1, :cond_1

    return v0

    .line 4
    :cond_1
    iget v0, p0, Lq/c;->g:I

    return v0
.end method

.method public e()Z
    .locals 4

    iget-object v0, p0, Lq/c;->a:Ljava/util/HashSet;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lq/c;

    .line 1
    iget-object v3, v2, Lq/c;->e:Lq/c$a;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    packed-switch v3, :pswitch_data_0

    new-instance v0, Ljava/lang/AssertionError;

    iget-object v1, v2, Lq/c;->e:Lq/c$a;

    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :pswitch_0
    iget-object v2, v2, Lq/c;->d:Lq/d;

    iget-object v2, v2, Lq/d;->E:Lq/c;

    goto :goto_0

    :pswitch_1
    iget-object v2, v2, Lq/c;->d:Lq/d;

    iget-object v2, v2, Lq/d;->D:Lq/c;

    goto :goto_0

    :pswitch_2
    iget-object v2, v2, Lq/c;->d:Lq/d;

    iget-object v2, v2, Lq/d;->G:Lq/c;

    goto :goto_0

    :pswitch_3
    iget-object v2, v2, Lq/c;->d:Lq/d;

    iget-object v2, v2, Lq/d;->F:Lq/c;

    goto :goto_0

    :pswitch_4
    const/4 v2, 0x0

    .line 2
    :goto_0
    invoke-virtual {v2}, Lq/c;->g()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_2
    return v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
    .end packed-switch
.end method

.method public f()Z
    .locals 2

    iget-object v0, p0, Lq/c;->a:Ljava/util/HashSet;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    if-lez v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public g()Z
    .locals 1

    iget-object v0, p0, Lq/c;->f:Lq/c;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public h()V
    .locals 2

    iget-object v0, p0, Lq/c;->f:Lq/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lq/c;->a:Ljava/util/HashSet;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    iget-object v0, p0, Lq/c;->f:Lq/c;

    iget-object v0, v0, Lq/c;->a:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lq/c;->f:Lq/c;

    iput-object v1, v0, Lq/c;->a:Ljava/util/HashSet;

    :cond_0
    iput-object v1, p0, Lq/c;->a:Ljava/util/HashSet;

    iput-object v1, p0, Lq/c;->f:Lq/c;

    const/4 v0, 0x0

    iput v0, p0, Lq/c;->g:I

    const/4 v1, -0x1

    iput v1, p0, Lq/c;->h:I

    iput-boolean v0, p0, Lq/c;->c:Z

    iput v0, p0, Lq/c;->b:I

    return-void
.end method

.method public i()V
    .locals 2

    iget-object v0, p0, Lq/c;->i:Lp/h;

    if-nez v0, :cond_0

    new-instance v0, Lp/h;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lp/h;-><init>(I)V

    iput-object v0, p0, Lq/c;->i:Lp/h;

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lp/h;->c()V

    :goto_0
    return-void
.end method

.method public j(I)V
    .locals 0

    iput p1, p0, Lq/c;->b:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lq/c;->c:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lq/c;->d:Lq/d;

    .line 1
    iget-object v1, v1, Lq/d;->d0:Ljava/lang/String;

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lq/c;->e:Lq/c$a;

    invoke-virtual {v1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
