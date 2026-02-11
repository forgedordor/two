package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahyx extends fcyz implements fdap {
    int a;
    final /* synthetic */ ahzi b;
    final /* synthetic */ UUID c;
    final /* synthetic */ aiba d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahyx(ahzi ahziVar, UUID uuid, aiba aibaVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = ahziVar;
        this.c = uuid;
        this.d = aibaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003d, code lost:
    
        if (r7.r(r1, r2, r6) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        ahzi ahziVar = this.b;
        Integer num = new Integer(5);
        UUID uuid = this.c;
        ahziVar.o.i("Starting new Restore Execution: workflowVersion: [%s] sessionId: [%s]", num, uuid);
        enzp enzpVar = enzp.INITIALIZE_RESTORE_WORKFLOW;
        this.a = 1;
        if (ahziVar.w(enzpVar, uuid, false, this) != fcylVar) {
        }
        return fcylVar;
        ahwd ahwdVar = (ahwd) this.b.b.b();
        UUID uuid2 = this.c;
        aiba aibaVar = this.d;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new ahyx(this.b, this.c, this.d, (fcxy) obj).b(fctx.a);
    }
}
