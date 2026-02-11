package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzvk implements caar {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((bzzx) obj).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(bzvm bzvmVar, fcxy fcxyVar) throws Throwable {
        bzvj bzvjVar;
        if (fcxyVar instanceof bzvj) {
            bzvjVar = (bzvj) fcxyVar;
            int i = bzvjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzvjVar.c = i - Integer.MIN_VALUE;
            } else {
                bzvjVar = new bzvj(this, fcxyVar);
            }
        }
        Object obj = bzvjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzvjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarAh = bzvmVar.fr().ah(4);
            bzvjVar.c = 1;
            if (fdxs.c(eijuVarAh, bzvjVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b((bzvm) obj, fcxyVar);
    }
}
