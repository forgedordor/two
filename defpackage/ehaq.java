package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Instant;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehaq {
    public final diep a;
    public final egzo b;
    public final egpl c;
    public final Executor d;
    public egzn e;
    public final AtomicReference f = new AtomicReference(null);
    public egzt g;
    public egzs h;
    public egzw i;
    public final egpf j;
    public final egpf k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ehaq(egyi egyiVar, diep diepVar, egzo egzoVar, egpl egplVar, Executor executor) {
        egzv egzvVar = egzw.f;
        ejud ejudVar = ejud.a;
        this.i = new egye(0L, egzvVar, false, ejudVar, ejudVar);
        this.j = new egpf(2, new ejvr() { // from class: ehaf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ((egyu) obj).a.cancel(false);
                return null;
            }
        });
        this.k = new egpf(1, new ejvr() { // from class: ehag
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ((egyy) obj).c();
                return null;
            }
        });
        this.a = diepVar;
        this.b = egzoVar;
        this.c = egplVar;
        egyc egycVar = new egyc(egyiVar, egyiVar.c(), new egym(), 0L, 1, new egyd(egyiVar, Long.MIN_VALUE, new egxw(0L), new egxx(0L), 0, Instant.ofEpochMilli(Long.MIN_VALUE)));
        this.h = egycVar;
        this.g = egycVar.e;
        this.d = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(egyf egyfVar) {
        eieu eieuVarK = eiiy.k("BackgroundCallbacks.onBackgroundFetch");
        try {
            egyfVar.a();
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void g(egyf egyfVar) {
        eieu eieuVarK = eiiy.k("BackgroundCallbacks.onBackgroundFetchSucceeded");
        try {
            egyfVar.b();
            eieuVarK.close();
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static egzw j(egzw egzwVar, egyy egyyVar) {
        egzw egzwVarF;
        ejwi ejwiVarJ;
        ejwi ejwiVarJ2;
        egye egyeVar = (egye) egzwVar;
        ejwi ejwiVar = egyeVar.e;
        if (ejwiVar.g() && ejwiVar.c() == egyyVar) {
            ejwiVarJ2 = ejud.a;
            egzwVarF = egzwVar.f(egyyVar);
            ejwiVarJ = ejwiVarJ2;
        } else if (!ejwiVar.g()) {
            ejwi ejwiVar2 = egyeVar.d;
            if (ejwiVar2.g() && ejwiVar2.c() == egyyVar) {
                ejwiVarJ2 = ejwi.j(((egyy) ejwiVar2.c()).a().d());
                ejwiVarJ = ejud.a;
                egzwVarF = egzwVar.f((egyy) ejwiVar2.c());
            } else if (ejwiVar.g() && ((egyy) ejwiVar.c()).a().d().equals(egyyVar.a().d())) {
                ejwiVarJ2 = ejud.a;
                ejwiVarJ = ejwi.j(egyyVar);
                egzwVarF = egzwVar;
            } else {
                ejwi ejwiVarJ3 = ejwi.j(egyyVar.a().d());
                ejwi ejwiVar3 = egyeVar.d;
                egzwVarF = egzwVar.f(egyyVar);
                ejwiVarJ = ejwiVar3;
                ejwiVarJ2 = ejwiVarJ3;
            }
        }
        if (ejwiVarJ2.g()) {
            eieu eieuVarK = eiiy.k("SubscriptionCallbacks.onNewData");
            try {
                egov egovVarA = egow.a();
                try {
                    ((egye) egzwVar).b.b(egyyVar.a().d());
                    egovVarA.close();
                    eieuVarK.close();
                } finally {
                }
            } catch (Throwable th) {
                try {
                    eieuVarK.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (ejwiVarJ.g()) {
            ((egyy) ejwiVarJ.c()).c();
        }
        return egzwVarF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a() {
        egzn egznVar = this.e;
        if (egznVar != null) {
            this.b.e(((egyc) this.h).b, egznVar);
            this.e = null;
        }
        this.j.a();
        this.k.a();
        ejwi ejwiVar = ((egye) this.i).d;
        if (ejwiVar.g()) {
            ((egyy) ejwiVar.c()).c();
        }
        egye egyeVar = (egye) this.i;
        ejwi ejwiVar2 = egyeVar.e;
        if (!ejwiVar2.g() || ejwiVar2.equals(egyeVar.d)) {
            return;
        }
        ((egyy) ((egye) this.i).e.c()).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(egzt egztVar, egyy egyyVar) {
        ejwl.l(egyyVar.a().e());
        this.i = j(this.i, egyyVar);
        this.g = egztVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c() {
        egye egyeVar = (egye) this.i;
        this.i = new egye(egyeVar.a + 1, egzw.f, false, egyeVar.d, ejud.a);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void d(egzt egztVar) {
        eieu eieuVarK;
        ecem.c();
        egye egyeVar = (egye) this.i;
        if (!egyeVar.d.g()) {
            egzv egzvVar = egyeVar.b;
            eieuVarK = eiiy.k("SubscriptionCallbacks.onPending");
            try {
                egov egovVarA = egow.a();
                try {
                    egzvVar.hn();
                    egovVarA.close();
                    eieuVarK.close();
                } finally {
                }
            } finally {
            }
        } else if ((egyeVar.b instanceof egyf) && this.j.b()) {
            egzw egzwVar = this.i;
            if (!((egye) egzwVar).c) {
                egzw egzwVarG = egzwVar.g(true);
                this.i = egzwVarG;
                f((egyf) ((egye) egzwVarG).b);
            }
        }
        egyd egydVar = (egyd) egztVar;
        egyi egyiVar = egydVar.a;
        long j = egydVar.b;
        long j2 = ((egxw) egydVar.c).a;
        ejwl.m(j2 != Long.MAX_VALUE, "You've just overflowed a long. Consider upgrading to a BigDecimal, if this happens more than once.");
        final egyd egydVar2 = new egyd(egyiVar, j, new egxw(j2 + 1), egydVar.d, egydVar.e, egydVar.f);
        egyi egyiVar2 = egydVar2.a;
        eieuVarK = eiiy.k("DataSource fetchAndStoreData()");
        try {
            ListenableFuture listenableFutureB = egyiVar2.b();
            eieuVarK.b(listenableFutureB);
            final egyu egyuVar = new egyu(listenableFutureB);
            eieuVarK.close();
            this.j.d(egyuVar);
            egyuVar.a.b(eiid.k(new Runnable() { // from class: ehaj
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    final ehaq ehaqVar = this.a;
                    final egzt egztVar2 = egydVar2;
                    final egyu egyuVar2 = egyuVar;
                    ehaqVar.c.execute(new Runnable() { // from class: ehal
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            ehaq ehaqVar2 = ehaqVar;
                            egzt egztVar3 = egztVar2;
                            egpf egpfVar = ehaqVar2.j;
                            egyu egyuVar3 = egyuVar2;
                            if (egpfVar.c(egyuVar3)) {
                                ListenableFuture listenableFuture = egyuVar3.a;
                                if (listenableFuture.isCancelled()) {
                                    return;
                                }
                                ecem.c();
                                try {
                                    try {
                                        eork.q(listenableFuture);
                                        egyi egyiVar3 = ((egyd) egztVar3).a;
                                        if ((egyiVar3.c() instanceof egza) && egztVar3.h(ehaqVar2.g)) {
                                            egzo egzoVar = ehaqVar2.b;
                                            egzj egzjVar = (egzj) egzoVar;
                                            egzjVar.c(eork.i(null), egyiVar3.c(), egzm.a, ejud.a, ehaqVar2.c);
                                            return;
                                        }
                                        if (egztVar3.h(ehaqVar2.g)) {
                                            if (((egye) ehaqVar2.i).c && ehaqVar2.i()) {
                                                ejwl.m(((egye) ehaqVar2.i).d.g(), "Completed load, fetch is still open, and the callbacks didn't receive data. This is an impossible state.");
                                                ehaq.g((egyf) ((egye) ehaqVar2.i).b);
                                                ehaqVar2.i = ehaqVar2.i.g(false);
                                                return;
                                            }
                                            return;
                                        }
                                        ehaqVar2.e(egztVar3);
                                        egzo egzoVar2 = ehaqVar2.b;
                                        ListenableFuture listenableFutureI = eork.i(null);
                                        Object objC = egyiVar3.c();
                                        egzn egznVar = ehaqVar2.e;
                                        egzj egzjVar2 = (egzj) egzoVar2;
                                        egzjVar2.c(listenableFutureI, objC, egzm.a, ejwi.j(egznVar), ehaqVar2.c);
                                    } catch (ExecutionException e) {
                                        ehaqVar2.h(e.getCause());
                                    }
                                } catch (Throwable th) {
                                    ehaqVar2.d.execute(new Runnable() { // from class: ehak
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            throw th;
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            }), eoqg.a);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void e(egzt egztVar) {
        ecem.c();
        egyd egydVar = (egyd) egztVar;
        long j = ((egxx) egydVar.d).a;
        ejwl.m(j != Long.MAX_VALUE, "You've just overflowed a long. Consider upgrading to a BigDecimal, if this happens more than once.");
        final egyd egydVar2 = new egyd(egydVar.a, egydVar.b, egydVar.c, new egxx(j + 1), egydVar.e + 1, egydVar.f);
        egyi egyiVar = egydVar2.a;
        eieu eieuVarK = eiiy.k("DataSource loadData()");
        try {
            eopy eopyVarA = egyiVar.a();
            eieuVarK.a(eopyVarA);
            final egyy egyyVar = new egyy(eopyVarA);
            eieuVarK.close();
            this.k.d(egyyVar);
            egyyVar.b().b(eiid.k(new Runnable() { // from class: ehah
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    final ehaq ehaqVar = this.a;
                    final egzt egztVar2 = egydVar2;
                    final egyy egyyVar2 = egyyVar;
                    ehaqVar.c.execute(new Runnable() { // from class: ehai
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            ecem.c();
                            ehaq ehaqVar2 = ehaqVar;
                            egzt egztVar3 = egztVar2;
                            ejwl.m(!egztVar3.equals(ehaqVar2.g), "The same LoadTask was processed twice.");
                            egyy egyyVar3 = egyyVar2;
                            ejwl.l(egyyVar3.b().isDone());
                            if (ehaqVar2.k.c(egyyVar3)) {
                                try {
                                    if (egyyVar3.b().isCancelled()) {
                                        return;
                                    }
                                    try {
                                        if (egztVar3.h(ehaqVar2.g)) {
                                            egyyVar3.c();
                                        } else if (!egyyVar3.b().isCancelled()) {
                                            int iA = ((egyc) ehaqVar2.h).c.a(((egyd) egztVar3).f, egyyVar3.a(), !egztVar3.i()) - 1;
                                            if (iA == 0) {
                                                egyyVar3.c();
                                                if (egztVar3.i()) {
                                                    egyw egywVar = new egyw();
                                                    egywVar.addSuppressed(eiip.c());
                                                    ehaqVar2.h(egywVar);
                                                } else {
                                                    ehaqVar2.d(egztVar3);
                                                }
                                            } else if (iA != 1) {
                                                ehaqVar2.b(egztVar3, egyyVar3);
                                                if (egztVar3.i()) {
                                                    egyw egywVar2 = new egyw();
                                                    egywVar2.addSuppressed(eiip.c());
                                                    ehaqVar2.h(egywVar2);
                                                } else {
                                                    ehaqVar2.d(egztVar3);
                                                }
                                            } else {
                                                ehaqVar2.b(egztVar3, egyyVar3);
                                                if (((egye) ehaqVar2.i).c && ehaqVar2.i()) {
                                                    ejwl.m(((egye) ehaqVar2.i).d.g(), "Completed load, fetch is still open, and the callbacks didn't receive data. This is an impossible state.");
                                                    ehaq.g((egyf) ((egye) ehaqVar2.i).b);
                                                    ehaqVar2.i = ehaqVar2.i.g(false);
                                                }
                                            }
                                        }
                                        if (((egye) ehaqVar2.i).c && ehaqVar2.i()) {
                                            ejwl.m(((egye) ehaqVar2.i).d.g(), "Completed load, fetch is still open, and the callbacks didn't receive data. This is an impossible state.");
                                            ehaq.g((egyf) ((egye) ehaqVar2.i).b);
                                            ehaqVar2.i = ehaqVar2.i.g(false);
                                        }
                                    } catch (egzx e) {
                                        ehaqVar2.h(e.getCause());
                                    }
                                } catch (Throwable th) {
                                    ehaqVar2.d.execute(new Runnable() { // from class: eham
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() throws Throwable {
                                            throw th;
                                        }
                                    });
                                }
                            }
                        }
                    });
                }
            }), eoqg.a);
        } finally {
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, INVOKE] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Throwable th) {
        egye egyeVar = (egye) this.i;
        if (egyeVar.d.g()) {
            egzv egzvVar = egyeVar.b;
            if (egzvVar instanceof egzu) {
                egzu egzuVar = (egzu) egzvVar;
                eieu eieuVarK = eiiy.k("RefreshCallbacks.onRefreshError");
                try {
                    egzuVar.a();
                    eieuVarK.close();
                } catch (Throwable th2) {
                    try {
                        eieuVarK.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } else {
            egzv egzvVar2 = egyeVar.b;
            eieu eieuVarK2 = eiiy.k("SubscriptionCallbacks.onError");
            try {
                egov egovVarA = egow.a();
                try {
                    egzvVar2.a(th);
                    egovVarA.close();
                    eieuVarK2.close();
                } finally {
                }
            } catch (Throwable th4) {
                try {
                    eieuVarK2.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }
        if (((egye) this.i).c && i()) {
            egyf egyfVar = (egyf) ((egye) this.i).b;
            eieu eieuVarK3 = eiiy.k("BackgroundCallbacks.onBackgroundFetchError");
            try {
                egyfVar.c();
                eieuVarK3.close();
                this.i = this.i.g(false);
            } catch (Throwable th6) {
                try {
                    eieuVarK3.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
                throw th6;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        if (!(((egye) this.i).b instanceof egyf) || !this.j.b() || !this.k.b()) {
            return false;
        }
        ejwl.l(((egye) this.i).c);
        return true;
    }
}
