package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dzk extends fcyy implements fdat {
    int a;
    final /* synthetic */ iru b;
    final /* synthetic */ fdci c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dzk(iru iruVar, fdci fdciVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = iruVar;
        this.c = fdciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dzk) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (defpackage.dzn.a(r13) == false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        r12.c.a = defpackage.dvr.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        r13 = r4.size();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r5 >= r13) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        r6 = (defpackage.ise) r4.get(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r6.c() != false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (defpackage.irt.g(r6, r1.b(), r1.a()) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        r12.c.a = defpackage.dvp.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        r13 = defpackage.iru.c;
        r12.d = r1;
        r12.a = 2;
        r13 = r1.r(r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008d, code lost:
    
        if (r13 != r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        r12.c.a = defpackage.dvp.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c8, code lost:
    
        return defpackage.fctx.a;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008d -> B:30:0x0090). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        ire ireVar2;
        int size;
        int i;
        Object objR;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        if (i2 == 0) {
            fctl.b(obj);
            ireVar = (ire) this.d;
            this.d = ireVar;
            this.a = 1;
            objR = ireVar.r(this.b, this);
            if (objR != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            ireVar2 = (ire) this.d;
            fctl.b(obj);
            irs irsVar = (irs) obj;
            List list = irsVar.a;
            size = list.size();
            i = 0;
            while (true) {
                if (i >= size) {
                }
                i++;
            }
            return fcylVar;
        }
        ireVar2 = (ire) this.d;
        fctl.b(obj);
        List list2 = ((irs) obj).a;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (((ise) list2.get(i3)).c()) {
                break;
            }
        }
        ireVar = ireVar2;
        this.d = ireVar;
        this.a = 1;
        objR = ireVar.r(this.b, this);
        if (objR != fcylVar) {
            ireVar2 = ireVar;
            obj = objR;
            irs irsVar2 = (irs) obj;
            List list3 = irsVar2.a;
            size = list3.size();
            i = 0;
            while (true) {
                if (i >= size) {
                    this.c.a = new dvq((ise) list3.get(0));
                    break;
                }
                if (!irt.e((ise) list3.get(i))) {
                    break;
                }
                i++;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dzk dzkVar = new dzk(this.b, this.c, fcxyVar);
        dzkVar.d = obj;
        return dzkVar;
    }
}
