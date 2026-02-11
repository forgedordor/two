package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvsb implements bvqv {
    public static final eksp a = eksp.c("BugleGDitto");
    public static final Map b = fcwa.g(new fcti(bvqq.ERROR_USER_CANCELED_VERIFICATION, cecq.c), new fcti(bvqq.ERROR_NOT_ME, cecq.e), new fcti(bvqq.ERROR_USER_CANCELED_VERIFICATION_FROM_DITTO, cecq.d));
    public final fdjx c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final egzh h;
    public final fcsu i;
    public final fcsu j;
    public final aprp k;
    public final fcsu l;
    public final eygg m;
    public final fdde n;
    public final AtomicBoolean o;
    private final fcyh p;
    private final fdjx q;
    private final fcsu r;
    private final fcsu s;
    private final fctc t;
    private final AtomicReference u;
    private final AtomicInteger v;
    private final AtomicReference w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvsb(fdjx fdjxVar, fcyh fcyhVar, fdjx fdjxVar2, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, egzh egzhVar, fcsu fcsuVar5, fcsu fcsuVar6, aprp aprpVar, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, eygg eyggVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        egzhVar.getClass();
        fcsuVar6.getClass();
        aprpVar.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        eyggVar.getClass();
        this.c = fdjxVar;
        this.p = fcyhVar;
        this.q = fdjxVar2;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = egzhVar;
        this.i = fcsuVar5;
        this.j = fcsuVar6;
        this.k = aprpVar;
        this.r = fcsuVar7;
        this.s = fcsuVar8;
        this.l = fcsuVar9;
        this.m = eyggVar;
        this.t = fctd.a(new fdae() { // from class: bvqw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ecem.b();
                cmgk cmgkVar = (cmgk) this.a.f.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.GAIA_PAIRING_VERIFICATION_KEY);
                cmggVarC.f(bvqr.a);
                return cmgkVar.a(cmggVarC.a());
            }
        });
        this.n = fddf.a;
        this.u = new AtomicReference();
        this.v = new AtomicInteger(0);
        this.o = new AtomicBoolean(false);
        this.w = new AtomicReference();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean r(bvqq bvqqVar) {
        return b.containsKey(bvqqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final ehaw a() {
        return new bvre(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju b() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new bvqy(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju c() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new bvqz(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju d() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new bvrf(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju e() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new bvrg(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju f() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new bvri(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju g(bvqq bvqqVar) {
        bvqqVar.getClass();
        eiju eijuVarC = auvw.c(this.c, fcyi.a, fdjz.a, new bvrm(this, bvqqVar, null));
        this.h.a(eijuVarC, bvqt.a);
        return eijuVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju h(String str) {
        eiju eijuVarC = auvw.c(this.c, fcyi.a, fdjz.a, new bvro(this, str, null));
        this.h.a(eijuVarC, bvqt.a);
        return eijuVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final void i(String str, String str2, String str3, String str4) {
        bvqg bvqgVar = (bvqg) bvqh.a.createBuilder();
        bvqgVar.getClass();
        bvqgVar.copyOnWrite();
        ((bvqh) bvqgVar.instance).b = str;
        bvqgVar.copyOnWrite();
        ((bvqh) bvqgVar.instance).c = str2;
        bvqgVar.copyOnWrite();
        ((bvqh) bvqgVar.instance).d = str3;
        bvqgVar.copyOnWrite();
        ((bvqh) bvqgVar.instance).e = str4;
        evsn evsnVarBuild = bvqgVar.build();
        evsnVarBuild.getClass();
        this.h.a(auvw.c(this.c, fcyi.a, fdjz.a, new bvrk(this, (bvqh) evsnVarBuild, null)), bvqt.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final void j(String str) {
        str.getClass();
        this.h.a(auvw.c(this.c, fcyi.a, fdjz.a, new bvrq(str, this, null)), bvqt.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final void k() {
        AtomicReference atomicReference = this.w;
        fdlr fdlrVar = (fdlr) atomicReference.get();
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        a.n().q("Start to block user interaction.");
        atomicReference.set(auvw.k(this.q, null, null, new bvrt(this, null), 3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final eiju l(long j, int i, int i2, int i3) {
        if (i3 == 0) {
            throw null;
        }
        eiju eijuVarC = auvw.c(this.c, fcyi.a, fdjz.a, new bvrs(this, j, i, i2, i3, null));
        this.h.a(eijuVarC, bvqt.a);
        return eijuVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bvqv
    public final void m(int i, bvqo bvqoVar) {
        bvqoVar.getClass();
        auvw.c(this.c, fcyi.a, fdjz.a, new bvsa(this, i, bvqoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmfo n() {
        return (cmfo) this.t.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(fcxy fcxyVar) throws Throwable {
        bvrb bvrbVar;
        if (fcxyVar instanceof bvrb) {
            bvrbVar = (bvrb) fcxyVar;
            int i = bvrbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvrbVar.c = i - Integer.MIN_VALUE;
            } else {
                bvrbVar = new bvrb(this, fcxyVar);
            }
        }
        Object objA = bvrbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvrbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.p);
            bvra bvraVar = new bvra(null, this);
            bvrbVar.c = 1;
            objA = fdin.a(fcyhVarA, bvraVar, bvrbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String p() {
        fdde fddeVar = this.n;
        return fddeVar.f(9) + " " + fddeVar.f(9) + " " + fddeVar.f(9);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        this.v.set(0);
        this.o.set(false);
        fdlr fdlrVar = (fdlr) this.u.get();
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(final int i, final bvqo bvqoVar, fcxy fcxyVar) {
        bvrz bvrzVar;
        if (fcxyVar instanceof bvrz) {
            bvrzVar = (bvrz) fcxyVar;
            int i2 = bvrzVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvrzVar.d = i2 - Integer.MIN_VALUE;
            } else {
                bvrzVar = new bvrz(this, fcxyVar);
            }
        }
        Object objD = bvrzVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = bvrzVar.d;
        if (i3 == 0) {
            fctl.b(objD);
            cmfo cmfoVarN = n();
            fdap fdapVar = new fdap() { // from class: bvqx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
                @Override // defpackage.fdap
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj) {
                    int i4 = i;
                    bvqo bvqoVar2 = bvqoVar;
                    int i5 = i4 - 1;
                    bvqr bvqrVar = (bvqr) obj;
                    if (bvqoVar2 == bvqo.EMOJI_DOWNLOAD_STATUS_DOWNLOADED) {
                        bvqm bvqmVar = bvqrVar.h;
                        if (bvqmVar == null) {
                            bvqmVar = bvqm.a;
                        }
                        bvqmVar.getClass();
                        if (i4 == 0) {
                            throw null;
                        }
                        if (i5 == 0) {
                            bvqo bvqoVarB = bvqo.b(bvqmVar.b);
                            if (bvqoVarB == null) {
                                bvqoVarB = bvqo.UNRECOGNIZED;
                            }
                            if (bvqoVarB == bvqo.EMOJI_DOWNLOAD_STATUS_ERROR) {
                            }
                        } else if (i5 == 1) {
                            bvqo bvqoVarB2 = bvqo.b(bvqmVar.c);
                            if (bvqoVarB2 == null) {
                                bvqoVarB2 = bvqo.UNRECOGNIZED;
                            }
                            if (bvqoVarB2 == bvqo.EMOJI_DOWNLOAD_STATUS_ERROR) {
                            }
                        } else {
                            if (i5 != 2) {
                                throw new fctg();
                            }
                            bvqo bvqoVarB3 = bvqo.b(bvqmVar.d);
                            if (bvqoVarB3 == null) {
                                bvqoVarB3 = bvqo.UNRECOGNIZED;
                            }
                            if (bvqoVarB3 == bvqo.EMOJI_DOWNLOAD_STATUS_ERROR) {
                                ((ains) this.d.b()).c("Bugle.Gaia.Verification.Prompt.Emoji.Download.Retry.Success");
                            }
                        }
                    }
                    if (i4 == 0) {
                        throw null;
                    }
                    if (i5 == 0) {
                        bvqrVar.getClass();
                        bvqp bvqpVar = (bvqp) bvqrVar.toBuilder();
                        bvqpVar.getClass();
                        bvql bvqlVar = (bvql) bvqs.a(bvqpVar).toBuilder();
                        bvqlVar.getClass();
                        bvqoVar2.getClass();
                        bvqlVar.copyOnWrite();
                        ((bvqm) bvqlVar.instance).b = bvqoVar2.a();
                        bvqs.c(bvqn.a(bvqlVar), bvqpVar);
                        return bvqs.b(bvqpVar);
                    }
                    if (i5 == 1) {
                        bvqrVar.getClass();
                        bvqp bvqpVar2 = (bvqp) bvqrVar.toBuilder();
                        bvqpVar2.getClass();
                        bvql bvqlVar2 = (bvql) bvqs.a(bvqpVar2).toBuilder();
                        bvqlVar2.getClass();
                        bvqoVar2.getClass();
                        bvqlVar2.copyOnWrite();
                        ((bvqm) bvqlVar2.instance).c = bvqoVar2.a();
                        bvqs.c(bvqn.a(bvqlVar2), bvqpVar2);
                        return bvqs.b(bvqpVar2);
                    }
                    if (i5 != 2) {
                        throw new fctg();
                    }
                    bvqrVar.getClass();
                    bvqp bvqpVar3 = (bvqp) bvqrVar.toBuilder();
                    bvqpVar3.getClass();
                    bvql bvqlVar3 = (bvql) bvqs.a(bvqpVar3).toBuilder();
                    bvqlVar3.getClass();
                    bvqoVar2.getClass();
                    bvqlVar3.copyOnWrite();
                    ((bvqm) bvqlVar3.instance).d = bvqoVar2.a();
                    bvqs.c(bvqn.a(bvqlVar3), bvqpVar3);
                    return bvqs.b(bvqpVar3);
                }
            };
            bvrzVar.a = bvqoVar;
            bvrzVar.d = 1;
            objD = cmfoVarN.d(fdapVar, bvrzVar);
            if (objD != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = bvrzVar.a;
            fctl.b(objD);
            return obj;
        }
        bvqoVar = (bvqo) bvrzVar.a;
        fctl.b(objD);
        bvqr bvqrVar = (bvqr) objD;
        bvqq bvqqVarB = bvqq.b(bvqrVar.c);
        if (bvqqVarB == null) {
            bvqqVarB = bvqq.UNRECOGNIZED;
        }
        if (bvqqVarB == bvqq.VERIFICATION_CODES_LOADED) {
            if (bvqoVar == bvqo.EMOJI_DOWNLOAD_STATUS_ERROR) {
                AtomicBoolean atomicBoolean = this.o;
                if (atomicBoolean.get()) {
                    a.n().q("DownloadEmojiJob is already started, skipping.");
                    return objD;
                }
                AtomicInteger atomicInteger = this.v;
                fcsu fcsuVar = this.r;
                if (atomicInteger.getAndIncrement() != ((int) ((Number) fcsuVar.b()).longValue())) {
                    long j = atomicInteger.get();
                    Object objB = this.s.b();
                    objB.getClass();
                    long jLongValue = j * ((Number) objB).longValue();
                    a.n().r("Starting DownloadEmojiTimer, retry count: %d.", atomicInteger.get());
                    atomicBoolean.set(true);
                    this.u.set(auvw.k(this.q, null, null, new bvru(jLongValue, this, null), 3));
                    return objD;
                }
                eksl ekslVar = (eksl) a.j();
                Object objB2 = fcsuVar.b();
                objB2.getClass();
                ekslVar.s("Used up all %d times to download emoji code, stop retrying", ((Number) objB2).longValue());
                q();
                ((cecr) this.g.b()).b(cecq.f);
                eiju eijuVarG = g(bvqq.EMOJI_CODES_DOWNLOAD_FAILED);
                bvrzVar.a = objD;
                bvrzVar.d = 2;
                if (fdxs.c(eijuVarG, bvrzVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                bvqm bvqmVar = bvqrVar.h;
                if (bvqmVar == null) {
                    bvqmVar = bvqm.a;
                }
                bvqmVar.getClass();
                bvqo bvqoVarB = bvqo.b(bvqmVar.b);
                if (bvqoVarB == null) {
                    bvqoVarB = bvqo.UNRECOGNIZED;
                }
                bvqo bvqoVar2 = bvqo.EMOJI_DOWNLOAD_STATUS_DOWNLOADED;
                if (bvqoVarB == bvqoVar2) {
                    bvqo bvqoVarB2 = bvqo.b(bvqmVar.c);
                    if (bvqoVarB2 == null) {
                        bvqoVarB2 = bvqo.UNRECOGNIZED;
                    }
                    if (bvqoVarB2 == bvqoVar2) {
                        bvqo bvqoVarB3 = bvqo.b(bvqmVar.d);
                        if (bvqoVarB3 == null) {
                            bvqoVarB3 = bvqo.UNRECOGNIZED;
                        }
                        if (bvqoVarB3 == bvqoVar2) {
                            a.o().q("All the emoji codes are downloaded successfully, no need to retry");
                            q();
                        }
                    }
                }
            }
        }
        return objD;
    }
}
