package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bxsa extends fcyz implements fdat {
    int a;
    final /* synthetic */ bxsg b;
    final /* synthetic */ Set c;
    final /* synthetic */ int d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bxsa(bxsg bxsgVar, Set set, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bxsgVar;
        this.c = set;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bxsa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bb, code lost:
    
        if (defpackage.fdii.a(r0, r13) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[LOOP:0: B:32:0x0098->B:34:0x009e, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fdjx fdjxVar2;
        Exception exc;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.e;
            try {
                bxsg bxsgVar = this.b;
                Set set = this.c;
                this.e = fdjxVar;
                this.a = 1;
                if (bxsgVar.d(set, this) != fcylVar) {
                }
            } catch (Exception e) {
                fdjxVar2 = fdjxVar;
                exc = e;
                Set set2 = this.c;
                bxsg bxsgVar2 = this.b;
                int i2 = this.d;
                ArrayList arrayList = new ArrayList(fcva.p(set2, 10));
                it = set2.iterator();
                while (it.hasNext()) {
                }
                this.e = null;
                this.a = 3;
            }
            return fcylVar;
        }
        if (i == 1) {
            fdjx fdjxVar3 = (fdjx) this.e;
            try {
                fctl.b(obj);
                fdjxVar = fdjxVar3;
            } catch (Exception e2) {
                exc = e2;
                fdjxVar2 = fdjxVar3;
                Set set22 = this.c;
                bxsg bxsgVar22 = this.b;
                int i22 = this.d;
                ArrayList arrayList2 = new ArrayList(fcva.p(set22, 10));
                it = set22.iterator();
                while (it.hasNext()) {
                }
                this.e = null;
                this.a = 3;
            }
        } else {
            if (i != 2) {
                fctl.b(obj);
                return false;
            }
            fdjxVar2 = (fdjx) this.e;
            try {
                fctl.b(obj);
                return true;
            } catch (Exception e3) {
                exc = e3;
                Set set222 = this.c;
                bxsg bxsgVar222 = this.b;
                int i222 = this.d;
                ArrayList arrayList22 = new ArrayList(fcva.p(set222, 10));
                it = set222.iterator();
                while (it.hasNext()) {
                    arrayList22.add(fdil.c(fdjxVar2, null, new bxrz(bxsgVar222, (String) it.next(), i222, exc, null), 3));
                }
                this.e = null;
                this.a = 3;
            }
        }
        Set set3 = this.c;
        bxsg bxsgVar3 = this.b;
        int i3 = this.d;
        ArrayList arrayList3 = new ArrayList(fcva.p(set3, 10));
        Iterator it2 = set3.iterator();
        while (it2.hasNext()) {
            arrayList3.add(fdil.c(fdjxVar, null, new bxry(bxsgVar3, (String) it2.next(), i3, null), 3));
        }
        this.e = fdjxVar;
        this.a = 2;
        if (fdii.a(arrayList3, this) != fcylVar) {
            fdjxVar2 = fdjxVar;
            return true;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bxsa bxsaVar = new bxsa(this.b, this.c, this.d, fcxyVar);
        bxsaVar.e = obj;
        return bxsaVar;
    }
}
