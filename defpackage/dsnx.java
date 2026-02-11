package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dsnx extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ evje c;
    final /* synthetic */ dsoa d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsnx(evje evjeVar, dsoa dsoaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = evjeVar;
        this.d = dsoaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dsnx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0071 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00de, code lost:
    
        if (r11 == r0) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v7, types: [dxnl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ?? arrayList;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            evje evjeVar = this.c;
            if (evjeVar == evje.FETCH_REASON_UNSPECIFIED) {
                Objects.toString(evjeVar);
                return new dxfp("Invalid fetchReason - ".concat(String.valueOf(evjeVar)), 20);
            }
            arrayList = new ArrayList();
            dsoa dsoaVar = this.d;
            arrayList.add(fdil.c(dsoaVar.j, null, new dsnv(dsoaVar, null), 3));
            this.a = arrayList;
            this.b = 1;
            obj = !((Boolean) dsoaVar.h.b()).booleanValue() ? ((ejwt) dsoaVar.g).a.b(evjz.GROWTHKIT_PERIODIC_REGISTRATION, dxha.c, this) : new dxfx(fctx.a);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return dxfv.a((List) obj, dsoa.a);
        }
        arrayList = this.a;
        fctl.b(obj);
        dxft dxftVar = (dxft) obj;
        if (!(dxftVar instanceof dxfx)) {
            if (dxftVar instanceof dxfo) {
                return (dxfo) dxftVar;
            }
            throw new fctg();
        }
        Object obj2 = ((dxfx) dxftVar).a;
        if (fbdp.b()) {
            dsoa dsoaVar2 = this.d;
            evje evjeVar2 = this.c;
            List listA = dsoaVar2.d.a();
            listA.getClass();
            ArrayList arrayList2 = new ArrayList(fcva.p(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList2.add(fdil.c(dsoaVar2.j, null, new dsnm(dsoaVar2, (String) it.next(), evjeVar2, null), 3));
            }
            arrayList.addAll(arrayList2);
        }
        if (fbdp.c()) {
            dsoa dsoaVar3 = this.d;
            arrayList.add(fdil.c(dsoaVar3.j, null, new dsnw(dsoaVar3, this.c, null), 3));
        }
        this.a = null;
        this.b = 2;
        obj = fdii.a(arrayList, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dsnx(this.c, this.d, fcxyVar);
    }
}
