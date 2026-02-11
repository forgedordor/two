package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvrq extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    int f;
    final /* synthetic */ String g;
    final /* synthetic */ bvsb h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvrq(String str, bvsb bvsbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = str;
        this.h = bvsbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvrq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014f A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        final bvqq bvqqVar;
        Object obj2;
        Object obj3;
        Object objC;
        Object obj4;
        Object obj5;
        Object objC2;
        int i;
        ?? r2;
        fcyl fcylVar = fcyl.a;
        int i2 = this.f;
        if (i2 == 0) {
            fctl.b(obj);
            str = this.g;
            cmfo cmfoVarN = this.h.n();
            this.a = str;
            this.f = 1;
            obj = cmfoVarN.c(this);
            if (obj != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                obj2 = this.c;
                obj3 = this.b;
                bvqqVar = (bvqq) this.a;
                fctl.b(obj);
                evtg evtgVar = ((bvqr) obj).f;
                evtgVar.getClass();
                cmfo cmfoVarN2 = this.h.n();
                this.a = bvqqVar;
                this.b = obj3;
                this.c = obj2;
                this.d = evtgVar;
                this.f = 3;
                objC = cmfoVarN2.c(this);
                if (objC != fcylVar) {
                    Object obj6 = obj2;
                    obj4 = evtgVar;
                    obj = objC;
                    obj5 = obj6;
                    int i3 = ((bvqr) obj).m;
                    cmfo cmfoVarN3 = this.h.n();
                    this.a = bvqqVar;
                    this.b = obj3;
                    this.c = obj5;
                    this.d = obj4;
                    this.e = i3;
                    this.f = 4;
                    objC2 = cmfoVarN3.c(this);
                    if (objC2 != fcylVar) {
                    }
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    fctl.b(obj);
                    return obj;
                }
                i = this.e;
                Object obj7 = this.d;
                obj5 = this.c;
                obj3 = this.b;
                bvqqVar = (bvqq) this.a;
                fctl.b(obj);
                r2 = obj7;
                int i4 = ((bvqr) obj).p;
                eksp ekspVar = bvsb.a;
                for (bvqj bvqjVar : r2) {
                    if (fdbq.f(bvqjVar.c, obj5)) {
                        ((bvio) ((bvsb) obj3).j.b()).y(ewyc.b(i4), bvqjVar.b, Integer.valueOf(i));
                    }
                }
                bvsb bvsbVar = this.h;
                final String str2 = this.g;
                cmfo cmfoVarN4 = bvsbVar.n();
                fdap fdapVar = new fdap() { // from class: bvrp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj8) {
                        bvqr bvqrVar = (bvqr) obj8;
                        bvqrVar.getClass();
                        bvqp bvqpVar = (bvqp) bvqrVar.toBuilder();
                        bvqpVar.getClass();
                        bvqs.f(bvqqVar, bvqpVar);
                        bvqpVar.copyOnWrite();
                        ((bvqr) bvqpVar.instance).g = str2;
                        return bvqs.b(bvqpVar);
                    }
                };
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.f = 5;
                Object objD = cmfoVarN4.d(fdapVar, this);
                return objD == fcylVar ? fcylVar : objD;
            }
            obj4 = this.d;
            obj5 = this.c;
            obj3 = this.b;
            bvqqVar = (bvqq) this.a;
            fctl.b(obj);
            int i32 = ((bvqr) obj).m;
            cmfo cmfoVarN32 = this.h.n();
            this.a = bvqqVar;
            this.b = obj3;
            this.c = obj5;
            this.d = obj4;
            this.e = i32;
            this.f = 4;
            objC2 = cmfoVarN32.c(this);
            if (objC2 != fcylVar) {
                Object obj8 = obj4;
                i = i32;
                obj = objC2;
                r2 = obj8;
                int i42 = ((bvqr) obj).p;
                eksp ekspVar2 = bvsb.a;
                while (r2.hasNext()) {
                }
                bvsb bvsbVar2 = this.h;
                final String str22 = this.g;
                cmfo cmfoVarN42 = bvsbVar2.n();
                fdap fdapVar2 = new fdap() { // from class: bvrp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj82) {
                        bvqr bvqrVar = (bvqr) obj82;
                        bvqrVar.getClass();
                        bvqp bvqpVar = (bvqp) bvqrVar.toBuilder();
                        bvqpVar.getClass();
                        bvqs.f(bvqqVar, bvqpVar);
                        bvqpVar.copyOnWrite();
                        ((bvqr) bvqpVar.instance).g = str22;
                        return bvqs.b(bvqpVar);
                    }
                };
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.f = 5;
                Object objD2 = cmfoVarN42.d(fdapVar2, this);
                if (objD2 == fcylVar) {
                }
            }
        }
        str = (String) this.a;
        fctl.b(obj);
        bvqj bvqjVar2 = ((bvqr) obj).e;
        if (bvqjVar2 == null) {
            bvqjVar2 = bvqj.a;
        }
        if (!fdbq.f(str, bvqjVar2.c)) {
            bvsb bvsbVar3 = this.h;
            bvqqVar = bvqq.ERROR_WRONG_VERIFICATION_CODE_SELECTED;
            ((cecr) bvsbVar3.g.b()).b(cecq.b);
            ((ains) bvsbVar3.e.b()).c("Bugle.Gaia.Verification.Prompt.Wrong.Emoji.Selected");
            obj2 = this.g;
            cmfo cmfoVarN5 = bvsbVar3.n();
            this.a = bvqqVar;
            this.b = bvsbVar3;
            this.c = obj2;
            this.f = 2;
            Object objC3 = cmfoVarN5.c(this);
            if (objC3 != fcylVar) {
                obj3 = bvsbVar3;
                obj = objC3;
                evtg evtgVar2 = ((bvqr) obj).f;
                evtgVar2.getClass();
                cmfo cmfoVarN22 = this.h.n();
                this.a = bvqqVar;
                this.b = obj3;
                this.c = obj2;
                this.d = evtgVar2;
                this.f = 3;
                objC = cmfoVarN22.c(this);
                if (objC != fcylVar) {
                }
            }
        }
        bvsb bvsbVar4 = this.h;
        bvqqVar = bvqq.VERIFIED;
        ((cecr) bvsbVar4.g.b()).b(cecq.h);
        bvsb bvsbVar22 = this.h;
        final String str222 = this.g;
        cmfo cmfoVarN422 = bvsbVar22.n();
        fdap fdapVar22 = new fdap() { // from class: bvrp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj82) {
                bvqr bvqrVar = (bvqr) obj82;
                bvqrVar.getClass();
                bvqp bvqpVar = (bvqp) bvqrVar.toBuilder();
                bvqpVar.getClass();
                bvqs.f(bvqqVar, bvqpVar);
                bvqpVar.copyOnWrite();
                ((bvqr) bvqpVar.instance).g = str222;
                return bvqs.b(bvqpVar);
            }
        };
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.f = 5;
        Object objD22 = cmfoVarN422.d(fdapVar22, this);
        if (objD22 == fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvrq(this.g, this.h, fcxyVar);
    }
}
