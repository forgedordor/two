package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kmn extends fcyz implements fdat {
    int a;
    final /* synthetic */ knx b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kmn(knx knxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = knxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((kmn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:12:0x0040) to fix multi-entry loop: BACK_EDGE: B:12:0x0040 -> B:14:0x0043 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0043, code lost:
    
        if (r3.a() == r0) goto L13;
     */
    /* JADX WARN: Path cross not found for [B:16:0x0055, B:18:0x0059], limit reached: 22 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            fdjxVar = (fdjx) this.c;
            fctl.b(obj);
            knx knxVar = this.b;
            int[] iArr = knxVar.i;
            int i = iArr[0];
            int i2 = iArr[1];
            knxVar.a.getLocationOnScreen(iArr);
            if (i == iArr[0] || i2 != iArr[1]) {
                knxVar.l();
            }
            if (fdjy.g(fdjxVar)) {
                kmm kmmVar = kmm.a;
                this.c = fdjxVar;
                this.a = 1;
                jne jneVar = (jne) u().get(jne.a);
                if (jneVar != null) {
                    new jnf(kmmVar, null);
                } else if (hos.c(kmmVar, this) == fcylVar) {
                    return fcylVar;
                }
                knx knxVar2 = this.b;
                int[] iArr2 = knxVar2.i;
                int i3 = iArr2[0];
                int i22 = iArr2[1];
                knxVar2.a.getLocationOnScreen(iArr2);
                if (i3 == iArr2[0]) {
                }
                knxVar2.l();
                if (fdjy.g(fdjxVar)) {
                    return fctx.a;
                }
            }
        } else {
            fctl.b(obj);
            fdjxVar = (fdjx) this.c;
            if (fdjy.g(fdjxVar)) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        kmn kmnVar = new kmn(this.b, fcxyVar);
        kmnVar.c = obj;
        return kmnVar;
    }
}
