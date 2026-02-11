package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbzx {
    final /* synthetic */ fbzy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbzx(fbzy fbzyVar) {
        this.a = fbzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        fbzy fbzyVar = this.a;
        if (fbzyVar.c.decrementAndGet() == 0) {
            fbzyVar.b();
        }
    }
}
