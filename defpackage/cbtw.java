package defpackage;

import com.google.android.rcs.client.messaging.data.FileTransferInformation;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final /* synthetic */ class cbtw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eiju a(cbty cbtyVar, FileTransferInformation fileTransferInformation, atys atysVar) {
        fileTransferInformation.getClass();
        atysVar.getClass();
        return auvw.a(auvw.e(a(cbtyVar, fileTransferInformation, atysVar)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(cbty cbtyVar, FileTransferInformation fileTransferInformation, atys atysVar, fcxy fcxyVar) throws Throwable {
        cbtx cbtxVar;
        if (fcxyVar instanceof cbtx) {
            cbtxVar = (cbtx) fcxyVar;
            int i = cbtxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbtxVar.c = i - Integer.MIN_VALUE;
            } else {
                cbtxVar = new cbtx(cbtyVar, fcxyVar);
            }
        }
        Object objC = cbtxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbtxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = cbtyVar.b(fileTransferInformation, atysVar);
            cbtxVar.c = 1;
            objC = fdxs.c(eijuVarB, cbtxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
