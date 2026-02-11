package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.io.Closeable;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ablu implements ablf {
    public final abka a;
    public final AtomicReference b = new AtomicReference(Optional.empty());
    final /* synthetic */ abmq c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ablu(abmq abmqVar, abka abkaVar) {
        this.c = abmqVar;
        this.a = abkaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ablf
    public final abmj a() {
        return abmj.CONNECTED;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ablf
    public final abmj b() {
        return abmj.CONNECTING;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ablf
    public final eiju c() {
        abmq abmqVar = this.c;
        abmqVar.g.b(abmqVar.j);
        eiju eijuVarE = e(3);
        ejvr ejvrVar = new ejvr() { // from class: ablr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                abmq abmqVar2 = this.a.c;
                Void r4 = (Void) obj;
                abmqVar2.g.k(abmqVar2.j);
                abmqVar2.e.c("Bugle.Satellite.DittoLoadSuccess.Count");
                return r4;
            }
        };
        eosc eoscVar = abmqVar.c;
        return eijuVarE.h(ejvrVar, eoscVar).e(Exception.class, new ejvr() { // from class: abls
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                abmq abmqVar2 = this.a.c;
                Exception exc = (Exception) obj;
                abmqVar2.g.e(abmqVar2.j);
                if (exc instanceof RuntimeException) {
                    throw ((RuntimeException) exc);
                }
                throw new IllegalStateException(exc);
            }
        }, eoscVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ablf
    public final void d() {
        ((Optional) this.b.getAndSet(Optional.empty())).ifPresent(new Consumer() { // from class: ablo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ablu abluVar = this.a;
                abmq abmqVar = abluVar.c;
                ((abpk) abmqVar.b.b()).b(abmqVar.i, (abto) obj);
                final abka abkaVar = abluVar.a;
                abkaVar.getClass();
                eijx.f(new Runnable() { // from class: abln
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        abkaVar.b();
                    }
                }, abmqVar.d).k(auvh.b(), abmqVar.c);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e(final int i) {
        if (i == 0) {
            throw new ablh();
        }
        Callable callable = new Callable() { // from class: ablt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a.a(ekoj.a);
            }
        };
        abmq abmqVar = this.c;
        eosc eoscVar = abmqVar.d;
        eiju eijuVarI = eijx.g(callable, eoscVar).i(new eooz() { // from class: abli
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r0v13, types: [abqh, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v4, types: [abqh, java.lang.Object] */
            @Override // defpackage.eooz
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final ListenableFuture a(Object obj) {
                final ablu abluVar;
                AtomicReference atomicReference;
                abpg abpgVar;
                abpg abpgVar2;
                eiju eijuVarJ;
                abto abtoVar = (abto) obj;
                Optional optionalEmpty = Optional.empty();
                Optional optionalOf = Optional.of(abtoVar);
                do {
                    abluVar = this.a;
                    atomicReference = abluVar.b;
                    if (atomicReference.compareAndSet(optionalEmpty, optionalOf)) {
                        break;
                    }
                } while (atomicReference.get() == optionalEmpty);
                ListenableFuture[] listenableFutureArr = new ListenableFuture[2];
                abtoVar.getClass();
                listenableFutureArr[0] = (ListenableFuture) abtoVar.a().map(new Function() { // from class: abtj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return ((abtd) obj2).d;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).orElseThrow(new Supplier() { // from class: ablp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new IllegalStateException();
                    }
                });
                abmq abmqVar2 = abluVar.c;
                ((Optional) abmqVar2.k.getAndSet(Optional.of(abtoVar))).ifPresent(new Consumer() { // from class: abll
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        abmq abmqVar3 = abluVar.c;
                        ((abpk) abmqVar3.b.b()).b(abmqVar3.i, (abto) obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                final abpk abpkVar = (abpk) abmqVar2.b.b();
                Map map = (Map) ((abpo) abmqVar2.h.b()).a.b();
                map.getClass();
                abpn abpnVar = new abpn(map);
                final abou abouVar = abmqVar2.i;
                if (abouVar == abou.AGNOSTIC) {
                    throw new IllegalStateException("Cannot connect a WebView with the agnostic host type");
                }
                synchronized (abpk.b) {
                    abpgVar = (abpg) abpkVar.i.get(abouVar);
                }
                if (abpgVar == null) {
                    abqj abqjVar = abpkVar.f;
                    final abqi abqiVarA = abqjVar.b().a(abtoVar, "sat_jsb_dittotobugle", new aboz(abpkVar, abouVar));
                    final abqi abqiVarA2 = abqjVar.b().a(abtoVar, "sat_jsb_bugletoditto", new abpj(abpkVar, abouVar));
                    final ejvr ejvrVar = new ejvr() { // from class: aboo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            final abpg abpgVar3 = (abpg) obj2;
                            final abpk abpkVar2 = abpkVar;
                            final abqi abqiVar = abqiVarA;
                            final abou abouVar2 = abouVar;
                            final abqi abqiVar2 = abqiVarA2;
                            return eijs.e(new eopk() { // from class: aboq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eopk
                                public final eopy a(eopt eoptVar) {
                                    abpk abpkVar3 = abpkVar2;
                                    eoptVar.a(eiid.i(new abov(abpkVar3, abouVar2, abpgVar3)), eoqg.a);
                                    abqg abqgVar = abqg.CONNECTED;
                                    abqi abqiVar3 = abqiVar;
                                    abof abofVar = new abof(abqiVar3);
                                    cqtx cqtxVar = abpkVar3.d;
                                    abqi abqiVar4 = abqiVar2;
                                    eopy eopyVar = eijs.c(eijx.b(cqtxVar.a(abqgVar, "Connecting incoming request channel", abofVar), cqtxVar.a(abqgVar, "Connecting outgoing request channel", new abof(abqiVar4))).h(new ejvr() { // from class: abom
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj3) {
                                            cqce cqceVar = abpk.a;
                                            return null;
                                        }
                                    }, abpkVar3.e)).a;
                                    abqiVar3.d();
                                    abqiVar4.d();
                                    return eopyVar;
                                }
                            }, abpkVar2.e).h();
                        }
                    };
                    final AtomicReference atomicReference2 = new AtomicReference(Optional.empty());
                    final ejxr ejxrVar = new ejxr() { // from class: abpb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            return (abpg) ((Optional) atomicReference2.get()).orElseThrow(new Supplier() { // from class: abpa
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    return new IllegalStateException();
                                }
                            });
                        }
                    };
                    atomicReference2.set(Optional.of(new abnp(abtoVar, abqiVarA, abqiVarA2, abpnVar, ejxx.a(new ejxr() { // from class: abpc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            return ejvrVar.apply(ejxrVar.get());
                        }
                    }), false, new ConcurrentHashMap())));
                    Object obj2 = ejxrVar.get();
                    final Consumer consumer = new Consumer() { // from class: abol
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            abpk abpkVar2 = abpkVar;
                            abou abouVar2 = abouVar;
                            if (abpkVar2.h(abouVar2)) {
                                abpkVar2.e(abouVar2);
                            }
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                            return Consumer$CC.$default$andThen(this, consumer2);
                        }
                    };
                    final abpg abpgVar3 = (abpg) obj2;
                    final cquc cqucVarC = abpgVar3.b().c("attachChannelToOpenCompleters", new cqtk() { // from class: abpd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.cqtk
                        public final eiju a(Object obj3) {
                            consumer.z(Boolean.valueOf(abpgVar3.h()));
                            return eijx.e(null);
                        }
                    });
                    final cquc cqucVarC2 = abpgVar3.c().c("attachChannelToOpenCompleters", new cqtk() { // from class: abpe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.cqtk
                        public final eiju a(Object obj3) {
                            consumer.z(Boolean.valueOf(abpgVar3.h()));
                            return eijx.e(null);
                        }
                    });
                    abpgVar3.f().put(eiid.i(new Closeable() { // from class: abpf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                            cqucVarC.a();
                            cqucVarC2.a();
                        }
                    }), true);
                    synchronized (abpk.b) {
                        Map map2 = abpkVar.i;
                        abpgVar2 = (abpg) map2.get(abouVar);
                        map2.put(abouVar, obj2);
                    }
                    if (abpgVar2 != null) {
                        try {
                            abpgVar2.close();
                        } catch (IOException e) {
                            abpk.a.o("Failed when closing a JsBridgeChannel", e);
                        }
                    }
                    eiju eijuVar = (eiju) abpgVar3.e().get();
                    ejvr ejvrVar2 = new ejvr() { // from class: abon
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj3) {
                            abpkVar.e(abouVar);
                            return true;
                        }
                    };
                    eosd eosdVar = abpkVar.e;
                    eijuVarJ = eijuVar.h(ejvrVar2, eosdVar).j(60000L, TimeUnit.MILLISECONDS, eosdVar);
                } else if (abpgVar.h() && abpgVar.d().equals(abtoVar)) {
                    if (abpgVar.g()) {
                        abpkVar.f(abouVar);
                    }
                    eijuVarJ = eijx.e(false);
                } else {
                    abpkVar.b(abouVar, abpgVar.d());
                    abqj abqjVar2 = abpkVar.f;
                    final abqi abqiVarA3 = abqjVar2.b().a(abtoVar, "sat_jsb_dittotobugle", new aboz(abpkVar, abouVar));
                    final abqi abqiVarA22 = abqjVar2.b().a(abtoVar, "sat_jsb_bugletoditto", new abpj(abpkVar, abouVar));
                    final ejvr ejvrVar3 = new ejvr() { // from class: aboo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj22) {
                            final abpg abpgVar32 = (abpg) obj22;
                            final abpk abpkVar2 = abpkVar;
                            final abqi abqiVar = abqiVarA3;
                            final abou abouVar2 = abouVar;
                            final abqi abqiVar2 = abqiVarA22;
                            return eijs.e(new eopk() { // from class: aboq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.eopk
                                public final eopy a(eopt eoptVar) {
                                    abpk abpkVar3 = abpkVar2;
                                    eoptVar.a(eiid.i(new abov(abpkVar3, abouVar2, abpgVar32)), eoqg.a);
                                    abqg abqgVar = abqg.CONNECTED;
                                    abqi abqiVar3 = abqiVar;
                                    abof abofVar = new abof(abqiVar3);
                                    cqtx cqtxVar = abpkVar3.d;
                                    abqi abqiVar4 = abqiVar2;
                                    eopy eopyVar = eijs.c(eijx.b(cqtxVar.a(abqgVar, "Connecting incoming request channel", abofVar), cqtxVar.a(abqgVar, "Connecting outgoing request channel", new abof(abqiVar4))).h(new ejvr() { // from class: abom
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.ejvr
                                        public final Object apply(Object obj3) {
                                            cqce cqceVar = abpk.a;
                                            return null;
                                        }
                                    }, abpkVar3.e)).a;
                                    abqiVar3.d();
                                    abqiVar4.d();
                                    return eopyVar;
                                }
                            }, abpkVar2.e).h();
                        }
                    };
                    final AtomicReference atomicReference22 = new AtomicReference(Optional.empty());
                    final ejxr ejxrVar2 = new ejxr() { // from class: abpb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            return (abpg) ((Optional) atomicReference22.get()).orElseThrow(new Supplier() { // from class: abpa
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    return new IllegalStateException();
                                }
                            });
                        }
                    };
                    atomicReference22.set(Optional.of(new abnp(abtoVar, abqiVarA3, abqiVarA22, abpnVar, ejxx.a(new ejxr() { // from class: abpc
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejxr
                        public final Object get() {
                            return ejvrVar3.apply(ejxrVar2.get());
                        }
                    }), false, new ConcurrentHashMap())));
                    Object obj22 = ejxrVar2.get();
                    final Consumer consumer2 = new Consumer() { // from class: abol
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj3) {
                            abpk abpkVar2 = abpkVar;
                            abou abouVar2 = abouVar;
                            if (abpkVar2.h(abouVar2)) {
                                abpkVar2.e(abouVar2);
                            }
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer22) {
                            return Consumer$CC.$default$andThen(this, consumer22);
                        }
                    };
                    final abpg abpgVar32 = (abpg) obj22;
                    final cquc cqucVarC3 = abpgVar32.b().c("attachChannelToOpenCompleters", new cqtk() { // from class: abpd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.cqtk
                        public final eiju a(Object obj3) {
                            consumer2.z(Boolean.valueOf(abpgVar32.h()));
                            return eijx.e(null);
                        }
                    });
                    final cquc cqucVarC22 = abpgVar32.c().c("attachChannelToOpenCompleters", new cqtk() { // from class: abpe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.cqtk
                        public final eiju a(Object obj3) {
                            consumer2.z(Boolean.valueOf(abpgVar32.h()));
                            return eijx.e(null);
                        }
                    });
                    abpgVar32.f().put(eiid.i(new Closeable() { // from class: abpf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.io.Closeable, java.lang.AutoCloseable
                        public final void close() {
                            cqucVarC3.a();
                            cqucVarC22.a();
                        }
                    }), true);
                    synchronized (abpk.b) {
                    }
                }
                eooz eoozVar = new eooz() { // from class: ablm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj3) {
                        Boolean bool = (Boolean) obj3;
                        bool.getClass();
                        if (!bool.booleanValue()) {
                            throw new IllegalStateException("JsBridgeManager did not create new channel");
                        }
                        ((eksl) ((eksl) abmq.a.h()).h("com/google/android/apps/messaging/dittosatellite/impl/JsBridgeDittoControllerV2$ConnectOperation", "createJsBridgeInternal", 590, "JsBridgeDittoControllerV2.java")).q("ConnectOperation establishing new connection");
                        return eijx.e(null);
                    }
                };
                eosc eoscVar2 = abluVar.c.c;
                listenableFutureArr[1] = eijuVarJ.i(eoozVar, eoscVar2);
                return eijx.m(listenableFutureArr).a(new Callable() { // from class: ablq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return null;
                    }
                }, eoscVar2);
            }
        }, eoscVar);
        eooz eoozVar = new eooz() { // from class: ablj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                abtc abtcVar = (abtc) obj;
                ((eksl) ((eksl) ((eksl) abmq.a.j()).g(abtcVar)).h("com/google/android/apps/messaging/dittosatellite/impl/JsBridgeDittoControllerV2$ConnectOperation", "startWebViewInternal", (char) 554, "JsBridgeDittoControllerV2.java")).q("WebView load failed.");
                ablu abluVar = this.a;
                abluVar.d();
                abtcVar.getClass();
                abluVar.c.e.e("Bugle.Satellite.DittoLoadFailure.LoadError", abtcVar.a.getErrorCode());
                return abluVar.e(i - 1);
            }
        };
        eosc eoscVar2 = abmqVar.c;
        return eijuVarI.f(abtc.class, eoozVar, eoscVar2).f(TimeoutException.class, new eooz() { // from class: ablk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                ((eksl) ((eksl) ((eksl) abmq.a.j()).g((TimeoutException) obj)).h("com/google/android/apps/messaging/dittosatellite/impl/JsBridgeDittoControllerV2$ConnectOperation", "startWebViewInternal", 566, "JsBridgeDittoControllerV2.java")).q("WebView connection timed out.");
                ablu abluVar = this.a;
                abluVar.d();
                abluVar.c.e.c("Bugle.Satellite.DittoLoadFailure.JsBridgeTimeoutError.Count");
                return abluVar.e(i - 1);
            }
        }, eoscVar2);
    }
}
