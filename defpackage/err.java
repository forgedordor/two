package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class err extends fcyy implements fdat {
    Object a;
    int b;
    final /* synthetic */ etv c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public err(etv etvVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.c = etvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((err) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        if (r9 == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0083, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002f, code lost:
    
        if (r9 != r0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004b -> B:14:0x004e). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        ire ireVar2;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        ise iseVar = null;
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.d;
            iru iruVar = iru.a;
            this.d = ireVar;
            this.b = 1;
            obj = dzm.a(ireVar, false, iruVar, this);
        } else if (i != 1) {
            obj2 = this.a;
            ireVar2 = (ire) this.d;
            fctl.b(obj);
            List list = ((irs) obj).a;
            int size = list.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    iseVar = (ise) list.get(0);
                    break;
                }
                if (!irt.e((ise) list.get(i2))) {
                    break;
                }
                i2++;
            }
            if (iseVar == null) {
                this.c.t(ihs.d(iseVar.c, ((ise) obj2).c));
                return fctx.a;
            }
            iru iruVar2 = iru.a;
            this.d = ireVar2;
            this.a = obj2;
            this.b = 2;
            obj = ireVar2.r(iruVar2, this);
        } else {
            ireVar = (ire) this.d;
            fctl.b(obj);
        }
        this.c.t(0L);
        ireVar2 = ireVar;
        obj2 = (ise) obj;
        if (iseVar == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        err errVar = new err(this.c, fcxyVar);
        errVar.d = obj;
        return errVar;
    }
}
