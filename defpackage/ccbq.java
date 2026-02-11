package defpackage;

import android.os.Bundle;
import com.google.android.rcs.client.messaging.data.AutoValue_ContentType;
import com.google.android.rcs.client.messaging.data.AutoValue_FileTransferInformation;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.FileInformation;
import com.google.android.rcs.client.messaging.data.FileTransferInformation;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccbq implements ccbo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/DecryptedMessageProcessor");
    private final atzx b;
    private final atak c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccbq(atzx atzxVar, atak atakVar) {
        atakVar.getClass();
        this.b = atzxVar;
        this.c = atakVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x0046 */
    /* JADX DEBUG: Type inference failed for r15v1. Raw type applied. Possible types: E */
    /* JADX DEBUG: Type inference failed for r5v44. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r5v7. Raw type applied. Possible types: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0389 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:55:0x01a0, B:63:0x01fc, B:65:0x0200, B:66:0x0202, B:68:0x021e, B:70:0x0236, B:72:0x0266, B:76:0x0285, B:80:0x028d, B:81:0x0299, B:82:0x029a, B:84:0x02ab, B:86:0x02b8, B:87:0x02ba, B:89:0x02c3, B:90:0x02c5, B:92:0x02dd, B:94:0x02ef, B:95:0x02f1, B:96:0x0301, B:100:0x0333, B:102:0x0389, B:103:0x038b, B:97:0x031f, B:98:0x0326, B:99:0x0327, B:58:0x01ed, B:59:0x01f4), top: B:141:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0402 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0200 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:55:0x01a0, B:63:0x01fc, B:65:0x0200, B:66:0x0202, B:68:0x021e, B:70:0x0236, B:72:0x0266, B:76:0x0285, B:80:0x028d, B:81:0x0299, B:82:0x029a, B:84:0x02ab, B:86:0x02b8, B:87:0x02ba, B:89:0x02c3, B:90:0x02c5, B:92:0x02dd, B:94:0x02ef, B:95:0x02f1, B:96:0x0301, B:100:0x0333, B:102:0x0389, B:103:0x038b, B:97:0x031f, B:98:0x0326, B:99:0x0327, B:58:0x01ed, B:59:0x01f4), top: B:141:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x021e A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:55:0x01a0, B:63:0x01fc, B:65:0x0200, B:66:0x0202, B:68:0x021e, B:70:0x0236, B:72:0x0266, B:76:0x0285, B:80:0x028d, B:81:0x0299, B:82:0x029a, B:84:0x02ab, B:86:0x02b8, B:87:0x02ba, B:89:0x02c3, B:90:0x02c5, B:92:0x02dd, B:94:0x02ef, B:95:0x02f1, B:96:0x0301, B:100:0x0333, B:102:0x0389, B:103:0x038b, B:97:0x031f, B:98:0x0326, B:99:0x0327, B:58:0x01ed, B:59:0x01f4), top: B:141:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0236 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:55:0x01a0, B:63:0x01fc, B:65:0x0200, B:66:0x0202, B:68:0x021e, B:70:0x0236, B:72:0x0266, B:76:0x0285, B:80:0x028d, B:81:0x0299, B:82:0x029a, B:84:0x02ab, B:86:0x02b8, B:87:0x02ba, B:89:0x02c3, B:90:0x02c5, B:92:0x02dd, B:94:0x02ef, B:95:0x02f1, B:96:0x0301, B:100:0x0333, B:102:0x0389, B:103:0x038b, B:97:0x031f, B:98:0x0326, B:99:0x0327, B:58:0x01ed, B:59:0x01f4), top: B:141:0x01a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0327 A[Catch: all -> 0x0403, TryCatch #1 {all -> 0x0403, blocks: (B:55:0x01a0, B:63:0x01fc, B:65:0x0200, B:66:0x0202, B:68:0x021e, B:70:0x0236, B:72:0x0266, B:76:0x0285, B:80:0x028d, B:81:0x0299, B:82:0x029a, B:84:0x02ab, B:86:0x02b8, B:87:0x02ba, B:89:0x02c3, B:90:0x02c5, B:92:0x02dd, B:94:0x02ef, B:95:0x02f1, B:96:0x0301, B:100:0x0333, B:102:0x0389, B:103:0x038b, B:97:0x031f, B:98:0x0326, B:99:0x0327, B:58:0x01ed, B:59:0x01f4), top: B:141:0x01a0 }] */
    /* JADX WARN: Type inference failed for: r5v0, types: [fcyl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // defpackage.ccbo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) throws Throwable {
        ccbp ccbpVar;
        eyga eygaVarC;
        boolean z;
        eieu eieuVar;
        eyga eygaVar;
        basd basdVarA;
        atys atysVarD;
        elpg elpgVar;
        cbwd cbwdVar2;
        eieu eieuVar2;
        Object objC;
        Object obj;
        aubt aubtVar;
        ccam ccamVar;
        if (fcxyVar instanceof ccbp) {
            ccbpVar = (ccbp) fcxyVar;
            int i = ccbpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbpVar.c = i - Integer.MIN_VALUE;
            } else {
                ccbpVar = new ccbp(this, fcxyVar);
            }
        }
        Object obj2 = ccbpVar.a;
        ?? r5 = fcyl.a;
        int i2 = ccbpVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                if (!eicg.b(ccbpVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieu eieuVarH = eiiy.h("DecryptedMessageProcessor.process");
                try {
                    evqs evqsVar = (epunVar.c == 2 ? (eprr) epunVar.d : eprr.a).b;
                    evqsVar.getClass();
                    try {
                        efgw efgwVarA = efhe.a(new ccct(evqsVar).a.I());
                        ekgb ekgbVarG = efgwVarA.g();
                        ekgbVarG.getClass();
                        if (ekgbVarG.isEmpty()) {
                            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
                            eyfyVar.getClass();
                            eygaVarC = eygb.b(eyfyVar);
                        } else {
                            civc civcVarA = civc.a();
                            ekqh it = ekgbVarG.iterator();
                            while (it.hasNext()) {
                                efhb efhbVar = (efhb) it.next();
                                civcVarA.d(efhbVar.b(), efhbVar.a(), efhbVar.c());
                            }
                            eygaVarC = civcVarA.c();
                            eygaVarC.getClass();
                        }
                        efgz efgzVar = ((efgn) efgwVarA).c;
                        Optional optionalG = efgzVar.g();
                        if (optionalG.isEmpty()) {
                            throw new IllegalArgumentException("Content-Type header not found in CPIM message.");
                        }
                        ContentType contentTypeE = ContentType.e((String) optionalG.get());
                        aubx aubxVar = aubx.a;
                        aubv aubvVar = (aubv) aubxVar.createBuilder();
                        aubvVar.getClass();
                        String str = ((AutoValue_ContentType) contentTypeE).a;
                        str.getClass();
                        aubz.c(str, aubvVar);
                        String str2 = ((AutoValue_ContentType) contentTypeE).b;
                        str2.getClass();
                        aubz.b(str2, aubvVar);
                        DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((aubx) aubvVar.instance).e)).getClass();
                        ekgp ekgpVar = ((AutoValue_ContentType) contentTypeE).c;
                        ekgpVar.getClass();
                        aubvVar.a(ekgpVar);
                        ccim ccimVar = new ccim(((efgp) efgzVar).a, aubz.a(aubvVar), eygaVarC);
                        aubs aubsVar = (aubs) aubt.a.createBuilder();
                        aubsVar.getClass();
                        aubx aubxVar2 = ccimVar.b;
                        aubu.c(aubxVar2, aubsVar);
                        evqs evqsVar2 = ccimVar.a;
                        aubu.b(evqsVar2, aubsVar);
                        aubt aubtVarA = aubu.a(aubsVar);
                        aufh aufhVar = cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b;
                        aufhVar.getClass();
                        if (aufhVar.m.size() == 1) {
                            aubx aubxVar3 = ((aubt) aufhVar.m.get(0)).c;
                            if (aubxVar3 == null) {
                                aubxVar3 = aubxVar;
                            }
                            aubxVar3.getClass();
                            ContentType contentType = efne.b;
                            contentType.getClass();
                            if (auby.h(aubxVar3, contentType)) {
                                z = auby.g(aubxVar2, cche.c);
                                if (z) {
                                    eieuVar = eieuVarH;
                                } else {
                                    try {
                                        basd basdVarA2 = basd.a(aufhVar.j);
                                        ekrw ekrwVarE = a.e();
                                        ekrwVarE.X(eksq.a, "BugleE2eeMls");
                                        ekrd ekrdVar = (ekrd) ekrwVarE;
                                        ekrdVar.X(cqnc.f, basdVarA2);
                                        eieuVar = eieuVarH;
                                        try {
                                            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/DecryptedMessageProcessor", "persistMlsFileInformation", 194, "DecryptedMessageProcessor.kt")).q("Decrypted MLS file");
                                            epwa epwaVar = (epwa) evsn.parseFrom(epwa.a, evqsVar2);
                                            epwaVar.getClass();
                                            String[] strArr = bpio.a;
                                            bpga bpgaVar = new bpga();
                                            bpgaVar.k(epwaVar);
                                            bpgaVar.r(basdVarA2);
                                            bpfv bpfvVarA = bpgaVar.a();
                                            final dqsy dqsyVarB = bpio.b();
                                            long jB = dqru.b(bpio.b(), "etouffee_rcs_metadata", bpfvVarA, new Function() { // from class: bpfq
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                /* renamed from: andThen */
                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                    return Function$CC.$default$andThen(this, function);
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Function
                                                public final Object apply(Object obj3) {
                                                    return Long.valueOf(dqsyVarB.Q("etouffee_rcs_metadata", (dqst) obj3, 5));
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Function compose(Function function) {
                                                    return Function$CC.$default$compose(this, function);
                                                }
                                            }, new Consumer() { // from class: bpfr
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.util.function.Consumer
                                                /* renamed from: accept */
                                                public final void z(Object obj3) {
                                                }

                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                    return Consumer$CC.$default$andThen(this, consumer);
                                                }
                                            });
                                            Long.valueOf(jB).getClass();
                                            if (jB == -1) {
                                                throw new IllegalStateException("Failure when inserting MLS File Transfer XML Metadata (ft-xml) row to the DB.");
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            r5 = eieuVar;
                                            Throwable th2 = th;
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                fczl.a(r5, th2);
                                                throw th3;
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        eieuVar = eieuVarH;
                                    }
                                }
                                eygaVar = aufhVar.l;
                                if (eygaVar == null) {
                                    eygaVar = eyga.a;
                                }
                                eygaVar.getClass();
                                basdVarA = cccz.a(eygaVar);
                                aufj aufjVarA = aufi.a((aufe) aufhVar.toBuilder());
                                aufjVarA.c(ccimVar.c);
                                if (basdVarA.k()) {
                                    String str3 = basdVarA.b;
                                    str3.getClass();
                                    aufe aufeVar = aufjVarA.a;
                                    aufeVar.copyOnWrite();
                                    aufh aufhVar2 = (aufh) aufeVar.instance;
                                    aufhVar2.c |= 16384;
                                    aufhVar2.r = str3;
                                }
                                if (z) {
                                    aufjVarA.b();
                                    aufjVarA.h();
                                    aufjVarA.b();
                                    aufjVarA.g(aubtVarA);
                                } else {
                                    epwa epwaVar2 = (epwa) evsn.parseFrom(epwa.a, evqsVar2);
                                    epwaVar2.getClass();
                                    aubt aubtVar2 = (aubt) fcva.X(aufjVarA.b());
                                    atak atakVar = this.c;
                                    Object objFM = atakVar.fH().fM(aubtVar2);
                                    objFM.getClass();
                                    efnd efndVar = (efnd) objFM;
                                    if (!efndVar.a().g(efne.b)) {
                                        ekrw ekrwVarI = a.i();
                                        ekrwVarI.X(eksq.a, "BugleE2eeMls");
                                        ekrd ekrdVar2 = (ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/DecryptedMessageProcessor", "replaceFileInfo", 155, "DecryptedMessageProcessor.kt");
                                        aubx aubxVar4 = aubtVar2.c;
                                        ekrdVar2.D("Incoming message is not a file transfer. content.type=%s, content.subtype=", (aubxVar4 == null ? aubxVar : aubxVar4).c, (aubxVar4 == null ? aubxVar : aubxVar4).d);
                                        throw new IllegalStateException("Expected file transfer XML");
                                    }
                                    ContentType contentType2 = efnf.a;
                                    FileTransferInformation fileTransferInformationC = efnf.c(efndVar);
                                    efho efhoVar = new efho(fileTransferInformationC);
                                    if ((epwaVar2.b & 1) == 0) {
                                        throw new IllegalArgumentException("Incoming MLS file transfer is missing file information");
                                    }
                                    efir efirVarC = ((AutoValue_FileTransferInformation) fileTransferInformationC).a.c();
                                    epwc epwcVar = epwaVar2.c;
                                    if (epwcVar == null) {
                                        epwcVar = epwc.a;
                                    }
                                    efirVarC.e(epwcVar.c);
                                    epwc epwcVar2 = epwaVar2.c;
                                    if (epwcVar2 == null) {
                                        epwcVar2 = epwc.a;
                                    }
                                    efirVarC.c(ContentType.e(epwcVar2.d));
                                    efhoVar.c(efirVarC.i());
                                    if ((epwaVar2.b & 2) != 0) {
                                        efir efirVarC2 = ((FileInformation) ((AutoValue_FileTransferInformation) fileTransferInformationC).b.get()).c();
                                        epwc epwcVar3 = epwaVar2.d;
                                        if (epwcVar3 == null) {
                                            epwcVar3 = epwc.a;
                                        }
                                        efirVarC2.c(ContentType.e(epwcVar3.d));
                                        efhoVar.e(efirVarC2.i());
                                    }
                                    Object objFM2 = atakVar.fM(efnf.d(efhoVar.a()));
                                    objFM2.getClass();
                                    aufjVarA.b();
                                    aufjVarA.h();
                                    aufjVarA.b();
                                    aufjVarA.g((aubt) objFM2);
                                }
                                aufh aufhVarA = aufjVarA.a();
                                atyr atyrVarC = atys.c();
                                atyrVarC.c(aufhVarA);
                                atysVarD = atyrVarC.d();
                                ekrw ekrwVarH = a.h();
                                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                                ekrd ekrdVar3 = (ekrd) ekrwVarH;
                                ekrz ekrzVar = cqnc.e;
                                aufh aufhVar3 = ((atuy) atysVarD).a;
                                ekrdVar3.X(ekrzVar, aufhVar3.j);
                                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/DecryptedMessageProcessor", "process", 81, "DecryptedMessageProcessor.kt")).q("Decrypted the MLS message.");
                                String strE = epunVar.f.E();
                                Bundle bundle = new Bundle();
                                bundle.putString("chat.extra.wrappingContentType", auby.j(cche.a));
                                bundle.putString("mls_group_id", strE);
                                elpgVar = aufhVar3.o;
                                if (elpgVar == null) {
                                    elpgVar = elpg.b;
                                }
                                bundle.putByteArray("chat.extra.logData", elpgVar.toByteArray());
                                eiju eijuVarC = this.b.c(atysVarD, bundle);
                                cbwdVar2 = cbwdVar;
                                ccbpVar.d = cbwdVar2;
                                eieuVar2 = eieuVar;
                                ccbpVar.f = eieuVar2;
                                ccbpVar.e = aubtVarA;
                                ccbpVar.g = (atuy) atysVarD;
                                ccbpVar.c = 1;
                                objC = fdxs.c(eijuVarC, ccbpVar);
                                if (objC != r5) {
                                    return r5;
                                }
                                obj = objC;
                                aubtVar = aubtVarA;
                            }
                        }
                        if (z) {
                        }
                        eygaVar = aufhVar.l;
                        if (eygaVar == null) {
                        }
                        eygaVar.getClass();
                        basdVarA = cccz.a(eygaVar);
                        aufj aufjVarA2 = aufi.a((aufe) aufhVar.toBuilder());
                        aufjVarA2.c(ccimVar.c);
                        if (basdVarA.k()) {
                        }
                        if (z) {
                        }
                        aufh aufhVarA2 = aufjVarA2.a();
                        atyr atyrVarC2 = atys.c();
                        atyrVarC2.c(aufhVarA2);
                        atysVarD = atyrVarC2.d();
                        ekrw ekrwVarH2 = a.h();
                        ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                        ekrd ekrdVar32 = (ekrd) ekrwVarH2;
                        ekrz ekrzVar2 = cqnc.e;
                        aufh aufhVar32 = ((atuy) atysVarD).a;
                        ekrdVar32.X(ekrzVar2, aufhVar32.j);
                        ((ekrd) ekrdVar32.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/DecryptedMessageProcessor", "process", 81, "DecryptedMessageProcessor.kt")).q("Decrypted the MLS message.");
                        String strE2 = epunVar.f.E();
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("chat.extra.wrappingContentType", auby.j(cche.a));
                        bundle2.putString("mls_group_id", strE2);
                        elpgVar = aufhVar32.o;
                        if (elpgVar == null) {
                        }
                        bundle2.putByteArray("chat.extra.logData", elpgVar.toByteArray());
                        eiju eijuVarC2 = this.b.c(atysVarD, bundle2);
                        cbwdVar2 = cbwdVar;
                        ccbpVar.d = cbwdVar2;
                        eieuVar2 = eieuVar;
                        ccbpVar.f = eieuVar2;
                        ccbpVar.e = aubtVarA;
                        ccbpVar.g = (atuy) atysVarD;
                        ccbpVar.c = 1;
                        objC = fdxs.c(eijuVarC2, ccbpVar);
                        if (objC != r5) {
                        }
                    } catch (IOException e) {
                        throw new IOException("Failed to parse CPIM message, likely due to an invalid format.", e);
                    }
                } catch (Throwable th5) {
                    th = th5;
                    r5 = eieuVarH;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atysVarD = ccbpVar.g;
                aubtVar = ccbpVar.e;
                eieuVar2 = ccbpVar.f;
                cbwd cbwdVar3 = ccbpVar.d;
                fctl.b(obj2);
                obj = obj2;
                cbwdVar2 = cbwdVar3;
            }
            atav atavVar = (atav) obj;
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar4 = (ekrd) ekrwVarH3;
            ekrdVar4.X(cqnc.e, ((atuy) atysVarD).a.j);
            ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/DecryptedMessageProcessor", "process", 93, "DecryptedMessageProcessor.kt")).t("Decrypted message got processed with result: %s", atavVar);
            atavVar.getClass();
            int iOrdinal = atavVar.ordinal();
            if (iOrdinal == 0) {
                ccamVar = ccam.c;
            } else if (iOrdinal == 1) {
                ccamVar = ccam.d;
            } else {
                if (iOrdinal != 2) {
                    throw new fctg();
                }
                ccamVar = ccam.e;
            }
            ccah ccahVar = new ccah(cbwdVar2, aubtVar, ccamVar);
            fczl.a(eieuVar2, null);
            return ccahVar;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final boolean b() {
        return true;
    }
}
