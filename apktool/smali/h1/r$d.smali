.class public Lh1/r$d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh1/n<",
        "Ljava/lang/Integer;",
        "Landroid/net/Uri;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/r$d;->a:Landroid/content/res/Resources;

    return-void
.end method


# virtual methods
.method public b(Lh1/q;)Lh1/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/q;",
            ")",
            "Lh1/m<",
            "Ljava/lang/Integer;",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    new-instance p1, Lh1/r;

    iget-object v0, p0, Lh1/r$d;->a:Landroid/content/res/Resources;

    sget-object v1, Lh1/t;->a:Lh1/t;

    invoke-direct {p1, v0, v1}, Lh1/r;-><init>(Landroid/content/res/Resources;Lh1/m;)V

    return-object p1
.end method
