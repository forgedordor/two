package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.statsdata.MessageUsageStatisticsDataImpl;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class anku extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    int g;
    final /* synthetic */ aoer h;
    final /* synthetic */ ajts i;
    final /* synthetic */ ankw j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anku(aoer aoerVar, ajts ajtsVar, ankw ankwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = aoerVar;
        this.i = ajtsVar;
        this.j = ankwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((anku) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cc  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        Object obj3;
        Object objB;
        Object obj4;
        int i;
        Object obj5;
        Object obj6;
        fcyl fcylVar = fcyl.a;
        int i2 = this.g;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarB = this.h.f().b();
            eijuVarB.getClass();
            this.g = 1;
            objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            int i3 = this.f;
            obj5 = this.e;
            Object obj7 = this.d;
            obj3 = this.c;
            obj2 = this.b;
            Object obj8 = this.a;
            fctl.b(obj);
            i = i3;
            obj4 = obj7;
            objB = obj;
            obj6 = obj8;
            ajts ajtsVar = this.i;
            elnu elnuVar = (elnu) objB;
            elwm elwmVar = (elwm) elwq.a.createBuilder();
            elwmVar.getClass();
            elke elkeVarA = ajhe.a(Integer.valueOf(ajtsVar.A()));
            elkeVarA.getClass();
            elwmVar.copyOnWrite();
            elwq elwqVar = (elwq) elwmVar.instance;
            elwqVar.d = elkeVarA.f;
            elwqVar.b |= 8;
            int i4 = ajtsVar.I() != elwp.SEND_MODE_XMS ? 3 : 2;
            elwmVar.copyOnWrite();
            elwq elwqVar2 = (elwq) elwmVar.instance;
            elwqVar2.e = i4 - 1;
            elwqVar2.b |= 16;
            int i5 = ajtsVar.I() == elwp.SEND_MODE_XMS_LATCH ? 3 : 2;
            elwmVar.copyOnWrite();
            elwq elwqVar3 = (elwq) elwmVar.instance;
            elwqVar3.f = i5 - 1;
            elwqVar3.b |= 32;
            evsn evsnVarBuild = elwmVar.build();
            evsnVarBuild.getClass();
            return new MessageUsageStatisticsDataImpl((elny) obj2, null, i, (elnw) obj3, (elnm) obj4, (eloe) obj5, elnuVar, (elwq) evsnVarBuild, ((aoio) obj6).ordinal(), this.j.a.f().toEpochMilli());
        }
        fctl.b(obj);
        objC = obj;
        ajts ajtsVar2 = this.i;
        aoio aoioVar = (aoio) objC;
        obj2 = elny.MESSAGE_SEND_RETRY;
        int iA = ajtsVar2.A();
        obj3 = elnw.RESEND_ATTEMPT;
        Object obj9 = elnm.UNKNOWN_INSTANT_MESSAGING_ALWAYS_ON;
        eloe eloeVar = ajtsVar2.R() ? eloe.WAS_RCS_CONVERSATION : eloe.HAS_ALWAYS_BEEN_XMS_CONVERSATION;
        ankw ankwVar = this.j;
        aoer aoerVar = this.h;
        boolean zA = aoioVar.a();
        this.a = aoioVar;
        this.b = obj2;
        this.c = obj3;
        this.d = obj9;
        this.e = eloeVar;
        this.f = iA;
        this.g = 2;
        objB = ankwVar.b(ajtsVar2, aoerVar, zA, this);
        if (objB != fcylVar) {
            obj4 = obj9;
            i = iA;
            obj5 = eloeVar;
            obj6 = aoioVar;
            ajts ajtsVar3 = this.i;
            elnu elnuVar2 = (elnu) objB;
            elwm elwmVar2 = (elwm) elwq.a.createBuilder();
            elwmVar2.getClass();
            elke elkeVarA2 = ajhe.a(Integer.valueOf(ajtsVar3.A()));
            elkeVarA2.getClass();
            elwmVar2.copyOnWrite();
            elwq elwqVar4 = (elwq) elwmVar2.instance;
            elwqVar4.d = elkeVarA2.f;
            elwqVar4.b |= 8;
            if (ajtsVar3.I() != elwp.SEND_MODE_XMS) {
            }
            elwmVar2.copyOnWrite();
            elwq elwqVar22 = (elwq) elwmVar2.instance;
            elwqVar22.e = i4 - 1;
            elwqVar22.b |= 16;
            if (ajtsVar3.I() == elwp.SEND_MODE_XMS_LATCH) {
            }
            elwmVar2.copyOnWrite();
            elwq elwqVar32 = (elwq) elwmVar2.instance;
            elwqVar32.f = i5 - 1;
            elwqVar32.b |= 32;
            evsn evsnVarBuild2 = elwmVar2.build();
            evsnVarBuild2.getClass();
            return new MessageUsageStatisticsDataImpl((elny) obj2, null, i, (elnw) obj3, (elnm) obj4, (eloe) obj5, elnuVar2, (elwq) evsnVarBuild2, ((aoio) obj6).ordinal(), this.j.a.f().toEpochMilli());
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new anku(this.h, this.i, this.j, fcxyVar);
    }
}
