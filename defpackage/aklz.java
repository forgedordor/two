package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aklz implements cdfg {
    private final fcsu a;
    private final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aklz(fcsu fcsuVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.b = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        aklx aklxVar;
        if (fcxyVar instanceof aklx) {
            aklxVar = (aklx) fcxyVar;
            int i = aklxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aklxVar.c = i - Integer.MIN_VALUE;
            } else {
                aklxVar = new aklx(this, fcxyVar);
            }
        }
        Object objC = aklxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aklxVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((ajvr) this.a.b()).H(1).b();
            aklxVar.c = 1;
            objC = fdxs.c(eijuVarB, aklxVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        Iterable<ajlp> iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        for (ajlp ajlpVar : iterable) {
            ajlpVar.getClass();
            arrayList.add(ajlpVar.c() instanceof BugleConversationId ? ((ajvr) this.a.b()).L((BugleConversationId) ajlpVar.c(), false) : ((ajvr) this.a.b()).a(ajlpVar.c(), ajlm.MINIMAL));
        }
        return fcva.P(arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju b() {
        return cdfd.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final /* synthetic */ eiju c() {
        return cdfd.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju d() {
        return auvw.c(this.b, fcyi.a, fdjz.a, new akly(this, null));
    }
}
