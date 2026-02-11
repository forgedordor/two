package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class llg extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ fdci c;
    final /* synthetic */ llo d;
    final /* synthetic */ fdcg e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llg(fdci fdciVar, llo lloVar, fdcg fdcgVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = fdciVar;
        this.d = lloVar;
        this.e = fdcgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r6 != r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdcg fdcgVar;
        fdci fdciVar;
        fdcg fdcgVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (ljr unused) {
            fdcg fdcgVar3 = this.e;
            llo lloVar = this.d;
            Object obj2 = this.c.a;
            this.a = fdcgVar3;
            this.b = 3;
            Object objL = lloVar.l(obj2, true, this);
            if (objL != fcylVar) {
                fdcgVar = fdcgVar3;
                obj = objL;
            }
        }
        if (i == 0) {
            fctl.b(obj);
            fdciVar = this.c;
            llo lloVar2 = this.d;
            this.a = fdciVar;
            this.b = 1;
            obj = lloVar2.j(this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fdcgVar = (fdcg) this.a;
                fctl.b(obj);
                fdcgVar.a = ((Number) obj).intValue();
                return fctx.a;
            }
            fdcgVar2 = (fdcg) this.a;
            fctl.b(obj);
            fdcgVar2.a = ((Number) obj).intValue();
            return fctx.a;
        }
        fdciVar = (fdci) this.a;
        fctl.b(obj);
        fdciVar.a = obj;
        fdcgVar2 = this.e;
        lmg lmgVarC = this.d.c();
        this.a = fdcgVar2;
        this.b = 2;
        obj = lmgVarC.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new llg(this.c, this.d, this.e, (fcxy) obj).b(fctx.a);
    }
}
