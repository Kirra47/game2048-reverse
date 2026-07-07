.class public Ld1/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lf1/a$b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<DataType:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lf1/a$b;"
    }
.end annotation


# instance fields
.field public final a:La1/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/d<",
            "TDataType;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TDataType;"
        }
    .end annotation
.end field

.field public final c:La1/j;


# direct methods
.method public constructor <init>(La1/d;Ljava/lang/Object;La1/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "La1/d<",
            "TDataType;>;TDataType;",
            "La1/j;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld1/e;->a:La1/d;

    iput-object p2, p0, Ld1/e;->b:Ljava/lang/Object;

    iput-object p3, p0, Ld1/e;->c:La1/j;

    return-void
.end method
