package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dyi extends fcyz implements fdat {
    long a;
    int b;
    /* synthetic */ long c;
    final /* synthetic */ dyk d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyi(dyk dykVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dyi) c(new kjo(((kjo) obj).a), (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        long j;
        long j2;
        long j3;
        long j4;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            long j5 = this.c;
            iqt iqtVar = this.d.f;
            this.b = 1;
            obj = iqtVar.e(j5, this);
            if (obj != fcylVar) {
                j = j5;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                j4 = this.a;
                j3 = this.c;
                fctl.b(obj);
                return new kjo(kjo.c(j3, kjo.c(j4, ((kjo) obj).a)));
            }
            j2 = this.a;
            j = this.c;
            fctl.b(obj);
            long j6 = ((kjo) obj).a;
            iqt iqtVar2 = this.d.f;
            long jC = kjo.c(j2, j6);
            this.c = j;
            this.a = j6;
            this.b = 3;
            obj = iqtVar2.d(jC, j6, this);
            if (obj != fcylVar) {
                j3 = j;
                j4 = j6;
                return new kjo(kjo.c(j3, kjo.c(j4, ((kjo) obj).a)));
            }
            return fcylVar;
        }
        j = this.c;
        fctl.b(obj);
        long jC2 = kjo.c(j, ((kjo) obj).a);
        dyk dykVar = this.d;
        this.c = j;
        this.a = jC2;
        this.b = 2;
        obj = dykVar.a(jC2, this);
        if (obj != fcylVar) {
            j2 = jC2;
            long j62 = ((kjo) obj).a;
            iqt iqtVar22 = this.d.f;
            long jC3 = kjo.c(j2, j62);
            this.c = j;
            this.a = j62;
            this.b = 3;
            obj = iqtVar22.d(jC3, j62, this);
            if (obj != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dyi dyiVar = new dyi(this.d, fcxyVar);
        dyiVar.c = ((kjo) obj).a;
        return dyiVar;
    }
}
