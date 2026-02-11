package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class glt extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ddp d;
    final /* synthetic */ List e;
    final /* synthetic */ hri f;
    final /* synthetic */ hrg g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glt(ddp ddpVar, List list, hri hriVar, hrg hrgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ddpVar;
        this.e = list;
        this.f = hriVar;
        this.g = hrgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((glt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0063 A[PHI: r1 r4 r13
      0x0063: PHI (r1v3 java.lang.Object) = (r1v4 java.lang.Object), (r1v6 java.lang.Object) binds: [B:9:0x0061, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r4v2 fdjx) = (r4v3 fdjx), (r4v5 fdjx) binds: [B:9:0x0061, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r13v3 fdkf) = (r13v6 fdkf), (r13v7 fdkf) binds: [B:9:0x0061, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0070 -> B:8:0x003d). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        Object dgiVar;
        fdkf fdkfVarC;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.h;
            dgiVar = new dgi(0.6f, 200.0f, new Float(0.1f));
        } else {
            if (i == 1) {
                Object obj2 = this.b;
                Object obj3 = this.a;
                fdjx fdjxVar2 = (fdjx) this.h;
                fctl.b(obj);
                fdkfVarC = obj2;
                dgiVar = obj3;
                fdjxVar = fdjxVar2;
                this.h = fdjxVar;
                this.a = dgiVar;
                this.b = null;
                this.c = 2;
                if (fdkfVarC.c(this) != fcylVar) {
                }
                return fcylVar;
            }
            dgiVar = this.a;
            fdjxVar = (fdjx) this.h;
            fctl.b(obj);
        }
        fdkfVarC = fdil.c(fdjxVar, null, new gls(this.d, (dgi) dgiVar, this.e, this.f, this.g, null), 3);
        this.h = fdjxVar;
        this.a = dgiVar;
        this.b = fdkfVarC;
        this.c = 1;
        if (fdkj.c(650L, this) != fcylVar) {
            this.h = fdjxVar;
            this.a = dgiVar;
            this.b = null;
            this.c = 2;
            if (fdkfVarC.c(this) != fcylVar) {
                fdkfVarC = fdil.c(fdjxVar, null, new gls(this.d, (dgi) dgiVar, this.e, this.f, this.g, null), 3);
                this.h = fdjxVar;
                this.a = dgiVar;
                this.b = fdkfVarC;
                this.c = 1;
                if (fdkj.c(650L, this) != fcylVar) {
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        glt gltVar = new glt(this.d, this.e, this.f, this.g, fcxyVar);
        gltVar.h = obj;
        return gltVar;
    }
}
