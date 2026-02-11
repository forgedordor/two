package defpackage;

import com.google.android.libraries.compose.tenor.rest.TenorRepository;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class doak {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(doam doamVar, String str, fcxy fcxyVar) throws Throwable {
        doal doalVar;
        if (fcxyVar instanceof doal) {
            doalVar = (doal) fcxyVar;
            int i = doalVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                doalVar.b = i - Integer.MIN_VALUE;
            } else {
                doalVar = new doal(doamVar, fcxyVar);
            }
        }
        Object objA = doalVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = doalVar.b;
        if (i2 == 0) {
            fctl.b(objA);
            fcux fcuxVar = new fcux(new String[]{str});
            doalVar.b = 1;
            TenorRepository tenorRepository = ((dpbj) doamVar).b;
            dpbb dpbbVar = dpbj.a;
            objA = dpbbVar.a(tenorRepository.getGifsById(fcuxVar), new dpbd(dpbbVar), doalVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fcva.M((Iterable) objA);
    }
}
