package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.Status;
import j$.util.DesugarCollections;
import j$.util.Optional;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tzo implements ual {
    public static final cqce a = cqce.g("BugleCms", "ConversationEventHandler");
    public final avnh b;
    public final eosc c;
    private final uad d;
    private final uak e;
    private final eosc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tzo(avnh avnhVar, uad uadVar, uak uakVar, eosc eoscVar, eosc eoscVar2) {
        this.b = avnhVar;
        this.d = uadVar;
        this.e = uakVar;
        this.f = eoscVar;
        this.c = eoscVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(eqjy eqjyVar, boolean z) {
        cqbd cqbdVarC = a.c();
        String str = bzmz.t.a;
        int iB = eqjx.b(eqjyVar.b);
        if (iB == 0) {
            iB = 1;
        }
        String str2 = true != z ? "CmsId not found in DB" : "Conversation is already soft deleted";
        cqbdVarC.A(str, eqjx.a(iB));
        cqbdVarC.A(bzmz.v.a, "Ignore");
        cqbdVarC.A(bzmz.w.a, eqjyVar.c);
        cqbdVarC.A(bzmz.x.a, str2);
        cqbdVarC.I("ConversationEvent received");
        cqbdVarC.r();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ual
    public final /* bridge */ /* synthetic */ ListenableFuture a(eqmo eqmoVar) {
        if (eqmoVar.b != 2) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.A(bzmz.u.a, eqmn.a(eqmoVar.b));
            cqbdVarE.I("Cannot handle event");
            cqbdVarE.r();
            return eijx.e(null);
        }
        final eqjy eqjyVar = (eqjy) eqmoVar.c;
        int i = eqjyVar.b;
        int iB = eqjx.b(i);
        if (iB == 0) {
            iB = 1;
        }
        int i2 = iB - 2;
        if (i2 == 3) {
            uad uadVar = this.d;
            String str = eqjyVar.c;
            int iB2 = eqjx.b(i);
            return uadVar.a(str, eqjx.a(iB2 != 0 ? iB2 : 1));
        }
        if (i2 == 4) {
            Callable callable = new Callable() { // from class: tzk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Optional.ofNullable(botm.a(eqjyVar.c));
                }
            };
            eosc eoscVar = this.f;
            return eijx.g(callable, eoscVar).i(new eooz() { // from class: tzl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    Optional optional = (Optional) obj;
                    boolean zIsEmpty = optional.isEmpty();
                    final eqjy eqjyVar2 = eqjyVar;
                    if (zIsEmpty) {
                        tzo.b(eqjyVar2, false);
                        return eijx.e(null);
                    }
                    if (((bojh) optional.get()).u() > 0) {
                        tzo.b(eqjyVar2, true);
                        return eijx.e(null);
                    }
                    tzo tzoVar = this.a;
                    final ConversationIdType conversationIdTypeC = ((bojh) optional.get()).C();
                    avnk avnkVarF = avnl.f();
                    avnkVarF.b(conversationIdTypeC);
                    avnkVarF.f(elka.CONVERSATION_FROM_CMS_ACTION);
                    eiju eijuVarG = eiju.g(tzoVar.b.a(avnkVarF.a()));
                    ejvr ejvrVar = new ejvr() { // from class: tzm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            cqbd cqbdVarC = tzo.a.c();
                            String str2 = bzmz.t.a;
                            eqjy eqjyVar3 = eqjyVar2;
                            int iB3 = eqjx.b(eqjyVar3.b);
                            if (iB3 == 0) {
                                iB3 = 1;
                            }
                            ConversationIdType conversationIdType = conversationIdTypeC;
                            cqbdVarC.A(str2, eqjx.a(iB3));
                            cqbdVarC.A(bzmz.v.a, "Conversation deleted from DB");
                            cqbdVarC.A(bzmz.w.a, eqjyVar3.c);
                            cqbdVarC.A(bzmz.c.a, conversationIdType);
                            cqbdVarC.I("ConversationEvent received");
                            cqbdVarC.r();
                            return null;
                        }
                    };
                    eosc eoscVar2 = tzoVar.c;
                    return eijuVarG.h(ejvrVar, eoscVar2).f(Throwable.class, new eooz() { // from class: tzn
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj2) {
                            Throwable th = (Throwable) obj2;
                            cqbd cqbdVarE2 = tzo.a.e();
                            String str2 = bzmz.t.a;
                            eqjy eqjyVar3 = eqjyVar2;
                            int iB3 = eqjx.b(eqjyVar3.b);
                            if (iB3 == 0) {
                                iB3 = 1;
                            }
                            ConversationIdType conversationIdType = conversationIdTypeC;
                            cqbdVarE2.A(str2, eqjx.a(iB3));
                            cqbdVarE2.A(bzmz.v.a, "Failed to delete conversation from DB");
                            cqbdVarE2.A(bzmz.w.a, eqjyVar3.c);
                            cqbdVarE2.A(bzmz.c.a, conversationIdType);
                            cqbdVarE2.I("ConversationEvent received");
                            cqbdVarE2.s(th);
                            return eijx.d(th);
                        }
                    }, eoscVar2);
                }
            }, eoscVar);
        }
        if (i2 != 5) {
            cqbd cqbdVarA = a.a();
            String str2 = bzmz.t.a;
            int iB3 = eqjx.b(eqjyVar.b);
            cqbdVarA.A(str2, eqjx.a(iB3 != 0 ? iB3 : 1));
            cqbdVarA.A(bzmz.v.a, "Ignore");
            cqbdVarA.A(bzmz.w.a, eqjyVar.c);
            cqbdVarA.A(bzmz.x.a, "Not implemented");
            cqbdVarA.I("ConversationEvent received");
            cqbdVarA.r();
            return eijx.e(null);
        }
        final uak uakVar = this.e;
        int iB4 = eqjx.b(i);
        ejwl.b(iB4 != 0 && iB4 == 7, "Event type should be CONVERSATION_UPDATED");
        if (((Boolean) uak.c.e()).booleanValue() && (eqjyVar.d.contains("most_recent_read_message_time_web") || eqjyVar.d.contains("conversation_status"))) {
            return uakVar.e.m(eqjyVar.c).i(new eooz() { // from class: uai
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:32:0x0112  */
                @Override // defpackage.eooz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a(Object obj) {
                    final Optional optionalEmpty;
                    final Optional optionalA;
                    eqjv eqjvVar = (eqjv) obj;
                    final eqjy eqjyVar2 = eqjyVar;
                    try {
                        boolean zBooleanValue = ((Boolean) uak.c.e()).booleanValue();
                        final uak uakVar2 = uakVar;
                        if (zBooleanValue && eqjyVar2.d.contains("conversation_status")) {
                            evqs evqsVar = (evqs) DesugarCollections.unmodifiableMap(eqjvVar.g).get("conversation_status");
                            if (evqsVar == null) {
                                cqbd cqbdVarE2 = uak.a.e();
                                String str3 = bzmz.t.a;
                                int iB5 = eqjx.b(eqjyVar2.b);
                                if (iB5 == 0) {
                                    iB5 = 1;
                                }
                                cqbdVarE2.A(str3, eqjx.a(iB5));
                                cqbdVarE2.A(bzmz.v.a, "Ignore");
                                cqbdVarE2.A(bzmz.w.a, eqjyVar2.c);
                                cqbdVarE2.A(bzmz.x.a, "Missing conversation_status key in opaque data");
                                cqbdVarE2.I("ConversationEvent received");
                                cqbdVarE2.r();
                                optionalEmpty = Optional.empty();
                            } else {
                                try {
                                    optionalEmpty = Optional.of((epjp) uakVar2.f.a((epkh) evsn.parseFrom(epkh.a, evqsVar, evrr.a()), epjp.a));
                                } catch (cpyv unused) {
                                    cqbd cqbdVarE3 = uak.a.e();
                                    String str4 = bzmz.t.a;
                                    int iB6 = eqjx.b(eqjyVar2.b);
                                    if (iB6 == 0) {
                                        iB6 = 1;
                                    }
                                    cqbdVarE3.A(str4, eqjx.a(iB6));
                                    cqbdVarE3.A(bzmz.v.a, "Ignore");
                                    cqbdVarE3.A(bzmz.w.a, eqjyVar2.c);
                                    cqbdVarE3.A(bzmz.x.a, "Failed to convert CMS conversation to ConversationStatus object.");
                                    cqbdVarE3.r();
                                    optionalEmpty = Optional.empty();
                                    optionalA = uakVar2.a(eqjvVar, eqjyVar2);
                                    if (optionalEmpty.isEmpty()) {
                                    }
                                    return uakVar2.i.b("ConversationUpdateEventHandler#handleUpdatedOpaqueDataValues", new Runnable() { // from class: uaf
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z;
                                            eqjy eqjyVar3 = eqjyVar2;
                                            bojh bojhVarA = botm.a(eqjyVar3.c);
                                            if (bojhVarA == null) {
                                                cqbd cqbdVarE4 = uak.a.e();
                                                String str5 = bzmz.t.a;
                                                int iB7 = eqjx.b(eqjyVar3.b);
                                                cqbdVarE4.A(str5, eqjx.a(iB7 != 0 ? iB7 : 1));
                                                cqbdVarE4.A(bzmz.v.a, "Ignore");
                                                cqbdVarE4.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarE4.A(bzmz.x.a, "Conversation does not exist in bugle database.");
                                                cqbdVarE4.I("ConversationEvent received");
                                                cqbdVarE4.r();
                                                return;
                                            }
                                            Optional optional = optionalEmpty;
                                            ConversationIdType conversationIdTypeC = bojhVarA.C();
                                            if (optional.isPresent()) {
                                                epjs epjsVarB = epjs.b(((epjp) optional.get()).b);
                                                if (epjsVarB == null) {
                                                    epjsVarB = epjs.UNRECOGNIZED;
                                                }
                                                bvdk bvdkVar = (bvdk) ((ekod) uak.d).d.get(epjsVarB);
                                                if (bvdkVar == null) {
                                                    cqbd cqbdVarE5 = uak.a.e();
                                                    String str6 = bzmz.t.a;
                                                    int iB8 = eqjx.b(eqjyVar3.b);
                                                    if (iB8 == 0) {
                                                        iB8 = 1;
                                                    }
                                                    cqbdVarE5.A(str6, eqjx.a(iB8));
                                                    cqbdVarE5.A(bzmz.v.a, "Process");
                                                    cqbdVarE5.A(bzmz.w.a, eqjyVar3.c);
                                                    cqbdVarE5.I("Invalid archive status");
                                                    cqbdVarE5.r();
                                                } else if (bojhVarA.G() == bvdkVar) {
                                                    uak.b(eqjyVar3, "Did not update conversation status: remote state matched local state");
                                                } else {
                                                    eieu eieuVarK = eiiy.k("CmsDatabaseOperations#updateConversationArchiveStatus");
                                                    try {
                                                        bote boteVar = new bote();
                                                        boteVar.ap("updateConversationArchiveStatus");
                                                        boteVar.h(bvdkVar);
                                                        boteVar.f(conversationIdTypeC);
                                                        eieuVarK.close();
                                                        cqbd cqbdVarC = uak.a.c();
                                                        String str7 = bzmz.t.a;
                                                        int iB9 = eqjx.b(eqjyVar3.b);
                                                        if (iB9 == 0) {
                                                            iB9 = 1;
                                                        }
                                                        cqbdVarC.A(str7, eqjx.a(iB9));
                                                        cqbdVarC.A(bzmz.v.a, "Process");
                                                        cqbdVarC.A(bzmz.w.a, eqjyVar3.c);
                                                        cqbdVarC.I("Updated conversation status based on CMS conversation event.");
                                                        cqbdVarC.r();
                                                        z = true;
                                                    } catch (Throwable th) {
                                                        try {
                                                            eieuVarK.close();
                                                        } catch (Throwable th2) {
                                                            th.addSuppressed(th2);
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            Optional optional2 = optionalA;
                                            uak uakVar3 = uakVar2;
                                            boolean zD = optional2.isPresent() ? uakVar3.d(conversationIdTypeC, (epkb) optional2.get(), bojhVarA, eqjyVar3) : false;
                                            if (z || zD) {
                                                cqbd cqbdVarC2 = uak.a.c();
                                                String str8 = bzmz.t.a;
                                                int iB10 = eqjx.b(eqjyVar3.b);
                                                cqbdVarC2.A(str8, eqjx.a(iB10 != 0 ? iB10 : 1));
                                                cqbdVarC2.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarC2.B("Conversation status updated", z);
                                                cqbdVarC2.B("Read status updated", zD);
                                                cqbdVarC2.I("Updated conversation");
                                                cqbdVarC2.r();
                                            } else {
                                                cqbd cqbdVarA2 = uak.a.a();
                                                String str9 = bzmz.t.a;
                                                int iB11 = eqjx.b(eqjyVar3.b);
                                                cqbdVarA2.A(str9, eqjx.a(iB11 != 0 ? iB11 : 1));
                                                cqbdVarA2.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarA2.I("No conversation fields updated");
                                                cqbdVarA2.r();
                                            }
                                            uakVar3.c(conversationIdTypeC, zD);
                                        }
                                    });
                                } catch (evtj unused2) {
                                    cqbd cqbdVarE4 = uak.a.e();
                                    String str5 = bzmz.t.a;
                                    int iB7 = eqjx.b(eqjyVar2.b);
                                    if (iB7 == 0) {
                                        iB7 = 1;
                                    }
                                    cqbdVarE4.A(str5, eqjx.a(iB7));
                                    cqbdVarE4.A(bzmz.v.a, "Ignore");
                                    cqbdVarE4.A(bzmz.w.a, eqjyVar2.c);
                                    cqbdVarE4.A(bzmz.x.a, "Failed to parse encrypted conversation_status in opaque data.");
                                    cqbdVarE4.r();
                                    optionalEmpty = Optional.empty();
                                    optionalA = uakVar2.a(eqjvVar, eqjyVar2);
                                    if (optionalEmpty.isEmpty()) {
                                    }
                                    return uakVar2.i.b("ConversationUpdateEventHandler#handleUpdatedOpaqueDataValues", new Runnable() { // from class: uaf
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z;
                                            eqjy eqjyVar3 = eqjyVar2;
                                            bojh bojhVarA = botm.a(eqjyVar3.c);
                                            if (bojhVarA == null) {
                                                cqbd cqbdVarE42 = uak.a.e();
                                                String str52 = bzmz.t.a;
                                                int iB72 = eqjx.b(eqjyVar3.b);
                                                cqbdVarE42.A(str52, eqjx.a(iB72 != 0 ? iB72 : 1));
                                                cqbdVarE42.A(bzmz.v.a, "Ignore");
                                                cqbdVarE42.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarE42.A(bzmz.x.a, "Conversation does not exist in bugle database.");
                                                cqbdVarE42.I("ConversationEvent received");
                                                cqbdVarE42.r();
                                                return;
                                            }
                                            Optional optional = optionalEmpty;
                                            ConversationIdType conversationIdTypeC = bojhVarA.C();
                                            if (optional.isPresent()) {
                                                epjs epjsVarB = epjs.b(((epjp) optional.get()).b);
                                                if (epjsVarB == null) {
                                                    epjsVarB = epjs.UNRECOGNIZED;
                                                }
                                                bvdk bvdkVar = (bvdk) ((ekod) uak.d).d.get(epjsVarB);
                                                if (bvdkVar == null) {
                                                    cqbd cqbdVarE5 = uak.a.e();
                                                    String str6 = bzmz.t.a;
                                                    int iB8 = eqjx.b(eqjyVar3.b);
                                                    if (iB8 == 0) {
                                                        iB8 = 1;
                                                    }
                                                    cqbdVarE5.A(str6, eqjx.a(iB8));
                                                    cqbdVarE5.A(bzmz.v.a, "Process");
                                                    cqbdVarE5.A(bzmz.w.a, eqjyVar3.c);
                                                    cqbdVarE5.I("Invalid archive status");
                                                    cqbdVarE5.r();
                                                } else if (bojhVarA.G() == bvdkVar) {
                                                    uak.b(eqjyVar3, "Did not update conversation status: remote state matched local state");
                                                } else {
                                                    eieu eieuVarK = eiiy.k("CmsDatabaseOperations#updateConversationArchiveStatus");
                                                    try {
                                                        bote boteVar = new bote();
                                                        boteVar.ap("updateConversationArchiveStatus");
                                                        boteVar.h(bvdkVar);
                                                        boteVar.f(conversationIdTypeC);
                                                        eieuVarK.close();
                                                        cqbd cqbdVarC = uak.a.c();
                                                        String str7 = bzmz.t.a;
                                                        int iB9 = eqjx.b(eqjyVar3.b);
                                                        if (iB9 == 0) {
                                                            iB9 = 1;
                                                        }
                                                        cqbdVarC.A(str7, eqjx.a(iB9));
                                                        cqbdVarC.A(bzmz.v.a, "Process");
                                                        cqbdVarC.A(bzmz.w.a, eqjyVar3.c);
                                                        cqbdVarC.I("Updated conversation status based on CMS conversation event.");
                                                        cqbdVarC.r();
                                                        z = true;
                                                    } catch (Throwable th) {
                                                        try {
                                                            eieuVarK.close();
                                                        } catch (Throwable th2) {
                                                            th.addSuppressed(th2);
                                                        }
                                                        throw th;
                                                    }
                                                }
                                                z = false;
                                            } else {
                                                z = false;
                                            }
                                            Optional optional2 = optionalA;
                                            uak uakVar3 = uakVar2;
                                            boolean zD = optional2.isPresent() ? uakVar3.d(conversationIdTypeC, (epkb) optional2.get(), bojhVarA, eqjyVar3) : false;
                                            if (z || zD) {
                                                cqbd cqbdVarC2 = uak.a.c();
                                                String str8 = bzmz.t.a;
                                                int iB10 = eqjx.b(eqjyVar3.b);
                                                cqbdVarC2.A(str8, eqjx.a(iB10 != 0 ? iB10 : 1));
                                                cqbdVarC2.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarC2.B("Conversation status updated", z);
                                                cqbdVarC2.B("Read status updated", zD);
                                                cqbdVarC2.I("Updated conversation");
                                                cqbdVarC2.r();
                                            } else {
                                                cqbd cqbdVarA2 = uak.a.a();
                                                String str9 = bzmz.t.a;
                                                int iB11 = eqjx.b(eqjyVar3.b);
                                                cqbdVarA2.A(str9, eqjx.a(iB11 != 0 ? iB11 : 1));
                                                cqbdVarA2.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarA2.I("No conversation fields updated");
                                                cqbdVarA2.r();
                                            }
                                            uakVar3.c(conversationIdTypeC, zD);
                                        }
                                    });
                                }
                            }
                        } else {
                            optionalEmpty = Optional.empty();
                        }
                        try {
                            optionalA = uakVar2.a(eqjvVar, eqjyVar2);
                            if (optionalEmpty.isEmpty() || !optionalA.isEmpty()) {
                                return uakVar2.i.b("ConversationUpdateEventHandler#handleUpdatedOpaqueDataValues", new Runnable() { // from class: uaf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        eqjy eqjyVar3 = eqjyVar2;
                                        bojh bojhVarA = botm.a(eqjyVar3.c);
                                        if (bojhVarA == null) {
                                            cqbd cqbdVarE42 = uak.a.e();
                                            String str52 = bzmz.t.a;
                                            int iB72 = eqjx.b(eqjyVar3.b);
                                            cqbdVarE42.A(str52, eqjx.a(iB72 != 0 ? iB72 : 1));
                                            cqbdVarE42.A(bzmz.v.a, "Ignore");
                                            cqbdVarE42.A(bzmz.w.a, eqjyVar3.c);
                                            cqbdVarE42.A(bzmz.x.a, "Conversation does not exist in bugle database.");
                                            cqbdVarE42.I("ConversationEvent received");
                                            cqbdVarE42.r();
                                            return;
                                        }
                                        Optional optional = optionalEmpty;
                                        ConversationIdType conversationIdTypeC = bojhVarA.C();
                                        if (optional.isPresent()) {
                                            epjs epjsVarB = epjs.b(((epjp) optional.get()).b);
                                            if (epjsVarB == null) {
                                                epjsVarB = epjs.UNRECOGNIZED;
                                            }
                                            bvdk bvdkVar = (bvdk) ((ekod) uak.d).d.get(epjsVarB);
                                            if (bvdkVar == null) {
                                                cqbd cqbdVarE5 = uak.a.e();
                                                String str6 = bzmz.t.a;
                                                int iB8 = eqjx.b(eqjyVar3.b);
                                                if (iB8 == 0) {
                                                    iB8 = 1;
                                                }
                                                cqbdVarE5.A(str6, eqjx.a(iB8));
                                                cqbdVarE5.A(bzmz.v.a, "Process");
                                                cqbdVarE5.A(bzmz.w.a, eqjyVar3.c);
                                                cqbdVarE5.I("Invalid archive status");
                                                cqbdVarE5.r();
                                            } else if (bojhVarA.G() == bvdkVar) {
                                                uak.b(eqjyVar3, "Did not update conversation status: remote state matched local state");
                                            } else {
                                                eieu eieuVarK = eiiy.k("CmsDatabaseOperations#updateConversationArchiveStatus");
                                                try {
                                                    bote boteVar = new bote();
                                                    boteVar.ap("updateConversationArchiveStatus");
                                                    boteVar.h(bvdkVar);
                                                    boteVar.f(conversationIdTypeC);
                                                    eieuVarK.close();
                                                    cqbd cqbdVarC = uak.a.c();
                                                    String str7 = bzmz.t.a;
                                                    int iB9 = eqjx.b(eqjyVar3.b);
                                                    if (iB9 == 0) {
                                                        iB9 = 1;
                                                    }
                                                    cqbdVarC.A(str7, eqjx.a(iB9));
                                                    cqbdVarC.A(bzmz.v.a, "Process");
                                                    cqbdVarC.A(bzmz.w.a, eqjyVar3.c);
                                                    cqbdVarC.I("Updated conversation status based on CMS conversation event.");
                                                    cqbdVarC.r();
                                                    z = true;
                                                } catch (Throwable th) {
                                                    try {
                                                        eieuVarK.close();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                    throw th;
                                                }
                                            }
                                            z = false;
                                        } else {
                                            z = false;
                                        }
                                        Optional optional2 = optionalA;
                                        uak uakVar3 = uakVar2;
                                        boolean zD = optional2.isPresent() ? uakVar3.d(conversationIdTypeC, (epkb) optional2.get(), bojhVarA, eqjyVar3) : false;
                                        if (z || zD) {
                                            cqbd cqbdVarC2 = uak.a.c();
                                            String str8 = bzmz.t.a;
                                            int iB10 = eqjx.b(eqjyVar3.b);
                                            cqbdVarC2.A(str8, eqjx.a(iB10 != 0 ? iB10 : 1));
                                            cqbdVarC2.A(bzmz.w.a, eqjyVar3.c);
                                            cqbdVarC2.B("Conversation status updated", z);
                                            cqbdVarC2.B("Read status updated", zD);
                                            cqbdVarC2.I("Updated conversation");
                                            cqbdVarC2.r();
                                        } else {
                                            cqbd cqbdVarA2 = uak.a.a();
                                            String str9 = bzmz.t.a;
                                            int iB11 = eqjx.b(eqjyVar3.b);
                                            cqbdVarA2.A(str9, eqjx.a(iB11 != 0 ? iB11 : 1));
                                            cqbdVarA2.A(bzmz.w.a, eqjyVar3.c);
                                            cqbdVarA2.I("No conversation fields updated");
                                            cqbdVarA2.r();
                                        }
                                        uakVar3.c(conversationIdTypeC, zD);
                                    }
                                });
                            }
                            uak.b(eqjyVar2, "Unable to get a ReadStatus or ConversationStatus object.");
                            return eijx.e(null);
                        } catch (Throwable th) {
                            cqbd cqbdVarE5 = uak.a.e();
                            String str6 = bzmz.t.a;
                            int iB8 = eqjx.b(eqjyVar2.b);
                            cqbdVarE5.A(str6, eqjx.a(iB8 != 0 ? iB8 : 1));
                            cqbdVarE5.A(bzmz.v.a, "Failed to process read status");
                            cqbdVarE5.A(bzmz.w.a, eqjyVar2.c);
                            cqbdVarE5.s(th);
                            return eijx.d(th);
                        }
                    } catch (Throwable th2) {
                        cqbd cqbdVarE6 = uak.a.e();
                        String str7 = bzmz.t.a;
                        int iB9 = eqjx.b(eqjyVar2.b);
                        cqbdVarE6.A(str7, eqjx.a(iB9 != 0 ? iB9 : 1));
                        cqbdVarE6.A(bzmz.v.a, "Failed to process conversation status");
                        cqbdVarE6.A(bzmz.w.a, eqjyVar2.c);
                        cqbdVarE6.s(th2);
                        return eijx.d(th2);
                    }
                }
            }, uakVar.g).f(fbtf.class, new eooz() { // from class: uaj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    fbtf fbtfVar = (fbtf) obj;
                    Status status = fbtfVar.a;
                    cqce cqceVar = uak.a;
                    if (!status.getCode().equals(Status.Code.NOT_FOUND)) {
                        return eijx.d(fbtfVar);
                    }
                    eqjy eqjyVar2 = eqjyVar;
                    cqbd cqbdVarE2 = uak.a.e();
                    String str3 = bzmz.t.a;
                    int iB5 = eqjx.b(eqjyVar2.b);
                    if (iB5 == 0) {
                        iB5 = 1;
                    }
                    cqbdVarE2.A(str3, eqjx.a(iB5));
                    cqbdVarE2.A(bzmz.v.a, "Ignore");
                    cqbdVarE2.A(bzmz.w.a, eqjyVar2.c);
                    cqbdVarE2.A(bzmz.x.a, "Conversation does not exist in CMS.");
                    cqbdVarE2.I("ConversationEvent received");
                    cqbdVarE2.r();
                    return eijx.e(null);
                }
            }, uakVar.h);
        }
        if (eqjyVar.d.contains("most_recent_read_message_time_web")) {
            return uakVar.e.m(eqjyVar.c).i(new eooz() { // from class: uag
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    final uak uakVar2 = uakVar;
                    eqjv eqjvVar = (eqjv) obj;
                    final eqjy eqjyVar2 = eqjyVar;
                    try {
                        final Optional optionalA = uakVar2.a(eqjvVar, eqjyVar2);
                        if (!optionalA.isEmpty()) {
                            return uakVar2.i.b("ConversationUpdateEventHandler#handleUpdatedMostRecentReadMessageTime", new Runnable() { // from class: uae
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.lang.Runnable
                                public final void run() {
                                    eqjy eqjyVar3 = eqjyVar2;
                                    bojh bojhVarA = botm.a(eqjyVar3.c);
                                    if (bojhVarA == null) {
                                        cqbd cqbdVarE2 = uak.a.e();
                                        String str3 = bzmz.t.a;
                                        int iB5 = eqjx.b(eqjyVar3.b);
                                        cqbdVarE2.A(str3, eqjx.a(iB5 != 0 ? iB5 : 1));
                                        cqbdVarE2.A(bzmz.v.a, "Ignore");
                                        cqbdVarE2.A(bzmz.w.a, eqjyVar3.c);
                                        cqbdVarE2.A(bzmz.x.a, "Conversation does not exist in bugle database.");
                                        cqbdVarE2.I("ConversationEvent received");
                                        cqbdVarE2.r();
                                        return;
                                    }
                                    Optional optional = optionalA;
                                    uak uakVar3 = uakVar2;
                                    ConversationIdType conversationIdTypeC = bojhVarA.C();
                                    if (uakVar3.d(conversationIdTypeC, (epkb) optional.get(), bojhVarA, eqjyVar3)) {
                                        uakVar3.c(conversationIdTypeC, true);
                                        return;
                                    }
                                    cqbd cqbdVarA2 = uak.a.a();
                                    String str4 = bzmz.t.a;
                                    int iB6 = eqjx.b(eqjyVar3.b);
                                    cqbdVarA2.A(str4, eqjx.a(iB6 != 0 ? iB6 : 1));
                                    cqbdVarA2.A(bzmz.w.a, eqjyVar3.c);
                                    cqbdVarA2.I("Conversation read status not updated");
                                    cqbdVarA2.r();
                                }
                            });
                        }
                        uak.b(eqjyVar2, "Unable to get a ReadStatus object.");
                        return eijx.e(null);
                    } catch (Throwable th) {
                        cqbd cqbdVarE2 = uak.a.e();
                        String str3 = bzmz.t.a;
                        int iB5 = eqjx.b(eqjyVar2.b);
                        if (iB5 == 0) {
                            iB5 = 1;
                        }
                        cqbdVarE2.A(str3, eqjx.a(iB5));
                        cqbdVarE2.A(bzmz.v.a, "Failed to process event");
                        cqbdVarE2.A(bzmz.w.a, eqjyVar2.c);
                        cqbdVarE2.s(th);
                        return eijx.d(th);
                    }
                }
            }, uakVar.g).f(fbtf.class, new eooz() { // from class: uah
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    fbtf fbtfVar = (fbtf) obj;
                    Status status = fbtfVar.a;
                    cqce cqceVar = uak.a;
                    if (!status.getCode().equals(Status.Code.NOT_FOUND)) {
                        return eijx.d(fbtfVar);
                    }
                    eqjy eqjyVar2 = eqjyVar;
                    cqbd cqbdVarE2 = uak.a.e();
                    String str3 = bzmz.t.a;
                    int iB5 = eqjx.b(eqjyVar2.b);
                    if (iB5 == 0) {
                        iB5 = 1;
                    }
                    cqbdVarE2.A(str3, eqjx.a(iB5));
                    cqbdVarE2.A(bzmz.v.a, "Ignore");
                    cqbdVarE2.A(bzmz.w.a, eqjyVar2.c);
                    cqbdVarE2.A(bzmz.x.a, "Conversation does not exist in CMS.");
                    cqbdVarE2.I("ConversationEvent received");
                    cqbdVarE2.r();
                    return eijx.e(null);
                }
            }, uakVar.h);
        }
        uak.b(eqjyVar, "No most_recent_read_message_time_web");
        return eijx.e(null);
    }
}
