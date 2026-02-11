package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crcm implements crbi {
    public final fcsu a;
    public final fcsu b;
    public final fcyh c;
    public final fdjx d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    private final fcyh h;
    private final fdjx i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crcm(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fcyh fcyhVar2, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcyhVar;
        this.h = fcyhVar2;
        this.d = fdjxVar;
        this.i = fdjxVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final eiju a(MessageIdType messageIdType, ConversationIdType conversationIdType, ezgd ezgdVar, elpn elpnVar) {
        messageIdType.getClass();
        conversationIdType.getClass();
        ezgdVar.getClass();
        elpnVar.getClass();
        return auvw.c(this.i, fcyi.a, fdjz.a, new crbt(this, messageIdType, conversationIdType, ezgdVar, elpnVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final eiju b(boolean z, MessageCoreData messageCoreData, elny elnyVar) {
        elnyVar.getClass();
        return auvw.c(this.i, fcyi.a, fdjz.a, new crbv(this, z, messageCoreData, elnyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final eiju c(MessageCoreData messageCoreData, elny elnyVar) {
        elnyVar.getClass();
        return auvw.c(this.i, fcyi.a, fdjz.a, new crcb(this, messageCoreData, elnyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final eiju d(ConversationIdType conversationIdType, long j, elny elnyVar) {
        conversationIdType.getClass();
        elnyVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new crca(this, conversationIdType, j, elnyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final eiju e(SuggestionData suggestionData, elqn elqnVar, eyzv eyzvVar, boolean z, float f, Boolean bool, Boolean bool2) {
        suggestionData.getClass();
        elqnVar.getClass();
        eyzvVar.getClass();
        return auvw.c(this.i, fcyi.a, fdjz.a, new crcf(this, suggestionData, elqnVar, eyzvVar, z, f, bool, bool2, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final Object f(String str, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.h), new crbp(null, this, str), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.crbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(MessageIdType messageIdType, ConversationIdType conversationIdType, ezgd ezgdVar, elpn elpnVar, fcxy fcxyVar) throws Throwable {
        crbs crbsVar;
        ConversationIdType conversationIdType2;
        ezgd ezgdVar2;
        elpn elpnVar2;
        String str;
        crcp crcpVar;
        if (fcxyVar instanceof crbs) {
            crbsVar = (crbs) fcxyVar;
            int i = crbsVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                crbsVar.h = i - Integer.MIN_VALUE;
            } else {
                crbsVar = new crbs(this, fcxyVar);
            }
        }
        Object objA = crbsVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = crbsVar.h;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.c);
            crbr crbrVar = new crbr(null, this, messageIdType);
            crbsVar.a = messageIdType;
            crbsVar.b = conversationIdType;
            crbsVar.c = ezgdVar;
            crbsVar.d = elpnVar;
            crbsVar.h = 1;
            objA = fdin.a(fcyhVarA, crbrVar, crbsVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = crbsVar.e;
            String str2 = (String) crbsVar.d;
            elpn elpnVar3 = (elpn) crbsVar.c;
            ezgd ezgdVar3 = (ezgd) crbsVar.b;
            ConversationIdType conversationIdType3 = (ConversationIdType) crbsVar.a;
            fctl.b(objA);
            crcpVar = obj;
            str = str2;
            elpnVar2 = elpnVar3;
            ezgdVar2 = ezgdVar3;
            conversationIdType2 = conversationIdType3;
            crcpVar.b((emig) objA, eyzv.CONVERSATION_VIEW, str, conversationIdType2, ezgdVar2, elpnVar2);
            return fctx.a;
        }
        elpnVar = (elpn) crbsVar.d;
        ezgdVar = (ezgd) crbsVar.c;
        conversationIdType = (ConversationIdType) crbsVar.b;
        messageIdType = (MessageIdType) crbsVar.a;
        fctl.b(objA);
        MessageCoreData messageCoreData = (MessageCoreData) objA;
        if (messageCoreData == null) {
            return fctx.a;
        }
        fcsu fcsuVar = this.g;
        String strC = crbh.c(messageCoreData);
        crcp crcpVar2 = (crcp) fcsuVar.b();
        fdkf fdkfVarP = p(messageIdType);
        crbsVar.a = conversationIdType;
        crbsVar.b = ezgdVar;
        crbsVar.c = elpnVar;
        crbsVar.d = strC;
        crbsVar.e = crcpVar2;
        crbsVar.h = 2;
        Object objC = fdkfVarP.c(crbsVar);
        if (objC != fcylVar) {
            conversationIdType2 = conversationIdType;
            ezgdVar2 = ezgdVar;
            elpnVar2 = elpnVar;
            str = strC;
            crcpVar = crcpVar2;
            objA = objC;
            crcpVar.b((emig) objA, eyzv.CONVERSATION_VIEW, str, conversationIdType2, ezgdVar2, elpnVar2);
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final Object h(SuggestionData suggestionData, elqn elqnVar, eyzv eyzvVar, boolean z, float f, Boolean bool, Boolean bool2, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.h), new crcc(null, suggestionData, this, eyzvVar, elqnVar, z, f, bool, bool2), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final Object i(final aldl aldlVar, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.h), new crcg(null, this, barn.b(aldlVar.c), (long) aldlVar.f, new fdap() { // from class: crbj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Uri uri = (Uri) obj;
                uri.getClass();
                evtg evtgVar = aldlVar.d;
                evtgVar.getClass();
                boolean z = false;
                if (!evtgVar.isEmpty()) {
                    Iterator<E> it = evtgVar.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (fdbq.f((String) it.next(), uri.toString())) {
                            z = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }), fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objA != fcylVar) {
            objA = fctx.a;
        }
        return objA == fcylVar ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final void j(MessageIdType messageIdType, ConversationIdType conversationIdType, ezgd ezgdVar, elpn elpnVar) {
        elpnVar.getClass();
        auvw.k(this.i, null, null, new crbo(this, messageIdType, conversationIdType, ezgdVar, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final Object k(Long l, boolean z, ConversationIdType conversationIdType, ezah ezahVar, elpn elpnVar) {
        l.longValue();
        ((crcp) this.g.b()).a(z ? emig.REPLY : emig.CONTINUATION, eyzv.CONVERSATION_VIEW, crbh.b(l.longValue()), conversationIdType, ezahVar, elpnVar);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r14v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.crbi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        crbz crbzVar;
        MessageCoreData messageCoreData2;
        MessageCoreData messageCoreData3;
        List list;
        crcp crcpVar;
        Object objC;
        emig emigVar;
        MessageCoreData messageCoreData4;
        elny elnyVar;
        List list2;
        if (fcxyVar instanceof crbz) {
            crbzVar = (crbz) fcxyVar;
            int i = crbzVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                crbzVar.f = i - Integer.MIN_VALUE;
            } else {
                crbzVar = new crbz(this, fcxyVar);
            }
        }
        Object objA = crbzVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = crbzVar.f;
        if (i2 == 0) {
            fctl.b(objA);
            if (!((crlk) this.f.b()).b() || messageCoreData == null) {
                return fctx.a;
            }
            MessageIdType messageIdTypeC = messageCoreData.C();
            messageIdTypeC.getClass();
            fcyh fcyhVarA = eicg.a(this.c);
            crbx crbxVar = new crbx(null, this, messageIdTypeC);
            crbzVar.a = messageCoreData;
            crbzVar.f = 1;
            objA = fdin.a(fcyhVarA, crbxVar, crbzVar);
            messageCoreData2 = messageCoreData;
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = crbzVar.c;
                elny elnyVar2 = crbzVar.h;
                emig emigVar2 = crbzVar.g;
                crcpVar = (crcp) crbzVar.b;
                Object obj2 = crbzVar.a;
                fctl.b(objA);
                messageCoreData4 = obj2;
                elnyVar = elnyVar2;
                emigVar = emigVar2;
                list2 = obj;
                crcpVar.e(emigVar, elnyVar, list2, (List) objA, messageCoreData4);
                return fctx.a;
            }
            List list3 = (List) crbzVar.b;
            Object obj3 = crbzVar.a;
            fctl.b(objA);
            messageCoreData3 = obj3;
            list = list3;
            emig emigVar3 = (emig) objA;
            crcpVar = (crcp) this.g.b();
            elny elnyVar3 = elny.INCOMING;
            list.size();
            fdkf fdkfVarO = o(messageCoreData3);
            crbzVar.a = messageCoreData3;
            crbzVar.b = crcpVar;
            crbzVar.g = emigVar3;
            crbzVar.h = elnyVar3;
            crbzVar.c = list;
            crbzVar.f = 3;
            objC = fdkfVarO.c(crbzVar);
            if (objC != fcylVar) {
                emigVar = emigVar3;
                objA = objC;
                messageCoreData4 = messageCoreData3;
                elnyVar = elnyVar3;
                list2 = list;
                crcpVar.e(emigVar, elnyVar, list2, (List) objA, messageCoreData4);
                return fctx.a;
            }
            return fcylVar;
        }
        Object obj4 = crbzVar.a;
        fctl.b(objA);
        messageCoreData2 = obj4;
        List list4 = (List) objA;
        fcyh fcyhVarA2 = eicg.a(this.c);
        crby crbyVar = new crby(null, this, messageCoreData2);
        crbzVar.a = messageCoreData2;
        crbzVar.b = list4;
        crbzVar.f = 2;
        Object objA2 = fdin.a(fcyhVarA2, crbyVar, crbzVar);
        if (objA2 != fcylVar) {
            messageCoreData3 = messageCoreData2;
            list = list4;
            objA = objA2;
            emig emigVar32 = (emig) objA;
            crcpVar = (crcp) this.g.b();
            elny elnyVar32 = elny.INCOMING;
            list.size();
            fdkf fdkfVarO2 = o(messageCoreData3);
            crbzVar.a = messageCoreData3;
            crbzVar.b = crcpVar;
            crbzVar.g = emigVar32;
            crbzVar.h = elnyVar32;
            crbzVar.c = list;
            crbzVar.f = 3;
            objC = fdkfVarO2.c(crbzVar);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbi
    public final /* synthetic */ eiju m(SuggestionData suggestionData, elqn elqnVar, eyzv eyzvVar) {
        suggestionData.getClass();
        elqnVar.getClass();
        eyzvVar.getClass();
        return e(suggestionData, elqnVar, eyzvVar, false, -1.0f, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(MessageIdType messageIdType, fcxy fcxyVar) throws Throwable {
        crbn crbnVar;
        if (fcxyVar instanceof crbn) {
            crbnVar = (crbn) fcxyVar;
            int i = crbnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crbnVar.c = i - Integer.MIN_VALUE;
            } else {
                crbnVar = new crbn(this, fcxyVar);
            }
        }
        Object objA = crbnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crbnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.c);
            crbm crbmVar = new crbm(null, this, messageIdType);
            crbnVar.c = 1;
            objA = fdin.a(fcyhVarA, crbmVar, crbnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        List list = (List) objA;
        if (((Boolean) crbf.e.e()).booleanValue()) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (bbfa.c((SuggestionData) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdkf o(MessageCoreData messageCoreData) {
        if (!((Boolean) ((cczi) crbf.ae.get()).e()).booleanValue()) {
            int i = ekgb.d;
            return fdje.a(ekoe.a);
        }
        crif crifVar = (crif) this.b.b();
        fdjx fdjxVar = this.d;
        fcyi fcyiVar = fcyi.a;
        return fdin.b(fdjxVar, eicg.a(fcyiVar), fdjz.a, new crbk(null, crifVar, messageCoreData));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdkf p(MessageIdType messageIdType) {
        crbb crbbVar = (crbb) this.e.b();
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return fdin.b(this.d, eicg.a(fcyiVar), fdjzVar, new crbl(null, crbbVar, this, messageIdType));
    }
}
