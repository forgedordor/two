package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class otm extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ots d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public otm(ots otsVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = otsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((otm) c((owr) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009e  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        owr owrVar;
        feav feavVar;
        Object obj2;
        orp orpVarA;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            owr owrVar2 = (owr) this.e;
            ots otsVar = this.d;
            if (!otsVar.f.compareAndSet(false, true)) {
                throw new IllegalStateException("Attempt to collect twice from pageEventFlow, which is an illegal operation. Did you forget to call Flow<PagingData<*>>.cachedIn(coroutineScope)?");
            }
            fdil.d(owrVar2, null, null, new otg(otsVar, owrVar2, null), 3);
            fdoa fdoaVarA = fdod.a(0, 0, 6);
            fdil.d(owrVar2, null, null, new oti(otsVar, fdoaVarA, null), 3);
            fdil.d(owrVar2, null, null, new otl(fdoaVarA, otsVar, null), 3);
            this.e = owrVar2;
            this.a = null;
            this.b = null;
            this.c = 2;
            if (otsVar.c(this) != fcylVar) {
                owrVar = owrVar2;
            }
            return fcylVar;
        }
        if (i == 1) {
            ott ottVar = (ott) this.b;
            fctl.b(obj);
            try {
                ottVar.b.e(null);
                throw null;
            } catch (Throwable unused) {
                throw null;
            }
        }
        if (i != 2) {
            Object obj3 = this.b;
            Object obj4 = this.a;
            owrVar = (owr) this.e;
            fctl.b(obj);
            feavVar = obj3;
            obj2 = obj4;
            try {
                orpVarA = ((ott) obj2).b.j.a(orr.a);
                feavVar.d();
                if (!(orpVarA instanceof orm)) {
                    this.d.h(owrVar);
                }
                return fctx.a;
            } catch (Throwable th) {
                feavVar.d();
                throw th;
            }
        }
        owr owrVar3 = (owr) this.e;
        fctl.b(obj);
        owrVar = owrVar3;
        ots otsVar2 = this.d;
        this.e = owrVar;
        ott ottVar2 = otsVar2.h;
        this.a = ottVar2;
        feav feavVar2 = ottVar2.a;
        this.b = feavVar2;
        this.c = 3;
        if (feavVar2.b(this) != fcylVar) {
            feavVar = feavVar2;
            obj2 = ottVar2;
            orpVarA = ((ott) obj2).b.j.a(orr.a);
            feavVar.d();
            if (!(orpVarA instanceof orm)) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        otm otmVar = new otm(this.d, fcxyVar);
        otmVar.e = obj;
        return otmVar;
    }
}
