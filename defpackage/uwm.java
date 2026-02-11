package defpackage;

import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class uwm extends fcyz implements fdat {
    int a;
    final /* synthetic */ Optional b;
    final /* synthetic */ List c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uwm(Optional optional, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = optional;
        this.c = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((uwm) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (r7 != r0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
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
            fdpmVar = (fdpm) this.d;
            int i2 = agqq.a;
            Optional optional = this.b;
            agqoVar = agqn.a;
            if (optional.isPresent()) {
                agqq agqqVar = (agqq) optional.get();
                List list = this.c;
                this.d = fdpmVar;
                this.a = 1;
                obj = agqm.a(agqqVar, list, false, this, 2);
            } else {
                this.d = null;
                this.a = 2;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.d;
        fctl.b(obj);
        agqoVar = (agqo) obj;
        this.d = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        uwm uwmVar = new uwm(this.b, this.c, fcxyVar);
        uwmVar.d = obj;
        return uwmVar;
    }
}
