package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_FileTransferInformation;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.FileInformation;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfpq implements cfpx {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedAttachmentMessageDelegate");
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfpq(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b(String str, int i) {
        ((cfra) this.b.b()).p(str, emfy.BASIC_MESSAGE, emfv.ATTACHMENT, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v21, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0135 A[Catch: Exception -> 0x0172, TryCatch #2 {Exception -> 0x0172, blocks: (B:39:0x0131, B:41:0x0135, B:43:0x013c), top: B:73:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0157 A[Catch: Exception -> 0x003a, TRY_ENTER, TryCatch #0 {Exception -> 0x003a, blocks: (B:14:0x0035, B:47:0x0157, B:48:0x0159, B:50:0x015d, B:52:0x0162, B:51:0x0160), top: B:69:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015d A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:14:0x0035, B:47:0x0157, B:48:0x0159, B:50:0x015d, B:52:0x0162, B:51:0x0160), top: B:69:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0160 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:14:0x0035, B:47:0x0157, B:48:0x0159, B:50:0x015d, B:52:0x0162, B:51:0x0160), top: B:69:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cfpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cfpw cfpwVar, cfpm cfpmVar, fcxy fcxyVar) throws Throwable {
        cfpp cfppVar;
        Object objO;
        cfpw cfpwVar2;
        cfpm cfpmVar2;
        aoer aoerVar;
        efnd efndVarL;
        FileInformation fileInformation;
        cfpw cfpwVar3;
        cfpo cfpoVar;
        basd basdVar;
        aoer aoerVar2;
        cfpw cfpwVar4;
        eiju eijuVarAc;
        if (fcxyVar instanceof cfpp) {
            cfppVar = (cfpp) fcxyVar;
            int i = cfppVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfppVar.d = i - Integer.MIN_VALUE;
            } else {
                cfppVar = new cfpp(this, fcxyVar);
            }
        }
        cfpp cfppVar2 = cfppVar;
        Object obj = cfppVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cfppVar2.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (!((Boolean) cbpz.e.e()).booleanValue()) {
                    throw new cfpt("Attachment reflection is not enabled.");
                }
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleDittoRcs");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedAttachmentMessageDelegate", "handleReflectedMessage", 44, "ReflectedAttachmentMessageDelegate.kt");
                String str = cfpwVar.a;
                ekrdVar.t("Handling attachment message. rcsMessageId= %s.", str);
                cfra cfraVar = (cfra) this.b.b();
                ezol ezolVar = cfpwVar.b;
                emfv emfvVar = emfv.ATTACHMENT;
                cfppVar2.e = cfpwVar;
                cfppVar2.f = cfpmVar;
                cfppVar2.d = 1;
                objO = cfra.o(cfraVar, str, ezolVar, null, emfvVar, cfppVar2, 4);
                if (objO != fcylVar) {
                    cfpwVar2 = cfpwVar;
                    cfpmVar2 = cfpmVar;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cfpmVar2 = cfppVar2.f;
                    cfpwVar4 = cfppVar2.e;
                    try {
                        fctl.b(obj);
                        ((cfra) this.b.b()).k(cfpwVar4.a, (cfpmVar2 != null ? cfpmVar2.a : null) == null ? emfy.REPLY : emfy.BASIC_MESSAGE, emfv.ATTACHMENT);
                        return fctx.a;
                    } catch (Exception e) {
                        e = e;
                        b(cfpwVar4.a, true == (e instanceof cfpn) ? 8 : 19);
                        throw new cfpt("Handling attachment message. Import Message Failed.", e);
                    }
                }
                basd basdVar2 = cfppVar2.g;
                cfpo cfpoVar2 = cfppVar2.h;
                Object obj2 = cfppVar2.a;
                cfpm cfpmVar3 = cfppVar2.f;
                cfpwVar3 = cfppVar2.e;
                fctl.b(obj);
                basdVar = basdVar2;
                cfpoVar = cfpoVar2;
                cfpmVar2 = cfpmVar3;
                aoerVar2 = obj2;
                try {
                    eijuVarAc = ((alza) obj).ac(aoerVar2, cfpoVar, basdVar, cfpwVar3.d, cfpmVar2 == null ? cfpmVar2.a : null);
                    cfppVar2.e = cfpwVar3;
                    cfppVar2.f = cfpmVar2;
                    cfppVar2.a = null;
                    cfppVar2.h = null;
                    cfppVar2.g = null;
                    cfppVar2.d = 3;
                    if (fdxs.c(eijuVarAc, cfppVar2) != fcylVar) {
                        cfpwVar4 = cfpwVar3;
                        if (cfpmVar2 != null) {
                        }
                        ((cfra) this.b.b()).k(cfpwVar4.a, (cfpmVar2 != null ? cfpmVar2.a : null) == null ? emfy.REPLY : emfy.BASIC_MESSAGE, emfv.ATTACHMENT);
                        return fctx.a;
                    }
                    return fcylVar;
                } catch (Exception e2) {
                    e = e2;
                    cfpwVar4 = cfpwVar3;
                    b(cfpwVar4.a, true == (e instanceof cfpn) ? 8 : 19);
                    throw new cfpt("Handling attachment message. Import Message Failed.", e);
                }
            }
            cfpmVar2 = cfppVar2.f;
            cfpw cfpwVar5 = cfppVar2.e;
            fctl.b(obj);
            objO = obj;
            cfpwVar2 = cfpwVar5;
            AutoValue_FileTransferInformation autoValue_FileTransferInformation = (AutoValue_FileTransferInformation) efnf.c(efndVarL);
            FileInformation fileInformation2 = autoValue_FileTransferInformation.a;
            if (((Boolean) cbpz.h.e()).booleanValue()) {
                Optional optional = autoValue_FileTransferInformation.b;
                optional.getClass();
                fileInformation = (FileInformation) fdct.b(optional);
            } else {
                fileInformation = null;
            }
            cfpo cfpoVar3 = new cfpo(fileInformation2, fileInformation);
            String str2 = cfpwVar2.a;
            basd basdVarA = basd.a(str2);
            cfra cfraVar2 = (cfra) this.b.b();
            ezol ezolVar2 = cfpwVar2.c;
            emfv emfvVar2 = emfv.ATTACHMENT;
            cfppVar2.e = cfpwVar2;
            cfppVar2.f = cfpmVar2;
            cfppVar2.a = aoerVar;
            cfppVar2.h = cfpoVar3;
            cfppVar2.g = basdVarA;
            cfppVar2.d = 2;
            aoer aoerVar3 = aoerVar;
            Object objD = cfraVar2.d(aoerVar3, ezolVar2, str2, emfy.BASIC_MESSAGE, emfvVar2, cfppVar2);
            if (objD != fcylVar) {
                cfpwVar3 = cfpwVar2;
                obj = objD;
                cfpoVar = cfpoVar3;
                basdVar = basdVarA;
                aoerVar2 = aoerVar3;
                eijuVarAc = ((alza) obj).ac(aoerVar2, cfpoVar, basdVar, cfpwVar3.d, cfpmVar2 == null ? cfpmVar2.a : null);
                cfppVar2.e = cfpwVar3;
                cfppVar2.f = cfpmVar2;
                cfppVar2.a = null;
                cfppVar2.h = null;
                cfppVar2.g = null;
                cfppVar2.d = 3;
                if (fdxs.c(eijuVarAc, cfppVar2) != fcylVar) {
                }
            }
            return fcylVar;
        } catch (efoc e3) {
            b(cfpwVar2.a, 17);
            throw new cfpt("Deserialize messageReceipt failed", e3);
        }
        aoerVar = (aoer) objO;
        efndVarL = cfra.l("application", "vnd.gsma.rcs-ft-http+xml", cfpwVar2.e);
        ContentType contentType = efnf.a;
    }
}
