package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import io.grpc.Status;
import java.io.Closeable;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class capu implements caap {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/CmsSimFallbackErrorHandler");
    private final byeq b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public capu(byeq byeqVar) {
        byeqVar.getClass();
        this.b = byeqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caap
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, cayy cayyVar, caas caasVar, Exception exc, fcxy fcxyVar) throws Throwable {
        capv capvVar = (capv) obj;
        capz capzVar = (capz) obj2;
        if ((exc instanceof CancellationException) || cayyVar.b()) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleCms");
            ((ekrd) ((ekrd) ekrwVarH).g(exc).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/CmsSimFallbackErrorHandler", "handlePermanentFailure", 54, "CmsSimFallbackErrorHandler.kt")).t("Phone Fallback Message Sending was cancelled for CmdId: %s", capzVar.c);
            return fctx.a;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleCms");
        ((ekrd) ((ekrd) ekrwVarJ).g(exc).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/CmsSimFallbackErrorHandler", "handlePermanentFailure", 61, "CmsSimFallbackErrorHandler.kt")).D("Could not send message via Phone Fallback. CmsId: %s, Processor: %s", capzVar.c, caasVar.getClass().getName());
        String str = capzVar.c;
        str.getClass();
        Object objB = b(capvVar, str, fcxyVar);
        return objB != fcyl.a ? fctx.a : objB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:24:0x005b */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b4, code lost:
    
        if (defpackage.fdxs.c(r11, r0) != r2) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #4 {all -> 0x005b, blocks: (B:14:0x0030, B:19:0x0045, B:36:0x009a, B:22:0x0053, B:47:0x00c7, B:49:0x00d1, B:52:0x00f5), top: B:64:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5 A[Catch: all -> 0x005b, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x005b, blocks: (B:14:0x0030, B:19:0x0045, B:36:0x009a, B:22:0x0053, B:47:0x00c7, B:49:0x00d1, B:52:0x00f5), top: B:64:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r10v0, types: [capv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(capv capvVar, final String str, fcxy fcxyVar) throws Throwable {
        capt captVar;
        eieu eieuVarH;
        Object objC;
        fbtf e;
        eieu eieuVar;
        capv capvVar2;
        Closeable closeable;
        if (fcxyVar instanceof capt) {
            captVar = (capt) fcxyVar;
            int i = captVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                captVar.e = i - Integer.MIN_VALUE;
            } else {
                captVar = new capt(this, fcxyVar);
            }
        }
        Object obj = captVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = captVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eieuVarH = eiiy.h("Attempting to restore the CMS message and mark it as failed");
                try {
                    try {
                        eiju eijuVarQ = capvVar.fr().q(str);
                        captVar.a = capvVar;
                        captVar.b = str;
                        captVar.f = eieuVarH;
                        captVar.e = 1;
                        objC = fdxs.c(eijuVarQ, captVar);
                        capvVar2 = capvVar;
                        if (objC == fcylVar) {
                        }
                        return fcylVar;
                    } catch (Throwable th) {
                        th = th;
                        capvVar = eieuVarH;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            fczl.a(capvVar, th);
                            throw th2;
                        }
                    }
                } catch (fbtf e2) {
                    eieu eieuVar2 = eieuVarH;
                    e = e2;
                    eieuVar = eieuVar2;
                    if (e.a.getCode() == Status.Code.NOT_FOUND) {
                        throw e;
                    }
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleCms");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/simsendingfallback/CmsSimFallbackErrorHandler", "restoreAsSendFailed", 86, "CmsSimFallbackErrorHandler.kt")).t("Restore failed because the object no longer exists in CMS. CmsId: %s", str);
                    fctx fctxVar = fctx.a;
                    fczl.a(eieuVar, null);
                    return fctxVar;
                }
            }
            if (i2 == 1) {
                eieuVar = captVar.f;
                str = (String) captVar.b;
                capv capvVar3 = (capv) captVar.a;
                try {
                    fctl.b(obj);
                    eieuVarH = eieuVar;
                    capvVar2 = capvVar3;
                    objC = obj;
                } catch (fbtf e3) {
                    e = e3;
                    if (e.a.getCode() == Status.Code.NOT_FOUND) {
                    }
                }
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable = (Closeable) captVar.a;
                    fctl.b(obj);
                    fczl.a(closeable, null);
                    return fctx.a;
                }
                closeable = (Closeable) captVar.b;
                str = (String) captVar.a;
                fctl.b(obj);
                eiju eijuVarB = this.b.b("Mark sending as failed", new Runnable() { // from class: caps
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String[] strArr = MessagesTable.a;
                        brdu brduVar = new brdu();
                        brduVar.U(8);
                        brec brecVar = new brec();
                        brecVar.f(str);
                        brduVar.aj(new brdv(brecVar), "messages-buildAndUpdateForCmsId");
                    }
                });
                eijuVarB.getClass();
                captVar.a = closeable;
                captVar.b = null;
                captVar.e = 3;
            }
            eiju eijuVarE = capvVar2.bz().e((eqnd) objC, true);
            captVar.a = str;
            captVar.b = eieuVarH;
            captVar.f = null;
            captVar.e = 2;
            if (fdxs.c(eijuVarE, captVar) != fcylVar) {
                closeable = eieuVarH;
                eiju eijuVarB2 = this.b.b("Mark sending as failed", new Runnable() { // from class: caps
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        String[] strArr = MessagesTable.a;
                        brdu brduVar = new brdu();
                        brduVar.U(8);
                        brec brecVar = new brec();
                        brecVar.f(str);
                        brduVar.aj(new brdv(brecVar), "messages-buildAndUpdateForCmsId");
                    }
                });
                eijuVarB2.getClass();
                captVar.a = closeable;
                captVar.b = null;
                captVar.e = 3;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
