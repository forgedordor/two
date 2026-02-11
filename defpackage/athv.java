package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.action.DoNothingAction;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.message.part.MessagePartCoreData;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.rcs.client.messaging.data.ContentType;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class athv implements athk {
    private static final ekrg e = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep");
    public final ayrm a;
    public final fcsu b;
    public final axzc c;
    public final fcsu d;
    private final fcyh f;
    private final fcyh g;
    private final fdjx h;
    private final fcsu i;
    private final cogw j;
    private final aqvb k;
    private final arae l;
    private final arag m;
    private final aqzn n;
    private final atjr o = atjr.i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public athv(fcyh fcyhVar, fcyh fcyhVar2, fdjx fdjxVar, ayrm ayrmVar, fcsu fcsuVar, fcsu fcsuVar2, axzc axzcVar, cogw cogwVar, aqvb aqvbVar, arae araeVar, arag aragVar, aqzn aqznVar, fcsu fcsuVar3) {
        this.f = fcyhVar;
        this.g = fcyhVar2;
        this.h = fdjxVar;
        this.a = ayrmVar;
        this.b = fcsuVar;
        this.i = fcsuVar2;
        this.c = axzcVar;
        this.j = cogwVar;
        this.k = aqvbVar;
        this.l = araeVar;
        this.m = aragVar;
        this.n = aqznVar;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v58, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v22, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02fe  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        aths athsVar;
        MessageCoreData messageCoreDataA;
        String str;
        boolean z;
        String str2;
        Object objA;
        atii atiiVar2;
        MessageCoreData messageCoreData;
        covb covbVar;
        aths athsVar2;
        fcyl fcylVar;
        aths athsVar3;
        fcyl fcylVar2;
        atha athaVar2;
        Action action;
        atii atiiVar3;
        atha athaVar3 = athaVar;
        atii atiiVar4 = atiiVar;
        if (fcxyVar instanceof aths) {
            athsVar = (aths) fcxyVar;
            int i = athsVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                athsVar.f = i - Integer.MIN_VALUE;
            } else {
                athsVar = new aths(this, fcxyVar);
            }
        }
        aths athsVar4 = athsVar;
        Object objA2 = athsVar4.d;
        fcyl fcylVar3 = fcyl.a;
        int i2 = athsVar4.f;
        if (i2 == 0) {
            fctl.b(objA2);
            if (atiiVar4.e == null || atiiVar4.b == null) {
                throw new IllegalArgumentException("Invalid input in SendStep.");
            }
            messageCoreDataA = athaVar3.a();
            if (messageCoreDataA == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (this.m.a()) {
                str = "SendStep.kt";
            } else {
                str = "SendStep.kt";
                athaVar3.e.c = messageCoreDataA.t();
            }
            z = false;
            if (!this.l.a() && (!this.n.a() || ((cmoi) this.d.b()).c(messageCoreDataA.F()) == null)) {
                z = true;
            }
            if (!z || messageCoreDataA.k() == 4) {
                str2 = str;
                ekrw ekrwVarG = e.g();
                ekrwVarG.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarG;
                ekrdVar.X(coie.j, athaVar3.b);
                ekrdVar.X(cqnc.b, messageCoreDataA.C());
                ekrdVar.X(cqnc.f, messageCoreDataA.F());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 107, str2)).q("Skipping update message status.");
                atiiVar2 = atiiVar4;
                messageCoreData = messageCoreDataA;
                boolean z2 = z;
                atha athaVar4 = athaVar3;
                covbVar = atiiVar2.e;
                if (covbVar != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                ContentType contentType = atiiVar2.b;
                contentType.getClass();
                aucl auclVar = covbVar.a;
                aucj aucjVar = auclVar.c;
                if (aucjVar == null) {
                    aucjVar = aucj.a;
                }
                aucjVar.getClass();
                if (messageCoreData.cB() || bvug.a(aucjVar.c, contentType.toString())) {
                    athsVar2 = athsVar4;
                    fcylVar = fcylVar3;
                } else {
                    ekrw ekrwVarH = e.h();
                    ekrwVarH.X(eksq.a, "BugleFileTransfer");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", "triggerUpdateFallbackUri", 190, str2)).q("Unencrypted message. Updating fallback URI and validity.");
                    aucj aucjVar2 = auclVar.c;
                    if (aucjVar2 == null) {
                        aucjVar2 = aucj.a;
                    }
                    String str3 = aucjVar2.f;
                    str3.getClass();
                    if (str3.length() > 0) {
                        MessagePartCoreData messagePartCoreDataH = messageCoreData.H();
                        if (messagePartCoreDataH == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        messagePartCoreDataH.av(Uri.parse(str3));
                    }
                    fdch fdchVar = new fdch();
                    aucj aucjVar3 = auclVar.c;
                    if (aucjVar3 == null) {
                        aucjVar3 = aucj.a;
                    }
                    evvp evvpVar = aucjVar3.g;
                    if (evvpVar == null) {
                        evvpVar = evvp.a;
                    }
                    evvpVar.getClass();
                    long epochMilli = evxd.d(evvpVar).toEpochMilli();
                    fdchVar.a = epochMilli;
                    if (epochMilli == 0) {
                        long epochMilli2 = this.j.f().toEpochMilli();
                        Object objE = clep.b.e();
                        objE.getClass();
                        epochMilli = epochMilli2 + ((Number) objE).longValue();
                        fdchVar.a = epochMilli;
                    }
                    messageCoreData.bF(epochMilli);
                    if (!this.n.a() || ((cmoi) this.d.b()).c(messageCoreData.F()) == null) {
                        athsVar2 = athsVar4;
                        fcylVar = fcylVar3;
                        auvw.k(this.h, null, null, new athu(this, messageCoreData, str3, fdchVar, null), 3);
                    } else {
                        auvw.k(this.h, null, null, new atht(this, messageCoreData, str3, fdchVar, null), 3);
                        fcylVar = fcylVar3;
                        athsVar2 = athsVar4;
                    }
                }
                ekrw ekrwVarH2 = e.h();
                ekrwVarH2.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                ekrdVar2.X(coie.j, athaVar4.b);
                ekrdVar2.X(cqnc.b, messageCoreData.C());
                ekrdVar2.X(cqnc.f, messageCoreData.F());
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 122, str2)).q("Sending message.");
                fcyh fcyhVarA = eicg.a(this.g);
                athq athqVar = new athq(null, this, messageCoreData, z2);
                athsVar3 = athsVar2;
                athsVar3.a = athaVar4;
                athsVar3.g = atiiVar2;
                athsVar3.b = messageCoreData;
                athsVar3.f = 2;
                objA2 = fdin.a(fcyhVarA, athqVar, athsVar3);
                fcylVar2 = fcylVar;
                if (objA2 == fcylVar2) {
                    return fcylVar2;
                }
                athaVar2 = athaVar4;
                action = (Action) objA2;
                if (action != null) {
                }
            } else {
                messageCoreDataA.bU(4);
                fcyh fcyhVarA2 = eicg.a(this.g);
                athp athpVar = new athp(null, this, messageCoreDataA);
                athsVar4.a = athaVar3;
                athsVar4.g = atiiVar4;
                athsVar4.b = messageCoreDataA;
                athsVar4.c = true;
                athsVar4.f = 1;
                objA = fdin.a(fcyhVarA2, athpVar, athsVar4);
                if (objA == fcylVar3) {
                    return fcylVar3;
                }
            }
        } else if (i2 == 1) {
            boolean z3 = athsVar4.c;
            Object obj = athsVar4.b;
            atii atiiVar5 = athsVar4.g;
            atha athaVar5 = (atha) athsVar4.a;
            fctl.b(objA2);
            messageCoreDataA = obj;
            atiiVar4 = atiiVar5;
            objA = objA2;
            z = z3;
            str = "SendStep.kt";
            athaVar3 = athaVar5;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atiiVar3 = (atii) athsVar4.a;
                fctl.b(objA2);
                return !this.k.a() ? new atii(null, null, null, null, null, null, null, null, null, null, atiiVar3.k, null, 3071) : new atii(null, null, null, null, null, null, null, null, null, null, null, null, 4095);
            }
            Object obj2 = athsVar4.b;
            atii atiiVar6 = athsVar4.g;
            athaVar2 = (atha) athsVar4.a;
            fctl.b(objA2);
            athsVar3 = athsVar4;
            str2 = "SendStep.kt";
            atiiVar2 = atiiVar6;
            messageCoreData = obj2;
            fcylVar2 = fcylVar3;
            action = (Action) objA2;
            if (action != null) {
                ekrw ekrwVarJ = e.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ;
                ekrdVar3.X(cqnc.b, messageCoreData.C());
                ekrdVar3.X(cqnc.f, messageCoreData.F());
                ekrdVar3.X(coie.j, athaVar2.b);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 145, str2)).r("Failed to create SendMessageAction. %d", messageCoreData.k());
                return atik.a;
            }
            if (!this.l.a()) {
                ekrw ekrwVarH3 = e.h();
                ekrwVarH3.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar4 = (ekrd) ekrwVarH3;
                ekrdVar4.X(cqnc.b, messageCoreData.C());
                ekrdVar4.X(cqnc.f, messageCoreData.F());
                ekrdVar4.X(coie.j, athaVar2.b);
                ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 166, str2)).q("Invoking SendMessageAction to send file transfer message.");
                fcyh fcyhVarA3 = eicg.a(this.f);
                athr athrVar = new athr(null, action);
                athsVar3.a = atiiVar2;
                athsVar3.g = null;
                athsVar3.b = null;
                athsVar3.f = 3;
                if (fdin.a(fcyhVarA3, athrVar, athsVar3) == fcylVar2) {
                    return fcylVar2;
                }
            } else {
                if (!(action instanceof DoNothingAction)) {
                    throw new IllegalArgumentException("Unexpected action returned when sending a file transfer message inline");
                }
                ekrw ekrwVarH4 = e.h();
                ekrwVarH4.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar5 = (ekrd) ekrwVarH4;
                ekrdVar5.X(cqnc.b, messageCoreData.C());
                ekrdVar5.X(cqnc.f, messageCoreData.F());
                ekrdVar5.X(coie.j, athaVar2.b);
                ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 159, str2)).q("SendMessageAction executed for a file transfer message.");
            }
            atiiVar3 = atiiVar2;
            if (!this.k.a()) {
            }
        }
        if (((Boolean) objA).booleanValue()) {
            str2 = str;
        } else {
            ekrw ekrwVarJ2 = e.j();
            ekrwVarJ2.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar6 = (ekrd) ekrwVarJ2;
            ekrdVar6.X(cqnc.b, messageCoreDataA.C());
            ekrdVar6.X(cqnc.f, messageCoreDataA.F());
            ekrdVar6.X(coie.j, athaVar3.b);
            str2 = str;
            ((ekrd) ekrdVar6.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/SendStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 98, str2)).q("Failed to update message status.");
            ((ains) this.i.b()).c("Bugle.Rcs.Files.Transfer.Outgoing.MessageNotPresentInDbBeforeSendStep.Count");
        }
        atiiVar2 = atiiVar4;
        messageCoreData = messageCoreDataA;
        boolean z22 = z;
        atha athaVar42 = athaVar3;
        covbVar = atiiVar2.e;
        if (covbVar != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean j() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean k() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean l() {
        return false;
    }
}
