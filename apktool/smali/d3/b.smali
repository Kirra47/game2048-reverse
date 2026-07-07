.class public final enum Ld3/b;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Ld3/b;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum f:Ld3/b;

.field public static final enum g:Ld3/b;

.field public static final synthetic h:[Ld3/b;


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    new-instance v0, Ld3/b;

    const-string v1, "OnErrorDiscard"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Ld3/b;-><init>(Ljava/lang/String;I)V

    sput-object v0, Ld3/b;->f:Ld3/b;

    new-instance v1, Ld3/b;

    const-string v3, "OnErrorRecover"

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Ld3/b;-><init>(Ljava/lang/String;I)V

    sput-object v1, Ld3/b;->g:Ld3/b;

    const/4 v3, 0x2

    new-array v3, v3, [Ld3/b;

    aput-object v0, v3, v2

    aput-object v1, v3, v4

    sput-object v3, Ld3/b;->h:[Ld3/b;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Ld3/b;
    .locals 1

    const-class v0, Ld3/b;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Ld3/b;

    return-object p0
.end method

.method public static values()[Ld3/b;
    .locals 1

    sget-object v0, Ld3/b;->h:[Ld3/b;

    invoke-virtual {v0}, [Ld3/b;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ld3/b;

    return-object v0
.end method
