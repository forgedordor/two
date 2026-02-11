package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aftq extends fcyz implements fdat {
    int a;
    final /* synthetic */ ajoy b;
    final /* synthetic */ aftr c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aftq(ajoy ajoyVar, aftr aftrVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ajoyVar;
        this.c = aftrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aftq) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x008e, code lost:
    
        if (r1.fO(r3, r9) == r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.d;
            eiju eijuVarC = this.b.c();
            eijuVarC.getClass();
            this.d = fdpmVar;
            this.a = 1;
            obj = fdxs.c(eijuVarC, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.d;
        fctl.b(obj);
        ekgb<ajov> ekgbVarG = (ekgb) obj;
        ekgb ekgbVarR = ekgb.r(new ajov("", 0, 1));
        ekgbVarR.getClass();
        ekgbVarG.getClass();
        if (!ekgbVarR.isEmpty()) {
            int i2 = ((ekoe) ekgbVarR).c;
            ekfw ekfwVar = new ekfw();
            ekfwVar.j(ekgbVarR);
            for (ajov ajovVar : ekgbVarG) {
                ekfwVar.h(new ajov(ajovVar.a, ajovVar.b + i2, ajovVar.c));
            }
            ekgbVarG = ekfwVar.g();
            ekgbVarG.getClass();
        }
        afts aftsVar = new afts(ekgbVarG);
        this.d = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aftq aftqVar = new aftq(this.b, this.c, fcxyVar);
        aftqVar.d = obj;
        return aftqVar;
    }
}
