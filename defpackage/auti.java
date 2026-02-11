package defpackage;

import com.google.android.gms.auth.folsom.SecurityDomainMember;
import com.google.android.gms.common.api.Status;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auti implements auso {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl");
    public final fcsu a;
    private final fdjx c;
    private final fcyh d;
    private final efwo e;
    private final egej f;
    private final cpmc g;
    private final cpmd h;
    private final aurx i;
    private final cpoc j;
    private final fcsu k;
    private final autx l;
    private final cpgl m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auti(fdjx fdjxVar, fcyh fcyhVar, efwo efwoVar, egej egejVar, cpgn cpgnVar, cpmc cpmcVar, cpmd cpmdVar, aurx aurxVar, cpoc cpocVar, fcsu fcsuVar, fcsu fcsuVar2, autx autxVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        efwoVar.getClass();
        egejVar.getClass();
        cpgnVar.getClass();
        cpmcVar.getClass();
        cpmdVar.getClass();
        aurxVar.getClass();
        cpocVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        autxVar.getClass();
        this.c = fdjxVar;
        this.d = fcyhVar;
        this.e = efwoVar;
        this.f = egejVar;
        this.g = cpmcVar;
        this.h = cpmdVar;
        this.i = aurxVar;
        this.j = cpocVar;
        this.k = fcsuVar;
        this.a = fcsuVar2;
        this.l = autxVar;
        this.m = cpgnVar.a(cpgm.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(Status status) {
        ekrw ekrwVarH = b.h();
        ekrwVarH.X(eksq.a, "BugleCmsFolsom");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "logSetConsentStatus", 478, "CmsFolsomKeyManagerImpl.kt")).t("SetConsentStatus: %s", status.toString());
        ((ains) this.k.b()).e("Bugle.Keychain.Cms.SetConsent.Count", status.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void r(String str) {
        ekrw ekrwVarH = b.h();
        ekrwVarH.X(eksq.a, "BugleCmsFolsom");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "logNotReadyForFolsomEncryption", 486, "CmsFolsomKeyManagerImpl.kt")).t("Not ready for Folsom encryption. Reason: %s", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(int i) {
        ekrw ekrwVarH = b.h();
        ekrwVarH.X(eksq.a, "BugleCmsFolsom");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "logKeyRetrievalStatus", 466, "CmsFolsomKeyManagerImpl.kt")).D("KeyRetrievalStatus: %s. %s", i != 1 ? i != 2 ? i != 3 ? "FAILED" : "NEED_KNOWLEDGE_FACTOR" : "EMPTY_MATERIAL" : "SUCCESS", i == 1 ? "Key retrieval succeeded." : "Key retrieval failed.");
        ((ains) this.k.b()).e("Bugle.Keychain.Cms.KeyRetrieval.Count", i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.auso
    public final eiju a() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new ausw(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.auso
    public final eiju b() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new autc(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b0, code lost:
    
        throw new defpackage.cpzb("Missing Cms ID for Backup Key.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bc, code lost:
    
        if (p(r11, r0) != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.auso
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        auss aussVar;
        ekqh it;
        if (fcxyVar instanceof auss) {
            aussVar = (auss) fcxyVar;
            int i = aussVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aussVar.c = i - Integer.MIN_VALUE;
            } else {
                aussVar = new auss(this, fcxyVar);
            }
        }
        Object obj = aussVar.a;
        Object obj2 = fcyl.a;
        int i2 = aussVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "decryptCmsBackupAndUpdateCmsBoxState", 297, "CmsFolsomKeyManagerImpl.kt")).q("Running starlight.");
            bnbw bnbwVarA = bncb.a();
            bnbwVarA.A("decryptCmsBackupAndUpdateCmsBoxState");
            bnbwVarA.e(new Function() { // from class: ausp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj3) {
                    bnca bncaVar = (bnca) obj3;
                    bncaVar.e(2);
                    return bncaVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            it = bnbwVarA.b().z().iterator();
            it.getClass();
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                ekrw ekrwVarH2 = b.h();
                ekrwVarH2.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "decryptCmsBackupAndUpdateCmsBoxState", 314, "CmsFolsomKeyManagerImpl.kt")).q("Updated Starlight objects and local state.");
                return fctx.a;
            }
            it = aussVar.d;
            fctl.b(obj);
        }
        while (true) {
            if (it.hasNext()) {
                bnar bnarVar = (bnar) it.next();
                String strP = bnarVar.p();
                if (strP == null || strP.length() == 0) {
                    break;
                }
                eqnd eqndVarC = this.j.c(bnarVar);
                eqndVarC.getClass();
                aussVar.d = (ekfx) it;
                aussVar.c = 1;
                if (n(eqndVarC, aussVar) == obj2) {
                    break;
                }
            } else {
                eqkj eqkjVar = eqkj.ENCRYPTION_STATE_NOT_ENCRYPTED;
                aussVar.d = null;
                aussVar.c = 2;
            }
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ca, code lost:
    
        if (p(r13, r0) != r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6 A[PHI: r13
      0x00a6: PHI (r13v16 java.lang.Object) = (r13v15 java.lang.Object), (r13v1 java.lang.Object) binds: [B:25:0x00a4, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.auso
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        aust austVar;
        Object obj;
        if (fcxyVar instanceof aust) {
            austVar = (aust) fcxyVar;
            int i = austVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                austVar.d = i - Integer.MIN_VALUE;
            } else {
                austVar = new aust(this, fcxyVar);
            }
        }
        Object objA = austVar.b;
        Object obj2 = fcyl.a;
        int i2 = austVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "encryptCmsBackupAndUpdateCmsBoxState", 280, "CmsFolsomKeyManagerImpl.kt")).q("Encrypting CMS backup with folsom key.");
            austVar.d = 1;
            objA = fdin.a(eicg.a(this.d), new auta(null, this), austVar);
            if (objA != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            fctl.b(objA);
        } else {
            if (i2 == 2) {
                obj = austVar.a;
                fctl.b(objA);
                eqnd eqndVarD = this.j.d((bnar) obj, ekfv.a((List) objA));
                eqndVarD.getClass();
                austVar.a = null;
                austVar.d = 3;
                objA = n(eqndVarD, austVar);
                if (objA != obj2) {
                    ekrw ekrwVarH2 = b.h();
                    ekrwVarH2.X(eksq.a, "BugleCmsFolsom");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "encryptCmsBackupAndUpdateCmsBoxState", 288, "CmsFolsomKeyManagerImpl.kt")).t("Updated CMS backup key object to become encrypted. BackupKeyLabels: %s", ((eqnd) objA).h);
                    eqkj eqkjVar = eqkj.ENCRYPTION_STATE_ENCRYPTED;
                    austVar.d = 4;
                }
                return obj2;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            fctl.b(objA);
            ekrw ekrwVarH22 = b.h();
            ekrwVarH22.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "encryptCmsBackupAndUpdateCmsBoxState", 288, "CmsFolsomKeyManagerImpl.kt")).t("Updated CMS backup key object to become encrypted. BackupKeyLabels: %s", ((eqnd) objA).h);
            eqkj eqkjVar2 = eqkj.ENCRYPTION_STATE_ENCRYPTED;
            austVar.d = 4;
        }
        obj = (bnar) objA;
        austVar.a = obj;
        austVar.d = 2;
        objA = i(austVar);
        if (objA != obj2) {
            eqnd eqndVarD2 = this.j.d((bnar) obj, ekfv.a((List) objA));
            eqndVarD2.getClass();
            austVar.a = null;
            austVar.d = 3;
            objA = n(eqndVarD2, austVar);
            if (objA != obj2) {
            }
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        if (r11 != r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.auso
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ausu ausuVar;
        if (fcxyVar instanceof ausu) {
            ausuVar = (ausu) fcxyVar;
            int i = ausuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ausuVar.c = i - Integer.MIN_VALUE;
            } else {
                ausuVar = new ausu(this, fcxyVar);
            }
        }
        Object objJ = ausuVar.a;
        Object obj = fcyl.a;
        int i2 = ausuVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "existsUsableFolsomKeys", 181, "CmsFolsomKeyManagerImpl.kt")).q("Checking if there exists a usable Folsom Key...");
            ausuVar.c = 1;
            objJ = j(ausuVar);
            if (objJ != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objJ);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objJ);
                ausm ausmVar = (ausm) objJ;
                if (ausmVar != ausm.c) {
                    ekrw ekrwVarH2 = b.h();
                    ekrwVarH2.X(eksq.a, "BugleCmsFolsom");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "existsUsableFolsomKeys", 198, "CmsFolsomKeyManagerImpl.kt")).t("There does not exist a usable LSKF member. Status: %s", ausmVar.name());
                    return ausl.n;
                }
                ekrw ekrwVarH3 = b.h();
                ekrwVarH3.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "existsUsableFolsomKeys", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "CmsFolsomKeyManagerImpl.kt")).q("There exists a usable Folsom Key.");
                return ausl.b;
            }
            fctl.b(objJ);
            if (((List) objJ).size() > 0) {
                ekrw ekrwVarH4 = b.h();
                ekrwVarH4.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "existsUsableFolsomKeys", 190, "CmsFolsomKeyManagerImpl.kt")).q("Not able to retrieve Folsom keys.");
                return ausl.m;
            }
            ausuVar.c = 3;
            objJ = l(ausuVar);
        }
        int iIntValue = ((Number) objJ).intValue();
        if (iIntValue != 7) {
            ekrw ekrwVarH5 = b.h();
            ekrwVarH5.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "existsUsableFolsomKeys", 184, "CmsFolsomKeyManagerImpl.kt")).r("Key sync status is not SYNCED: It is %s", iIntValue);
            return ausl.l;
        }
        ausuVar.c = 2;
        objJ = i(ausuVar);
        if (objJ != obj) {
            if (((List) objJ).size() > 0) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (defpackage.fdxs.c(r12, r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.auso
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        autb autbVar;
        String str;
        if (fcxyVar instanceof autb) {
            autbVar = (autb) fcxyVar;
            int i = autbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                autbVar.c = i - Integer.MIN_VALUE;
            } else {
                autbVar = new autb(this, fcxyVar);
            }
        }
        Object objC = autbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = autbVar.c;
        try {
        } catch (dcff e) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "resetFolsomKeys", 169, "CmsFolsomKeyManagerImpl.kt")).q("Ignoring the failure in setConsent.");
            ((ains) this.k.b()).e("Bugle.Keychain.Cms.RevokeConsent.Count", e.a.g);
        }
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureB = this.f.b(this.e);
            autbVar.c = 1;
            objC = fdxs.c(listenableFutureB, autbVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "resetFolsomKeys", 161, "CmsFolsomKeyManagerImpl.kt")).q("setConsent to false succeeded.");
                ((ains) this.k.b()).e("Bugle.Keychain.Cms.RevokeConsent.Count", Status.a.g);
                return fctx.a;
            }
            str = autbVar.d;
            fctl.b(objC);
            ekrw ekrwVarH2 = b.h();
            ekrwVarH2.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "resetFolsomKeys", 157, "CmsFolsomKeyManagerImpl.kt")).q("resetSecurityDomain succeeded.");
            cpgl cpglVar = this.m;
            str.getClass();
            eiju eijuVarE = cpglVar.e(str, false);
            autbVar.d = null;
            autbVar.c = 3;
        }
        cpgl cpglVar2 = this.m;
        String str2 = (String) objC;
        str2.getClass();
        eiju eijuVarD = cpglVar2.d(str2);
        autbVar.d = str2;
        autbVar.c = 2;
        if (fdxs.c(eijuVarD, autbVar) != fcylVar) {
            str = str2;
            ekrw ekrwVarH22 = b.h();
            ekrwVarH22.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "resetFolsomKeys", 157, "CmsFolsomKeyManagerImpl.kt")).q("resetSecurityDomain succeeded.");
            cpgl cpglVar3 = this.m;
            str.getClass();
            eiju eijuVarE2 = cpglVar3.e(str, false);
            autbVar.d = null;
            autbVar.c = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0158, code lost:
    
        if (r10 == r1) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.auso
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        aute auteVar;
        auml aumlVarB;
        if (fcxyVar instanceof aute) {
            auteVar = (aute) fcxyVar;
            int i = auteVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auteVar.c = i - Integer.MIN_VALUE;
            } else {
                auteVar = new aute(this, fcxyVar);
            }
        }
        Object objF = auteVar.a;
        Object obj = fcyl.a;
        switch (auteVar.c) {
            case 0:
                fctl.b(objF);
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "setConsentAndGetEncryptionReadinessForBnr", 207, "CmsFolsomKeyManagerImpl.kt")).q("Checking if it's ready to do Folsom encryption...");
                if (!craf.b) {
                    r("OS ineligible for user encrypted backup.");
                    return ausl.c;
                }
                cpgl cpglVar = this.m;
                auteVar.c = 1;
                objF = cpglVar.f(auteVar);
                if (objF != obj) {
                    if (((Boolean) objF).booleanValue()) {
                        r("GmsCore ineligible for user encrypted backup.");
                        return ausl.d;
                    }
                    eiju eijuVarK = this.i.k();
                    auteVar.c = 2;
                    objF = fdxs.c(eijuVarK, auteVar);
                    if (objF != obj) {
                        aumq aumqVar = (aumq) objF;
                        aumlVarB = auml.b(aumqVar.l);
                        if (aumlVarB == null) {
                            aumlVarB = auml.UNSPECIFIED_STATUS;
                        }
                        aumlVarB.getClass();
                        if (!aurw.f(aumlVarB)) {
                            r("Fi Multi-device feature is on based on device data.");
                            return ausl.e;
                        }
                        auml aumlVarB2 = auml.b(aumqVar.r);
                        if (aumlVarB2 == null) {
                            aumlVarB2 = auml.UNSPECIFIED_STATUS;
                        }
                        aumlVarB2.getClass();
                        if (!aurw.f(aumlVarB2)) {
                            r("Backup & Restore feature is off based on device data.");
                            return ausl.f;
                        }
                        if (!aumqVar.D) {
                            r("Consent not granted based on device data.");
                            return ausl.g;
                        }
                        aumj aumjVarB = aumj.b(aumqVar.y);
                        if (aumjVarB == null) {
                            aumjVarB = aumj.ENCRYPTION_STATUS_UNSPECIFIED;
                        }
                        aumjVarB.getClass();
                        if (aumjVarB != aumj.ENCRYPTION_STATUS_ENCRYPTED) {
                            aumqVar.getClass();
                            if (!autx.n(aumqVar)) {
                                r("Initial sync not complete based on device data.");
                                return ausl.i;
                            }
                            eiju eijuVarC = this.h.c();
                            auteVar.c = 3;
                            objF = fdxs.c(eijuVarC, auteVar);
                            if (objF != obj) {
                                if (((eqna) objF) == eqna.ENABLED) {
                                    eiju eijuVarX = this.g.x();
                                    auteVar.c = 4;
                                    objF = fdxs.c(eijuVarX, auteVar);
                                    if (objF != obj) {
                                        if (!((Boolean) objF).booleanValue()) {
                                            ekrw ekrwVarH2 = b.h();
                                            ekrwVarH2.X(eksq.a, "BugleCmsFolsom");
                                            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "setConsentAndGetEncryptionReadinessForBnr", 266, "CmsFolsomKeyManagerImpl.kt")).q("Setting consent to true");
                                            auteVar.c = 5;
                                            if (m(true, auteVar) != obj) {
                                                auteVar.c = 6;
                                                objF = e(auteVar);
                                                break;
                                            }
                                        } else {
                                            r("There is no backup_key on CMS server.");
                                            return ausl.k;
                                        }
                                    }
                                } else {
                                    r("Fi Multi-device feature is on based on server data.");
                                    return ausl.j;
                                }
                            }
                        } else {
                            r("Encryption state is marked encrypted based on device data.");
                            return ausl.h;
                        }
                    }
                }
                return obj;
            case 1:
                fctl.b(objF);
                if (((Boolean) objF).booleanValue()) {
                }
                break;
            case 2:
                fctl.b(objF);
                aumq aumqVar2 = (aumq) objF;
                aumlVarB = auml.b(aumqVar2.l);
                if (aumlVarB == null) {
                }
                aumlVarB.getClass();
                if (!aurw.f(aumlVarB)) {
                }
                break;
            case 3:
                fctl.b(objF);
                if (((eqna) objF) == eqna.ENABLED) {
                }
                break;
            case 4:
                fctl.b(objF);
                if (!((Boolean) objF).booleanValue()) {
                }
                break;
            case 5:
                fctl.b(objF);
                auteVar.c = 6;
                objF = e(auteVar);
                break;
            case 6:
                fctl.b(objF);
                ausl auslVar = (ausl) objF;
                ausl auslVar2 = ausl.b;
                if (auslVar != auslVar2) {
                    r("There is no usable Folsom key.");
                    return auslVar;
                }
                ekrw ekrwVarH3 = b.h();
                ekrwVarH3.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "setConsentAndGetEncryptionReadinessForBnr", 275, "CmsFolsomKeyManagerImpl.kt")).q("It's ready to conduct Folsom encryption.");
                return auslVar2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(eqkj eqkjVar, fcxy fcxyVar) throws Throwable {
        ausr ausrVar;
        if (fcxyVar instanceof ausr) {
            ausrVar = (ausr) fcxyVar;
            int i = ausrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ausrVar.c = i - Integer.MIN_VALUE;
            } else {
                ausrVar = new ausr(this, fcxyVar);
            }
        }
        Object objC = ausrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ausrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarK = this.i.k();
            ausrVar.d = eqkjVar;
            ausrVar.c = 1;
            objC = fdxs.c(eijuVarK, ausrVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eqkjVar = ausrVar.d;
            fctl.b(objC);
        }
        autx autxVar = this.l;
        aumq aumqVar = (aumq) objC;
        aumqVar.getClass();
        eqli eqliVarA = autxVar.a(aumqVar);
        ejvr ejvrVar = txl.a;
        auml aumlVarB = auml.b(aumqVar.l);
        if (aumlVarB == null) {
            aumlVarB = auml.UNSPECIFIED_STATUS;
        }
        Object objApply = ejvrVar.apply(aumlVarB);
        eqjr eqjrVar = (eqjr) eqjs.a.createBuilder();
        eqjrVar.getClass();
        eqkjVar.getClass();
        eqjrVar.copyOnWrite();
        ((eqjs) eqjrVar.instance).e = eqkjVar.a();
        eqliVarA.getClass();
        eqjrVar.copyOnWrite();
        eqjs eqjsVar = (eqjs) eqjrVar.instance;
        eqjsVar.c = eqliVarA.a();
        eqjsVar.b |= 1;
        objApply.getClass();
        eqjrVar.copyOnWrite();
        eqjs eqjsVar2 = (eqjs) eqjrVar.instance;
        eqjsVar2.d = ((eqna) objApply).a();
        eqjsVar2.b |= 2;
        evsn evsnVarBuild = eqjrVar.build();
        evsnVarBuild.getClass();
        return (eqjs) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005c, code lost:
    
        if (r6 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) {
        ausv ausvVar;
        if (fcxyVar instanceof ausv) {
            ausvVar = (ausv) fcxyVar;
            int i = ausvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ausvVar.c = i - Integer.MIN_VALUE;
            } else {
                ausvVar = new ausv(this, fcxyVar);
            }
        }
        Object objC = ausvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ausvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureB = this.f.b(this.e);
                ausvVar.c = 1;
                objC = fdxs.c(listenableFutureB, ausvVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                objC.getClass();
                List list = (List) objC;
                if (list.isEmpty()) {
                    s(2);
                    return list;
                }
                s(1);
                return list;
            }
            fctl.b(objC);
            String str = (String) objC;
            cpgl cpglVar = this.m;
            str.getClass();
            eiju eijuVarA = cpglVar.a(str);
            ausvVar.c = 2;
            objC = fdxs.c(eijuVarA, ausvVar);
        } catch (Exception e) {
            if (e instanceof dcfv) {
                s(3);
            } else {
                s(4);
            }
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r6 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        ausx ausxVar;
        if (fcxyVar instanceof ausx) {
            ausxVar = (ausx) fcxyVar;
            int i = ausxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ausxVar.c = i - Integer.MIN_VALUE;
            } else {
                ausxVar = new ausx(this, fcxyVar);
            }
        }
        Object objC = ausxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ausxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureB = this.f.b(this.e);
            ausxVar.c = 1;
            objC = fdxs.c(listenableFutureB, ausxVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return objC;
        }
        fctl.b(objC);
        cpgl cpglVar = this.m;
        String str = (String) objC;
        str.getClass();
        eiju eijuVarB = cpglVar.b(str);
        ausxVar.c = 2;
        objC = fdxs.c(eijuVarB, ausxVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (r7 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        ausy ausyVar;
        cpgl cpglVar;
        if (fcxyVar instanceof ausy) {
            ausyVar = (ausy) fcxyVar;
            int i = ausyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ausyVar.c = i - Integer.MIN_VALUE;
            } else {
                ausyVar = new ausy(this, fcxyVar);
            }
        }
        Object objC = ausyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ausyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cpglVar = this.m;
            ListenableFuture listenableFutureB = this.f.b(this.e);
            ausyVar.d = (cphq) cpglVar;
            ausyVar.c = 1;
            objC = fdxs.c(listenableFutureB, ausyVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : (Iterable) objC) {
                if (((SecurityDomainMember) obj).a == 2) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        cpglVar = ausyVar.d;
        fctl.b(objC);
        objC.getClass();
        eiju eijuVarC = cpglVar.c((String) objC);
        ausyVar.d = null;
        ausyVar.c = 2;
        objC = fdxs.c(eijuVarC, ausyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        ausz auszVar;
        if (fcxyVar instanceof ausz) {
            auszVar = (ausz) fcxyVar;
            int i = auszVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                auszVar.c = i - Integer.MIN_VALUE;
            } else {
                auszVar = new ausz(this, fcxyVar);
            }
        }
        Object objK = auszVar.a;
        Object obj = fcyl.a;
        int i2 = auszVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            auszVar.c = 1;
            objK = k(auszVar);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
        }
        List list = (List) objK;
        ausm ausmVar = ausm.a;
        try {
            try {
                if (list.isEmpty()) {
                    ausmVar = ausm.b;
                } else {
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (ausq.a((SecurityDomainMember) it.next())) {
                                ausmVar = ausm.c;
                                break;
                            }
                        }
                    }
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (!ausq.a((SecurityDomainMember) it2.next())) {
                                ausmVar = ausm.d;
                                break;
                            }
                        }
                    }
                }
            } catch (evtj e) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "getLskfMembersStatus", 434, "CmsFolsomKeyManagerImpl.kt")).q("Parsing security members failed.");
            }
        } catch (Throwable unused) {
        }
        ((ains) this.k.b()).e("Bugle.Keychain.Cms.LskfMembersStatus.Count", ausmVar.e);
        return ausmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        if (r7 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(boolean z, fcxy fcxyVar) throws Exception {
        autd autdVar;
        if (fcxyVar instanceof autd) {
            autdVar = (autd) fcxyVar;
            int i = autdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                autdVar.d = i - Integer.MIN_VALUE;
            } else {
                autdVar = new autd(this, fcxyVar);
            }
        }
        Object objC = autdVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = autdVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ListenableFuture listenableFutureB = this.f.b(this.e);
                autdVar.a = z;
                autdVar.d = 1;
                objC = fdxs.c(listenableFutureB, autdVar);
                if (objC != fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                q(Status.a);
                return fctx.a;
            }
            z = autdVar.a;
            fctl.b(objC);
            String str = (String) objC;
            cpgl cpglVar = this.m;
            str.getClass();
            eiju eijuVarE = cpglVar.e(str, z);
            autdVar.d = 2;
            objC = fdxs.c(eijuVarE, autdVar);
        } catch (Exception e) {
            Status status = e instanceof dcff ? ((dcff) e).a : new Status(13);
            status.getClass();
            q(status);
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(eqnd eqndVar, fcxy fcxyVar) throws Throwable {
        autf autfVar;
        if (fcxyVar instanceof autf) {
            autfVar = (autf) fcxyVar;
            int i = autfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                autfVar.c = i - Integer.MIN_VALUE;
            } else {
                autfVar = new autf(this, fcxyVar);
            }
        }
        Object objC = autfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = autfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateCmsBackupKeyObject", 356, "CmsFolsomKeyManagerImpl.kt")).q("Updating the CMS backup key object.");
            cpmc cpmcVar = this.g;
            evrv evrvVar = (evrv) evrw.a.createBuilder();
            evrvVar.getClass();
            evrx.b(evrvVar);
            evrvVar.a("labels");
            evrx.b(evrvVar);
            evrvVar.a("payload");
            evrw evrwVarA = evrx.a(evrvVar);
            eqmh eqmhVar = (eqmh) eqmi.a.createBuilder();
            eqmhVar.getClass();
            eqmj.b(eqmhVar);
            eqmj.c(eqmhVar);
            eiju eijuVarAk = cpmcVar.ak(eqndVar, evrwVarA, eqmj.a(eqmhVar));
            autfVar.c = 1;
            objC = fdxs.c(eijuVarAk, autfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00e4, code lost:
    
        if (r10 == r1) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(eqkj eqkjVar, fcxy fcxyVar) throws Throwable {
        autg autgVar;
        cpmc cpmcVar;
        eqjg eqjgVar;
        eqjg eqjgVar2;
        if (fcxyVar instanceof autg) {
            autgVar = (autg) fcxyVar;
            int i = autgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                autgVar.d = i - Integer.MIN_VALUE;
            } else {
                autgVar = new autg(this, fcxyVar);
            }
        }
        Object objC = autgVar.b;
        Object obj = fcyl.a;
        int i2 = autgVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ekrw ekrwVarH = b.h();
            ekrwVarH.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateCmsBoxState", 376, "CmsFolsomKeyManagerImpl.kt")).t("Updating the CMS box state to be %s", eqkjVar.name());
            cpmc cpmcVar2 = this.g;
            eqiy eqiyVar = (eqiy) eqiz.b.createBuilder();
            eqiyVar.getClass();
            eqjg eqjgVar3 = new eqjg(eqiyVar);
            autgVar.e = eqjgVar3;
            autgVar.f = eqjgVar3;
            autgVar.a = cpmcVar2;
            autgVar.d = 1;
            Object objH = h(eqkjVar, autgVar);
            if (objH != obj) {
                objC = objH;
                cpmcVar = cpmcVar2;
                eqjgVar = eqjgVar3;
                eqjgVar2 = eqjgVar;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            objC.getClass();
            return objC;
        }
        Object obj2 = autgVar.a;
        eqjgVar = autgVar.f;
        eqjgVar2 = autgVar.e;
        fctl.b(objC);
        cpmcVar = obj2;
        eqjs eqjsVar = (eqjs) objC;
        eqjsVar.getClass();
        eqiy eqiyVar2 = eqjgVar.a;
        eqiyVar2.copyOnWrite();
        eqiz eqizVar = (eqiz) eqiyVar2.instance;
        evsy evsyVar = eqiz.a;
        eqizVar.j = eqjsVar;
        eqizVar.c |= 16;
        evsn evsnVarBuild = eqjgVar2.a.build();
        evsnVarBuild.getClass();
        evrv evrvVar = (evrv) evrw.a.createBuilder();
        evrvVar.getClass();
        evrx.b(evrvVar);
        evrvVar.a("cms_box_state");
        evrw evrwVarA = evrx.a(evrvVar);
        eqmh eqmhVar = (eqmh) eqmi.a.createBuilder();
        eqmhVar.getClass();
        eiju eijuVarAi = cpmcVar.ai((eqiz) evsnVarBuild, evrwVarA, eqmj.a(eqmhVar), 4);
        autgVar.e = null;
        autgVar.f = null;
        autgVar.a = null;
        autgVar.d = 2;
        objC = fdxs.c(eijuVarAi, autgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(eqkj eqkjVar, fcxy fcxyVar) throws Throwable {
        auth authVar;
        final aumj aumjVar;
        eiju eijuVarH;
        eqkj eqkjVar2;
        aumj aumjVar2;
        if (fcxyVar instanceof auth) {
            authVar = (auth) fcxyVar;
            int i = authVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                authVar.c = i - Integer.MIN_VALUE;
            } else {
                authVar = new auth(this, fcxyVar);
            }
        }
        Object objO = authVar.a;
        Object obj = fcyl.a;
        int i2 = authVar.c;
        try {
        } catch (Exception e) {
            ((ains) this.k.b()).c("Bugle.Cms.Folsom.KeyManager.EncryptedCmsBackupKey.FailedUpdateCmsBoxState.Count");
            if (eqkjVar == eqkj.ENCRYPTION_STATE_ENCRYPTED) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateEncryptionState", 338, "CmsFolsomKeyManagerImpl.kt")).q("Failed to Update the encryption state in CMS CmsBoxState column.");
            } else {
                ekrw ekrwVarH = b.h();
                ekrwVarH.X(eksq.a, "BugleCmsFolsom");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateEncryptionState", 340, "CmsFolsomKeyManagerImpl.kt")).q("Failed to update Starlight state.");
            }
        }
        if (i2 == 0) {
            fctl.b(objO);
            authVar.d = eqkjVar;
            authVar.c = 1;
            objO = o(eqkjVar, authVar);
            if (objO == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aumjVar2 = authVar.e;
                eqkjVar2 = authVar.d;
                fctl.b(objO);
                if (eqkjVar2 != eqkj.ENCRYPTION_STATE_ENCRYPTED) {
                    ekrw ekrwVarH2 = b.h();
                    ekrwVarH2.X(eksq.a, "BugleCmsFolsom");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateEncryptionState", 348, "CmsFolsomKeyManagerImpl.kt")).t("Updated CmsBackupEncryptionStatus: %s.", aumjVar2);
                } else {
                    ekrw ekrwVarH3 = b.h();
                    ekrwVarH3.X(eksq.a, "BugleCmsFolsom");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateEncryptionState", 350, "CmsFolsomKeyManagerImpl.kt")).q("Updated Starlight status.");
                }
                return fctx.a;
            }
            eqkjVar = authVar.d;
            fctl.b(objO);
        }
        eqiz eqizVar = (eqiz) objO;
        eqkj eqkjVar3 = eqkj.ENCRYPTION_STATE_ENCRYPTED;
        if (eqkjVar == eqkjVar3) {
            ekrw ekrwVarH4 = b.h();
            ekrwVarH4.X(eksq.a, "BugleCmsFolsom");
            ekrd ekrdVar = (ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateEncryptionState", 323, "CmsFolsomKeyManagerImpl.kt");
            eqjs eqjsVar = eqizVar.j;
            if (eqjsVar == null) {
                eqjsVar = eqjs.a;
            }
            int i3 = eqjsVar.e;
            if (i3 == 0) {
                eqkjVar3 = eqkj.ENCRYPTION_STATE_UNSPECIFIED;
            } else if (i3 != 1) {
                eqkjVar3 = i3 != 2 ? null : eqkj.ENCRYPTION_STATE_NOT_ENCRYPTED;
            }
            if (eqkjVar3 == null) {
                eqkjVar3 = eqkj.UNRECOGNIZED;
            }
            String strName = eqkjVar3.name();
            eqjs eqjsVar2 = eqizVar.j;
            if (eqjsVar2 == null) {
                eqjsVar2 = eqjs.a;
            }
            eqna eqnaVarB = eqna.b(eqjsVar2.d);
            if (eqnaVarB == null) {
                eqnaVarB = eqna.UNRECOGNIZED;
            }
            String strName2 = eqnaVarB.name();
            eqjs eqjsVar3 = eqizVar.j;
            if (eqjsVar3 == null) {
                eqjsVar3 = eqjs.a;
            }
            eqli eqliVarB = eqli.b(eqjsVar3.c);
            if (eqliVarB == null) {
                eqliVarB = eqli.UNRECOGNIZED;
            }
            ekrdVar.I("Updated CmsBoxState. EncryptionState: %s. MultiDeviceState: %s. InitialSyncState: %s.", strName, strName2, eqliVarB.name());
        } else {
            ekrw ekrwVarH5 = b.h();
            ekrwVarH5.X(eksq.a, "BugleCmsFolsom");
            ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/cloudstore/folsom/CmsFolsomKeyManagerImpl", "updateEncryptionState", 330, "CmsFolsomKeyManagerImpl.kt")).q("Updated Starlight state.");
        }
        final aurx aurxVar = this.i;
        int iOrdinal = eqkjVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                aumjVar = aumj.ENCRYPTION_STATUS_ENCRYPTED;
            } else if (iOrdinal == 2) {
                aumjVar = aumj.ENCRYPTION_STATUS_NOT_ENCRYPTED;
            } else if (iOrdinal != 3) {
                throw new IllegalArgumentException("unknown enum value: ".concat(String.valueOf(String.valueOf(eqkjVar))));
            }
            eijuVarH = aurxVar.z(new Function() { // from class: aurf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    aumg aumgVar = (aumg) obj2;
                    cqce cqceVar = aurx.a;
                    aumgVar.copyOnWrite();
                    aumq aumqVar = (aumq) aumgVar.instance;
                    aumq aumqVar2 = aumq.a;
                    aumqVar.y = aumjVar.d;
                    aumqVar.b |= 16777216;
                    return aumgVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).h(new ejvr() { // from class: aurg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    aurxVar.K();
                    return null;
                }
            }, aurxVar.f);
            authVar.d = eqkjVar;
            authVar.e = aumjVar;
            authVar.c = 2;
            if (fdxs.c(eijuVarH, authVar) != obj) {
                eqkjVar2 = eqkjVar;
                aumjVar2 = aumjVar;
                if (eqkjVar2 != eqkj.ENCRYPTION_STATE_ENCRYPTED) {
                }
                return fctx.a;
            }
            return obj;
        }
        aumjVar = aumj.ENCRYPTION_STATUS_UNSPECIFIED;
        eijuVarH = aurxVar.z(new Function() { // from class: aurf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                aumg aumgVar = (aumg) obj2;
                cqce cqceVar = aurx.a;
                aumgVar.copyOnWrite();
                aumq aumqVar = (aumq) aumgVar.instance;
                aumq aumqVar2 = aumq.a;
                aumqVar.y = aumjVar.d;
                aumqVar.b |= 16777216;
                return aumgVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).h(new ejvr() { // from class: aurg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                aurxVar.K();
                return null;
            }
        }, aurxVar.f);
        authVar.d = eqkjVar;
        authVar.e = aumjVar;
        authVar.c = 2;
        if (fdxs.c(eijuVarH, authVar) != obj) {
        }
        return obj;
    }
}
