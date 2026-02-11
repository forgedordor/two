package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cndz extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ ezol f;
    final /* synthetic */ ezol g;
    final /* synthetic */ eqee h;
    final /* synthetic */ cnef i;
    final /* synthetic */ Instant j;
    final /* synthetic */ eqfu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cndz(ezol ezolVar, ezol ezolVar2, eqee eqeeVar, cnef cnefVar, Instant instant, eqfu eqfuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = ezolVar;
        this.g = ezolVar2;
        this.h = eqeeVar;
        this.i = cnefVar;
        this.j = instant;
        this.k = eqfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cndz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016b, code lost:
    
        if (r2.i(r14, "handleGroupPropertiesUpdate", r13) == r0) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9 A[PHI: r12 r14
      0x00b9: PHI (r12v3 cndz) = (r12v2 cndz), (r12v4 cndz) binds: [B:34:0x00b7, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r14v17 java.lang.Object) = (r14v15 java.lang.Object), (r14v0 java.lang.Object) binds: [B:34:0x00b7, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        cndz cndzVar;
        eqdw eqdwVar;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        if (i == 0) {
            fctl.b(obj);
            ezol ezolVar = this.f;
            int i2 = ezolVar.b;
            felm felmVarB = felm.b(i2);
            if (felmVarB == null) {
                felmVarB = felm.UNRECOGNIZED;
            }
            felm felmVar = felm.GROUP_ID;
            if (felmVarB != felmVar) {
                felm felmVarB2 = felm.b(i2);
                if (felmVarB2 == null) {
                    felmVarB2 = felm.UNRECOGNIZED;
                }
                throw new IllegalStateException("Group ID expected to be of type GROUP_ID, but instead was type " + felmVarB2.a() + ".");
            }
            ezol ezolVar2 = this.g;
            if (ezolVar2 != null) {
                felm felmVarB3 = felm.b(ezolVar2.b);
                if (felmVarB3 == null) {
                    felmVarB3 = felm.UNRECOGNIZED;
                }
                if (felmVarB3 == felmVar) {
                    throw new IllegalStateException("Updater ID should not be of type GROUP_ID.");
                }
            }
            if (this.h.a()) {
                throw new IllegalStateException("Received an empty GroupPropertiesUpdate from tachygram.");
            }
            cnef cnefVar = this.i;
            obj2 = ezolVar.c;
            obj2.getClass();
            obj3 = this.j;
            eqfu eqfuVar = this.k;
            this.a = cnefVar;
            this.b = obj2;
            this.c = ezolVar2;
            this.d = obj3;
            this.e = 1;
            obj = cnefVar.k(eqfuVar);
            obj5 = ezolVar2;
            obj4 = cnefVar;
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            cndzVar = this;
            if (i == 2) {
                eqee eqeeVar = cndzVar.h;
                cnef cnefVar2 = cndzVar.i;
                aude audeVarA = audd.a((audb) ((audc) obj).toBuilder());
                String str = (String) fdct.b(eqeeVar.a);
                if (str != null) {
                    audb audbVar = audeVarA.a;
                    audbVar.copyOnWrite();
                    audc audcVar = (audc) audbVar.instance;
                    audcVar.d |= 16;
                    audcVar.l = str;
                    boolean z = str.length() == 0;
                    audbVar.copyOnWrite();
                    audc audcVar2 = (audc) audbVar.instance;
                    audcVar2.d |= 8;
                    audcVar2.k = z;
                }
                eqdp eqdpVar = (eqdp) fdct.b(eqeeVar.b);
                if (eqdpVar != null) {
                    audb audbVar2 = audeVarA.a;
                    audbVar2.copyOnWrite();
                    audc audcVar3 = (audc) audbVar2.instance;
                    audcVar3.d |= 64;
                    audcVar3.n = eqdpVar.b;
                    boolean zA = eqdpVar.a();
                    audbVar2.copyOnWrite();
                    audc audcVar4 = (audc) audbVar2.instance;
                    audcVar4.d |= 32;
                    audcVar4.m = zA;
                }
                if (cnefVar2.g.a() && (eqdwVar = (eqdw) fdct.b(eqeeVar.c)) != null) {
                    if (eqdwVar instanceof eqdv) {
                        String string = ((eqdv) eqdwVar).a.toString();
                        string.getClass();
                        audeVarA.f(string);
                    } else {
                        if (!(eqdwVar instanceof eqdu)) {
                            throw new fctg();
                        }
                        audeVarA.h();
                    }
                }
                audc audcVarA = audeVarA.a();
                cndzVar.e = 3;
            }
            return fctx.a;
        }
        obj3 = this.d;
        Object obj6 = this.c;
        obj2 = this.b;
        Object obj7 = this.a;
        fctl.b(obj);
        obj5 = obj6;
        obj4 = obj7;
        audg audgVar = (audg) obj;
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = 2;
        ekrg ekrgVar = cnef.a;
        cndzVar = this;
        obj = ((cnef) obj4).a((String) obj2, (ezol) obj5, (Instant) obj3, audgVar, cndzVar);
        if (obj != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cndz(this.f, this.g, this.h, this.i, this.j, this.k, fcxyVar);
    }
}
