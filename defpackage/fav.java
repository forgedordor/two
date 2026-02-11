package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fav extends fcyy implements fdat {
    Object a;
    int b;
    final /* synthetic */ fbh c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fav(fbh fbhVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.c = fbhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fav) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (r12 != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (r12 != r0) goto L9;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0044 -> B:13:0x0047). Please report as a decompilation issue!!! */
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
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.d;
            this.d = ireVar;
            this.b = 1;
            obj = dzm.g(ireVar, null, this, 2);
        } else {
            if (i != 1) {
                obj2 = this.a;
                ireVar2 = (ire) this.d;
                fctl.b(obj);
                List list = ((irs) obj).a;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ise iseVar = (ise) list.get(i2);
                    if (isd.b(iseVar.a, ((ise) obj2).a) && iseVar.d) {
                        this.d = ireVar2;
                        this.a = obj2;
                        this.b = 2;
                        obj = ireVar2.r(iru.b, this);
                    }
                }
                this.c.e();
                return fctx.a;
            }
            ireVar = (ire) this.d;
            fctl.b(obj);
        }
        fbh fbhVar = this.c;
        ise iseVar2 = (ise) obj;
        long j = iseVar2.c;
        fbhVar.f();
        ireVar2 = ireVar;
        obj2 = iseVar2;
        this.d = ireVar2;
        this.a = obj2;
        this.b = 2;
        obj = ireVar2.r(iru.b, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fav favVar = new fav(this.c, fcxyVar);
        favVar.d = obj;
        return favVar;
    }
}
