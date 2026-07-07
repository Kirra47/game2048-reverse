.class public Ld2/a;
.super Landroid/widget/FrameLayout;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld2/a$c;,
        Ld2/a$a;,
        Ld2/a$b;
    }
.end annotation


# instance fields
.field public f:Landroid/content/res/ColorStateList;

.field public g:Landroid/view/MenuInflater;


# direct methods
.method private getMenuInflater()Landroid/view/MenuInflater;
    .locals 2

    iget-object v0, p0, Ld2/a;->g:Landroid/view/MenuInflater;

    if-nez v0, :cond_0

    new-instance v0, Lh/f;

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lh/f;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Ld2/a;->g:Landroid/view/MenuInflater;

    :cond_0
    iget-object v0, p0, Ld2/a;->g:Landroid/view/MenuInflater;

    return-object v0
.end method


# virtual methods
.method public getItemBackground()Landroid/graphics/drawable/Drawable;
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getItemBackgroundResource()I
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    throw v0
.end method

.method public getItemIconSize()I
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getItemIconTintList()Landroid/content/res/ColorStateList;
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getItemRippleColor()Landroid/content/res/ColorStateList;
    .locals 1

    iget-object v0, p0, Ld2/a;->f:Landroid/content/res/ColorStateList;

    return-object v0
.end method

.method public getItemTextAppearanceActive()I
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getItemTextAppearanceInactive()I
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getItemTextColor()Landroid/content/res/ColorStateList;
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getLabelVisibilityMode()I
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public getMaxItemCount()I
    .locals 1

    const/4 v0, 0x5

    return v0
.end method

.method public getMenu()Landroid/view/Menu;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getSelectedItemId()I
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public onAttachedToWindow()V
    .locals 2

    invoke-super {p0}, Landroid/widget/FrameLayout;->onAttachedToWindow()V

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v1, v0, Lv2/f;

    if-eqz v1, :cond_0

    check-cast v0, Lv2/f;

    invoke-static {p0, v0}, Lv2/e;->S(Landroid/view/View;Lv2/f;)V

    :cond_0
    return-void
.end method

.method public onRestoreInstanceState(Landroid/os/Parcelable;)V
    .locals 1

    instance-of v0, p1, Ld2/a$c;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    return-void

    :cond_0
    check-cast p1, Ld2/a$c;

    .line 1
    iget-object p1, p1, Ll0/a;->f:Landroid/os/Parcelable;

    .line 2
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onRestoreInstanceState(Landroid/os/Parcelable;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public onSaveInstanceState()Landroid/os/Parcelable;
    .locals 2

    invoke-super {p0}, Landroid/widget/FrameLayout;->onSaveInstanceState()Landroid/os/Parcelable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const/4 v0, 0x0

    throw v0

    .line 1
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "superState must not be null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public setElevation(F)V
    .locals 0

    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setElevation(F)V

    invoke-static {p0, p1}, Lv2/e;->P(Landroid/view/View;F)V

    return-void
.end method

.method public setItemBackground(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemBackgroundResource(I)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemHorizontalTranslationEnabled(Z)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemIconSize(I)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemIconSizeRes(I)V
    .locals 1

    invoke-virtual {p0}, Landroid/widget/FrameLayout;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    invoke-virtual {p0, p1}, Ld2/a;->setItemIconSize(I)V

    return-void
.end method

.method public setItemIconTintList(Landroid/content/res/ColorStateList;)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemRippleColor(Landroid/content/res/ColorStateList;)V
    .locals 4

    iget-object v0, p0, Ld2/a;->f:Landroid/content/res/ColorStateList;

    if-ne v0, p1, :cond_0

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    iput-object p1, p0, Ld2/a;->f:Landroid/content/res/ColorStateList;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x2

    new-array v1, v0, [[I

    new-array v0, v0, [I

    const/4 v2, 0x0

    .line 1
    sget-object v3, Lt2/a;->c:[I

    aput-object v3, v1, v2

    sget-object v3, Lt2/a;->b:[I

    invoke-static {p1, v3}, Lt2/a;->a(Landroid/content/res/ColorStateList;[I)I

    move-result v3

    aput v3, v0, v2

    const/4 v2, 0x1

    sget-object v3, Landroid/util/StateSet;->NOTHING:[I

    aput-object v3, v1, v2

    sget-object v3, Lt2/a;->a:[I

    invoke-static {p1, v3}, Lt2/a;->a(Landroid/content/res/ColorStateList;[I)I

    move-result p1

    aput p1, v0, v2

    new-instance p1, Landroid/content/res/ColorStateList;

    invoke-direct {p1, v1, v0}, Landroid/content/res/ColorStateList;-><init>([[I[I)V

    .line 2
    new-instance v0, Landroid/graphics/drawable/RippleDrawable;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1, v1}, Landroid/graphics/drawable/RippleDrawable;-><init>(Landroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    throw v1
.end method

.method public setItemTextAppearanceActive(I)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemTextAppearanceInactive(I)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setItemTextColor(Landroid/content/res/ColorStateList;)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setLabelVisibilityMode(I)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method

.method public setOnNavigationItemReselectedListener(Ld2/a$a;)V
    .locals 0

    return-void
.end method

.method public setOnNavigationItemSelectedListener(Ld2/a$b;)V
    .locals 0

    return-void
.end method

.method public setSelectedItemId(I)V
    .locals 0

    const/4 p1, 0x0

    throw p1
.end method
