package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbuk implements lvh {
    final /* synthetic */ fbsj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbuk(fbsj fbsjVar) {
        this.a = fbsjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvh
    public final void gL(lvj lvjVar, lva lvaVar) {
        if (lvaVar == lva.ON_DESTROY) {
            lvjVar.P().d(this);
            this.a.b();
        }
    }
}
