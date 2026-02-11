package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.MessagesTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csix implements csiw {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csix(fcsu fcsuVar) {
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00e7, code lost:
    
        if (r8 != false) goto L26;
     */
    @Override // defpackage.csiw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(final ConversationIdType conversationIdType, boolean z, csir csirVar) {
        final csio csioVar = (csio) this.a.b();
        if (!((Boolean) crtr.f.e()).booleanValue()) {
            ((eksl) ((eksl) csio.a.e()).h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiSpamReporter", "reportUserFeedback", 150, "MoiraiSpamReporter.java")).q("Flag disabled, skipping reporting user feedback.");
            return;
        }
        bqqz bqqzVarA = bqrg.a();
        bqqzVarA.A("getHadesLatestSpamDetectionsForConversationNew");
        bqqb bqqbVar = bqrg.b.b;
        boolean z2 = false;
        bqqzVarA.w(bqqbVar);
        bqqzVarA.c(new Function() { // from class: csii
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                bqrf bqrfVar = (bqrf) obj;
                eksp ekspVar = csio.a;
                bqrfVar.ap(new dqty("message_spam.source", 1, Integer.valueOf(csdl.h.n)));
                return bqrfVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdr brdrVarD = MessagesTable.d();
        brdrVarD.h(new Function() { // from class: csij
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
                eksp ekspVar = csio.a;
                brecVar.m(conversationIdType);
                return brecVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        brdp brdpVarB = brdrVarD.b();
        bran branVar = MessagesTable.c;
        brao braoVar = branVar.a;
        bqqzVarA.H(dqts.i(brdpVarB, braoVar, bqqbVar).g());
        bqqzVarA.C(new dqxl("$V{messages} DESC, $V{messages} DESC", new Object[]{branVar.i, braoVar}));
        bqqzVarA.y(((Integer) csio.c.e()).intValue());
        bqqc bqqcVar = (bqqc) bqqzVarA.b().q(bqqbVar);
        try {
            ekgb ekgbVarC = bqqcVar.c();
            bqqcVar.close();
            if (ekgbVarC.isEmpty()) {
                ((eksl) csio.a.n().h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiSpamReporter", "reportUserFeedback", 157, "MoiraiSpamReporter.java")).t("MoiraiSpamReporterImpl#reportUserFeedback: No Hades detections for conversation %s.", cqcv.a(conversationIdType));
            }
            if (csirVar != csir.b) {
                if (!z || !ekgbVarC.isEmpty()) {
                    for (ParticipantsTable.BindData bindData : ((bakt) csioVar.k.b()).K(conversationIdType)) {
                        if (bindData.aa() && csdm.a(bindData.o()).f()) {
                            z2 = true;
                        }
                    }
                }
                ((eksl) csio.a.n().h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiSpamReporter", "reportUserFeedback", 164, "MoiraiSpamReporter.java")).I("MoiraiSpamReporterImpl#reportUserFeedback: Should not run for conversation %s, reportedSpam: %b, source: %s", cqcv.a(conversationIdType), Boolean.valueOf(z), csirVar);
                return;
            }
            if (!z) {
                csioVar.a(ekgbVarC, sfp.USER_FEEDBACK_MARKED_NOT_SPAM);
            } else {
                if (ekgbVarC.isEmpty()) {
                    auvh.h(csioVar.i.a(conversationIdType).h(new ejvr() { // from class: csin
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            ConversationIdType conversationIdType2 = conversationIdType;
                            ParticipantsTable.BindData bindData2 = (ParticipantsTable.BindData) obj;
                            if (bindData2 == null) {
                                ((eksl) ((eksl) csio.a.j()).h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiSpamReporter", "reportFalseNegative", 196, "MoiraiSpamReporter.java")).t("MoiraiSpamReporterImpl#reportFalseNegative: No report spam target participant for conversation %s.", cqcv.a(conversationIdType2));
                                return null;
                            }
                            final csio csioVar2 = csioVar;
                            baxe baxeVar = (baxe) csioVar2.j.b();
                            String strR = bindData2.R();
                            eieu eieuVarK = eiiy.k("MessageDatabaseOperations#getEarliestIncomingMessageByConversationAndSender");
                            try {
                                final MessageCoreData messageCoreDataH = baxeVar.h(conversationIdType2, strR, true);
                                eieuVarK.close();
                                if (messageCoreDataH == null) {
                                    ((eksl) ((eksl) csio.a.j()).h("com/google/android/apps/messaging/shared/util/spam/hades/MoiraiSpamReporter", "reportFalseNegative", 209, "MoiraiSpamReporter.java")).t("MoiraiSpamReporterImpl#reportFalseNegative: No messages from spammer for conversation %s.", conversationIdType2);
                                    return null;
                                }
                                auvh.h(((csig) csioVar2.h.b()).a(messageCoreDataH).i(new eooz() { // from class: csil
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        if (!((Boolean) obj2).booleanValue()) {
                                            return eijx.e(new dhvp());
                                        }
                                        csio csioVar3 = csioVar2;
                                        if (((Boolean) csio.d.e()).booleanValue()) {
                                            ((ains) csioVar3.m.b()).c("Bugle.Spam.Hades.FalseNegative.Count");
                                        }
                                        return ((csgi) csioVar3.g.b()).d(((cspk) csioVar3.l.b()).a(messageCoreDataH), sfp.USER_FEEDBACK_MARKED_SPAM);
                                    }
                                }, csioVar2.n));
                                return null;
                            } catch (Throwable th) {
                                try {
                                    eieuVarK.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        }
                    }, csioVar.o));
                    return;
                }
                sfp sfpVar = (sfp) csio.e.get(csirVar);
                sfpVar.getClass();
                csioVar.a(ekgbVarC, sfpVar);
            }
        } catch (Throwable th) {
            try {
                bqqcVar.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
