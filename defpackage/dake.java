package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dake extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ fdat c;
    final /* synthetic */ Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dake(fcxy fcxyVar, fdat fdatVar, Object obj) {
        super(3, fcxyVar);
        this.c = fdatVar;
        this.d = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        dake dakeVar = new dake((fcxy) obj3, this.c, this.d);
        dakeVar.e = (fdpm) obj;
        dakeVar.b = obj2;
        return dakeVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0006 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r6 != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (defpackage.fdpy.c(r1, r4, r5) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [fdpm] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpl fdpuVar;
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Exception e) {
            fdpuVar = new fdpu(new dajx(e));
            r1 = i;
        }
        if (i == 0) {
            fctl.b(obj);
            ?? r12 = this.e;
            fdat fdatVar = this.c;
            Object obj2 = this.d;
            this.a = 1;
            obj = fdatVar.a(obj2, this);
            i = r12;
        } else {
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            ?? r13 = this.e;
            fctl.b(obj);
            i = r13;
        }
        fdpuVar = new fdrc(new dakh((fdpl) obj), new dakd(null));
        r1 = i;
        this.e = null;
        this.a = 2;
    }
}
