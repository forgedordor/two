package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chlt extends fcyz implements fdat {
    int a;
    final /* synthetic */ chmd b;
    final /* synthetic */ String c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;
    final /* synthetic */ evvp f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chlt(fcxy fcxyVar, chmd chmdVar, String str, String str2, String str3, evvp evvpVar) {
        super(2, fcxyVar);
        this.b = chmdVar;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = evvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chlt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        if (r6.f(r1, r5) != r0) goto L18;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            chmd chmdVar = this.b;
            String str = this.c;
            String str2 = this.d;
            this.a = 1;
            if (chmdVar.a(str, str2, this) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        chmd chmdVar2 = this.b;
        evvp evvpVar = this.f;
        this.a = 3;
        chmd chmdVar3 = this.b;
        String str3 = chlu.a;
        String str4 = this.e;
        if (str4 == null) {
            str4 = new String();
        }
        this.a = 2;
        if (chmdVar3.g(str4, this) != fcylVar) {
            chmd chmdVar22 = this.b;
            evvp evvpVar2 = this.f;
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        chlt chltVar = new chlt(fcxyVar, this.b, this.c, this.d, this.e, this.f);
        chltVar.g = obj;
        return chltVar;
    }
}
