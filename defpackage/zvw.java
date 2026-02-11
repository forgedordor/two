package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zvw extends fcyz implements fdaw {
    /* synthetic */ Object a;
    /* synthetic */ boolean b;
    /* synthetic */ Object c;
    /* synthetic */ boolean d;
    final /* synthetic */ zvx e;
    final /* synthetic */ ajlt f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvw(zvx zvxVar, ajlt ajltVar, fcxy fcxyVar) {
        super(5, fcxyVar);
        this.e = zvxVar;
        this.f = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaw
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
        zvw zvwVar = new zvw(this.e, this.f, (fcxy) obj5);
        zvwVar.a = (aoer) obj;
        zvwVar.b = zBooleanValue;
        zvwVar.c = (dnvg) obj3;
        zvwVar.d = zBooleanValue2;
        return zvwVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v10, resolved type: angr */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: angr */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Type inference failed for: r5v1, types: [aoer, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        anho anhoVar;
        angr angrVarI;
        angr angrVarI2;
        fctl.b(obj);
        ?? r5 = this.a;
        boolean z = this.b;
        Object obj2 = this.c;
        if (this.d || !z) {
            return null;
        }
        zvx zvxVar = this.e;
        if (((arxn) zvxVar.g.b()).a()) {
            anhoVar = (r5 == 0 || (angrVarI2 = this.f.i()) == 0) ? null : angrVarI2.c(r5);
        } else {
            anhj anhjVarB = (r5 == 0 || (angrVarI = this.f.i()) == 0) ? null : angrVarI.b(r5);
            if (anhjVarB != null) {
                anhoVar = new anho(anhjVarB, null);
            }
        }
        return zvxVar.a(this.f, anhoVar, obj2 != null ? anhp.b((dnvg) obj2) : null);
    }
}
