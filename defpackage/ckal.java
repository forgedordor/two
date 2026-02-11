package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckal extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckbk b;
    final /* synthetic */ dggn c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckal(fcxy fcxyVar, ckbk ckbkVar, dggn dggnVar) {
        super(2, fcxyVar);
        this.b = ckbkVar;
        this.c = dggnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckal) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ckbk ckbkVar;
        boolean z;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            ckbkVar = (ckbk) this.d;
            fctl.b(obj);
        } else {
            fctl.b(obj);
            ckbk ckbkVar2 = this.b;
            this.d = ckbkVar2;
            this.a = 1;
            Object objW = ckbkVar2.w(this);
            if (objW == fcylVar) {
                return fcylVar;
            }
            ckbkVar = ckbkVar2;
            obj = objW;
        }
        dggn dggnVar = this.c;
        Map map = (Map) obj;
        if (ckbkVar.o()) {
            Object objP = map.get(dggnVar);
            if (objP == null) {
                objP = ckbkVar.p(dggnVar);
            }
            z = objP == ckcc.PER_SIM_TOGGLE_STATE_ENABLED;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ckal ckalVar = new ckal(fcxyVar, this.b, this.c);
        ckalVar.d = obj;
        return ckalVar;
    }
}
