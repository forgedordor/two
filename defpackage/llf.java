package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class llf extends fcyz implements fdat {
    Object a;
    int b;
    /* synthetic */ boolean c;
    final /* synthetic */ llo d;
    final /* synthetic */ int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llf(llo lloVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = lloVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((llf) c(bool, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        int iIntValue;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            z = this.c;
            llo lloVar = this.d;
            this.b = 1;
            obj = lloVar.j(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.a;
            fctl.b(obj);
            Object obj3 = obj2;
            iIntValue = ((Number) obj).intValue();
            obj = obj3;
            return new ljt(obj, obj != null ? obj.hashCode() : 0, iIntValue);
        }
        z = this.c;
        fctl.b(obj);
        if (!z) {
            iIntValue = this.e;
            return new ljt(obj, obj != null ? obj.hashCode() : 0, iIntValue);
        }
        lmg lmgVarC = this.d.c();
        this.a = obj;
        this.b = 2;
        Object objD = lmgVarC.d();
        if (objD != fcylVar) {
            obj2 = obj;
            obj = objD;
            Object obj32 = obj2;
            iIntValue = ((Number) obj).intValue();
            obj = obj32;
            return new ljt(obj, obj != null ? obj.hashCode() : 0, iIntValue);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        llf llfVar = new llf(this.d, this.e, fcxyVar);
        llfVar.c = ((Boolean) obj).booleanValue();
        return llfVar;
    }
}
