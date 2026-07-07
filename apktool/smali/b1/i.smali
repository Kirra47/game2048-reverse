.class public final Lb1/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb1/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/i$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb1/d<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lk1/o;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Le1/b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lk1/o;

    invoke-direct {v0, p1, p2}, Lk1/o;-><init>(Ljava/io/InputStream;Le1/b;)V

    iput-object v0, p0, Lb1/i;->a:Lk1/o;

    const/high16 p1, 0x500000

    invoke-virtual {v0, p1}, Lk1/o;->mark(I)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb1/i;->a:Lk1/o;

    invoke-virtual {v0}, Lk1/o;->reset()V

    iget-object v0, p0, Lb1/i;->a:Lk1/o;

    return-object v0
.end method

.method public b()V
    .locals 1

    iget-object v0, p0, Lb1/i;->a:Lk1/o;

    invoke-virtual {v0}, Lk1/o;->z()V

    return-void
.end method
