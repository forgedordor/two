package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avmb extends fcyz implements fdap {
    int a;
    final /* synthetic */ avmg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avmb(avmg avmgVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = avmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            avmg avmgVar = this.b;
            avma avmaVar = new avma(avmgVar, null);
            this.a = 1;
            if (fdin.a(avmgVar.b, avmaVar, this) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new avmb(this.b, (fcxy) obj).b(fctx.a);
    }
}
