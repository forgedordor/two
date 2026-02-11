package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgoh extends fcyz implements fdat {
    int a;
    final /* synthetic */ Duration b;
    final /* synthetic */ dgom c;
    final /* synthetic */ Object d;
    final /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgoh(Duration duration, dgom dgomVar, Object obj, Object obj2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = duration;
        this.c = dgomVar;
        this.d = obj;
        this.e = obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dgoh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        if (r5.i(r1, r2, r4) == r0) goto L13;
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
        Duration duration = this.b;
        this.a = 1;
        if (febp.a(duration, this) != fcylVar) {
        }
        return fcylVar;
        dgom dgomVar = this.c;
        Object obj2 = this.d;
        Object obj3 = this.e;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dgoh(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
