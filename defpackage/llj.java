package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class llj extends fcyz implements fdap {
    Object a;
    int b;
    final /* synthetic */ llo c;
    final /* synthetic */ fcyh d;
    final /* synthetic */ fdat e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llj(llo lloVar, fcyh fcyhVar, fdat fdatVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.c = lloVar;
        this.d = fcyhVar;
        this.e = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ljt ljtVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            llo lloVar = this.c;
            this.b = 1;
            obj = lloVar.k(true, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                Object obj3 = this.a;
                fctl.b(obj);
                return obj3;
            }
            ljtVar = (ljt) this.a;
            fctl.b(obj);
            obj2 = ljtVar.a;
            if ((obj2 == null ? obj2.hashCode() : 0) == ljtVar.b) {
                throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
            }
            if (!fdbq.f(obj2, obj)) {
                llo lloVar2 = this.c;
                this.a = obj;
                this.b = 3;
                if (lloVar2.l(obj, true, this) == fcylVar) {
                    return fcylVar;
                }
            }
            return obj;
        }
        fctl.b(obj);
        fcyh fcyhVar = this.d;
        ljt ljtVar2 = (ljt) obj;
        lli lliVar = new lli(this.e, ljtVar2, null);
        this.a = ljtVar2;
        this.b = 2;
        Object objA = fdin.a(fcyhVar, lliVar, this);
        if (objA != fcylVar) {
            ljtVar = ljtVar2;
            obj = objA;
            obj2 = ljtVar.a;
            if ((obj2 == null ? obj2.hashCode() : 0) == ljtVar.b) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new llj(this.c, this.d, this.e, (fcxy) obj).b(fctx.a);
    }
}
