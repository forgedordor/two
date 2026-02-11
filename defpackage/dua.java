package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dua extends fcyy implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdap c;
    final /* synthetic */ fdat d;
    final /* synthetic */ fdae e;
    final /* synthetic */ fdae f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dua(fdap fdapVar, fdat fdatVar, fdae fdaeVar, fdae fdaeVar2, fcxy fcxyVar) {
        super(fcxyVar);
        this.c = fdapVar;
        this.d = fdatVar;
        this.e = fdaeVar;
        this.f = fdaeVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dua) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0087, code lost:
    
        if (r12 == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        dua duaVar;
        ire ireVar2;
        Object obj2;
        ise iseVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.g;
            this.g = ireVar;
            this.b = 1;
            obj = dzm.g(ireVar, null, this, 2);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                duaVar = this;
                if (((Boolean) obj).booleanValue()) {
                    duaVar.e.invoke();
                } else {
                    duaVar.f.invoke();
                }
                return fctx.a;
            }
            Object obj3 = this.a;
            ireVar2 = (ire) this.g;
            fctl.b(obj);
            duaVar = this;
            obj2 = obj3;
            iseVar = (ise) obj;
            if (iseVar != null) {
                duaVar.c.invoke(new ihs(iseVar.c));
                final fdat fdatVar = duaVar.d;
                fdatVar.a(iseVar, new Float(((fdcf) obj2).a));
                fdap fdapVar = new fdap() { // from class: dtz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        ise iseVar2 = (ise) obj4;
                        fdatVar.a(iseVar2, Float.valueOf(Float.intBitsToFloat((int) (irt.a(iseVar2) >> 32))));
                        iseVar2.b();
                        return fctx.a;
                    }
                };
                duaVar.g = null;
                duaVar.a = null;
                duaVar.b = 3;
                obj = duh.k(ireVar2, iseVar.a, fdapVar, this);
            }
            return fctx.a;
        }
        ireVar = (ire) this.g;
        fctl.b(obj);
        ire ireVar3 = ireVar;
        ise iseVar2 = (ise) obj;
        final fdcf fdcfVar = new fdcf();
        long j = iseVar2.a;
        int i2 = iseVar2.i;
        fdat fdatVar2 = new fdat() { // from class: dty
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj4, Object obj5) {
                float fFloatValue = ((Float) obj5).floatValue();
                ((ise) obj4).b();
                fdcfVar.a = fFloatValue;
                return fctx.a;
            }
        };
        this.g = ireVar3;
        this.a = fdcfVar;
        this.b = 2;
        duaVar = this;
        obj = duh.d(ireVar3, j, i2, fdatVar2, duaVar);
        if (obj != fcylVar) {
            ireVar2 = ireVar3;
            obj2 = fdcfVar;
            iseVar = (ise) obj;
            if (iseVar != null) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dua duaVar = new dua(this.c, this.d, this.e, this.f, fcxyVar);
        duaVar.g = obj;
        return duaVar;
    }
}
