.class public final Lh3/a;
.super Ls3/c;
.source ""

# interfaces
.implements Lr3/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls3/c;",
        "Lr3/b<",
        "Ljava/lang/Integer;",
        "Lm3/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic g:Landroid/view/View;

.field public final synthetic h:Landroidx/fragment/app/p;


# direct methods
.method public constructor <init>(Landroid/view/View;Landroidx/fragment/app/p;)V
    .locals 0

    iput-object p1, p0, Lh3/a;->g:Landroid/view/View;

    iput-object p2, p0, Lh3/a;->h:Landroidx/fragment/app/p;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Ls3/c;-><init>(I)V

    return-void
.end method


# virtual methods
.method public m(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    .line 1
    iget-object v0, p0, Lh3/a;->h:Landroidx/fragment/app/p;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    if-eqz v0, :cond_1

    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->softInputMode:I

    and-int/lit8 v1, v0, -0x11

    const/4 v2, 0x0

    or-int/2addr v1, v2

    const/4 v3, 0x1

    if-eq v0, v1, :cond_0

    const/4 v2, 0x1

    :cond_0
    if-ne v2, v3, :cond_1

    iget-object v0, p0, Lh3/a;->g:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Lh3/a;->g:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    sub-int/2addr v1, p1

    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    iget-object p1, p0, Lh3/a;->g:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 2
    :cond_1
    sget-object p1, Lm3/g;->a:Lm3/g;

    return-object p1
.end method
