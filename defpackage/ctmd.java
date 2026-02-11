package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctmd implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctmd(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctmc ctmcVar;
        if (fcxyVar instanceof ctmc) {
            ctmcVar = (ctmc) fcxyVar;
            int i = ctmcVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctmcVar.b = i - Integer.MIN_VALUE;
            } else {
                ctmcVar = new ctmc(this, fcxyVar);
            }
        }
        Object obj2 = ctmcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctmcVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ekgp ekgpVar = (ekgp) obj;
            ekgpVar.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(ekgpVar.size()));
            for (Map.Entry entry : ekgpVar.entrySet()) {
                Object key = entry.getKey();
                anyy anyyVar = (anyy) entry.getValue();
                anyyVar.getClass();
                linkedHashMap.put(key, ctmn.f(anyyVar));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (((ctmo) entry2.getValue()).a != 1) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            ctmcVar.b = 1;
            if (fdpmVar.fO(linkedHashMap2, ctmcVar) == fcylVar) {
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
