package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbft extends fcyz implements fdat {
    int a;
    final /* synthetic */ cbfu b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbft(cbfu cbfuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cbfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbft) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x0005 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002f, code lost:
    
        if (r5 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fcyl fcylVar = fcyl.a;
        ?? r1 = this.a;
        boolean z = true;
        try {
            try {
            } catch (CancellationException e) {
                e = e;
                fdjxVar = r1;
            }
        } catch (CancellationException unused) {
            eiju eijuVar = this.b.c;
            eijuVar.getClass();
            this.c = r1;
            this.a = 2;
        }
        if (r1 == 0) {
            fctl.b(obj);
            fdjx fdjxVar2 = (fdjx) this.c;
            fdkf fdkfVar = this.b.a;
            this.c = fdjxVar2;
            this.a = 1;
            obj = fdkfVar.c(this);
            r1 = fdjxVar2;
        } else {
            if (r1 != 1) {
                fdjxVar = (fdjx) this.c;
                try {
                    fctl.b(obj);
                } catch (CancellationException e2) {
                    e = e2;
                    fdjy.e(fdjxVar, e);
                    return Boolean.valueOf(z);
                }
                return Boolean.valueOf(z);
            }
            fdjx fdjxVar3 = (fdjx) this.c;
            fctl.b(obj);
            r1 = fdjxVar3;
        }
        if (!((Boolean) obj).booleanValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cbft cbftVar = new cbft(this.b, fcxyVar);
        cbftVar.c = obj;
        return cbftVar;
    }
}
