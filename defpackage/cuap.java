package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuap implements cual {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/startchat/suggestion/GroupSuggestionsAdapterImpl");
    public final fcyh b;
    public final ajln c;
    public final anty d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    private final fdjx h;
    private final Context i;
    private final cucf j;
    private final cudy k;
    private final fcsu l;
    private final fcsu m;
    private final asgz n;
    private final fcsu o;
    private final ardr p;
    private final fdvc q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cuap(fdjx fdjxVar, fcyh fcyhVar, Context context, cucf cucfVar, ajln ajlnVar, anty antyVar, cudy cudyVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, asgz asgzVar, fcsu fcsuVar7, ardr ardrVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        context.getClass();
        cucfVar.getClass();
        ajlnVar.getClass();
        antyVar.getClass();
        cudyVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fcsuVar6.getClass();
        ardrVar.getClass();
        this.h = fdjxVar;
        this.b = fcyhVar;
        this.i = context;
        this.j = cucfVar;
        this.c = ajlnVar;
        this.d = antyVar;
        this.k = cudyVar;
        this.e = fcsuVar2;
        this.l = fcsuVar3;
        this.m = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.n = asgzVar;
        this.o = fcsuVar7;
        this.p = ardrVar;
        this.q = fdtg.b(new fdua(cucfVar.b(), cudyVar.a(), new cuam(this)), fdjxVar, fdur.a(0L, 3), fcvo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cual
    public final fdvc a() {
        return this.q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ekgb ekgbVar, fcxy fcxyVar) throws Throwable {
        cuao cuaoVar;
        djyu djyrVar;
        if (fcxyVar instanceof cuao) {
            cuaoVar = (cuao) fcxyVar;
            int i = cuaoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cuaoVar.c = i - Integer.MIN_VALUE;
            } else {
                cuaoVar = new cuao(this, fcxyVar);
            }
        }
        Object objA = cuaoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cuaoVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            akcd akcdVar = (akcd) this.l.b();
            String[] strArr = botm.a;
            botl botlVar = new botl();
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVar, 10));
            Iterator<E> it = ekgbVar.iterator();
            while (it.hasNext()) {
                ConversationId conversationId = (ConversationId) it.next();
                conversationId.getClass();
                arrayList.add(((BugleConversationId) conversationId).a);
            }
            botlVar.u(ekfv.a(arrayList));
            cuaoVar.c = 1;
            objA = akcdVar.a(botlVar, cuaoVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        ekgb<ajlp> ekgbVar2 = (ekgb) objA;
        ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar2, 10));
        for (ajlp ajlpVar : ekgbVar2) {
            if (this.p.a()) {
                Uri uriB = ajlpVar.b();
                djyrVar = new djym((dkri) new dkrk(uriB != null ? ((cphz) this.o.b()).a(uriB, false) : null, null, 0, 0, 0.0f, null, 62), ajlpVar.e(), ajlpVar.d(), ajlpVar.f() ? this.i.getString(R.string.contact_list_item_rich_tertiary_text) : null, false, (List) null, ajlpVar.f() ? djyi.b : djyi.a, ((cuar) this.m.b()).a(ajlpVar.c()), new djyo(this.n.a()), 112);
            } else {
                Uri uriB2 = ajlpVar.b();
                djyrVar = new djyr(new dkrk(uriB2 != null ? ((cphz) this.o.b()).a(uriB2, false) : null, null, 0, 0, 0.0f, null, 62), ajlpVar.e(), ajlpVar.d(), fcvo.a, ((cuar) this.m.b()).a(ajlpVar.c()), new djyo(this.n.a()));
            }
            ConversationId conversationIdC = ajlpVar.c();
            Objects.toString(conversationIdC);
            arrayList2.add(new ctzh("group_chat_".concat(conversationIdC.toString()), djyrVar));
        }
        return arrayList2;
    }
}
