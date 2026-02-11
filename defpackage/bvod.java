package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvod extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ bvmw d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvod(bvmw bvmwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = bvmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvod) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0039 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x003c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:69:0x0014 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e5, code lost:
    
        if (r4.r((java.lang.String) r0, r17) == r2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0172, code lost:
    
        if (r3.g(r0, r4, r17) == r2) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014d  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objA;
        Object obj3;
        bvlg bvlgVar;
        Object objB;
        Object objA2;
        Object obj4;
        String str;
        Object obj5;
        Object obj6;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        ?? r3 = 3;
        r3 = 3;
        try {
        } catch (bvpp e) {
            e = e;
        } catch (Throwable th) {
            th = th;
        }
        if (i == 0) {
            fctl.b(obj);
            bvmw bvmwVar = this.d;
            bvpj bvpjVar = bvpk.a;
            bvoa bvoaVar = new bvoa(bvmwVar, null);
            this.c = 1;
            objB = bvpjVar.b(bvmwVar.a, 2, bvoaVar, this);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            objB = obj;
        } else {
            if (i == 2) {
                obj4 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                objA2 = obj;
                str = (String) objA2;
                if (str != null || str.length() == 0 || fdbq.f(obj4, str)) {
                    ekrw ekrwVarH = this.d.l.h();
                    ekrwVarH.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$switchGaiaPairing$1", "invokeSuspend", 369, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No need to opt out Gaia device pairing for the prior account");
                    if (fdbq.f(((egbe) obj2).b().k, "google")) {
                    }
                    return fctx.a;
                }
                try {
                    bvpo bvpoVar = bvpp.a;
                    bvnz bvnzVar = new bvnz(this.d, null);
                    this.a = obj2;
                    this.b = str;
                    this.c = 3;
                    if (bvpoVar.b(5, bvnzVar, this) != fcylVar) {
                        obj5 = obj2;
                        obj6 = str;
                        bvmw bvmwVar2 = this.d;
                        ekrw ekrwVarH2 = bvmwVar2.l.h();
                        ekrwVarH2.X(eksq.a, "BugleGDitto");
                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$switchGaiaPairing$1", "invokeSuspend", 348, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Start opting out Gaia device pairing for the prior account");
                        this.a = obj5;
                        this.b = null;
                        this.c = 4;
                        r3 = obj5;
                    }
                } catch (bvpp e2) {
                    e = e2;
                    r3 = obj2;
                    bvmw.x(this.d, e);
                    obj3 = r3;
                    obj2 = obj3;
                    if (fdbq.f(((egbe) obj2).b().k, "google")) {
                    }
                    return fctx.a;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = obj2;
                    bvmw.x(this.d, th);
                    obj3 = r3;
                    obj2 = obj3;
                    if (fdbq.f(((egbe) obj2).b().k, "google")) {
                    }
                    return fctx.a;
                }
                return fcylVar;
            }
            if (i != 3) {
                if (i != 4) {
                    fctl.b(obj);
                    if (i == 5) {
                        objA = obj;
                        bvlgVar = (bvlg) objA;
                        if (bvlgVar.a) {
                            bvmw bvmwVar3 = this.d;
                            ekrw ekrwVarH3 = bvmwVar3.l.h();
                            ekrwVarH3.X(eksq.a, "BugleGDitto");
                            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$switchGaiaPairing$1", "invokeSuspend", 381, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Start opting in Gaia device pairing for the current account");
                            boolean z = bvlgVar.b;
                            bvpe bvpeVar = bvpe.b;
                            this.c = 6;
                        }
                    }
                    return fctx.a;
                }
                Object obj7 = this.a;
                fctl.b(obj);
                r3 = obj7;
                ((ains) this.d.k.b()).c("Bugle.Gaia.Pairing.Disabled.When.Switching.Account.Success.Count");
                obj3 = r3;
                obj2 = obj3;
                if (fdbq.f(((egbe) obj2).b().k, "google")) {
                    bvmw bvmwVar4 = this.d;
                    bvpj bvpjVar2 = bvpk.a;
                    bvob bvobVar = new bvob(bvmwVar4, null);
                    this.a = null;
                    this.b = null;
                    this.c = 5;
                    objA = bvpjVar2.a(5, bvobVar, this);
                    if (objA != fcylVar) {
                        bvlgVar = (bvlg) objA;
                        if (bvlgVar.a) {
                        }
                    }
                    return fcylVar;
                }
                return fctx.a;
            }
            obj6 = this.b;
            Object obj8 = this.a;
            fctl.b(obj);
            obj5 = obj8;
            bvmw bvmwVar22 = this.d;
            ekrw ekrwVarH22 = bvmwVar22.l.h();
            ekrwVarH22.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$switchGaiaPairing$1", "invokeSuspend", 348, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Start opting out Gaia device pairing for the prior account");
            this.a = obj5;
            this.b = null;
            this.c = 4;
            r3 = obj5;
        }
        egbe egbeVar = (egbe) objB;
        String str2 = fdbq.f(egbeVar.b().k, "pseudonymous") ? null : egbeVar.b().g;
        bvmw bvmwVar5 = this.d;
        bvpj bvpjVar3 = bvpk.a;
        bvoc bvocVar = new bvoc(bvmwVar5, null);
        this.a = egbeVar;
        this.b = str2;
        this.c = 2;
        objA2 = bvpjVar3.a(4, bvocVar, this);
        if (objA2 != fcylVar) {
            String str3 = str2;
            obj2 = egbeVar;
            obj4 = str3;
            str = (String) objA2;
            if (str != null) {
            }
            ekrw ekrwVarH4 = this.d.l.h();
            ekrwVarH4.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$switchGaiaPairing$1", "invokeSuspend", 369, "GaiaDevicePairingManagerDelegateImpl.kt")).q("No need to opt out Gaia device pairing for the prior account");
            if (fdbq.f(((egbe) obj2).b().k, "google")) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvod(this.d, fcxyVar);
    }
}
