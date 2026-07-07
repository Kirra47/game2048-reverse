.class public final Ls2/a;
.super Landroidx/activity/result/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls2/a$a;
    }
.end annotation


# instance fields
.field public final f:Landroid/graphics/Typeface;

.field public final g:Ls2/a$a;

.field public h:Z


# direct methods
.method public constructor <init>(Ls2/a$a;Landroid/graphics/Typeface;)V
    .locals 0

    invoke-direct {p0}, Landroidx/activity/result/d;-><init>()V

    iput-object p2, p0, Ls2/a;->f:Landroid/graphics/Typeface;

    iput-object p1, p0, Ls2/a;->g:Ls2/a$a;

    return-void
.end method


# virtual methods
.method public o(I)V
    .locals 0

    iget-object p1, p0, Ls2/a;->f:Landroid/graphics/Typeface;

    invoke-virtual {p0, p1}, Ls2/a;->t(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public p(Landroid/graphics/Typeface;Z)V
    .locals 0

    invoke-virtual {p0, p1}, Ls2/a;->t(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public final t(Landroid/graphics/Typeface;)V
    .locals 3

    iget-boolean v0, p0, Ls2/a;->h:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Ls2/a;->g:Ls2/a$a;

    check-cast v0, Lq2/b;

    .line 1
    iget-object v0, v0, Lq2/b;->a:Lq2/c;

    .line 2
    iget-object v1, v0, Lq2/c;->v:Ls2/a;

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    .line 3
    iput-boolean v2, v1, Ls2/a;->h:Z

    .line 4
    :cond_0
    iget-object v1, v0, Lq2/c;->s:Landroid/graphics/Typeface;

    if-eq v1, p1, :cond_1

    iput-object p1, v0, Lq2/c;->s:Landroid/graphics/Typeface;

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    .line 5
    invoke-virtual {v0}, Lq2/c;->k()V

    :cond_2
    return-void
.end method
