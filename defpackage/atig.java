package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atig implements athk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SerializeStep");
    private final Boolean b;
    private final atnc c;
    private final ccvu d;
    private final atjz e;
    private final alrj f;
    private final fcsu g;
    private final fcsu h;
    private final atjr i = atjr.h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atig(Boolean bool, atnc atncVar, ccvu ccvuVar, atjz atjzVar, alrj alrjVar, fcsu fcsuVar, fcsu fcsuVar2) {
        this.b = bool;
        this.c = atncVar;
        this.d = ccvuVar;
        this.e = atjzVar;
        this.f = alrjVar;
        this.g = fcsuVar;
        this.h = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v24, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v27, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cbqz cbqzVar, aucl auclVar, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atic aticVar;
        MessageCoreData messageCoreData2;
        aucl auclVar2;
        asrg asrgVar;
        Object objD;
        MessageCoreData messageCoreData3;
        aucl auclVar3;
        cbqz cbqzVar2;
        boolean z;
        aucl auclVar4;
        MessageCoreData messageCoreData4;
        ekgb ekgbVar;
        MessageCoreData messageCoreData5;
        cbqz cbqzVar3;
        cbqz cbqzVar4 = cbqzVar;
        if (fcxyVar instanceof atic) {
            aticVar = (atic) fcxyVar;
            int i = aticVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aticVar.e = i - Integer.MIN_VALUE;
            } else {
                aticVar = new atic(this, fcxyVar);
            }
        }
        Object asrgVar2 = aticVar.c;
        Object obj = fcyl.a;
        int i2 = aticVar.e;
        if (i2 == 0) {
            fctl.b(asrgVar2);
            if (cbqzVar4 == null) {
                messageCoreData2 = messageCoreData;
                auclVar2 = auclVar;
                asrgVar = null;
                if (cbqzVar4 != null) {
                }
                return obj;
            }
            aticVar.f = cbqzVar4;
            aticVar.g = auclVar;
            aticVar.a = messageCoreData;
            aticVar.e = 1;
            objD = d(messageCoreData, aticVar);
            if (objD != obj) {
                messageCoreData3 = messageCoreData;
                auclVar3 = auclVar;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z = aticVar.b;
                Object obj2 = aticVar.a;
                auclVar4 = aticVar.g;
                cbqzVar2 = aticVar.f;
                fctl.b(asrgVar2);
                messageCoreData4 = obj2;
                ekgbVar = (ekgb) asrgVar2;
                aticVar.f = cbqzVar2;
                aticVar.g = auclVar4;
                aticVar.a = messageCoreData4;
                aticVar.e = 3;
                if (!ekgbVar.isEmpty()) {
                    throw new IllegalStateException("No messaging identities in conversation");
                }
                if (z) {
                    asrgVar2 = ((asrh) this.g.b()).a(messageCoreData4.A(), ekgbVar);
                } else {
                    Optional optionalE = ((alqm) ekgbVar.get(0)).e();
                    optionalE.getClass();
                    if (optionalE.isEmpty()) {
                        throw new IllegalStateException("RCS messaging identity missing in one to one conversation");
                    }
                    asrgVar2 = new asrg((aubq) optionalE.get());
                }
                if (asrgVar2 != obj) {
                    messageCoreData5 = messageCoreData4;
                    auclVar2 = auclVar4;
                    cbqzVar3 = cbqzVar2;
                    asrg asrgVar3 = (asrg) asrgVar2;
                    messageCoreData2 = messageCoreData5;
                    cbqzVar4 = cbqzVar3;
                    asrgVar = asrgVar3;
                    if (cbqzVar4 != null) {
                    }
                }
                return obj;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    fctl.b(asrgVar2);
                    return asrgVar2;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(asrgVar2);
                return asrgVar2;
            }
            Object obj3 = aticVar.a;
            auclVar2 = aticVar.g;
            cbqzVar3 = aticVar.f;
            fctl.b(asrgVar2);
            messageCoreData5 = obj3;
            asrg asrgVar32 = (asrg) asrgVar2;
            messageCoreData2 = messageCoreData5;
            cbqzVar4 = cbqzVar3;
            asrgVar = asrgVar32;
            if (cbqzVar4 != null) {
                ccvu ccvuVar = this.d;
                aticVar.f = null;
                aticVar.g = null;
                aticVar.a = null;
                aticVar.e = 4;
                Object objA = ccvuVar.a(messageCoreData2, auclVar2, asrgVar, aticVar);
                if (objA != obj) {
                    return objA;
                }
            } else {
                atnc atncVar = this.c;
                aticVar.f = null;
                aticVar.g = null;
                aticVar.a = null;
                aticVar.e = 5;
                Object objA2 = atncVar.a(messageCoreData2, auclVar2, asrgVar, aticVar);
                if (objA2 != obj) {
                    return objA2;
                }
            }
            return obj;
        }
        Object obj4 = aticVar.a;
        auclVar3 = aticVar.g;
        cbqz cbqzVar5 = aticVar.f;
        fctl.b(asrgVar2);
        messageCoreData3 = obj4;
        cbqzVar4 = cbqzVar5;
        objD = asrgVar2;
        boolean zBooleanValue = ((Boolean) objD).booleanValue();
        ConversationIdType conversationIdTypeA = messageCoreData3.A();
        conversationIdTypeA.getClass();
        aubq aubqVarW = messageCoreData3.w();
        aubqVarW.getClass();
        aticVar.f = cbqzVar4;
        aticVar.g = auclVar3;
        aticVar.a = messageCoreData3;
        aticVar.b = zBooleanValue;
        aticVar.e = 2;
        ekgb ekgbVarY = this.f.y(((bakt) this.h.b()).K(conversationIdTypeA));
        ekgbVarY.getClass();
        ArrayList arrayList = new ArrayList();
        ekqh it = ekgbVarY.iterator();
        while (it.hasNext()) {
            E next = it.next();
            alqm alqmVar = (alqm) next;
            if (!zBooleanValue || !fdgn.j(alqmVar.n(), aubqVarW.d, false)) {
                arrayList.add(next);
            }
        }
        Object objA3 = ekfv.a(arrayList);
        if (objA3 != obj) {
            cbqzVar2 = cbqzVar4;
            z = zBooleanValue;
            auclVar4 = auclVar3;
            messageCoreData4 = messageCoreData3;
            asrgVar2 = objA3;
            ekgbVar = (ekgb) asrgVar2;
            aticVar.f = cbqzVar2;
            aticVar.g = auclVar4;
            aticVar.a = messageCoreData4;
            aticVar.e = 3;
            if (!ekgbVar.isEmpty()) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        atid atidVar;
        boolean zBooleanValue;
        if (fcxyVar instanceof atid) {
            atidVar = (atid) fcxyVar;
            int i = atidVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atidVar.c = i - Integer.MIN_VALUE;
            } else {
                atidVar = new atid(this, fcxyVar);
            }
        }
        Object objR = atidVar.a;
        Object obj = fcyl.a;
        int i2 = atidVar.c;
        if (i2 == 0) {
            fctl.b(objR);
            Boolean bool = this.b;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
                return Boolean.valueOf(zBooleanValue);
            }
            ConversationIdType conversationIdTypeA = messageCoreData.A();
            conversationIdTypeA.getClass();
            atidVar.c = 1;
            objR = ((bakt) this.h.b()).r(conversationIdTypeA);
            if (objR == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objR);
        }
        bojh bojhVar = (bojh) objR;
        if ((bojhVar != null ? new Integer(bojhVar.k()) : null) == null) {
            throw new IllegalStateException("Conversation not found in database.");
        }
        zBooleanValue = bvdi.d(bojhVar.k());
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(aucl auclVar, athh athhVar, evqs evqsVar, fcxy fcxyVar) throws Throwable {
        atif atifVar;
        if (fcxyVar instanceof atif) {
            atifVar = (atif) fcxyVar;
            int i = atifVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atifVar.c = i - Integer.MIN_VALUE;
            } else {
                atifVar = new atif(this, fcxyVar);
            }
        }
        Object obj = atifVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atifVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aucl auclVar2 = atifVar.d;
            fctl.b(obj);
            return auclVar2;
        }
        fctl.b(obj);
        auck auckVar = (auck) auclVar.toBuilder();
        aucj aucjVar = ((aucl) auckVar.instance).c;
        if (aucjVar == null) {
            aucjVar = aucj.a;
        }
        auci auciVar = (auci) aucjVar.toBuilder();
        auciVar.copyOnWrite();
        aucj aucjVar2 = (aucj) auciVar.instance;
        evqsVar.getClass();
        aucjVar2.b |= 4;
        aucjVar2.h = evqsVar;
        aucj aucjVar3 = (aucj) auciVar.build();
        auckVar.copyOnWrite();
        aucl auclVar3 = (aucl) auckVar.instance;
        aucjVar3.getClass();
        auclVar3.c = aucjVar3;
        auclVar3.b |= 1;
        evsn evsnVarBuild = auckVar.build();
        evsnVarBuild.getClass();
        atjz atjzVar = this.e;
        aucl auclVar4 = (aucl) evsnVarBuild;
        atifVar.d = auclVar4;
        atifVar.c = 1;
        return atjzVar.n(athhVar, auclVar4, atifVar) == fcylVar ? fcylVar : auclVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        atie atieVar;
        atha athaVar2;
        cbqz cbqzVar;
        Object objC;
        Object obj;
        covb covbVar;
        aucl auclVar;
        atha athaVar3;
        atii atiiVar2;
        covb covbVar2;
        atii atiiVar3 = atiiVar;
        if (fcxyVar instanceof atie) {
            atieVar = (atie) fcxyVar;
            int i = atieVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                atieVar.e = i - Integer.MIN_VALUE;
            } else {
                atieVar = new atie(this, fcxyVar);
            }
        }
        Object objE = atieVar.c;
        Object obj2 = fcyl.a;
        int i2 = atieVar.e;
        try {
            if (i2 == 0) {
                fctl.b(objE);
                covb covbVar3 = atiiVar3.e;
                if (covbVar3 == null || atiiVar3.b == null) {
                    throw new IllegalArgumentException("Invalid input in SerializeStep.");
                }
                MessageCoreData messageCoreDataA = athaVar.a();
                aucl auclVar2 = covbVar3.a;
                if (messageCoreDataA == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (messageCoreDataA.H() == null) {
                    throw new IllegalArgumentException("No attachment found in message.");
                }
                cbqz cbqzVar2 = atiiVar3.k;
                if (messageCoreDataA.cB() && cbqzVar2.e()) {
                    cbqzVar = cbqz.c;
                } else if (messageCoreDataA.cB() && (fdbq.f(cbqzVar2, cbqz.a) || cbqzVar2.f())) {
                    cbqzVar = cbqz.b;
                } else {
                    athaVar2 = athaVar;
                    cbqzVar = null;
                    atieVar.a = athaVar2;
                    atieVar.b = atiiVar3;
                    atieVar.f = covbVar3;
                    atieVar.g = auclVar2;
                    atieVar.e = 1;
                    objC = c(cbqzVar, auclVar2, messageCoreDataA, atieVar);
                    if (objC != obj2) {
                        return obj2;
                    }
                    obj = objC;
                    covbVar = covbVar3;
                    auclVar = auclVar2;
                    athaVar3 = athaVar2;
                }
                athaVar2 = athaVar;
                atieVar.a = athaVar2;
                atieVar.b = atiiVar3;
                atieVar.f = covbVar3;
                atieVar.g = auclVar2;
                atieVar.e = 1;
                objC = c(cbqzVar, auclVar2, messageCoreDataA, atieVar);
                if (objC != obj2) {
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    covbVar2 = (covb) atieVar.b;
                    atiiVar2 = (atii) atieVar.a;
                    fctl.b(objE);
                    return new atii(null, atiiVar2.b, null, null, new covb((aucl) objE, covbVar2.b), null, null, null, null, null, atiiVar2.k, null, 3053);
                }
                aucl auclVar3 = atieVar.g;
                covbVar = atieVar.f;
                atii atiiVar4 = (atii) atieVar.b;
                athaVar3 = (atha) atieVar.a;
                fctl.b(objE);
                auclVar = auclVar3;
                atiiVar3 = atiiVar4;
                obj = objE;
            }
            athh athhVar = athaVar3.b;
            evqs evqsVarB = ((efnd) obj).b();
            atieVar.a = atiiVar3;
            atieVar.b = covbVar;
            atieVar.f = null;
            atieVar.g = null;
            atieVar.e = 2;
            objE = e(auclVar, athhVar, evqsVarB, atieVar);
            if (objE == obj2) {
                return obj2;
            }
            atiiVar2 = atiiVar3;
            covbVar2 = covbVar;
            return new atii(null, atiiVar2.b, null, null, new covb((aucl) objE, covbVar2.b), null, null, null, null, null, atiiVar2.k, null, 3053);
        } catch (IllegalArgumentException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SerializeStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 79, "SerializeStep.kt")).q("Failed to create file transfer XML.");
            return atik.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean j() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean k() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean l() {
        return false;
    }
}
