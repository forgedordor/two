package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caij extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ cppd c;
    final /* synthetic */ caim d;
    final /* synthetic */ String e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public caij(boolean z, cppd cppdVar, caim caimVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = cppdVar;
        this.d = caimVar;
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((caij) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
    
        if (r10 != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        return (com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        if (r10 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        return (com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType) r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != 1) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        bojh bojhVarA;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            if (this.b) {
                bojl bojlVarF = this.c.a().F();
                bojlVarF.as(new cnqj());
                bojhVarA = bojlVarF.a();
            } else {
                bojhVarA = this.c.a();
            }
            bojh bojhVar = bojhVarA;
            if (bojhVar.k() == 2) {
                caim caimVar = this.d;
                bojhVar.getClass();
                cppd cppdVar = this.c;
                this.a = 1;
                obj = caimVar.g(bojhVar, cppdVar, true, this);
            } else {
                caim caimVar2 = this.d;
                bojhVar.getClass();
                cppd cppdVar2 = this.c;
                String str = this.e;
                this.a = 2;
                obj = caimVar2.f(bojhVar, cppdVar2, str, true, this);
            }
            return fcylVar;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new caij(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
