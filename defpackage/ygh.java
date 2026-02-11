package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ygh extends fcyy implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdjx c;
    final /* synthetic */ hox d;
    final /* synthetic */ ains e;
    final /* synthetic */ ddp f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ygh(fdjx fdjxVar, hox hoxVar, ains ainsVar, ddp ddpVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.c = fdjxVar;
        this.d = hoxVar;
        this.e = ainsVar;
        this.f = ddpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ygh) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object fdceVar;
        ire ireVar;
        ise iseVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ire ireVar2 = (ire) this.g;
            fdceVar = new fdce();
            this.g = ireVar2;
            this.a = fdceVar;
            this.b = 1;
            Object objG = dzm.g(ireVar2, null, this, 2);
            if (objG != fcylVar) {
                ireVar = ireVar2;
                obj = objG;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                obj2 = (fdce) this.g;
                fctl.b(obj);
                if (((Boolean) obj).booleanValue()) {
                    auvw.k(this.c, null, null, new ygg(this.f, null), 3);
                    this.d.b(new Float(0.0f));
                    ((fdce) obj2).a = false;
                }
                return fctx.a;
            }
            fdceVar = this.a;
            ireVar = (ire) this.g;
            fctl.b(obj);
            iseVar = (ise) obj;
            if (iseVar != null) {
                final hox hoxVar = this.d;
                final fdjx fdjxVar = this.c;
                final ains ainsVar = this.e;
                final ddp ddpVar = this.f;
                final fdce fdceVar2 = (fdce) fdceVar;
                fdap fdapVar = new fdap() { // from class: yge
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        ise iseVar2 = (ise) obj3;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (irt.a(iseVar2) >> 32));
                        hox hoxVar2 = hoxVar;
                        if (fIntBitsToFloat < -5.0f || ((Number) hoxVar2.a()).floatValue() < 0.0f) {
                            ddp ddpVar2 = ddpVar;
                            fdjx fdjxVar2 = fdjxVar;
                            hoxVar2.b(Float.valueOf(((Number) hoxVar2.a()).floatValue() + fIntBitsToFloat));
                            hoxVar2.b(Float.valueOf(fddu.e(((Number) hoxVar2.a()).floatValue(), -70.0f, 0.0f)));
                            auvw.k(fdjxVar2, null, null, new ygf(ddpVar2, hoxVar2, null), 3);
                            iseVar2.b();
                        }
                        fdce fdceVar3 = fdceVar2;
                        if (!fdceVar3.a) {
                            ainsVar.c("Bugle.App.SwipeToShowTimestamps.Count");
                            fdceVar3.a = true;
                        }
                        return fctx.a;
                    }
                };
                this.g = fdceVar;
                this.a = null;
                this.b = 3;
                obj = duh.j(ireVar, iseVar.a, fdapVar, this);
                if (obj != fcylVar) {
                    obj2 = fdceVar;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return fcylVar;
            }
            return fctx.a;
        }
        fdceVar = this.a;
        ireVar = (ire) this.g;
        fctl.b(obj);
        long j = ((ise) obj).a;
        final hox hoxVar2 = this.d;
        fdat fdatVar = new fdat() { // from class: ygd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj3, Object obj4) {
                ise iseVar2 = (ise) obj3;
                if (((Float) obj4).floatValue() < -5.0f || ((Number) hoxVar2.a()).floatValue() < 0.0f) {
                    iseVar2.b();
                }
                return fctx.a;
            }
        };
        this.g = ireVar;
        this.a = fdceVar;
        this.b = 2;
        obj = duh.e(ireVar, j, fdatVar, this);
        if (obj != fcylVar) {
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
        ygh yghVar = new ygh(this.c, this.d, this.e, this.f, fcxyVar);
        yghVar.g = obj;
        return yghVar;
    }
}
