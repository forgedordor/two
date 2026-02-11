package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atfs extends fcyz implements fdat {
    int a;
    final /* synthetic */ atfx b;
    final /* synthetic */ atha c;
    final /* synthetic */ athh d;
    final /* synthetic */ athk e;
    final /* synthetic */ atii f;
    final /* synthetic */ fdlt g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atfs(fcxy fcxyVar, atfx atfxVar, fdlt fdltVar, atha athaVar, athh athhVar, athk athkVar, atii atiiVar) {
        super(2, fcxyVar);
        this.b = atfxVar;
        this.g = fdltVar;
        this.c = athaVar;
        this.d = athhVar;
        this.e = athkVar;
        this.f = atiiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((atfs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d2  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objH;
        ejxm ejxmVar;
        atfx atfxVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            if (this.b.l.a()) {
                fdlt fdltVar = this.g;
                this.a = 1;
                if (fdltVar.o(this) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            if (i != 1) {
                ejxmVar = (ejxm) this.h;
                fctl.b(obj);
                objH = obj;
                eood eoodVar = new eood((atim) objH, ejxmVar.d());
                Object obj3 = eoodVar.a;
                atha athaVar = this.c;
                athaVar.e.e = eoodVar.b;
                ekrg ekrgVar = atfx.a;
                ekrw ekrwVarH = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH.X(ekrzVar, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                athh athhVar = this.d;
                ekrz ekrzVar2 = coie.j;
                ekrdVar.X(ekrzVar2, athhVar);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor$startPipeline$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 227, "FileTransferProcessor.kt")).q("Finished processing pipeline for processing id.");
                atfxVar = this.b;
                if (((aqzq) atfxVar.i.b()).a()) {
                    obj2 = obj3;
                } else {
                    fdjx fdjxVar = atfxVar.b;
                    fcyi fcyiVar = fcyi.a;
                    obj2 = obj3;
                    fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new atft(null, atfxVar, athhVar, athaVar));
                }
                if (!this.e.l()) {
                    ekrw ekrwVarH2 = ekrgVar.h();
                    ekrwVarH2.X(ekrzVar, "BugleFileTransfer");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(ekrzVar2, athhVar);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor$startPipeline$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 250, "FileTransferProcessor.kt")).q("Pipeline is paused. Keeping it in the inProgressFileTransferMap.");
                    return obj2;
                }
                athf athfVar = (athf) atfxVar.f.remove(athhVar);
                if (athfVar != null) {
                    ekrw ekrwVarH3 = ekrgVar.h();
                    ekrwVarH3.X(ekrzVar, "BugleFileTransfer");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                    ekrdVar3.X(ekrzVar2, athhVar);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor$startPipeline$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 257, "FileTransferProcessor.kt")).t("Removed processing pipeline from the inProgressFileTransferMap. isCancelled=%s", Boolean.valueOf(athfVar.a.k()));
                }
                return obj2;
            }
            fctl.b(obj);
        }
        athk athkVar = this.e;
        atha athaVar2 = this.c;
        atii atiiVar = this.f;
        ejxm ejxmVarB = ejxm.b();
        this.h = ejxmVarB;
        this.a = 2;
        objH = athkVar.h(athaVar2, atiiVar, this);
        if (objH != fcylVar) {
            ejxmVar = ejxmVarB;
            eood eoodVar2 = new eood((atim) objH, ejxmVar.d());
            Object obj32 = eoodVar2.a;
            atha athaVar3 = this.c;
            athaVar3.e.e = eoodVar2.b;
            ekrg ekrgVar2 = atfx.a;
            ekrw ekrwVarH4 = ekrgVar2.h();
            ekrz ekrzVar3 = eksq.a;
            ekrwVarH4.X(ekrzVar3, "BugleFileTransfer");
            ekrd ekrdVar4 = (ekrd) ekrwVarH4;
            athh athhVar2 = this.d;
            ekrz ekrzVar22 = coie.j;
            ekrdVar4.X(ekrzVar22, athhVar2);
            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/FileTransferProcessor$startPipeline$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 227, "FileTransferProcessor.kt")).q("Finished processing pipeline for processing id.");
            atfxVar = this.b;
            if (((aqzq) atfxVar.i.b()).a()) {
            }
            if (!this.e.l()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        atfs atfsVar = new atfs(fcxyVar, this.b, this.g, this.c, this.d, this.e, this.f);
        atfsVar.h = obj;
        return atfsVar;
    }
}
