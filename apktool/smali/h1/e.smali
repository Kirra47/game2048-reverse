.class public Lh1/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh1/e$b;,
        Lh1/e$e;,
        Lh1/e$a;,
        Lh1/e$c;,
        Lh1/e$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Data:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lh1/m<",
        "Ljava/io/File;",
        "TData;>;"
    }
.end annotation


# instance fields
.field public final a:Lh1/e$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/e$d<",
            "TData;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lh1/e$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/e$d<",
            "TData;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/e;->a:Lh1/e$d;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILa1/j;)Lh1/m$a;
    .locals 1

    check-cast p1, Ljava/io/File;

    .line 1
    new-instance p2, Lh1/m$a;

    new-instance p3, Lw1/b;

    invoke-direct {p3, p1}, Lw1/b;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lh1/e$c;

    iget-object v0, p0, Lh1/e;->a:Lh1/e$d;

    invoke-direct {p4, p1, v0}, Lh1/e$c;-><init>(Ljava/io/File;Lh1/e$d;)V

    invoke-direct {p2, p3, p4}, Lh1/m$a;-><init>(La1/h;Lb1/c;)V

    return-object p2
.end method

.method public bridge synthetic b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Ljava/io/File;

    const/4 p1, 0x1

    return p1
.end method
