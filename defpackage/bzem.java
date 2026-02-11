package defpackage;

import io.grpc.Status;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzem implements bzce {
    public static final evrw a;
    public static final eqmi b;
    public final cpmc c;
    public final fcyh d;
    public final fcyh e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        evrv evrvVar = (evrv) evrw.a.createBuilder();
        evrvVar.getClass();
        evrx.b(evrvVar);
        evrvVar.a("conversation_id");
        evrx.b(evrvVar);
        evrvVar.a("message_content.from_address");
        evrx.b(evrvVar);
        evrvVar.a("message_content.to_addresses");
        evrx.b(evrvVar);
        evrvVar.a("labels");
        a = evrx.a(evrvVar);
        eqmh eqmhVar = (eqmh) eqmi.a.createBuilder();
        eqmhVar.getClass();
        eqmj.b(eqmhVar);
        eqmj.c(eqmhVar);
        b = eqmj.a(eqmhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzem(cpmc cpmcVar, fcyh fcyhVar, fcyh fcyhVar2) {
        cpmcVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        this.c = cpmcVar;
        this.d = fcyhVar;
        this.e = fcyhVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzce
    public final Object a(Map map, bzbz bzbzVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d), new bzdy(null, map, this, bzbzVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bzce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, bzbz bzbzVar, fcxy fcxyVar) {
        bzea bzeaVar;
        if (fcxyVar instanceof bzea) {
            bzeaVar = (bzea) fcxyVar;
            int i = bzeaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzeaVar.c = i - Integer.MIN_VALUE;
            } else {
                bzeaVar = new bzea(this, fcxyVar);
            }
        }
        Object objA = bzeaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzeaVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            bzeb bzebVar = new bzeb(null, this, str, bzbzVar);
            bzeaVar.c = 1;
            objA = fdin.a(fcyhVarA, bzebVar, bzeaVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bzce
    public final /* bridge */ /* synthetic */ Object c(Object obj, bzbz bzbzVar, EnumSet enumSet, fcxy fcxyVar) {
        return e((eqnd) obj, bzbzVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v19, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Map map, fcxy fcxyVar) throws Throwable {
        bzec bzecVar;
        Map map2;
        if (fcxyVar instanceof bzec) {
            bzecVar = (bzec) fcxyVar;
            int i = bzecVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzecVar.d = i - Integer.MIN_VALUE;
            } else {
                bzecVar = new bzec(this, fcxyVar);
            }
        }
        Object objC = bzecVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bzecVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarD = this.c.d(ekfv.a(map.values()));
            bzecVar.a = map;
            bzecVar.d = 1;
            objC = fdxs.c(eijuVarD, bzecVar);
            map2 = map;
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = bzecVar.a;
            fctl.b(objC);
            map2 = obj;
        }
        eqis eqisVar = (eqis) objC;
        evtg evtgVar = eqisVar.b;
        evtgVar.getClass();
        evtg evtgVar2 = eqisVar.c;
        evtgVar2.getClass();
        List listAr = fcva.ar(evtgVar, evtgVar2);
        Set setKeySet = map2.keySet();
        Iterator it = listAr.iterator();
        Iterator it2 = setKeySet.iterator();
        ArrayList arrayList = new ArrayList(Math.min(fcva.p(listAr, 10), fcva.p(setKeySet, 10)));
        while (it.hasNext() && it2.hasNext()) {
            Object next = it.next();
            String str = (String) it2.next();
            fcti fctiVar = (fcti) next;
            eqnd eqndVar = (eqnd) fctiVar.a;
            int i3 = ((exmy) fctiVar.b).b;
            arrayList.add(new fcti(str, new fctk(i3 == 0 ? eqndVar.c : fctl.a(new fbtf(Status.fromCodeValue(i3))))));
        }
        return fcwa.k(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(eqnd eqndVar, bzbz bzbzVar, fcxy fcxyVar) {
        bzek bzekVar;
        if (fcxyVar instanceof bzek) {
            bzekVar = (bzek) fcxyVar;
            int i = bzekVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzekVar.c = i - Integer.MIN_VALUE;
            } else {
                bzekVar = new bzek(this, fcxyVar);
            }
        }
        Object objA = bzekVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bzekVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            bzel bzelVar = new bzel(null, this, eqndVar, bzbzVar);
            bzekVar.c = 1;
            objA = fdin.a(fcyhVarA, bzelVar, bzekVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return ((fctk) objA).a;
    }
}
