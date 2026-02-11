package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afvn implements afvf {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/multishare/suggestion/GroupSuggestionsAdapterImpl");
    public final fcyh b;
    public final anty c;
    public final ajln d;
    public final afuc e;
    public final afmz f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final envd j;
    private final fdjx k;
    private final fcsu l;
    private final asgv m;
    private final fcsu n;
    private final fdvc o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afvn(fdjx fdjxVar, fcyh fcyhVar, anty antyVar, ajln ajlnVar, afuc afucVar, afmz afmzVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, envd envdVar, asgv asgvVar, fcsu fcsuVar6) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        antyVar.getClass();
        ajlnVar.getClass();
        afucVar.getClass();
        afmzVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        envdVar.getClass();
        this.k = fdjxVar;
        this.b = fcyhVar;
        this.c = antyVar;
        this.d = ajlnVar;
        this.e = afucVar;
        this.f = afmzVar;
        this.l = fcsuVar;
        this.g = fcsuVar2;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.j = envdVar;
        this.m = asgvVar;
        this.n = fcsuVar6;
        this.o = fdtg.b(new afvl(afucVar.b(), this), fdjxVar, fdur.a(0L, 3), fcvo.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afvf
    public final fdvc a() {
        return this.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ekgb ekgbVar, fcxy fcxyVar) {
        afvm afvmVar;
        if (fcxyVar instanceof afvm) {
            afvmVar = (afvm) fcxyVar;
            int i = afvmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                afvmVar.c = i - Integer.MIN_VALUE;
            } else {
                afvmVar = new afvm(this, fcxyVar);
            }
        }
        Object objA = afvmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afvmVar.c;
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
            afvmVar.c = 1;
            objA = akcdVar.a(botlVar, afvmVar);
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
        for (final ajlp ajlpVar : ekgbVar2) {
            ConversationId conversationIdC = ajlpVar.c();
            Objects.toString(conversationIdC);
            String string = conversationIdC.toString();
            Uri uriB = ajlpVar.b();
            dkpf dkpfVarA = uriB != null ? ((cphz) this.n.b()).a(uriB, false) : null;
            final String strConcat = "group_chat_".concat(string);
            final djys djysVar = new djys(new dkrk(dkpfVarA, null, 0, 0, 0.0f, null, 62), ajlpVar.e(), ajlpVar.d(), this.f.a().e(ajlpVar.c()), new fdae() { // from class: afvg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    afvn afvnVar = this.a;
                    afxx afxxVar = (afxx) afvnVar.h.b();
                    afxx.d(afxxVar, 16, 0, 0, 6);
                    fcsu fcsuVar = afxxVar.a;
                    dzuc dzucVar = (dzuc) fcsuVar.b();
                    dzfh dzfhVar = afxy.h;
                    dzua dzuaVar = dzua.SUCCESS;
                    dzucVar.g(dzfhVar, null, null, dzuaVar);
                    ((dzuc) fcsuVar.b()).g(afxy.j, null, null, dzuaVar);
                    ajlp ajlpVar2 = ajlpVar;
                    ajlpVar2.getClass();
                    afvnVar.f.c(afmx.a(ajlpVar2));
                    afvnVar.e.c();
                    return fctx.a;
                }
            }, new djyo(this.m.a()));
            arrayList2.add(new afvo(strConcat, new fdae() { // from class: afvh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return new afvc(strConcat, djysVar);
                }
            }));
        }
        return arrayList2;
    }
}
