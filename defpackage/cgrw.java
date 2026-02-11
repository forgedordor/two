package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgrw extends cgiw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/notification2o/unapprovedincomingmessage/UnapprovedIncomingMessageNotificationBlueprint");
    public final ajln b;
    private final Context c;
    private final fdjx d;
    private final aofc e;
    private final cogw f;
    private final fcsu g;
    private final avmp h;
    private final Optional i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgrw(Context context, fdjx fdjxVar, ajln ajlnVar, aofc aofcVar, cogw cogwVar, fcsu fcsuVar, avmp avmpVar, Optional optional, fcsu fcsuVar2) {
        context.getClass();
        fdjxVar.getClass();
        ajlnVar.getClass();
        aofcVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        avmpVar.getClass();
        optional.getClass();
        fcsuVar2.getClass();
        this.c = context;
        this.d = fdjxVar;
        this.b = ajlnVar;
        this.e = aofcVar;
        this.f = cogwVar;
        this.g = fcsuVar;
        this.h = avmpVar;
        this.i = optional;
        this.j = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final /* bridge */ /* synthetic */ eiju a(List list, Object obj) {
        cgrq cgrqVar = (cgrq) obj;
        cgrqVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new cgrt(this, cgrqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Conversation conversation, fcxy fcxyVar) throws Throwable {
        cgrr cgrrVar;
        Conversation conversation2;
        fdci fdciVar;
        fdci fdciVar2;
        fdcg fdcgVar;
        fdci fdciVar3;
        fdcg fdcgVar2;
        cghm cghmVarL;
        cghm cghmVar;
        cghm cghmVar2;
        if (fcxyVar instanceof cgrr) {
            cgrrVar = (cgrr) fcxyVar;
            int i = cgrrVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgrrVar.f = i - Integer.MIN_VALUE;
            } else {
                cgrrVar = new cgrr(this, fcxyVar);
            }
        }
        Object objC = cgrrVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = cgrrVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            if (this.i.isEmpty()) {
                return Optional.empty();
            }
            fdci fdciVar4 = new fdci();
            eiju eijuVarB = conversation.h().b();
            eijuVarB.getClass();
            cgrrVar.a = conversation;
            cgrrVar.b = fdciVar4;
            cgrrVar.c = fdciVar4;
            cgrrVar.f = 1;
            Object objC2 = fdxs.c(eijuVarB, cgrrVar);
            if (objC2 != fcylVar) {
                conversation2 = conversation;
                fdciVar = fdciVar4;
                objC = objC2;
                fdciVar2 = fdciVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cghmVarL = (cghm) cgrrVar.c;
                cghmVar2 = (cghm) cgrrVar.b;
                cghmVar = (cghm) cgrrVar.a;
                fctl.b(objC);
                cghmVarL.c((IconCompat) objC);
                cghmVar2.h(2147483646);
                cghmVar2.b(Optional.empty());
                return Optional.of(cghmVar.a());
            }
            fdcgVar = cgrrVar.g;
            fdcgVar2 = (fdcg) cgrrVar.c;
            fdciVar3 = (fdci) cgrrVar.b;
            conversation2 = (Conversation) cgrrVar.a;
            fctl.b(objC);
            fdcgVar.a = ((ekgb) objC).size();
            cghmVarL = cghn.l();
            cggj cggjVar = (cggj) cghmVarL;
            cggjVar.b = ((BugleConversationId) conversation2.d()).a;
            cghmVarL.f(conversation2.d());
            Optional optional = this.i;
            cggjVar.a = ((cqdn) optional.get()).e(((BugleConversationId) conversation2.d()).a);
            cghmVarL.d(((ajlk) fdciVar3.a).m());
            cghmVarL.e(((ajlk) fdciVar3.a).c().equals(ajlj.GROUP));
            boolean z = (((aptm) this.j.b()).a() || cdmm.d(((ajlk) fdciVar3.a).e())) ? false : true;
            cqdn cqdnVar = (cqdn) optional.get();
            Uri uriA = ((ajlk) fdciVar3.a).a();
            uriA.getClass();
            eiju eijuVarC = cqdnVar.c(uriA.toString(), this.c, z, fdcgVar2.a);
            eijuVarC.getClass();
            cgrrVar.a = cghmVarL;
            cgrrVar.b = cghmVarL;
            cgrrVar.c = cghmVarL;
            cgrrVar.g = null;
            cgrrVar.f = 3;
            objC = fdxs.c(eijuVarC, cgrrVar);
            if (objC != fcylVar) {
                cghmVar = cghmVarL;
                cghmVar2 = cghmVar;
                cghmVarL.c((IconCompat) objC);
                cghmVar2.h(2147483646);
                cghmVar2.b(Optional.empty());
                return Optional.of(cghmVar.a());
            }
            return fcylVar;
        }
        fdciVar = (fdci) cgrrVar.c;
        fdciVar2 = (fdci) cgrrVar.b;
        conversation2 = (Conversation) cgrrVar.a;
        fctl.b(objC);
        fdciVar.a = objC;
        fdcgVar = new fdcg();
        eiju eijuVarB2 = conversation2.i().b();
        eijuVarB2.getClass();
        cgrrVar.a = conversation2;
        cgrrVar.b = fdciVar2;
        cgrrVar.c = fdcgVar;
        cgrrVar.g = fdcgVar;
        cgrrVar.f = 2;
        objC = fdxs.c(eijuVarB2, cgrrVar);
        if (objC != fcylVar) {
            fdciVar3 = fdciVar2;
            fdcgVar2 = fdcgVar;
            fdcgVar.a = ((ekgb) objC).size();
            cghmVarL = cghn.l();
            cggj cggjVar2 = (cggj) cghmVarL;
            cggjVar2.b = ((BugleConversationId) conversation2.d()).a;
            cghmVarL.f(conversation2.d());
            Optional optional2 = this.i;
            cggjVar2.a = ((cqdn) optional2.get()).e(((BugleConversationId) conversation2.d()).a);
            cghmVarL.d(((ajlk) fdciVar3.a).m());
            cghmVarL.e(((ajlk) fdciVar3.a).c().equals(ajlj.GROUP));
            if (((aptm) this.j.b()).a()) {
            }
            cqdn cqdnVar2 = (cqdn) optional2.get();
            Uri uriA2 = ((ajlk) fdciVar3.a).a();
            uriA2.getClass();
            eiju eijuVarC2 = cqdnVar2.c(uriA2.toString(), this.c, z, fdcgVar2.a);
            eijuVarC2.getClass();
            cgrrVar.a = cghmVarL;
            cgrrVar.b = cghmVarL;
            cgrrVar.c = cghmVarL;
            cgrrVar.g = null;
            cgrrVar.f = 3;
            objC = fdxs.c(eijuVarC2, cgrrVar);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final cgkq c() {
        return new cgrv();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final cglf d() {
        return cglf.NT_INCOMING_UNAPPROVED_MESSAGE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final eiju e() {
        eiju eijuVarE = eijx.e(true);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgiw
    public final String g() {
        return "msg";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(BugleConversationId bugleConversationId, fcxy fcxyVar) {
        cgrs cgrsVar;
        Conversation conversationA;
        Object objC;
        BugleConversationId bugleConversationId2;
        Conversation conversation;
        ajlk ajlkVar;
        Object obj;
        cgjg cgjgVar;
        Intent intentE;
        Object obj2;
        Conversation conversation2;
        BugleConversationId bugleConversationId3;
        Object obj3;
        Object obj4;
        Object obj5;
        if (fcxyVar instanceof cgrs) {
            cgrsVar = (cgrs) fcxyVar;
            int i = cgrsVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgrsVar.i = i - Integer.MIN_VALUE;
            } else {
                cgrsVar = new cgrs(this, fcxyVar);
            }
        }
        Object objI = cgrsVar.g;
        Object obj6 = fcyl.a;
        int i2 = cgrsVar.i;
        if (i2 == 0) {
            fctl.b(objI);
            conversationA = this.b.a(bugleConversationId, ajlm.MINIMAL);
            eiju eijuVarB = conversationA.h().b();
            eijuVarB.getClass();
            cgrsVar.a = bugleConversationId;
            cgrsVar.b = conversationA;
            cgrsVar.i = 1;
            objC = fdxs.c(eijuVarB, cgrsVar);
            if (objC != obj6) {
            }
            return obj6;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj5 = (cgjg) cgrsVar.b;
                    obj4 = (cgjg) cgrsVar.a;
                    fctl.b(objI);
                    ((cgjg) obj5).d((Optional) objI);
                    return ((cgjg) obj4).a();
                }
                Object obj7 = cgrsVar.f;
                Intent intent = (Intent) cgrsVar.e;
                obj2 = cgrsVar.d;
                cgjg cgjgVar2 = (cgjg) cgrsVar.c;
                conversation2 = (Conversation) cgrsVar.b;
                bugleConversationId3 = (BugleConversationId) cgrsVar.a;
                fctl.b(objI);
                intentE = intent;
                obj = cgjgVar2;
                obj3 = obj7;
                ((cgjg) obj3).g((cgkt) objI);
                cgjg cgjgVar3 = (cgjg) obj2;
                cgjgVar3.h(Optional.of("UnapprovedIncomingMessageNotification:".concat(String.valueOf(bugleConversationId3.b()))));
                intentE.getClass();
                Context context = this.c;
                ekgb ekgbVarR = ekgb.r(cgis.o(cgit.NAT_ASK_PARENT_FOR_APPROVAL, IconCompat.h(context, R.drawable.gs_waving_hand_vd_theme_24), context.getString(R.string.ask_your_parent_for_approval_action), intentE, Optional.empty()).a());
                ekgbVarR.getClass();
                cgjgVar3.e(Optional.of(ekgbVarR));
                conversation2.getClass();
                cgrsVar.a = obj;
                cgrsVar.b = obj2;
                cgrsVar.c = null;
                cgrsVar.d = null;
                cgrsVar.e = null;
                cgrsVar.f = null;
                cgrsVar.i = 4;
                objI = b(conversation2, cgrsVar);
                if (objI != obj6) {
                    obj4 = obj;
                    obj5 = obj2;
                    ((cgjg) obj5).d((Optional) objI);
                    return ((cgjg) obj4).a();
                }
                return obj6;
            }
            cgjg cgjgVar4 = (cgjg) cgrsVar.e;
            obj = cgrsVar.d;
            ajlkVar = (ajlk) cgrsVar.c;
            conversation = (Conversation) cgrsVar.b;
            bugleConversationId2 = (BugleConversationId) cgrsVar.a;
            fctl.b(objI);
            cgjgVar = cgjgVar4;
            PendingIntent pendingIntent = (PendingIntent) objI;
            intentE = this.h.e(this.c);
            intentE.putExtra("via_notification", true);
            pendingIntent.getClass();
            cgjgVar.c(cgkm.f(intentE, false, 0, Optional.of(pendingIntent), Optional.empty()));
            ajlkVar.getClass();
            cgrsVar.a = bugleConversationId2;
            cgrsVar.b = conversation;
            cgrsVar.c = obj;
            cgrsVar.d = cgjgVar;
            cgrsVar.e = intentE;
            cgrsVar.f = cgjgVar;
            cgrsVar.i = 3;
            objI = i(ajlkVar, cgrsVar);
            if (objI != obj6) {
                obj2 = cgjgVar;
                conversation2 = conversation;
                bugleConversationId3 = bugleConversationId2;
                obj3 = cgjgVar;
                ((cgjg) obj3).g((cgkt) objI);
                cgjg cgjgVar32 = (cgjg) obj2;
                cgjgVar32.h(Optional.of("UnapprovedIncomingMessageNotification:".concat(String.valueOf(bugleConversationId3.b()))));
                intentE.getClass();
                Context context2 = this.c;
                ekgb ekgbVarR2 = ekgb.r(cgis.o(cgit.NAT_ASK_PARENT_FOR_APPROVAL, IconCompat.h(context2, R.drawable.gs_waving_hand_vd_theme_24), context2.getString(R.string.ask_your_parent_for_approval_action), intentE, Optional.empty()).a());
                ekgbVarR2.getClass();
                cgjgVar32.e(Optional.of(ekgbVarR2));
                conversation2.getClass();
                cgrsVar.a = obj;
                cgrsVar.b = obj2;
                cgrsVar.c = null;
                cgrsVar.d = null;
                cgrsVar.e = null;
                cgrsVar.f = null;
                cgrsVar.i = 4;
                objI = b(conversation2, cgrsVar);
                if (objI != obj6) {
                }
            }
            return obj6;
        }
        Conversation conversation3 = (Conversation) cgrsVar.b;
        BugleConversationId bugleConversationId4 = (BugleConversationId) cgrsVar.a;
        fctl.b(objI);
        conversationA = conversation3;
        bugleConversationId = bugleConversationId4;
        objC = objI;
        ajlk ajlkVar2 = (ajlk) objC;
        cgjg cgjgVarN = cgjh.n();
        cgjgVarN.i(true);
        cgjgVarN.j(false);
        cdoj cdojVar = (cdoj) this.g.b();
        String strB = bugleConversationId.b();
        strB.getClass();
        cgrsVar.a = bugleConversationId;
        cgrsVar.b = conversationA;
        cgrsVar.c = ajlkVar2;
        cgrsVar.d = cgjgVarN;
        cgrsVar.e = cgjgVarN;
        cgrsVar.i = 2;
        Object objA = cdojVar.a(strB, cgrsVar);
        if (objA != obj6) {
            bugleConversationId2 = bugleConversationId;
            cgjg cgjgVar5 = cgjgVarN;
            conversation = conversationA;
            objI = objA;
            ajlkVar = ajlkVar2;
            obj = cgjgVar5;
            cgjgVar = cgjgVar5;
            PendingIntent pendingIntent2 = (PendingIntent) objI;
            intentE = this.h.e(this.c);
            intentE.putExtra("via_notification", true);
            pendingIntent2.getClass();
            cgjgVar.c(cgkm.f(intentE, false, 0, Optional.of(pendingIntent2), Optional.empty()));
            ajlkVar.getClass();
            cgrsVar.a = bugleConversationId2;
            cgrsVar.b = conversation;
            cgrsVar.c = obj;
            cgrsVar.d = cgjgVar;
            cgrsVar.e = intentE;
            cgrsVar.f = cgjgVar;
            cgrsVar.i = 3;
            objI = i(ajlkVar, cgrsVar);
            if (objI != obj6) {
            }
        }
        return obj6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(ajlk ajlkVar, fcxy fcxyVar) throws Throwable {
        cgru cgruVar;
        aoer aoerVarH;
        ajlk ajlkVar2;
        ajlk ajlkVar3;
        if (fcxyVar instanceof cgru) {
            cgruVar = (cgru) fcxyVar;
            int i = cgruVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgruVar.d = i - Integer.MIN_VALUE;
            } else {
                cgruVar = new cgru(this, fcxyVar);
            }
        }
        Object objC = cgruVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cgruVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            aoerVarH = ajlkVar.h();
            ajlkVar2 = ajlkVar;
            if (aoerVarH == null) {
                eiju eijuVarB = this.e.a().b();
                eijuVarB.getClass();
                cgruVar.a = ajlkVar;
                cgruVar.d = 1;
                objC = fdxs.c(eijuVarB, cgruVar);
                ajlkVar3 = ajlkVar;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            Context context = this.c;
            String string = context.getString(R.string.im_notification_self);
            aoerVarH.getClass();
            cgkr cgkrVarU = cgkt.u(cglt.d(string, aoerVarH.c()), fcva.i(cgkp.f(cglt.d(ajlkVar2.m(), ajlkVar2.a()), context.getString(R.string.unapproved_incoming_message_notification_content), this.f.f().toEpochMilli()).a()), ajlkVar2.m(), false);
            cgkrVarU.d(ajlkVar2.m());
            ((cggx) cgkrVarU).a = IconCompat.h(context, R.drawable.notification_icon);
            cgkrVarU.c(context.getColor(R.color.primary_brand_icon_color));
            return cgkrVarU.a();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = cgruVar.a;
        fctl.b(objC);
        ajlkVar3 = obj;
        objC.getClass();
        aoerVarH = (aoer) fcva.N((List) objC);
        ajlkVar2 = ajlkVar3;
        Context context2 = this.c;
        String string2 = context2.getString(R.string.im_notification_self);
        aoerVarH.getClass();
        cgkr cgkrVarU2 = cgkt.u(cglt.d(string2, aoerVarH.c()), fcva.i(cgkp.f(cglt.d(ajlkVar2.m(), ajlkVar2.a()), context2.getString(R.string.unapproved_incoming_message_notification_content), this.f.f().toEpochMilli()).a()), ajlkVar2.m(), false);
        cgkrVarU2.d(ajlkVar2.m());
        ((cggx) cgkrVarU2).a = IconCompat.h(context2, R.drawable.notification_icon);
        cgkrVarU2.c(context2.getColor(R.color.primary_brand_icon_color));
        return cgkrVarU2.a();
    }
}
