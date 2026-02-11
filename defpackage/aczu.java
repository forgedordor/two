package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aczu extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aczv c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aczu(aczv aczvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aczvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aczu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Path cross not found for [B:16:0x0065, B:10:0x003c], limit reached: 22 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:14:0x0061). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        aoio aoioVar;
        ekqg ekqgVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarB = ((anpj) this.c.b.get()).b();
            eijuVarB.getClass();
            this.b = 1;
            obj = fdxs.c(eijuVarB, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i != 1) {
                obj2 = this.a;
                fctl.b(obj);
                aoioVar = (aoio) obj;
                if (aoioVar != null || !aoioVar.a()) {
                    ekqgVar = (ekqg) obj2;
                    if (ekqgVar.hasNext()) {
                        eiju eijuVarB2 = ((aoer) ekqgVar.next()).f().b();
                        eijuVarB2.getClass();
                        this.a = obj2;
                        this.b = 2;
                        obj = fdxs.c(eijuVarB2, this);
                        if (obj == fcylVar) {
                            return fcylVar;
                        }
                        aoioVar = (aoio) obj;
                        if (aoioVar != null) {
                        }
                        ekqgVar = (ekqg) obj2;
                        if (ekqgVar.hasNext()) {
                        }
                    }
                }
                return new aczs(aoioVar);
            }
            fctl.b(obj);
        }
        ekqh it = ((ekgb) obj).iterator();
        it.getClass();
        obj2 = it;
        aoioVar = null;
        ekqgVar = (ekqg) obj2;
        if (ekqgVar.hasNext()) {
        }
        return new aczs(aoioVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aczu(this.c, fcxyVar);
    }
}
