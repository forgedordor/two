package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agqz extends fcyz implements fdat {
    int a;
    final /* synthetic */ Optional b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agqz(Optional optional, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agqz) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        if (r7 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r1.fO(r4, r6) != r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        agqo agqoVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.c;
            int i2 = agqq.a;
            Optional optional = this.b;
            agqoVar = agqn.a;
            if (optional.isPresent()) {
                agqq agqqVar = (agqq) optional.get();
                this.c = fdpmVar;
                this.a = 1;
                obj = agqm.a(agqqVar, null, true, this, 1);
            } else {
                this.c = null;
                this.a = 2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.c;
        fctl.b(obj);
        agqoVar = (agqo) obj;
        this.c = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        agqz agqzVar = new agqz(this.b, fcxyVar);
        agqzVar.c = obj;
        return agqzVar;
    }
}
