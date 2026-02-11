package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amsc implements amst {
    public static final eksp a = eksp.c("BugleTyping");
    public final cmpy b;
    public final fdjx c;
    public final anpj d;
    public final anpj e;
    public fdlr g;
    private final asrh j;
    private final fcyh k;
    private final cogw l;
    private final cjpc m;
    private final fcsu n;
    private final fcsu o;
    private final BugleConversationId p;
    private cquc r;
    private final Object q = new Object();
    public Instant f = Instant.EPOCH;
    private final fctc s = fctd.a(new fdae() { // from class: amrp
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            eksp ekspVar = amsc.a;
            long j = fdhi.a;
            Duration durationOfSeconds = Duration.ofSeconds(fdhi.h(fdhk.g(fazq.a.get().a(), fdhl.c)), fdhi.d(r0));
            durationOfSeconds.getClass();
            return durationOfSeconds;
        }
    });
    private final fctc t = fctd.a(new fdae() { // from class: amrq
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            eksp ekspVar = amsc.a;
            long j = fdhi.a;
            return new fdhi(fdhk.g(fazq.a(), fdhl.c));
        }
    });
    public final AtomicReference h = new AtomicReference(null);
    public final AtomicBoolean i = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amsc(cmpy cmpyVar, asrh asrhVar, fdjx fdjxVar, fcyh fcyhVar, cogw cogwVar, cjpc cjpcVar, fcsu fcsuVar, fcsu fcsuVar2, BugleConversationId bugleConversationId, anpj anpjVar, anpj anpjVar2) {
        this.b = cmpyVar;
        this.j = asrhVar;
        this.c = fdjxVar;
        this.k = fcyhVar;
        this.l = cogwVar;
        this.m = cjpcVar;
        this.n = fcsuVar;
        this.o = fcsuVar2;
        this.p = bugleConversationId;
        this.d = anpjVar;
        this.e = anpjVar2;
        if (((aqgz) fcsuVar2.b()).a()) {
            return;
        }
        k();
        a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Duration k() {
        return (Duration) this.s.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return ((fdhi) this.t.a()).c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amst
    public final eiju b() {
        this.i.set(true);
        cquc cqucVar = this.r;
        if (cqucVar != null) {
            cqucVar.a();
        }
        if (this.g != null) {
            i();
            return d();
        }
        eiju eijuVarE = eijx.e(null);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amst
    public final eiju c() {
        auvw.k(this.c, null, null, new amrt(this, null), 3);
        fdlr fdlrVar = this.g;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        this.g = null;
        Instant instantF = this.l.f();
        if (Duration.between(this.f, instantF).compareTo(k()) < 0) {
            j();
            eiju eijuVarE = eijx.e(null);
            eijuVarE.getClass();
            return eijuVarE;
        }
        synchronized (this.q) {
            if (this.r == null) {
                cquc cqucVarA = this.e.a(new anpi() { // from class: amro
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.anpi
                    public final eiju a() {
                        amsc amscVar = this.a;
                        return auvw.c(amscVar.c, fcyi.a, fdjz.a, new amsb(amscVar, null));
                    }
                });
                cqucVarA.getClass();
                this.r = cqucVarA;
            }
        }
        return cqnx.a(auvw.c(this.c, fcyi.a, fdjz.a, new amru(this, instantF, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju d() {
        return cqnx.a(auvw.c(this.c, fcyi.a, fdjz.a, new amrx(this, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(cmpx cmpxVar, Instant instant, ajts ajtsVar, amlm amlmVar, aoer aoerVar, fcxy fcxyVar) {
        amrs amrsVar;
        aoer aoerVar2;
        Object obj;
        ajts ajtsVar2;
        if (fcxyVar instanceof amrs) {
            amrsVar = (amrs) fcxyVar;
            int i = amrsVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                amrsVar.f = i - Integer.MIN_VALUE;
            } else {
                amrsVar = new amrs(this, fcxyVar);
            }
        }
        amrs amrsVar2 = amrsVar;
        Object objA = amrsVar2.d;
        Object obj2 = fcyl.a;
        int i2 = amrsVar2.f;
        if (i2 == 0) {
            fctl.b(objA);
            if (!amlmVar.e().g || amlmVar.d() != ajli.NONE) {
                return false;
            }
            if (aoerVar == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            fcyh fcyhVarA = eicg.a(this.k);
            amrr amrrVar = new amrr(null, this, aoerVar);
            amrsVar2.g = cmpxVar;
            amrsVar2.h = instant;
            amrsVar2.a = ajtsVar;
            amrsVar2.b = amlmVar;
            amrsVar2.c = aoerVar;
            amrsVar2.f = 1;
            objA = fdin.a(fcyhVarA, amrrVar, amrsVar2);
            ajtsVar2 = ajtsVar;
            obj = amlmVar;
            aoerVar2 = aoerVar;
            if (objA != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return objA;
        }
        Object obj3 = amrsVar2.c;
        Object obj4 = amrsVar2.b;
        Object obj5 = amrsVar2.a;
        instant = amrsVar2.h;
        cmpxVar = amrsVar2.g;
        fctl.b(objA);
        ajtsVar2 = obj5;
        obj = obj4;
        aoerVar2 = obj3;
        Instant instant2 = instant;
        if (!((Boolean) objA).booleanValue()) {
            ((eksl) a.e()).q("Not sending a typing indicator because we should not share our typing status");
            return false;
        }
        List listS = ((amlm) obj).s();
        int iB = aoerVar2.b();
        amrsVar2.g = null;
        amrsVar2.h = null;
        amrsVar2.a = null;
        amrsVar2.b = null;
        amrsVar2.c = null;
        amrsVar2.f = 2;
        Object objF = f(cmpxVar, ajtsVar2, listS, iB, instant2, amrsVar2);
        return objF == obj2 ? obj2 : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cmpx cmpxVar, ajts ajtsVar, List list, int i, Instant instant, fcxy fcxyVar) throws Throwable {
        amry amryVar;
        if (fcxyVar instanceof amry) {
            amryVar = (amry) fcxyVar;
            int i2 = amryVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                amryVar.c = i2 - Integer.MIN_VALUE;
            } else {
                amryVar = new amry(this, fcxyVar);
            }
        }
        Object objC = amryVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = amryVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            asrg asrgVarD = null;
            if (ajtsVar.c() == ajlj.ONE_ON_ONE) {
                alqm alqmVarG = ((ResolvedRecipient) list.get(0)).g();
                alqmVarG.getClass();
                try {
                    asrgVarD = alqmVarG.e().isPresent() ? new asrg((aubq) alqmVarG.e().get()) : this.j.b(alqmVarG.p(true));
                } catch (asrb e) {
                    ((eksl) a.j()).t("1-1 conversation has otherParticipantNormalizedDestination() that cannot be parsed.\n %s", e.getMessage());
                }
            } else {
                String strN = ajtsVar.N();
                if (strN == null || strN.length() == 0) {
                    ((eksl) a.j()).t("Not sending typing indicator because RCS conversation id is missing {conversationId:%s}", this.p);
                } else {
                    String strM = ajtsVar.M();
                    if (strM == null || strM.length() == 0) {
                        ((eksl) a.j()).D("Not sending typing indicator because RCS conference URI is missing {conversationId:%s} {rcsConversationId:%s}", this.p, strN);
                    } else {
                        ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((ResolvedRecipient) it.next()).g());
                        }
                        if (arrayList.isEmpty()) {
                            ((eksl) a.j()).D("Not sending typing indicator because no valid participant found in the conference {conversationId:%s} {rcsConversationId:%s}", this.p, strN);
                        } else {
                            asrgVarD = this.j.d(strN, strM, arrayList);
                        }
                    }
                }
            }
            if (asrgVarD == null) {
                return false;
            }
            eiju eijuVarA = this.b.a(cmpxVar, asrgVarD, instant, i);
            eijuVarA.getClass();
            amryVar.c = 1;
            objC = fdxs.c(eijuVarA, amryVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        amrz amrzVar;
        if (fcxyVar instanceof amrz) {
            amrzVar = (amrz) fcxyVar;
            int i = amrzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                amrzVar.c = i - Integer.MIN_VALUE;
            } else {
                amrzVar = new amrz(this, fcxyVar);
            }
        }
        Object objC = amrzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = amrzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.e.b();
            eijuVarB.getClass();
            amrzVar.c = 1;
            objC = fdxs.c(eijuVarB, amrzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        amlm amlmVar = (amlm) objC;
        ajlj ajljVarO = amlmVar.o();
        if ((ajljVarO != ajlj.ONE_ON_ONE && (!((ardi) this.n.b()).a() || ajljVarO != ajlj.GROUP)) || !amlmVar.e().g || amlmVar.d() != ajli.NONE) {
            return fctx.a;
        }
        aoer aoerVarG = amlmVar.g();
        if (aoerVarG == null) {
            ((eksl) a.j()).q("Self identity is not present while sending a typing pre-warm.");
            return fctx.a;
        }
        if (((ardi) this.n.b()).a()) {
            this.m.d(aoerVarG, amlmVar.r());
            return fctx.a;
        }
        this.m.c(aoerVarG, ((ResolvedRecipient) fcva.X(amlmVar.s())).g());
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(amlm amlmVar, ajts ajtsVar, fcxy fcxyVar) throws Throwable {
        amsa amsaVar;
        if (fcxyVar instanceof amsa) {
            amsaVar = (amsa) fcxyVar;
            int i = amsaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                amsaVar.e = i - Integer.MIN_VALUE;
            } else {
                amsaVar = new amsa(this, fcxyVar);
            }
        }
        Object objC = amsaVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = amsaVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            amss amssVar = (amss) this.h.get();
            if (amssVar != null) {
                aoer aoerVarG = amlmVar.g();
                amlm amlmVar2 = amssVar.a;
                aoer aoerVarG2 = amlmVar2.g();
                if (aoerVarG2 != null) {
                    if (aoerVarG == null || !aoerVarG2.z(aoerVarG)) {
                        eiju eijuVarA = cqnx.a(auvw.c(this.c, fcyi.a, fdjz.a, new amrw(this, amssVar.b, amlmVar2, null)));
                        amsaVar.a = amlmVar;
                        amsaVar.b = ajtsVar;
                        amsaVar.e = 1;
                        objC = fdxs.c(eijuVarA, amsaVar);
                        if (objC == fcylVar) {
                            return fcylVar;
                        }
                    }
                    this.h.set(new amss(amlmVar, ajtsVar));
                    return fctx.a;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = amsaVar.b;
        Object obj2 = amsaVar.a;
        fctl.b(objC);
        ajtsVar = obj;
        amlmVar = obj2;
        this.h.set(new amss(amlmVar, ajtsVar));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.amst
    public final void i() {
        fdlr fdlrVar = this.g;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        this.g = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        this.g = auvw.k(this.c, null, null, new amrv(this, null), 3);
    }
}
