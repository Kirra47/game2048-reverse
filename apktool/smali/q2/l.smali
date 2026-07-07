.class public final Lq2/l;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lg0/k;


# instance fields
.field public final synthetic a:Lq2/n$a;

.field public final synthetic b:Lq2/n$b;


# direct methods
.method public constructor <init>(Lq2/n$a;Lq2/n$b;)V
    .locals 0

    iput-object p1, p0, Lq2/l;->a:Lq2/n$a;

    iput-object p2, p0, Lq2/l;->b:Lq2/n$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lg0/t;)Lg0/t;
    .locals 2

    iget-object p1, p0, Lq2/l;->a:Lq2/n$a;

    iget-object v0, p0, Lq2/l;->b:Lq2/n$b;

    .line 1
    iget v0, v0, Lq2/n$b;->a:I

    .line 2
    check-cast p1, Le2/b;

    .line 3
    iget-object v0, p1, Le2/b;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 4
    iget-object v1, p2, Lg0/t;->a:Lg0/t$k;

    invoke-virtual {v1}, Lg0/t$k;->f()Lz/b;

    move-result-object v1

    .line 5
    iget v1, v1, Lz/b;->d:I

    .line 6
    iput v1, v0, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->j:I

    .line 7
    iget-object p1, p1, Le2/b;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->J(Z)V

    return-object p2
.end method
