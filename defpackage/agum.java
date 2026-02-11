package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.message.internal.CoreBugleMessageId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.io.Closeable;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agum implements aguh {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/penpal/conversation/WelcomeMessageGeneratorImpl");
    private static final fddq b = new fddq(BasePaymentResult.ERROR_REQUEST_FAILED, 270);
    private final Context c;
    private final agud d;
    private final fcsu e;
    private final cogw f;
    private final fcsu g;
    private final ajvr h;
    private final awjh i;
    private final arph j;
    private final fcsu k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agum(fdjx fdjxVar, Context context, agud agudVar, fcsu fcsuVar, cogw cogwVar, fcsu fcsuVar2, ajvr ajvrVar, awjh awjhVar, arph arphVar, fcsu fcsuVar3) {
        fdjxVar.getClass();
        context.getClass();
        agudVar.getClass();
        fcsuVar.getClass();
        cogwVar.getClass();
        fcsuVar2.getClass();
        ajvrVar.getClass();
        awjhVar.getClass();
        arphVar.getClass();
        fcsuVar3.getClass();
        this.c = context;
        this.d = agudVar;
        this.e = fcsuVar;
        this.f = cogwVar;
        this.g = fcsuVar2;
        this.h = ajvrVar;
        this.i = awjhVar;
        this.j = arphVar;
        this.k = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.aguh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConversationId conversationId, aoer aoerVar, ResolvedRecipient resolvedRecipient, fcxy fcxyVar) throws Throwable {
        aguj agujVar;
        if (fcxyVar instanceof aguj) {
            agujVar = (aguj) fcxyVar;
            int i = agujVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agujVar.c = i - Integer.MIN_VALUE;
            } else {
                agujVar = new aguj(this, fcxyVar);
            }
        }
        Object obj = agujVar.a;
        Object obj2 = fcyl.a;
        int i2 = agujVar.c;
        try {
        } catch (Exception e) {
            ((ekrd) ((ekrd) a.i()).g(e).h("com/google/android/apps/messaging/penpal/conversation/WelcomeMessageGeneratorImpl", "insertMessageIfEmptyConversation", 81, "WelcomeMessageGeneratorImpl.kt")).q("Failed to insert Gemini welcome message");
        }
        if (i2 == 0) {
            fctl.b(obj);
            if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
                agujVar.c = 1;
                if (c(conversationId, aoerVar, resolvedRecipient, agujVar) == obj2) {
                    return obj2;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, long j, aoer aoerVar, ResolvedRecipient resolvedRecipient, fcxy fcxyVar) throws Throwable {
        agui aguiVar;
        chxn chxnVar;
        aoer aoerVar2;
        if (fcxyVar instanceof agui) {
            aguiVar = (agui) fcxyVar;
            int i = aguiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aguiVar.d = i - Integer.MIN_VALUE;
            } else {
                aguiVar = new agui(this, fcxyVar);
            }
        }
        Object obj = aguiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aguiVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            chxn chxnVarF = chxo.F();
            chug chugVar = (chug) chxnVarF;
            chugVar.a = basd.a(null);
            chxnVarF.m((aubq) ((alqm) aoerVar.o().get()).e().get());
            chxnVarF.l(resolvedRecipient.g().p(true));
            chxnVarF.k((aubq) resolvedRecipient.g().e().get());
            chugVar.d = str;
            chxnVarF.o(j);
            chxnVarF.j(j);
            chugVar.h = "text/plain";
            chxnVarF.i();
            chxnVarF.p(0);
            chxnVarF.e(false);
            chxnVarF.f(false);
            chxnVarF.c(false);
            chxnVarF.d(false);
            chxnVarF.g(false);
            aubq aubqVar = (aubq) resolvedRecipient.g().e().get();
            aguiVar.a = aoerVar;
            aguiVar.e = chugVar;
            aguiVar.d = 1;
            Object objC = this.i.c(aubqVar, aguiVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = objC;
            chxnVar = chxnVarF;
            aoerVar2 = aoerVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chxnVar = aguiVar.e;
            Object obj2 = aguiVar.a;
            fctl.b(obj);
            aoerVar2 = obj2;
        }
        chxnVar.n((awjl) obj);
        if (this.j.a()) {
            ((chug) chxnVar).c = ((awzf) this.k.b()).a(aoerVar2.h().b());
        }
        return chxnVar.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:55:0x01a4 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:64:? */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e2, code lost:
    
        if (defpackage.fdbq.f(r5.de("messageExistsExpression"), "0") != false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015d A[Catch: all -> 0x01a4, TryCatch #0 {all -> 0x01a4, blocks: (B:44:0x0159, B:46:0x015d, B:48:0x0180, B:42:0x013f, B:29:0x00c9, B:31:0x00d2, B:33:0x00d8, B:35:0x00e4, B:39:0x0123), top: B:63:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r15v0, types: [agum] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationId conversationId, aoer aoerVar, ResolvedRecipient resolvedRecipient, fcxy fcxyVar) throws Throwable {
        aguk agukVar;
        Throwable th;
        ?? r13;
        Object obj;
        ConversationIdType conversationIdType;
        Object objP;
        Object obj2;
        ?? r132;
        MessageCoreData messageCoreData;
        if (fcxyVar instanceof aguk) {
            agukVar = (aguk) fcxyVar;
            int i = agukVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                agukVar.e = i - Integer.MIN_VALUE;
            } else {
                agukVar = new aguk(this, fcxyVar);
            }
        }
        aguk agukVar2 = agukVar;
        Object objD = agukVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = agukVar2.e;
        if (i2 == 0) {
            fctl.b(objD);
            ConversationIdType conversationIdTypeB = barn.b(conversationId.b());
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("insertMessageAndSuggestionsIfEmptyConversation-1");
            bran branVar = MessagesTable.c;
            brao braoVar = branVar.a;
            brdrVarD.c(braoVar);
            brec brecVar = new brec();
            brecVar.m(conversationIdTypeB);
            brecVar.am(b);
            brdrVarD.g(brecVar);
            brdp brdpVarB = brdrVarD.b();
            brdr brdrVarD2 = MessagesTable.d();
            brdrVarD2.A("insertMessageAndSuggestionsIfEmptyConversation-2");
            brao braoVar2 = branVar.i;
            brdrVarD2.c(braoVar, braoVar2);
            brdrVarD2.n(new dqwh(brdpVarB), "messageExistsExpression");
            brdrVarD2.d(new brdo(braoVar2, false));
            objP = brdrVarD2.b().p();
            try {
                brap brapVar = (brap) objP;
                if (brapVar.moveToFirst()) {
                    r132 = objP;
                    if (brapVar.moveToFirst()) {
                        r132 = objP;
                    }
                    fczl.a(r132, null);
                    ((cgte) this.g.b()).n();
                    return fctx.a;
                }
                ekrd ekrdVar = (ekrd) a.h();
                ekrdVar.X(cqnc.s, conversationIdTypeB);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/penpal/conversation/WelcomeMessageGeneratorImpl", "insertMessageIfEmptyConversationInternal", 121, "WelcomeMessageGeneratorImpl.kt")).q("Insert bard welcome message");
                long epochMilli = this.f.f().toEpochMilli();
                String string = this.c.getString(true != ((Boolean) crbf.al.e()).booleanValue() ? R.string.penpal_conversation_intro_message : R.string.penpal_conversation_intro_message_2);
                string.getClass();
                agukVar2.a = conversationIdTypeB;
                agukVar2.b = objP;
                agukVar2.e = 1;
                Object objB = b(string, epochMilli, aoerVar, resolvedRecipient, agukVar2);
                if (objB != fcylVar) {
                    conversationIdType = conversationIdTypeB;
                    objD = objB;
                    obj = objP;
                }
                return fcylVar;
            } catch (Throwable th2) {
                th = th2;
                th = th;
                r13 = objP;
                throw th;
            }
        }
        try {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = (Closeable) agukVar2.a;
                    try {
                        fctl.b(objD);
                        ((Boolean) objD).booleanValue();
                        r132 = obj2;
                        fczl.a(r132, null);
                        ((cgte) this.g.b()).n();
                        return fctx.a;
                    } catch (Throwable th3) {
                        th = th3;
                        objP = obj2;
                        th = th;
                        r13 = objP;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            fczl.a(r13, th);
                            throw th4;
                        }
                    }
                }
                Object obj3 = agukVar2.b;
                ConversationIdType conversationIdType2 = (ConversationIdType) agukVar2.a;
                fctl.b(objD);
                objP = obj3;
                conversationIdType = conversationIdType2;
                messageCoreData = (MessageCoreData) objD;
                r132 = objP;
                if (messageCoreData != null) {
                    agud agudVar = this.d;
                    conversationIdType.getClass();
                    MessageIdType messageIdTypeC = messageCoreData.C();
                    messageIdTypeC.getClass();
                    agudVar.a(conversationIdType, messageIdTypeC);
                    r132 = objP;
                    if (((Boolean) ((cczi) crbf.an.get()).e()).booleanValue()) {
                        agukVar2.a = objP;
                        agukVar2.b = null;
                        agukVar2.e = 3;
                        objD = d(messageCoreData, agukVar2);
                        if (objD != fcylVar) {
                            obj2 = objP;
                            ((Boolean) objD).booleanValue();
                            r132 = obj2;
                        }
                        return fcylVar;
                    }
                }
                fczl.a(r132, null);
                ((cgte) this.g.b()).n();
                return fctx.a;
            }
            Object obj4 = agukVar2.b;
            ConversationIdType conversationIdType3 = (ConversationIdType) agukVar2.a;
            fctl.b(objD);
            obj = obj4;
            conversationIdType = conversationIdType3;
        } catch (Throwable th5) {
            th = th5;
            r13 = "WelcomeMessageGeneratorImpl.kt";
            throw th;
        }
        eiju eijuVarB = ((civx) this.e.b()).b((chxo) objD);
        agukVar2.a = conversationIdType;
        agukVar2.b = obj;
        agukVar2.e = 2;
        objD = fdxs.c(eijuVarB, agukVar2);
        objP = obj;
        if (objD != fcylVar) {
            messageCoreData = (MessageCoreData) objD;
            r132 = objP;
            if (messageCoreData != null) {
            }
            fczl.a(r132, null);
            ((cgte) this.g.b()).n();
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        agul agulVar;
        if (fcxyVar instanceof agul) {
            agulVar = (agul) fcxyVar;
            int i = agulVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agulVar.c = i - Integer.MIN_VALUE;
            } else {
                agulVar = new agul(this, fcxyVar);
            }
        }
        Object objC = agulVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agulVar.c;
        boolean z = false;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                ajmh ajmhVarC = this.h.L(new BugleConversationId(messageCoreData.A()), false).c();
                CoreBugleMessageId coreBugleMessageId = new CoreBugleMessageId(messageCoreData.C(), -1L);
                ezgc ezgcVar = (ezgc) ezgd.a.createBuilder();
                ezgcVar.getClass();
                ezef ezefVar = (ezef) ezeg.a.createBuilder();
                ezefVar.getClass();
                ezefVar.copyOnWrite();
                ((ezeg) ezefVar.instance).b = ezaa.a(4);
                evsn evsnVarBuild = ezefVar.build();
                evsnVarBuild.getClass();
                ezgcVar.copyOnWrite();
                ezgd ezgdVar = (ezgd) ezgcVar.instance;
                ezgdVar.c = (ezeg) evsnVarBuild;
                ezgdVar.b = 3;
                eyzq.b(ezah.NUDGE_CLASSIFICATION, ezgcVar);
                eiju eijuVarM = ajmhVarC.m(coreBugleMessageId, ekfv.a(fcva.b(eyzq.a(ezgcVar))));
                eijuVarM.getClass();
                agulVar.c = 1;
                objC = fdxs.c(eijuVarM, agulVar);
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
            if (((Boolean) objC).booleanValue()) {
                z = true;
            }
        } catch (IllegalStateException e) {
            ((ekrd) ((ekrd) a.j()).g(e).h("com/google/android/apps/messaging/penpal/conversation/WelcomeMessageGeneratorImpl", "nudgeMessage", 212, "WelcomeMessageGeneratorImpl.kt")).q("Failed to add nudge classification");
        }
        return Boolean.valueOf(z);
    }
}
