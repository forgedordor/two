package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cguq extends fcyz implements fdat {
    int a;
    final /* synthetic */ cgur b;
    final /* synthetic */ ConversationIdType c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cguq(cgur cgurVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cgurVar;
        this.c = conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cguq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v6, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014d A[Catch: Exception -> 0x0038, TryCatch #1 {Exception -> 0x0038, blocks: (B:6:0x0023, B:47:0x01f5, B:49:0x01fd, B:51:0x0214, B:7:0x002a, B:34:0x0134, B:36:0x014d, B:38:0x0159, B:40:0x0168, B:42:0x019f, B:44:0x01c9, B:43:0x01b7, B:53:0x0226, B:54:0x022d, B:55:0x022e, B:56:0x0235, B:57:0x0236, B:58:0x023d, B:8:0x0031, B:30:0x00ca, B:32:0x00ec, B:13:0x003e, B:23:0x00a3, B:26:0x00b2, B:63:0x0259, B:14:0x0042, B:16:0x0050, B:17:0x006a, B:18:0x0075, B:20:0x007b, B:22:0x008b, B:60:0x023f), top: B:68:0x001d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01fd A[Catch: Exception -> 0x0038, TryCatch #1 {Exception -> 0x0038, blocks: (B:6:0x0023, B:47:0x01f5, B:49:0x01fd, B:51:0x0214, B:7:0x002a, B:34:0x0134, B:36:0x014d, B:38:0x0159, B:40:0x0168, B:42:0x019f, B:44:0x01c9, B:43:0x01b7, B:53:0x0226, B:54:0x022d, B:55:0x022e, B:56:0x0235, B:57:0x0236, B:58:0x023d, B:8:0x0031, B:30:0x00ca, B:32:0x00ec, B:13:0x003e, B:23:0x00a3, B:26:0x00b2, B:63:0x0259, B:14:0x0042, B:16:0x0050, B:17:0x006a, B:18:0x0075, B:20:0x007b, B:22:0x008b, B:60:0x023f), top: B:68:0x001d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0214 A[Catch: Exception -> 0x0038, TryCatch #1 {Exception -> 0x0038, blocks: (B:6:0x0023, B:47:0x01f5, B:49:0x01fd, B:51:0x0214, B:7:0x002a, B:34:0x0134, B:36:0x014d, B:38:0x0159, B:40:0x0168, B:42:0x019f, B:44:0x01c9, B:43:0x01b7, B:53:0x0226, B:54:0x022d, B:55:0x022e, B:56:0x0235, B:57:0x0236, B:58:0x023d, B:8:0x0031, B:30:0x00ca, B:32:0x00ec, B:13:0x003e, B:23:0x00a3, B:26:0x00b2, B:63:0x0259, B:14:0x0042, B:16:0x0050, B:17:0x006a, B:18:0x0075, B:20:0x007b, B:22:0x008b, B:60:0x023f), top: B:68:0x001d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0236 A[Catch: Exception -> 0x0038, TryCatch #1 {Exception -> 0x0038, blocks: (B:6:0x0023, B:47:0x01f5, B:49:0x01fd, B:51:0x0214, B:7:0x002a, B:34:0x0134, B:36:0x014d, B:38:0x0159, B:40:0x0168, B:42:0x019f, B:44:0x01c9, B:43:0x01b7, B:53:0x0226, B:54:0x022d, B:55:0x022e, B:56:0x0235, B:57:0x0236, B:58:0x023d, B:8:0x0031, B:30:0x00ca, B:32:0x00ec, B:13:0x003e, B:23:0x00a3, B:26:0x00b2, B:63:0x0259, B:14:0x0042, B:16:0x0050, B:17:0x006a, B:18:0x0075, B:20:0x007b, B:22:0x008b, B:60:0x023f), top: B:68:0x001d, inners: #0 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object objC2;
        aoer aoerVarH;
        Object objC3;
        cbcw cbcwVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                cgur cgurVar = this.b;
                ConversationIdType conversationIdType = this.c;
                try {
                    if (((bakt) cgurVar.f.b()).c(conversationIdType) != 0) {
                        ekrw ekrwVarF = cgur.a.f();
                        ekrwVarF.X(eksq.a, "BugleGemini");
                        ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender", "isPenpalConversation", 133, "BardDeletionSender.kt")).q("Not a 1:1 conversation, skipping check for Penpal participant");
                    } else {
                        ekqh it = bbca.e(conversationIdType).iterator();
                        it.getClass();
                        while (it.hasNext()) {
                            if (fdgn.j(((ParticipantsTable.BindData) it.next()).T(), "+18339913448", false)) {
                                ekrw ekrwVarF2 = cgur.a.f();
                                ekrwVarF2.X(eksq.a, "BugleGemini");
                                ((ekrd) ekrwVarF2.h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender", "isPenpalConversation", 142, "BardDeletionSender.kt")).q("Found Penpal participant");
                                fcsu fcsuVar = cgurVar.g;
                                if (((Optional) fcsuVar.b()).isEmpty()) {
                                    return false;
                                }
                                cgte cgteVar = (cgte) ((Optional) fcsuVar.b()).get();
                                this.a = 1;
                                objC = cgteVar.c(this);
                                if (objC == fcylVar) {
                                }
                                return fcylVar;
                            }
                        }
                        ekrw ekrwVarF3 = cgur.a.f();
                        ekrwVarF3.X(eksq.a, "BugleGemini");
                        ((ekrd) ekrwVarF3.h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender", "isPenpalConversation", 147, "BardDeletionSender.kt")).q("No Penpal participant found");
                    }
                } catch (Exception e) {
                    ekrw ekrwVarI = cgur.a.i();
                    ekrwVarI.X(eksq.a, "BugleGemini");
                    ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender", "isPenpalConversation", 150, "BardDeletionSender.kt")).q("Failed to check if Penpal conversation exists");
                }
                return false;
            }
            if (i == 1) {
                fctl.b(obj);
                objC = obj;
            } else {
                if (i != 2) {
                    fctl.b(obj);
                    objC3 = obj;
                    cbcwVar = (cbcw) objC3;
                    if (!cbcwVar.e()) {
                        this.b.h.c("Bugle.Penpal.Transport.DeletionSender.Success");
                        return Boolean.valueOf(cbcwVar.e());
                    }
                    cgur cgurVar2 = this.b;
                    Context context = cgurVar2.b;
                    String string = context.getString(R.string.gemini_delete_failure_toast_message);
                    string.getClass();
                    cgsd.a(context, string);
                    cgurVar2.h.c("Bugle.Penpal.Transport.DeletionSender.Failure");
                    return false;
                }
                fctl.b(obj);
                objC2 = obj;
                ajts ajtsVar = (ajts) objC2;
                cgur cgurVar3 = this.b;
                aubq aubqVarC = ((asqx) cgurVar3.e.b()).c("+18339913448");
                ajtsVar.getClass();
                aoerVarH = ajtsVar.h();
                if (aoerVarH != null) {
                    throw new IllegalStateException("Failed to get active self identity");
                }
                alqm alqmVar = (alqm) fdct.b(aoerVarH.o());
                if (alqmVar == null) {
                    throw new IllegalStateException("Failed to get self messaging identity");
                }
                Optional optionalE = alqmVar.e();
                optionalE.getClass();
                aubq aubqVar = (aubq) fdct.b(optionalE);
                if (aubqVar == null) {
                    throw new IllegalStateException("Failed to get self rcs identifier");
                }
                boolean zT = ajtsVar.t();
                cguy cguyVar = cgurVar3.c;
                cguz cguzVar = (cguz) cgva.a.createBuilder();
                cguzVar.getClass();
                cguzVar.copyOnWrite();
                cgva cgvaVar = (cgva) cguzVar.instance;
                cgvaVar.c = aubqVar;
                cgvaVar.b |= 1;
                cguzVar.copyOnWrite();
                ((cgva) cguzVar.instance).e = zT;
                if (cgurVar3.j.a()) {
                    awky awkyVarB = awjj.b(ajtsVar.G());
                    cguzVar.copyOnWrite();
                    cgva cgvaVar2 = (cgva) cguzVar.instance;
                    cgvaVar2.g = awkyVarB;
                    cgvaVar2.b |= 8;
                } else {
                    aubqVarC.getClass();
                    cguzVar.copyOnWrite();
                    cgva cgvaVar3 = (cgva) cguzVar.instance;
                    cgvaVar3.d = aubqVarC;
                    cgvaVar3.b |= 2;
                }
                evsn evsnVarBuild = cguzVar.build();
                evsnVarBuild.getClass();
                eiju eijuVarA = ((cazj) cguyVar.a.b()).a(cbcu.f("bard_deletion_sender", (cgva) evsnVarBuild)).a();
                eijuVarA.getClass();
                this.a = 3;
                objC3 = fdxs.c(eijuVarA, this);
                if (objC3 == fcylVar) {
                    return fcylVar;
                }
                cbcwVar = (cbcw) objC3;
                if (!cbcwVar.e()) {
                }
            }
            if (objC == null) {
                ekrw ekrwVarJ = cgur.a.j();
                ekrwVarJ.X(eksq.a, "BugleGemini");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender$sendBardDeleteConversationRequestIfNeeded$1", "invokeSuspend", 74, "BardDeletionSender.kt")).q("Attempted to delete Penpal conversation with no active account set");
                this.b.h.c("Bugle.Penpal.Transport.DeletionSender.NoAccountSet");
                return false;
            }
            ekrw ekrwVarH = cgur.a.h();
            ekrwVarH.X(eksq.a, "BugleGemini");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender$sendBardDeleteConversationRequestIfNeeded$1", "invokeSuspend", 79, "BardDeletionSender.kt")).q("Sending Penpal activity deletion signal message");
            cgur cgurVar4 = this.b;
            cgurVar4.h.c("Bugle.Penpal.Transport.DeletionSender.Attempt");
            BugleConversationId bugleConversationId = new BugleConversationId(this.c);
            this.a = 2;
            eiju eijuVarB = ((DefaultConversation) ((ajvr) cgurVar4.d.b()).L(bugleConversationId, false)).f.b();
            eijuVarB.getClass();
            objC2 = fdxs.c(eijuVarB, this);
            if (objC2 != fcylVar) {
                ajts ajtsVar2 = (ajts) objC2;
                cgur cgurVar32 = this.b;
                aubq aubqVarC2 = ((asqx) cgurVar32.e.b()).c("+18339913448");
                ajtsVar2.getClass();
                aoerVarH = ajtsVar2.h();
                if (aoerVarH != null) {
                }
            }
            return fcylVar;
        } catch (Exception e2) {
            ekrw ekrwVarI2 = cgur.a.i();
            ekrwVarI2.X(eksq.a, "BugleGemini");
            ((ekrd) ((ekrd) ekrwVarI2).g(e2).h("com/google/android/apps/messaging/shared/penpal/transport/BardDeletionSender$sendBardDeleteConversationRequestIfNeeded$1", "invokeSuspend", 115, "BardDeletionSender.kt")).q("Failed to send Penpal activity deletion signal message");
            cgur cgurVar5 = this.b;
            Context context2 = cgurVar5.b;
            String string2 = context2.getString(R.string.gemini_delete_failure_toast_message);
            string2.getClass();
            cgsd.a(context2, string2);
            cgurVar5.h.c("Bugle.Penpal.Transport.DeletionSender.Failure");
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cguq(this.b, this.c, fcxyVar);
    }
}
