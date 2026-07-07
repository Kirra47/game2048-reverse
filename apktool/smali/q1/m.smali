.class public Lq1/m;
.super Landroidx/fragment/app/m;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq1/m$a;
    }
.end annotation


# instance fields
.field public final X:Lq1/a;

.field public final Y:Lq1/k;

.field public final Z:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lq1/m;",
            ">;"
        }
    .end annotation
.end field

.field public a0:Lq1/m;

.field public b0:Lx0/i;

.field public c0:Landroidx/fragment/app/m;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lq1/a;

    invoke-direct {v0}, Lq1/a;-><init>()V

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/m;-><init>()V

    new-instance v1, Lq1/m$a;

    invoke-direct {v1, p0}, Lq1/m$a;-><init>(Lq1/m;)V

    iput-object v1, p0, Lq1/m;->Y:Lq1/k;

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lq1/m;->Z:Ljava/util/Set;

    iput-object v0, p0, Lq1/m;->X:Lq1/a;

    return-void
.end method


# virtual methods
.method public F(Landroid/content/Context;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/fragment/app/m;->F(Landroid/content/Context;)V

    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/m;->g()Landroidx/fragment/app/p;

    move-result-object p1

    invoke-virtual {p0, p1}, Lq1/m;->g0(Landroidx/fragment/app/p;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const/4 v0, 0x5

    const-string v1, "SupportRMFragment"

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "Unable to register fragment with root"

    invoke-static {v1, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    :goto_0
    return-void
.end method

.method public I()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/m;->H:Z

    .line 2
    iget-object v0, p0, Lq1/m;->X:Lq1/a;

    invoke-virtual {v0}, Lq1/a;->a()V

    invoke-virtual {p0}, Lq1/m;->h0()V

    return-void
.end method

.method public K()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/m;->H:Z

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lq1/m;->c0:Landroidx/fragment/app/m;

    invoke-virtual {p0}, Lq1/m;->h0()V

    return-void
.end method

.method public O()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/m;->H:Z

    .line 2
    iget-object v0, p0, Lq1/m;->X:Lq1/a;

    invoke-virtual {v0}, Lq1/a;->b()V

    return-void
.end method

.method public P()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/m;->H:Z

    .line 2
    iget-object v0, p0, Lq1/m;->X:Lq1/a;

    invoke-virtual {v0}, Lq1/a;->c()V

    return-void
.end method

.method public final g0(Landroidx/fragment/app/p;)V
    .locals 2

    invoke-virtual {p0}, Lq1/m;->h0()V

    invoke-static {p1}, Lx0/c;->b(Landroid/content/Context;)Lx0/c;

    move-result-object v0

    .line 1
    iget-object v0, v0, Lx0/c;->k:Lq1/j;

    .line 2
    invoke-virtual {p1}, Landroidx/fragment/app/p;->m()Landroidx/fragment/app/a0;

    move-result-object p1

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lq1/j;->d(Landroidx/fragment/app/a0;Landroidx/fragment/app/m;)Lq1/m;

    move-result-object p1

    iput-object p1, p0, Lq1/m;->a0:Lq1/m;

    invoke-virtual {p0, p1}, Landroidx/fragment/app/m;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lq1/m;->a0:Lq1/m;

    .line 3
    iget-object p1, p1, Lq1/m;->Z:Ljava/util/Set;

    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public final h0()V
    .locals 1

    iget-object v0, p0, Lq1/m;->a0:Lq1/m;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lq1/m;->Z:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lq1/m;->a0:Lq1/m;

    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Landroidx/fragment/app/m;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{parent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1
    iget-object v1, p0, Landroidx/fragment/app/m;->z:Landroidx/fragment/app/m;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v1, p0, Lq1/m;->c0:Landroidx/fragment/app/m;

    .line 3
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
