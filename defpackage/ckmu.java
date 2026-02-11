package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.message.internal.CoreBugleMessageId;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import j$.util.function.Function$CC;
import java.util.Objects;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckmu implements ckmq {
    private static final eksp a = eksp.c("BugleReactions");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ckmu(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c9 A[Catch: ajlf -> 0x01e2, TryCatch #2 {ajlf -> 0x01e2, blocks: (B:46:0x0178, B:54:0x0197, B:55:0x019c, B:57:0x01a2, B:59:0x01b6, B:60:0x01b9, B:62:0x01c9, B:65:0x01cf, B:66:0x01e1), top: B:85:0x0178 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.ckmq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, ckmb ckmbVar, ckmc ckmcVar, epes epesVar, fcxy fcxyVar) throws Throwable {
        ckmt ckmtVar;
        ConversationIdType conversationIdTypeP;
        ckmb ckmbVar2;
        String str2;
        ckmc ckmcVar2;
        Conversation conversation;
        anhj anhjVarA;
        String str3;
        ckmc ckmcVar3;
        ckmn ckmnVar;
        int iOrdinal;
        Object objA;
        boolean z;
        if (fcxyVar instanceof ckmt) {
            ckmtVar = (ckmt) fcxyVar;
            int i = ckmtVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckmtVar.e = i - Integer.MIN_VALUE;
            } else {
                ckmtVar = new ckmt(this, fcxyVar);
            }
        }
        ckmt ckmtVar2 = ckmtVar;
        Object objA2 = ckmtVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = ckmtVar2.e;
        if (i2 == 0) {
            fctl.b(objA2);
            cbpy cbpyVar = (cbpy) this.d.b();
            str.getClass();
            final MessageIdType messageIdTypeB = bary.b(str);
            brdr brdrVarD = MessagesTable.d();
            brdrVarD.A("getConversationIdType");
            brdrVarD.f(new Function() { // from class: cbpv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((bran) obj).b;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.h(new Function() { // from class: cbpw
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    brec brecVar = (brec) obj;
                    brecVar.p(messageIdTypeB);
                    return brecVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            brdrVarD.y(1);
            dqqj dqqjVarP = brdrVarD.b().p();
            try {
                brap brapVar = (brap) dqqjVarP;
                if (brapVar.moveToFirst()) {
                    conversationIdTypeP = brapVar.p();
                    fczl.a(dqqjVarP, null);
                } else {
                    fczl.a(dqqjVarP, null);
                    ekrw ekrwVarJ = cbpy.a.j();
                    ekrwVarJ.X(eksq.a, "BugleDitto");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/ditto/DittoMapiAdapter", "getConversationIdType", 97, "DittoMapiAdapter.kt")).q("Unable to find a row with the given message ID.");
                    conversationIdTypeP = null;
                }
                if (conversationIdTypeP == null) {
                    throw new IllegalStateException("No conversation found for messageId.");
                }
                Conversation conversationA = ((ajln) cbpyVar.b.b()).a(new BugleConversationId(conversationIdTypeP), ajlm.MINIMAL);
                ckmtVar2.f = str;
                ckmbVar2 = ckmbVar;
                ckmtVar2.a = ckmbVar2;
                ckmtVar2.g = ckmcVar;
                ckmtVar2.b = conversationA;
                ckmtVar2.e = 1;
                objA2 = cbpyVar.a(conversationA, epesVar, ckmtVar2);
                if (objA2 != fcylVar) {
                    str2 = str;
                    ckmcVar2 = ckmcVar;
                    conversation = conversationA;
                }
                return fcylVar;
            } finally {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ckmcVar3 = (ckmc) ckmtVar2.a;
                str3 = ckmtVar2.f;
                try {
                    fctl.b(objA2);
                } catch (ajlf e) {
                    e = e;
                    eksl ekslVar = (eksl) ((eksl) a.j()).g(e);
                    ekslVar.X(ckmz.c, str3);
                    ekslVar.X(ckmz.g, ckmcVar3);
                    ekslVar.X(ckmz.f, emqr.DITTO_CONVERSATION_VIEW_SELECTION_BAR);
                    ekslVar.q("Failed to send reaction.");
                    return Boolean.valueOf(z);
                }
                return Boolean.valueOf(z);
            }
            Object obj = ckmtVar2.b;
            ckmc ckmcVar4 = ckmtVar2.g;
            ckmbVar2 = (ckmb) ckmtVar2.a;
            String str4 = ckmtVar2.f;
            fctl.b(objA2);
            ckmcVar2 = ckmcVar4;
            str2 = str4;
            conversation = obj;
        }
        if (!((Boolean) objA2).booleanValue()) {
            ((eksl) a.j()).q("Failed to set active self identity. Will not send reaction.");
            return false;
        }
        fhaz fhazVarA = cqdr.a();
        str2.getClass();
        CoreBugleMessageId coreBugleMessageId = new CoreBugleMessageId(bary.b(str2), -1L);
        ckml ckmlVarB = ckml.b(ckmbVar2.e);
        if (ckmlVarB == null) {
            ckmlVarB = ckml.UNRECOGNIZED;
        }
        if (ckmlVarB == ckml.EMOTIFY) {
            dnwn dnwnVar = ckmbVar2.b == 101 ? (dnwn) ckmbVar2.c : dnwn.a;
            dnwnVar.getClass();
            anhjVarA = anhp.b(dnwr.i(dnwnVar));
        } else {
            String str5 = ckmbVar2.d;
            str5.getClass();
            anhjVarA = anhp.a(str5);
        }
        eksl ekslVar2 = (eksl) a.h();
        ekslVar2.X(ckmz.c, str2);
        ekslVar2.X(ckmz.g, ckmcVar2);
        ekslVar2.X(ckmz.f, emqr.DITTO_CONVERSATION_VIEW_SELECTION_BAR);
        ekslVar2.q("Queueing ditto reaction for sending.");
        anhj anhjVar = anhjVarA;
        try {
            ckmnVar = ckmn.DITTO_REACTION_BAR;
            fhazVarA.getClass();
            ckmtVar2.f = str2;
            ckmtVar2.a = ckmcVar2;
            ckmtVar2.g = null;
            ckmtVar2.b = null;
            ckmtVar2.e = 2;
            iOrdinal = ckmcVar2.ordinal();
        } catch (ajlf e2) {
            e = e2;
            str3 = str2;
            ckmcVar3 = ckmcVar2;
            eksl ekslVar3 = (eksl) ((eksl) a.j()).g(e);
            ekslVar3.X(ckmz.c, str3);
            ekslVar3.X(ckmz.g, ckmcVar3);
            ekslVar3.X(ckmz.f, emqr.DITTO_CONVERSATION_VIEW_SELECTION_BAR);
            ekslVar3.q("Failed to send reaction.");
            return Boolean.valueOf(z);
        }
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                ajmh ajmhVarC = conversation.c();
                ajmhVarC.getClass();
                objA = ajmi.a(ajmhVarC, coreBugleMessageId, anhjVar, ckmnVar, fhazVarA, ckmtVar2);
                if (objA != fcyl.a) {
                    objA = fctx.a;
                }
                z = objA != fcylVar;
                return fcylVar;
            }
            if (iOrdinal == 2) {
                ajmh ajmhVarC2 = conversation.c();
                ajmhVarC2.getClass();
                objA = ajmi.b(ajmhVarC2, coreBugleMessageId, anhjVar, ckmnVar, fhazVarA, null, ckmtVar2);
                if (objA != fcyl.a) {
                    objA = fctx.a;
                }
                if (objA != fcylVar) {
                }
                return fcylVar;
            }
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new fctg();
                }
            }
            ajmh ajmhVarC3 = conversation.c();
            ajmhVarC3.getClass();
            objA = ajmi.a(ajmhVarC3, coreBugleMessageId, anhjVar, ckmnVar, fhazVarA, ckmtVar2);
            if (objA != fcyl.a) {
            }
            if (objA != fcylVar) {
            }
            return fcylVar;
            return Boolean.valueOf(z);
        }
        Objects.toString(ckmcVar2);
        throw new IllegalArgumentException("Cannot send reaction with action: ".concat(String.valueOf(ckmcVar2)));
    }
}
