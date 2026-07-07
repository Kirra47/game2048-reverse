.class public final Lh1/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/j$a;,
        Lh1/j$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh1/m<",
        "Landroid/net/Uri;",
        "Ljava/io/File;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/j;->a:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Lh1/m$a;
    .locals 1

    check-cast p1, Landroid/net/Uri;

    .line 1
    new-instance p2, Lh1/m$a;

    new-instance p3, Lw1/b;

    invoke-direct {p3, p1}, Lw1/b;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lh1/j$b;

    iget-object v0, p0, Lh1/j;->a:Landroid/content/Context;

    invoke-direct {p4, v0, p1}, Lh1/j$b;-><init>(Landroid/content/Context;Landroid/net/Uri;)V

    invoke-direct {p2, p3, p4}, Lh1/m$a;-><init>(La1/h;Lb1/c;)V

    return-object p2
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Landroid/net/Uri;

    .line 1
    invoke-static {p1}, Ls/d;->O(Landroid/net/Uri;)Z

    move-result p1

    return p1
.end method
