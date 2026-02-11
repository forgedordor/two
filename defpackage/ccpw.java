package defpackage;

import com.google.android.rcs.client.messaging.data.FileTransferInformation;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccpw implements cbty {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsEncryptedFileTransferXmlHandler");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccpw(ccpm ccpmVar, apwn apwnVar) {
        ccpmVar.getClass();
        apwnVar.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbty
    public final /* synthetic */ eiju b(FileTransferInformation fileTransferInformation, atys atysVar) {
        return cbtw.a(this, fileTransferInformation, atysVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cbty
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(FileTransferInformation fileTransferInformation, atys atysVar, fcxy fcxyVar) throws Throwable {
        ccpv ccpvVar;
        if (fcxyVar instanceof ccpv) {
            ccpvVar = (ccpv) fcxyVar;
            int i = ccpvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccpvVar.c = i - Integer.MIN_VALUE;
            } else {
                ccpvVar = new ccpv(this, fcxyVar);
            }
        }
        Object obj = ccpvVar.a;
        int i2 = ccpvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            return atav.FAIL_NO_RETRY;
        }
        if (i2 == 1) {
            fctl.b(obj);
            cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
            cbwcVar.getClass();
            cbwf.e(null, cbwcVar);
            throw null;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        atav atavVarA = ccqq.a.a((ccan) obj);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cqnc.e, null);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsEncryptedFileTransferXmlHandler", "handle", 69, "MlsEncryptedFileTransferXmlHandler.kt")).t("The message has been processed with result: %s", atavVarA);
        return atavVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbty
    public final boolean e(FileTransferInformation fileTransferInformation) {
        return false;
    }
}
