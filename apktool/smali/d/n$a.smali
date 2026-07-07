.class public Ld/n$a;
.super Ls/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ld/n;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f0:Ld/n;


# direct methods
.method public constructor <init>(Ld/n;)V
    .locals 0

    iput-object p1, p0, Ld/n$a;->f0:Ld/n;

    invoke-direct {p0}, Ls/d;-><init>()V

    return-void
.end method


# virtual methods
.method public h(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ld/n$a;->f0:Ld/n;

    iget-object p1, p1, Ld/n;->f:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setAlpha(F)V

    iget-object p1, p0, Ld/n$a;->f0:Ld/n;

    iget-object p1, p1, Ld/n;->f:Ld/k;

    iget-object p1, p1, Ld/k;->w:Lg0/q;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lg0/q;->d(Lg0/r;)Lg0/q;

    iget-object p1, p0, Ld/n$a;->f0:Ld/n;

    iget-object p1, p1, Ld/n;->f:Ld/k;

    iput-object v0, p1, Ld/k;->w:Lg0/q;

    return-void
.end method

.method public k(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ld/n$a;->f0:Ld/n;

    iget-object p1, p1, Ld/n;->f:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    return-void
.end method
