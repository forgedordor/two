package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class taq extends fcyz implements fdap {
    int a;
    final /* synthetic */ tbe b;
    final /* synthetic */ dbws c;
    final /* synthetic */ fcsf d;
    final /* synthetic */ Duration e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public taq(tbe tbeVar, dbws dbwsVar, fcsf fcsfVar, Duration duration, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = tbeVar;
        this.c = dbwsVar;
        this.d = fcsfVar;
        this.e = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0038, code lost:
    
        if (r1.b(r2, r5, r4) == r0) goto L13;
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
        dbws dbwsVar = this.c;
        this.a = 1;
        obj = tbeVar.b(dbwsVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        tbe tbeVar2 = this.b;
        taf tafVar = (taf) obj;
        tbe.g(this.d, tafVar.d);
        tbn tbnVar = (tbn) tbeVar2.h.b();
        Duration duration = this.e;
        duration.getClass();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new taq(this.b, this.c, this.d, this.e, (fcxy) obj).b(fctx.a);
    }
}
