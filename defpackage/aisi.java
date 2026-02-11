package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aisi extends fcyz implements fdat {
    int a;
    final /* synthetic */ aisn b;
    final /* synthetic */ ellh c;
    final /* synthetic */ emxt d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aisi(aisn aisnVar, ellh ellhVar, emxt emxtVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aisnVar;
        this.c = ellhVar;
        this.d = emxtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aisi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            aisn aisnVar = this.b;
            ellh ellhVar = this.c;
            emxt emxtVar = this.d;
            this.a = 1;
            cczv cczvVar = aish.a;
            fcvo fcvoVar = fcvo.a;
            ellf ellfVarB = ellf.b(ellhVar.j);
            if (ellfVarB == null) {
                ellfVarB = ellf.UNKNOWN_BUGLE_EVENT_TYPE;
            }
            if (fcvoVar.contains(ellfVarB)) {
                evsx evsxVar = ((ewtm) aish.a.e()).b;
                ellf ellfVarB2 = ellf.b(ellhVar.j);
                if (ellfVarB2 == null) {
                    ellfVarB2 = ellf.UNKNOWN_BUGLE_EVENT_TYPE;
                }
                if (evsxVar.contains(new Integer(ellfVarB2.f11do))) {
                    if (!fcvoVar.contains(emxtVar) || ((ewtm) aish.b.e()).b.contains(new Integer(emxtVar.ds))) {
                        ((Boolean) aish.c.e()).booleanValue();
                        obj = aisnVar.b(this);
                    }
                    if (obj == fcylVar) {
                    }
                } else {
                    obj = true;
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                }
            }
        }
        return Boolean.valueOf(!((Boolean) obj).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aisi(this.b, this.c, this.d, fcxyVar);
    }
}
