package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwax extends fcyz implements fdau {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    final /* synthetic */ cway c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwax(cway cwayVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = cwayVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        cwax cwaxVar = new cwax(this.c, (fcxy) obj3);
        cwaxVar.a = (ajlk) obj;
        cwaxVar.b = (ekgb) obj2;
        return cwaxVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v2, resolved type: cphz */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0029  */
    /* JADX WARN: Type inference failed for: r5v1, types: [ajlk, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        ?? r5 = this.a;
        Object obj2 = this.b;
        final cway cwayVar = this.c;
        dkpf dkpfVarB = ((cphz) cwayVar.d.b()).b(r5, (ekgb) obj2);
        if (dkpfVarB != null) {
            String string = dkpfVarB.a.toString();
            string.getClass();
            if (string.length() <= 0) {
                dkpfVarB = null;
            }
        }
        return new cwba(dkpfVarB, new fdae() { // from class: cwaw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cwfa cwfaVar = (cwfa) cwayVar.e.b();
                cwfaVar.a.f(cwhe.b);
                cwfaVar.c.f(false);
                return fctx.a;
            }
        }, new cwaz(null));
    }
}
