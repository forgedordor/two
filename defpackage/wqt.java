package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wqt extends fcyz implements fdat {
    int a;
    final /* synthetic */ wqu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wqt(wqu wquVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = wquVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wqt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r6 == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2 = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        wqu wquVar = this.b;
        this.a = 1;
        Object objA = fdjy.a(new wqs(wquVar, null), this);
        if (objA != obj2) {
            objA = fctx.a;
        }
        if (objA != obj2) {
        }
        return obj2;
        wqu wquVar2 = this.b;
        wul wulVar = (wul) wquVar2.j.b();
        auvw.k(wulVar.b, null, null, new wuk(wulVar, null), 3);
        this.a = 2;
        wsf wsfVar = wquVar2.e;
        Object objA2 = fdin.a(eicg.a(wsfVar.b), new wsd(null, wsfVar), this);
        if (objA2 != obj2) {
            objA2 = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wqt(this.b, fcxyVar);
    }
}
