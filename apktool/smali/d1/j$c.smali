.class public Ld1/j$c;
.super Ld1/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ld1/j;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public b()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public c(La1/a;)Z
    .locals 1

    sget-object v0, La1/a;->g:La1/a;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public d(ZLa1/a;La1/c;)Z
    .locals 0

    if-eqz p1, :cond_0

    sget-object p1, La1/a;->h:La1/a;

    if-eq p2, p1, :cond_1

    :cond_0
    sget-object p1, La1/a;->f:La1/a;

    if-ne p2, p1, :cond_2

    :cond_1
    sget-object p1, La1/c;->g:La1/c;

    if-ne p3, p1, :cond_2

    const/4 p1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
