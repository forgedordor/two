package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmgi extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ Duration c;
    final /* synthetic */ ddp d;
    final /* synthetic */ ddp e;
    final /* synthetic */ ddp f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmgi(ddp ddpVar, Duration duration, ddp ddpVar2, ddp ddpVar3, ddp ddpVar4, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = duration;
        this.d = ddpVar2;
        this.e = ddpVar3;
        this.f = ddpVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmgi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0031, code lost:
    
        if (defpackage.fdjy.a(r4, r5) == r0) goto L13;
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
        dmgd dmgdVar = new dmgd(this.b, this.c, null);
        this.a = 1;
        if (fdjy.a(dmgdVar, this) != fcylVar) {
        }
        return fcylVar;
        dmgh dmghVar = new dmgh(this.d, this.e, this.f, null);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmgi(this.b, this.c, this.d, this.e, this.f, fcxyVar);
    }
}
