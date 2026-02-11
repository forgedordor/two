package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dkf extends fcyy implements fdat {
    int a;
    final /* synthetic */ dkh b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkf(dkh dkhVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = dkhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dkf) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        if (r13 != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r13 != r0) goto L9;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0041 -> B:13:0x0044). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.c;
            this.c = ireVar;
            this.a = 1;
            obj = dzm.g(ireVar, null, this, 2);
        } else if (i != 1) {
            ireVar = (ire) this.c;
            fctl.b(obj);
            List list = ((irs) obj).a;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                Object obj3 = list.get(i3);
                if (((ise) obj3).d) {
                    arrayList.add(obj3);
                }
            }
            dkh dkhVar = this.b;
            int size2 = arrayList.size();
            while (true) {
                if (i2 >= size2) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList.get(i2);
                if (isd.b(((ise) obj2).a, dkhVar.c)) {
                    break;
                }
                i2++;
            }
            ise iseVar = (ise) obj2;
            if (iseVar == null) {
                iseVar = (ise) fcva.P(arrayList);
            }
            if (iseVar != null) {
                dkhVar.c = iseVar.a;
                dkhVar.a = iseVar.c;
            }
            if (arrayList.isEmpty()) {
                dkhVar.c = -1L;
                return fctx.a;
            }
            this.c = ireVar;
            this.a = 2;
            obj = ireVar.r(iru.b, this);
        } else {
            ireVar = (ire) this.c;
            fctl.b(obj);
        }
        dkh dkhVar2 = this.b;
        ise iseVar2 = (ise) obj;
        dkhVar2.c = iseVar2.a;
        dkhVar2.a = iseVar2.c;
        this.c = ireVar;
        this.a = 2;
        obj = ireVar.r(iru.b, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dkf dkfVar = new dkf(this.b, fcxyVar);
        dkfVar.c = obj;
        return dkfVar;
    }
}
