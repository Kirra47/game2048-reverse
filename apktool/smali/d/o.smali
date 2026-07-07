.class public Ld/o;
.super Ls/d;
.source ""


# instance fields
.field public final synthetic f0:Ld/k;


# direct methods
.method public constructor <init>(Ld/k;)V
    .locals 0

    iput-object p1, p0, Ld/o;->f0:Ld/k;

    invoke-direct {p0}, Ls/d;-><init>()V

    return-void
.end method


# virtual methods
.method public h(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setAlpha(F)V

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iget-object p1, p1, Ld/k;->w:Lg0/q;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lg0/q;->d(Lg0/r;)Lg0/q;

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iput-object v0, p1, Ld/k;->w:Lg0/q;

    return-void
.end method

.method public k(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v0, 0x20

    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->sendAccessibilityEvent(I)V

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_0

    iget-object p1, p0, Ld/o;->f0:Ld/k;

    iget-object p1, p1, Ld/k;->t:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    sget-object v0, Lg0/o;->a:Ljava/util/WeakHashMap;

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->requestApplyInsets()V

    :cond_0
    return-void
.end method
