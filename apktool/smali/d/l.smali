.class public Ld/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lg0/k;


# instance fields
.field public final synthetic a:Ld/k;


# direct methods
.method public constructor <init>(Ld/k;)V
    .locals 0

    iput-object p1, p0, Ld/l;->a:Ld/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lg0/t;)Lg0/t;
    .locals 4

    invoke-virtual {p2}, Lg0/t;->d()I

    move-result v0

    iget-object v1, p0, Ld/l;->a:Ld/k;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, v2}, Ld/k;->X(Lg0/t;Landroid/graphics/Rect;)I

    move-result v1

    if-eq v0, v1, :cond_0

    invoke-virtual {p2}, Lg0/t;->b()I

    move-result v0

    invoke-virtual {p2}, Lg0/t;->c()I

    move-result v2

    invoke-virtual {p2}, Lg0/t;->a()I

    move-result v3

    invoke-virtual {p2, v0, v1, v2, v3}, Lg0/t;->g(IIII)Lg0/t;

    move-result-object p2

    :cond_0
    invoke-static {p1, p2}, Lg0/o;->o(Landroid/view/View;Lg0/t;)Lg0/t;

    move-result-object p1

    return-object p1
.end method
