package defpackage;

import android.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abod {
    public static final cqce a = cqce.g("Bugle", "FluentJsBridgeRequestSender");
    public long b = Math.max(((Long) abmt.g.e()).longValue(), 500L);
    public TimeUnit c = TimeUnit.MILLISECONDS;
    public boolean d = true;
    public boolean e = true;
    public boolean f = false;
    private final abpk g;
    private final abdy h;
    private final eosc i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abod(abpk abpkVar, abdy abdyVar, eosc eoscVar) {
        this.g = abpkVar;
        this.h = abdyVar;
        this.i = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju a(final abou abouVar, final eppi eppiVar) {
        eiju eijuVarE;
        eiju eijuVarE2;
        if (!this.f) {
            eijuVarE = eijx.e(null);
        } else {
            if (abouVar == abou.FOREGROUND) {
                throw new IllegalStateException("Cannot apply startBackgroundHandlerIfNecessary to requests targeted at BridgeHostType.FOREGROUND");
            }
            if (!this.g.h(abouVar)) {
                eijuVarE = this.h.b().h(new ejvr() { // from class: abnw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return null;
                    }
                }, this.i);
            }
        }
        if (this.d) {
            final abpk abpkVar = this.g;
            eijuVarE2 = abpkVar.h(abouVar) ? eijx.e(null) : eiju.g(kol.a(new koi() { // from class: abor
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.koi
                public final Object a(kog kogVar) {
                    ekfe ekfeVar = abpkVar.k;
                    abou abouVar2 = abouVar;
                    synchronized (ekfeVar) {
                        ekfeVar.t(abouVar2, kogVar);
                    }
                    return null;
                }
            })).j(30000L, TimeUnit.MILLISECONDS, abpkVar.e);
        } else {
            eijuVarE2 = eijx.e(null);
        }
        eijw eijwVarM = eijx.m(eijuVarE, eijuVarE2);
        Callable callable = new Callable() { // from class: abny
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return null;
            }
        };
        eosc eoscVar = this.i;
        return eijwVarM.a(callable, eoscVar).i(new eooz() { // from class: abnz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                return this.a.c(abouVar, eppiVar, 0);
            }
        }, eoscVar).e(Exception.class, new ejvr() { // from class: aboa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Exception exc = (Exception) obj;
                if (!this.a.e) {
                    throw new IllegalStateException(exc);
                }
                eppi eppiVar2 = eppiVar;
                cqbd cqbdVarE = abod.a.e();
                cqbdVarE.I("Request did not complete successfully");
                int iC = epph.c(eppiVar2.b);
                if (iC == 0) {
                    throw null;
                }
                abou abouVar2 = abouVar;
                cqbdVarE.A("requestType", epph.a(iC));
                cqbdVarE.A("hostType", abouVar2);
                cqbdVarE.r();
                return Optional.empty();
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(abou abouVar, eppi eppiVar) {
        return a(abouVar, eppiVar).h(new ejvr() { // from class: abnx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Optional optional = (Optional) obj;
                if (optional == null || !optional.isPresent()) {
                    throw new abob();
                }
                return (eppl) optional.get();
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju c(final abou abouVar, final eppi eppiVar, int i) throws abpi {
        Optional optionalEmpty;
        final abou abouVar2;
        Pair pairCreate;
        final eppi eppiVar2;
        if (i < 0) {
            return eijx.d(new aboc());
        }
        try {
            final abpk abpkVar = this.g;
            long j = this.b;
            TimeUnit timeUnit = this.c;
            if (abouVar == abou.AGNOSTIC) {
                try {
                    synchronized (abpk.b) {
                        Map.Entry entry = null;
                        for (Map.Entry entry2 : abpkVar.i.entrySet()) {
                            if (((abpg) entry2.getValue()).c().e() && !((abpg) entry2.getValue()).g() && (entry == null || ((abou) entry2.getKey()).d > ((abou) entry.getKey()).d)) {
                                entry = entry2;
                            }
                        }
                        if (entry == null) {
                            throw new abpi();
                        }
                        pairCreate = Pair.create((abou) entry.getKey(), (abpg) entry.getValue());
                    }
                    optionalEmpty = Optional.of((abou) pairCreate.first);
                } catch (abpi unused) {
                    optionalEmpty = Optional.empty();
                }
                abouVar2 = (abou) optionalEmpty.orElseThrow(new Supplier() { // from class: abop
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new abpi();
                    }
                });
            } else {
                abouVar2 = abouVar;
            }
            if (!abpkVar.h(abouVar2)) {
                throw new abpi();
            }
            if (eppiVar.d.isEmpty()) {
                eppg eppgVar = (eppg) eppi.a.createBuilder(eppiVar);
                String string = UUID.randomUUID().toString();
                eppgVar.copyOnWrite();
                eppi eppiVar3 = (eppi) eppgVar.instance;
                string.getClass();
                eppiVar3.d = string;
                eppiVar2 = (eppi) eppgVar.build();
            } else {
                eppiVar2 = eppiVar;
            }
            final String str = eppiVar2.d;
            eopk eopkVar = new eopk() { // from class: aboh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eopk
                public final eopy a(final eopt eoptVar) {
                    final abpk abpkVar2 = abpkVar;
                    final eppi eppiVar4 = eppiVar2;
                    final String str2 = str;
                    final abou abouVar3 = abouVar2;
                    return eijs.c(kol.a(new koi() { // from class: abok
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.koi
                        public final Object a(kog kogVar) {
                            abpk abpkVar3 = abpkVar2;
                            Map map = abpkVar3.j;
                            String str3 = str2;
                            abou abouVar4 = abouVar3;
                            synchronized (map) {
                                if (map.containsKey(str3)) {
                                    throw new IllegalStateException(a.v(str3, "Duplicated requestId: "));
                                }
                                map.put(str3, kogVar);
                            }
                            eopt eoptVar2 = eoptVar;
                            eppi eppiVar5 = eppiVar4;
                            eoptVar2.a(eiid.i(new abow(abpkVar3, str3, kogVar)), abpkVar3.e);
                            ((abdl) abpkVar3.g.b()).g(eppiVar5.d, epph.b(epph.c(eppiVar5.b)));
                            synchronized (abpk.b) {
                                abpg abpgVar = (abpg) abpkVar3.i.get(abouVar4);
                                if (abpgVar == null) {
                                    throw new abpi();
                                }
                                abpgVar.c().a(abpk.a(eppiVar5));
                            }
                            return null;
                        }
                    })).a;
                }
            };
            eosd eosdVar = abpkVar.e;
            eiju eijuVarE = eijs.e(eopkVar, eosdVar).h().h(new ejvr() { // from class: aboi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    return Optional.of((eppl) obj);
                }
            }, eosdVar).j(j, timeUnit, eosdVar).e(Exception.class, new ejvr() { // from class: aboj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj) {
                    abpk abpkVar2 = abpkVar;
                    Map map = abpkVar2.j;
                    String str2 = str;
                    Exception exc = (Exception) obj;
                    synchronized (map) {
                        map.remove(str2);
                    }
                    eppi eppiVar4 = eppiVar2;
                    if (exc instanceof TimeoutException) {
                        ((abdl) abpkVar2.g.b()).h(eppiVar4.d, epph.b(epph.c(eppiVar4.b)), exmt.DEADLINE_EXCEEDED);
                        return Optional.empty();
                    }
                    ((abdl) abpkVar2.g.b()).h(eppiVar4.d, epph.b(epph.c(eppiVar4.b)), exmt.UNKNOWN);
                    if (exc instanceof RuntimeException) {
                        throw ((RuntimeException) exc);
                    }
                    throw new ejyc(exc);
                }
            }, eosdVar);
            eooz eoozVar = new eooz() { // from class: abnu
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    eppi eppiVar4 = eppiVar;
                    Optional optional = (Optional) obj;
                    if (optional != null && optional.isPresent()) {
                        cqbd cqbdVarC = abod.a.c();
                        cqbdVarC.I("Request completed successfully");
                        int iC = epph.c(eppiVar4.b);
                        if (iC == 0) {
                            throw null;
                        }
                        cqbdVarC.A("requestType", epph.a(iC));
                        cqbdVarC.y("remainingRetries", 0);
                        cqbdVarC.r();
                        return eijx.e(optional);
                    }
                    cqbd cqbdVarC2 = abod.a.c();
                    cqbdVarC2.I("Received an empty response. Retrying.");
                    int iC2 = epph.c(eppiVar4.b);
                    if (iC2 == 0) {
                        throw null;
                    }
                    abou abouVar3 = abouVar;
                    abod abodVar = this.a;
                    cqbdVarC2.A("requestType", epph.a(iC2));
                    cqbdVarC2.y("remainingRetries", 0);
                    cqbdVarC2.r();
                    return abodVar.c(abouVar3, eppiVar4, -1);
                }
            };
            eosc eoscVar = this.i;
            return eijuVarE.i(eoozVar, eoscVar).f(Exception.class, new eooz() { // from class: abnv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooz
                public final ListenableFuture a(Object obj) {
                    Exception exc = (Exception) obj;
                    cqbd cqbdVarC = abod.a.c();
                    cqbdVarC.I("Received a response error. Retrying.");
                    eppi eppiVar4 = eppiVar;
                    int iC = epph.c(eppiVar4.b);
                    if (iC == 0) {
                        throw null;
                    }
                    abou abouVar3 = abouVar;
                    abod abodVar = this.a;
                    cqbdVarC.A("requestType", epph.a(iC));
                    cqbdVarC.y("remainingRetries", 0);
                    cqbdVarC.s(exc);
                    return abodVar.c(abouVar3, eppiVar4, -1);
                }
            }, eoscVar);
        } catch (abpi e) {
            return eijx.d(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(abou abouVar, eppi eppiVar) {
        a(abouVar, eppiVar).k(auvh.b(), this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.b = Math.max(((Long) abmt.h.e()).longValue(), 500L);
        this.c = TimeUnit.MILLISECONDS;
    }
}
