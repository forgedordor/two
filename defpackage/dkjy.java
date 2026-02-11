package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkjy extends fcyy implements fdat {
    int a;
    final /* synthetic */ hox b;
    final /* synthetic */ fdap c;
    final /* synthetic */ fdce d;
    final /* synthetic */ fdae e;
    final /* synthetic */ kji f;
    final /* synthetic */ iqa g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dkjy(hox hoxVar, fdap fdapVar, fdce fdceVar, fdae fdaeVar, kji kjiVar, iqa iqaVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = hoxVar;
        this.c = fdapVar;
        this.d = fdceVar;
        this.e = fdaeVar;
        this.f = kjiVar;
        this.g = iqaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dkjy) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0066, code lost:
    
        if (r11 == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        ise iseVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ire ireVar2 = (ire) this.h;
            this.h = ireVar2;
            this.a = 1;
            Object objG = dzm.g(ireVar2, null, this, 2);
            if (objG != fcylVar) {
                ireVar = ireVar2;
                obj = objG;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                ireVar = (ire) this.h;
                fctl.b(obj);
                iseVar = (ise) obj;
                if (iseVar != null) {
                    final kji kjiVar = this.f;
                    final hox hoxVar = this.b;
                    final fdce fdceVar = this.d;
                    final iqa iqaVar = this.g;
                    final fdap fdapVar = this.c;
                    fdap fdapVar2 = new fdap() { // from class: dkjx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            long jA = irt.a((ise) obj2) >> 32;
                            kji kjiVar2 = kjiVar;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) jA);
                            if (kjiVar2 == kji.b) {
                                fIntBitsToFloat = -fIntBitsToFloat;
                            }
                            hox hoxVar2 = hoxVar;
                            float fFloatValue = ((Number) hoxVar2.a()).floatValue() + fIntBitsToFloat;
                            if (fFloatValue > 5.0f) {
                                fdce fdceVar2 = fdceVar;
                                if (Math.abs(fFloatValue) > 250.0f) {
                                    fFloatValue = ((Number) hoxVar2.a()).floatValue() + (fIntBitsToFloat / 3.0f);
                                    if (!fdceVar2.a) {
                                        iqaVar.a(0);
                                    }
                                    fdceVar2.a = true;
                                } else {
                                    fdceVar2.a = false;
                                }
                                fdap fdapVar3 = fdapVar;
                                Float fValueOf = Float.valueOf(fFloatValue);
                                hoxVar2.b(fValueOf);
                                fdapVar3.invoke(fValueOf);
                            }
                            return fctx.a;
                        }
                    };
                    this.h = null;
                    this.a = 3;
                    obj = duh.k(ireVar, iseVar.a, fdapVar2, this);
                }
                return fctx.a;
            }
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                this.b.b(new Float(0.0f));
                this.c.invoke(new Float(0.0f));
                fdce fdceVar2 = this.d;
                if (fdceVar2.a) {
                    this.e.invoke();
                    fdceVar2.a = false;
                }
            } else {
                this.b.b(new Float(0.0f));
                this.c.invoke(new Float(0.0f));
                fdce fdceVar3 = this.d;
                if (fdceVar3.a) {
                    this.e.invoke();
                    fdceVar3.a = false;
                }
            }
            return fctx.a;
        }
        ireVar = (ire) this.h;
        fctl.b(obj);
        long j = ((ise) obj).a;
        fdat fdatVar = new fdat() { // from class: dkjw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj2, Object obj3) {
                ise iseVar2 = (ise) obj2;
                if (((Float) obj3).floatValue() > 5.0f) {
                    iseVar2.b();
                }
                return fctx.a;
            }
        };
        this.h = ireVar;
        this.a = 2;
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
        dkjy dkjyVar = new dkjy(this.b, this.c, this.d, this.e, this.f, this.g, fcxyVar);
        dkjyVar.h = obj;
        return dkjyVar;
    }
}
