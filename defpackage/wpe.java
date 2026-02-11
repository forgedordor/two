package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wpe implements wpb {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/PendingRemoteAttachmentProcessorImpl");
    private final fduj b;
    private final doht c;
    private final xak d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wpe(fduj fdujVar, doht dohtVar, xak xakVar) {
        fdujVar.getClass();
        this.b = fdujVar;
        this.c = dohtVar;
        this.d = xakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.wpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvm vvmVar, fcxy fcxyVar) throws Throwable {
        wpd wpdVar;
        doht dohtVar;
        vvm vvmVar2;
        doau doauVar;
        doau doauVar2;
        vvm vvmVar3;
        if (fcxyVar instanceof wpd) {
            wpdVar = (wpd) fcxyVar;
            int i = wpdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wpdVar.d = i - Integer.MIN_VALUE;
            } else {
                wpdVar = new wpd(this, fcxyVar);
            }
        }
        Object objB = wpdVar.b;
        Object obj = fcyl.a;
        int i2 = wpdVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                dohtVar = this.c;
                wmu wmuVar = wmv.a;
                wpdVar.e = vvmVar;
                wpdVar.a = wmuVar;
                wpdVar.f = dohtVar;
                wpdVar.d = 1;
                objB = b(wpdVar);
                if (objB != obj) {
                    vvmVar2 = vvmVar;
                }
                return obj;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                doauVar2 = (doau) wpdVar.a;
                vvmVar3 = wpdVar.e;
                try {
                    fctl.b(objB);
                    return new vvr(vvmVar3.b, new vvq(vvmVar3.a, (Uri) objB, (ejxm) null, (fdkf) null, 58));
                } catch (xai e) {
                    e = e;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/PendingRemoteAttachmentProcessorImpl", "process", 59, "PendingRemoteAttachmentProcessorImpl.kt")).t("Failed to download %s for early processing.", doauVar2.b);
                    return new vvr(vvmVar3.b, new vvq(vvmVar3.a, (Uri) null, (ejxm) null, (fdkf) null, 58));
                }
            }
            dohtVar = wpdVar.f;
            vvmVar2 = wpdVar.e;
            fctl.b(objB);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/PendingRemoteAttachmentProcessorImpl", "process", 48, "PendingRemoteAttachmentProcessorImpl.kt");
            String str = doauVar.b;
            ekrdVar.t("Downloading %s.", str);
            xak xakVar = this.d;
            Uri uri = Uri.parse(str);
            uri.getClass();
            wpdVar.e = vvmVar2;
            wpdVar.a = doauVar;
            wpdVar.f = null;
            wpdVar.d = 2;
            objB = xah.a(xakVar, uri, wpdVar);
            if (objB != obj) {
                doauVar2 = doauVar;
                vvmVar3 = vvmVar2;
                return new vvr(vvmVar3.b, new vvq(vvmVar3.a, (Uri) objB, (ejxm) null, (fdkf) null, 58));
            }
            return obj;
        } catch (xai e2) {
            e = e2;
            doauVar2 = doauVar;
            vvmVar3 = vvmVar2;
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/PendingRemoteAttachmentProcessorImpl", "process", 59, "PendingRemoteAttachmentProcessorImpl.kt")).t("Failed to download %s for early processing.", doauVar2.b);
            return new vvr(vvmVar3.b, new vvq(vvmVar3.a, (Uri) null, (ejxm) null, (fdkf) null, 58));
        }
        wmv wmvVarB = wmu.b(dohtVar, (Long) objB, false);
        doht dohtVar2 = wmvVarB.c;
        doauVar = (doau) doij.d(vvmVar2.b, dohtVar2.a, wmvVarB.b, wmvVarB.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        wpc wpcVar;
        if (fcxyVar instanceof wpc) {
            wpcVar = (wpc) fcxyVar;
            int i = wpcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wpcVar.c = i - Integer.MIN_VALUE;
            } else {
                wpcVar = new wpc(this, fcxyVar);
            }
        }
        Object objA = wpcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wpcVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.b;
            wpcVar.c = 1;
            objA = fdtc.a(fdujVar, wpcVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        wab wabVar = objA instanceof wab ? (wab) objA : null;
        return new Long(wabVar != null ? wabVar.e() : 104857600L);
    }
}
