package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;
import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.DefaultConversation;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vpw extends fcyz implements fdat {
    int a;
    final /* synthetic */ BugleConversation b;
    final /* synthetic */ vpx c;
    Object d;
    Object e;
    Object f;
    Object g;
    Object h;
    Object i;
    int j;
    private /* synthetic */ Object k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vpw(fcxy fcxyVar, BugleConversation bugleConversation, vpx vpxVar) {
        super(2, fcxyVar);
        this.b = bugleConversation;
        this.c = vpxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((vpw) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        enuq enuqVarA;
        aisp aispVar;
        fdkf fdkfVar;
        int i;
        enuq enuqVar;
        enun enunVar;
        enun enunVar2;
        Object obj2;
        enun enunVar3;
        Object obj3;
        int i2;
        enuq enuqVar2;
        enun enunVar4;
        Object obj4;
        Object obj5;
        aisp aispVar2;
        enuq enuqVar3;
        fcyl fcylVar = fcyl.a;
        int i3 = this.a;
        if (i3 == 0) {
            fctl.b(obj);
            BugleConversation bugleConversation = this.b;
            eiju eijuVarB = ((DefaultConversation) bugleConversation).f.b();
            eijuVarB.getClass();
            fdkf fdkfVarE = auvw.e(eijuVarB);
            eiju eijuVarB2 = bugleConversation.a().c().b();
            eijuVarB2.getClass();
            vpx vpxVar = this.c;
            fdkf fdkfVarE2 = auvw.e(eijuVarB2);
            enuqVarA = enup.a((enkn) enko.a.createBuilder());
            emxf emxfVar = (emxf) emxg.a.createBuilder();
            emxfVar.getClass();
            enun enunVar5 = new enun(emxfVar);
            emxf emxfVar2 = enunVar5.a;
            boolean zD = vpxVar.b.d();
            emxfVar2.copyOnWrite();
            emxg emxgVar = (emxg) emxfVar2.instance;
            emxgVar.b |= 32;
            emxgVar.h = zD;
            this.k = fdkfVarE;
            this.d = enuqVarA;
            aispVar = vpxVar.a;
            this.e = aispVar;
            this.f = enunVar5;
            this.g = enunVar5;
            this.h = enuqVarA;
            this.i = enunVar5;
            this.j = 200626;
            this.a = 1;
            obj = fdkfVarE2.c(this);
            if (obj != fcylVar) {
                fdkfVar = fdkfVarE;
                i = 200626;
                enuqVar = enuqVarA;
                enunVar = enunVar5;
                enunVar2 = enunVar;
                obj2 = enunVar5;
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                i2 = this.j;
                enunVar4 = (enun) this.h;
                enuqVar2 = (enuq) this.g;
                obj4 = this.f;
                obj5 = (enun) this.e;
                aispVar2 = (aisp) this.d;
                enuqVar3 = (enuq) this.k;
                fctl.b(obj);
                int iA = ((ajts) obj).A();
                elke elkeVar = iA == 0 ? iA != 1 ? iA != 2 ? elke.UNKNOWN_BUGLE_CONVERSATION_TYPE : elke.CONVERSATION_TYPE_GROUP_RCS : elke.CONVERSATION_TYPE_GROUP_MMS : elke.CONVERSATION_TYPE_ONE_ON_ONE;
                elkeVar.getClass();
                emxf emxfVar3 = enunVar4.a;
                emxfVar3.copyOnWrite();
                emxg emxgVar2 = (emxg) emxfVar3.instance;
                emxg emxgVar3 = emxg.a;
                emxgVar2.e = elkeVar.f;
                emxgVar2.b |= 4;
                String strH = aika.h(String.valueOf(((DefaultConversation) this.b).a.b()).concat(String.valueOf(((ailh) this.c.c.a.b()).a())));
                emxf emxfVar4 = ((enun) obj4).a;
                emxfVar4.copyOnWrite();
                emxg emxgVar4 = (emxg) emxfVar4.instance;
                emxgVar4.b |= 8;
                emxgVar4.f = strH;
                evsn evsnVarBuild = ((enun) obj5).a.build();
                evsnVarBuild.getClass();
                enkn enknVar = enuqVar2.a;
                enknVar.copyOnWrite();
                enko enkoVar = (enko) enknVar.instance;
                enko enkoVar2 = enko.a;
                enkoVar.e = (emxg) evsnVarBuild;
                enkoVar.c |= 32;
                aispVar2.a(i2, enuqVar3.a());
                return null;
            }
            i = this.j;
            enunVar3 = (enun) this.i;
            enuqVarA = (enuq) this.h;
            enunVar2 = (enun) this.g;
            Object obj6 = this.f;
            aispVar = (aisp) this.e;
            enuqVar = (enuq) this.d;
            fdkfVar = (fdkf) this.k;
            fctl.b(obj);
            obj3 = obj6;
            boolean z = ((ajts) obj).c() != ajlj.RBM;
            emxf emxfVar5 = enunVar3.a;
            emxfVar5.copyOnWrite();
            emxg emxgVar5 = (emxg) emxfVar5.instance;
            emxg emxgVar6 = emxg.a;
            emxgVar5.b |= 16;
            emxgVar5.g = z;
            vpx vpxVar2 = this.c;
            this.k = enuqVar;
            this.d = aispVar;
            this.e = obj3;
            this.f = enunVar2;
            this.g = enuqVarA;
            this.h = enunVar2;
            this.i = vpxVar2;
            this.j = i;
            this.a = 3;
            obj = fdkfVar.c(this);
            if (obj != fcylVar) {
                i2 = i;
                enuqVar2 = enuqVarA;
                enunVar4 = enunVar2;
                obj4 = enunVar4;
                obj5 = obj3;
                aispVar2 = aispVar;
                enuqVar3 = enuqVar;
                int iA2 = ((ajts) obj).A();
                if (iA2 == 0) {
                }
                elkeVar.getClass();
                emxf emxfVar32 = enunVar4.a;
                emxfVar32.copyOnWrite();
                emxg emxgVar22 = (emxg) emxfVar32.instance;
                emxg emxgVar32 = emxg.a;
                emxgVar22.e = elkeVar.f;
                emxgVar22.b |= 4;
                String strH2 = aika.h(String.valueOf(((DefaultConversation) this.b).a.b()).concat(String.valueOf(((ailh) this.c.c.a.b()).a())));
                emxf emxfVar42 = ((enun) obj4).a;
                emxfVar42.copyOnWrite();
                emxg emxgVar42 = (emxg) emxfVar42.instance;
                emxgVar42.b |= 8;
                emxgVar42.f = strH2;
                evsn evsnVarBuild2 = ((enun) obj5).a.build();
                evsnVarBuild2.getClass();
                enkn enknVar2 = enuqVar2.a;
                enknVar2.copyOnWrite();
                enko enkoVar3 = (enko) enknVar2.instance;
                enko enkoVar22 = enko.a;
                enkoVar3.e = (emxg) evsnVarBuild2;
                enkoVar3.c |= 32;
                aispVar2.a(i2, enuqVar3.a());
                return null;
            }
            return fcylVar;
        }
        i = this.j;
        enunVar = (enun) this.i;
        enuqVarA = (enuq) this.h;
        enunVar2 = (enun) this.g;
        Object obj7 = this.f;
        aispVar = (aisp) this.e;
        enuqVar = (enuq) this.d;
        fdkfVar = (fdkf) this.k;
        fctl.b(obj);
        obj2 = obj7;
        boolean z2 = ((ajlh) obj).e().g;
        emxf emxfVar6 = enunVar.a;
        emxfVar6.copyOnWrite();
        emxg emxgVar7 = (emxg) emxfVar6.instance;
        emxg emxgVar8 = emxg.a;
        emxgVar7.b |= 1;
        emxgVar7.c = z2;
        this.k = fdkfVar;
        this.d = enuqVar;
        this.e = aispVar;
        this.f = obj2;
        this.g = enunVar2;
        this.h = enuqVarA;
        this.i = enunVar2;
        this.j = i;
        this.a = 2;
        obj = fdkfVar.c(this);
        if (obj != fcylVar) {
            enunVar3 = enunVar2;
            obj3 = obj2;
            if (((ajts) obj).c() != ajlj.RBM) {
            }
            emxf emxfVar52 = enunVar3.a;
            emxfVar52.copyOnWrite();
            emxg emxgVar52 = (emxg) emxfVar52.instance;
            emxg emxgVar62 = emxg.a;
            emxgVar52.b |= 16;
            emxgVar52.g = z;
            vpx vpxVar22 = this.c;
            this.k = enuqVar;
            this.d = aispVar;
            this.e = obj3;
            this.f = enunVar2;
            this.g = enuqVarA;
            this.h = enunVar2;
            this.i = vpxVar22;
            this.j = i;
            this.a = 3;
            obj = fdkfVar.c(this);
            if (obj != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        vpw vpwVar = new vpw(fcxyVar, this.b, this.c);
        vpwVar.k = obj;
        return vpwVar;
    }
}
