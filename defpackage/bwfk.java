package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwfk extends fcyz implements fdat {
    int a;
    final /* synthetic */ bwfq b;
    final /* synthetic */ ekot c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwfk(fcxy fcxyVar, bwfq bwfqVar, ekot ekotVar) {
        super(2, fcxyVar);
        this.b = bwfqVar;
        this.c = ekotVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwfk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009f, code lost:
    
        if (r10.b(1, r14, r13) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d8, code lost:
    
        if (r14.b(0, r1, r13) != r0) goto L33;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2 = fcyl.a;
        int i = this.a;
        try {
        } catch (RuntimeException e) {
            ekrw ekrwVarJ = bwfq.a.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeEtouffee");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl$doSetupScytaleSessions$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 144, "EtouffeeSessionSetupImpl.kt")).q("Failed to establish Scytale session");
            bwfq bwfqVar = this.b;
            ((ains) bwfqVar.k.b()).c("Bugle.Etouffee.Session.Failure.Count");
            bwvi bwviVar = bwvi.DOWNGRADE_FAILED_TO_SETUP_SCYTALE;
            this.a = 4;
        }
        if (i == 0) {
            fctl.b(obj);
            bwfq bwfqVar2 = this.b;
            ekot ekotVar = this.c;
            this.a = 1;
            Object objA = fdin.a(eicg.a(bwfqVar2.i), new bwfj(null, bwfqVar2, ekotVar), this);
            if (objA != obj2) {
                objA = fctx.a;
            }
            if (objA == obj2) {
            }
            return obj2;
        }
        if (i != 1) {
            if (i == 2 || i != 3) {
                fctl.b(obj);
            } else {
                fctl.b(obj);
            }
            return fctx.a;
        }
        fctl.b(obj);
        ekrw ekrwVarE = bwfq.a.e();
        ekrwVarE.X(eksq.a, "BugleE2eeEtouffee");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ekrz ekrzVar = cqnc.I;
        bwfq bwfqVar3 = this.b;
        ekrdVar.X(ekrzVar, bwfqVar3.l.d);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/datamodel/etouffee/impl/EtouffeeSessionSetupImpl$doSetupScytaleSessions$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 131, "EtouffeeSessionSetupImpl.kt")).q("Scytale sessions were established");
        Context context = ((bwbo) bwfqVar3.j.b()).a;
        if (dhka.k(context) && !dhka.g(context, "FileTransferServiceVersions", 2)) {
            bwvi bwviVar2 = bwvi.DOWNGRADE_FILE_UPLOAD_NOT_SUPPORTED;
            this.a = 3;
            if (bwfqVar3.b(0, bwviVar2, this) == obj2) {
                return obj2;
            }
            return fctx.a;
        }
        bwvi bwviVar3 = bwvi.DEFAULT;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bwfk bwfkVar = new bwfk(fcxyVar, this.b, this.c);
        bwfkVar.d = obj;
        return bwfkVar;
    }
}
