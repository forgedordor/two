package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lzs implements Runnable {
    final /* synthetic */ Object a;
    final /* synthetic */ lzt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lzs(lzt lztVar, Object obj) {
        this.b = lztVar;
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        lzt lztVar = this.b;
        Object obj = this.a;
        if (lztVar.f()) {
            lztVar.b(obj);
        } else {
            lztVar.c(obj);
        }
        lztVar.f = 3;
    }
}
