package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class vma extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ List c;
    final /* synthetic */ vmg d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vma(List list, vmg vmgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = list;
        this.d = vmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((vma) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        if (r3.c(r1, r6) != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r7.d(r1, r6) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007e, code lost:
    
        return r0;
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
            List list2 = this.c;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (le.t(((ajlt) obj2).g().b())) {
                    arrayList.add(obj2);
                } else {
                    arrayList2.add(obj2);
                }
            }
            fcti fctiVar = new fcti(arrayList, arrayList2);
            List list3 = (List) fctiVar.a;
            List list4 = (List) fctiVar.b;
            if (!list3.isEmpty()) {
                vmg vmgVar = this.d;
                this.a = list4;
                this.b = 1;
            }
            list = list4;
        } else {
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj3 = this.a;
            fctl.b(obj);
            list = obj3;
        }
        if (!list.isEmpty()) {
            vmg vmgVar2 = this.d;
            this.a = null;
            this.b = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new vma(this.c, this.d, fcxyVar);
    }
}
