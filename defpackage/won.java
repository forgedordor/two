package defpackage;

import android.net.Uri;
import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class won extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    long e;
    int f;
    final /* synthetic */ vvr g;
    final /* synthetic */ wor h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public won(vvr vvrVar, wor worVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = vvrVar;
        this.h = worVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((won) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objF;
        Uri uri;
        wor worVar;
        doht dohtVar;
        Object objE;
        vvs vvsVar;
        doig doigVarD;
        Object objE2;
        bxno bxnoVar;
        ContentType contentType;
        long jLongValue;
        Object objD;
        Uri uri2;
        eiju eijuVarB;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarG = wor.a.g();
            ekrwVarG.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl$process$4", "invokeSuspend", 88, "DraftAttachmentPostProcessorImpl.kt");
            vvr vvrVar = this.g;
            ekrdVar.t("Start early processing %s", vvrVar);
            wor worVar2 = this.h;
            this.f = 1;
            objF = worVar2.f(vvrVar, this);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else if (i == 1) {
            fctl.b(obj);
            objF = obj;
        } else {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        fctl.b(obj);
                        return fctx.a;
                    }
                    jLongValue = this.e;
                    contentType = (ContentType) this.c;
                    bxnoVar = (bxno) this.b;
                    Uri uri3 = (Uri) this.a;
                    fctl.b(obj);
                    uri2 = uri3;
                    objD = obj;
                    eijuVarB = bxnoVar.b(uri2, jLongValue, contentType, (String) objD);
                    eijuVarB.getClass();
                    this.a = null;
                    this.b = null;
                    this.c = null;
                    this.f = 5;
                    if (fdxs.c(eijuVarB, this) == fcylVar) {
                        return fcylVar;
                    }
                    return fctx.a;
                }
                ContentType contentType2 = (ContentType) this.d;
                bxno bxnoVar2 = (bxno) this.c;
                Uri uri4 = (Uri) this.b;
                wor worVar3 = (wor) this.a;
                fctl.b(obj);
                uri = uri4;
                worVar = worVar3;
                contentType = contentType2;
                bxnoVar = bxnoVar2;
                objE2 = obj;
                jLongValue = ((Number) objE2).longValue();
                this.a = uri;
                this.b = bxnoVar;
                this.c = contentType;
                this.d = null;
                this.e = jLongValue;
                this.f = 4;
                objD = worVar.d(this);
                if (objD != fcylVar) {
                    return fcylVar;
                }
                uri2 = uri;
                eijuVarB = bxnoVar.b(uri2, jLongValue, contentType, (String) objD);
                eijuVarB.getClass();
                this.a = null;
                this.b = null;
                this.c = null;
                this.f = 5;
                if (fdxs.c(eijuVarB, this) == fcylVar) {
                }
                return fctx.a;
            }
            vvs vvsVar2 = (vvs) this.d;
            doht dohtVar2 = (doht) this.c;
            uri = (Uri) this.b;
            worVar = (wor) this.a;
            fctl.b(obj);
            dohtVar = dohtVar2;
            objE = obj;
            vvsVar = vvsVar2;
            long jLongValue2 = ((Number) objE).longValue();
            vvsVar.getClass();
            dohtVar.getClass();
            if (!(vvsVar instanceof vvr)) {
                doigVarD = vvt.d(((vvr) vvsVar).a, dohtVar, jLongValue2);
            } else if (vvsVar instanceof vvn) {
                doigVarD = vvt.d(((vvn) vvsVar).b, dohtVar, jLongValue2);
            } else if (vvsVar instanceof vvo) {
                doigVarD = ((vvo) vvsVar).b;
            } else {
                if (!(vvsVar instanceof vvm)) {
                    throw new fctg();
                }
                doigVarD = vvt.d(((vvm) vvsVar).b, dohtVar, jLongValue2);
            }
            String strA = doigVarD.a();
            ContentType contentTypeF = auby.f(strA);
            ekrw ekrwVarG2 = wor.a.g();
            ekrwVarG2.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl$process$4", "invokeSuspend", 105, "DraftAttachmentPostProcessorImpl.kt")).D("Original content type: %s. Resolved content type: %s", strA, contentTypeF);
            bxno bxnoVar3 = worVar.b;
            this.a = worVar;
            this.b = uri;
            this.c = bxnoVar3;
            this.d = contentTypeF;
            this.f = 3;
            objE2 = worVar.e(this);
            if (objE2 != fcylVar) {
                return fcylVar;
            }
            bxnoVar = bxnoVar3;
            contentType = contentTypeF;
            jLongValue = ((Number) objE2).longValue();
            this.a = uri;
            this.b = bxnoVar;
            this.c = contentType;
            this.d = null;
            this.e = jLongValue;
            this.f = 4;
            objD = worVar.d(this);
            if (objD != fcylVar) {
            }
        }
        if (((Boolean) objF).booleanValue()) {
            vvr vvrVar2 = this.g;
            uri = vvrVar2.b.c;
            if (uri == null) {
                dltd dltdVar = vvrVar2.a;
                uri = dltdVar instanceof dltn ? Uri.parse(((dltn) dltdVar).f()) : null;
            }
            if (uri != null) {
                worVar = this.h;
                this.a = worVar;
                this.b = uri;
                dohtVar = worVar.c;
                this.c = dohtVar;
                this.d = vvrVar2;
                this.f = 2;
                objE = worVar.e(this);
                vvsVar = vvrVar2;
                if (objE == fcylVar) {
                    return fcylVar;
                }
                long jLongValue22 = ((Number) objE).longValue();
                vvsVar.getClass();
                dohtVar.getClass();
                if (!(vvsVar instanceof vvr)) {
                }
                String strA2 = doigVarD.a();
                ContentType contentTypeF2 = auby.f(strA2);
                ekrw ekrwVarG22 = wor.a.g();
                ekrwVarG22.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarG22.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/processor/DraftAttachmentPostProcessorImpl$process$4", "invokeSuspend", 105, "DraftAttachmentPostProcessorImpl.kt")).D("Original content type: %s. Resolved content type: %s", strA2, contentTypeF2);
                bxno bxnoVar32 = worVar.b;
                this.a = worVar;
                this.b = uri;
                this.c = bxnoVar32;
                this.d = contentTypeF2;
                this.f = 3;
                objE2 = worVar.e(this);
                if (objE2 != fcylVar) {
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new won(this.g, this.h, fcxyVar);
    }
}
