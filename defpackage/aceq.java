package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aceq extends fcyz implements fdat {
    Object a;
    int b;
    int c;
    final /* synthetic */ acex d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aceq(acex acexVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = acexVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aceq) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (r11.fO(r4, r12) == r0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        int i;
        fduf fdufVar;
        fcyl fcylVar = fcyl.a;
        int i2 = this.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.e;
            acex acexVar = this.d;
            i = acexVar.c.a != null ? 1 : 0;
            this.e = fdpmVar;
            fduf fdufVar2 = acexVar.l;
            this.a = fdufVar2;
            this.b = i;
            this.c = 1;
            obj = acexVar.a(this);
            fdufVar = fdufVar2;
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        i = this.b;
        Object obj2 = this.a;
        fdpmVar = (fdpm) this.e;
        fctl.b(obj);
        fdufVar = obj2;
        fduf fdufVar3 = fdufVar;
        fdpm fdpmVar2 = fdpmVar;
        boolean z = 1 == i;
        final acex acexVar2 = this.d;
        acey aceyVar = new acey(z, fdufVar3, (String) obj, new fdae() { // from class: aceo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                efwo efwoVar;
                acex acexVar3 = acexVar2;
                auvw.k(acexVar3.b, null, null, new acev(acexVar3, null), 3);
                if (((Boolean) ((cczi) crbf.bt.get()).e()).booleanValue() && (efwoVar = acexVar3.c.a) != null) {
                    auvw.k(acexVar3.i, null, null, new acew(acexVar3, efwoVar, null), 3);
                }
                return fctx.a;
            }
        }, new acep(acexVar2), acexVar2.m.a);
        this.e = null;
        this.a = null;
        this.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aceq aceqVar = new aceq(this.d, fcxyVar);
        aceqVar.e = obj;
        return aceqVar;
    }
}
