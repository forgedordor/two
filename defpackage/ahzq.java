package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahzq extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ ahzs c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahzq(ahzs ahzsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = ahzsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahzq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cb, code lost:
    
        if (r2.a(r11, r10) != r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ArrayList arrayList;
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
            arrayList = obj2;
            ahzs ahzsVar = this.c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : (Iterable) obj) {
                if (cswl.a(ahzsVar.b).b > ((ahto) obj3).g) {
                    arrayList2.add(obj3);
                }
            }
            ahzsVar.c.b("Found %d executions waiting for reprompt after package replaced", new Integer(arrayList2.size()));
            List listAh = fcva.ah(arrayList, arrayList2);
            this.a = null;
            this.b = 3;
        }
        ahzs ahzsVar2 = this.c;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : (Iterable) obj) {
            if (cswl.a(ahzsVar2.b).b > ((ahto) obj4).g) {
                arrayList3.add(obj4);
            }
        }
        ahzsVar2.c.b("Found %d executions waiting for app update after boot complete", new Integer(arrayList3.size()));
        ahwd ahwdVar2 = (ahwd) ahzsVar2.a.b();
        this.a = arrayList3;
        this.b = 2;
        obj = ahwdVar2.l(this);
        if (obj != fcylVar) {
            arrayList = arrayList3;
            ahzs ahzsVar3 = this.c;
            ArrayList arrayList22 = new ArrayList();
            while (r11.hasNext()) {
            }
            ahzsVar3.c.b("Found %d executions waiting for reprompt after package replaced", new Integer(arrayList22.size()));
            List listAh2 = fcva.ah(arrayList, arrayList22);
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ahzq(this.c, fcxyVar);
    }
}
