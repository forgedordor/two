package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.message.BugleMessageId;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.rcs.client.messaging.data.FileInformation;
import j$.time.Instant;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class anao implements anad {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final fdjx e;
    private final fcsu f;
    private final fcsu g;
    private final dqsn h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anao(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, dqsn dqsnVar, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        dqsnVar.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.e = fdjxVar;
        this.f = fcsuVar;
        this.g = fcsuVar2;
        this.b = fcsuVar3;
        this.c = fcsuVar4;
        this.h = dqsnVar;
        this.d = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object j(MessageIdType messageIdType, MessageIdType messageIdType2) {
        String[] strArr = bqmc.a;
        bqkx bqkxVar = new bqkx();
        bqkxVar.d(messageIdType);
        bqkxVar.e(messageIdType2);
        bqkxVar.c();
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleDittoRcs");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "updateReplyMessage", 181, "ImportMessageHandlerImpl.kt")).D("UpdateReplyMessage: reply message is updated successfully with messageId: %s, repliedToMessageId: %s.", messageIdType, messageIdType2);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anad
    public final eiju a(ckwl ckwlVar) {
        ckwlVar.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new anaj(this, ckwlVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anad
    public final eiju b(MessageIdType messageIdType, MessageIdType messageIdType2) {
        messageIdType.getClass();
        messageIdType2.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new anan(this, messageIdType, messageIdType2, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anad
    public final eiju c(anpj anpjVar, BugleConversationId bugleConversationId, aoer aoerVar, amvr amvrVar, basd basdVar, Instant instant, MessageId messageId) {
        anpjVar.getClass();
        bugleConversationId.getClass();
        aoerVar.getClass();
        amvrVar.getClass();
        basdVar.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new anai(this, anpjVar, bugleConversationId, aoerVar, amvrVar, basdVar, instant, messageId, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anad
    public final eiju d(anpj anpjVar, BugleConversationId bugleConversationId, aoer aoerVar, amwf amwfVar, basd basdVar, Instant instant) {
        anpjVar.getClass();
        bugleConversationId.getClass();
        aoerVar.getClass();
        amwfVar.getClass();
        basdVar.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new anal(this, anpjVar, bugleConversationId, aoerVar, amwfVar, basdVar, instant, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c6, code lost:
    
        if (j(r2, r15) == r3) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(anpj anpjVar, BugleConversationId bugleConversationId, aoer aoerVar, amvr amvrVar, basd basdVar, Instant instant, int i, MessageId messageId, fcxy fcxyVar) throws Throwable {
        anah anahVar;
        Object obj;
        MessageIdType messageIdType;
        if (fcxyVar instanceof anah) {
            anahVar = (anah) fcxyVar;
            int i2 = anahVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anahVar.d = i2 - Integer.MIN_VALUE;
            } else {
                anahVar = new anah(this, fcxyVar);
            }
        }
        anah anahVar2 = anahVar;
        Object objF = anahVar2.b;
        Object obj2 = fcyl.a;
        int i3 = anahVar2.d;
        if (i3 == 0) {
            fctl.b(objF);
            if (amvrVar instanceof amwf) {
                anahVar2.a = messageId;
                anahVar2.d = 1;
                objF = f(anpjVar, bugleConversationId, aoerVar, (amwf) amvrVar, basdVar, instant, i, anahVar2);
                if (objF != obj2) {
                    obj = messageId;
                    messageIdType = (MessageIdType) objF;
                }
            } else {
                if (!(amvrVar instanceof cfpo)) {
                    throw new IllegalArgumentException("The message content type is " + amvrVar.b() + ". Only text message and supported attachment message are supported for import.");
                }
                amvrVar.getClass();
                anahVar2.a = messageId;
                anahVar2.d = 2;
                objF = i(anpjVar, bugleConversationId, aoerVar, (cfpo) amvrVar, basdVar, instant, i, anahVar2);
                if (objF != obj2) {
                    obj = messageId;
                    messageIdType = (MessageIdType) objF;
                }
            }
            return obj2;
        }
        if (i3 == 1) {
            obj = anahVar2.a;
            fctl.b(objF);
            messageIdType = (MessageIdType) objF;
        } else {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objF);
                return fctx.a;
            }
            obj = anahVar2.a;
            fctl.b(objF);
            messageIdType = (MessageIdType) objF;
        }
        if (obj instanceof BugleMessageId) {
            MessageIdType messageIdTypeC = ((BugleMessageId) obj).c();
            messageIdTypeC.getClass();
            anahVar2.a = null;
            anahVar2.d = 3;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(anpj anpjVar, BugleConversationId bugleConversationId, aoer aoerVar, amwf amwfVar, basd basdVar, Instant instant, int i, fcxy fcxyVar) {
        anak anakVar;
        amwf amwfVar2;
        Instant instant2;
        int i2;
        final basd basdVar2;
        aoer aoerVar2;
        final BugleConversationId bugleConversationId2 = bugleConversationId;
        if (fcxyVar instanceof anak) {
            anakVar = (anak) fcxyVar;
            int i3 = anakVar.f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anakVar.f = i3 - Integer.MIN_VALUE;
            } else {
                anakVar = new anak(this, fcxyVar);
            }
        }
        Object obj = anakVar.d;
        Object obj2 = fcyl.a;
        int i4 = anakVar.f;
        if (i4 == 0) {
            fctl.b(obj);
            anakVar.g = bugleConversationId2;
            anakVar.a = aoerVar;
            amwfVar2 = amwfVar;
            anakVar.b = amwfVar2;
            anakVar.h = basdVar;
            instant2 = instant;
            anakVar.i = instant2;
            anakVar.c = i;
            anakVar.f = 1;
            if (g(anpjVar, bugleConversationId2, anakVar) == obj2) {
                return obj2;
            }
            i2 = i;
            basdVar2 = basdVar;
            aoerVar2 = aoerVar;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = anakVar.c;
            Instant instant3 = anakVar.i;
            basd basdVar3 = anakVar.h;
            Object obj3 = anakVar.b;
            Object obj4 = anakVar.a;
            BugleConversationId bugleConversationId3 = anakVar.g;
            fctl.b(obj);
            i2 = i5;
            bugleConversationId2 = bugleConversationId3;
            instant2 = instant3;
            basdVar2 = basdVar3;
            amwfVar2 = obj3;
            aoerVar2 = obj4;
        }
        Instant instantF = ((cogw) this.j.b()).f();
        final MessageCoreData messageCoreDataS = ((bveg) this.f.b()).s(basdVar2, aoerVar2.h().b(), aoerVar2.h(), bugleConversationId2.a, i2, 3, amwfVar2.c(), true, true, instant2.toEpochMilli(), instantF.toEpochMilli());
        messageCoreDataS.bP((alqm) aoerVar2.o().get());
        Object objC = this.h.c("ImportMessageHandlerImpl#importTextRcsMessage", new ejxr() { // from class: anae
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() throws cfpn {
                anao anaoVar = this.a;
                basd basdVar4 = basdVar2;
                BugleConversationId bugleConversationId4 = bugleConversationId2;
                anaoVar.h(basdVar4, bugleConversationId4);
                bauh bauhVar = (bauh) anaoVar.b.b();
                MessageCoreData messageCoreData = messageCoreDataS;
                MessageIdType messageIdTypeA = bauhVar.a(messageCoreData);
                messageIdTypeA.getClass();
                ekrg ekrgVar = anao.a;
                ekrw ekrwVarH = ekrgVar.h();
                ekrz ekrzVar = eksq.a;
                ekrwVarH.X(ekrzVar, "BugleDittoRcs");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrz ekrzVar2 = cqnc.t;
                ekrdVar.X(ekrzVar2, bugleConversationId4);
                ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "importTextRcsMessage$lambda$0", 117, "ImportMessageHandlerImpl.kt");
                String str = basdVar4.b;
                ekrdVar2.D("ImportTextRcsMessage: messages is inserted in bugle db with messageId: %s, rcsMessageId: %s.", messageIdTypeA, str);
                ((baqi) anaoVar.c.b()).j(bugleConversationId4.a, messageIdTypeA, Long.valueOf(messageCoreData.o()), bvdk.UNARCHIVED, -1L, 0);
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleDittoRcs");
                ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                ekrdVar3.X(ekrzVar2, bugleConversationId4);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "importTextRcsMessage$lambda$0", 138, "ImportMessageHandlerImpl.kt")).D("ImportTextRcsMessage: conversation is updated successfully with messageId: %s, rcsMessageId: %s.", messageIdTypeA, str);
                return messageIdTypeA;
            }
        });
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(anpj anpjVar, BugleConversationId bugleConversationId, fcxy fcxyVar) throws Throwable {
        anam anamVar;
        if (fcxyVar instanceof anam) {
            anamVar = (anam) fcxyVar;
            int i = anamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                anamVar.c = i - Integer.MIN_VALUE;
            } else {
                anamVar = new anam(this, fcxyVar);
            }
        }
        Object objC = anamVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = anamVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = anpjVar.b();
            eijuVarB.getClass();
            anamVar.d = bugleConversationId;
            anamVar.c = 1;
            objC = fdxs.c(eijuVarB, anamVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bugleConversationId = anamVar.d;
            fctl.b(objC);
        }
        ajts ajtsVar = (ajts) objC;
        if (ajtsVar.z()) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleDittoRcs");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(cqnc.t, bugleConversationId);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "preCheckOneOnOneConversation", 437, "ImportMessageHandlerImpl.kt")).q("Detected conversation is deleted.");
            throw new IllegalStateException("Conversation is deleted.");
        }
        if (bvdi.c(ajtsVar.A())) {
            return fctx.a;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleDittoRcs");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2;
        ekrdVar2.X(cqnc.t, bugleConversationId);
        ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "preCheckOneOnOneConversation", 444, "ImportMessageHandlerImpl.kt")).q("Detected it is not a 1:1 conversation.");
        throw new IllegalStateException("Not a 1:1 conversation.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(basd basdVar, BugleConversationId bugleConversationId) throws cfpn {
        if ((basd.l(basdVar) ? ((baxe) this.g.b()).y(basdVar) : null) == null) {
            return;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleDittoRcs");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.t, bugleConversationId);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "precheckMessageNotExists", 462, "ImportMessageHandlerImpl.kt")).q("Detected duplicate message.");
        throw new cfpn();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(anpj anpjVar, BugleConversationId bugleConversationId, aoer aoerVar, cfpo cfpoVar, basd basdVar, Instant instant, int i, fcxy fcxyVar) throws Throwable {
        anag anagVar;
        basd basdVar2;
        cfpo cfpoVar2;
        Instant instant2;
        final BugleConversationId bugleConversationId2;
        int i2;
        aoer aoerVar2;
        final basd basdVar3;
        MessageCoreData messageCoreData;
        MessageIdType messageIdType;
        BugleConversationId bugleConversationId3;
        Optional optionalH;
        String str;
        if (fcxyVar instanceof anag) {
            anagVar = (anag) fcxyVar;
            int i3 = anagVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anagVar.g = i3 - Integer.MIN_VALUE;
            } else {
                anagVar = new anag(this, fcxyVar);
            }
        }
        Object objC = anagVar.e;
        Object obj = fcyl.a;
        int i4 = anagVar.g;
        if (i4 == 0) {
            fctl.b(objC);
            anagVar.h = bugleConversationId;
            anagVar.a = aoerVar;
            anagVar.b = cfpoVar;
            basdVar2 = basdVar;
            anagVar.c = basdVar2;
            anagVar.i = instant;
            anagVar.d = i;
            anagVar.g = 1;
            if (g(anpjVar, bugleConversationId, anagVar) != obj) {
                cfpoVar2 = cfpoVar;
                instant2 = instant;
                bugleConversationId2 = bugleConversationId;
                i2 = i;
                aoerVar2 = aoerVar;
            }
            return obj;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            messageIdType = (MessageIdType) anagVar.c;
            messageCoreData = (MessageCoreData) anagVar.b;
            basdVar3 = (basd) anagVar.a;
            bugleConversationId3 = anagVar.h;
            fctl.b(objC);
            if (ataw.a((cbcw) objC).equals(atav.SUCCESS)) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleDittoRcs");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.t, bugleConversationId3);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "importAttachmentsRcsMessage", 328, "ImportMessageHandlerImpl.kt")).D("Failed to insert messages in bugle db with messageId: %s, rcsMessageId: %s.", messageIdType.b(), basdVar3.b);
            } else {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleDittoRcs");
                ekrd ekrdVar2 = (ekrd) ekrwVarH;
                ekrdVar2.X(cqnc.t, bugleConversationId3);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "importAttachmentsRcsMessage", 319, "ImportMessageHandlerImpl.kt")).D("Messages is inserted in bugle db with messageId: %s, rcsMessageId: %s.", messageIdType.b(), basdVar3.b);
            }
            MessageIdType messageIdType2 = messageIdType;
            ((baqi) this.c.b()).j(bugleConversationId3.a, messageIdType2, new Long(messageCoreData.o()), bvdk.UNARCHIVED, -1L, new Integer(0));
            messageIdType2.getClass();
            return messageIdType2;
        }
        int i5 = anagVar.d;
        instant2 = anagVar.i;
        basdVar2 = (basd) anagVar.c;
        cfpoVar2 = (cfpo) anagVar.b;
        aoerVar2 = (aoer) anagVar.a;
        bugleConversationId2 = anagVar.h;
        fctl.b(objC);
        i2 = i5;
        basd basdVar4 = basdVar2;
        Instant instantF = ((cogw) this.j.b()).f();
        bveg bvegVar = (bveg) this.f.b();
        String strB = cfpoVar2.b();
        long jA = cfpoVar2.a();
        long epochMilli = cfpoVar2.i().toEpochMilli();
        String strB2 = aoerVar2.h().b();
        SelfIdentityId selfIdentityIdH = aoerVar2.h();
        long epochMilli2 = instant2.toEpochMilli();
        long epochMilli3 = instantF.toEpochMilli();
        String strJ = cfpoVar2.j();
        String str2 = "";
        final MessageCoreData messageCoreDataO = bvegVar.o(strB, jA, epochMilli, basdVar4, strB2, selfIdentityIdH, bugleConversationId2.a, i2, 3, true, true, epochMilli2, epochMilli3, strJ == null ? "" : strJ, null);
        basdVar3 = basdVar4;
        messageCoreDataO.bP((alqm) aoerVar2.o().get());
        MessageIdType messageIdType3 = (MessageIdType) this.h.c("ImportMessageHandlerImpl#importAttachmentsRcsMessage", new ejxr() { // from class: anaf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() throws cfpn {
                anao anaoVar = this.a;
                basd basdVar5 = basdVar3;
                BugleConversationId bugleConversationId4 = bugleConversationId2;
                anaoVar.h(basdVar5, bugleConversationId4);
                MessageIdType messageIdTypeA = ((bauh) anaoVar.b.b()).a(messageCoreDataO);
                messageIdTypeA.getClass();
                ekrw ekrwVarH2 = anao.a.h();
                ekrwVarH2.X(eksq.a, "BugleDittoRcs");
                ekrd ekrdVar3 = (ekrd) ekrwVarH2;
                ekrdVar3.X(cqnc.t, bugleConversationId4);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/api/messaging/message/importmessages/ImportMessageHandlerImpl", "importAttachmentsRcsMessage$lambda$1", 263, "ImportMessageHandlerImpl.kt")).D("ImportAttachmentsRcsMessage: messages placeholder is inserted in bugle db with messageId: %s, rcsMessageId: %s.", messageIdTypeA, basdVar5.b);
                return messageIdTypeA;
            }
        });
        String str3 = basdVar3.b;
        if (str3 == null) {
            throw new IllegalArgumentException("Import attachment message failed when RCS message ID is null.");
        }
        MessageCoreData messageCoreDataX = ((baxe) this.g.b()).x(basdVar3);
        MessagePartCoreData messagePartCoreDataH = messageCoreDataX != null ? messageCoreDataX.H() : null;
        if ((messagePartCoreDataH != null ? messagePartCoreDataH.W() : null) == null) {
            throw new IllegalArgumentException("Import attachment message failed when message partId is null.");
        }
        amxc amxcVar = (amxc) amxd.a.createBuilder();
        amxcVar.copyOnWrite();
        ((amxd) amxcVar.instance).c = str3;
        String strJ2 = cfpoVar2.j();
        if (strJ2 == null) {
            strJ2 = "";
        }
        amxcVar.copyOnWrite();
        ((amxd) amxcVar.instance).d = strJ2;
        int iA = cfpoVar2.a();
        amxcVar.copyOnWrite();
        ((amxd) amxcVar.instance).e = iA;
        aubv aubvVar = (aubv) aubx.a.createBuilder();
        String strC = cfpoVar2.h().c();
        aubvVar.copyOnWrite();
        aubx aubxVar = (aubx) aubvVar.instance;
        strC.getClass();
        aubxVar.b |= 1;
        aubxVar.c = strC;
        String strB3 = cfpoVar2.h().b();
        aubvVar.copyOnWrite();
        aubx aubxVar2 = (aubx) aubvVar.instance;
        strB3.getClass();
        aubxVar2.b |= 2;
        aubxVar2.d = strB3;
        aubx aubxVar3 = (aubx) aubvVar.build();
        amxcVar.copyOnWrite();
        amxd amxdVar = (amxd) amxcVar.instance;
        aubxVar3.getClass();
        amxdVar.f = aubxVar3;
        amxdVar.b |= 1;
        String string = cfpoVar2.e().toString();
        amxcVar.copyOnWrite();
        amxd amxdVar2 = (amxd) amxcVar.instance;
        string.getClass();
        amxdVar2.g = string;
        evvp evvpVarB = evxd.b(cfpoVar2.i());
        amxcVar.copyOnWrite();
        amxd amxdVar3 = (amxd) amxcVar.instance;
        amxdVar3.h = evvpVarB;
        amxdVar3.b |= 2;
        String strB4 = messageIdType3.b();
        amxcVar.copyOnWrite();
        amxd amxdVar4 = (amxd) amxcVar.instance;
        strB4.getClass();
        amxdVar4.i = strB4;
        String strW = messagePartCoreDataH.W();
        amxcVar.copyOnWrite();
        amxd amxdVar5 = (amxd) amxcVar.instance;
        strW.getClass();
        amxdVar5.j = strW;
        boolean z = !fdbq.f(cfpoVar2.g(), Uri.EMPTY);
        amxcVar.copyOnWrite();
        ((amxd) amxcVar.instance).k = z;
        FileInformation fileInformation = cfpoVar2.b;
        if (fileInformation != null && (optionalH = fileInformation.h()) != null && (str = (String) optionalH.orElse("")) != null) {
            str2 = str;
        }
        amxcVar.copyOnWrite();
        ((amxd) amxcVar.instance).l = str2;
        int iA2 = fileInformation != null ? fileInformation.a() : 0;
        amxcVar.copyOnWrite();
        ((amxd) amxcVar.instance).m = iA2;
        String string2 = cfpoVar2.g().toString();
        amxcVar.copyOnWrite();
        amxd amxdVar6 = (amxd) amxcVar.instance;
        string2.getClass();
        amxdVar6.b |= 8;
        amxdVar6.n = string2;
        evsn evsnVarBuild = amxcVar.build();
        evsnVarBuild.getClass();
        eiju eijuVarA = ((cazj) ((amxi) this.i.b()).a.b()).a(cbcu.f("reflection_attachment_persistent_handler_module", (amxd) evsnVarBuild)).a();
        eijuVarA.getClass();
        anagVar.h = bugleConversationId2;
        anagVar.a = basdVar3;
        anagVar.b = messageCoreDataO;
        anagVar.c = messageIdType3;
        anagVar.i = null;
        anagVar.g = 2;
        objC = fdxs.c(eijuVarA, anagVar);
        if (objC != obj) {
            messageCoreData = messageCoreDataO;
            messageIdType = messageIdType3;
            bugleConversationId3 = bugleConversationId2;
            if (ataw.a((cbcw) objC).equals(atav.SUCCESS)) {
            }
            MessageIdType messageIdType22 = messageIdType;
            ((baqi) this.c.b()).j(bugleConversationId3.a, messageIdType22, new Long(messageCoreData.o()), bvdk.UNARCHIVED, -1L, new Integer(0));
            messageIdType22.getClass();
            return messageIdType22;
        }
        return obj;
    }
}
