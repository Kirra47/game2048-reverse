.class public Lh1/r$b;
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
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh1/n<",
        "Ljava/lang/Integer;",
        "Landroid/os/ParcelFileDescriptor;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/r$b;->a:Landroid/content/res/Resources;

    return-void
.end method


# virtual methods
.method public b(Lh1/q;)Lh1/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/q;",
            ")",
            "Lh1/m<",
            "Ljava/lang/Integer;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    new-instance v0, Lh1/r;

    iget-object v1, p0, Lh1/r$b;->a:Landroid/content/res/Resources;

    const-class v2, Landroid/net/Uri;

    const-class v3, Landroid/os/ParcelFileDescriptor;

    invoke-virtual {p1, v2, v3}, Lh1/q;->b(Ljava/lang/Class;Ljava/lang/Class;)Lh1/m;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lh1/r;-><init>(Landroid/content/res/Resources;Lh1/m;)V

    return-object v0
.end method
