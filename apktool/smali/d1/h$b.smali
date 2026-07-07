.class public final Ld1/h$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ld1/i$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ld1/i$a<",
        "TZ;>;"
    }
.end annotation


# instance fields
.field public final a:La1/a;

.field public final synthetic b:Ld1/h;


# direct methods
.method public constructor <init>(Ld1/h;La1/a;)V
    .locals 0

    iput-object p1, p0, Ld1/h$b;->b:Ld1/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Ld1/h$b;->a:La1/a;

    return-void
.end method
