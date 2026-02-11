package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.SuggestionData;
import com.google.android.apps.messaging.shared.datamodel.data.suggestions.impl.SmartSuggestionItemSuggestionData;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crgm implements crbb {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl");
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    private final fcyh e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crgm(fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        fcyhVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.e = fcyhVar;
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.c = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbb
    public final emig a(MessageCoreData messageCoreData) {
        ParticipantsTable.BindData bindDataB;
        return (messageCoreData == null || (bindDataB = ((bbca) this.f.b()).b(messageCoreData.aB())) == null) ? emig.UNKNOWN_REPLY_MODE : bbdl.k(bindDataB) ? emig.CONTINUATION : emig.REPLY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbb
    public final ezdx b(List list, boolean z, boolean z2) {
        String strAB;
        String strValueOf;
        list.getClass();
        HashMap map = new HashMap();
        ezdw ezdwVar = (ezdw) ezdx.a.createBuilder();
        ezdwVar.getClass();
        bbca bbcaVar = (bbca) this.f.b();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strAB2 = ((MessageCoreData) it.next()).aB();
            if (strAB2 != null) {
                arrayList.add(strAB2);
            }
        }
        Map mapN = bbcaVar.n(arrayList);
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                MessageCoreData messageCoreData = (MessageCoreData) list.get(size);
                if (!byed.g(messageCoreData.k()) && (strAB = messageCoreData.aB()) != null) {
                    long jO = messageCoreData.o();
                    ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) mapN.get(strAB);
                    if (bindData == null || !bbdl.k(bindData)) {
                        String strValueOf2 = (String) map.get(strAB);
                        if (strValueOf2 == null) {
                            strValueOf2 = String.valueOf(map.size() + 1);
                            map.put(strAB, strValueOf2);
                        }
                        strValueOf = strValueOf2;
                    } else {
                        strValueOf = z ? String.valueOf(((cqpz) this.g.b()).c("android_id", 0L)) : "0";
                    }
                    if (z2) {
                        jO = ((jO + 30000) / 60000) * 60000;
                    }
                    ezdu ezduVar = (ezdu) ezdv.a.createBuilder();
                    ezduVar.copyOnWrite();
                    ezdv ezdvVar = (ezdv) ezduVar.instance;
                    strValueOf.getClass();
                    ezdvVar.d = strValueOf;
                    ezduVar.copyOnWrite();
                    ((ezdv) ezduVar.instance).e = jO * 1000;
                    MessageIdType messageIdTypeC = messageCoreData.C();
                    ArrayList arrayList2 = cqyx.a(messageIdTypeC).d;
                    cqce cqceVar = cpez.a;
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            ezds ezdsVar = (ezds) it2.next();
                            eyzy eyzyVarB = eyzy.b(ezdsVar.e);
                            if (eyzyVarB == null) {
                                eyzyVarB = eyzy.UNRECOGNIZED;
                            }
                            if (eyzyVarB == eyzy.ASSISTANT_ANNOTATION && ezdsVar.c == 10) {
                                ezbh ezbhVar = ezbh.a;
                                ezduVar.copyOnWrite();
                                ezdv ezdvVar2 = (ezdv) ezduVar.instance;
                                ezbhVar.getClass();
                                ezdvVar2.c = ezbhVar;
                                ezdvVar2.b = 34;
                                break;
                            }
                        } else {
                            String strAs = messageCoreData.as();
                            if (strAs != null) {
                                ezduVar.copyOnWrite();
                                ezdv ezdvVar3 = (ezdv) ezduVar.instance;
                                ezdvVar3.b = 30;
                                ezdvVar3.c = strAs;
                            }
                        }
                    }
                    if (size == 0) {
                        ekrw ekrwVarE = d.e();
                        ekrwVarE.X(eksq.a, "Bugle");
                        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl", "createMessageStream", 244, "SmartsConversationInfoImpl.kt")).r("annotations for target message: %d", arrayList2.size());
                    }
                    ezduVar.a(arrayList2);
                    crif crifVar = (crif) this.h.b();
                    messageIdTypeC.getClass();
                    ekgb ekgbVarB = crifVar.b(messageIdTypeC);
                    ArrayList arrayList3 = new ArrayList();
                    ekqh it3 = ekgbVarB.iterator();
                    while (it3.hasNext()) {
                        SuggestionData suggestionData = (SuggestionData) it3.next();
                        if (suggestionData instanceof SmartSuggestionItemSuggestionData) {
                            arrayList3.add(((SmartSuggestionItemSuggestionData) suggestionData).c);
                        }
                    }
                    ezduVar.copyOnWrite();
                    ezdv ezdvVar4 = (ezdv) ezduVar.instance;
                    evtg evtgVar = ezdvVar4.g;
                    if (!evtgVar.c()) {
                        ezdvVar4.g = evsn.mutableCopy(evtgVar);
                    }
                    evpz.addAll(arrayList3, ezdvVar4.g);
                    ezdwVar.copyOnWrite();
                    ezdx ezdxVar = (ezdx) ezdwVar.instance;
                    ezdv ezdvVar5 = (ezdv) ezduVar.build();
                    ezdvVar5.getClass();
                    ezdxVar.a();
                    ezdxVar.b.add(ezdvVar5);
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
        }
        evsn evsnVarBuild = ezdwVar.build();
        evsnVarBuild.getClass();
        return (ezdx) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.crbb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        crgl crglVar;
        if (fcxyVar instanceof crgl) {
            crglVar = (crgl) fcxyVar;
            int i = crglVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crglVar.c = i - Integer.MIN_VALUE;
            } else {
                crglVar = new crgl(this, fcxyVar);
            }
        }
        Object objA = crglVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crglVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ezgl ezglVar = (ezgl) ezgm.a.createBuilder();
            ezglVar.getClass();
            if (!((Boolean) ((cczi) tet.b.get()).e()).booleanValue() && !((Boolean) ((cczi) czzm.a.get()).e()).booleanValue()) {
                evsn evsnVarBuild = ezglVar.build();
                evsnVarBuild.getClass();
                return (ezgm) evsnVarBuild;
            }
            fcyh fcyhVarA = eicg.a(this.e);
            crgk crgkVar = new crgk(null, conversationIdType, ezglVar, this);
            crglVar.c = 1;
            objA = fdin.a(fcyhVarA, crgkVar, crglVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return (ezgm) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbb
    public final boolean d(final List list, final int i, final String str) {
        list.getClass();
        if (list.size() < i) {
            ekrw ekrwVarJ = d.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl", "isConversationEligibleForSmartReplies", 68, "SmartsConversationInfoImpl.kt")).p(new ekri() { // from class: crgf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ekri
                public final Object a() {
                    String str2 = String.format(str, Arrays.copyOf(new Object[]{fdgn.c("\n            The conversation's last messages list size (" + list.size() + ") \n            is less than minimum required (" + i + ")\n          ", "|")}, 1));
                    str2.getClass();
                    return str2;
                }
            });
            return false;
        }
        final MessageCoreData messageCoreData = (MessageCoreData) list.get(0);
        if (messageCoreData == null) {
            ekrw ekrwVarI = d.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl", "isConversationEligibleForSmartReplies", 86, "SmartsConversationInfoImpl.kt")).p(new ekri() { // from class: crgg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ekri
                public final Object a() {
                    String str2 = String.format(str, Arrays.copyOf(new Object[]{"The conversation's latest message is null"}, 1));
                    str2.getClass();
                    return str2;
                }
            });
            return false;
        }
        if (byed.g(messageCoreData.k())) {
            ekrw ekrwVarI2 = d.i();
            ekrwVarI2.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarI2.h("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl", "isConversationEligibleForSmartReplies", 96, "SmartsConversationInfoImpl.kt")).p(new ekri() { // from class: crgh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ekri
                public final Object a() {
                    String str2 = String.format(str, Arrays.copyOf(new Object[]{"The conversation's latest message is a tombstone message"}, 1));
                    str2.getClass();
                    return str2;
                }
            });
            return false;
        }
        ParticipantsTable.BindData bindDataB = ((bbca) this.f.b()).b(messageCoreData.aB());
        if (bindDataB == null) {
            ekrw ekrwVarJ2 = d.j();
            ekrwVarJ2.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl", "isConversationEligibleForSmartReplies", 112, "SmartsConversationInfoImpl.kt")).p(new ekri() { // from class: crgi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ekri
                public final Object a() {
                    String str2 = String.format(str, Arrays.copyOf(new Object[]{"No participant data for latest participant: ".concat(String.valueOf(messageCoreData.aB()))}, 1));
                    str2.getClass();
                    return str2;
                }
            });
            return false;
        }
        if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
            if (bindDataB.p() == 3) {
                return false;
            }
            ekgb ekgbVarE = bbca.e(messageCoreData.A());
            ekgbVarE.getClass();
            ParticipantsTable.BindData bindData = (ParticipantsTable.BindData) fcva.Y(ekgbVarE);
            if (bindData != null && bindData.p() == 3) {
                return false;
            }
        }
        if (!bbbd.m(bindDataB)) {
            return (bbbe.d(bindDataB) || bindDataB.aa()) ? false : true;
        }
        ekrw ekrwVarI3 = d.i();
        ekrwVarI3.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarI3.h("com/google/android/apps/messaging/shared/util/p2p/impl/SmartsConversationInfoImpl", "isConversationEligibleForSmartReplies", 144, "SmartsConversationInfoImpl.kt")).p(new ekri() { // from class: crgj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ekri
            public final Object a() {
                String str2 = String.format(str, Arrays.copyOf(new Object[]{"IncomingOnly participant: ".concat(String.valueOf(messageCoreData.aB()))}, 1));
                str2.getClass();
                return str2;
            }
        });
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crbb
    public final boolean e(MessageCoreData messageCoreData) {
        messageCoreData.getClass();
        ParticipantsTable.BindData bindDataB = ((bbca) this.f.b()).b(messageCoreData.aB());
        if (bindDataB != null) {
            return bbdl.k(bindDataB);
        }
        return false;
    }
}
