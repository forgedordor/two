package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxma extends fcyz implements fdat {
    int a;
    final /* synthetic */ dxmj b;
    final /* synthetic */ String c;
    final /* synthetic */ String d = "oauth2:https://www.googleapis.com/auth/notifications";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxma(dxmj dxmjVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dxmjVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxma) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return (defpackage.dxft) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r5 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
    
        return (defpackage.dxft) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != 1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r5 == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            if (fbce.b()) {
                dxmj dxmjVar = this.b;
                String str = this.c;
                String str2 = this.d;
                this.a = 1;
                obj = dxmjVar.i(str, str2, this);
            } else {
                dxmj dxmjVar2 = this.b;
                String str3 = this.c;
                String str4 = this.d;
                this.a = 2;
                obj = dxmjVar2.h(str3, str4, this);
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxma(this.b, this.c, fcxyVar);
    }
}
