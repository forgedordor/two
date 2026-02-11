package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.rcs.client.messaging.data.ContentType;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccsi implements cmpi {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsFileSender");
    private final fdjx b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccsi(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar2;
        this.d = fcsuVar6;
        this.e = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cmpi
    public final eiju a(MessageCoreData messageCoreData, asrg asrgVar, Optional optional) {
        messageCoreData.getClass();
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleE2eeMls");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsFileSender", "sendChatMessage", 74, "MlsRcsFileSender.kt")).t("SendFileChatMessage %s", messageCoreData.F());
        if (!messageCoreData.cY()) {
            throw new IllegalArgumentException("Message is not a file transfer message");
        }
        if (optional.isPresent()) {
            return auvw.c(this.b, fcyi.a, fdjz.a, new ccsg(this, messageCoreData, asrgVar, optional, null));
        }
        throw new IllegalArgumentException("Missing the file upload response");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:70:0x002a */
    /* JADX DEBUG: Multi-variable search result rejected for r12v36, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r12v38, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, asrg asrgVar, aucl auclVar, fcxy fcxyVar) throws Throwable {
        ccsf ccsfVar;
        Exception exc;
        MessageCoreData messageCoreData2;
        ccsi ccsiVar;
        asrg asrgVar2;
        aucl auclVar2;
        MessageCoreData messageCoreData3;
        MessageCoreData messageCoreData4;
        if (fcxyVar instanceof ccsf) {
            ccsfVar = (ccsf) fcxyVar;
            int i = ccsfVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccsfVar.d = i - Integer.MIN_VALUE;
            } else {
                ccsfVar = new ccsf(this, fcxyVar);
            }
        }
        ccsf ccsfVar2 = ccsfVar;
        Object objB = ccsfVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccsfVar2.d;
        try {
        } catch (Exception e) {
            exc = e;
            messageCoreData2 = messageCoreData;
        }
        try {
            if (i2 == 0) {
                fctl.b(objB);
                if (((aqzt) this.d.b()).a()) {
                    aucj aucjVar = auclVar.c;
                    if (aucjVar == null) {
                        aucjVar = aucj.a;
                    }
                    if ((aucjVar.b & 4) != 0) {
                        ekrw ekrwVarG = a.g();
                        ekrwVarG.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsFileSender", "encryptAndSend", 93, "MlsRcsFileSender.kt")).q("Pre-serialized XML was provided, using it directly.");
                        aucj aucjVar2 = auclVar.c;
                        if (aucjVar2 == null) {
                            aucjVar2 = aucj.a;
                        }
                        evqs evqsVar = aucjVar2.h;
                        evqsVar.getClass();
                        eyga eygaVarAc = messageCoreData.ac();
                        if (eygaVarAc == null) {
                            eyfy eyfyVar = (eyfy) eyga.a.createBuilder();
                            eyfyVar.getClass();
                            eygaVarAc = eygb.b(eyfyVar);
                        }
                        eyga eygaVar = eygaVarAc;
                        aufs aufsVar = (aufs) aufx.a.createBuilder();
                        aufsVar.getClass();
                        aufy.c(aufw.USER, aufsVar);
                        aufy.b(aufu.HIGH, aufsVar);
                        aufy.d(aufsVar);
                        aufx aufxVarA = aufy.a(aufsVar);
                        ccsfVar2.d = 1;
                        Object objC = c(messageCoreData, asrgVar, auclVar, evqsVar, eygaVar, aufxVarA, ccsfVar2);
                        if (objC != fcylVar) {
                            return objC;
                        }
                    }
                    return fcylVar;
                }
                ccsiVar = this;
                asrgVar2 = asrgVar;
                ccto cctoVar = (ccto) ccsiVar.e.b();
                ccsfVar2.a = messageCoreData;
                ccsfVar2.e = asrgVar2;
                ccsfVar2.f = auclVar;
                ccsfVar2.d = 2;
                objB = cctoVar.b(messageCoreData, auclVar, asrgVar2, ccsfVar2);
                if (objB != fcylVar) {
                    auclVar2 = auclVar;
                    messageCoreData3 = messageCoreData;
                }
                return fcylVar;
            }
            if (i2 == 1) {
                fctl.b(objB);
                return objB;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = ccsfVar2.a;
                fctl.b(objB);
                messageCoreData = obj;
                return (chvf) objB;
            }
            auclVar2 = ccsfVar2.f;
            asrg asrgVar3 = ccsfVar2.e;
            Object obj2 = ccsfVar2.a;
            fctl.b(objB);
            ccsiVar = this;
            asrgVar2 = asrgVar3;
            messageCoreData3 = obj2;
            fcti fctiVar = (fcti) objB;
            ccad ccadVar = (ccad) fctiVar.a;
            efnd efndVar = (efnd) fctiVar.b;
            if (!(ccadVar instanceof ccab)) {
                if (ccadVar instanceof ccac) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cqnc.e, messageCoreData4.F().f());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsFileSender", "encryptAndSend", 143, "MlsRcsFileSender.kt")).q(" File encryption is pending.");
                    return chvf.j(-1, 0).a();
                }
                if (!(ccadVar instanceof ccaa)) {
                    throw new fctg();
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(cqnc.e, messageCoreData4.F().f());
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsFileSender", "encryptAndSend", 151, "MlsRcsFileSender.kt")).q("NO_RETRY for the file encryption.");
                return chvf.j(3, 0).a();
            }
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar3 = (ekrd) ekrwVarH3;
            ekrdVar3.X(cqnc.e, messageCoreData4.F().f());
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsFileSender", "encryptAndSend", 124, "MlsRcsFileSender.kt")).q("File encryption completes.");
            evqs evqsVarB = efndVar.b();
            eyga eygaVar2 = ((ccab) ccadVar).a.f;
            aufs aufsVar2 = (aufs) aufx.a.createBuilder();
            aufsVar2.getClass();
            aufy.c(aufw.USER, aufsVar2);
            aufy.b(aufu.HIGH, aufsVar2);
            aufy.d(aufsVar2);
            aufx aufxVarA2 = aufy.a(aufsVar2);
            ccsfVar2.a = messageCoreData4;
            ccsfVar2.e = null;
            ccsfVar2.f = null;
            ccsfVar2.d = 3;
            objB = ccsiVar.c(messageCoreData4, asrgVar2, auclVar2, evqsVarB, eygaVar2, aufxVarA2, ccsfVar2);
            if (objB != fcylVar) {
                messageCoreData = messageCoreData4;
                return (chvf) objB;
            }
            return fcylVar;
        } catch (Exception e2) {
            exc = e2;
            messageCoreData2 = messageCoreData4;
            return cmnp.k(exc, messageCoreData2.F(), 9);
        }
        messageCoreData4 = messageCoreData3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v9, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, asrg asrgVar, aucl auclVar, final evqs evqsVar, final eyga eygaVar, aufx aufxVar, fcxy fcxyVar) throws Throwable {
        ccsh ccshVar;
        if (fcxyVar instanceof ccsh) {
            ccshVar = (ccsh) fcxyVar;
            int i = ccshVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccshVar.c = i - Integer.MIN_VALUE;
            } else {
                ccshVar = new ccsh(this, fcxyVar);
            }
        }
        Object objC = ccshVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccshVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            Set set = cccz.a;
            eygaVar.getClass();
            if (DesugarCollections.unmodifiableMap(eygaVar.b).keySet().size() <= 1) {
                String str = civa.MLS_NAMESPACE.q;
                if (eygaVar.b(str)) {
                    str.getClass();
                    evub evubVar = eygaVar.b;
                    if (!evubVar.containsKey(str)) {
                        throw new IllegalArgumentException();
                    }
                    eyge eygeVar = (eyge) evubVar.get(str);
                    eygeVar.getClass();
                    Set set2 = cccz.a;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            if (!eygeVar.b((String) it.next())) {
                                break;
                            }
                        }
                    }
                    Set setKeySet = DesugarCollections.unmodifiableMap(eygeVar.b).keySet();
                    if (!(setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                        Iterator it2 = setKeySet.iterator();
                        while (it2.hasNext()) {
                            if (cccz.b.contains((String) it2.next())) {
                            }
                        }
                    }
                    eiju eijuVarF = ((cmnp) this.c.b()).f(messageCoreData, asrgVar, new cmpl() { // from class: ccsd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.cmpl
                        public final eiju b(aucl auclVar2, MessageCoreData messageCoreData2, asrg asrgVar2) {
                            aubs aubsVar = (aubs) aubt.a.createBuilder();
                            aubsVar.getClass();
                            ContentType contentType = efne.b;
                            contentType.getClass();
                            aubu.c(auby.a(contentType), aubsVar);
                            aubu.b(evqsVar, aubsVar);
                            return eijx.e(aubu.a(aubsVar));
                        }
                    }, new ejvr() { // from class: ccse
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return eygaVar;
                        }
                    }, auclVar, aufxVar);
                    eijuVarF.getClass();
                    ccshVar.c = 1;
                    objC = fdxs.c(eijuVarF, ccshVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            throw new IllegalArgumentException("Wrong MLS headers");
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        objC.getClass();
        return objC;
    }
}
