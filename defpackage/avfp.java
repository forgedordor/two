package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avfp extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ avgc d;
    final /* synthetic */ List e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avfp(avgc avgcVar, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = avgcVar;
        this.e = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avfp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x015a A[LOOP:2: B:38:0x0154->B:40:0x015a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01cc A[LOOP:0: B:51:0x01c6->B:53:0x01cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01e9 A[LOOP:1: B:55:0x01e3->B:57:0x01e9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0205  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        List<List> list;
        Map map;
        List<List> list2;
        Iterator it;
        Map mapK;
        avgc avgcVar;
        ekhe ekheVarA;
        Map map2;
        Map map3;
        Map map4;
        Iterator it2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar2 = (fdjx) this.f;
            List list3 = this.e;
            ArrayList arrayList = new ArrayList(fcva.p(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList.add(Long.valueOf(((avej) it3.next()).b));
            }
            List listAb = fcva.ab(arrayList);
            cczi ccziVar = avbs.h;
            Object objE = ccziVar.e();
            objE.getClass();
            List listAa = fcva.aa(listAb, ((Number) objE).intValue());
            ArrayList arrayList2 = new ArrayList();
            Iterator it4 = list3.iterator();
            while (it4.hasNext()) {
                Long l = ((avej) it4.next()).h;
                if (l != null) {
                    arrayList2.add(l);
                }
            }
            List listAb2 = fcva.ab(arrayList2);
            Object objE2 = ccziVar.e();
            objE2.getClass();
            List listAa2 = fcva.aa(listAb2, ((Number) objE2).intValue());
            avgc avgcVar2 = this.d;
            ArrayList arrayList3 = new ArrayList(fcva.p(listAa2, 10));
            Iterator it5 = listAa2.iterator();
            while (it5.hasNext()) {
                arrayList3.add(eicj.c(fdjxVar2, new avfm(avgcVar2, (List) it5.next(), null)));
            }
            this.f = fdjxVar2;
            this.a = listAa;
            this.c = 1;
            Object objA = fdii.a(arrayList3, this);
            if (objA != fcylVar) {
                fdjxVar = fdjxVar2;
                obj = objA;
                list = listAa;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                map2 = (Map) this.a;
                Map map5 = (Map) this.f;
                fctl.b(obj);
                map4 = map5;
                ArrayList<fcti> arrayList4 = new ArrayList();
                it2 = ((Iterable) obj).iterator();
                while (it2.hasNext()) {
                    fcva.y(arrayList4, fcva.ao((List) it2.next()));
                }
                ekgc ekgcVar = new ekgc();
                for (fcti fctiVar : arrayList4) {
                    Object obj2 = fctiVar.a;
                    Object obj3 = fctiVar.b;
                    obj2.getClass();
                    obj3.getClass();
                    ekgcVar.l(obj2, obj3);
                }
                Map map6 = map2;
                ekheVarA = ekgcVar.a();
                mapK = map6;
                map3 = map4;
                return this.d.B(this.e, map3, mapK, ekheVarA);
            }
            Object obj4 = this.b;
            list2 = (List) this.a;
            fdjxVar = (fdjx) this.f;
            fctl.b(obj);
            map = obj4;
            ArrayList arrayList5 = new ArrayList();
            it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                fcva.y(arrayList5, fcwa.p((Map) it.next()));
            }
            mapK = fcwa.k(arrayList5);
            avgcVar = this.d;
            if (((Boolean) avgcVar.f.b()).booleanValue()) {
                ekheVarA = ekdy.a;
                map3 = map;
                return this.d.B(this.e, map3, mapK, ekheVarA);
            }
            ArrayList arrayList6 = new ArrayList(fcva.p(list2, 10));
            for (List list4 : list2) {
                fcyi fcyiVar = fcyi.a;
                arrayList6.add(fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new avfo(null, avgcVar, list4)));
            }
            this.f = map;
            this.a = mapK;
            this.b = null;
            this.c = 3;
            Object objA2 = fdii.a(arrayList6, this);
            if (objA2 != fcylVar) {
                map2 = mapK;
                obj = objA2;
                map4 = map;
                ArrayList<fcti> arrayList42 = new ArrayList();
                it2 = ((Iterable) obj).iterator();
                while (it2.hasNext()) {
                }
                ekgc ekgcVar2 = new ekgc();
                while (r2.hasNext()) {
                }
                Map map62 = map2;
                ekheVarA = ekgcVar2.a();
                mapK = map62;
                map3 = map4;
                return this.d.B(this.e, map3, mapK, ekheVarA);
            }
            return fcylVar;
        }
        list = (List) this.a;
        fdjxVar = (fdjx) this.f;
        fctl.b(obj);
        ArrayList arrayList7 = new ArrayList();
        Iterator it6 = ((Iterable) obj).iterator();
        while (it6.hasNext()) {
            fcva.y(arrayList7, fcwa.p((Map) it6.next()));
        }
        Map mapK2 = fcwa.k(arrayList7);
        avgc avgcVar3 = this.d;
        ArrayList arrayList8 = new ArrayList(fcva.p(list, 10));
        for (List list5 : list) {
            fcyi fcyiVar2 = fcyi.a;
            arrayList8.add(fdin.b(fdjxVar, eicg.a(fcyiVar2), fdjz.a, new avfn(null, avgcVar3, list5)));
        }
        this.f = fdjxVar;
        this.a = list;
        this.b = mapK2;
        this.c = 2;
        Object objA3 = fdii.a(arrayList8, this);
        if (objA3 != fcylVar) {
            List list6 = list;
            map = mapK2;
            obj = objA3;
            list2 = list6;
            ArrayList arrayList52 = new ArrayList();
            it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
            }
            mapK = fcwa.k(arrayList52);
            avgcVar = this.d;
            if (((Boolean) avgcVar.f.b()).booleanValue()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        avfp avfpVar = new avfp(this.d, this.e, fcxyVar);
        avfpVar.f = obj;
        return avfpVar;
    }
}
