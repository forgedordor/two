package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.VmtTable;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class sxk {
    public final sxe a;
    public final sty b;
    private final fcyh c;
    private final bxlc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public sxk(fcyh fcyhVar, sxe sxeVar, bxlc bxlcVar, sty styVar) {
        fcyhVar.getClass();
        bxlcVar.getClass();
        this.c = fcyhVar;
        this.a = sxeVar;
        this.d = bxlcVar;
        this.b = styVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(sxp sxpVar, cayy cayyVar, fcxy fcxyVar) throws Throwable {
        sxj sxjVar;
        if (fcxyVar instanceof sxj) {
            sxjVar = (sxj) fcxyVar;
            int i = sxjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                sxjVar.c = i - Integer.MIN_VALUE;
            } else {
                sxjVar = new sxj(this, fcxyVar);
            }
        }
        Object objA = sxjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = sxjVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.c);
            sxi sxiVar = new sxi(null, sxpVar, this, cayyVar);
            sxjVar.c = 1;
            objA = fdin.a(fcyhVarA, sxiVar, sxjVar);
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
    public final void b(sxp sxpVar, aonp aonpVar, String str) {
        String[] strArr = VmtTable.a;
        bvda bvdaVar = new bvda();
        bvdaVar.ap("SodaFileTranscriptionHandler#updateStatus");
        bvdaVar.d(aonpVar);
        if (str != null) {
            bvdaVar.c(str);
        }
        String str2 = sxpVar.b;
        bvdc bvdcVar = new bvdc();
        bvdcVar.b(str2);
        bvdaVar.aj(new bvdb(bvdcVar), "vmt-buildAndUpdateForPartId");
        this.d.l(barn.b(sxpVar.e), bary.b(sxpVar.f), new String[0]);
    }
}
