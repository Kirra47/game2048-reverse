.class public final Lx3/x;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx3/x$a;
    }
.end annotation


# instance fields
.field public a:Lx3/c;

.field public final b:Lx3/s;

.field public final c:Ljava/lang/String;

.field public final d:Lx3/r;

.field public final e:Landroidx/activity/result/d;

.field public final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lx3/s;Ljava/lang/String;Lx3/r;Landroidx/activity/result/d;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx3/s;",
            "Ljava/lang/String;",
            "Lx3/r;",
            "Landroidx/activity/result/d;",
            "Ljava/util/Map<",
            "Ljava/lang/Class<",
            "*>;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "method"

    invoke-static {p2, v0}, Ls/d;->z(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx3/x;->b:Lx3/s;

    iput-object p2, p0, Lx3/x;->c:Ljava/lang/String;

    iput-object p3, p0, Lx3/x;->d:Lx3/r;

    iput-object p4, p0, Lx3/x;->e:Landroidx/activity/result/d;

    iput-object p5, p0, Lx3/x;->f:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final a()Lx3/c;
    .locals 2

    iget-object v0, p0, Lx3/x;->a:Lx3/c;

    if-nez v0, :cond_0

    sget-object v0, Lx3/c;->n:Lx3/c$a;

    iget-object v1, p0, Lx3/x;->d:Lx3/r;

    invoke-virtual {v0, v1}, Lx3/c$a;->b(Lx3/r;)Lx3/c;

    move-result-object v0

    iput-object v0, p0, Lx3/x;->a:Lx3/c;

    :cond_0
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    const-string v0, "Request{method="

    invoke-static {v0}, Landroidx/activity/result/a;->l(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lx3/x;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", url="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx3/x;->b:Lx3/s;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx3/x;->d:Lx3/r;

    invoke-virtual {v1}, Lx3/r;->size()I

    move-result v1

    if-eqz v1, :cond_3

    const-string v1, ", headers=["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx3/x;->d:Lx3/r;

    const/4 v2, 0x0

    invoke-virtual {v1}, Lx3/r;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    move-object v3, v1

    check-cast v3, Ls3/a;

    invoke-virtual {v3}, Ls3/a;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {v3}, Ls3/a;->next()Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v2, 0x1

    if-ltz v2, :cond_1

    check-cast v3, Lm3/c;

    .line 1
    iget-object v5, v3, Lm3/c;->f:Ljava/lang/Object;

    .line 2
    check-cast v5, Ljava/lang/String;

    .line 3
    iget-object v3, v3, Lm3/c;->g:Ljava/lang/Object;

    .line 4
    check-cast v3, Ljava/lang/String;

    if-lez v2, :cond_0

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x3a

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move v2, v4

    goto :goto_0

    :cond_1
    invoke-static {}, Ls/d;->e0()V

    const/4 v0, 0x0

    throw v0

    :cond_2
    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_3
    iget-object v1, p0, Lx3/x;->f:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    if-eqz v1, :cond_4

    const-string v1, ", tags="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lx3/x;->f:Ljava/util/Map;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_4
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "StringBuilder().apply(builderAction).toString()"

    invoke-static {v0, v1}, Ls/d;->y(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
