package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egwu extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdat c;
    final /* synthetic */ Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egwu(fdat fdatVar, Object obj, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdatVar;
        this.d = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((egwu) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(1:(1:(3:6|27|28)(5:7|32|8|19|24))(1:12))(3:13|(1:15)|29)|30|16|(3:18|19|24)|29|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0052, code lost:
    
        r5 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r1.fO(r5, r4) == r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fdpm fdpmVar2;
        eguz eguxVar;
        fdpm fdpmVar3;
        fdpm fdpmVar4;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdpm fdpmVar5 = (fdpm) this.e;
            egwz egwzVar = new egwz();
            this.e = fdpmVar5;
            this.b = 1;
            if (fdpmVar5.fO(egwzVar, this) != fcylVar) {
                fdpmVar = fdpmVar5;
            }
            return fcylVar;
        }
        if (i == 1) {
            fdpm fdpmVar6 = (fdpm) this.e;
            fctl.b(obj);
            fdpmVar = fdpmVar6;
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = this.a;
            fdpmVar2 = (fdpm) this.e;
            try {
                fctl.b(obj);
                fdpmVar4 = obj2;
                eguxVar = new eguy(obj);
                fdpmVar3 = fdpmVar4;
            } catch (Throwable th) {
                th = th;
                eguxVar = new egux(th);
                fdpmVar3 = fdpmVar2;
                egwy egwyVar = new egwy(eguxVar);
                this.e = null;
                this.a = null;
                this.b = 3;
            }
            egwy egwyVar2 = new egwy(eguxVar);
            this.e = null;
            this.a = null;
            this.b = 3;
        }
        fdat fdatVar = this.c;
        Object obj3 = this.d;
        this.e = fdpmVar;
        this.a = fdpmVar;
        this.b = 2;
        obj = fdatVar.a(obj3, this);
        if (obj != fcylVar) {
            fdpmVar2 = fdpmVar;
            fdpmVar4 = fdpmVar;
            eguxVar = new eguy(obj);
            fdpmVar3 = fdpmVar4;
            egwy egwyVar22 = new egwy(eguxVar);
            this.e = null;
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        egwu egwuVar = new egwu(this.c, this.d, fcxyVar);
        egwuVar.e = obj;
        return egwuVar;
    }
}
