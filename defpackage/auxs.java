package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auxs implements fdvc {
    private final fctc a;
    private final List b = fcvo.a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auxs(fdae fdaeVar) {
        this.a = fctd.b(3, fdaeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (defpackage.fdkj.b(r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fduj, defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        auxr auxrVar;
        if (fcxyVar instanceof auxr) {
            auxrVar = (auxr) fcxyVar;
            int i = auxrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auxrVar.c = i - Integer.MIN_VALUE;
            } else {
                auxrVar = new auxr(this, fcxyVar);
            }
        }
        Object obj = auxrVar.a;
        Object obj2 = fcyl.a;
        int i2 = auxrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdlr fdlrVar = (fdlr) auxrVar.u().get(fdlr.c);
            if (fdlrVar != null) {
                fdlw.g(fdlrVar);
            }
            Object objB = b();
            auxrVar.c = 1;
            if (fdpmVar.fO(objB, auxrVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            throw new fcta();
        }
        fctl.b(obj);
        auxrVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b() {
        return this.a.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdvc
    public final Object c() {
        return b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fduj
    public final List d() {
        return this.b;
    }
}
