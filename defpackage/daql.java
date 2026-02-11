package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class daql {
    public static final eksp a = eksp.c("BugleWearable");
    public final fcsu b;
    public final fcyh c;
    public final fcyh d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final baqm j;
    private final fctc k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public daql(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fcyh fcyhVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, baqm baqmVar, fcsu fcsuVar7) {
        fcsuVar.getClass();
        fcyhVar.getClass();
        fcyhVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        baqmVar.getClass();
        fcsuVar7.getClass();
        this.h = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcyhVar;
        this.d = fcyhVar2;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.i = fcsuVar6;
        this.j = baqmVar;
        this.g = fcsuVar7;
        this.k = fctd.a(new fdae() { // from class: daqa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                admu admuVar = new admu();
                admuVar.b = true;
                admuVar.d = true;
                admuVar.e = true;
                if (((aqbh) this.a.g.b()).a()) {
                    admuVar.f = true;
                }
                return admuVar.a();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aewb a() {
        Object objA = this.k.a();
        objA.getClass();
        return (aewb) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        daqc daqcVar;
        if (fcxyVar instanceof daqc) {
            daqcVar = (daqc) fcxyVar;
            int i = daqcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                daqcVar.c = i - Integer.MIN_VALUE;
            } else {
                daqcVar = new daqc(this, fcxyVar);
            }
        }
        Object objC = daqcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = daqcVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            baqm baqmVar = this.j;
            daqcVar.c = 1;
            objC = baqmVar.c(conversationIdType, daqcVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        List<ParticipantsTable.BindData> list = (List) objC;
        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        for (ParticipantsTable.BindData bindData : list) {
            ctae ctaeVar = (ctae) ctaf.a.createBuilder();
            ctaeVar.getClass();
            String strV = bindData.V();
            if (strV != null && !fdgn.H(strV)) {
                String strO = ((alrj) this.h.b()).t(bindData).o();
                ctaeVar.copyOnWrite();
                ((ctaf) ctaeVar.instance).c = strO;
            }
            String strQ = bindData.Q();
            if (strQ != null) {
                ctaeVar.copyOnWrite();
                ctaf ctafVar = (ctaf) ctaeVar.instance;
                ctafVar.b |= 1;
                ctafVar.d = strQ;
            }
            bajn bajnVar = (bajn) bajo.a.createBuilder();
            bajnVar.getClass();
            int iM = bindData.m();
            bajnVar.copyOnWrite();
            ((bajo) bajnVar.instance).c = iM;
            int iK = bindData.k();
            bajnVar.copyOnWrite();
            bajo bajoVar = (bajo) bajnVar.instance;
            bajoVar.b |= 1;
            bajoVar.d = iK;
            int iN = bindData.n();
            bajnVar.copyOnWrite();
            ((bajo) bajnVar.instance).e = iN;
            evsn evsnVarBuild = bajnVar.build();
            evsnVarBuild.getClass();
            ctaeVar.copyOnWrite();
            ctaf ctafVar2 = (ctaf) ctaeVar.instance;
            ctafVar2.e = (bajo) evsnVarBuild;
            ctafVar2.b |= 2;
            evsn evsnVarBuild2 = ctaeVar.build();
            evsnVarBuild2.getClass();
            arrayList.add((ctaf) evsnVarBuild2);
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(aeum aeumVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c), new daqd(null, aeumVar, this), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(acyx acyxVar, fcxy fcxyVar) {
        daqk daqkVar;
        evwn evwnVar;
        cszq cszqVar;
        cszq cszqVar2;
        if (fcxyVar instanceof daqk) {
            daqkVar = (daqk) fcxyVar;
            int i = daqkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                daqkVar.c = i - Integer.MIN_VALUE;
            } else {
                daqkVar = new daqk(this, fcxyVar);
            }
        }
        Object objB = daqkVar.a;
        Object obj = fcyl.a;
        int i2 = daqkVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            cszo cszoVar = (cszo) cszp.a.createBuilder();
            cszoVar.getClass();
            cszq cszqVar3 = new cszq(cszoVar);
            acys acysVar = (acys) acyxVar;
            ConversationIdType conversationIdType = acysVar.d;
            String strA = conversationIdType.a();
            strA.getClass();
            cszo cszoVar2 = cszqVar3.a;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).c = strA;
            evvp evvpVarC = evxc.c(acysVar.o);
            evvpVarC.getClass();
            cszoVar2.copyOnWrite();
            cszp cszpVar = (cszp) cszoVar2.instance;
            cszpVar.g = evvpVarC;
            cszpVar.b |= 1;
            boolean z = acysVar.k;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).j = z;
            int i3 = acysVar.i;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).u = i3;
            int i4 = acysVar.p;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).v = i4;
            int i5 = acysVar.l;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).r = i5;
            int i6 = acysVar.h;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).t = i6;
            boolean zB = bajh.b(i4);
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).p = zB;
            boolean z2 = acysVar.j;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).h = z2;
            boolean z3 = acysVar.s;
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).w = z3;
            boolean zB2 = bvdi.b(acysVar.a);
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).i = zB2;
            boolean z4 = false;
            if (acysVar.r != 4 && bajh.d(z, i4)) {
                z4 = true;
            }
            cszoVar2.copyOnWrite();
            ((cszp) cszoVar2.instance).q = z4;
            String str = acysVar.n;
            if (str != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).f = str;
            }
            String str2 = acysVar.e;
            if (str2 != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).d = str2;
            }
            String str3 = acysVar.g;
            if (str3 != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).m = str3;
            }
            String str4 = acysVar.m;
            if (str4 != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).s = str4;
            }
            String str5 = acysVar.b;
            if (str5 != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).l = str5;
            }
            String str6 = acysVar.c;
            if (str6 != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).k = str6;
            }
            String str7 = acysVar.f;
            if (str7 != null) {
                cszoVar2.copyOnWrite();
                ((cszp) cszoVar2.instance).o = str7;
                alqm alqmVarU = ((alrj) this.h.b()).u(str7, acysVar.q);
                String strL = ((apzt) this.i.b()).a() ? alqmVarU.l() : alqmVarU.o();
                if (strL != null) {
                    cszoVar2.copyOnWrite();
                    ((cszp) cszoVar2.instance).n = strL;
                }
            }
            List listUnmodifiableList = DesugarCollections.unmodifiableList(((cszp) cszoVar2.instance).e);
            listUnmodifiableList.getClass();
            evwnVar = new evwn(listUnmodifiableList);
            daqkVar.d = cszqVar3;
            daqkVar.e = cszqVar3;
            daqkVar.f = evwnVar;
            daqkVar.c = 1;
            objB = b(conversationIdType, daqkVar);
            if (objB == obj) {
                return obj;
            }
            cszqVar = cszqVar3;
            cszqVar2 = cszqVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            evwnVar = daqkVar.f;
            cszqVar2 = daqkVar.e;
            cszqVar = daqkVar.d;
            fctl.b(objB);
        }
        Iterable iterable = (Iterable) objB;
        evwnVar.getClass();
        iterable.getClass();
        cszo cszoVar3 = cszqVar2.a;
        cszoVar3.copyOnWrite();
        cszp cszpVar2 = (cszp) cszoVar3.instance;
        cszp cszpVar3 = cszp.a;
        evtg evtgVar = cszpVar2.e;
        if (!evtgVar.c()) {
            cszpVar2.e = evsn.mutableCopy(evtgVar);
        }
        evpz.addAll(iterable, cszpVar2.e);
        evsn evsnVarBuild = cszqVar.a.build();
        evsnVarBuild.getClass();
        return (cszp) evsnVarBuild;
    }
}
