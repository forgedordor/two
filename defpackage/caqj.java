package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caqj implements caar {
    private final cpsn a;
    private final bveg b;
    private final aypg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caqj(cpsn cpsnVar, bveg bvegVar, aypg aypgVar) {
        bvegVar.getClass();
        aypgVar.getClass();
        this.a = cpsnVar;
        this.b = bvegVar;
        this.c = aypgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((capz) obj).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0093, code lost:
    
        if (defpackage.fdxs.c(r1, r2) == r3) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(caqk caqkVar, capz capzVar, fcxy fcxyVar) throws Throwable {
        caqi caqiVar;
        if (fcxyVar instanceof caqi) {
            caqiVar = (caqi) fcxyVar;
            int i = caqiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                caqiVar.c = i - Integer.MIN_VALUE;
            } else {
                caqiVar = new caqi(this, fcxyVar);
            }
        }
        Object objC = caqiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = caqiVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarQ = caqkVar.fr().q(capzVar.c);
            caqiVar.c = 1;
            objC = fdxs.c(eijuVarQ, caqiVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return cbcw.i();
        }
        fctl.b(objC);
        eqnd eqndVar = (eqnd) objC;
        cptg cptgVarA = this.a.a(eqndVar);
        MessageCoreData messageCoreDataC = this.b.c(cptgVarA.a(), cptgVarA.c());
        messageCoreDataC.br(cpyi.CMS_RESTORE_IN_PROGRESS);
        aypg aypgVar = this.c;
        evvp evvpVar = eqndVar.n;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        eiju eijuVarP = aypgVar.a(messageCoreDataC, false, null, null, -1, Optional.empty(), evxc.a(evvpVar), false).p();
        eijuVarP.getClass();
        caqiVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b((caqk) obj, (capz) obj2, fcxyVar);
    }
}
