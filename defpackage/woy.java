package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class woy extends fcyz implements fdat {
    int a;
    final /* synthetic */ vvp b;
    final /* synthetic */ wpa c;
    Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public woy(fcxy fcxyVar, vvp vvpVar, wpa wpaVar) {
        super(2, fcxyVar);
        this.b = vvpVar;
        this.c = wpaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((woy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r15 != r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x016d, code lost:
    
        if (r0.c.b(r2, r14) == r1) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Uri uri;
        fdkf fdkfVarB;
        fdkf fdkfVar;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        fdkf fdkfVar2;
        Throwable th;
        Uri uri5;
        Object objC;
        fdkf fdkfVar3;
        Uri uri6;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.e;
            vvp vvpVar = this.b;
            if (vvpVar instanceof vvm) {
                wpa wpaVar = this.c;
                this.a = 1;
                obj = wpaVar.e.a((vvm) vvpVar, this);
            } else {
                boolean z = vvpVar instanceof vvn;
                if (z) {
                    uri = Uri.parse(((vvn) vvpVar).b.f());
                } else {
                    if (!(vvpVar instanceof vvo)) {
                        throw new fctg();
                    }
                    uri = ((vvo) vvpVar).c;
                }
                if (z) {
                    fdkfVarB = fdje.a(((vvn) vvpVar).b);
                } else {
                    if (!(vvpVar instanceof vvo)) {
                        throw new fctg();
                    }
                    fdkfVarB = fdin.b(fdjxVar, eicg.a(fcyi.a), fdjz.a, new woz(null, this.c, vvpVar));
                }
                if (vvt.a(vvpVar) instanceof dmbx) {
                    ekrw ekrwVarE = wpa.a.e();
                    ekrwVarE.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/PendingAttachmentProcessorImpl$process$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 68, "PendingAttachmentProcessorImpl.kt")).q("Skipping copy for in-app camera attachment");
                    fdkfVar = fdkfVarB;
                    uri3 = null;
                } else {
                    wpa wpaVar2 = this.c;
                    this.e = uri;
                    this.d = fdkfVarB;
                    this.a = 2;
                    Object objA = wpaVar2.c.a(uri, this);
                    if (objA != fcylVar) {
                        fdkfVar = fdkfVarB;
                        obj = objA;
                        uri2 = uri;
                        uri3 = (Uri) obj;
                        uri = uri2;
                    }
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            vvr vvrVar = (vvr) obj;
            return vvr.b(vvrVar, vvq.a(vvrVar.b, null, null, ejxm.c(this.c.d), null, 55));
        }
        if (i != 2) {
            if (i == 3) {
                Uri uri7 = (Uri) this.d;
                fdkf fdkfVar4 = (fdkf) this.e;
                fctl.b(obj);
                uri4 = uri7;
                fdkfVar = fdkfVar4;
                fdkfVar2 = (fdkf) obj;
                try {
                    this.e = uri4;
                    this.d = fdkfVar2;
                    this.a = 4;
                    objC = fdkfVar.c(this);
                    if (objC != fcylVar) {
                        fdkfVar3 = fdkfVar2;
                        obj = objC;
                        uri6 = uri4;
                        return new vvr((dltn) obj, new vvq(this.b.a(), uri6, ejxm.c(this.c.d), fdkfVar3, 34));
                    }
                } catch (Throwable th2) {
                    th = th2;
                    uri5 = uri4;
                    if (uri5 != null) {
                    }
                    throw th;
                }
                return fcylVar;
            }
            if (i != 4) {
                Throwable th3 = (Throwable) this.e;
                fctl.b(obj);
                throw th3;
            }
            fdkf fdkfVar5 = (fdkf) this.d;
            uri5 = (Uri) this.e;
            try {
                fctl.b(obj);
                fdkfVar3 = fdkfVar5;
                uri6 = uri5;
            } catch (Throwable th4) {
                th = th4;
                if (uri5 != null) {
                    wpa wpaVar3 = this.c;
                    this.e = th;
                    this.d = null;
                    this.a = 5;
                }
                throw th;
            }
            try {
                return new vvr((dltn) obj, new vvq(this.b.a(), uri6, ejxm.c(this.c.d), fdkfVar3, 34));
            } catch (Throwable th5) {
                th = th5;
                uri5 = uri6;
                if (uri5 != null) {
                }
                throw th;
            }
        }
        fdkfVar = (fdkf) this.d;
        uri2 = (Uri) this.e;
        fctl.b(obj);
        uri3 = (Uri) obj;
        uri = uri2;
        wpa wpaVar4 = this.c;
        doif doifVarB = vvt.b(this.b);
        this.e = fdkfVar;
        this.d = uri3;
        this.a = 3;
        wpk wpkVar = wpaVar4.f;
        Object objA2 = eicj.a(wpkVar.a, new wpf(wpkVar, uri, doifVarB, null), this);
        if (objA2 != fcylVar) {
            uri4 = uri3;
            obj = objA2;
            fdkfVar2 = (fdkf) obj;
            this.e = uri4;
            this.d = fdkfVar2;
            this.a = 4;
            objC = fdkfVar.c(this);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        woy woyVar = new woy(fcxyVar, this.b, this.c);
        woyVar.e = obj;
        return woyVar;
    }
}
