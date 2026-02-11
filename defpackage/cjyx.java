package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjyx extends fcyz implements fdat {
    int a;
    final /* synthetic */ cjzf b;
    final /* synthetic */ dggn c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjyx(fcxy fcxyVar, cjzf cjzfVar, dggn dggnVar) {
        super(2, fcxyVar);
        this.b = cjzfVar;
        this.c = dggnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjyx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        cjzf cjzfVar;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            cjzfVar = (cjzf) this.d;
            fctl.b(obj);
        } else {
            fctl.b(obj);
            cjzf cjzfVar2 = this.b;
            this.d = cjzfVar2;
            this.a = 1;
            Object objM = cjzfVar2.m(this);
            if (objM == fcylVar) {
                return fcylVar;
            }
            cjzfVar = cjzfVar2;
            obj = objM;
        }
        return Boolean.valueOf(cjzfVar.p((cjzm) obj).containsKey(this.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cjyx cjyxVar = new cjyx(fcxyVar, this.b, this.c);
        cjyxVar.d = obj;
        return cjyxVar;
    }
}
