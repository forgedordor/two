package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.emergencysos.EmergencySosConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.emergencysos.EmergencySosConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.EnumSet;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class akfq implements ajsq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/conversation/emergencysos/EmergencySosConversationRepository");
    public static final Set b = EnumSet.of(cloc.SESSION_STATUS_OFF, cloc.SESSION_STATUS_DISABLING, cloc.SESSION_STATUS_ENDING_EMERGENCY);
    public final akfg c;
    public final eosc d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    private final fcsu h;
    private final fcsu i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akfq(akfg akfgVar, eosc eoscVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5) {
        this.c = akfgVar;
        this.d = eoscVar;
        this.e = fcsuVar;
        this.h = fcsuVar2;
        this.f = fcsuVar3;
        this.i = fcsuVar4;
        this.g = fcsuVar5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju A(ConversationId conversationId, akbl akblVar) {
        return eijx.d(new UnsupportedOperationException("setParentalApprovalStatusLocally not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju B(ConversationId conversationId, Recipient recipient, crvz crvzVar) {
        return ((ajvr) this.g.b()).B(conversationId, recipient, crvzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju C(ConversationId conversationId, elka elkaVar) {
        ejwl.a(conversationId instanceof EmergencySosConversationId);
        return ((ajvr) this.g.b()).C(((EmergencySosConversationId) conversationId).b, elkaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju D(ConversationId conversationId, Recipient recipient, crwz crwzVar, String str, boolean z, crvz crvzVar) {
        return ((ajvr) this.g.b()).D(conversationId, recipient, crwzVar, str, false, crvzVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju E(ConversationId conversationId, Uri uri) {
        return eijx.d(new UnsupportedOperationException("Icon update not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju F(ConversationId conversationId) {
        return eijx.d(new UnsupportedOperationException("upgradeConversation not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju G(ConversationId conversationId, elka elkaVar) {
        eieu eieuVarK = eiiy.k("EmergencySosConversationRepository#deleteConversation");
        try {
            ejwl.a(conversationId instanceof EmergencySosConversationId);
            eiju eijuVarG = ((ajvr) this.g.b()).G(((EmergencySosConversationId) conversationId).b, elkaVar);
            eieuVarK.close();
            return eijuVarG;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final anpj H(int i) {
        return ((ajvr) this.g.b()).H(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju I(ekgb ekgbVar, int i) {
        return eijx.d(new UnsupportedOperationException("markConversationsAsRead not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju J(ekgb ekgbVar, int i) {
        return eijx.d(new UnsupportedOperationException("markConversationsAsUnread not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajsq
    public final ConversationId K(akln aklnVar) {
        aklm aklmVarB = aklm.b(aklnVar.b);
        if (aklmVarB == null) {
            aklmVarB = aklm.UNRECOGNIZED;
        }
        ejwl.a(aklmVarB == aklm.SATELLITE);
        return new EmergencySosConversationId(barn.b(aklnVar.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju L(final ekgb ekgbVar, final String str, final boolean z) {
        eiju eijuVarA = ((clhd) this.h.b()).a();
        eooz eoozVar = new eooz() { // from class: akfo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return ((ajvr) this.a.g.b()).m(ekgbVar, str);
            }
        };
        eosc eoscVar = this.d;
        return eijuVarA.i(eoozVar, eoscVar).i(new eooz() { // from class: akfp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                Conversation conversation = (Conversation) obj;
                akfq akfqVar = this.a;
                cllw cllwVar = (cllw) akfqVar.e.b();
                auvh.f(auvw.c(cllwVar.d, fcyi.a, fdjz.a, new cllv(cllwVar, null)), "Failed to schedule questionnaire retrieval in PWQ.");
                if (z) {
                    auvh.f(((ajvr) akfqVar.g.b()).O(conversation.d(), 9), "Failed to disable emergency sos conversation.");
                }
                return eijx.e(akfqVar.c.a((BugleConversation) conversation));
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean M(alqm alqmVar, boolean z) {
        return (z ? ((alrj) this.i.b()).m() : ((alrj) this.i.b()).l()).equals(alqmVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v2, resolved type: akfg */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.google.android.apps.messaging.shared.api.messaging.Conversation, com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation] */
    @Override // defpackage.ajln
    public final Conversation a(ConversationId conversationId, ajlm ajlmVar) {
        eieu eieuVarK = eiiy.k("EmergencySosConversationRepository#openConversation");
        try {
            ejwl.a(conversationId instanceof EmergencySosConversationId);
            EmergencySosConversation emergencySosConversationA = this.c.a(((ajvr) this.g.b()).a(((EmergencySosConversationId) conversationId).b, ajlmVar));
            auvh.f(((clox) this.f.b()).a(), "Failed to update satellite session status.");
            eieuVarK.close();
            return emergencySosConversationA;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final /* synthetic */ ConversationId b(akln aklnVar) {
        return ajsp.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final /* synthetic */ ConversationId c(byte[] bArr) {
        return ajsp.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju d(ConversationId conversationId, elka elkaVar) {
        ejwl.a(conversationId instanceof EmergencySosConversationId);
        return ((ajvr) this.g.b()).d(((EmergencySosConversationId) conversationId).b, elkaVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju e(ConversationId conversationId) {
        return ((ajvr) this.g.b()).e(((EmergencySosConversationId) conversationId).b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju f(aoer aoerVar, ConversationId conversationId) {
        return eijx.d(new UnsupportedOperationException("createInviteLink not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju g(aoer aoerVar, ConversationId conversationId) {
        return eijx.d(new UnsupportedOperationException("disableInviteLink not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju h(akzk akzkVar) {
        return eijx.d(new UnsupportedOperationException("Find conversation not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju i(awjl awjlVar) {
        return eijx.d(new UnsupportedOperationException("Find conversation not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju j(ekgb ekgbVar) {
        return eijx.d(new UnsupportedOperationException("Find conversation not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju k() {
        int i = ekgb.d;
        return eijx.e(ekoe.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju l(ConversationId conversationId) {
        return eijx.e(cgrc.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju m(ekgb ekgbVar, String str) {
        return ajll.a(this, Optional.empty(), ekgbVar, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju n(awjl awjlVar, aoer aoerVar, ajsm ajsmVar) {
        return eijx.d(new UnsupportedOperationException("getOrCreateConversation by destination unsupported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final /* synthetic */ eiju o(Optional optional, ekgb ekgbVar, String str) {
        return ajll.a(this, optional, ekgbVar, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju p(Optional optional, final ekgb ekgbVar, final String str, Uri uri) {
        eiju eijuVarI;
        if (uri != null) {
            return eijx.d(new IllegalArgumentException("Emergency SOS conversation does not support group icon."));
        }
        eieu eieuVarK = eiiy.k("EmergencySosConversationRepository#getOrCreateConversation");
        try {
            if (ekgbVar.isEmpty()) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSatellite");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/api/messaging/conversation/emergencysos/EmergencySosConversationRepository", "getOrCreateConversation", 133, "EmergencySosConversationRepository.java")).q("Unable to getOrCreateConversation: Empty recipient list.");
                eijuVarI = eijx.d(new IllegalArgumentException("Unable to getOrCreateConversation: Empty recipient list."));
            } else {
                boolean z = true;
                if (ekgbVar.size() != 1 || !((Recipient) ekgbVar.get(0)).g().B()) {
                    z = false;
                }
                ejwl.b(z, "Only one Satellite recipient is supported.");
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleSatellite");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.G, ((Recipient) ekgbVar.get(0)).g());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/api/messaging/conversation/emergencysos/EmergencySosConversationRepository", "getOrCreateConversation", 144, "EmergencySosConversationRepository.java")).q("Processing getOrCreate for emergency conversation.");
                eijuVarI = ((clox) this.f.b()).a().i(new eooz() { // from class: akfn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:22:0x0093  */
                    @Override // defpackage.eooz
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final ListenableFuture a(Object obj) {
                        boolean z2;
                        clod clodVar = (clod) obj;
                        cloc clocVarB = cloc.b(clodVar.c);
                        if (clocVarB == null) {
                            clocVarB = cloc.UNRECOGNIZED;
                        }
                        final String str2 = str;
                        final ekgb ekgbVar2 = ekgbVar;
                        final akfq akfqVar = this.a;
                        if (clocVarB == cloc.SESSION_STATUS_DEMO || !akfqVar.M(((Recipient) ekgbVar2.get(0)).g(), true)) {
                            if (akfqVar.M(((Recipient) ekgbVar2.get(0)).g(), false)) {
                                Set set = akfq.b;
                                cloc clocVarB2 = cloc.b(clodVar.c);
                                if (clocVarB2 == null) {
                                    clocVarB2 = cloc.UNRECOGNIZED;
                                }
                                z2 = set.contains(clocVarB2);
                            }
                            return akfqVar.L(ekgbVar2, str2, z2);
                        }
                        ekrw ekrwVarJ2 = akfq.a.j();
                        ekrwVarJ2.X(eksq.a, "BugleSatellite");
                        ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/api/messaging/conversation/emergencysos/EmergencySosConversationRepository", "getOrCreateConversation", 158, "EmergencySosConversationRepository.java");
                        cloc clocVarB3 = cloc.b(clodVar.c);
                        if (clocVarB3 == null) {
                            clocVarB3 = cloc.UNRECOGNIZED;
                        }
                        ekrdVar2.t("Invalid session status [%s] for creating demo conversation, trying syncing session status with Stargate", clocVarB3.name());
                        return ((clox) akfqVar.f.b()).b().i(new eooz() { // from class: akfm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj2) {
                                int i = ((clod) obj2).c;
                                cloc clocVarB4 = cloc.b(i);
                                if (clocVarB4 == null) {
                                    clocVarB4 = cloc.UNRECOGNIZED;
                                }
                                if (clocVarB4 == cloc.SESSION_STATUS_DEMO) {
                                    return akfqVar.L(ekgbVar2, str2, false);
                                }
                                cloc clocVarB5 = cloc.b(i);
                                if (clocVarB5 == null) {
                                    clocVarB5 = cloc.UNRECOGNIZED;
                                }
                                return eijx.d(new IllegalStateException(String.format("Invalid satellite session status [%s] for creating a conversation with %s", clocVarB5.name(), "EMERGENCY+SERVICE+PROVIDER+DEMO")));
                            }
                        }, akfqVar.d);
                    }
                }, this.d);
            }
            eieuVarK.close();
            return eijuVarI;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju q(ConversationId conversationId, akcy akcyVar, Recipient recipient) {
        return eijx.d(new UnsupportedOperationException("incomingRichThemeUpdate not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju r(ConversationId conversationId) {
        return eijx.d(new UnsupportedOperationException("Leave not supported for emergency sos conversation"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju s(ekgb ekgbVar) {
        return eijx.d(new UnsupportedOperationException("Leave not supported for emergency sos conversation"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju t(ConversationId conversationId, cgrc cgrcVar, cgra cgraVar) {
        return eijx.d(new UnsupportedOperationException("muteConversation not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju u(ConversationId conversationId, akcy akcyVar) {
        return eijx.d(new UnsupportedOperationException("outgoingRichThemeUpdate not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju v(Recipient recipient) {
        return eijx.d(new UnsupportedOperationException("refreshAllConversationIconsForRecipient not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju w(ConversationId conversationId, String str) {
        return eijx.d(new UnsupportedOperationException("Rename not supported for emergency sos conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju x(ConversationId conversationId, aoer aoerVar) {
        eieu eieuVarK = eiiy.k("EmergencySosConversationRepository#setActiveSelfIdentity");
        try {
            ejwl.a(conversationId instanceof EmergencySosConversationId);
            eiju eijuVarX = ((ajvr) this.g.b()).x(((EmergencySosConversationId) conversationId).b, aoerVar);
            eieuVarK.close();
            return eijuVarX;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju y(ConversationId conversationId, String str, String str2, amsv amsvVar) {
        return ((ajvr) this.g.b()).y(((EmergencySosConversationId) conversationId).b, str, str2, amsvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ajln
    public final eiju z(ConversationId conversationId, String str, Uri uri) {
        return eijx.d(new UnsupportedOperationException("setNameAndIcon not supported for emergency sos conversations"));
    }
}
