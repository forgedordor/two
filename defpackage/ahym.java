package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ahym extends fcyz implements fdap {
    int a;
    final /* synthetic */ ahzi b;
    final /* synthetic */ UUID c;
    final /* synthetic */ aiaf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahym(ahzi ahziVar, UUID uuid, aiaf aiafVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = ahziVar;
        this.c = uuid;
        this.d = aiafVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r8.g(r7) == r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ahzi ahziVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ahzi ahziVar2 = this.b;
            UUID uuid = this.c;
            enzp enzpVar = enzp.DO_COMPLETE_RESTORE;
            this.a = 1;
            if (ahzi.r(ahziVar2, enzpVar, uuid, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            ahziVar = this.b;
            if (ahziVar.m.a()) {
                cobl coblVar = (cobl) ahziVar.n.b();
                this.a = 4;
            }
            return fctx.a;
        }
        fctl.b(obj);
        ahzi ahziVar3 = this.b;
        Integer num = new Integer(5);
        UUID uuid2 = this.c;
        ahziVar3.o.i("Finalizing restore execution: workflowVersion: [%s] sessionId: [%s]", num, uuid2);
        aiaf aiafVar = this.d;
        if (!ahuj.a(aiafVar)) {
            ahwd ahwdVar = (ahwd) ahziVar3.b.b();
            this.a = 3;
            if (ahwdVar.f(uuid2, aiafVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        ahwd ahwdVar2 = (ahwd) ahziVar3.b.b();
        this.a = 2;
        if (ahwdVar2.s(uuid2, aiafVar, this) != fcylVar) {
            ahziVar = this.b;
            if (ahziVar.m.a()) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new ahym(this.b, this.c, this.d, (fcxy) obj).b(fctx.a);
    }
}
