package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dnz extends fcyz implements fdat {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ dob d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnz(dob dobVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dobVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnz) c((Float) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c0, code lost:
    
        if (r15.h.e(r0, r14) != r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af A[Catch: all -> 0x00c3, PHI: r12 r15
      0x00af: PHI (r12v9 dnz) = (r12v5 dnz), (r12v12 dnz) binds: [B:27:0x00ac, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r15v9 java.lang.Object) = (r15v4 java.lang.Object), (r15v0 java.lang.Object) binds: [B:27:0x00ac, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x00c3, blocks: (B:29:0x00af, B:26:0x00a8), top: B:45:0x00a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Float f;
        ddz ddzVar;
        dnz dnzVar;
        dob dobVar;
        Float f2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            Float f3 = (Float) this.c;
            if (f3 != null) {
                dob dobVar2 = this.d;
                int i2 = dobVar2.a;
                float fFloatValue = f3.floatValue();
                int i3 = dobVar2.c;
                int i4 = dobVar2.b;
                dia diaVar = new dia((int) Math.ceil(fFloatValue / (Math.abs(jbg.g(dobVar2).en(dobVar2.d)) / 1000.0f)), i4, dev.d);
                long jB = dgm.b((-i4) + i3);
                ddz ddzVarD = i2 == Integer.MAX_VALUE ? dea.d(diaVar, 0, jB, 2) : new dgf(i2, diaVar, jB);
                ddp ddpVar = dobVar2.h;
                Float f4 = new Float(0.0f);
                this.c = f3;
                this.a = ddzVarD;
                this.b = 1;
                if (ddpVar.e(f4, this) != fcylVar) {
                    f = f3;
                    ddzVar = ddzVarD;
                    ddp ddpVar2 = this.d.h;
                    this.c = null;
                    this.a = null;
                    this.b = 2;
                    dnzVar = this;
                    obj = ddp.k(ddpVar2, f, ddzVar, null, dnzVar, 12);
                    if (obj == fcylVar) {
                    }
                }
            }
            return fctx.a;
        }
        if (i == 1) {
            Object obj2 = this.a;
            Float f5 = (Float) this.c;
            fctl.b(obj);
            ddzVar = obj2;
            f = f5;
            try {
                ddp ddpVar22 = this.d.h;
                this.c = null;
                this.a = null;
                this.b = 2;
                dnzVar = this;
                try {
                    obj = ddp.k(ddpVar22, f, ddzVar, null, dnzVar, 12);
                    if (obj == fcylVar) {
                        dob dobVar3 = dnzVar.d;
                        Float f6 = new Float(0.0f);
                        dnzVar.b = 3;
                    }
                } catch (Throwable th) {
                    th = th;
                    dobVar = dnzVar.d;
                    f2 = new Float(0.0f);
                    dnzVar.c = th;
                    dnzVar.a = null;
                    dnzVar.b = 4;
                    if (dobVar.h.e(f2, this) == fcylVar) {
                        return fcylVar;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                dnzVar = this;
                dobVar = dnzVar.d;
                f2 = new Float(0.0f);
                dnzVar.c = th;
                dnzVar.a = null;
                dnzVar.b = 4;
                if (dobVar.h.e(f2, this) == fcylVar) {
                }
            }
        } else {
            if (i != 2) {
                if (i == 3) {
                    fctl.b(obj);
                    return fctx.a;
                }
                Throwable th3 = (Throwable) this.c;
                fctl.b(obj);
                throw th3;
            }
            try {
                fctl.b(obj);
                dnzVar = this;
                dob dobVar32 = dnzVar.d;
                Float f62 = new Float(0.0f);
                dnzVar.b = 3;
            } catch (Throwable th4) {
                th = th4;
                dnzVar = this;
                dobVar = dnzVar.d;
                f2 = new Float(0.0f);
                dnzVar.c = th;
                dnzVar.a = null;
                dnzVar.b = 4;
                if (dobVar.h.e(f2, this) == fcylVar) {
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dnz dnzVar = new dnz(this.d, fcxyVar);
        dnzVar.c = obj;
        return dnzVar;
    }
}
