package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eqhc extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ eqhr c;
    final /* synthetic */ String d;
    final /* synthetic */ Iterable e;
    final /* synthetic */ eqgk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eqhc(eqhr eqhrVar, String str, Iterable iterable, eqgk eqgkVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = eqhrVar;
        this.d = str;
        this.e = iterable;
        this.f = eqgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de A[LOOP:0: B:24:0x00d8->B:26:0x00de, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eqhr eqhrVar = this.c;
            String str = this.d;
            this.b = 1;
            obj = eqhrVar.l(str, null, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj2 = this.a;
                fctl.b(obj);
                evtg<ezrp> evtgVar = ((ezrn) obj).b;
                evtgVar.getClass();
                ArrayList arrayList = new ArrayList(fcva.p(evtgVar, 10));
                for (ezrp ezrpVar : evtgVar) {
                    ezrpVar.getClass();
                    arrayList.add(eqhr.t(ezrpVar, null));
                }
                return arrayList;
            }
            fctl.b(obj);
            eqhr eqhrVar2 = this.c;
            eqhrVar2.a.a(this.f.b());
            this.a = eqhrVar2;
            this.b = 3;
            obj = eqhrVar2.c.a.a().g((ezrl) obj, new fbrg(), this);
            if (obj != fcylVar) {
                obj2 = eqhrVar2;
                evtg<ezrp> evtgVar2 = ((ezrn) obj).b;
                evtgVar2.getClass();
                ArrayList arrayList2 = new ArrayList(fcva.p(evtgVar2, 10));
                while (r7.hasNext()) {
                }
                return arrayList2;
            }
            return fcylVar;
        }
        fctl.b(obj);
        Iterable iterable = this.e;
        ezpp ezppVar = (ezpp) obj;
        this.b = 2;
        ezrk ezrkVar = (ezrk) ezrl.a.createBuilder();
        ezrkVar.getClass();
        ezppVar.getClass();
        ezrkVar.copyOnWrite();
        ezrl ezrlVar = (ezrl) ezrkVar.instance;
        ezrlVar.c = ezppVar;
        ezrlVar.b |= 1;
        DesugarCollections.unmodifiableList(ezrlVar.d).getClass();
        ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList3.add(((eqdr) it.next()).a);
        }
        ezrkVar.copyOnWrite();
        ezrl ezrlVar2 = (ezrl) ezrkVar.instance;
        evtg evtgVar3 = ezrlVar2.d;
        if (!evtgVar3.c()) {
            ezrlVar2.d = evsn.mutableCopy(evtgVar3);
        }
        evpz.addAll(arrayList3, ezrlVar2.d);
        evsn evsnVarBuild = ezrkVar.build();
        evsnVarBuild.getClass();
        obj = (ezrl) evsnVarBuild;
        if (obj != fcylVar) {
            eqhr eqhrVar22 = this.c;
            eqhrVar22.a.a(this.f.b());
            this.a = eqhrVar22;
            this.b = 3;
            obj = eqhrVar22.c.a.a().g((ezrl) obj, new fbrg(), this);
            if (obj != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new eqhc(this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
