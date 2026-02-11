package defpackage;

import com.google.android.apps.messaging.shared.datamodel.etouffee.info.E2eeInfo;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwqa {
    public final fcsu a;
    private final fcyh b;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bwqa(fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcyhVar;
        this.c = fcsuVar;
        this.a = fcsuVar2;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final List e(List list) {
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((btmj) it.next()).m());
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aubq aubqVar, elyd elydVar, List list, fcxy fcxyVar) throws Throwable {
        bwpu bwpuVar;
        List list2;
        ekgb ekgbVar;
        eieu eieuVarH;
        Throwable th;
        Closeable closeable;
        List list3;
        qap qapVar;
        List list4;
        if (fcxyVar instanceof bwpu) {
            bwpuVar = (bwpu) fcxyVar;
            int i = bwpuVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpuVar.f = i - Integer.MIN_VALUE;
            } else {
                bwpuVar = new bwpu(this, fcxyVar);
            }
        }
        Object objB = bwpuVar.d;
        Object obj = fcyl.a;
        int i2 = bwpuVar.f;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                bwpuVar.a = aubqVar;
                bwpuVar.b = elydVar;
                bwpuVar.c = list;
                bwpuVar.f = 1;
                objB = b(list, bwpuVar);
                list2 = list;
                if (objB != obj) {
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list4 = (List) bwpuVar.a;
                    fctl.b(objB);
                    if (e((ekgb) objB).containsAll(list4)) {
                        throw new bwuw("Remote users failed to update");
                    }
                    return fctx.a;
                }
                closeable = (Closeable) bwpuVar.b;
                list3 = (List) bwpuVar.a;
                try {
                    fctl.b(objB);
                    qapVar = (qap) objB;
                    fczl.a(closeable, null);
                    if (qapVar != null || fdbq.f(qapVar, new qam())) {
                        throw new bwuw("Failed to download and store remote registrations");
                    }
                    bwpuVar.a = list3;
                    bwpuVar.b = null;
                    bwpuVar.f = 3;
                    objB = b(list3, bwpuVar);
                    if (objB != obj) {
                        list4 = list3;
                        if (e((ekgb) objB).containsAll(list4)) {
                        }
                    }
                    return obj;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(closeable, th);
                        throw th3;
                    }
                }
            }
            Object obj2 = bwpuVar.c;
            elydVar = (elyd) bwpuVar.b;
            aubqVar = (aubq) bwpuVar.a;
            fctl.b(objB);
            list2 = obj2;
            List listAf = fcva.af(list2, fcva.av(e(ekgbVar)));
            bwpuVar.a = list2;
            bwpuVar.b = eieuVarH;
            bwpuVar.c = null;
            bwpuVar.f = 2;
            asqx asqxVar = (asqx) this.d.b();
            ArrayList arrayList = new ArrayList(fcva.p(listAf, 10));
            Iterator it = listAf.iterator();
            while (it.hasNext()) {
                arrayList.add(asqxVar.a((String) it.next(), false));
            }
            objB = fdxs.c(((bwjw) this.c.b()).a(aubqVar, arrayList, elydVar), bwpuVar);
            if (objB != obj) {
                list3 = list2;
                closeable = eieuVarH;
                qapVar = (qap) objB;
                fczl.a(closeable, null);
                if (qapVar != null) {
                }
                throw new bwuw("Failed to download and store remote registrations");
            }
            return obj;
        } catch (Throwable th4) {
            th = th4;
            closeable = eieuVarH;
            throw th;
        }
        ekgbVar = (ekgb) objB;
        eieuVarH = eiiy.h("E2eeInfoDataLoader#downloadRegistrationIdsFromTachyon");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, fcxy fcxyVar) throws Throwable {
        bwpw bwpwVar;
        if (fcxyVar instanceof bwpw) {
            bwpwVar = (bwpw) fcxyVar;
            int i = bwpwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpwVar.c = i - Integer.MIN_VALUE;
            } else {
                bwpwVar = new bwpw(this, fcxyVar);
            }
        }
        Object objA = bwpwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwpwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.b);
            bwpv bwpvVar = new bwpv(null, this, list);
            bwpwVar.c = 1;
            objA = fdin.a(fcyhVarA, bwpvVar, bwpwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, fcxy fcxyVar) throws Throwable {
        bwpx bwpxVar;
        List list2;
        if (fcxyVar instanceof bwpx) {
            bwpxVar = (bwpx) fcxyVar;
            int i = bwpxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpxVar.d = i - Integer.MIN_VALUE;
            } else {
                bwpxVar = new bwpx(this, fcxyVar);
            }
        }
        Object objD = bwpxVar.b;
        Object obj = fcyl.a;
        int i2 = bwpxVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            bwpxVar.a = list;
            bwpxVar.d = 1;
            objD = d(list, bwpxVar);
            list2 = list;
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = bwpxVar.a;
            fctl.b(objD);
            list2 = obj2;
        }
        objD.getClass();
        Iterable iterable = (Iterable) objD;
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
        for (Object obj3 : iterable) {
            linkedHashMap.put(((bkvw) obj3).g(), obj3);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list2, 10)), 16));
        for (Object obj4 : list2) {
            bkvw bkvwVar = (bkvw) linkedHashMap.get((String) obj4);
            fcww fcwwVar = new fcww((byte[]) null);
            if (bkvwVar != null) {
                if (bkvwVar.j()) {
                    fcwwVar.add(bwus.b);
                }
                if (bkvwVar.k()) {
                    fcwwVar.add(bwus.c);
                }
            }
            if (fcwwVar.isEmpty()) {
                fcwwVar.add(bwus.a);
            }
            linkedHashMap2.put(obj4, new E2eeInfo(fcva.a(fcwwVar)));
        }
        return linkedHashMap2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(List list, fcxy fcxyVar) throws Throwable {
        bwpy bwpyVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof bwpy) {
            bwpyVar = (bwpy) fcxyVar;
            int i = bwpyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwpyVar.c = i - Integer.MIN_VALUE;
            } else {
                bwpyVar = new bwpy(this, fcxyVar);
            }
        }
        Object obj = bwpyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bwpyVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eieu eieuVarH = eiiy.h("E2eeInfoDataLoader#getRegistrations");
            try {
                fcyh fcyhVarA = eicg.a(this.b);
                bwpz bwpzVar = new bwpz(null, this, list);
                bwpyVar.d = eieuVarH;
                bwpyVar.c = 1;
                Object objA = fdin.a(fcyhVarA, bwpzVar, bwpyVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = objA;
                eieuVar = eieuVarH;
            } catch (Throwable th2) {
                th = th2;
                eieuVar = eieuVarH;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = bwpyVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    fczl.a(eieuVar, th);
                    throw th4;
                }
            }
        }
        ekgb ekgbVar = (ekgb) obj;
        fczl.a(eieuVar, null);
        return ekgbVar;
    }
}
