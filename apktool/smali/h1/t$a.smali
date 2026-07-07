.class public Lh1/t$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lh1/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lh1/n<",
        "TModel;TModel;>;"
    }
.end annotation


# static fields
.field public static final a:Lh1/t$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lh1/t$a<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lh1/t$a;

    invoke-direct {v0}, Lh1/t$a;-><init>()V

    sput-object v0, Lh1/t$a;->a:Lh1/t$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Lh1/q;)Lh1/m;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh1/q;",
            ")",
            "Lh1/m<",
            "TModel;TModel;>;"
        }
    .end annotation

    sget-object p1, Lh1/t;->a:Lh1/t;

    return-object p1
.end method
