package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crvu implements crvm {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl");
    private final Context b;
    private final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crvu(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final crwi h(crxh crxhVar) {
        int iOrdinal = crxhVar.ordinal();
        if (iOrdinal == 0) {
            return crwi.CONVERSATION_SUBSCRIPTION_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return crwi.SUBSCRIBE_SENT;
        }
        if (iOrdinal == 2) {
            return crwi.UNSUBSCRIBE_SENT;
        }
        if (iOrdinal == 3) {
            return crwi.UNRECOGNIZED;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final crws i(crxh crxhVar) {
        int iOrdinal = crxhVar.ordinal();
        if (iOrdinal == 0) {
            return crws.CONVERSATION_TOOLSTONE_STATE_UNSPECIFIED;
        }
        if (iOrdinal == 1) {
            return crws.HIDE;
        }
        if (iOrdinal == 2) {
            return crws.HIDE;
        }
        if (iOrdinal == 3) {
            return crws.UNRECOGNIZED;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean j(ResolvedRecipient resolvedRecipient, ajlk ajlkVar) {
        return resolvedRecipient.g().A() && ajlkVar.c() == ajlj.RBM;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crvm
    public final crwi a(crxh crxhVar) {
        crxhVar.getClass();
        return h(crxhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crvm
    public final eiju b(Conversation conversation) {
        return auvw.c(this.c, fcyi.a, fdjz.a, new crvr(this, conversation, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crvm
    public final eiju c(Conversation conversation, crwz crwzVar, String str, crvz crvzVar) {
        crwzVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new crvt(this, conversation, crwzVar, str, crvzVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(crxh crxhVar, ResolvedRecipient resolvedRecipient, ajlk ajlkVar, crwz crwzVar, String str, fcxy fcxyVar) throws Throwable {
        crvo crvoVar;
        if (fcxyVar instanceof crvo) {
            crvoVar = (crvo) fcxyVar;
            int i = crvoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                crvoVar.c = i - Integer.MIN_VALUE;
            } else {
                crvoVar = new crvo(this, fcxyVar);
            }
        }
        Object obj = crvoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = crvoVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (!j(resolvedRecipient, ajlkVar)) {
                    return false;
                }
                crwt crwtVar = (crwt) crwu.a.createBuilder();
                crwtVar.getClass();
                crwy crwyVar = (crwy) crxa.a.createBuilder();
                crwyVar.getClass();
                crxhVar.getClass();
                crwyVar.copyOnWrite();
                ((crxa) crwyVar.instance).c = crxhVar.a();
                crwzVar.getClass();
                crwyVar.copyOnWrite();
                ((crxa) crwyVar.instance).d = crwzVar.a();
                String strD = cpge.d(this.b);
                strD.getClass();
                crwyVar.copyOnWrite();
                ((crxa) crwyVar.instance).b = strD;
                if (str != null) {
                    crwyVar.copyOnWrite();
                    ((crxa) crwyVar.instance).e = str;
                }
                evsn evsnVarBuild = crwyVar.build();
                evsnVarBuild.getClass();
                crwtVar.copyOnWrite();
                crwu crwuVar = (crwu) crwtVar.instance;
                crwuVar.c = (crxa) evsnVarBuild;
                crwuVar.b = 1;
                evsn evsnVarBuild2 = crwtVar.build();
                evsnVarBuild2.getClass();
                crwu crwuVar2 = (crwu) evsnVarBuild2;
                crwv crwvVar = (crwv) this.d.b();
                crvoVar.c = 1;
                if (crwvVar.a(crwuVar2, resolvedRecipient, ajlkVar, crvoVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
            return true;
        } catch (IllegalArgumentException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleSpam");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl", "sendChatbotSubscriptionProtoMessage", 214, "ChatbotSubscriptionManagerImpl.kt")).q("Invalid inputs for sending proto message.");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v13, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x016a, code lost:
    
        if (defpackage.fdxs.c(r0, r2) == r3) goto L75;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(crxh crxhVar, Conversation conversation, ResolvedRecipient resolvedRecipient, ajlk ajlkVar, fcxy fcxyVar) throws Throwable {
        crvp crvpVar;
        final String str;
        amwf amwfVar;
        crxh crxhVar2;
        Conversation conversation2;
        Optional optionalG;
        Optional optionalO;
        ajlx ajlxVar;
        if (fcxyVar instanceof crvp) {
            crvpVar = (crvp) fcxyVar;
            int i = crvpVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                crvpVar.d = i - Integer.MIN_VALUE;
            } else {
                crvpVar = new crvp(this, fcxyVar);
            }
        }
        Object objC = crvpVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = crvpVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (j(resolvedRecipient, ajlkVar) && !((Boolean) ((cczi) crvx.f.get()).e()).booleanValue()) {
                return false;
            }
            aoer aoerVarH = ajlkVar.h();
            alqm alqmVar = (aoerVarH == null || (optionalO = aoerVarH.o()) == null) ? null : (alqm) fdct.b(optionalO);
            String str2 = (alqmVar == null || (optionalG = alqmVar.g()) == null) ? null : (String) fdct.b(optionalG);
            if (str2 != null) {
                Map map = crvy.a;
                crxhVar.getClass();
                int iOrdinal = crxhVar.ordinal();
                if (iOrdinal == 1) {
                    str = (String) crvy.a.get(str2);
                } else {
                    if (iOrdinal != 2) {
                        Objects.toString(crxhVar);
                        throw new IllegalArgumentException("Unknown action: ".concat(crxhVar.toString()));
                    }
                    str = (String) crvy.b.get(str2);
                }
                if (str != null) {
                    amwfVar = new amwf() { // from class: crvn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.amwf
                        public final /* synthetic */ ekgb a() {
                            int i3 = ekgb.d;
                            return ekoe.a;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.amwf, defpackage.amvr
                        public final /* synthetic */ String b() {
                            return "text/plain";
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.amwf
                        public final String c() {
                            return str;
                        }
                    };
                }
                if (amwfVar != null) {
                    return false;
                }
                try {
                    ajlu ajluVarA = conversation.a();
                    ajna ajnaVar = ajna.BEST_AVAILABLE;
                    int i3 = ekgb.d;
                    ekgb ekgbVar = ekoe.a;
                    amie amieVarA = ((amif) this.g.b()).a();
                    elny elnyVar = elny.CHATBOT_SUBSCRIPTION;
                    eiju eijuVarK = ajluVarA.k(ajnaVar, amwfVar, ekgbVar, null, null, amieVarA, elnyVar, cqdr.a(), null);
                    eijuVarK.getClass();
                    crxhVar2 = crxhVar;
                    try {
                        crvpVar.e = crxhVar2;
                        conversation2 = conversation;
                        try {
                            crvpVar.a = conversation2;
                            crvpVar.d = 1;
                            objC = fdxs.c(eijuVarK, crvpVar);
                        } catch (ajlf e) {
                            e = e;
                            ekrw ekrwVarJ = a.j();
                            ekrwVarJ.X(eksq.a, "BugleSpam");
                            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl", "sendVisibleSubscriptionMessage", 259, "ChatbotSubscriptionManagerImpl.kt")).t("Failed to send message for action: %s", crxhVar2);
                            ajlxVar = null;
                            if (ajlxVar != null) {
                            }
                        }
                    } catch (ajlf e2) {
                        e = e2;
                        conversation2 = conversation;
                        ekrw ekrwVarJ2 = a.j();
                        ekrwVarJ2.X(eksq.a, "BugleSpam");
                        ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl", "sendVisibleSubscriptionMessage", 259, "ChatbotSubscriptionManagerImpl.kt")).t("Failed to send message for action: %s", crxhVar2);
                        ajlxVar = null;
                        if (ajlxVar != null) {
                        }
                    }
                } catch (ajlf e3) {
                    e = e3;
                    crxhVar2 = crxhVar;
                }
                if (objC == fcylVar) {
                    return fcylVar;
                }
                ajlxVar = (ajlx) objC;
            }
            amwfVar = null;
            if (amwfVar != null) {
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return true;
            }
            Object obj = crvpVar.a;
            crxh crxhVar3 = crvpVar.e;
            try {
                fctl.b(objC);
                conversation2 = obj;
                crxhVar2 = crxhVar3;
                ajlxVar = (ajlx) objC;
            } catch (ajlf e4) {
                e = e4;
                conversation2 = obj;
                crxhVar2 = crxhVar3;
                ekrw ekrwVarJ22 = a.j();
                ekrwVarJ22.X(eksq.a, "BugleSpam");
                ((ekrd) ((ekrd) ekrwVarJ22).g(e).h("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl", "sendVisibleSubscriptionMessage", 259, "ChatbotSubscriptionManagerImpl.kt")).t("Failed to send message for action: %s", crxhVar2);
                ajlxVar = null;
                if (ajlxVar != null) {
                }
            }
        }
        if (ajlxVar != null) {
            return false;
        }
        eiju eijuVarB = conversation2.b().b(ajlxVar);
        eijuVarB.getClass();
        crvpVar.e = null;
        crvpVar.a = null;
        crvpVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x018b, code lost:
    
        if (r12.d(r13, r6) == r0) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Conversation conversation, fcxy fcxyVar) {
        crvq crvqVar;
        Object objC;
        ResolvedRecipient resolvedRecipient;
        Conversation conversation2;
        ajlk ajlkVar;
        boolean zBooleanValue;
        ResolvedRecipient resolvedRecipient2;
        ajlk ajlkVar2;
        crvu crvuVar;
        Object objD;
        boolean z;
        boolean z2;
        if (fcxyVar instanceof crvq) {
            crvqVar = (crvq) fcxyVar;
            int i = crvqVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                crvqVar.h = i - Integer.MIN_VALUE;
            } else {
                crvqVar = new crvq(this, fcxyVar);
            }
        }
        crvq crvqVar2 = crvqVar;
        Object objC2 = crvqVar2.f;
        fcyl fcylVar = fcyl.a;
        switch (crvqVar2.h) {
            case 0:
                fctl.b(objC2);
                if (!((Boolean) ((cczi) crvx.a.get()).e()).booleanValue()) {
                    return false;
                }
                eiju eijuVarB = ((DefaultConversation) conversation).d.b();
                eijuVarB.getClass();
                crvqVar2.a = conversation;
                crvqVar2.h = 1;
                objC2 = fdxs.c(eijuVarB, crvqVar2);
                if (objC2 != fcylVar) {
                    objC2.getClass();
                    ResolvedRecipient resolvedRecipient3 = (ResolvedRecipient) fcva.Y((List) objC2);
                    eiju eijuVarB2 = conversation.h().b();
                    eijuVarB2.getClass();
                    crvqVar2.a = conversation;
                    crvqVar2.b = resolvedRecipient3;
                    crvqVar2.h = 2;
                    objC = fdxs.c(eijuVarB2, crvqVar2);
                    if (objC != fcylVar) {
                        resolvedRecipient = resolvedRecipient3;
                        objC2 = objC;
                        conversation2 = conversation;
                        ajlk ajlkVar3 = (ajlk) objC2;
                        if (resolvedRecipient != null || !resolvedRecipient.B()) {
                            return false;
                        }
                        crwr crwrVar = (crwr) this.e.b();
                        anue anueVarF = resolvedRecipient.F();
                        crxh crxhVar = crxh.SUBSCRIBE;
                        crws crwsVarI = i(crxhVar);
                        crwi crwiVarH = h(crxhVar);
                        crvqVar2.a = conversation2;
                        crvqVar2.b = resolvedRecipient;
                        crvqVar2.c = ajlkVar3;
                        crvqVar2.h = 3;
                        objC2 = crwrVar.f(anueVarF, crwsVarI, crwiVarH, crvqVar2);
                        ajlkVar = ajlkVar3;
                        if (objC2 != fcylVar) {
                            ajlk ajlkVar4 = ajlkVar;
                            ResolvedRecipient resolvedRecipient4 = resolvedRecipient;
                            Conversation conversation3 = conversation2;
                            zBooleanValue = ((Boolean) objC2).booleanValue();
                            crxh crxhVar2 = crxh.SUBSCRIBE;
                            ajlkVar4.getClass();
                            crvqVar2.a = resolvedRecipient4;
                            crvqVar2.b = ajlkVar4;
                            crvqVar2.c = null;
                            crvqVar2.d = zBooleanValue;
                            crvqVar2.h = 4;
                            objC2 = e(crxhVar2, conversation3, resolvedRecipient4, ajlkVar4, crvqVar2);
                            if (objC2 != fcylVar) {
                                resolvedRecipient2 = resolvedRecipient4;
                                ajlkVar2 = ajlkVar4;
                                boolean zBooleanValue2 = ((Boolean) objC2).booleanValue();
                                crxh crxhVar3 = crxh.SUBSCRIBE;
                                ajlkVar2.getClass();
                                crvqVar2.a = resolvedRecipient2;
                                crvqVar2.b = null;
                                crvqVar2.d = zBooleanValue;
                                crvqVar2.e = zBooleanValue2;
                                crvqVar2.h = 5;
                                crvuVar = this;
                                objD = crvuVar.d(crxhVar3, resolvedRecipient2, ajlkVar2, crwz.UNSUBSCRIBE_REASON_UNSPECIFIED, null, crvqVar2);
                                crvqVar2 = crvqVar2;
                                if (objD != fcylVar) {
                                    z = zBooleanValue;
                                    z2 = zBooleanValue2;
                                    objC2 = objD;
                                    boolean zBooleanValue3 = ((Boolean) objC2).booleanValue();
                                    if (z2 && !zBooleanValue3) {
                                        ekrw ekrwVarJ = a.j();
                                        ekrwVarJ.X(eksq.a, "BugleSpam");
                                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl", "subscribeToChatbot", 90, "ChatbotSubscriptionManagerImpl.kt")).q("Subscribe message was not sent.");
                                        crwr crwrVar2 = (crwr) crvuVar.e.b();
                                        anue anueVarF2 = resolvedRecipient2.F();
                                        crvqVar2.a = null;
                                        crvqVar2.h = 6;
                                        break;
                                    } else {
                                        return Boolean.valueOf(z);
                                    }
                                }
                                return fcylVar;
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                conversation = (Conversation) crvqVar2.a;
                fctl.b(objC2);
                objC2.getClass();
                ResolvedRecipient resolvedRecipient32 = (ResolvedRecipient) fcva.Y((List) objC2);
                eiju eijuVarB22 = conversation.h().b();
                eijuVarB22.getClass();
                crvqVar2.a = conversation;
                crvqVar2.b = resolvedRecipient32;
                crvqVar2.h = 2;
                objC = fdxs.c(eijuVarB22, crvqVar2);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 2:
                ResolvedRecipient resolvedRecipient5 = (ResolvedRecipient) crvqVar2.b;
                Conversation conversation4 = (Conversation) crvqVar2.a;
                fctl.b(objC2);
                conversation2 = conversation4;
                resolvedRecipient = resolvedRecipient5;
                ajlk ajlkVar32 = (ajlk) objC2;
                if (resolvedRecipient != null) {
                    break;
                }
                return false;
            case 3:
                Object obj = crvqVar2.c;
                resolvedRecipient = (ResolvedRecipient) crvqVar2.b;
                conversation2 = (Conversation) crvqVar2.a;
                fctl.b(objC2);
                ajlkVar = obj;
                ajlk ajlkVar42 = ajlkVar;
                ResolvedRecipient resolvedRecipient42 = resolvedRecipient;
                Conversation conversation32 = conversation2;
                zBooleanValue = ((Boolean) objC2).booleanValue();
                crxh crxhVar22 = crxh.SUBSCRIBE;
                ajlkVar42.getClass();
                crvqVar2.a = resolvedRecipient42;
                crvqVar2.b = ajlkVar42;
                crvqVar2.c = null;
                crvqVar2.d = zBooleanValue;
                crvqVar2.h = 4;
                objC2 = e(crxhVar22, conversation32, resolvedRecipient42, ajlkVar42, crvqVar2);
                if (objC2 != fcylVar) {
                }
                return fcylVar;
            case 4:
                zBooleanValue = crvqVar2.d;
                ajlk ajlkVar5 = (ajlk) crvqVar2.b;
                ResolvedRecipient resolvedRecipient6 = (ResolvedRecipient) crvqVar2.a;
                fctl.b(objC2);
                ajlkVar2 = ajlkVar5;
                resolvedRecipient2 = resolvedRecipient6;
                boolean zBooleanValue22 = ((Boolean) objC2).booleanValue();
                crxh crxhVar32 = crxh.SUBSCRIBE;
                ajlkVar2.getClass();
                crvqVar2.a = resolvedRecipient2;
                crvqVar2.b = null;
                crvqVar2.d = zBooleanValue;
                crvqVar2.e = zBooleanValue22;
                crvqVar2.h = 5;
                crvuVar = this;
                objD = crvuVar.d(crxhVar32, resolvedRecipient2, ajlkVar2, crwz.UNSUBSCRIBE_REASON_UNSPECIFIED, null, crvqVar2);
                crvqVar2 = crvqVar2;
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 5:
                z2 = crvqVar2.e;
                boolean z3 = crvqVar2.d;
                ResolvedRecipient resolvedRecipient7 = (ResolvedRecipient) crvqVar2.a;
                fctl.b(objC2);
                resolvedRecipient2 = resolvedRecipient7;
                z = z3;
                crvuVar = this;
                boolean zBooleanValue32 = ((Boolean) objC2).booleanValue();
                if (z2) {
                }
                return Boolean.valueOf(z);
            case 6:
                fctl.b(objC2);
                return false;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0224, code lost:
    
        if (r1.d(r2, r5) == r7) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(Conversation conversation, crwz crwzVar, String str, crvz crvzVar, fcxy fcxyVar) {
        crvs crvsVar;
        crwz crwzVar2;
        String str2;
        Conversation conversation2;
        crvz crvzVar2;
        Object objC;
        Conversation conversation3;
        crwz crwzVar3;
        ResolvedRecipient resolvedRecipient;
        crvz crvzVar3;
        Conversation conversation4;
        crwz crwzVar4;
        String str3;
        ajlk ajlkVar;
        ResolvedRecipient resolvedRecipient2;
        ajlk ajlkVar2;
        boolean z;
        ResolvedRecipient resolvedRecipient3;
        crvz crvzVar4;
        String str4;
        int i;
        boolean z2;
        ResolvedRecipient resolvedRecipient4;
        boolean z3;
        int i2;
        boolean zBooleanValue;
        crvu crvuVar = this;
        if (fcxyVar instanceof crvs) {
            crvsVar = (crvs) fcxyVar;
            int i3 = crvsVar.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                crvsVar.k = i3 - Integer.MIN_VALUE;
            } else {
                crvsVar = new crvs(crvuVar, fcxyVar);
            }
        }
        crvs crvsVar2 = crvsVar;
        Object objC2 = crvsVar2.i;
        fcyl fcylVar = fcyl.a;
        switch (crvsVar2.k) {
            case 0:
                fctl.b(objC2);
                if (!((Boolean) ((cczi) crvx.a.get()).e()).booleanValue()) {
                    return false;
                }
                eiju eijuVarB = ((DefaultConversation) conversation).d.b();
                eijuVarB.getClass();
                crvsVar2.a = conversation;
                crwzVar2 = crwzVar;
                crvsVar2.b = crwzVar2;
                str2 = str;
                crvsVar2.c = str2;
                crvsVar2.d = crvzVar;
                crvsVar2.k = 1;
                objC2 = fdxs.c(eijuVarB, crvsVar2);
                if (objC2 != fcylVar) {
                    conversation2 = conversation;
                    crvzVar2 = crvzVar;
                    objC2.getClass();
                    ResolvedRecipient resolvedRecipient5 = (ResolvedRecipient) fcva.Y((List) objC2);
                    eiju eijuVarB2 = conversation2.h().b();
                    eijuVarB2.getClass();
                    crvsVar2.a = conversation2;
                    crvsVar2.b = crwzVar2;
                    crvsVar2.c = str2;
                    crvsVar2.d = crvzVar2;
                    crvsVar2.e = resolvedRecipient5;
                    crvsVar2.k = 2;
                    objC = fdxs.c(eijuVarB2, crvsVar2);
                    if (objC != fcylVar) {
                        conversation3 = conversation2;
                        crwzVar3 = crwzVar2;
                        resolvedRecipient = resolvedRecipient5;
                        objC2 = objC;
                        ajlk ajlkVar3 = (ajlk) objC2;
                        if (resolvedRecipient != null || !resolvedRecipient.B()) {
                            return false;
                        }
                        crwr crwrVar = (crwr) crvuVar.e.b();
                        anue anueVarF = resolvedRecipient.F();
                        crxh crxhVar = crxh.UNSUBSCRIBE;
                        crws crwsVarI = i(crxhVar);
                        crwi crwiVarH = h(crxhVar);
                        crvsVar2.a = conversation3;
                        crvsVar2.b = crwzVar3;
                        crvsVar2.c = str2;
                        crvsVar2.d = crvzVar2;
                        crvsVar2.e = resolvedRecipient;
                        crvsVar2.f = ajlkVar3;
                        crvsVar2.k = 3;
                        Object objF = crwrVar.f(anueVarF, crwsVarI, crwiVarH, crvsVar2);
                        if (objF != fcylVar) {
                            crwz crwzVar5 = crwzVar3;
                            crvzVar3 = crvzVar2;
                            conversation4 = conversation3;
                            crwzVar4 = crwzVar5;
                            str3 = str2;
                            ajlkVar = ajlkVar3;
                            objC2 = objF;
                            boolean zBooleanValue2 = ((Boolean) objC2).booleanValue();
                            if (crvzVar3 != crvz.e) {
                                resolvedRecipient3 = resolvedRecipient;
                                ajlkVar2 = ajlkVar;
                                crvzVar4 = crvzVar3;
                                str4 = str3;
                                i = 1;
                                z2 = zBooleanValue2;
                                crwz crwzVar6 = crwzVar4;
                                if (crvzVar4 == crvz.e) {
                                    zBooleanValue = true;
                                    crvuVar = this;
                                    if (i != 0 && !zBooleanValue) {
                                        ekrw ekrwVarJ = a.j();
                                        ekrwVarJ.X(eksq.a, "BugleSpam");
                                        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/a2p/ChatbotSubscriptionManagerImpl", "unsubscribeFromChatbot", 155, "ChatbotSubscriptionManagerImpl.kt")).q("Unsubscribe message was not sent.");
                                        crwr crwrVar2 = (crwr) crvuVar.e.b();
                                        anue anueVarF2 = resolvedRecipient3.F();
                                        crvsVar2.a = null;
                                        crvsVar2.b = null;
                                        crvsVar2.c = null;
                                        crvsVar2.d = null;
                                        crvsVar2.e = null;
                                        crvsVar2.f = null;
                                        crvsVar2.k = 6;
                                        break;
                                    } else {
                                        return Boolean.valueOf(z2);
                                    }
                                } else {
                                    String str5 = str4;
                                    crxh crxhVar2 = crxh.UNSUBSCRIBE;
                                    ajlkVar2.getClass();
                                    crvsVar2.a = resolvedRecipient3;
                                    crvsVar2.b = null;
                                    crvsVar2.c = null;
                                    crvsVar2.d = null;
                                    crvsVar2.e = null;
                                    crvsVar2.f = null;
                                    crvsVar2.g = z2;
                                    crvsVar2.h = i;
                                    crvsVar2.k = 5;
                                    crvuVar = this;
                                    Object objD = crvuVar.d(crxhVar2, resolvedRecipient3, ajlkVar2, crwzVar6, str5, crvsVar2);
                                    crvsVar2 = crvsVar2;
                                    if (objD != fcylVar) {
                                        resolvedRecipient4 = resolvedRecipient3;
                                        z3 = z2;
                                        objC2 = objD;
                                        i2 = i;
                                        zBooleanValue = ((Boolean) objC2).booleanValue();
                                        i = i2;
                                        z2 = z3;
                                        resolvedRecipient3 = resolvedRecipient4;
                                        if (i != 0) {
                                        }
                                        return Boolean.valueOf(z2);
                                    }
                                }
                            } else {
                                Conversation conversation5 = conversation4;
                                crxh crxhVar3 = crxh.UNSUBSCRIBE;
                                ajlkVar.getClass();
                                crvsVar2.a = crwzVar4;
                                crvsVar2.b = str3;
                                crvsVar2.c = crvzVar3;
                                crvsVar2.d = resolvedRecipient;
                                crvsVar2.e = ajlkVar;
                                crvsVar2.f = null;
                                crvsVar2.g = zBooleanValue2;
                                crvsVar2.k = 4;
                                objC2 = crvuVar.e(crxhVar3, conversation5, resolvedRecipient, ajlkVar, crvsVar2);
                                if (objC2 != fcylVar) {
                                    ajlk ajlkVar4 = ajlkVar;
                                    resolvedRecipient2 = resolvedRecipient;
                                    ajlkVar2 = ajlkVar4;
                                    z = zBooleanValue2;
                                    boolean zBooleanValue3 = ((Boolean) objC2).booleanValue();
                                    crvz crvzVar5 = crvzVar3;
                                    i = zBooleanValue3 ? 1 : 0;
                                    crvzVar4 = crvzVar5;
                                    String str6 = str3;
                                    z2 = z;
                                    str4 = str6;
                                    resolvedRecipient3 = resolvedRecipient2;
                                    crwz crwzVar62 = crwzVar4;
                                    if (crvzVar4 == crvz.e) {
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                crvzVar2 = (crvz) crvsVar2.d;
                String str7 = (String) crvsVar2.c;
                crwz crwzVar7 = (crwz) crvsVar2.b;
                conversation2 = (Conversation) crvsVar2.a;
                fctl.b(objC2);
                str2 = str7;
                crwzVar2 = crwzVar7;
                objC2.getClass();
                ResolvedRecipient resolvedRecipient52 = (ResolvedRecipient) fcva.Y((List) objC2);
                eiju eijuVarB22 = conversation2.h().b();
                eijuVarB22.getClass();
                crvsVar2.a = conversation2;
                crvsVar2.b = crwzVar2;
                crvsVar2.c = str2;
                crvsVar2.d = crvzVar2;
                crvsVar2.e = resolvedRecipient52;
                crvsVar2.k = 2;
                objC = fdxs.c(eijuVarB22, crvsVar2);
                if (objC != fcylVar) {
                }
                return fcylVar;
            case 2:
                ResolvedRecipient resolvedRecipient6 = (ResolvedRecipient) crvsVar2.e;
                crvz crvzVar6 = (crvz) crvsVar2.d;
                str2 = (String) crvsVar2.c;
                crwzVar3 = (crwz) crvsVar2.b;
                Conversation conversation6 = (Conversation) crvsVar2.a;
                fctl.b(objC2);
                resolvedRecipient = resolvedRecipient6;
                crvzVar2 = crvzVar6;
                conversation3 = conversation6;
                ajlk ajlkVar32 = (ajlk) objC2;
                if (resolvedRecipient != null) {
                    break;
                }
                return false;
            case 3:
                Object obj = crvsVar2.f;
                resolvedRecipient = (ResolvedRecipient) crvsVar2.e;
                crvz crvzVar7 = (crvz) crvsVar2.d;
                String str8 = (String) crvsVar2.c;
                crwz crwzVar8 = (crwz) crvsVar2.b;
                Conversation conversation7 = (Conversation) crvsVar2.a;
                fctl.b(objC2);
                ajlkVar = obj;
                conversation4 = conversation7;
                crwzVar4 = crwzVar8;
                str3 = str8;
                crvzVar3 = crvzVar7;
                boolean zBooleanValue22 = ((Boolean) objC2).booleanValue();
                if (crvzVar3 != crvz.e) {
                }
                break;
            case 4:
                z = crvsVar2.g;
                ajlkVar2 = (ajlk) crvsVar2.e;
                resolvedRecipient2 = (ResolvedRecipient) crvsVar2.d;
                crvzVar3 = (crvz) crvsVar2.c;
                str3 = (String) crvsVar2.b;
                crwzVar4 = (crwz) crvsVar2.a;
                fctl.b(objC2);
                boolean zBooleanValue32 = ((Boolean) objC2).booleanValue();
                crvz crvzVar52 = crvzVar3;
                i = zBooleanValue32 ? 1 : 0;
                crvzVar4 = crvzVar52;
                String str62 = str3;
                z2 = z;
                str4 = str62;
                resolvedRecipient3 = resolvedRecipient2;
                crwz crwzVar622 = crwzVar4;
                if (crvzVar4 == crvz.e) {
                }
                break;
            case 5:
                i2 = crvsVar2.h;
                z3 = crvsVar2.g;
                resolvedRecipient4 = (ResolvedRecipient) crvsVar2.a;
                fctl.b(objC2);
                zBooleanValue = ((Boolean) objC2).booleanValue();
                i = i2;
                z2 = z3;
                resolvedRecipient3 = resolvedRecipient4;
                if (i != 0) {
                }
                return Boolean.valueOf(z2);
            case 6:
                fctl.b(objC2);
                return false;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
