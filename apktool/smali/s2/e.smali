.class public Ls2/e;
.super Landroidx/activity/result/d;
.source ""


# instance fields
.field public final synthetic f:Landroid/text/TextPaint;

.field public final synthetic g:Landroidx/activity/result/d;

.field public final synthetic h:Ls2/d;


# direct methods
.method public constructor <init>(Ls2/d;Landroid/text/TextPaint;Landroidx/activity/result/d;)V
    .locals 0

    iput-object p1, p0, Ls2/e;->h:Ls2/d;

    iput-object p2, p0, Ls2/e;->f:Landroid/text/TextPaint;

    iput-object p3, p0, Ls2/e;->g:Landroidx/activity/result/d;

    invoke-direct {p0}, Landroidx/activity/result/d;-><init>()V

    return-void
.end method


# virtual methods
.method public o(I)V
    .locals 1

    iget-object v0, p0, Ls2/e;->g:Landroidx/activity/result/d;

    invoke-virtual {v0, p1}, Landroidx/activity/result/d;->o(I)V

    return-void
.end method

.method public p(Landroid/graphics/Typeface;Z)V
    .locals 2

    iget-object v0, p0, Ls2/e;->h:Ls2/d;

    iget-object v1, p0, Ls2/e;->f:Landroid/text/TextPaint;

    invoke-virtual {v0, v1, p1}, Ls2/d;->d(Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    iget-object v0, p0, Ls2/e;->g:Landroidx/activity/result/d;

    invoke-virtual {v0, p1, p2}, Landroidx/activity/result/d;->p(Landroid/graphics/Typeface;Z)V

    return-void
.end method
