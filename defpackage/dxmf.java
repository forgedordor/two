package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxmf extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dxmj d;
    final /* synthetic */ dxly e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxmf(dxmj dxmjVar, dxly dxlyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dxmjVar;
        this.e = dxlyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxmf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0031 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x0084 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objA;
        dxmj dxmjVar;
        dxmj dxmjVar2;
        Object obj2;
        Throwable th;
        Object obj3;
        feav feavVar;
        feav feavVar2;
        fdmk fdmkVar;
        dxme dxmeVar;
        feav feavVar3;
        fdmk fdmkVar2;
        dxme dxmeVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
        } catch (Throwable th2) {
            objA = fctl.a(th2);
        }
        if (i == 0) {
            fctl.b(obj);
            dxmjVar = this.d;
            Object obj4 = this.e;
            try {
                feav feavVar4 = dxmjVar.e;
                this.f = dxmjVar;
                this.a = obj4;
                this.b = feavVar4;
                this.c = 1;
                if (feavVar4.b(this) != fcylVar) {
                    obj3 = obj4;
                    feavVar = feavVar4;
                    eksp ekspVar = dxmj.a;
                    dxlz dxlzVarG = dxmjVar.g((dxly) obj3);
                    feavVar.d();
                    dxmjVar.j(dxlzVarG);
                    feavVar2 = dxmjVar.e;
                    this.f = dxmjVar;
                    this.a = obj3;
                    this.b = feavVar2;
                    this.c = 2;
                    if (feavVar2.b(this) != fcylVar) {
                    }
                }
            } catch (Throwable th3) {
                dxmjVar2 = dxmjVar;
                obj2 = obj4;
                th = th3;
                fdmkVar = fdmk.a;
                dxmeVar = new dxme(dxmjVar2, (dxly) obj2, null);
                this.f = th;
                this.a = null;
                this.b = null;
                this.c = 4;
                if (fdin.a(fdmkVar, dxmeVar, this) != fcylVar) {
                }
                return fcylVar;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    objA = (dxlz) this.f;
                    fctl.b(obj);
                    return new fctk(objA);
                }
                Throwable th4 = (Throwable) this.f;
                fctl.b(obj);
                throw th4;
            }
            Object obj5 = this.b;
            obj2 = this.a;
            dxmjVar2 = (dxmj) this.f;
            try {
                fctl.b(obj);
                feavVar3 = obj5;
                obj2 = obj2;
                try {
                    eksp ekspVar2 = dxmj.a;
                    dxlz dxlzVarF = dxmjVar2.f((dxly) obj2);
                    dxmj.a.o().I("Refreshed oauth token for [%s, %s] expiration %s", ((dxly) obj2).a, ((dxly) obj2).b, dxlzVarF.c);
                    fdmkVar2 = fdmk.a;
                    dxmeVar2 = new dxme(dxmjVar2, (dxly) obj2, null);
                    this.f = dxlzVarF;
                    this.a = null;
                    this.b = null;
                    this.c = 3;
                    if (fdin.a(fdmkVar2, dxmeVar2, this) != fcylVar) {
                        objA = dxlzVarF;
                        return new fctk(objA);
                    }
                } finally {
                }
            } catch (Throwable th5) {
                th = th5;
                fdmkVar = fdmk.a;
                dxmeVar = new dxme(dxmjVar2, (dxly) obj2, null);
                this.f = th;
                this.a = null;
                this.b = null;
                this.c = 4;
                if (fdin.a(fdmkVar, dxmeVar, this) != fcylVar) {
                }
                return fcylVar;
            }
            return fcylVar;
        }
        Object obj6 = this.b;
        Object obj7 = this.a;
        dxmj dxmjVar3 = (dxmj) this.f;
        try {
            fctl.b(obj);
            dxmjVar = dxmjVar3;
            feavVar = obj6;
            obj3 = obj7;
        } catch (Throwable th6) {
            th = th6;
            obj2 = obj7;
            dxmjVar2 = dxmjVar3;
            fdmkVar = fdmk.a;
            dxmeVar = new dxme(dxmjVar2, (dxly) obj2, null);
            this.f = th;
            this.a = null;
            this.b = null;
            this.c = 4;
            if (fdin.a(fdmkVar, dxmeVar, this) != fcylVar) {
                throw th;
            }
            return fcylVar;
        }
        try {
            try {
                eksp ekspVar3 = dxmj.a;
                dxlz dxlzVarG2 = dxmjVar.g((dxly) obj3);
                feavVar.d();
                dxmjVar.j(dxlzVarG2);
                feavVar2 = dxmjVar.e;
                this.f = dxmjVar;
                this.a = obj3;
                this.b = feavVar2;
                this.c = 2;
                if (feavVar2.b(this) != fcylVar) {
                    obj2 = obj3;
                    dxmjVar2 = dxmjVar;
                    feavVar3 = feavVar2;
                    eksp ekspVar22 = dxmj.a;
                    dxlz dxlzVarF2 = dxmjVar2.f((dxly) obj2);
                    dxmj.a.o().I("Refreshed oauth token for [%s, %s] expiration %s", ((dxly) obj2).a, ((dxly) obj2).b, dxlzVarF2.c);
                    fdmkVar2 = fdmk.a;
                    dxmeVar2 = new dxme(dxmjVar2, (dxly) obj2, null);
                    this.f = dxlzVarF2;
                    this.a = null;
                    this.b = null;
                    this.c = 3;
                    if (fdin.a(fdmkVar2, dxmeVar2, this) != fcylVar) {
                    }
                }
            } finally {
            }
        } catch (Throwable th7) {
            obj2 = obj3;
            dxmjVar2 = dxmjVar;
            th = th7;
            fdmkVar = fdmk.a;
            dxmeVar = new dxme(dxmjVar2, (dxly) obj2, null);
            this.f = th;
            this.a = null;
            this.b = null;
            this.c = 4;
            if (fdin.a(fdmkVar, dxmeVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dxmf dxmfVar = new dxmf(this.d, this.e, fcxyVar);
        dxmfVar.f = obj;
        return dxmfVar;
    }
}
