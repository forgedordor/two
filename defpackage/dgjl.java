package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.asterism.GetAsterismConsentRequest;
import com.google.android.gms.asterism.GetAsterismConsentResponse;
import com.google.android.gms.asterism.SetAsterismConsentRequest;
import com.google.android.gms.asterism.SetAsterismConsentResponse;
import com.google.android.gms.common.Feature;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgjl implements dgjo {
    public final Context b;
    public final dgrs c;
    public final deyo d;
    public final eosc e;
    public final fcsu f;
    public final dgjp g;
    public final dgjq h;
    private final String k;
    private final fcsu l;
    private final eosc m;
    private final cebq n;
    private final cebf o;
    private final fcsu p;
    public final dhip a = new dhip("AsterismGoogleTosConsentApi");
    private final AtomicInteger j = new AtomicInteger();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgjl(Context context, fcsu fcsuVar, dgrs dgrsVar, deyo deyoVar, dheq dheqVar, dgjp dgjpVar, dgjq dgjqVar, eosc eoscVar, cebq cebqVar, cebf cebfVar, eosc eoscVar2, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.b = context;
        this.c = dgrsVar;
        this.d = deyoVar;
        this.k = dheqVar.f();
        this.l = fcsuVar;
        this.g = dgjpVar;
        this.h = dgjqVar;
        this.m = eoscVar;
        this.n = cebqVar;
        this.o = cebfVar;
        this.e = eoscVar2;
        this.f = fcsuVar2;
        this.p = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ListenableFuture j(final cjxn cjxnVar, final ewri ewriVar, int i) {
        SetAsterismConsentRequest setAsterismConsentRequestA;
        Bundle bundle = new Bundle();
        bundle.putString("is_mo_allowed", "false");
        dblj dbljVar = new dblj();
        dbljVar.a = this.j.incrementAndGet();
        dbljVar.b = 2;
        dbljVar.h = 2;
        dbljVar.f = 2;
        dbljVar.g = bundle;
        if (i == 2) {
            dbljVar.o = i;
            setAsterismConsentRequestA = dbljVar.a();
        } else if (i == 3) {
            i = 3;
            dbljVar.o = i;
            setAsterismConsentRequestA = dbljVar.a();
        } else {
            dbljVar.c = 2;
            dbljVar.e = Long.valueOf(Instant.now().toEpochMilli());
            Context context = this.b;
            dbljVar.i = dhla.e(context, dhla.a(context), 1);
            dbljVar.j = cjxnVar.d;
            dbljVar.k = cjxnVar.e;
            setAsterismConsentRequestA = dbljVar.a();
        }
        final SetAsterismConsentRequest setAsterismConsentRequest = setAsterismConsentRequestA;
        final String strL = l();
        ListenableFuture listenableFutureA = drgi.a(((dblg) this.l.b()).a(setAsterismConsentRequest));
        ejvr ejvrVarA = eiid.a(new ejvr() { // from class: dgjk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                String str = strL;
                SetAsterismConsentResponse setAsterismConsentResponse = (SetAsterismConsentResponse) obj;
                int i2 = setAsterismConsentRequest.a;
                Integer numValueOf = Integer.valueOf(i2);
                cjxn cjxnVar2 = cjxnVar;
                cjqp cjqpVarB = cjqp.b(cjxnVar2.c);
                if (cjqpVarB == null) {
                    cjqpVarB = cjqp.UNRECOGNIZED;
                }
                String string = cjqpVarB.toString();
                cjxj cjxjVarB = cjxj.b(cjxnVar2.h);
                if (cjxjVarB == null) {
                    cjxjVarB = cjxj.UNRECOGNIZED;
                }
                dgjl dgjlVar = this.a;
                ewri ewriVar2 = ewriVar;
                String string2 = cjxjVarB.toString();
                String str2 = setAsterismConsentResponse.b;
                dhja.l(dgjlVar.a, "setAsterismConsent for Revoke Consent succeeded: sessionId=%s requestCode=%s tosConsent=%s rcsDefaultOnConsent=%s googleToSConsentSource=%s responseHasGmscoreIidToken=%s", str, numValueOf, string, string2, ewriVar2, Boolean.valueOf(!str2.isEmpty()));
                cjqp cjqpVarB2 = cjqp.b(cjxnVar2.c);
                if (cjqpVarB2 == null) {
                    cjqpVarB2 = cjqp.UNRECOGNIZED;
                }
                cjqp cjqpVar = cjqpVarB2;
                cjxj cjxjVarB2 = cjxj.b(cjxnVar2.h);
                if (cjxjVarB2 == null) {
                    cjxjVarB2 = cjxj.UNRECOGNIZED;
                }
                dgjlVar.d.A(dgjlVar.b, str, i2, cjqpVar, cjxjVarB2, ewriVar2, false, !str2.isEmpty(), true, null, true);
                return str2;
            }
        });
        eosc eoscVar = this.e;
        return einy.a(eooq.f(listenableFutureA, ejvrVarA, eoscVar), new ejvr() { // from class: dgiz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                if (th != null) {
                    cjxn cjxnVar2 = cjxnVar;
                    SetAsterismConsentRequest setAsterismConsentRequest2 = setAsterismConsentRequest;
                    String str = strL;
                    dgjl dgjlVar = this.a;
                    int i2 = setAsterismConsentRequest2.a;
                    Integer numValueOf = Integer.valueOf(i2);
                    cjqp cjqpVarB = cjqp.b(cjxnVar2.c);
                    if (cjqpVarB == null) {
                        cjqpVarB = cjqp.UNRECOGNIZED;
                    }
                    dhip dhipVar = dgjlVar.a;
                    ewri ewriVar2 = ewriVar;
                    dhja.t(th, dhipVar, "setAsterismConsent failure: sessionId=%s requestCode=%s consent=%s googleToSConsentSource=%s", str, numValueOf, cjqpVarB.toString(), ewriVar2);
                    deyo deyoVar = dgjlVar.d;
                    Context context2 = dgjlVar.b;
                    cjqp cjqpVarB2 = cjqp.b(cjxnVar2.c);
                    if (cjqpVarB2 == null) {
                        cjqpVarB2 = cjqp.UNRECOGNIZED;
                    }
                    cjxj cjxjVarB = cjxj.b(cjxnVar2.h);
                    if (cjxjVarB == null) {
                        cjxjVarB = cjxj.UNRECOGNIZED;
                    }
                    deyoVar.A(context2, str, i2, cjqpVarB2, cjxjVarB, ewriVar2, false, false, false, th, true);
                    ((ckid) dgjlVar.f.b()).a(5);
                }
                return th;
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ListenableFuture k(final cjxn cjxnVar, final ewri ewriVar) {
        boolean zA;
        SetAsterismConsentRequest setAsterismConsentRequestA;
        Bundle bundle = new Bundle();
        if (n(cjxnVar)) {
            zA = dfpi.z() ? this.n.c(this.k).w : dfar.a();
        } else if (dfpi.z()) {
            if (this.n.c(this.k).w) {
                cjqp cjqpVarB = cjqp.b(cjxnVar.c);
                if (cjqpVarB == null) {
                    cjqpVarB = cjqp.UNRECOGNIZED;
                }
                if (cjqpVarB.equals(cjqp.GOOGLE_TOS_CONSENTED)) {
                    zA = true;
                }
            }
            zA = false;
        } else {
            if (dfar.a()) {
                cjqp cjqpVarB2 = cjqp.b(cjxnVar.c);
                if (cjqpVarB2 == null) {
                    cjqpVarB2 = cjqp.UNRECOGNIZED;
                }
                if (cjqpVarB2.equals(cjqp.GOOGLE_TOS_CONSENTED)) {
                }
            }
            zA = false;
        }
        bundle.putString("is_mo_allowed", true != zA ? "false" : "true");
        dblj dbljVar = new dblj();
        dbljVar.a = this.j.incrementAndGet();
        dbljVar.b = 2;
        dbljVar.h = 2;
        dbljVar.g = bundle;
        Context context = this.b;
        if (dhla.d(context)) {
            dbljVar.o = 5;
            dbljVar.f = 1;
            setAsterismConsentRequestA = dbljVar.a();
        } else if (n(cjxnVar)) {
            dbljVar.o = 2;
            dbljVar.f = 1;
            setAsterismConsentRequestA = dbljVar.a();
        } else if (i()) {
            dbljVar.o = 3;
            dbljVar.f = 1;
            setAsterismConsentRequestA = dbljVar.a();
        } else {
            cjqp cjqpVarB3 = cjqp.b(cjxnVar.c);
            if (cjqpVarB3 == null) {
                cjqpVarB3 = cjqp.UNRECOGNIZED;
            }
            dbljVar.f = true != cjqpVarB3.equals(cjqp.GOOGLE_TOS_CONSENTED) ? 2 : 1;
            dbljVar.c = 2;
            dbljVar.e = Long.valueOf(Instant.now().toEpochMilli());
            dbljVar.i = dhla.e(context, dhla.a(context), 1);
            dbljVar.j = cjxnVar.d;
            dbljVar.k = cjxnVar.e;
            setAsterismConsentRequestA = dbljVar.a();
        }
        final SetAsterismConsentRequest setAsterismConsentRequest = setAsterismConsentRequestA;
        final String strL = l();
        fcsu fcsuVar = this.l;
        final boolean zEquals = "Backfilled consent. Missing ToS URL.".equals(setAsterismConsentRequest.j);
        ListenableFuture listenableFutureA = drgi.a(((dblg) fcsuVar.b()).a(setAsterismConsentRequest));
        ejvr ejvrVarA = eiid.a(new ejvr() { // from class: dgjd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                String str = strL;
                SetAsterismConsentResponse setAsterismConsentResponse = (SetAsterismConsentResponse) obj;
                int i = setAsterismConsentRequest.a;
                Integer numValueOf = Integer.valueOf(i);
                cjxn cjxnVar2 = cjxnVar;
                cjqp cjqpVarB4 = cjqp.b(cjxnVar2.c);
                if (cjqpVarB4 == null) {
                    cjqpVarB4 = cjqp.UNRECOGNIZED;
                }
                String string = cjqpVarB4.toString();
                cjxj cjxjVarB = cjxj.b(cjxnVar2.h);
                if (cjxjVarB == null) {
                    cjxjVarB = cjxj.UNRECOGNIZED;
                }
                ewri ewriVar2 = ewriVar;
                dgjl dgjlVar = this.a;
                String string2 = cjxjVarB.toString();
                String str2 = setAsterismConsentResponse.b;
                dhja.k("setAsterismConsent succeeded: sessionId=%s requestCode=%s tosConsent=%s rcsDefaultOnConsent=%s googleToSConsentSource=%s responseHasGmscoreIidToken=%s", str, numValueOf, string, string2, ewriVar2, Boolean.valueOf(!str2.isEmpty()));
                cjqp cjqpVarB5 = cjqp.b(cjxnVar2.c);
                if (cjqpVarB5 == null) {
                    cjqpVarB5 = cjqp.UNRECOGNIZED;
                }
                cjqp cjqpVar = cjqpVarB5;
                cjxj cjxjVarB2 = cjxj.b(cjxnVar2.h);
                if (cjxjVarB2 == null) {
                    cjxjVarB2 = cjxj.UNRECOGNIZED;
                }
                dgjlVar.d.A(dgjlVar.b, str, i, cjqpVar, cjxjVarB2, ewriVar2, zEquals, !str2.isEmpty(), true, null, false);
                return str2;
            }
        });
        eoqg eoqgVar = eoqg.a;
        return einy.a(eooq.f(listenableFutureA, ejvrVarA, eoqgVar), new ejvr() { // from class: dgje
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                if (th != null) {
                    dgjl dgjlVar = this.a;
                    if (dgjlVar.i() && ((dcff) th).a.g == 34506) {
                        auvh.h(dgjlVar.a(false));
                    }
                    cjxn cjxnVar2 = cjxnVar;
                    SetAsterismConsentRequest setAsterismConsentRequest2 = setAsterismConsentRequest;
                    String str = strL;
                    int i = setAsterismConsentRequest2.a;
                    Integer numValueOf = Integer.valueOf(i);
                    cjqp cjqpVarB4 = cjqp.b(cjxnVar2.c);
                    if (cjqpVarB4 == null) {
                        cjqpVarB4 = cjqp.UNRECOGNIZED;
                    }
                    ewri ewriVar2 = ewriVar;
                    dhja.s(th, "setAsterismConsent failure: sessionId=%s requestCode=%s consent=%s googleToSConsentSource=%s", str, numValueOf, cjqpVarB4.toString(), ewriVar2);
                    deyo deyoVar = dgjlVar.d;
                    Context context2 = dgjlVar.b;
                    cjqp cjqpVarB5 = cjqp.b(cjxnVar2.c);
                    if (cjqpVarB5 == null) {
                        cjqpVarB5 = cjqp.UNRECOGNIZED;
                    }
                    cjxj cjxjVarB = cjxj.b(cjxnVar2.h);
                    if (cjxjVarB == null) {
                        cjxjVarB = cjxj.UNRECOGNIZED;
                    }
                    deyoVar.A(context2, str, i, cjqpVarB5, cjxjVarB, ewriVar2, zEquals, false, false, th, false);
                }
                return th;
            }
        }, eoqgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String l() {
        return ((dgsz) this.p.b()).k(this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean m() {
        return dfpi.z() ? this.o.a(this.k) : dfpi.G();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean n(cjxn cjxnVar) {
        if (!m()) {
            return false;
        }
        cjxj cjxjVarB = cjxj.b(cjxnVar.h);
        if (cjxjVarB == null) {
            cjxjVarB = cjxj.UNRECOGNIZED;
        }
        return cjxjVarB.equals(cjxj.LEGAL_FYI_SEEN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(final boolean z) {
        return eijx.f(new Runnable() { // from class: dgjf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                cjxm cjxmVar = (cjxm) cjxn.a.createBuilder();
                cjxj cjxjVar = z ? cjxj.OOB_CONSENT : cjxj.NO_OOB_CONSENT;
                dgjl dgjlVar = this.a;
                cjxmVar.copyOnWrite();
                ((cjxn) cjxmVar.instance).h = cjxjVar.a();
                dgjlVar.h.c((cjxn) cjxmVar.build());
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgjo
    public final ListenableFuture b() {
        final GetAsterismConsentRequest getAsterismConsentRequest = new GetAsterismConsentRequest(this.j.incrementAndGet(), 2);
        final String strL = l();
        dblg dblgVar = (dblg) this.l.b();
        dciz dcizVar = new dciz();
        dcizVar.a = new dblc(getAsterismConsentRequest);
        dcizVar.b = new Feature[]{dcod.a};
        dcizVar.c = 11301;
        ListenableFuture listenableFutureA = drgi.a(dblgVar.j(dcizVar.a()));
        ejvr ejvrVarA = eiid.a(new ejvr() { // from class: dgja
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                GetAsterismConsentResponse getAsterismConsentResponse = (GetAsterismConsentResponse) obj;
                cjqp cjqpVar = getAsterismConsentResponse.b == 1 ? cjqp.GOOGLE_TOS_CONSENTED : cjqp.GOOGLE_TOS_CONSENT_STATE_UNSPECIFIED;
                GetAsterismConsentRequest getAsterismConsentRequest2 = getAsterismConsentRequest;
                String str = strL;
                dgjl dgjlVar = this.a;
                String str2 = getAsterismConsentResponse.c;
                dgjlVar.c.s(str2);
                int i = getAsterismConsentRequest2.a;
                dhja.k("getAsterismConsent succeeded: sessionId=%s requestCode=%s consent=%s responseHasGmscoreIidToken=%s", str, Integer.valueOf(i), cjqpVar.toString(), Boolean.valueOf(!str2.isEmpty()));
                dgjlVar.d.x(dgjlVar.b, str, i, cjqpVar, !str2.isEmpty(), true, null);
                return new dgjm(cjqpVar, str2);
            }
        });
        eoqg eoqgVar = eoqg.a;
        return einy.a(eooq.f(listenableFutureA, ejvrVarA, eoqgVar), new ejvr() { // from class: dgjb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                if (th != null) {
                    GetAsterismConsentRequest getAsterismConsentRequest2 = getAsterismConsentRequest;
                    String str = strL;
                    dgjl dgjlVar = this.a;
                    int i = getAsterismConsentRequest2.a;
                    dhja.s(th, "getAsterismConsent failure: sessionId=%s requestCode=%s", str, Integer.valueOf(i));
                    dgjlVar.d.x(dgjlVar.b, str, i, cjqp.GOOGLE_TOS_CONSENT_STATE_UNSPECIFIED, false, false, th);
                }
                return th;
            }
        }, eoqgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgjo
    public final ListenableFuture c(final ewri ewriVar, boolean z) {
        if (dfpi.M() && z) {
            return eijx.h(new eooy() { // from class: dgjh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
                @Override // defpackage.eooy
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final ListenableFuture a() {
                    boolean z2;
                    dgjl dgjlVar = this.a;
                    dgrs dgrsVar = dgjlVar.c;
                    Optional optionalL = dgrsVar.l();
                    cjxn cjxnVarE = dgrsVar.e();
                    if (optionalL.isPresent()) {
                        z2 = !((evsn) optionalL.get()).equals(cjxn.a);
                    }
                    ewri ewriVar2 = ewriVar;
                    boolean zEquals = cjxnVarE.equals(cjxn.a);
                    if (z2) {
                        if (!zEquals) {
                            evvp evvpVar = cjxnVarE.g;
                            if (evvpVar == null) {
                                evvpVar = evvp.a;
                            }
                            Instant instantD = evwz.d(evvpVar);
                            evvp evvpVar2 = ((cjxn) optionalL.get()).g;
                            if (evvpVar2 == null) {
                                evvpVar2 = evvp.a;
                            }
                            return instantD.isBefore(evwz.d(evvpVar2)) ? dgjlVar.e(ewriVar2, (cjxn) optionalL.get()) : dgjlVar.d(ewriVar2, cjxnVarE);
                        }
                    } else if (!zEquals) {
                        return dgjlVar.d(ewriVar2, cjxnVarE);
                    }
                    if (z2) {
                        return dgjlVar.e(ewriVar2, (cjxn) optionalL.get());
                    }
                    dhja.l(dgjlVar.a, "Both RcsDefaultOnConsentCache's and GoogleToSConsentCache's are empty in Storage, hence not Revoking Consent", new Object[0]);
                    ((ckid) dgjlVar.f.b()).a(3);
                    return eorv.a;
                }
            }, this.e);
        }
        Optional optionalL = this.c.l();
        if (!optionalL.isEmpty()) {
            cjqp cjqpVar = cjqp.GOOGLE_TOS_DECLINED;
            cjqp cjqpVarB = cjqp.b(((cjxn) optionalL.get()).c);
            if (cjqpVarB == null) {
                cjqpVarB = cjqp.UNRECOGNIZED;
            }
            if (cjqpVar.equals(cjqpVarB)) {
                return eooq.f(eoqt.t(k((cjxn) optionalL.get(), ewriVar)), new ejvr() { // from class: dgji
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        this.a.g.b();
                        return null;
                    }
                }, this.m);
            }
        }
        dhja.k("Google ToS config is not available from Bugle storage or not declined.", new Object[0]);
        return eorv.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture d(ewri ewriVar, cjxn cjxnVar) {
        int iOrdinal = this.h.a().ordinal();
        Optional optionalEmpty = iOrdinal != 1 ? iOrdinal != 2 ? Optional.empty() : Optional.of(3) : Optional.of(2);
        if (!optionalEmpty.isEmpty()) {
            return eooq.f(eoqt.t(j(cjxnVar, ewriVar, ((Integer) optionalEmpty.get()).intValue())), new ejvr() { // from class: dgjg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    dgjl dgjlVar = this.a;
                    dgjlVar.g.b();
                    dgjlVar.h.b();
                    ((ckid) dgjlVar.f.b()).a(2);
                    return null;
                }
            }, this.e);
        }
        dhja.l(this.a, "RcsDefaultOnConsentState is not LEGAL_FYI_SEEN or OOB_CONSENT", new Object[0]);
        return eorv.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture e(ewri ewriVar, cjxn cjxnVar) {
        return eooq.f(eoqt.t(j(cjxnVar, ewriVar, 1)), new ejvr() { // from class: dgjc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                dgjl dgjlVar = this.a;
                dgjlVar.g.b();
                dgjlVar.h.b();
                ((ckid) dgjlVar.f.b()).a(2);
                return null;
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgjo
    public final ListenableFuture f(final ewri ewriVar) {
        Object obj;
        if (!h(ewriVar)) {
            Optional optionalL = this.c.l();
            if (!optionalL.isEmpty()) {
                cjqp cjqpVarB = cjqp.b(((cjxn) optionalL.get()).c);
                if (cjqpVarB == null) {
                    cjqpVarB = cjqp.UNRECOGNIZED;
                }
                if (!cjqpVarB.equals(cjqp.GOOGLE_TOS_CONSENT_STATE_UNSPECIFIED)) {
                    obj = optionalL.get();
                }
            }
            return eork.h(new IllegalStateException("Google ToS config is not available from Bugle storage."));
        }
        cjxn cjxnVarE = this.c.e();
        obj = cjxnVarE;
        if (!g()) {
            cjxj cjxjVarB = cjxj.b(cjxnVarE.h);
            if (cjxjVarB == null) {
                cjxjVarB = cjxj.UNRECOGNIZED;
            }
            obj = cjxnVarE;
            if (cjxjVarB.equals(cjxj.RCS_DEFAULT_ON_CONSENT_STATE_UNSPECIFIED)) {
                return eork.h(new IllegalStateException("RCS Default On config is not available from Bugle storage."));
            }
        }
        return eooq.g(eoqt.t(k((cjxn) obj, ewriVar)), new eooz() { // from class: dgiy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj2) {
                final dgjl dgjlVar = this.a;
                final String str = (String) obj2;
                dgjlVar.c.s(str);
                ewri ewriVar2 = ewriVar;
                if (dgjlVar.g() && ewriVar2.equals(ewri.RCS_DEFAULT_ON_OOB_CONSENT)) {
                    return dgjlVar.a(true).h(new ejvr() { // from class: dgjj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj3) {
                            dgjlVar.h.d();
                            return str;
                        }
                    }, dgjlVar.e);
                }
                if (dgjlVar.h(ewriVar2)) {
                    dgjlVar.h.d();
                } else {
                    dgjp dgjpVar = dgjlVar.g;
                    Instant instantNow = Instant.now();
                    evvo evvoVar = (evvo) evvp.a.createBuilder();
                    long epochSecond = instantNow.getEpochSecond();
                    evvoVar.copyOnWrite();
                    ((evvp) evvoVar.instance).b = epochSecond;
                    int nano = instantNow.getNano();
                    evvoVar.copyOnWrite();
                    ((evvp) evvoVar.instance).c = nano;
                    evvp evvpVar = (evvp) evvoVar.build();
                    try {
                        dgjpVar.a.b.o("rcsProvisioningGoogleToSServerUpdateTime", evvpVar);
                        dhja.l(dgrs.a, "putRcsProvisioningGoogleTosServerUpdateTime %s", evvpVar);
                    } catch (dhhd e) {
                        dhja.j(e, dgrs.a, "Error while putting Google ToS server update time in bugle storage", new Object[0]);
                    }
                }
                return eijx.e(str);
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g() {
        return dfpi.z() ? this.o.b(this.k) : dfpi.J();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h(ewri ewriVar) {
        if (m() && ewriVar.equals(ewri.LEGAL_FYI_SEEN)) {
            return true;
        }
        return g() && ewriVar.equals(ewri.RCS_DEFAULT_ON_OOB_CONSENT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        return g() && this.h.a().equals(cjxj.RCS_DEFAULT_ON_CONSENT_STATE_UNSPECIFIED);
    }
}
