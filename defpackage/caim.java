package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caim {
    public static final cqce a = cqce.g("BugleCms", "CmsConversationRestoreBcmProxy");
    public final avpc b;
    public final dqsn c;
    public final byox d;
    public final cajh e;
    public final byyp f;
    public final fdjx g;
    public final avmr h;
    public final cicm i;
    public final cogw j;
    private final alrj k;
    private final fcsu l;
    private final bzwj m;
    private final ains n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caim(avpc avpcVar, alrj alrjVar, fcsu fcsuVar, dqsn dqsnVar, bzwj bzwjVar, byox byoxVar, cajh cajhVar, byyp byypVar, fdjx fdjxVar, avmr avmrVar, cicm cicmVar, ains ainsVar, cogw cogwVar) {
        avpcVar.getClass();
        alrjVar.getClass();
        fcsuVar.getClass();
        dqsnVar.getClass();
        fdjxVar.getClass();
        avmrVar.getClass();
        cicmVar.getClass();
        ainsVar.getClass();
        cogwVar.getClass();
        this.b = avpcVar;
        this.k = alrjVar;
        this.l = fcsuVar;
        this.c = dqsnVar;
        this.m = bzwjVar;
        this.d = byoxVar;
        this.e = cajhVar;
        this.f = byypVar;
        this.g = fdjxVar;
        this.h = avmrVar;
        this.i = cicmVar;
        this.n = ainsVar;
        this.j = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void k(cicq cicqVar, bojh bojhVar) {
        cicqVar.q(true);
        cicqVar.p(false);
        if (bojhVar.ae() != null) {
            cicqVar.u(bojhVar.ae());
        }
        if (bojhVar.ad() != null) {
            cicqVar.s(bojhVar.ad());
        }
        cicqVar.v(bojhVar.n());
        cicqVar.w(emaf.UNKNOWN_TRIGGER_SOURCE);
        if (bojhVar.H() == bvdp.NAME_IS_MANUAL) {
            cicqVar.n(bojhVar.Y());
        }
        if (bojhVar.af() != null) {
            cicqVar.y(bojhVar.af());
        }
        if (bojhVar.L() != null) {
            cicqVar.t(bojhVar.L());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationIdType a(Optional optional, final bojh bojhVar, final epjf epjfVar, final long j, final cppd cppdVar, final String str, final boolean z) {
        final fdap fdapVar = new fdap() { // from class: caie
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                final bojh bojhVar2 = (bojh) obj;
                final caim caimVar = this.a;
                final bojh bojhVar3 = bojhVar;
                final epjf epjfVar2 = epjfVar;
                final long j2 = j;
                caimVar.c.d("CmsConversationRestoreBcmProxy#restoreMergeNonRcsGroupConversation", new Runnable() { // from class: cahz
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ConversationIdType conversationIdTypeC = bojhVar2.C();
                        conversationIdTypeC.getClass();
                        caim caimVar2 = caimVar;
                        caimVar2.j(bojhVar3, epjfVar2, conversationIdTypeC);
                        caimVar2.h(j2);
                    }
                });
                return bojhVar2.C();
            }
        };
        Object objOrElseGet = optional.map(new Function() { // from class: caif
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElseGet(new Supplier() { // from class: caig
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                final caim caimVar = this.a;
                caimVar.i();
                final bojh bojhVar2 = bojhVar;
                final cppd cppdVar2 = cppdVar;
                final String str2 = str;
                final boolean z2 = z;
                ejxr ejxrVar = new ejxr() { // from class: caic
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        caim caimVar2 = caimVar;
                        caimVar2.c.i();
                        bojh bojhVar3 = bojhVar2;
                        cppd cppdVar3 = cppdVar2;
                        String str3 = str2;
                        ConversationIdType conversationIdTypeA = byox.a(bojhVar3, str3);
                        byox.d(cppdVar3, conversationIdTypeA);
                        if (z2 && cpyl.a()) {
                            cajh cajhVar = caimVar2.e;
                            epjf epjfVarE = cppdVar3.e();
                            epjfVarE.getClass();
                            String string = conversationIdTypeA.toString();
                            string.getClass();
                            cajhVar.b(epjfVarE, string, str3, 3);
                        }
                        caimVar2.d.c(conversationIdTypeA, bojhVar3);
                        return conversationIdTypeA;
                    }
                };
                dqsn dqsnVar = caimVar.c;
                ConversationIdType conversationIdType = (ConversationIdType) dqsnVar.c("CmsConversationRestoreBcmProxy#restoreNewNonRcsGroupConversation", ejxrVar);
                byox.b(conversationIdType);
                if (bojhVar2.N().c()) {
                    dqsnVar.i();
                    ecem.b();
                    cqce cqceVar = caim.a;
                    cqbd cqbdVarD = cqceVar.d();
                    cqbdVarD.I("Associating restored conversation with telephony");
                    cqbdVarD.c(conversationIdType);
                    cqbdVarD.r();
                    cnqj cnqjVarB = caimVar.h.b(bojhVar2);
                    cqbd cqbdVarC = cqceVar.c();
                    cqbdVarC.I("Associated restored conversation with Telephony Thread ID");
                    cqbdVarC.n(cnqjVarB);
                    cqbdVarC.c(conversationIdType);
                    cqbdVarC.r();
                }
                return conversationIdType;
            }
        });
        ConversationIdType conversationIdType = (ConversationIdType) objOrElseGet;
        cqbd cqbdVarC = a.c();
        cqbdVarC.I("Restored CMS Conversation to Bugle");
        cqbdVarC.A("cmsId", str);
        cqbdVarC.c(conversationIdType);
        cqbdVarC.r();
        objOrElseGet.getClass();
        return conversationIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ConversationIdType b(final cicq cicqVar, cppd cppdVar, final bojh bojhVar, boolean z) {
        final long jA = this.j.a();
        cicqVar.j(false);
        final cpeb cpebVarC = this.i.c(cicqVar.D());
        final epjf epjfVarE = (z && cpyl.a()) ? cppdVar.e() : epjf.a;
        Object objC = this.c.c("CmsConversationRestoreBcmProxy#restoreRcsGroupConversation", new ejxr() { // from class: caia
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                cpeb cpebVarC2;
                cpeb cpebVar = cpebVarC;
                caim caimVar = this;
                if (cpebVar == null) {
                    cicq cicqVar2 = cicqVar;
                    caimVar.i();
                    caim.a.p("Creating a new RCS Group Conversation in BugleDB.");
                    cicm cicmVar = caimVar.i;
                    cicqVar2.j(true);
                    cpebVarC2 = cicmVar.c(cicqVar2.D());
                    cpebVarC2.getClass();
                } else {
                    cqbd cqbdVarA = caim.a.a();
                    cqbdVarA.I("Matched existing RCS Group Conversation");
                    cqbdVarA.c(cpebVar.a());
                    cqbdVarA.r();
                    cpebVarC2 = cpebVar;
                }
                bojh bojhVar2 = bojhVar;
                if (bojhVar2.N().c()) {
                    avmr avmrVar = caimVar.h;
                    bojl bojlVarF = bojhVar2.F();
                    bojlVarF.B(cpebVarC2.a());
                    avmrVar.b(bojlVarF.a());
                }
                epjf epjfVar = epjfVarE;
                epjfVar.getClass();
                caimVar.j(bojhVar2, epjfVar, cpebVarC2.a());
                if (cpebVar != null) {
                    caimVar.h(jA);
                }
                return cpebVarC2.a();
            }
        });
        objC.getClass();
        return (ConversationIdType) objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final ekgb c(cppd cppdVar) {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekqh it = cppdVar.c().iterator();
        it.getClass();
        while (it.hasNext()) {
            long jK = ((bohm) it.next()).k();
            ParticipantsTable.BindData bindDataB = ((bbca) this.l.b()).b(String.valueOf(jK));
            if (bindDataB == null) {
                throw new cajp(a.A(jK, "Restore for participant ", " failed"));
            }
            alqm alqmVarQ = this.k.q(bindDataB);
            if (alqmVarQ.x(true)) {
                throw new cajo("Normalized destination for participant " + bindDataB.R() + " is not restored properly");
            }
            ekfwVar.h(alqmVarQ);
        }
        ekgb ekgbVarG = ekfwVar.g();
        ekgbVarG.getClass();
        return ekgbVarG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cicq cicqVar, bojh bojhVar, cppd cppdVar, fcxy fcxyVar) throws Throwable {
        caih caihVar;
        cicq cicqVar2;
        if (fcxyVar instanceof caih) {
            caihVar = (caih) fcxyVar;
            int i = caihVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                caihVar.c = i - Integer.MIN_VALUE;
            } else {
                caihVar = new caih(this, fcxyVar);
            }
        }
        Object objE = caihVar.a;
        Object obj = fcyl.a;
        int i2 = caihVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            k(cicqVar, bojhVar);
            ekgb ekgbVarC = cppdVar.c();
            ekgbVarC.getClass();
            ArrayList arrayList = new ArrayList(fcva.p(ekgbVarC, 10));
            Iterator<E> it = ekgbVarC.iterator();
            while (it.hasNext()) {
                arrayList.add(new Long(((bohm) it.next()).k()));
            }
            List arrayList2 = new ArrayList(fcva.p(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it2.next()).longValue()));
            }
            ciai ciaiVar = (ciai) cicqVar;
            caihVar.d = ciaiVar;
            caihVar.e = ciaiVar;
            caihVar.c = 1;
            objE = e(arrayList2, caihVar);
            if (objE == obj) {
                return obj;
            }
            cicqVar2 = cicqVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cicqVar = caihVar.e;
            cicqVar2 = caihVar.d;
            fctl.b(objE);
        }
        cicqVar.r((List) objE);
        return cicqVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(final List list, fcxy fcxyVar) throws Throwable {
        caii caiiVar;
        if (fcxyVar instanceof caii) {
            caiiVar = (caii) fcxyVar;
            int i = caiiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                caiiVar.c = i - Integer.MIN_VALUE;
            } else {
                caiiVar = new caii(this, fcxyVar);
            }
        }
        Object objC = caiiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = caiiVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            bsbo bsboVarE = ParticipantsTable.e();
            bsboVarE.A("CmsConversationRestoreBcmProxy#loadParticipants");
            bsboVarE.h(new Function() { // from class: caid
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bsbx bsbxVar = (bsbx) obj;
                    bsbxVar.m(list);
                    return bsbxVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            eiju eijuVarX = bsboVarE.b().x();
            eijuVarX.getClass();
            caiiVar.c = 1;
            objC = fdxs.c(eijuVarX, caiiVar);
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
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(bojh bojhVar, cppd cppdVar, String str, boolean z, fcxy fcxyVar) throws Throwable {
        caik caikVar;
        long jA;
        cppd cppdVar2;
        Object obj;
        if (fcxyVar instanceof caik) {
            caikVar = (caik) fcxyVar;
            int i = caikVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                caikVar.f = i - Integer.MIN_VALUE;
            } else {
                caikVar = new caik(this, fcxyVar);
            }
        }
        Object obj2 = caikVar.d;
        Object obj3 = fcyl.a;
        int i2 = caikVar.f;
        if (i2 == 0) {
            fctl.b(obj2);
            jA = this.j.a();
            eiju eijuVarK = this.b.k(c(cppdVar));
            caikVar.a = bojhVar;
            caikVar.h = (cppr) cppdVar;
            caikVar.g = str;
            caikVar.b = z;
            caikVar.c = jA;
            caikVar.f = 1;
            Object objC = fdxs.c(eijuVarK, caikVar);
            if (objC == obj3) {
                return obj3;
            }
            cppdVar2 = cppdVar;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = caikVar.c;
            z = caikVar.b;
            str = caikVar.g;
            cppr cpprVar = caikVar.h;
            Object obj4 = caikVar.a;
            fctl.b(obj2);
            jA = j;
            bojhVar = obj4;
            cppdVar2 = cpprVar;
            obj = obj2;
        }
        String str2 = str;
        boolean z2 = z;
        Optional optional = (Optional) obj;
        epjf epjfVarE = (z2 && cpyl.a()) ? cppdVar2.e() : epjf.a;
        optional.getClass();
        epjfVarE.getClass();
        return a(optional, bojhVar, epjfVarE, jA, cppdVar2, str2, z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(bojh bojhVar, cppd cppdVar, boolean z, fcxy fcxyVar) throws Throwable {
        cail cailVar;
        Object obj;
        if (fcxyVar instanceof cail) {
            cailVar = (cail) fcxyVar;
            int i = cailVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cailVar.e = i - Integer.MIN_VALUE;
            } else {
                cailVar = new cail(this, fcxyVar);
            }
        }
        Object objD = cailVar.c;
        Object obj2 = fcyl.a;
        int i2 = cailVar.e;
        if (i2 == 0) {
            fctl.b(objD);
            bojl bojlVarF = bojhVar.F();
            bojlVarF.ak(this.f.a(bojhVar, bojhVar.S()));
            bojh bojhVarA = bojlVarF.a();
            cicq cicqVarW = cicr.w();
            bojhVarA.getClass();
            cailVar.f = (cppr) cppdVar;
            cailVar.a = bojhVarA;
            cailVar.b = z;
            cailVar.e = 1;
            objD = d(cicqVarW, bojhVarA, cppdVar, cailVar);
            obj = bojhVarA;
            if (objD == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = cailVar.b;
            Object obj3 = cailVar.a;
            cppdVar = cailVar.f;
            fctl.b(objD);
            obj = obj3;
        }
        cicq cicqVarC = ((cicq) objD).C();
        obj.getClass();
        return b(cicqVarC, cppdVar, (bojh) obj, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(long j) {
        this.n.g("Bugle.Cms.Restore.Conversation.DuplicateSearchDuration", this.j.a() - j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        this.n.e("Bugle.Cms.Restore.Conversation.Outcome", 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(bojh bojhVar, epjf epjfVar, ConversationIdType conversationIdType) {
        this.m.a(bojhVar, epjfVar, conversationIdType);
        this.d.c(conversationIdType, bojhVar);
    }
}
