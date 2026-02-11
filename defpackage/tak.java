package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tak extends fcyz implements fdap {
    int a;
    final /* synthetic */ tbe b;
    final /* synthetic */ dbwo c;
    final /* synthetic */ fbog d;
    final /* synthetic */ fcsf e;
    final /* synthetic */ Duration f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tak(tbe tbeVar, dbwo dbwoVar, fbog fbogVar, fcsf fcsfVar, Duration duration, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = tbeVar;
        this.c = dbwoVar;
        this.d = fbogVar;
        this.e = fcsfVar;
        this.f = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003d, code lost:
    
        if (r1.a(r2, r5, r4) == r0) goto L13;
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
        tbe tbeVar = this.b;
        dbwo dbwoVar = this.c;
        fbog fbogVar = this.d;
        fbogVar.getClass();
        this.a = 1;
        obj = tbeVar.a(dbwoVar, fbogVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        tbe tbeVar2 = this.b;
        tad tadVar = (tad) obj;
        tbe.g(this.e, tadVar.d);
        tbn tbnVar = (tbn) tbeVar2.h.b();
        Duration duration = this.f;
        duration.getClass();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new tak(this.b, this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
