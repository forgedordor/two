package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dvbu extends fcyz implements fdat {
    int a;
    final /* synthetic */ dvca b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dvbu(dvca dvcaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dvcaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dvbu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008e, code lost:
    
        if (r1.c(r9) != r0) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0085 A[PHI: r1
      0x0085: PHI (r1v9 fdkf) = (r1v8 fdkf), (r1v15 fdkf) binds: [B:18:0x0083, B:8:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdkf fdkfVar;
        fdkf fdkfVar2;
        dvca dvcaVar;
        Set setA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.c;
            dvca dvcaVar2 = this.b;
            ListenableFuture listenableFutureB = dvcaVar2.b.b();
            fdkf fdkfVarC = fdil.c(fdjxVar, null, new dvbs(listenableFutureB, null), 3);
            fdkfVarC.hK(new dvbt(listenableFutureB));
            this.c = fdkfVarC;
            this.a = 1;
            Object objA = fdjy.a(new dvck(dvcaVar2.c, null), this);
            if (objA != fcylVar) {
                fdkfVar = fdkfVarC;
                obj = objA;
            }
            return fcylVar;
        }
        if (i == 1) {
            fdkfVar = (fdkf) this.c;
            fctl.b(obj);
        } else {
            if (i == 2) {
                fdkfVar2 = (fdkf) this.c;
                fctl.b(obj);
                dvcaVar = this.b;
                setA = ((afx) obj).a();
                setA.getClass();
                this.c = fdkfVar2;
                this.a = 3;
                if (dvcaVar.g(setA, this) != fcylVar) {
                    this.c = null;
                    this.a = 4;
                }
                return fcylVar;
            }
            if (i != 3) {
                fctl.b(obj);
                return fctx.a;
            }
            fdkfVar2 = (fdkf) this.c;
            fctl.b(obj);
            this.c = null;
            this.a = 4;
        }
        fdkf fdkfVar3 = (fdkf) obj;
        this.c = fdkfVar3;
        this.a = 2;
        Object objC = fdkfVar.c(this);
        if (objC != fcylVar) {
            fdkfVar2 = fdkfVar3;
            obj = objC;
            dvcaVar = this.b;
            setA = ((afx) obj).a();
            setA.getClass();
            this.c = fdkfVar2;
            this.a = 3;
            if (dvcaVar.g(setA, this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dvbu dvbuVar = new dvbu(this.b, fcxyVar);
        dvbuVar.c = obj;
        return dvbuVar;
    }
}
