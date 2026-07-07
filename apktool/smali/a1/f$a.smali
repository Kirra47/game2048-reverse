.class public final enum La1/f$a;
.super Ljava/lang/Enum;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = La1/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "La1/f$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum g:La1/f$a;

.field public static final enum h:La1/f$a;

.field public static final enum i:La1/f$a;

.field public static final enum j:La1/f$a;

.field public static final enum k:La1/f$a;

.field public static final enum l:La1/f$a;

.field public static final enum m:La1/f$a;

.field public static final synthetic n:[La1/f$a;


# instance fields
.field public final f:Z


# direct methods
.method public static constructor <clinit>()V
    .locals 16

    new-instance v0, La1/f$a;

    const-string v1, "GIF"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v0, La1/f$a;->g:La1/f$a;

    new-instance v1, La1/f$a;

    const-string v4, "JPEG"

    invoke-direct {v1, v4, v3, v2}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v1, La1/f$a;->h:La1/f$a;

    new-instance v4, La1/f$a;

    const-string v5, "RAW"

    const/4 v6, 0x2

    invoke-direct {v4, v5, v6, v2}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    new-instance v5, La1/f$a;

    const-string v7, "PNG_A"

    const/4 v8, 0x3

    invoke-direct {v5, v7, v8, v3}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v5, La1/f$a;->i:La1/f$a;

    new-instance v7, La1/f$a;

    const-string v9, "PNG"

    const/4 v10, 0x4

    invoke-direct {v7, v9, v10, v2}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v7, La1/f$a;->j:La1/f$a;

    new-instance v9, La1/f$a;

    const-string v11, "WEBP_A"

    const/4 v12, 0x5

    invoke-direct {v9, v11, v12, v3}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v9, La1/f$a;->k:La1/f$a;

    new-instance v11, La1/f$a;

    const-string v13, "WEBP"

    const/4 v14, 0x6

    invoke-direct {v11, v13, v14, v2}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v11, La1/f$a;->l:La1/f$a;

    new-instance v13, La1/f$a;

    const-string v15, "UNKNOWN"

    const/4 v14, 0x7

    invoke-direct {v13, v15, v14, v2}, La1/f$a;-><init>(Ljava/lang/String;IZ)V

    sput-object v13, La1/f$a;->m:La1/f$a;

    const/16 v15, 0x8

    new-array v15, v15, [La1/f$a;

    aput-object v0, v15, v2

    aput-object v1, v15, v3

    aput-object v4, v15, v6

    aput-object v5, v15, v8

    aput-object v7, v15, v10

    aput-object v9, v15, v12

    const/4 v0, 0x6

    aput-object v11, v15, v0

    aput-object v13, v15, v14

    sput-object v15, La1/f$a;->n:[La1/f$a;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)V"
        }
    .end annotation

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-boolean p3, p0, La1/f$a;->f:Z

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)La1/f$a;
    .locals 1

    const-class v0, La1/f$a;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, La1/f$a;

    return-object p0
.end method

.method public static values()[La1/f$a;
    .locals 1

    sget-object v0, La1/f$a;->n:[La1/f$a;

    invoke-virtual {v0}, [La1/f$a;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [La1/f$a;

    return-object v0
.end method
