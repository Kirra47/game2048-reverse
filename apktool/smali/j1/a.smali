.class public final Lj1/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements La1/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "La1/m<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final b:La1/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "La1/m<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lj1/a;

    invoke-direct {v0}, Lj1/a;-><init>()V

    sput-object v0, Lj1/a;->b:La1/m;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 0

    return-void
.end method

.method public b(Landroid/content/Context;Ld1/t;II)Ld1/t;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ld1/t<",
            "TT;>;II)",
            "Ld1/t<",
            "TT;>;"
        }
    .end annotation

    return-object p2
.end method
