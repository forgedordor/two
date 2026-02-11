package defpackage;

import com.sun.jna.Memory;
import j$.time.Instant;
import j$.util.Base64;
import j$.util.DesugarCollections;
import j$.util.DesugarDate;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.DERPrintableString;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.Time;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccud {
    private static final ekrg c = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler");
    public final ccug a;
    public final cejj b;
    private final fcyh d;
    private final fdjx e;
    private final ccqy f;
    private final cbun g;
    private final bwln h;
    private final coha i;
    private final ccrj j;
    private final fcsu k;
    private final fcsu l;
    private final fcsu m;
    private final ahmf n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccud(fcyh fcyhVar, fdjx fdjxVar, ahmf ahmfVar, ccqy ccqyVar, cbun cbunVar, ccug ccugVar, bwln bwlnVar, coha cohaVar, ccrj ccrjVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cejj cejjVar) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        ahmfVar.getClass();
        cbunVar.getClass();
        bwlnVar.getClass();
        cohaVar.getClass();
        ccrjVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        cejjVar.getClass();
        this.d = fcyhVar;
        this.e = fdjxVar;
        this.n = ahmfVar;
        this.f = ccqyVar;
        this.g = cbunVar;
        this.a = ccugVar;
        this.h = bwlnVar;
        this.i = cohaVar;
        this.j = ccrjVar;
        this.k = fcsuVar;
        this.l = fcsuVar2;
        this.m = fcsuVar3;
        this.b = cejjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ccpl ccplVar, List list, fcxy fcxyVar) throws Throwable {
        cctw cctwVar;
        cfre cfreVar;
        cccv cccvVar;
        if (fcxyVar instanceof cctw) {
            cctwVar = (cctw) fcxyVar;
            int i = cctwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctwVar.e = i - Integer.MIN_VALUE;
            } else {
                cctwVar = new cctw(this, fcxyVar);
            }
        }
        Object objC = cctwVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = cctwVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            cctwVar.a = ccplVar;
            cctwVar.b = list;
            cctwVar.e = 1;
            objC = ccplVar.c();
            if (objC != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return objC;
            }
            cfreVar = (cfre) cctwVar.b;
            list = (List) cctwVar.a;
            fctl.b(objC);
            cccvVar = (cccv) objC;
            if (cccvVar != null) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ccqy ccqyVar = this.f;
            cctwVar.a = null;
            cctwVar.b = null;
            cctwVar.e = 3;
            Object objA = ccqyVar.a(cccvVar, cfreVar, list, cctwVar);
            return objA == fcylVar ? fcylVar : objA;
        }
        list = (List) cctwVar.b;
        ccplVar = (ccpl) cctwVar.a;
        fctl.b(objC);
        cfre cfreVar2 = new cfre((String) objC);
        ccil ccilVarA = this.n.a(ccplVar.b(), 4);
        cctwVar.a = list;
        cctwVar.b = cfreVar2;
        cctwVar.e = 2;
        objC = ccilVarA.b(cctwVar);
        if (objC != fcylVar) {
            cfreVar = cfreVar2;
            cccvVar = (cccv) objC;
            if (cccvVar != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x02b6, code lost:
    
        if (e(r4, r5, r11) != r3) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02a7 A[PHI: r1 r4 r5
      0x02a7: PHI (r1v50 cfre) = (r1v47 cfre), (r1v52 cfre) binds: [B:56:0x02a5, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x02a7: PHI (r4v35 ccpl) = (r4v33 ccpl), (r4v37 ccpl) binds: [B:56:0x02a5, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]
      0x02a7: PHI (r5v10 java.lang.String) = (r5v7 java.lang.String), (r5v12 java.lang.String) binds: [B:56:0x02a5, B:13:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43, types: [fcxy, fcyh, fdjz] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, ccpl ccplVar, evqs evqsVar, Instant instant, fcxy fcxyVar) throws Throwable {
        cctx cctxVar;
        evqs evqsVar2;
        Object obj;
        Instant instant2;
        ccpl ccplVar2;
        Object objB;
        Instant instant3;
        ccpl ccplVar3;
        String str2;
        ccil ccilVar;
        evqs evqsVar3;
        cfre cfreVar;
        cccv cccvVar;
        ccil ccilVar2;
        cccv cccvVar2;
        cfre cfreVar2;
        ccqv ccqvVar;
        String str3;
        cccv cccvVar3;
        ccil ccilVar3;
        Instant instant4;
        Object obj2;
        ccpl ccplVar4;
        ccqv ccqvVar2;
        cccq cccqVar;
        Object obj3;
        String str4;
        cfre cfreVar3;
        Object objB2;
        String str5;
        ccpl ccplVar5;
        ccil ccilVar4;
        final cccq cccqVar2;
        cfre cfreVar4;
        ccpl ccplVar6;
        String str6;
        cbum cbumVarA;
        ?? r2;
        String str7 = str;
        if (fcxyVar instanceof cctx) {
            cctxVar = (cctx) fcxyVar;
            int i = cctxVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctxVar.g = i - Integer.MIN_VALUE;
            } else {
                cctxVar = new cctx(this, fcxyVar);
            }
        }
        cctx cctxVar2 = cctxVar;
        Object obj4 = cctxVar2.e;
        Object obj5 = fcyl.a;
        switch (cctxVar2.g) {
            case 0:
                fctl.b(obj4);
                ekrw ekrwVarH = c.h();
                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.af, str7);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "createCertificateAndUploadKeyPackages", 81, "KeyPackageHandler.kt")).q("Generating certificate starts.");
                cctxVar2.a = str7;
                ccpn ccpnVar = (ccpn) ccplVar;
                cctxVar2.k = ccpnVar;
                evqsVar2 = evqsVar;
                cctxVar2.b = evqsVar2;
                cctxVar2.c = instant;
                cctxVar2.g = 1;
                Object objD = ccpnVar.d();
                if (objD != obj5) {
                    obj = objD;
                    instant2 = instant;
                    ccplVar2 = ccplVar;
                    cfre cfreVar5 = new cfre((String) obj);
                    ccpn ccpnVar2 = (ccpn) ccplVar2;
                    ccil ccilVarA = this.n.a(ccpnVar2.d(), 4);
                    cctxVar2.a = str7;
                    cctxVar2.k = ccpnVar2;
                    cctxVar2.b = evqsVar2;
                    cctxVar2.c = instant2;
                    cctxVar2.d = cfreVar5;
                    cctxVar2.h = ccilVarA;
                    cctxVar2.g = 2;
                    objB = ccilVarA.b(cctxVar2);
                    if (objB != obj5) {
                        ccpl ccplVar7 = ccplVar2;
                        instant3 = instant2;
                        obj4 = objB;
                        ccplVar3 = ccplVar7;
                        str2 = str7;
                        ccilVar = ccilVarA;
                        evqsVar3 = evqsVar2;
                        cfreVar = cfreVar5;
                        cccvVar = (cccv) obj4;
                        if (cccvVar == null && cccvVar.a.length() != 0) {
                            cctxVar2.a = str2;
                            cctxVar2.k = (ccpn) ccplVar3;
                            cctxVar2.b = evqsVar3;
                            cctxVar2.c = instant3;
                            cctxVar2.d = cfreVar;
                            cctxVar2.h = ccilVar;
                            cctxVar2.i = cccvVar;
                            cctxVar2.g = 3;
                            Object objC = c(str2, ccilVar, cfreVar, cctxVar2);
                            if (objC != obj5) {
                                cfre cfreVar6 = cfreVar;
                                ccilVar2 = ccilVar;
                                cccvVar2 = cccvVar;
                                obj4 = objC;
                                cfreVar2 = cfreVar6;
                                ccqvVar = (ccqv) obj4;
                                if (ccqvVar == null) {
                                    str3 = str2;
                                    cctxVar2.a = str3;
                                    cctxVar2.k = (ccpn) ccplVar3;
                                    cctxVar2.b = evqsVar3;
                                    cctxVar2.c = instant3;
                                    cctxVar2.d = cfreVar2;
                                    cctxVar2.h = ccilVar2;
                                    cctxVar2.i = cccvVar2;
                                    cctxVar2.j = ccqvVar;
                                    cctxVar2.g = 4;
                                    Object objA = ccilVar2.a(cctxVar2);
                                    if (objA != obj5) {
                                        Instant instant5 = instant3;
                                        cccvVar3 = cccvVar2;
                                        ccilVar3 = ccilVar2;
                                        instant4 = instant5;
                                        obj2 = objA;
                                        ccplVar4 = ccplVar3;
                                        ccqvVar2 = ccqvVar;
                                        ccqy ccqyVar = this.f;
                                        cccqVar = (cccq) obj2;
                                        cccvVar3.getClass();
                                        cctxVar2.a = str3;
                                        Instant instant6 = instant4;
                                        cctxVar2.k = (ccpn) ccplVar4;
                                        cctxVar2.b = cfreVar2;
                                        cctxVar2.c = ccilVar3;
                                        cctxVar2.d = cccqVar;
                                        cctxVar2.h = null;
                                        cctxVar2.i = null;
                                        cctxVar2.j = null;
                                        cctxVar2.g = 5;
                                        String str8 = str3;
                                        obj3 = "BugleE2eeMls";
                                        ccil ccilVar5 = ccilVar3;
                                        str4 = "KeyPackageHandler.kt";
                                        cfreVar3 = cfreVar2;
                                        objB2 = ccqyVar.b(str8, cccvVar3, cfreVar3, evqsVar3, instant6, ccqvVar2, cctxVar2);
                                        if (objB2 != obj5) {
                                            str5 = str8;
                                            ccplVar5 = ccplVar4;
                                            ccilVar4 = ccilVar5;
                                            cccqVar2 = (cccq) objB2;
                                            if (!fdbq.f(cccqVar, cccqVar2)) {
                                                ekrw ekrwVarH2 = c.h();
                                                ekrwVarH2.X(eksq.a, obj3);
                                                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                                                ekrdVar2.X(cqnc.af, str5);
                                                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "createCertificateAndUploadKeyPackages", 131, str4)).q("No change in certificate, skip certificate regeneration");
                                                return fctx.a;
                                            }
                                            cctxVar2.a = str5;
                                            cctxVar2.k = (ccpn) ccplVar5;
                                            cctxVar2.b = cfreVar3;
                                            cctxVar2.c = null;
                                            cctxVar2.d = null;
                                            cctxVar2.g = 6;
                                            final String strM = ccil.m(3, ccilVar4.b);
                                            Object objD2 = ccilVar4.a.d(new fdap() { // from class: ccib
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj6) {
                                                    cchw cchwVar = (cchw) obj6;
                                                    cchwVar.getClass();
                                                    cchr cchrVar = (cchr) cchwVar.toBuilder();
                                                    cchrVar.getClass();
                                                    DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                                                    ccht cchtVar = ccht.a;
                                                    evub evubVar = cchwVar.b;
                                                    String str9 = strM;
                                                    if (evubVar.containsKey(str9)) {
                                                        cchtVar = (ccht) evubVar.get(str9);
                                                    }
                                                    cccq cccqVar3 = cccqVar2;
                                                    cchtVar.getClass();
                                                    cchs cchsVar = (cchs) cchtVar.toBuilder();
                                                    cchsVar.getClass();
                                                    cccqVar3.getClass();
                                                    cchsVar.copyOnWrite();
                                                    ccht cchtVar2 = (ccht) cchsVar.instance;
                                                    cchtVar2.h = cccqVar3;
                                                    cchtVar2.b |= 1;
                                                    cchy.b(str9, cchx.a(cchsVar), cchrVar);
                                                    return cchy.a(cchrVar);
                                                }
                                            }, cctxVar2);
                                            if (objD2 != obj5) {
                                                objD2 = fctx.a;
                                            }
                                            if (objD2 != obj5) {
                                                objD2 = fctx.a;
                                            }
                                            if (objD2 != obj5) {
                                                cfreVar4 = cfreVar3;
                                                ccplVar6 = ccplVar5;
                                                str6 = str5;
                                                cbumVarA = cbun.a(this.g, ccplVar6, false, 6);
                                                cctxVar2.a = str6;
                                                cctxVar2.k = (ccpn) ccplVar6;
                                                cctxVar2.b = cfreVar4;
                                                cctxVar2.g = 7;
                                                if (cbumVarA.s(cctxVar2) != obj5) {
                                                    cctxVar2.a = cfreVar4;
                                                    r2 = 0;
                                                    cctxVar2.k = null;
                                                    cctxVar2.b = null;
                                                    cctxVar2.g = 8;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    ekrw ekrwVarJ = c.j();
                                    ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                                    ekrd ekrdVar3 = (ekrd) ekrwVarJ;
                                    ekrdVar3.X(cqnc.af, str2);
                                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "createCertificateAndUploadKeyPackages", 107, "KeyPackageHandler.kt")).q("Failed to get certificate params, skipping cert generation");
                                    ccrj.d(this.j, str2, emey.RCS_MLS_PROVISIONING_KDS_CERTIFICATE_CHAIN_REQUEST_FAILURE, 4, null, null, null, 56);
                                    return fctx.a;
                                }
                            }
                        } else {
                            ekrw ekrwVarJ2 = c.j();
                            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                            ekrd ekrdVar4 = (ekrd) ekrwVarJ2;
                            ekrdVar4.X(cqnc.af, str2);
                            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "createCertificateAndUploadKeyPackages", 93, "KeyPackageHandler.kt")).q("KDS URL empty, skipping cert generation");
                            ccrj.d(this.j, str2, emey.RCS_MLS_PROVISIONING_KDS_CERTIFICATE_CHAIN_REQUEST_FAILURE, 7, null, null, null, 56);
                            return fctx.a;
                        }
                    }
                }
                return obj5;
            case 1:
                Instant instant7 = (Instant) cctxVar2.c;
                evqsVar2 = (evqs) cctxVar2.b;
                ccplVar2 = cctxVar2.k;
                String str9 = (String) cctxVar2.a;
                fctl.b(obj4);
                instant2 = instant7;
                str7 = str9;
                obj = obj4;
                cfre cfreVar52 = new cfre((String) obj);
                ccpn ccpnVar22 = (ccpn) ccplVar2;
                ccil ccilVarA2 = this.n.a(ccpnVar22.d(), 4);
                cctxVar2.a = str7;
                cctxVar2.k = ccpnVar22;
                cctxVar2.b = evqsVar2;
                cctxVar2.c = instant2;
                cctxVar2.d = cfreVar52;
                cctxVar2.h = ccilVarA2;
                cctxVar2.g = 2;
                objB = ccilVarA2.b(cctxVar2);
                if (objB != obj5) {
                }
                return obj5;
            case 2:
                ccilVar = cctxVar2.h;
                cfreVar = (cfre) cctxVar2.d;
                instant3 = (Instant) cctxVar2.c;
                evqsVar3 = (evqs) cctxVar2.b;
                ccpl ccplVar8 = cctxVar2.k;
                String str10 = (String) cctxVar2.a;
                fctl.b(obj4);
                str2 = str10;
                ccplVar3 = ccplVar8;
                cccvVar = (cccv) obj4;
                if (cccvVar == null) {
                    break;
                }
                ekrw ekrwVarJ22 = c.j();
                ekrwVarJ22.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar42 = (ekrd) ekrwVarJ22;
                ekrdVar42.X(cqnc.af, str2);
                ((ekrd) ekrdVar42.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "createCertificateAndUploadKeyPackages", 93, "KeyPackageHandler.kt")).q("KDS URL empty, skipping cert generation");
                ccrj.d(this.j, str2, emey.RCS_MLS_PROVISIONING_KDS_CERTIFICATE_CHAIN_REQUEST_FAILURE, 7, null, null, null, 56);
                return fctx.a;
            case 3:
                cccvVar2 = cctxVar2.i;
                ccilVar2 = cctxVar2.h;
                cfre cfreVar7 = (cfre) cctxVar2.d;
                Instant instant8 = (Instant) cctxVar2.c;
                evqs evqsVar4 = (evqs) cctxVar2.b;
                ccplVar3 = cctxVar2.k;
                str2 = (String) cctxVar2.a;
                fctl.b(obj4);
                cfreVar2 = cfreVar7;
                instant3 = instant8;
                evqsVar3 = evqsVar4;
                ccqvVar = (ccqv) obj4;
                if (ccqvVar == null) {
                }
                break;
            case 4:
                ccqv ccqvVar3 = cctxVar2.j;
                cccv cccvVar4 = cctxVar2.i;
                ccil ccilVar6 = cctxVar2.h;
                cfreVar2 = (cfre) cctxVar2.d;
                Instant instant9 = (Instant) cctxVar2.c;
                evqs evqsVar5 = (evqs) cctxVar2.b;
                ccpl ccplVar9 = cctxVar2.k;
                str3 = (String) cctxVar2.a;
                fctl.b(obj4);
                ccqvVar2 = ccqvVar3;
                ccilVar3 = ccilVar6;
                evqsVar3 = evqsVar5;
                ccplVar4 = ccplVar9;
                cccvVar3 = cccvVar4;
                instant4 = instant9;
                obj2 = obj4;
                ccqy ccqyVar2 = this.f;
                cccqVar = (cccq) obj2;
                cccvVar3.getClass();
                cctxVar2.a = str3;
                Instant instant62 = instant4;
                cctxVar2.k = (ccpn) ccplVar4;
                cctxVar2.b = cfreVar2;
                cctxVar2.c = ccilVar3;
                cctxVar2.d = cccqVar;
                cctxVar2.h = null;
                cctxVar2.i = null;
                cctxVar2.j = null;
                cctxVar2.g = 5;
                String str82 = str3;
                obj3 = "BugleE2eeMls";
                ccil ccilVar52 = ccilVar3;
                str4 = "KeyPackageHandler.kt";
                cfreVar3 = cfreVar2;
                objB2 = ccqyVar2.b(str82, cccvVar3, cfreVar3, evqsVar3, instant62, ccqvVar2, cctxVar2);
                if (objB2 != obj5) {
                }
                return obj5;
            case 5:
                cccq cccqVar3 = (cccq) cctxVar2.d;
                ccil ccilVar7 = (ccil) cctxVar2.c;
                cfre cfreVar8 = (cfre) cctxVar2.b;
                ccplVar5 = cctxVar2.k;
                str5 = (String) cctxVar2.a;
                fctl.b(obj4);
                obj3 = "BugleE2eeMls";
                ccilVar4 = ccilVar7;
                objB2 = obj4;
                cccqVar = cccqVar3;
                str4 = "KeyPackageHandler.kt";
                cfreVar3 = cfreVar8;
                cccqVar2 = (cccq) objB2;
                if (!fdbq.f(cccqVar, cccqVar2)) {
                }
                break;
            case 6:
                cfreVar4 = (cfre) cctxVar2.b;
                ccplVar6 = cctxVar2.k;
                str6 = (String) cctxVar2.a;
                fctl.b(obj4);
                cbumVarA = cbun.a(this.g, ccplVar6, false, 6);
                cctxVar2.a = str6;
                cctxVar2.k = (ccpn) ccplVar6;
                cctxVar2.b = cfreVar4;
                cctxVar2.g = 7;
                if (cbumVarA.s(cctxVar2) != obj5) {
                }
                return obj5;
            case 7:
                cfreVar4 = (cfre) cctxVar2.b;
                ccplVar6 = cctxVar2.k;
                str6 = (String) cctxVar2.a;
                fctl.b(obj4);
                cctxVar2.a = cfreVar4;
                r2 = 0;
                cctxVar2.k = null;
                cctxVar2.b = null;
                cctxVar2.g = 8;
                break;
            case 8:
                cfreVar4 = (cfre) cctxVar2.a;
                fctl.b(obj4);
                r2 = 0;
                auvw.k(this.e, r2, r2, new ccty(this, cfreVar4, r2), 3);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: epwq.a(epwo):epwp */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:118:0x0500 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:164:0x0296 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:168:0x0261 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:170:0x0261 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x057b: MOVE (r13 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY]) (LINE:1404), block:B:143:0x0579 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0330 A[Catch: all -> 0x054b, TRY_LEAVE, TryCatch #6 {all -> 0x054b, blocks: (B:99:0x0320, B:101:0x0330, B:47:0x018f, B:51:0x01bb, B:54:0x01c9, B:60:0x01d5, B:61:0x01e4, B:63:0x021d, B:65:0x0225, B:67:0x022c, B:69:0x023e, B:71:0x0244, B:73:0x024c, B:74:0x0261, B:76:0x0267, B:78:0x026f, B:79:0x0287, B:82:0x028e, B:84:0x0298, B:89:0x02b6, B:91:0x02c0, B:95:0x02d9, B:96:0x02df, B:92:0x02c7, B:93:0x02d6, B:85:0x02a6, B:86:0x02b1), top: B:155:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04ef A[Catch: all -> 0x0549, TryCatch #4 {all -> 0x0549, blocks: (B:107:0x03b3, B:113:0x03d8, B:115:0x04ef, B:117:0x04fd, B:119:0x0502, B:126:0x0520, B:120:0x0506, B:122:0x0514, B:124:0x0519, B:125:0x051c, B:134:0x0556, B:135:0x0565, B:95:0x02d9), top: B:146:0x02d9, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0506 A[Catch: all -> 0x0549, TryCatch #4 {all -> 0x0549, blocks: (B:107:0x03b3, B:113:0x03d8, B:115:0x04ef, B:117:0x04fd, B:119:0x0502, B:126:0x0520, B:120:0x0506, B:122:0x0514, B:124:0x0519, B:125:0x051c, B:134:0x0556, B:135:0x0565, B:95:0x02d9), top: B:146:0x02d9, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b6 A[Catch: all -> 0x054b, TryCatch #6 {all -> 0x054b, blocks: (B:99:0x0320, B:101:0x0330, B:47:0x018f, B:51:0x01bb, B:54:0x01c9, B:60:0x01d5, B:61:0x01e4, B:63:0x021d, B:65:0x0225, B:67:0x022c, B:69:0x023e, B:71:0x0244, B:73:0x024c, B:74:0x0261, B:76:0x0267, B:78:0x026f, B:79:0x0287, B:82:0x028e, B:84:0x0298, B:89:0x02b6, B:91:0x02c0, B:95:0x02d9, B:96:0x02df, B:92:0x02c7, B:93:0x02d6, B:85:0x02a6, B:86:0x02b1), top: B:155:0x018f }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0315  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v16, types: [ffxe, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v41, types: [eqam] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, ccil ccilVar, cfre cfreVar, fcxy fcxyVar) throws Throwable {
        cctz cctzVar;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        ccil ccilVar2;
        cfre cfreVar2;
        long epochSecond;
        Object obj;
        Object objC;
        cfre cfreVar3;
        Object obj2;
        ccil ccilVar3;
        String str9;
        long j;
        String str10;
        long j2;
        long j3;
        ccio ccioVar;
        Object objD;
        ccio ccioVar2;
        String str11;
        ccio ccioVar3;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        ?? ffxeVar;
        long j4;
        ?? EncodeToString;
        fdap fdapVar;
        int length;
        long j5;
        ArrayList arrayList;
        ?? r13;
        long j6;
        ffmw ffmwVar;
        String line;
        ffxf ffxfVar;
        String str17;
        String str18;
        String strA;
        Object objC2;
        String str19;
        long j7;
        ccio ccioVar4;
        SubjectPublicKeyInfo subjectPublicKeyInfo;
        String str20;
        long j8;
        long j9;
        String strTrim;
        int iIndexOf;
        String line2;
        String str21;
        ccio ccioVar5;
        long j10;
        ccio ccioVar6;
        SubjectPublicKeyInfo subjectPublicKeyInfo2;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        long j11;
        epzp epzpVarZinnia_SignatureSecretKeys_sign_without_label;
        ?? A;
        if (fcxyVar instanceof cctz) {
            cctzVar = (cctz) fcxyVar;
            int i = cctzVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                cctzVar.i = i - Integer.MIN_VALUE;
            } else {
                cctzVar = new cctz(this, fcxyVar);
            }
        }
        Object obj3 = cctzVar.g;
        fcyl fcylVar = fcyl.a;
        int i2 = cctzVar.i;
        try {
        } catch (Throwable th) {
            th = th;
            str2 = "com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler";
            str3 = "BugleE2eeMls";
            str5 = str4;
            str6 = "getParams";
        }
        if (i2 == 0) {
            str7 = "KeyPackageHandler.kt";
            fctl.b(obj3);
            if (((Boolean) this.l.b()).booleanValue()) {
                coha cohaVar = this.i;
                str8 = str;
                cctzVar.j = str8;
                ccilVar2 = ccilVar;
                cctzVar.a = ccilVar2;
                cctzVar.b = cfreVar;
                cctzVar.i = 1;
                Object objB = cohaVar.b(cctzVar);
                if (objB != fcylVar) {
                    obj = objB;
                    cfreVar2 = cfreVar;
                }
                return fcylVar;
            }
            str8 = str;
            ccilVar2 = ccilVar;
            cfreVar2 = cfreVar;
            epochSecond = this.i.a().getEpochSecond();
            cctzVar.j = str8;
            cctzVar.a = ccilVar2;
            cctzVar.b = cfreVar2;
            long j12 = epochSecond - 43200;
            cctzVar.d = j12;
            long j13 = 4320000 + epochSecond;
            cctzVar.e = j13;
            cctzVar.f = 2L;
            cctzVar.i = 2;
            objC = ccilVar2.c(cctzVar);
            if (objC != fcylVar) {
                cfreVar3 = cfreVar2;
                obj2 = objC;
                ccilVar3 = ccilVar2;
                str9 = "com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler";
                str3 = str8;
                j = 2;
                str10 = "getParams";
                j2 = j13;
                j3 = j12;
                obj2.getClass();
                ccioVar = (ccio) obj2;
                cctzVar.j = str3;
                cctzVar.a = cfreVar3;
                cctzVar.b = ccioVar;
                cctzVar.d = j3;
                cctzVar.e = j2;
                cctzVar.f = j;
                cctzVar.i = 3;
                objD = ccilVar3.d(cctzVar);
                if (objD != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 == 1) {
            obj = obj3;
            str7 = "KeyPackageHandler.kt";
            cfreVar2 = (cfre) cctzVar.b;
            ccil ccilVar4 = (ccil) cctzVar.a;
            String str27 = cctzVar.j;
            fctl.b(obj);
            ccilVar2 = ccilVar4;
            str8 = str27;
        } else {
            if (i2 == 2) {
                str7 = "KeyPackageHandler.kt";
                j = cctzVar.f;
                long j14 = cctzVar.e;
                long j15 = cctzVar.d;
                cfre cfreVar4 = (cfre) cctzVar.b;
                ccil ccilVar5 = (ccil) cctzVar.a;
                String str28 = cctzVar.j;
                fctl.b(obj3);
                cfreVar3 = cfreVar4;
                obj2 = obj3;
                str9 = "com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler";
                ccilVar3 = ccilVar5;
                str3 = str28;
                str10 = "getParams";
                j2 = j14;
                j3 = j15;
                try {
                    obj2.getClass();
                    ccioVar = (ccio) obj2;
                    cctzVar.j = str3;
                    cctzVar.a = cfreVar3;
                    cctzVar.b = ccioVar;
                    cctzVar.d = j3;
                    cctzVar.e = j2;
                    cctzVar.f = j;
                    cctzVar.i = 3;
                    objD = ccilVar3.d(cctzVar);
                } catch (Throwable th2) {
                    th = th2;
                    str3 = "BugleE2eeMls";
                    str11 = str10;
                    str5 = str7;
                    str2 = str9;
                    str6 = str11;
                    ekrw ekrwVarJ = c.j();
                    ekrwVarJ.X(eksq.a, str3);
                    ((ekrd) ((ekrd) ekrwVarJ).g(th).h(str2, str6, 227, str5)).q("Failed to get create certificate params for KDS");
                    return null;
                }
                if (objD != fcylVar) {
                    ccioVar2 = ccioVar;
                    objD.getClass();
                    ccioVar3 = (ccio) objD;
                    str12 = str10;
                    byte[] bArrI = ccioVar3.a.I();
                    bArrI.getClass();
                    str13 = "BugleE2eeMls";
                    ffxeVar = "-----BEGIN PUBLIC KEY-----";
                    j4 = j;
                    EncodeToString = Base64.getEncoder().encodeToString(bArrI);
                    EncodeToString.getClass();
                    fdapVar = new fdap() { // from class: fdhe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj4) {
                            CharSequence charSequence = (CharSequence) obj4;
                            charSequence.getClass();
                            return charSequence.toString();
                        }
                    };
                    fcwr.b(64, 64);
                    length = EncodeToString.length();
                    j5 = j2;
                    arrayList = new ArrayList((length / 64) + (length % 64 != 0 ? 0 : 1));
                    r13 = 0;
                    while (r13 >= 0) {
                        long j16 = j3;
                        int i3 = r13 + 64;
                        arrayList.add(fdapVar.invoke(EncodeToString.subSequence(r13, (i3 >= 0 || i3 > length) ? length : i3)));
                        r13 = i3;
                        j3 = j16;
                    }
                    j6 = j3;
                    ffmwVar = new ffmw(new StringReader("-----BEGIN PUBLIC KEY-----\n" + fcva.aF(arrayList, "\n", null, "\n", null, 58) + "-----END PUBLIC KEY-----"));
                    line = ffmwVar.readLine();
                    while (line != null) {
                        line = ffmwVar.readLine();
                    }
                    if (line == null) {
                        ffxfVar = null;
                        str18 = ffxeVar;
                        str17 = r13;
                        if (ffxfVar == null) {
                        }
                        strA.getClass();
                        SubjectPublicKeyInfo subjectPublicKeyInfo3 = (SubjectPublicKeyInfo) strA;
                        String str29 = cfreVar3.b;
                        str29.getClass();
                        String strV = a.v(str29, "tel:");
                        eiju eijuVarA = this.h.a(str29);
                        eijuVarA.getClass();
                        cctzVar.j = str3;
                        cctzVar.a = ccioVar2;
                        cctzVar.b = ccioVar3;
                        cctzVar.c = subjectPublicKeyInfo3;
                        cctzVar.k = strV;
                        cctzVar.d = j6;
                        cctzVar.e = j5;
                        cctzVar.f = j4;
                        cctzVar.i = 4;
                        objC2 = fdxs.c(eijuVarA, cctzVar);
                        if (objC2 != fcylVar) {
                        }
                    }
                    ekrw ekrwVarJ2 = c.j();
                    ekrwVarJ2.X(eksq.a, str3);
                    ((ekrd) ((ekrd) ekrwVarJ2).g(th).h(str2, str6, 227, str5)).q("Failed to get create certificate params for KDS");
                    return null;
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j17 = cctzVar.f;
                long j18 = cctzVar.e;
                str7 = "KeyPackageHandler.kt";
                long j19 = cctzVar.d;
                str20 = cctzVar.k;
                ?? r6 = cctzVar.c;
                ccio ccioVar7 = (ccio) cctzVar.b;
                ccio ccioVar8 = (ccio) cctzVar.a;
                String str30 = cctzVar.j;
                fctl.b(obj3);
                str12 = "getParams";
                str9 = "com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler";
                str13 = "BugleE2eeMls";
                str19 = str30;
                ccioVar4 = ccioVar7;
                j7 = j17;
                subjectPublicKeyInfo = r6;
                j8 = j19;
                ccioVar2 = ccioVar8;
                j9 = j18;
                String str31 = (String) obj3;
                if (((Boolean) this.m.b()).booleanValue()) {
                    str21 = str31;
                    ccioVar5 = ccioVar4;
                    j10 = j8;
                    ccioVar6 = ccioVar2;
                    subjectPublicKeyInfo2 = subjectPublicKeyInfo;
                    str22 = str7;
                    long j20 = j7;
                    str23 = str12;
                    str24 = str20;
                    str25 = str9;
                    str26 = str13;
                    j11 = j20;
                } else {
                    String strA2 = cccu.a(ccioVar4.a);
                    ekrw ekrwVarE = c.e();
                    ccio ccioVar9 = ccioVar2;
                    String str32 = str13;
                    try {
                        ekrwVarE.X(eksq.a, str32);
                        str13 = str32;
                        subjectPublicKeyInfo2 = subjectPublicKeyInfo;
                        String str33 = str7;
                        String str34 = str12;
                        str24 = str20;
                        String str35 = str9;
                        try {
                            ((ekrd) ekrwVarE.h(str35, str34, 178, str33)).D("TbsParticipantInfo params: accountId: [%s], subjectPublicKey(base64): [%s]", str31, strA2);
                            ccioVar5 = ccioVar4;
                            str26 = str13;
                            j11 = j7;
                            ccioVar6 = ccioVar9;
                            str21 = str31;
                            str23 = str34;
                            j10 = j8;
                            ccrj.d(this.j, str19, emey.RCS_MLS_PROVISIONING_KDS_CERTIFICATE_CHAIN_REQUEST, 0, null, null, "TbsParticipantInfo: accountId: [{" + str31 + "}], subjectPublicKey(base64): [{" + strA2 + "}], before: [{" + j8 + "}], after: [{" + j9 + "}], GOOGLE_VENDOR_ID: [{" + j7 + "}]", 28);
                            str25 = str35;
                            str22 = str33;
                        } catch (Throwable th3) {
                            th = th3;
                            str14 = str34;
                            str16 = str35;
                            str15 = str33;
                            str3 = str13;
                            str2 = str16;
                            str6 = str14;
                            str5 = str15;
                            ekrw ekrwVarJ22 = c.j();
                            ekrwVarJ22.X(eksq.a, str3);
                            ((ekrd) ((ekrd) ekrwVarJ22).g(th).h(str2, str6, 227, str5)).q("Failed to get create certificate params for KDS");
                            return null;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str11 = str12;
                        str3 = str32;
                        str5 = str7;
                        str2 = str9;
                        str6 = str11;
                        ekrw ekrwVarJ222 = c.j();
                        ekrwVarJ222.X(eksq.a, str3);
                        ((ekrd) ((ekrd) ekrwVarJ222).g(th).h(str2, str6, 227, str5)).q("Failed to get create certificate params for KDS");
                        return null;
                    }
                }
                ekrw ekrwVarE2 = c.e();
                ekrwVarE2.X(eksq.a, str26);
                long j21 = j11;
                ((ekrd) ekrwVarE2.h(str25, str23, 195, str22)).I("TbsParticipantInfo params: before: [%s], after: [%s], GOOGLE_VENDOR_ID: [%s]", new Long(j10), new Long(j9), new Long(j21));
                str21.getClass();
                X500Name x500Name = new X500Name(X500Name.a, new RDN[]{new RDN(X509ObjectIdentifiers.a, new DERPrintableString(str21))});
                Instant instantOfEpochSecond = Instant.ofEpochSecond(j10);
                instantOfEpochSecond.getClass();
                Instant instantOfEpochSecond2 = Instant.ofEpochSecond(j9);
                instantOfEpochSecond2.getClass();
                str24.getClass();
                subjectPublicKeyInfo2.getClass();
                ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector(5);
                aSN1EncodableVector.b(x500Name);
                aSN1EncodableVector.b(new ASN1Integer(j21));
                ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector(2);
                aSN1EncodableVector2.b(new Time(DesugarDate.from(instantOfEpochSecond)));
                aSN1EncodableVector2.b(new Time(DesugarDate.from(instantOfEpochSecond2)));
                aSN1EncodableVector.b(new DERSequence(aSN1EncodableVector2));
                aSN1EncodableVector.b(subjectPublicKeyInfo2);
                aSN1EncodableVector.b(new GeneralNames(new GeneralName(str24)));
                DERSequence dERSequence = new DERSequence(aSN1EncodableVector);
                int i4 = cbyh.e;
                ccio ccioVar10 = ccioVar6;
                evqs evqsVar = ccioVar10.b;
                evqs evqsVarX = evqs.x(dERSequence.s());
                epvr epvrVar = epvr.CIPHER_SUITE_P256_AES128;
                epvrVar.getClass();
                cbwp.a();
                epwo epwoVar = (epwo) epwp.a.createBuilder();
                epwoVar.getClass();
                epwq.b(epvrVar, epwoVar);
                epwq.c(evqsVar, epwoVar);
                epwp epwpVarA = epwq.a(epwoVar);
                eqar eqarVar = eqaq.a;
                byte[] byteArray = epwpVarA.toByteArray();
                byte[] bArrCopyOf = Arrays.copyOf(byteArray, byteArray.length);
                bArrCopyOf.getClass();
                byte[] bArrI2 = evqsVarX.I();
                bArrI2.getClass();
                byte[] bArrCopyOf2 = Arrays.copyOf(bArrI2, bArrI2.length);
                bArrCopyOf2.getClass();
                fcti fctiVarC = epzk.c(bArrCopyOf);
                Memory memory = (Memory) fctiVarC.a;
                eqau eqauVar = (eqau) fctiVarC.b;
                fcti fctiVarC2 = epzk.c(bArrCopyOf2);
                Memory memory2 = (Memory) fctiVarC2.a;
                epzpVarZinnia_SignatureSecretKeys_sign_without_label = eqaq.a.Zinnia_SignatureSecretKeys_sign_without_label(eqauVar, (eqau) fctiVarC2.b);
                if (epzpVarZinnia_SignatureSecretKeys_sign_without_label.isOk != 1) {
                    A = new eqam(epzpVarZinnia_SignatureSecretKeys_sign_without_label.union.ok);
                    A.a();
                    if (memory != null) {
                        memory.close();
                    }
                    if (memory2 != null) {
                        memory2.close();
                    }
                } else {
                    eqbs eqbsVar = new eqbs(epzpVarZinnia_SignatureSecretKeys_sign_without_label.union.err);
                    eqbsVar.b();
                    if (memory != null) {
                        memory.close();
                    }
                    if (memory2 != null) {
                        memory2.close();
                    }
                    A = fctl.a(eqbsVar);
                }
                fctl.b(A);
                byte[] bArrB = ((eqam) A).b();
                byte[] bArrCopyOf3 = Arrays.copyOf(bArrB, bArrB.length);
                bArrCopyOf3.getClass();
                return new ccqv(ccioVar5.a, evqs.x(bArrCopyOf3), ccioVar10.a, j10, j9);
            }
            str7 = "KeyPackageHandler.kt";
            j = cctzVar.f;
            long j22 = cctzVar.e;
            long j23 = cctzVar.d;
            ccioVar2 = (ccio) cctzVar.b;
            cfreVar3 = (cfre) cctzVar.a;
            String str36 = cctzVar.j;
            fctl.b(obj3);
            str3 = str36;
            objD = obj3;
            str9 = "com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler";
            str10 = "getParams";
            j2 = j22;
            j3 = j23;
            objD.getClass();
            ccioVar3 = (ccio) objD;
            str12 = str10;
            try {
                byte[] bArrI3 = ccioVar3.a.I();
                bArrI3.getClass();
                str13 = "BugleE2eeMls";
            } catch (Throwable th5) {
                th = th5;
                str3 = "BugleE2eeMls";
                str5 = str7;
                str2 = str9;
                str6 = str12;
            }
            try {
                ffxeVar = "-----BEGIN PUBLIC KEY-----";
                j4 = j;
                EncodeToString = Base64.getEncoder().encodeToString(bArrI3);
                EncodeToString.getClass();
                fdapVar = new fdap() { // from class: fdhe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        CharSequence charSequence = (CharSequence) obj4;
                        charSequence.getClass();
                        return charSequence.toString();
                    }
                };
                fcwr.b(64, 64);
                length = EncodeToString.length();
                j5 = j2;
                arrayList = new ArrayList((length / 64) + (length % 64 != 0 ? 0 : 1));
                r13 = 0;
                while (r13 >= 0 && r13 < length) {
                    long j162 = j3;
                    int i32 = r13 + 64;
                    arrayList.add(fdapVar.invoke(EncodeToString.subSequence(r13, (i32 >= 0 || i32 > length) ? length : i32)));
                    r13 = i32;
                    j3 = j162;
                }
                j6 = j3;
                ffmwVar = new ffmw(new StringReader("-----BEGIN PUBLIC KEY-----\n" + fcva.aF(arrayList, "\n", null, "\n", null, 58) + "-----END PUBLIC KEY-----"));
                line = ffmwVar.readLine();
                while (line != null && !line.startsWith("-----BEGIN ")) {
                    line = ffmwVar.readLine();
                }
                if (line == null && (iIndexOf = (strTrim = line.substring(11).trim()).indexOf(45)) > 0 && strTrim.endsWith("-----") && strTrim.length() - iIndexOf == 5) {
                    String strSubstring = strTrim.substring(0, iIndexOf);
                    String strA3 = a.a(strSubstring, "-----END ", "-----");
                    StringBuffer stringBuffer = new StringBuffer();
                    ArrayList arrayList2 = new ArrayList();
                    while (true) {
                        line2 = ffmwVar.readLine();
                        if (line2 == null) {
                            break;
                        }
                        int iIndexOf2 = line2.indexOf(58);
                        if (iIndexOf2 >= 0) {
                            r13 = 0;
                            ffxeVar = new ffxe(line2.substring(0, iIndexOf2), line2.substring(iIndexOf2 + 1).trim());
                            arrayList2.add(ffxeVar);
                        } else {
                            ffxeVar = line2.indexOf(strA3);
                            if (ffxeVar == 0) {
                                break;
                            }
                            stringBuffer.append(line2.trim());
                        }
                    }
                    if (line2 == null) {
                        throw new IOException(strA3.concat(" not found"));
                    }
                    ffxfVar = new ffxf(strSubstring, arrayList2, ffwv.a(stringBuffer.toString()));
                    str18 = ffxeVar;
                    str17 = r13;
                } else {
                    ffxfVar = null;
                    str18 = ffxeVar;
                    str17 = r13;
                }
                if (ffxfVar == null) {
                    String str37 = ffxfVar.b;
                    Object obj4 = ffmwVar.a.get(str37);
                    if (obj4 == null) {
                        throw new IOException("unrecognised object: ".concat(String.valueOf(str37)));
                    }
                    strA = ((ffxg) obj4).a(ffxfVar);
                } else {
                    strA = null;
                }
                try {
                    try {
                        strA.getClass();
                        SubjectPublicKeyInfo subjectPublicKeyInfo32 = (SubjectPublicKeyInfo) strA;
                        String str292 = cfreVar3.b;
                        str292.getClass();
                        String strV2 = a.v(str292, "tel:");
                        eiju eijuVarA2 = this.h.a(str292);
                        eijuVarA2.getClass();
                        cctzVar.j = str3;
                        cctzVar.a = ccioVar2;
                        cctzVar.b = ccioVar3;
                        cctzVar.c = subjectPublicKeyInfo32;
                        cctzVar.k = strV2;
                        cctzVar.d = j6;
                        cctzVar.e = j5;
                        cctzVar.f = j4;
                        cctzVar.i = 4;
                        objC2 = fdxs.c(eijuVarA2, cctzVar);
                        if (objC2 != fcylVar) {
                            return fcylVar;
                        }
                        str19 = str3;
                        j7 = j4;
                        ccioVar4 = ccioVar3;
                        obj3 = objC2;
                        subjectPublicKeyInfo = subjectPublicKeyInfo32;
                        str20 = strV2;
                        j8 = j6;
                        j9 = j5;
                        String str312 = (String) obj3;
                        if (((Boolean) this.m.b()).booleanValue()) {
                        }
                        ekrw ekrwVarE22 = c.e();
                        ekrwVarE22.X(eksq.a, str26);
                        long j212 = j11;
                        ((ekrd) ekrwVarE22.h(str25, str23, 195, str22)).I("TbsParticipantInfo params: before: [%s], after: [%s], GOOGLE_VENDOR_ID: [%s]", new Long(j10), new Long(j9), new Long(j212));
                        str21.getClass();
                        X500Name x500Name2 = new X500Name(X500Name.a, new RDN[]{new RDN(X509ObjectIdentifiers.a, new DERPrintableString(str21))});
                        Instant instantOfEpochSecond3 = Instant.ofEpochSecond(j10);
                        instantOfEpochSecond3.getClass();
                        Instant instantOfEpochSecond22 = Instant.ofEpochSecond(j9);
                        instantOfEpochSecond22.getClass();
                        str24.getClass();
                        subjectPublicKeyInfo2.getClass();
                        ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector(5);
                        aSN1EncodableVector3.b(x500Name2);
                        aSN1EncodableVector3.b(new ASN1Integer(j212));
                        ASN1EncodableVector aSN1EncodableVector22 = new ASN1EncodableVector(2);
                        aSN1EncodableVector22.b(new Time(DesugarDate.from(instantOfEpochSecond3)));
                        aSN1EncodableVector22.b(new Time(DesugarDate.from(instantOfEpochSecond22)));
                        aSN1EncodableVector3.b(new DERSequence(aSN1EncodableVector22));
                        aSN1EncodableVector3.b(subjectPublicKeyInfo2);
                        aSN1EncodableVector3.b(new GeneralNames(new GeneralName(str24)));
                        DERSequence dERSequence2 = new DERSequence(aSN1EncodableVector3);
                        int i42 = cbyh.e;
                        ccio ccioVar102 = ccioVar6;
                        evqs evqsVar2 = ccioVar102.b;
                        evqs evqsVarX2 = evqs.x(dERSequence2.s());
                        epvr epvrVar2 = epvr.CIPHER_SUITE_P256_AES128;
                        epvrVar2.getClass();
                        cbwp.a();
                        epwo epwoVar2 = (epwo) epwp.a.createBuilder();
                        epwoVar2.getClass();
                        epwq.b(epvrVar2, epwoVar2);
                        epwq.c(evqsVar2, epwoVar2);
                        epwp epwpVarA2 = epwq.a(epwoVar2);
                        eqar eqarVar2 = eqaq.a;
                        byte[] byteArray2 = epwpVarA2.toByteArray();
                        byte[] bArrCopyOf4 = Arrays.copyOf(byteArray2, byteArray2.length);
                        bArrCopyOf4.getClass();
                        byte[] bArrI22 = evqsVarX2.I();
                        bArrI22.getClass();
                        byte[] bArrCopyOf22 = Arrays.copyOf(bArrI22, bArrI22.length);
                        bArrCopyOf22.getClass();
                        fcti fctiVarC3 = epzk.c(bArrCopyOf4);
                        Memory memory3 = (Memory) fctiVarC3.a;
                        eqau eqauVar2 = (eqau) fctiVarC3.b;
                        fcti fctiVarC22 = epzk.c(bArrCopyOf22);
                        Memory memory22 = (Memory) fctiVarC22.a;
                        epzpVarZinnia_SignatureSecretKeys_sign_without_label = eqaq.a.Zinnia_SignatureSecretKeys_sign_without_label(eqauVar2, (eqau) fctiVarC22.b);
                        if (epzpVarZinnia_SignatureSecretKeys_sign_without_label.isOk != 1) {
                        }
                        fctl.b(A);
                        byte[] bArrB2 = ((eqam) A).b();
                        byte[] bArrCopyOf32 = Arrays.copyOf(bArrB2, bArrB2.length);
                        bArrCopyOf32.getClass();
                        return new ccqv(ccioVar5.a, evqs.x(bArrCopyOf32), ccioVar102.a, j10, j9);
                    } catch (ClassCastException e) {
                        throw new IllegalArgumentException("PEM Object is not a valid SubjectPublicKeyInfo.", e);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str2 = strA;
                    str6 = str18;
                    str5 = str17;
                }
            } catch (Throwable th7) {
                th = th7;
                str14 = str12;
                str15 = str7;
                str16 = str9;
                str3 = str13;
                str2 = str16;
                str6 = str14;
                str5 = str15;
                ekrw ekrwVarJ2222 = c.j();
                ekrwVarJ2222.X(eksq.a, str3);
                ((ekrd) ((ekrd) ekrwVarJ2222).g(th).h(str2, str6, 227, str5)).q("Failed to get create certificate params for KDS");
                return null;
            }
        }
        epochSecond = ((Instant) obj).getEpochSecond();
        cctzVar.j = str8;
        cctzVar.a = ccilVar2;
        cctzVar.b = cfreVar2;
        long j122 = epochSecond - 43200;
        cctzVar.d = j122;
        long j132 = 4320000 + epochSecond;
        cctzVar.e = j132;
        cctzVar.f = 2L;
        cctzVar.i = 2;
        objC = ccilVar2.c(cctzVar);
        if (objC != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ccpl ccplVar, fcxy fcxyVar) throws Throwable {
        ccub ccubVar;
        if (fcxyVar instanceof ccub) {
            ccubVar = (ccub) fcxyVar;
            int i = ccubVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccubVar.c = i - Integer.MIN_VALUE;
            } else {
                ccubVar = new ccub(this, fcxyVar);
            }
        }
        Object objA = ccubVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccubVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            ccua ccuaVar = new ccua(null, this, ccplVar);
            ccubVar.c = 1;
            objA = fdin.a(fcyhVarA, ccuaVar, ccubVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0209, code lost:
    
        if (r1 != r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d3 A[PHI: r1 r2
      0x01d3: PHI (r1v35 ccil) = (r1v31 ccil), (r1v43 ccil) binds: [B:45:0x01d1, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]
      0x01d3: PHI (r2v35 java.lang.String) = (r2v33 java.lang.String), (r2v41 java.lang.String) binds: [B:45:0x01d1, B:13:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ccpl ccplVar, String str, fcxy fcxyVar) throws Throwable {
        ccuc ccucVar;
        String str2;
        ccil ccilVar;
        cccv cccvVar;
        ccpl ccplVar2;
        cccv cccvVar2;
        String str3;
        ccil ccilVar2;
        ccpl ccplVar3;
        String str4;
        ccfx ccfxVar;
        Object objC;
        cccv cccvVar3;
        ccil ccilVar3;
        cfre cfreVar;
        ccqy ccqyVar;
        String str5;
        List list;
        ccfw ccfwVar;
        String str6;
        Object objD;
        ccpl ccplVar4 = ccplVar;
        if (fcxyVar instanceof ccuc) {
            ccucVar = (ccuc) fcxyVar;
            int i = ccucVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccucVar.g = i - Integer.MIN_VALUE;
            } else {
                ccucVar = new ccuc(this, fcxyVar);
            }
        }
        ccuc ccucVar2 = ccucVar;
        Object objA = ccucVar2.e;
        fcyl fcylVar = fcyl.a;
        switch (ccucVar2.g) {
            case 0:
                fctl.b(objA);
                ccil ccilVarA = this.n.a(((ccpn) ccplVar4).d(), 4);
                ccucVar2.a = ccplVar4;
                str2 = str;
                ccucVar2.b = str2;
                ccucVar2.c = ccilVarA;
                ccucVar2.g = 1;
                Object objB = ccilVarA.b(ccucVar2);
                if (objB != fcylVar) {
                    ccilVar = ccilVarA;
                    objA = objB;
                    cccvVar = (cccv) objA;
                    if (cccvVar != null) {
                        ekrw ekrwVarJ = c.j();
                        ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "uploadKeyPackages", 236, "KeyPackageHandler.kt")).q("Skipping key package upload, kdsHostAndPort is missing");
                        return fctx.a;
                    }
                    ccucVar2.a = ccplVar4;
                    ccucVar2.b = str2;
                    ccucVar2.c = ccilVar;
                    ccucVar2.d = cccvVar;
                    ccucVar2.g = 2;
                    Object objA2 = ccilVar.a(ccucVar2);
                    if (objA2 != fcylVar) {
                        ccplVar2 = ccplVar4;
                        cccvVar2 = cccvVar;
                        objA = objA2;
                        ccil ccilVar4 = ccilVar;
                        str3 = str2;
                        ccilVar2 = ccilVar4;
                        if (objA != null) {
                            ekrw ekrwVarJ2 = c.j();
                            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "uploadKeyPackages", 240, "KeyPackageHandler.kt")).q("Skipping key package upload, certificate chain is null");
                            return fctx.a;
                        }
                        ccucVar2.a = ccplVar2;
                        ccucVar2.b = str3;
                        ccucVar2.c = ccilVar2;
                        ccucVar2.d = cccvVar2;
                        ccucVar2.g = 3;
                        objA = ccilVar2.a(ccucVar2);
                        if (objA != fcylVar) {
                            ccpl ccplVar5 = ccplVar2;
                            String str7 = str3;
                            objA.getClass();
                            if ((((cccq) objA).b & 1) != 0) {
                                ekrw ekrwVarJ3 = c.j();
                                ekrwVarJ3.X(eksq.a, "BugleE2eeMls");
                                ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "uploadKeyPackages", 244, "KeyPackageHandler.kt")).q("Skipping key package upload, certificate is missing leaf node");
                                return fctx.a;
                            }
                            ekrw ekrwVarH = c.h();
                            ekrwVarH.X(eksq.a, "BugleE2eeMls");
                            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "uploadKeyPackages", 248, "KeyPackageHandler.kt")).q("Uploading key packages starts.");
                            cbum cbumVarA = cbun.a(this.g, ccplVar5, false, 6);
                            int iLongValue = (int) ((Number) this.k.b()).longValue();
                            ccucVar2.a = ccplVar5;
                            ccucVar2.b = str7;
                            ccucVar2.c = ccilVar2;
                            ccucVar2.d = cccvVar2;
                            ccucVar2.g = 4;
                            objA = cbumVarA.i(iLongValue, enba.UNKNOWN_OPERATION, ccucVar2);
                            if (objA != fcylVar) {
                                ccplVar3 = ccplVar5;
                                str4 = str7;
                                ccfxVar = (ccfx) objA;
                                ccucVar2.a = str4;
                                ccucVar2.b = ccilVar2;
                                ccucVar2.c = cccvVar2;
                                ccucVar2.d = ccfxVar;
                                ccucVar2.g = 5;
                                objC = ccplVar3.c();
                                if (objC != fcylVar) {
                                    cccvVar3 = cccvVar2;
                                    ccilVar3 = ccilVar2;
                                    cfreVar = new cfre((String) objC);
                                    ccqyVar = this.f;
                                    ccucVar2.a = ccilVar3;
                                    ccucVar2.b = null;
                                    ccucVar2.c = null;
                                    ccucVar2.d = null;
                                    ccucVar2.g = 6;
                                    str5 = str4;
                                    list = ccfxVar.a;
                                    ccfwVar = ccfxVar.b;
                                    str6 = "KeyPackageHandler.kt";
                                    if (ccqyVar.c(str5, cccvVar3, cfreVar, list, ccfwVar, ccucVar2) != fcylVar) {
                                        ekrw ekrwVarH2 = c.h();
                                        ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                                        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "uploadKeyPackages", 263, str6)).q("Updating the local state.");
                                        ccucVar2.a = null;
                                        ccucVar2.g = 7;
                                        final String strM = ccil.m(3, ccilVar3.b);
                                        objD = ccilVar3.a.d(new fdap() { // from class: ccid
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj) {
                                                cchw cchwVar = (cchw) obj;
                                                cchwVar.getClass();
                                                cchr cchrVar = (cchr) cchwVar.toBuilder();
                                                cchrVar.getClass();
                                                DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                                                ccht cchtVar = ccht.a;
                                                evub evubVar = cchwVar.b;
                                                String str8 = strM;
                                                if (evubVar.containsKey(str8)) {
                                                    cchtVar = (ccht) evubVar.get(str8);
                                                }
                                                cchtVar.getClass();
                                                cchs cchsVar = (cchs) cchtVar.toBuilder();
                                                cchsVar.getClass();
                                                cchsVar.copyOnWrite();
                                                ((ccht) cchsVar.instance).c = 1;
                                                cchy.b(str8, cchx.a(cchsVar), cchrVar);
                                                return cchy.a(cchrVar);
                                            }
                                        }, ccucVar2);
                                        if (objD != fcylVar) {
                                            objD = fctx.a;
                                        }
                                        if (objD != fcylVar) {
                                            objD = fctx.a;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                ccil ccilVar5 = (ccil) ccucVar2.c;
                str2 = (String) ccucVar2.b;
                ccpl ccplVar6 = (ccpl) ccucVar2.a;
                fctl.b(objA);
                ccilVar = ccilVar5;
                ccplVar4 = ccplVar6;
                cccvVar = (cccv) objA;
                if (cccvVar != null) {
                }
                break;
            case 2:
                cccvVar2 = (cccv) ccucVar2.d;
                ccilVar2 = (ccil) ccucVar2.c;
                str3 = (String) ccucVar2.b;
                ccplVar2 = (ccpl) ccucVar2.a;
                fctl.b(objA);
                if (objA != null) {
                }
                break;
            case 3:
                cccvVar2 = (cccv) ccucVar2.d;
                ccilVar2 = (ccil) ccucVar2.c;
                str3 = (String) ccucVar2.b;
                ccplVar2 = (ccpl) ccucVar2.a;
                fctl.b(objA);
                ccpl ccplVar52 = ccplVar2;
                String str72 = str3;
                objA.getClass();
                if ((((cccq) objA).b & 1) != 0) {
                }
                break;
            case 4:
                cccvVar2 = (cccv) ccucVar2.d;
                ccilVar2 = (ccil) ccucVar2.c;
                String str8 = (String) ccucVar2.b;
                ccpl ccplVar7 = (ccpl) ccucVar2.a;
                fctl.b(objA);
                ccplVar3 = ccplVar7;
                str4 = str8;
                ccfxVar = (ccfx) objA;
                ccucVar2.a = str4;
                ccucVar2.b = ccilVar2;
                ccucVar2.c = cccvVar2;
                ccucVar2.d = ccfxVar;
                ccucVar2.g = 5;
                objC = ccplVar3.c();
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 5:
                ccfx ccfxVar2 = (ccfx) ccucVar2.d;
                cccv cccvVar4 = (cccv) ccucVar2.c;
                ccil ccilVar6 = (ccil) ccucVar2.b;
                str4 = (String) ccucVar2.a;
                fctl.b(objA);
                objC = objA;
                ccfxVar = ccfxVar2;
                ccilVar3 = ccilVar6;
                cccvVar3 = cccvVar4;
                cfreVar = new cfre((String) objC);
                ccqyVar = this.f;
                ccucVar2.a = ccilVar3;
                ccucVar2.b = null;
                ccucVar2.c = null;
                ccucVar2.d = null;
                ccucVar2.g = 6;
                str5 = str4;
                list = ccfxVar.a;
                ccfwVar = ccfxVar.b;
                str6 = "KeyPackageHandler.kt";
                if (ccqyVar.c(str5, cccvVar3, cfreVar, list, ccfwVar, ccucVar2) != fcylVar) {
                }
                return fcylVar;
            case 6:
                ccilVar3 = (ccil) ccucVar2.a;
                fctl.b(objA);
                str6 = "KeyPackageHandler.kt";
                ekrw ekrwVarH22 = c.h();
                ekrwVarH22.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/KeyPackageHandler", "uploadKeyPackages", 263, str6)).q("Updating the local state.");
                ccucVar2.a = null;
                ccucVar2.g = 7;
                final String strM2 = ccil.m(3, ccilVar3.b);
                objD = ccilVar3.a.d(new fdap() { // from class: ccid
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        cchw cchwVar = (cchw) obj;
                        cchwVar.getClass();
                        cchr cchrVar = (cchr) cchwVar.toBuilder();
                        cchrVar.getClass();
                        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                        ccht cchtVar = ccht.a;
                        evub evubVar = cchwVar.b;
                        String str82 = strM2;
                        if (evubVar.containsKey(str82)) {
                            cchtVar = (ccht) evubVar.get(str82);
                        }
                        cchtVar.getClass();
                        cchs cchsVar = (cchs) cchtVar.toBuilder();
                        cchsVar.getClass();
                        cchsVar.copyOnWrite();
                        ((ccht) cchsVar.instance).c = 1;
                        cchy.b(str82, cchx.a(cchsVar), cchrVar);
                        return cchy.a(cchrVar);
                    }
                }, ccucVar2);
                if (objD != fcylVar) {
                }
                if (objD != fcylVar) {
                }
                break;
            case 7:
                fctl.b(objA);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
