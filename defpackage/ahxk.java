package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahxk extends fcyz implements fdap {
    int a;
    final /* synthetic */ ahxy b;
    final /* synthetic */ UUID c;
    final /* synthetic */ aiaf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahxk(ahxy ahxyVar, UUID uuid, aiaf aiafVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = ahxyVar;
        this.c = uuid;
        this.d = aiafVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        if (r9.f(r1, r3, r8) == r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x004a, code lost:
    
        if (r9.s(r1, r3, r8) == r0) goto L12;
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
            ahxy ahxyVar = this.b;
            UUID uuid = this.c;
            ahxy.l(ahxyVar, enzp.DO_COMPLETE_RESTORE, uuid);
            ekrw ekrwVarH = ahxy.a.h();
            ekrwVarH.X(eksq.a, "BugleRestore");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps$doCompleteRestore$2", "invokeSuspend", 253, "BasicRestoreWorkflowSteps.kt")).t("Finalizing restore execution [%s]", uuid);
            aiaf aiafVar = this.d;
            if (ahuj.a(aiafVar)) {
                ahwd ahwdVar = (ahwd) ahxyVar.b.b();
                this.a = 1;
            } else {
                ahwd ahwdVar2 = (ahwd) ahxyVar.b.b();
                this.a = 2;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new ahxk(this.b, this.c, this.d, (fcxy) obj).b(fctx.a);
    }
}
