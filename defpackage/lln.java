package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lln extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdcg c;
    final /* synthetic */ llo d;
    final /* synthetic */ Object e;
    final /* synthetic */ boolean f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lln(fdcg fdcgVar, llo lloVar, Object obj, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdcgVar;
        this.d = lloVar;
        this.e = obj;
        this.f = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((lln) c((lme) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005b, code lost:
    
        if (r6 == r0) goto L24;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        lme lmeVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            lme lmeVar2 = (lme) this.g;
            obj2 = this.c;
            lmg lmgVarC = this.d.c();
            this.g = lmeVar2;
            this.a = obj2;
            this.b = 1;
            Object objE = lmgVarC.e();
            if (objE != fcylVar) {
                lmeVar = lmeVar2;
                obj = objE;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (this.f) {
                llo lloVar = this.d;
                Object obj3 = this.e;
                lloVar.c.b(new ljt(obj3, obj3 != null ? obj3.hashCode() : 0, this.c.a));
            }
            return fctx.a;
        }
        obj2 = this.a;
        lmeVar = (lme) this.g;
        fctl.b(obj);
        ((fdcg) obj2).a = ((Number) obj).intValue();
        Object obj4 = this.e;
        this.g = null;
        this.a = null;
        this.b = 2;
        lmeVar.c();
        Object objA = lmc.a(lmeVar.a, new lmd(lmeVar, obj4, null), this);
        if (objA != fcylVar) {
            objA = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        lln llnVar = new lln(this.c, this.d, this.e, this.f, fcxyVar);
        llnVar.g = obj;
        return llnVar;
    }
}
