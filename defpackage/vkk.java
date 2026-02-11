package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vkk implements vdy {
    public final Context a;
    public final ajln b;
    public final ahax c;
    public final cssw d;
    public final cqdn e;
    public final fcsu f;
    public final dalj g;
    public final eigp h;
    public final afzc i;
    public final arpr j;
    public final fcsu k;
    public final fdpl l;
    private final fdjx m;
    private final Set n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vkk(Context context, fdjx fdjxVar, ajln ajlnVar, ahax ahaxVar, cssw csswVar, cqdn cqdnVar, fcsu fcsuVar, dalj daljVar, eigp eigpVar, afzc afzcVar, arpr arprVar, fcsu fcsuVar2, fdpl fdplVar) {
        context.getClass();
        fdjxVar.getClass();
        ajlnVar.getClass();
        ahaxVar.getClass();
        csswVar.getClass();
        cqdnVar.getClass();
        fcsuVar.getClass();
        daljVar.getClass();
        eigpVar.getClass();
        afzcVar.getClass();
        arprVar.getClass();
        fdplVar.getClass();
        this.a = context;
        this.m = fdjxVar;
        this.b = ajlnVar;
        this.c = ahaxVar;
        this.d = csswVar;
        this.e = cqdnVar;
        this.f = fcsuVar;
        this.g = daljVar;
        this.h = eigpVar;
        this.i = afzcVar;
        this.j = arprVar;
        this.k = fcsuVar2;
        this.l = new vkj(fdplVar, this);
        this.n = fcwm.b(zqx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final Set a() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final fdpl b() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(ajlk ajlkVar, fcxy fcxyVar) {
        if (ajlkVar.c() == ajlj.GROUP && (ajlkVar instanceof ajts)) {
            ajts ajtsVar = (ajts) ajlkVar;
            if (bvdi.d(ajtsVar.A()) && ajtsVar.B() != 2) {
                return d(ajlkVar, fcxyVar);
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ajlk ajlkVar, fcxy fcxyVar) throws Throwable {
        vkf vkfVar;
        anpj anpjVarF;
        eiju eijuVarB;
        if (fcxyVar instanceof vkf) {
            vkfVar = (vkf) fcxyVar;
            int i = vkfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                vkfVar.c = i - Integer.MIN_VALUE;
            } else {
                vkfVar = new vkf(this, fcxyVar);
            }
        }
        Object objC = vkfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vkfVar.c;
        boolean zA = false;
        if (i2 == 0) {
            fctl.b(objC);
            aoer aoerVarH = ajlkVar.h();
            if (aoerVarH != null && (anpjVarF = aoerVarH.f()) != null && (eijuVarB = anpjVarF.b()) != null) {
                vkfVar.c = 1;
                objC = fdxs.c(eijuVarB, vkfVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return Boolean.valueOf(zA);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objC);
        aoio aoioVar = (aoio) objC;
        if (aoioVar != null) {
            zA = aoioVar.a();
        }
        return Boolean.valueOf(zA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(ConversationId conversationId) {
        auvw.k(this.m, null, null, new vkg(this, conversationId, null), 3);
    }
}
