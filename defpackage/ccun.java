package defpackage;

import com.sun.jna.Memory;
import j$.util.DesugarCollections;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccun implements ccvy {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl");
    private final ccrj b;
    private final crqx c;
    private final fcsu d;
    private final dggn e;
    private final ahmo f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccun(ahmo ahmoVar, ccrj ccrjVar, crqx crqxVar, fcsu fcsuVar, dggn dggnVar) {
        ahmoVar.getClass();
        ccrjVar.getClass();
        crqxVar.getClass();
        fcsuVar.getClass();
        this.f = ahmoVar;
        this.b = ccrjVar;
        this.c = crqxVar;
        this.d = fcsuVar;
        this.e = dggnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:63:0x0272 */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01e2, code lost:
    
        if (r1 == r3) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v34, types: [eqam] */
    @Override // defpackage.ccvy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(emey emeyVar, String str, String str2, evqs evqsVar, int i, epvr epvrVar, fcxy fcxyVar) throws Throwable {
        ccum ccumVar;
        cchq cchqVarA;
        String str3;
        Object obj;
        epvr epvrVar2;
        String str4;
        emey emeyVar2;
        String str5;
        epvr epvrVar3;
        ccio ccioVar;
        String str6;
        cchq cchqVar;
        cchq cchqVar2;
        Object obj2;
        String str7;
        String str8;
        epvr epvrVar4;
        emey emeyVar3;
        ccio ccioVar2;
        Object objD;
        ccio ccioVar3;
        emey emeyVar4;
        String str9;
        epzp epzpVarZinnia_SignatureSecretKeys_sign;
        ?? A;
        if (fcxyVar instanceof ccum) {
            ccumVar = (ccum) fcxyVar;
            int i2 = ccumVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccumVar.f = i2 - Integer.MIN_VALUE;
            } else {
                ccumVar = new ccum(this, fcxyVar);
            }
        }
        Object objA = ccumVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = ccumVar.f;
        if (i3 == 0) {
            fctl.b(objA);
            String strB = str == null ? this.c.b() : str;
            if (str == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.af, strB);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 59, "MlsProvisioningServiceImpl.kt")).q("When provisioning for MLS, sessionId was null. Generated and using new sessionId.");
            }
            cchqVarA = this.f.a(dggo.a(this.e).a, i);
            ccumVar.g = emeyVar;
            str3 = str2;
            ccumVar.h = str3;
            obj = evqsVar;
            ccumVar.a = obj;
            epvrVar2 = epvrVar;
            ccumVar.b = epvrVar2;
            ccumVar.c = strB;
            ccumVar.i = cchqVarA;
            ccumVar.f = 1;
            Object objB = cchqVarA.b(ccumVar);
            if (objB != fcylVar) {
                str4 = strB;
                objA = objB;
                emeyVar2 = emeyVar;
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                ccioVar = ccumVar.j;
                cchqVar = ccumVar.i;
                str6 = (String) ccumVar.c;
                epvrVar3 = (epvr) ccumVar.b;
                obj = ccumVar.a;
                str5 = ccumVar.h;
                emeyVar2 = ccumVar.g;
                fctl.b(objA);
                ccumVar.g = emeyVar2;
                ccumVar.h = str5;
                ccumVar.a = obj;
                ccumVar.b = epvrVar3;
                ccumVar.c = str6;
                ccumVar.i = cchqVar;
                ccumVar.j = ccioVar;
                ccumVar.f = 3;
                objA = cchqVar.a(ccumVar);
                if (objA != fcylVar) {
                    cchqVar2 = cchqVar;
                    obj2 = obj;
                    str7 = str6;
                    str8 = str5;
                    epvrVar4 = epvrVar3;
                    emeyVar3 = emeyVar2;
                    ccioVar2 = (ccio) objA;
                    if (ccioVar2 != null) {
                        ekrw ekrwVarH = a.h();
                        ekrwVarH.X(eksq.a, "BugleE2eeMls");
                        ekrd ekrdVar2 = (ekrd) ekrwVarH;
                        ekrdVar2.X(cqnc.af, str7);
                        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 80, "MlsProvisioningServiceImpl.kt")).q("Generating new MLS device keypair");
                        int i4 = cbyh.e;
                        final ccio ccioVarA = cbwr.a(epvrVar4);
                        ccumVar.g = emeyVar3;
                        ccumVar.h = str8;
                        ccumVar.a = obj2;
                        ccumVar.b = str7;
                        ccumVar.c = ccioVar;
                        ccumVar.i = null;
                        ccumVar.j = null;
                        ccumVar.f = 4;
                        final String strE = cchq.e(3, cchqVar2.b);
                        objD = cchqVar2.a.d(new fdap() { // from class: cchm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj3) {
                                cchj cchjVar = (cchj) obj3;
                                cchjVar.getClass();
                                cchf cchfVar = (cchf) cchjVar.toBuilder();
                                cchfVar.getClass();
                                DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchj) cchfVar.instance).b)).getClass();
                                cchi cchiVar = cchi.a;
                                evub evubVar = cchjVar.b;
                                String str10 = strE;
                                if (evubVar.containsKey(str10)) {
                                    cchiVar = (cchi) evubVar.get(str10);
                                }
                                ccio ccioVar4 = ccioVarA;
                                cchiVar.getClass();
                                cchh cchhVar = (cchh) cchiVar.toBuilder();
                                cchhVar.getClass();
                                cchhVar.copyOnWrite();
                                ((cchi) cchhVar.instance).d = ccioVar4.a;
                                cchhVar.copyOnWrite();
                                ((cchi) cchhVar.instance).e = ccioVar4.b;
                                cchk.b(str10, cchl.a(cchhVar), cchfVar);
                                return cchk.a(cchfVar);
                            }
                        }, ccumVar);
                        if (objD != fcylVar) {
                        }
                        if (objD != fcylVar) {
                        }
                    }
                    int i5 = cbyh.e;
                    epvr epvrVar5 = epvr.CIPHER_SUITE_P256_AES128;
                    str8.getClass();
                    obj2.getClass();
                    epvrVar5.getClass();
                    cbwp.a();
                    epwo epwoVar = (epwo) epwp.a.createBuilder();
                    epwoVar.getClass();
                    epwq.b(epvrVar5, epwoVar);
                    epwq.c(ccioVar3.b, epwoVar);
                    epwp epwpVarA = epwq.a(epwoVar);
                    eqar eqarVar = eqaq.a;
                    byte[] byteArray = epwpVarA.toByteArray();
                    byte[] bArrCopyOf = Arrays.copyOf(byteArray, byteArray.length);
                    bArrCopyOf.getClass();
                    byte[] bArrI = ((evqs) obj2).I();
                    bArrI.getClass();
                    byte[] bArrCopyOf2 = Arrays.copyOf(bArrI, bArrI.length);
                    bArrCopyOf2.getClass();
                    fcti fctiVarC = epzk.c(bArrCopyOf);
                    Memory memory = (Memory) fctiVarC.a;
                    eqau eqauVar = (eqau) fctiVarC.b;
                    fcti fctiVarD = epzk.d(str8);
                    Memory memory2 = (Memory) fctiVarD.a;
                    eqau eqauVar2 = (eqau) fctiVarD.b;
                    fcti fctiVarC2 = epzk.c(bArrCopyOf2);
                    Memory memory3 = (Memory) fctiVarC2.a;
                    epzpVarZinnia_SignatureSecretKeys_sign = eqaq.a.Zinnia_SignatureSecretKeys_sign(eqauVar, eqauVar2, (eqau) fctiVarC2.b);
                    if (epzpVarZinnia_SignatureSecretKeys_sign.isOk == 1) {
                    }
                    fctl.b(A);
                    byte[] bArrB = ((eqam) A).b();
                    byte[] bArrCopyOf3 = Arrays.copyOf(bArrB, bArrB.length);
                    bArrCopyOf3.getClass();
                    evqs evqsVarX = evqs.x(bArrCopyOf3);
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                    ekrdVar3.X(cqnc.af, str9);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 88, "MlsProvisioningServiceImpl.kt")).t("Getting data for initial provisioning with MLS at state: %s", emeyVar4);
                    ccrj ccrjVar = this.b;
                    str9.getClass();
                    ccrj.d(ccrjVar, str9, emeyVar4, 0, null, null, null, 60);
                    evqs evqsVar2 = ccioVar3.a;
                    Object objB2 = this.d.b();
                    objB2.getClass();
                    return new ccvx(evqsVar2, evqsVarX, ((Number) objB2).longValue());
                }
                return fcylVar;
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ccioVar3 = (ccio) ccumVar.c;
                str9 = (String) ccumVar.b;
                obj2 = ccumVar.a;
                str8 = ccumVar.h;
                emeyVar4 = ccumVar.g;
                fctl.b(objA);
                int i52 = cbyh.e;
                epvr epvrVar52 = epvr.CIPHER_SUITE_P256_AES128;
                str8.getClass();
                obj2.getClass();
                epvrVar52.getClass();
                cbwp.a();
                epwo epwoVar2 = (epwo) epwp.a.createBuilder();
                epwoVar2.getClass();
                epwq.b(epvrVar52, epwoVar2);
                epwq.c(ccioVar3.b, epwoVar2);
                epwp epwpVarA2 = epwq.a(epwoVar2);
                eqar eqarVar2 = eqaq.a;
                byte[] byteArray2 = epwpVarA2.toByteArray();
                byte[] bArrCopyOf4 = Arrays.copyOf(byteArray2, byteArray2.length);
                bArrCopyOf4.getClass();
                byte[] bArrI2 = ((evqs) obj2).I();
                bArrI2.getClass();
                byte[] bArrCopyOf22 = Arrays.copyOf(bArrI2, bArrI2.length);
                bArrCopyOf22.getClass();
                fcti fctiVarC3 = epzk.c(bArrCopyOf4);
                Memory memory4 = (Memory) fctiVarC3.a;
                eqau eqauVar3 = (eqau) fctiVarC3.b;
                fcti fctiVarD2 = epzk.d(str8);
                Memory memory22 = (Memory) fctiVarD2.a;
                eqau eqauVar22 = (eqau) fctiVarD2.b;
                fcti fctiVarC22 = epzk.c(bArrCopyOf22);
                Memory memory32 = (Memory) fctiVarC22.a;
                epzpVarZinnia_SignatureSecretKeys_sign = eqaq.a.Zinnia_SignatureSecretKeys_sign(eqauVar3, eqauVar22, (eqau) fctiVarC22.b);
                if (epzpVarZinnia_SignatureSecretKeys_sign.isOk == 1) {
                    A = new eqam(epzpVarZinnia_SignatureSecretKeys_sign.union.ok);
                    A.a();
                    if (memory4 != null) {
                        memory4.close();
                    }
                    if (memory22 != null) {
                        memory22.close();
                    }
                    if (memory32 != null) {
                        memory32.close();
                    }
                } else {
                    eqbs eqbsVar = new eqbs(epzpVarZinnia_SignatureSecretKeys_sign.union.err);
                    eqbsVar.b();
                    if (memory4 != null) {
                        memory4.close();
                    }
                    if (memory22 != null) {
                        memory22.close();
                    }
                    if (memory32 != null) {
                        memory32.close();
                    }
                    A = fctl.a(eqbsVar);
                }
                fctl.b(A);
                byte[] bArrB2 = ((eqam) A).b();
                byte[] bArrCopyOf32 = Arrays.copyOf(bArrB2, bArrB2.length);
                bArrCopyOf32.getClass();
                evqs evqsVarX2 = evqs.x(bArrCopyOf32);
                ekrw ekrwVarH22 = a.h();
                ekrwVarH22.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar32 = (ekrd) ekrwVarH22;
                ekrdVar32.X(cqnc.af, str9);
                ((ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 88, "MlsProvisioningServiceImpl.kt")).t("Getting data for initial provisioning with MLS at state: %s", emeyVar4);
                ccrj ccrjVar2 = this.b;
                str9.getClass();
                ccrj.d(ccrjVar2, str9, emeyVar4, 0, null, null, null, 60);
                evqs evqsVar22 = ccioVar3.a;
                Object objB22 = this.d.b();
                objB22.getClass();
                return new ccvx(evqsVar22, evqsVarX2, ((Number) objB22).longValue());
            }
            ccioVar = ccumVar.j;
            cchq cchqVar3 = ccumVar.i;
            str7 = (String) ccumVar.c;
            epvrVar4 = (epvr) ccumVar.b;
            Object obj3 = ccumVar.a;
            String str10 = ccumVar.h;
            emeyVar3 = ccumVar.g;
            fctl.b(objA);
            cchqVar2 = cchqVar3;
            str8 = str10;
            obj2 = obj3;
            ccioVar2 = (ccio) objA;
            if (ccioVar2 != null || ccioVar2.a()) {
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar22 = (ekrd) ekrwVarH3;
                ekrdVar22.X(cqnc.af, str7);
                ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 80, "MlsProvisioningServiceImpl.kt")).q("Generating new MLS device keypair");
                int i42 = cbyh.e;
                final ccio ccioVarA2 = cbwr.a(epvrVar4);
                ccumVar.g = emeyVar3;
                ccumVar.h = str8;
                ccumVar.a = obj2;
                ccumVar.b = str7;
                ccumVar.c = ccioVar;
                ccumVar.i = null;
                ccumVar.j = null;
                ccumVar.f = 4;
                final String strE2 = cchq.e(3, cchqVar2.b);
                objD = cchqVar2.a.d(new fdap() { // from class: cchm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj32) {
                        cchj cchjVar = (cchj) obj32;
                        cchjVar.getClass();
                        cchf cchfVar = (cchf) cchjVar.toBuilder();
                        cchfVar.getClass();
                        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchj) cchfVar.instance).b)).getClass();
                        cchi cchiVar = cchi.a;
                        evub evubVar = cchjVar.b;
                        String str102 = strE2;
                        if (evubVar.containsKey(str102)) {
                            cchiVar = (cchi) evubVar.get(str102);
                        }
                        ccio ccioVar4 = ccioVarA2;
                        cchiVar.getClass();
                        cchh cchhVar = (cchh) cchiVar.toBuilder();
                        cchhVar.getClass();
                        cchhVar.copyOnWrite();
                        ((cchi) cchhVar.instance).d = ccioVar4.a;
                        cchhVar.copyOnWrite();
                        ((cchi) cchhVar.instance).e = ccioVar4.b;
                        cchk.b(str102, cchl.a(cchhVar), cchfVar);
                        return cchk.a(cchfVar);
                    }
                }, ccumVar);
                if (objD != fcylVar) {
                    objD = fctx.a;
                }
                if (objD != fcylVar) {
                    objD = fctx.a;
                }
            }
            ccioVar3 = ccioVar;
            emeyVar4 = emeyVar3;
            str9 = str7;
            int i522 = cbyh.e;
            epvr epvrVar522 = epvr.CIPHER_SUITE_P256_AES128;
            str8.getClass();
            obj2.getClass();
            epvrVar522.getClass();
            cbwp.a();
            epwo epwoVar22 = (epwo) epwp.a.createBuilder();
            epwoVar22.getClass();
            epwq.b(epvrVar522, epwoVar22);
            epwq.c(ccioVar3.b, epwoVar22);
            epwp epwpVarA22 = epwq.a(epwoVar22);
            eqar eqarVar22 = eqaq.a;
            byte[] byteArray22 = epwpVarA22.toByteArray();
            byte[] bArrCopyOf42 = Arrays.copyOf(byteArray22, byteArray22.length);
            bArrCopyOf42.getClass();
            byte[] bArrI22 = ((evqs) obj2).I();
            bArrI22.getClass();
            byte[] bArrCopyOf222 = Arrays.copyOf(bArrI22, bArrI22.length);
            bArrCopyOf222.getClass();
            fcti fctiVarC32 = epzk.c(bArrCopyOf42);
            Memory memory42 = (Memory) fctiVarC32.a;
            eqau eqauVar32 = (eqau) fctiVarC32.b;
            fcti fctiVarD22 = epzk.d(str8);
            Memory memory222 = (Memory) fctiVarD22.a;
            eqau eqauVar222 = (eqau) fctiVarD22.b;
            fcti fctiVarC222 = epzk.c(bArrCopyOf222);
            Memory memory322 = (Memory) fctiVarC222.a;
            epzpVarZinnia_SignatureSecretKeys_sign = eqaq.a.Zinnia_SignatureSecretKeys_sign(eqauVar32, eqauVar222, (eqau) fctiVarC222.b);
            if (epzpVarZinnia_SignatureSecretKeys_sign.isOk == 1) {
            }
            fctl.b(A);
            byte[] bArrB22 = ((eqam) A).b();
            byte[] bArrCopyOf322 = Arrays.copyOf(bArrB22, bArrB22.length);
            bArrCopyOf322.getClass();
            evqs evqsVarX22 = evqs.x(bArrCopyOf322);
            ekrw ekrwVarH222 = a.h();
            ekrwVarH222.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar322 = (ekrd) ekrwVarH222;
            ekrdVar322.X(cqnc.af, str9);
            ((ekrd) ekrdVar322.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 88, "MlsProvisioningServiceImpl.kt")).t("Getting data for initial provisioning with MLS at state: %s", emeyVar4);
            ccrj ccrjVar22 = this.b;
            str9.getClass();
            ccrj.d(ccrjVar22, str9, emeyVar4, 0, null, null, null, 60);
            evqs evqsVar222 = ccioVar3.a;
            Object objB222 = this.d.b();
            objB222.getClass();
            return new ccvx(evqsVar222, evqsVarX22, ((Number) objB222).longValue());
        }
        cchqVarA = ccumVar.i;
        str4 = (String) ccumVar.c;
        epvr epvrVar6 = (epvr) ccumVar.b;
        obj = ccumVar.a;
        String str11 = ccumVar.h;
        emeyVar2 = ccumVar.g;
        fctl.b(objA);
        epvrVar2 = epvrVar6;
        str3 = str11;
        ccio ccioVar4 = (ccio) objA;
        if (ccioVar4 == null || ccioVar4.a()) {
            ekrw ekrwVarH4 = a.h();
            ekrwVarH4.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar4 = (ekrd) ekrwVarH4;
            ekrdVar4.X(cqnc.af, str4);
            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsProvisioningServiceImpl", "getDataForInitialProvisioning", 71, "MlsProvisioningServiceImpl.kt")).q("Generating new MLS participant keypair");
            int i6 = cbyh.e;
            final ccio ccioVarA3 = cbwr.a(epvrVar2);
            ccumVar.g = emeyVar2;
            ccumVar.h = str3;
            ccumVar.a = obj;
            ccumVar.b = epvrVar2;
            ccumVar.c = str4;
            ccumVar.i = cchqVarA;
            ccumVar.j = ccioVarA3;
            ccumVar.f = 2;
            final String strE3 = cchq.e(3, cchqVarA.b);
            cchq cchqVar4 = cchqVarA;
            Object objD2 = cchqVarA.a.d(new fdap() { // from class: cchn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj4) {
                    cchj cchjVar = (cchj) obj4;
                    cchjVar.getClass();
                    cchf cchfVar = (cchf) cchjVar.toBuilder();
                    cchfVar.getClass();
                    DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchj) cchfVar.instance).b)).getClass();
                    cchi cchiVar = cchi.a;
                    evub evubVar = cchjVar.b;
                    String str12 = strE3;
                    if (evubVar.containsKey(str12)) {
                        cchiVar = (cchi) evubVar.get(str12);
                    }
                    ccio ccioVar5 = ccioVarA3;
                    cchiVar.getClass();
                    cchh cchhVar = (cchh) cchiVar.toBuilder();
                    cchhVar.getClass();
                    cchhVar.copyOnWrite();
                    ((cchi) cchhVar.instance).b = ccioVar5.a;
                    cchhVar.copyOnWrite();
                    ((cchi) cchhVar.instance).c = ccioVar5.b;
                    cchk.b(str12, cchl.a(cchhVar), cchfVar);
                    return cchk.a(cchfVar);
                }
            }, ccumVar);
            if (objD2 != fcylVar) {
                objD2 = fctx.a;
            }
            if (objD2 != fcylVar) {
                objD2 = fctx.a;
            }
            if (objD2 != fcylVar) {
                epvr epvrVar7 = epvrVar2;
                str5 = str3;
                epvrVar3 = epvrVar7;
                ccioVar = ccioVarA3;
                str6 = str4;
                cchqVar = cchqVar4;
            }
            return fcylVar;
        }
        epvr epvrVar8 = epvrVar2;
        str5 = str3;
        epvrVar3 = epvrVar8;
        str6 = str4;
        cchqVar = cchqVarA;
        ccioVar = ccioVar4;
        ccumVar.g = emeyVar2;
        ccumVar.h = str5;
        ccumVar.a = obj;
        ccumVar.b = epvrVar3;
        ccumVar.c = str6;
        ccumVar.i = cchqVar;
        ccumVar.j = ccioVar;
        ccumVar.f = 3;
        objA = cchqVar.a(ccumVar);
        if (objA != fcylVar) {
        }
        return fcylVar;
    }
}
