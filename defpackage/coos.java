package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class coos extends fcyz implements fdau {
    int a;
    final /* synthetic */ fcsu b;
    final /* synthetic */ fcsu c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coos(fcsu fcsuVar, fcsu fcsuVar2, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        coos coosVar = new coos(this.b, this.c, (fcxy) obj3);
        coosVar.d = (coow) obj;
        return coosVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        if (r7 == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0096, code lost:
    
        if (r7 != r0) goto L28;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            coow coowVar = (coow) this.d;
            String str = coowVar.b;
            str.getClass();
            if (str.length() <= 0) {
                throw new IllegalArgumentException("RcsMessageId is empty in work handler.");
            }
            String str2 = coowVar.c;
            str2.getClass();
            if (str2.length() <= 0) {
                throw new IllegalArgumentException("ContentUri is empty in work handler.");
            }
            int iB = coov.b(coowVar.e);
            if (iB != 0 && iB == 2) {
                throw new IllegalArgumentException("FileTransferContentType is unspecified in work handler.");
            }
            MessageCoreData messageCoreDataX = ((baxe) this.b.b()).x(basd.a(coowVar.b));
            Uri uri = Uri.parse(coowVar.c);
            int iB2 = coov.b(coowVar.e);
            if (iB2 == 0) {
                iB2 = 1;
            }
            int i2 = iB2 - 2;
            if (i2 == 1) {
                eiju eijuVarI = ((chvp) this.c.b()).i(messageCoreDataX, uri, coowVar.d);
                eijuVarI.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarI, this);
            } else {
                if (i2 != 2) {
                    throw new IllegalArgumentException("FileTransferContentType is invalid.");
                }
                eiju eijuVarJ = ((chvp) this.c.b()).j(messageCoreDataX, uri, coowVar.d);
                eijuVarJ.getClass();
                this.a = 2;
                obj = fdxs.c(eijuVarJ, this);
            }
            return fcylVar;
        }
        if (i != 1) {
        }
        return cbcw.i();
    }
}
