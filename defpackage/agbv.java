package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.InvalidConversationId;
import com.google.android.apps.messaging.ui.conversation.details.ConversationDetailsActivity;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agbv implements afyw {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/targets/ConversationDetailsNavigationHandler");
    private final Activity b;
    private final fcsu c;
    private final ains d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agbv(Activity activity, fcsu fcsuVar, ains ainsVar) {
        ainsVar.getClass();
        this.b = activity;
        this.c = fcsuVar;
        this.d = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: a(Lafzv;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.afyw
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(agbt agbtVar, fcxy fcxyVar) throws Throwable {
        agbu agbuVar;
        ConversationId conversationIdD;
        Object obj;
        uqm uqmVar;
        Object obj2;
        agbt agbtVar2 = agbtVar;
        if (fcxyVar instanceof agbu) {
            agbuVar = (agbu) fcxyVar;
            int i = agbuVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                agbuVar.f = i - Integer.MIN_VALUE;
            } else {
                agbuVar = new agbu(this, fcxyVar);
            }
        }
        Object obj3 = agbuVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = agbuVar.f;
        if (i2 == 0) {
            fctl.b(obj3);
            Object obj4 = agbtVar2.a;
            if (!(obj4 instanceof ajts)) {
                throw new IllegalStateException("Details can only be shown for Bugle conversations");
            }
            ajts ajtsVar = (ajts) obj4;
            if (fdbq.f(ajtsVar.d(), InvalidConversationId.a)) {
                ((ekrd) a.i().h("com/google/android/apps/messaging/navigation/targets/ConversationDetailsNavigationHandler", "navigate", 64, "ConversationDetails.kt")).q("Skip invalid conversation detail opening");
                return fctx.a;
            }
            if (ajtsVar.c() != ajlj.ONE_ON_ONE) {
                if (ajtsVar.c() == ajlj.GROUP) {
                    uqm uqmVar2 = (uqm) this.c.b();
                    Activity activity = this.b;
                    ConversationId conversationIdD2 = ajtsVar.d();
                    boolean z = ajtsVar.A() == 2;
                    int iB = ajtsVar.B();
                    boolean zT = ajtsVar.t();
                    String strM = ajtsVar.m();
                    int i3 = agbtVar2.c;
                    avoe avoeVarF = ajtsVar.F();
                    fcsu fcsuVar = uqmVar2.b;
                    Intent intent = new Intent(activity, (Class<?>) ConversationDetailsActivity.class);
                    intent.putExtra("is_rcs_conversation", z);
                    intent.putExtra("is_group_conversation", true);
                    intent.putExtra("conversation_state", iB);
                    intent.putExtra("global_rcs_group_name", strM);
                    intent.putExtra("conversation_error_state", avoeVarF.a());
                    intent.putExtra("is_e2ee_rcs_conversation", zT);
                    intent.putExtra("conversation_settings_launch_source", i3);
                    if (((aprb) uqmVar2.c.b()).a()) {
                        intent.addCategory("android.intent.category.LAUNCHER");
                    }
                    ajso.d(conversationIdD2, intent, false);
                    eiid.o(activity, intent);
                    ((ains) uqmVar2.a.b()).e("Bugle.UI.PeopleAndOptions", i3);
                }
                this.d.e("Bugle.ContactDetailsPage.Open.Count", agbtVar2.d);
                return fctx.a;
            }
            uqm uqmVar3 = (uqm) this.c.b();
            Object obj5 = this.b;
            conversationIdD = ajtsVar.d();
            eiju eijuVarB = agbtVar2.b.c().b();
            eijuVarB.getClass();
            agbuVar.g = agbtVar2;
            agbuVar.a = obj4;
            agbuVar.h = uqmVar3;
            agbuVar.b = obj5;
            agbuVar.c = conversationIdD;
            agbuVar.f = 1;
            Object objC = fdxs.c(eijuVarB, agbuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = obj4;
            obj3 = objC;
            uqmVar = uqmVar3;
            obj2 = obj5;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj6 = agbuVar.c;
            Object obj7 = agbuVar.b;
            uqm uqmVar4 = agbuVar.h;
            Object obj8 = agbuVar.a;
            agbt agbtVar3 = agbuVar.g;
            fctl.b(obj3);
            conversationIdD = obj6;
            agbtVar2 = agbtVar3;
            obj = obj8;
            uqmVar = uqmVar4;
            obj2 = obj7;
        }
        ajts ajtsVar2 = (ajts) obj;
        Activity activity2 = (Context) obj2;
        Intent intentA = uqmVar.a(activity2, ((ajlh) obj3).i().contains(ajna.RICH), ajtsVar2.B(), ajtsVar2.t(), ajtsVar2.y(), agbtVar2.c, ajtsVar2.I().e);
        ajso.d(conversationIdD, intentA, false);
        eiid.o(activity2, intentA);
        this.d.e("Bugle.ContactDetailsPage.Open.Count", agbtVar2.d);
        return fctx.a;
    }
}
