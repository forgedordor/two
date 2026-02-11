package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cylz implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cylz(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cyly cylyVar;
        if (fcxyVar instanceof cyly) {
            cylyVar = (cyly) fcxyVar;
            int i = cylyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cylyVar.b = i - Integer.MIN_VALUE;
            } else {
                cylyVar = new cyly(this, fcxyVar);
            }
        }
        Object obj2 = cylyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cylyVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List<cbdg> list = (List) obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
            for (cbdg cbdgVar : list) {
                String strQ = cbdgVar.q();
                String strAz = cbdgVar.az("count");
                strAz.getClass();
                fcti fctiVar = new fcti(strQ, new Integer(Integer.parseInt(strAz)));
                linkedHashMap.put(fctiVar.a, fctiVar.b);
            }
            cylyVar.b = 1;
            if (fdpmVar.fO(linkedHashMap, cylyVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
