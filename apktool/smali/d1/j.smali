.class public abstract Ld1/j;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ld1/j;

.field public static final b:Ld1/j;

.field public static final c:Ld1/j;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ld1/j$a;

    invoke-direct {v0}, Ld1/j$a;-><init>()V

    sput-object v0, Ld1/j;->a:Ld1/j;

    new-instance v0, Ld1/j$b;

    invoke-direct {v0}, Ld1/j$b;-><init>()V

    sput-object v0, Ld1/j;->b:Ld1/j;

    new-instance v0, Ld1/j$c;

    invoke-direct {v0}, Ld1/j$c;-><init>()V

    sput-object v0, Ld1/j;->c:Ld1/j;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b()Z
.end method

.method public abstract c(La1/a;)Z
.end method

.method public abstract d(ZLa1/a;La1/c;)Z
.end method
