package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dwf extends fcyz implements fdat {
    int a;
    final /* synthetic */ dwj b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dwf(dwj dwjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dwjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dwf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[Catch: all -> 0x0063, TryCatch #1 {all -> 0x0063, blocks: (B:14:0x0025, B:16:0x002f, B:18:0x003d), top: B:36:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005e -> B:36:0x0025). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Throwable th;
        dwf dwfVar;
        fdjx fdjxVar;
        Throwable th2;
        dvw dvwVar;
        dwj dwjVar;
        float fEn;
        float fEn2;
        dyk dykVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i != 0) {
                try {
                    if (i != 1) {
                        fdjxVar = (fdjx) this.c;
                        fctl.b(obj);
                    } else {
                        fdjxVar = (fdjx) this.c;
                        fctl.b(obj);
                        try {
                            dvwVar = (dvw) obj;
                            dwjVar = this.b;
                            fEn = dwjVar.b.en(6.0f);
                            fEn2 = dwjVar.b.en(1.0f);
                            dykVar = dwjVar.a;
                            this.c = fdjxVar;
                            this.a = 2;
                            if (dwjVar.a(dykVar, dvwVar, fEn, fEn2, dwfVar) != fcylVar) {
                            }
                            return fcylVar;
                        } catch (Throwable th3) {
                            th2 = th3;
                            th = th2;
                            dwfVar.b.e = null;
                            throw th;
                        }
                        dwfVar = this;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    dwfVar = this;
                    dwfVar.b.e = null;
                    throw th;
                }
            } else {
                fctl.b(obj);
                fdjxVar = (fdjx) this.c;
            }
            if (!fdlw.h(fdjxVar.hE())) {
                fdoa fdoaVar = this.b.c;
                this.c = fdjxVar;
                this.a = 1;
                obj = fdoaVar.i(this);
                if (obj != fcylVar) {
                    dvwVar = (dvw) obj;
                    dwjVar = this.b;
                    fEn = dwjVar.b.en(6.0f);
                    fEn2 = dwjVar.b.en(1.0f);
                    dykVar = dwjVar.a;
                    this.c = fdjxVar;
                    this.a = 2;
                    dwfVar = this;
                    if (dwjVar.a(dykVar, dvwVar, fEn, fEn2, dwfVar) != fcylVar) {
                        if (!fdlw.h(fdjxVar.hE())) {
                            this.b.e = null;
                            return fctx.a;
                        }
                    }
                }
                return fcylVar;
            }
        } catch (Throwable th5) {
            th2 = th5;
            dwfVar = this;
            th = th2;
            dwfVar.b.e = null;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dwf dwfVar = new dwf(this.b, fcxyVar);
        dwfVar.c = obj;
        return dwfVar;
    }
}
