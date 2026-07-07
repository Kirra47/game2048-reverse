.class public Landroidx/appcompat/widget/b1$a;
.super Ls/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/widget/b1;->q(IJ)Lg0/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public f0:Z

.field public final synthetic g0:I

.field public final synthetic h0:Landroidx/appcompat/widget/b1;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/b1;I)V
    .locals 0

    iput-object p1, p0, Landroidx/appcompat/widget/b1$a;->h0:Landroidx/appcompat/widget/b1;

    iput p2, p0, Landroidx/appcompat/widget/b1$a;->g0:I

    invoke-direct {p0}, Ls/d;-><init>()V

    const/4 p1, 0x0

    iput-boolean p1, p0, Landroidx/appcompat/widget/b1$a;->f0:Z

    return-void
.end method


# virtual methods
.method public h(Landroid/view/View;)V
    .locals 1

    iget-boolean p1, p0, Landroidx/appcompat/widget/b1$a;->f0:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/appcompat/widget/b1$a;->h0:Landroidx/appcompat/widget/b1;

    iget-object p1, p1, Landroidx/appcompat/widget/b1;->a:Landroidx/appcompat/widget/Toolbar;

    iget v0, p0, Landroidx/appcompat/widget/b1$a;->g0:I

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setVisibility(I)V

    :cond_0
    return-void
.end method

.method public k(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Landroidx/appcompat/widget/b1$a;->h0:Landroidx/appcompat/widget/b1;

    iget-object p1, p1, Landroidx/appcompat/widget/b1;->a:Landroidx/appcompat/widget/Toolbar;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setVisibility(I)V

    return-void
.end method

.method public m(Landroid/view/View;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/appcompat/widget/b1$a;->f0:Z

    return-void
.end method
