package defpackage;

import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ccvo extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ ccvp e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccvo(ccvp ccvpVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = ccvpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccvo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e2, code lost:
    
        if (r0.e(r23) == r2) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0138, code lost:
    
        if (r0.g(7) != r2) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x027a, code lost:
    
        if (r0.g(13) != r2) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9 A[Catch: Exception -> 0x01d2, TryCatch #6 {Exception -> 0x01d2, blocks: (B:7:0x0029, B:45:0x00e0, B:47:0x00e6, B:49:0x0104, B:52:0x010b, B:55:0x0121, B:57:0x0129, B:63:0x015b, B:66:0x0172, B:69:0x0179, B:72:0x01a0, B:83:0x01db, B:86:0x0212, B:89:0x0246, B:10:0x0038, B:13:0x0047, B:29:0x0083, B:32:0x0091, B:33:0x009a, B:40:0x00d5, B:42:0x00d9, B:44:0x00dc, B:37:0x00ad), top: B:106:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dc A[Catch: Exception -> 0x01d2, TryCatch #6 {Exception -> 0x01d2, blocks: (B:7:0x0029, B:45:0x00e0, B:47:0x00e6, B:49:0x0104, B:52:0x010b, B:55:0x0121, B:57:0x0129, B:63:0x015b, B:66:0x0172, B:69:0x0179, B:72:0x01a0, B:83:0x01db, B:86:0x0212, B:89:0x0246, B:10:0x0038, B:13:0x0047, B:29:0x0083, B:32:0x0091, B:33:0x009a, B:40:0x00d5, B:42:0x00d9, B:44:0x00dc, B:37:0x00ad), top: B:106:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e6 A[Catch: Exception -> 0x01d2, TryCatch #6 {Exception -> 0x01d2, blocks: (B:7:0x0029, B:45:0x00e0, B:47:0x00e6, B:49:0x0104, B:52:0x010b, B:55:0x0121, B:57:0x0129, B:63:0x015b, B:66:0x0172, B:69:0x0179, B:72:0x01a0, B:83:0x01db, B:86:0x0212, B:89:0x0246, B:10:0x0038, B:13:0x0047, B:29:0x0083, B:32:0x0091, B:33:0x009a, B:40:0x00d5, B:42:0x00d9, B:44:0x00dc, B:37:0x00ad), top: B:106:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b A[Catch: Exception -> 0x01d2, TryCatch #6 {Exception -> 0x01d2, blocks: (B:7:0x0029, B:45:0x00e0, B:47:0x00e6, B:49:0x0104, B:52:0x010b, B:55:0x0121, B:57:0x0129, B:63:0x015b, B:66:0x0172, B:69:0x0179, B:72:0x01a0, B:83:0x01db, B:86:0x0212, B:89:0x0246, B:10:0x0038, B:13:0x0047, B:29:0x0083, B:32:0x0091, B:33:0x009a, B:40:0x00d5, B:42:0x00d9, B:44:0x00dc, B:37:0x00ad), top: B:106:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0129 A[Catch: Exception -> 0x01d2, TRY_LEAVE, TryCatch #6 {Exception -> 0x01d2, blocks: (B:7:0x0029, B:45:0x00e0, B:47:0x00e6, B:49:0x0104, B:52:0x010b, B:55:0x0121, B:57:0x0129, B:63:0x015b, B:66:0x0172, B:69:0x0179, B:72:0x01a0, B:83:0x01db, B:86:0x0212, B:89:0x0246, B:10:0x0038, B:13:0x0047, B:29:0x0083, B:32:0x0091, B:33:0x009a, B:40:0x00d5, B:42:0x00d9, B:44:0x00dc, B:37:0x00ad), top: B:106:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0179 A[Catch: Exception -> 0x01d2, TryCatch #6 {Exception -> 0x01d2, blocks: (B:7:0x0029, B:45:0x00e0, B:47:0x00e6, B:49:0x0104, B:52:0x010b, B:55:0x0121, B:57:0x0129, B:63:0x015b, B:66:0x0172, B:69:0x0179, B:72:0x01a0, B:83:0x01db, B:86:0x0212, B:89:0x0246, B:10:0x0038, B:13:0x0047, B:29:0x0083, B:32:0x0091, B:33:0x009a, B:40:0x00d5, B:42:0x00d9, B:44:0x00dc, B:37:0x00ad), top: B:106:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ca  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0108 -> B:45:0x00e0). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ccvp ccvpVar;
        Object objF;
        Iterable iterable;
        awxn awxnVar;
        Iterator it;
        Object objF2;
        awyv awyvVar;
        Iterator it2;
        Object objB;
        Object objB2;
        ccpl ccplVar;
        awyv awyvVar2;
        Iterator it3;
        Object objC;
        cbum cbumVar;
        ccpl ccplVar2;
        ?? r14;
        ccvp ccvpVar2;
        ccvp ccvpVar3;
        ccvp ccvpVar4;
        ccvl ccvlVar;
        cbum cbumVar2;
        awyv awyvVar3;
        Iterator it4;
        Iterator it5;
        fcyl fcylVar = fcyl.a;
        try {
        } catch (Exception e) {
            ekrw ekrwVarI = ccvp.a.i();
            ekrwVarI.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar = (ekrd) ekrwVarI;
            ekrdVar.Z(eksk.FULL);
            ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 156, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Exception during Zinnia maintenance.");
            if (e instanceof CancellationException) {
                ccvp ccvpVar5 = this.e;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = 12;
                if (ccvpVar5.g(11) != fcylVar) {
                }
            } else {
                ccvp ccvpVar6 = this.e;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = 13;
                if (ccvpVar6.g(8) != fcylVar) {
                }
            }
        }
        switch (this.d) {
            case 0:
                fctl.b(obj);
                ccvp ccvpVar7 = this.e;
                if (ccvpVar7.f.a()) {
                    ekrw ekrwVarH = ccvp.a.h();
                    ekrwVarH.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 77, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Synclet starting...");
                    ccvm ccvmVar = new ccvm(ccvpVar7, null);
                    this.d = 1;
                    objF = ccvpVar7.f(14, ccvmVar, this);
                    if (objF == fcylVar) {
                        return fcylVar;
                    }
                    iterable = (Iterable) objF;
                    if (iterable != null) {
                        return fctx.a;
                    }
                    it4 = iterable.iterator();
                    if (!it4.hasNext()) {
                        awxnVar = (awxn) it4.next();
                        ccvp ccvpVar8 = this.e;
                        ccvn ccvnVar = new ccvn(ccvpVar8, awxnVar, null);
                        this.a = it4;
                        this.b = awxnVar;
                        this.c = null;
                        this.d = 2;
                        objF2 = ccvpVar8.f(15, ccvnVar, this);
                        it = it4;
                        if (objF2 != fcylVar) {
                            awyvVar3 = (awyv) objF2;
                            Iterator it6 = it;
                            if (awyvVar3 != null) {
                                ccvp ccvpVar9 = this.e;
                                this.a = it;
                                this.b = awxnVar;
                                this.c = awyvVar3;
                                this.d = 3;
                                objB = ccvpVar9.b(awyvVar3, this);
                                if (objB != fcylVar) {
                                    it2 = it;
                                    awyvVar = awyvVar3;
                                    if (((Boolean) objB).booleanValue()) {
                                        ccvp ccvpVar10 = this.e;
                                        this.a = it2;
                                        this.b = null;
                                        this.c = null;
                                        this.d = 4;
                                        break;
                                    } else {
                                        try {
                                        } catch (ccot e2) {
                                            e = e2;
                                            ekrw ekrwVarI2 = ccvp.a.i();
                                            ekrwVarI2.X(eksq.a, "BugleE2eeMls");
                                            ekrd ekrdVar2 = (ekrd) ekrwVarI2;
                                            ekrdVar2.Z(eksk.FULL);
                                            ((ekrd) ekrdVar2.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 108, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Empty MLS identity.");
                                            ccvp ccvpVar11 = this.e;
                                            this.a = it2;
                                            this.b = null;
                                            this.c = null;
                                            this.d = 6;
                                            break;
                                        } catch (CancellationException e3) {
                                            e = e3;
                                            ekrw ekrwVarH2 = ccvp.a.h();
                                            ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                                            ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                                            ekrdVar3.Z(eksk.FULL);
                                            ((ekrd) ekrdVar3.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 116, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Job cancelled for MLS identity creation.");
                                            ccvpVar3 = this.e;
                                            this.a = it2;
                                            this.b = null;
                                            this.c = null;
                                            this.d = 7;
                                            if (ccvpVar3.g(11) != fcylVar) {
                                                it6 = it2;
                                                it4 = it6;
                                                if (!it4.hasNext()) {
                                                }
                                            }
                                            return fcylVar;
                                        } catch (Exception e4) {
                                            e = e4;
                                            ekrw ekrwVarI3 = ccvp.a.i();
                                            ekrwVarI3.X(eksq.a, "BugleE2eeMls");
                                            ekrd ekrdVar4 = (ekrd) ekrwVarI3;
                                            ekrdVar4.Z(eksk.FULL);
                                            ((ekrd) ekrdVar4.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 124, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Exception during MLS identity creation.");
                                            ccvpVar2 = this.e;
                                            this.a = it2;
                                            this.b = null;
                                            this.c = null;
                                            this.d = 8;
                                            if (ccvpVar2.g(16) != fcylVar) {
                                                it6 = it2;
                                                it4 = it6;
                                                if (!it4.hasNext()) {
                                                }
                                            }
                                            return fcylVar;
                                        }
                                        ccpm ccpmVar = (ccpm) this.e.c.b();
                                        axcm axcmVarB = awxnVar.b();
                                        this.a = it2;
                                        this.b = awyvVar;
                                        this.c = null;
                                        this.d = 5;
                                        objB2 = ccpmVar.b(axcmVarB, this);
                                        if (objB2 != fcylVar) {
                                            ccpl ccplVar3 = (ccpl) objB2;
                                            ccvp ccvpVar12 = this.e;
                                            this.a = it2;
                                            this.b = awyvVar;
                                            this.c = ccplVar3;
                                            this.d = 9;
                                            objC = ccvpVar12.c(ccplVar3, this);
                                            if (objC != fcylVar) {
                                                awyvVar2 = awyvVar;
                                                it3 = it2;
                                                ccplVar = ccplVar3;
                                                cbumVar2 = (cbum) objC;
                                                if (cbumVar2 != null) {
                                                    it6 = it3;
                                                } else {
                                                    ccvp ccvpVar13 = this.e;
                                                    ccvk ccvkVar = new ccvk(ccvpVar13, cbumVar2, awyvVar2, ccplVar, null);
                                                    ccplVar2 = ccplVar;
                                                    this.a = it3;
                                                    this.b = ccplVar2;
                                                    this.c = cbumVar2;
                                                    this.d = 10;
                                                    if (ccvpVar13.f(17, ccvkVar, this) != fcylVar) {
                                                        r14 = it3;
                                                        cbumVar = cbumVar2;
                                                        ekrw ekrwVarH3 = ccvp.a.h();
                                                        ekrwVarH3.X(eksq.a, "BugleE2eeMls");
                                                        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 139, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Running maintenance.");
                                                        ccvpVar4 = this.e;
                                                        ccvlVar = new ccvl(cbumVar, null);
                                                        this.a = r14;
                                                        this.b = ccplVar2;
                                                        this.c = null;
                                                        this.d = 11;
                                                        if (ccvpVar4.f(18, ccvlVar, this) != fcylVar) {
                                                            it6 = r14;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            it4 = it6;
                            if (!it4.hasNext()) {
                                ccvpVar = this.e;
                                if (ccvpVar.e.a()) {
                                    this.a = null;
                                    this.b = null;
                                    this.c = null;
                                    this.d = 14;
                                    break;
                                }
                            }
                        }
                    }
                    return fcylVar;
                }
                return fctx.a;
            case 1:
                fctl.b(obj);
                objF = obj;
                iterable = (Iterable) objF;
                if (iterable != null) {
                }
                break;
            case 2:
                awxn awxnVar2 = (awxn) this.b;
                ?? r13 = this.a;
                fctl.b(obj);
                awxnVar = awxnVar2;
                it = r13;
                objF2 = obj;
                awyvVar3 = (awyv) objF2;
                Iterator it62 = it;
                if (awyvVar3 != null) {
                }
                it4 = it62;
                if (!it4.hasNext()) {
                }
                return fcylVar;
            case 3:
                awyvVar = (awyv) this.c;
                awxnVar = (awxn) this.b;
                ?? r142 = this.a;
                fctl.b(obj);
                it2 = r142;
                objB = obj;
                if (((Boolean) objB).booleanValue()) {
                }
                return fcylVar;
            case 4:
                it5 = this.a;
                fctl.b(obj);
                it4 = it5;
                if (!it4.hasNext()) {
                }
                return fcylVar;
            case 5:
                awyvVar = (awyv) this.b;
                ?? r132 = this.a;
                try {
                    fctl.b(obj);
                    it2 = r132;
                    objB2 = obj;
                } catch (ccot e5) {
                    e = e5;
                    it2 = r132;
                    ekrw ekrwVarI22 = ccvp.a.i();
                    ekrwVarI22.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar22 = (ekrd) ekrwVarI22;
                    ekrdVar22.Z(eksk.FULL);
                    ((ekrd) ekrdVar22.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 108, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Empty MLS identity.");
                    ccvp ccvpVar112 = this.e;
                    this.a = it2;
                    this.b = null;
                    this.c = null;
                    this.d = 6;
                    break;
                } catch (CancellationException e6) {
                    e = e6;
                    it2 = r132;
                    ekrw ekrwVarH22 = ccvp.a.h();
                    ekrwVarH22.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar32 = (ekrd) ekrwVarH22;
                    ekrdVar32.Z(eksk.FULL);
                    ((ekrd) ekrdVar32.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 116, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Job cancelled for MLS identity creation.");
                    ccvpVar3 = this.e;
                    this.a = it2;
                    this.b = null;
                    this.c = null;
                    this.d = 7;
                    if (ccvpVar3.g(11) != fcylVar) {
                    }
                    return fcylVar;
                } catch (Exception e7) {
                    e = e7;
                    it2 = r132;
                    ekrw ekrwVarI32 = ccvp.a.i();
                    ekrwVarI32.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar42 = (ekrd) ekrwVarI32;
                    ekrdVar42.Z(eksk.FULL);
                    ((ekrd) ekrdVar42.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 124, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Exception during MLS identity creation.");
                    ccvpVar2 = this.e;
                    this.a = it2;
                    this.b = null;
                    this.c = null;
                    this.d = 8;
                    if (ccvpVar2.g(16) != fcylVar) {
                    }
                    return fcylVar;
                }
                ccpl ccplVar32 = (ccpl) objB2;
                ccvp ccvpVar122 = this.e;
                this.a = it2;
                this.b = awyvVar;
                this.c = ccplVar32;
                this.d = 9;
                objC = ccvpVar122.c(ccplVar32, this);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 6:
                it5 = this.a;
                fctl.b(obj);
                it4 = it5;
                if (!it4.hasNext()) {
                }
                return fcylVar;
            case 7:
                it5 = this.a;
                fctl.b(obj);
                it4 = it5;
                if (!it4.hasNext()) {
                }
                return fcylVar;
            case 8:
                it5 = this.a;
                fctl.b(obj);
                it4 = it5;
                if (!it4.hasNext()) {
                }
                return fcylVar;
            case 9:
                ccpl ccplVar4 = (ccpl) this.c;
                awyv awyvVar4 = (awyv) this.b;
                ?? r143 = this.a;
                fctl.b(obj);
                ccplVar = ccplVar4;
                awyvVar2 = awyvVar4;
                it3 = r143;
                objC = obj;
                cbumVar2 = (cbum) objC;
                if (cbumVar2 != null) {
                }
                break;
            case 10:
                cbumVar = (cbum) this.c;
                ccplVar2 = (ccpl) this.b;
                r14 = this.a;
                fctl.b(obj);
                ekrw ekrwVarH32 = ccvp.a.h();
                ekrwVarH32.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH32.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet$sync$1", "invokeSuspend", 139, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Running maintenance.");
                ccvpVar4 = this.e;
                ccvlVar = new ccvl(cbumVar, null);
                this.a = r14;
                this.b = ccplVar2;
                this.c = null;
                this.d = 11;
                if (ccvpVar4.f(18, ccvlVar, this) != fcylVar) {
                }
                return fcylVar;
            case 11:
                it5 = this.a;
                fctl.b(obj);
                it4 = it5;
                if (!it4.hasNext()) {
                }
                return fcylVar;
            case 12:
            case 13:
                fctl.b(obj);
                ccvpVar = this.e;
                if (ccvpVar.e.a()) {
                }
                return fctx.a;
            default:
                fctl.b(obj);
                return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccvo(this.e, fcxyVar);
    }
}
