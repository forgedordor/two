package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzbf extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ bzbx c;
    final /* synthetic */ ekgb d;
    final /* synthetic */ Optional e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzbf(bzbx bzbxVar, ekgb ekgbVar, Optional optional, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bzbxVar;
        this.d = ekgbVar;
        this.e = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzbf) c((ainv) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5 A[LOOP:0: B:30:0x009f->B:32:0x00a5, LOOP_END] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (Exception e) {
            e = e;
            bzbx bzbxVar = this.c;
            ekgb ekgbVar = this.d;
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
            Iterator<E> it = ekgbVar.iterator();
            while (it.hasNext()) {
                String str = ((byiv) it.next()).e;
                str.getClass();
                arrayList.add(str);
            }
            bzgt bzgtVar = bzbxVar.h;
            this.a = e;
            this.b = 2;
            if (bzgtVar.g(arrayList, 3, e, this) != fcylVar) {
            }
        }
        if (i == 0) {
            fctl.b(obj);
            bzbx bzbxVar2 = this.c;
            ekgb ekgbVar2 = this.d;
            Optional optional = this.e;
            this.b = 1;
            obj = bzbxVar2.e(ekgbVar2, optional, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    obj2 = this.a;
                    fctl.b(obj);
                    bzbx bzbxVar3 = this.c;
                    ekgb ekgbVar3 = this.d;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekgbVar3, 10)), 16));
                    for (Object obj3 : ekgbVar3) {
                        linkedHashMap.put(obj3, new byqr((Throwable) obj2));
                    }
                    return new byhd(bzbxVar3.g, linkedHashMap);
                }
                Object obj4 = this.a;
                fctl.b(obj);
                e = obj4;
                bzbx bzbxVar4 = this.c;
                bzbz bzbzVarD = bzbxVar4.d();
                bzhh bzhhVar = bzhh.d;
                this.a = e;
                this.b = 3;
                if (bzbxVar4.i.a(e, bzhhVar, bzbzVarD, this) != fcylVar) {
                    obj2 = e;
                    bzbx bzbxVar32 = this.c;
                    ekgb ekgbVar32 = this.d;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekgbVar32, 10)), 16));
                    while (r1.hasNext()) {
                    }
                    return new byhd(bzbxVar32.g, linkedHashMap2);
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        return (byhd) obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bzbf(this.c, this.d, this.e, fcxyVar);
    }
}
