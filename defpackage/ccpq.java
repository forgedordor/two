package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.util.Optional;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccpq implements ccpm {
    private final fcsu a;
    private final awyu b;
    private final awzf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccpq(fcsu fcsuVar, awyu awyuVar, awzf awzfVar) {
        fcsuVar.getClass();
        awyuVar.getClass();
        awzfVar.getClass();
        this.a = fcsuVar;
        this.b = awyuVar;
        this.c = awzfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final aubq g(String str) {
        aubq aubqVarA = ((asqx) this.a.b()).a(str, false);
        aubqVarA.getClass();
        return aubqVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpm
    public final ccpl a(ccps ccpsVar) {
        String str = ccpsVar.b;
        str.getClass();
        return new ccpn(g(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ccpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        ccpp ccppVar;
        if (fcxyVar instanceof ccpp) {
            ccppVar = (ccpp) fcxyVar;
            int i = ccppVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccppVar.c = i - Integer.MIN_VALUE;
            } else {
                ccppVar = new ccpp(this, fcxyVar);
            }
        }
        Object objG = ccppVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccppVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awzf awzfVar = this.c;
            ccppVar.c = 1;
            objG = awzfVar.g(axcmVar, ccppVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        String str = (String) this.b.a((awxn) objG).c().orElseThrow(new Supplier() { // from class: ccpo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ccot();
            }
        });
        str.getClass();
        return new ccpn(g(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpm
    public final Object c(aubq aubqVar) {
        return new ccpn(aubqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpm
    public final Object d(aufh aufhVar) {
        aubq aubqVar = aufhVar.h;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubqVar.getClass();
        return new ccpn(aubqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpm
    public final Object e(MessageCoreData messageCoreData) {
        Optional optionalAg = messageCoreData.ag();
        optionalAg.getClass();
        return new ccpn((aubq) fdct.b(optionalAg));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccpm
    public final Object f(cbwd cbwdVar) {
        int i = cbwdVar.c;
        if (i == 2) {
            aufh aufhVar = (aufh) cbwdVar.d;
            aufhVar.getClass();
            return d(aufhVar);
        }
        if (i == 6) {
            ccps ccpsVar = ((cbug) cbwdVar.d).c;
            if (ccpsVar == null) {
                ccpsVar = ccps.a;
            }
            ccpsVar.getClass();
            return a(ccpsVar);
        }
        if (i != 3) {
            throw new IllegalArgumentException("Missing transport context in MLS context for MLS identity.");
        }
        ccps ccpsVar2 = (ccps) cbwdVar.d;
        ccpsVar2.getClass();
        return a(ccpsVar2);
    }
}
