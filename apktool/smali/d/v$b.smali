.class public Ld/v$b;
.super Ls/d;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic f0:Ld/v;


# direct methods
.method public constructor <init>(Ld/v;)V
    .locals 0

    iput-object p1, p0, Ld/v$b;->f0:Ld/v;

    invoke-direct {p0}, Ls/d;-><init>()V

    return-void
.end method


# virtual methods
.method public h(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Ld/v$b;->f0:Ld/v;

    const/4 v0, 0x0

    iput-object v0, p1, Ld/v;->t:Lh/g;

    iget-object p1, p1, Ld/v;->d:Landroidx/appcompat/widget/ActionBarContainer;

    invoke-virtual {p1}, Landroid/widget/FrameLayout;->requestLayout()V

    return-void
.end method
