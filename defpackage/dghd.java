package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dghd extends fcyz implements fdat {
    int a;
    final /* synthetic */ dghi b;
    final /* synthetic */ cmmh c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dghd(fcxy fcxyVar, dghi dghiVar, cmmh cmmhVar) {
        super(2, fcxyVar);
        this.b = dghiVar;
        this.c = cmmhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dghd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006b, code lost:
    
        if (r12 == r0) goto L23;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            dghi dghiVar = this.b;
            String str = this.c.c;
            str.getClass();
            this.a = 1;
            obj = fdin.a(eicg.a(dghiVar.f), new dghg(null, dghiVar, str), this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        dggk dggkVar = (dggk) obj;
        if (dggkVar == null) {
            ekrg ekrgVar = dghi.a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "IdentityMappingPopulator");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/ims/provisioning/api/identitymapping/IdentityMappingProducerImpl$getAvailableIdentity$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 65, "IdentityMappingProducerImpl.kt");
            cmmh cmmhVar = this.c;
            ekrdVar.t("No phone number found for sim id: %s", cmmhVar.c);
            if (!((dhkw) this.b.d.b()).b(cmmhVar.d)) {
                ekrw ekrwVarJ = ekrgVar.j();
                ekrwVarJ.X(ekrzVar, "IdentityMappingPopulator");
                ((ekrd) ekrwVarJ.h("com/google/android/ims/provisioning/api/identitymapping/IdentityMappingProducerImpl$getAvailableIdentity$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 67, "IdentityMappingProducerImpl.kt")).q("No phone number found for non-single registration transport.");
                return null;
            }
        }
        cmmh cmmhVar2 = this.c;
        String str2 = cmmhVar2.c;
        str2.getClass();
        return new dgha(new dggp(str2), dggkVar, cmmhVar2.d);
        dgiq dgiqVar = (dgiq) obj;
        if (dgiqVar == null) {
            ekrw ekrwVarJ2 = dghi.a.j();
            ekrwVarJ2.X(eksq.a, "IdentityMappingPopulator");
            ((ekrd) ekrwVarJ2.h("com/google/android/ims/provisioning/api/identitymapping/IdentityMappingProducerImpl$getAvailableIdentity$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 60, "IdentityMappingProducerImpl.kt")).t("No RCS configuration found for sim id: %s", this.c.c);
            return null;
        }
        dghi dghiVar2 = this.b;
        this.a = 2;
        obj = fdin.a(eicg.a(dghiVar2.f), new dghf(null, dghiVar2, dgiqVar), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dghd dghdVar = new dghd(fcxyVar, this.b, this.c);
        dghdVar.d = obj;
        return dghdVar;
    }
}
