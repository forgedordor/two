package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cfue extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ cfut c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfue(cfut cfutVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cfutVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cfue) c((ezlb) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0086, code lost:
    
        if (r11.j.fO(r3, r10) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ezlb ezlbVar;
        Object obj2 = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ezlbVar = (ezlb) this.b;
            if (ezlbVar.b == 2) {
                cfut cfutVar = this.c;
                this.b = ezlbVar;
                this.a = 1;
                fdue fdueVar = cfutVar.j;
                cfuq cfuqVar = new cfuq(new fdtm(fdueVar.b(), new cfur(fdueVar, cfutVar, null)));
                Duration durationC = evxd.c(cfutVar.f);
                Object objA = fdtc.a(new fdrc(fdqn.a(cfuqVar, fdhi.j(fdhk.g(durationC.getSeconds(), fdhl.d), fdhk.f(durationC.getNano(), fdhl.a))), new cfus(null)), this);
                if (objA != obj2) {
                    objA = fctx.a;
                }
                if (objA != obj2) {
                }
                return obj2;
            }
        } else {
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            ezlbVar = (ezlb) this.b;
            fctl.b(obj);
        }
        cfut cfutVar2 = this.c;
        fctk fctkVar = new fctk(ezlbVar);
        this.b = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cfue cfueVar = new cfue(this.c, fcxyVar);
        cfueVar.b = obj;
        return cfueVar;
    }
}
