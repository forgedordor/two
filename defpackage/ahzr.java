package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahzr extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ahzs c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahzr(ahzs ahzsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ahzsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahzr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x007a, code lost:
    
        if (r2.a(r8, r7) != r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ahwd ahwdVar = (ahwd) this.c.a.b();
            this.b = 1;
            obj = ahwdVar.k(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            list = obj2;
            ahzs ahzsVar = this.c;
            List list2 = (List) obj;
            ahzsVar.c.b("Found %d executions waiting for reprompt after package replaced", new Integer(list2.size()));
            List listAh = fcva.ah(list, list2);
            this.a = null;
            this.b = 3;
        }
        ahzs ahzsVar2 = this.c;
        List list3 = (List) obj;
        ahzsVar2.c.b("Found %d executions waiting for app update after package replaced", new Integer(list3.size()));
        ahwd ahwdVar2 = (ahwd) ahzsVar2.a.b();
        this.a = list3;
        this.b = 2;
        Object objL = ahwdVar2.l(this);
        if (objL != fcylVar) {
            list = list3;
            obj = objL;
            ahzs ahzsVar3 = this.c;
            List list22 = (List) obj;
            ahzsVar3.c.b("Found %d executions waiting for reprompt after package replaced", new Integer(list22.size()));
            List listAh2 = fcva.ah(list, list22);
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ahzr(this.c, fcxyVar);
    }
}
