package defpackage;

import android.content.Context;
import android.util.Base64;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class stn implements bayk, bayb {
    public static final eksp a = eksp.c("BugleAudio");
    public final sti b;
    private final Context c;
    private final bahv d;
    private final ajvr e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public stn(Context context, sti stiVar, bahv bahvVar, ajvr ajvrVar) {
        context.getClass();
        bahvVar.getClass();
        ajvrVar.getClass();
        this.c = context;
        this.b = stiVar;
        this.d = bahvVar;
        this.e = ajvrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.bayk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        stl stlVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof stl) {
            stlVar = (stl) fcxyVar;
            int i = stlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                stlVar.c = i - Integer.MIN_VALUE;
            } else {
                stlVar = new stl(this, fcxyVar);
            }
        }
        Object obj = stlVar.a;
        Object obj2 = fcyl.a;
        int i2 = stlVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = stlVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("VoiceMoodsTransportListener::onBeforeInsertion");
        try {
            stlVar.d = eieuVarH;
            stlVar.c = 1;
            Object objC = c(messageCoreData, stlVar);
            if (objC == obj2) {
                return obj2;
            }
            obj = objC;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v14, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        stm stmVar;
        Object next;
        MessagePartCoreData messagePartCoreData;
        Object obj;
        Object obj2;
        int i;
        if (fcxyVar instanceof stm) {
            stmVar = (stm) fcxyVar;
            int i2 = stmVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                stmVar.f = i2 - Integer.MIN_VALUE;
            } else {
                stmVar = new stm(this, fcxyVar);
            }
        }
        Object obj3 = stmVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = stmVar.f;
        if (i3 == 0) {
            fctl.b(obj3);
            if (j() && messageCoreData.cX()) {
                Iterator it = messageCoreData.M().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (dqct.c(((MessagePartCoreData) next).J())) {
                        break;
                    }
                }
                messagePartCoreData = (MessagePartCoreData) next;
                if (messagePartCoreData != null) {
                    ajvr ajvrVar = this.e;
                    anyv anyvVar = anyw.a;
                    anpj anpjVar = ((DefaultConversation) ajvrVar.L(new BugleConversationId(messageCoreData.A()), false)).d;
                    anpjVar.getClass();
                    aono aonoVar = aono.b;
                    stmVar.a = messageCoreData;
                    stmVar.b = messageCoreData;
                    stmVar.c = messagePartCoreData;
                    stmVar.f = 1;
                    Object objA = anyvVar.a(anpjVar, 2, aonoVar, stmVar);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    obj = objA;
                    obj2 = messageCoreData;
                }
            }
            return messageCoreData;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj4 = stmVar.c;
        Object obj5 = stmVar.b;
        obj2 = stmVar.a;
        fctl.b(obj3);
        messagePartCoreData = obj4;
        messageCoreData = obj5;
        obj = obj3;
        if (((Boolean) obj).booleanValue()) {
            civc civcVarB = messageCoreData.ac() != null ? civc.b(messageCoreData.ac()) : civc.a();
            civa civaVar = civa.VOICE_MOODS_NAMESPACE;
            dqcs dqcsVar = messagePartCoreData.J().c;
            if (dqcsVar == null) {
                dqcsVar = dqcs.a;
            }
            civcVarB.e(civaVar, GroupManagementRequest.DATA_TAG, Base64.encodeToString(dqcsVar.toByteArray(), 2));
            messageCoreData.bs(civcVarB.c());
            ((eksl) a.h()).q("Successfully serialized voice mood.");
        } else {
            Context context = this.c;
            dqcs dqcsVar2 = messagePartCoreData.J().c;
            if (dqcsVar2 == null) {
                dqcsVar2 = dqcs.a;
            }
            int iB = dqcv.b(dqcsVar2.c);
            if (iB == 0) {
                iB = 1;
            }
            switch (iB - 2) {
                case 2:
                    i = R.string.celebrate_mood_fallback_emoji;
                    break;
                case 3:
                    i = R.string.love_mood_fallback_emoji;
                    break;
                case 4:
                    i = R.string.laughing_mood_fallback_emoji;
                    break;
                case 5:
                    i = R.string.sobbing_mood_fallback_emoji;
                    break;
                case 6:
                    i = R.string.happy_mood_fallback_emoji;
                    break;
                case 7:
                    i = R.string.angry_mood_fallback_emoji;
                    break;
                case 8:
                    i = R.string.shocked_mood_fallback_emoji;
                    break;
                case 9:
                    i = R.string.annoyed_mood_fallback_emoji;
                    break;
                case 10:
                    i = R.string.sad_mood_fallback_emoji;
                    break;
                default:
                    i = R.string.no_mood_content_description;
                    break;
            }
            String string = context.getString(i);
            string.getClass();
            String string2 = context.getString(R.string.mood_fallback_text, string);
            string2.getClass();
            messageCoreData.aM(this.d.i(string2));
            messagePartCoreData.aJ(null);
            ((eksl) a.h()).q("Voice mood metadata was replaced with fallback text.");
        }
        sti stiVar = this.b;
        dqcs dqcsVar3 = messagePartCoreData.J().c;
        if (dqcsVar3 == null) {
            dqcsVar3 = dqcs.a;
        }
        int iB2 = dqcv.b(dqcsVar3.c);
        int i4 = iB2 != 0 ? iB2 : 1;
        ailn ailnVarA = ((aimb) stiVar.a.b()).a();
        ellh ellhVar = ellh.a;
        ellg ellgVar = (ellg) ellhVar.createBuilder();
        ellgVar.getClass();
        ellf ellfVar = ellf.VOICE_MOOD_EVENT;
        elgr.g(ellfVar, ellgVar);
        enln enlnVar = enln.a;
        enll enllVar = (enll) enlnVar.createBuilder();
        enllVar.getClass();
        eode.b(2, enllVar);
        eode.c(i4, enllVar);
        elgr.l(eode.a(enllVar), ellgVar);
        eiju eijuVarE = eijx.e(elgr.a(ellgVar).toBuilder());
        aioj aiojVar = aioj.LOG_SPEC_VOICE_MOOD_EVENTS;
        ailnVarA.i(eijuVarE, aiojVar);
        ailn ailnVarA2 = ((aimb) stiVar.b.b()).a();
        ellg ellgVar2 = (ellg) ellhVar.createBuilder();
        ellgVar2.getClass();
        elgr.g(ellfVar, ellgVar2);
        enll enllVar2 = (enll) enlnVar.createBuilder();
        enllVar2.getClass();
        eode.b(4, enllVar2);
        elgr.l(eode.a(enllVar2), ellgVar2);
        ailnVarA2.i(eijx.e(elgr.a(ellgVar2).toBuilder()), aiojVar);
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final /* synthetic */ void d(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final void e(final MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        if (j() && messageCoreData.cX()) {
            Optional optionalA = civb.a(messageCoreData.ac(), civa.VOICE_MOODS_NAMESPACE, GroupManagementRequest.DATA_TAG);
            final fdap fdapVar = new fdap() { // from class: stj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    String str = (String) obj;
                    str.getClass();
                    MessageCoreData messageCoreData2 = messageCoreData;
                    stn stnVar = this;
                    try {
                        MessagePartCoreData messagePartCoreDataH = messageCoreData2.H();
                        if (messagePartCoreDataH != null) {
                            dqbw dqbwVarJ = messagePartCoreDataH.J();
                            dqbwVarJ.getClass();
                            dqbv dqbvVar = (dqbv) dqbwVarJ.toBuilder();
                            dqbvVar.getClass();
                            byte[] bArrDecode = Base64.decode(str, 2);
                            dqcs dqcsVar = dqcs.a;
                            dqcs dqcsVar2 = (dqcs) evsn.parseFrom(dqcsVar, bArrDecode);
                            dqcsVar2.getClass();
                            dqbx.c(dqcsVar2, dqbvVar);
                            messagePartCoreDataH.aJ(dqbx.a(dqbvVar));
                            sti stiVar = stnVar.b;
                            dqcs dqcsVar3 = messagePartCoreDataH.J().c;
                            if (dqcsVar3 != null) {
                                dqcsVar = dqcsVar3;
                            }
                            int iB = dqcv.b(dqcsVar.c);
                            if (iB == 0) {
                                iB = 1;
                            }
                            ailn ailnVarA = ((aimb) stiVar.a.b()).a();
                            ellh ellhVar = ellh.a;
                            ellg ellgVar = (ellg) ellhVar.createBuilder();
                            ellgVar.getClass();
                            ellf ellfVar = ellf.VOICE_MOOD_EVENT;
                            elgr.g(ellfVar, ellgVar);
                            enln enlnVar = enln.a;
                            enll enllVar = (enll) enlnVar.createBuilder();
                            enllVar.getClass();
                            eode.b(3, enllVar);
                            eode.c(iB, enllVar);
                            elgr.l(eode.a(enllVar), ellgVar);
                            eiju eijuVarE = eijx.e(elgr.a(ellgVar).toBuilder());
                            aioj aiojVar = aioj.LOG_SPEC_VOICE_MOOD_EVENTS;
                            ailnVarA.i(eijuVarE, aiojVar);
                            ailn ailnVarA2 = ((aimb) stiVar.b.b()).a();
                            ellg ellgVar2 = (ellg) ellhVar.createBuilder();
                            ellgVar2.getClass();
                            elgr.g(ellfVar, ellgVar2);
                            enll enllVar2 = (enll) enlnVar.createBuilder();
                            enllVar2.getClass();
                            eode.b(5, enllVar2);
                            elgr.l(eode.a(enllVar2), ellgVar2);
                            ailnVarA2.i(eijx.e(elgr.a(ellgVar2).toBuilder()), aiojVar);
                        }
                    } catch (evtj e) {
                        ((eksl) ((eksl) stn.a.i()).g(e)).q("Failed to deserialize voice mood.");
                    }
                    return fctx.a;
                }
            };
            optionalA.ifPresent(new Consumer() { // from class: stk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    eksp ekspVar = stn.a;
                    fdapVar.invoke(obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final /* synthetic */ void f(MessageCoreData messageCoreData, MessageIdType messageIdType) {
        bayj.a(messageCoreData, messageIdType);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayk
    public final boolean j() {
        Object objE = aonl.g.e();
        objE.getClass();
        return ((Boolean) objE).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bayb
    public final /* synthetic */ void k(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
    }

    @Override // defpackage.bayb
    public final /* synthetic */ void g(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ void h(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ void i(MessageCoreData messageCoreData) {
    }

    @Override // defpackage.bayk
    public final /* synthetic */ Object b(MessageCoreData messageCoreData, List list, fcxy fcxyVar) {
        return messageCoreData;
    }
}
