.class public abstract Lk1/i;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk1/i$a;,
        Lk1/i$b;,
        Lk1/i$c;
    }
.end annotation


# static fields
.field public static final a:Lk1/i;

.field public static final b:Lk1/i;

.field public static final c:Lk1/i;

.field public static final d:Lk1/i;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lk1/i$c;

    invoke-direct {v0}, Lk1/i$c;-><init>()V

    sput-object v0, Lk1/i;->a:Lk1/i;

    new-instance v0, Lk1/i$b;

    invoke-direct {v0}, Lk1/i$b;-><init>()V

    sput-object v0, Lk1/i;->b:Lk1/i;

    new-instance v1, Lk1/i$a;

    invoke-direct {v1}, Lk1/i$a;-><init>()V

    sput-object v1, Lk1/i;->c:Lk1/i;

    sput-object v0, Lk1/i;->d:Lk1/i;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a(IIII)I
.end method

.method public abstract b(IIII)F
.end method
