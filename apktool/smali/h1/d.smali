.class public final Lh1/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/d$c;,
        Lh1/d$b;,
        Lh1/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lh1/m<",
        "Ljava/lang/String;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final a:Lh1/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/d$a<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lh1/d$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/d$a<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/d;->a:Lh1/d$a;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Lh1/m$a;
    .locals 1

    check-cast p1, Ljava/lang/String;

    .line 1
    new-instance p2, Lh1/m$a;

    new-instance p3, Lw1/b;

    invoke-direct {p3, p1}, Lw1/b;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lh1/d$b;

    iget-object v0, p0, Lh1/d;->a:Lh1/d$a;

    invoke-direct {p4, p1, v0}, Lh1/d$b;-><init>(Ljava/lang/String;Lh1/d$a;)V

    invoke-direct {p2, p3, p4}, Lh1/m$a;-><init>(La1/h;Lb1/c;)V

    return-object p2
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 1

    check-cast p1, Ljava/lang/String;

    const-string v0, "data:image"

    .line 1
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
