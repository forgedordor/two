package defpackage;

import android.text.TextUtils;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebgs implements ebid {
    public static final /* synthetic */ int c = 0;
    public final ebib b;
    private final List e;
    private final eosc f;
    private final fgwr g;
    private final fgzk h;
    private final ebia i;
    static final dfny a = dfnv.b("enable_dns_client_exception_logging");
    private static final eosc d = new eoqh();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebgs(Optional optional, List list, ebia ebiaVar, ebib ebibVar, eosc eoscVar, ebgz ebgzVar, Optional optional2, Optional optional3) {
        ebiaVar.getClass();
        this.i = ebiaVar;
        ebibVar.getClass();
        this.b = ebibVar;
        list.getClass();
        this.e = (List) Collection.EL.stream(list).map(new Function() { // from class: ebgo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ebhx) obj).d();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toList());
        eoscVar.getClass();
        this.f = eoscVar;
        this.g = ebgzVar.a;
        this.h = f(optional, list, optional2, optional3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fgzk d(Optional optional, ebhx ebhxVar) {
        try {
            final fgzu fgzuVar = new fgzu(ebhxVar.d());
            fgzuVar.a = new InetSocketAddress(fgzuVar.a.getAddress(), ebhxVar.a());
            fgzuVar.c = ebhxVar.b().equals(ebic.TCP);
            optional.ifPresent(new Consumer() { // from class: ebgp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fgzuVar.b = new InetSocketAddress((InetAddress) obj, 0);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return fgzuVar;
        } catch (UnknownHostException e) {
            throw new RuntimeException("unknown DNS server initializing AsyncDnsClient", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ListenableFuture e(String str, final Class cls) {
        int iA = ebif.a(cls);
        List list = this.e;
        if (list.isEmpty()) {
            int i = ekgb.d;
            return eork.i(ekoe.a);
        }
        if (TextUtils.isEmpty(str)) {
            dhja.q("Unable to lookup records for null target!", new Object[0]);
            int i2 = ekgb.d;
            return eork.i(ekoe.a);
        }
        dhja.k("Resolving %s using name servers: %s", str, new ejwc(",").b(list));
        final ebhy ebhyVarB = ebif.b(str, cls, (String[]) list.toArray(new String[0]));
        try {
            fgya fgyaVar = new fgya(str, iA);
            fgyaVar.c = this.g;
            fgyaVar.b = this.h;
            final ebip ebipVar = new ebip(fgyaVar);
            this.i.a(ebhyVarB);
            return this.f.submit(new Callable() { // from class: ebgq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ebip ebipVar2 = ebipVar;
                    ebhy ebhyVar = ebhyVarB;
                    ebgs ebgsVar = this.a;
                    List listB = ebipVar2.b(cls);
                    try {
                        ebgsVar.b.a(ebif.d(ebipVar2, ebhyVar, listB));
                        return listB;
                    } catch (RuntimeException e) {
                        dhja.i(e, "unexpected runtime exception handling resolve result", new Object[0]);
                        return listB;
                    }
                }
            });
        } catch (fhae e) {
            dhja.s(e, "Invalid %s lookup target: %s", fhag.a(iA), str);
            if (((Boolean) a.a()).booleanValue()) {
                this.b.a(ebif.c(ebhyVarB, e));
            }
            int i3 = ekgb.d;
            return eork.i(ekoe.a);
        } catch (ClassCastException e2) {
            if (((Boolean) a.a()).booleanValue()) {
                this.b.a(ebif.c(ebhyVarB, e2));
            }
            return eork.h(e2);
        } catch (ExceptionInInitializerError e3) {
            e = e3;
            dhja.s(e, "Device internal error creating the DNS client.", new Object[0]);
            if (((Boolean) a.a()).booleanValue()) {
                this.b.a(ebif.c(ebhyVarB, e));
            }
            int i4 = ekgb.d;
            return eork.i(ekoe.a);
        } catch (NoClassDefFoundError e4) {
            e = e4;
            dhja.s(e, "Device internal error creating the DNS client.", new Object[0]);
            if (((Boolean) a.a()).booleanValue()) {
            }
            int i42 = ekgb.d;
            return eork.i(ekoe.a);
        } catch (RuntimeException e5) {
            e = e5;
            dhja.s(e, "Device internal error creating the DNS client.", new Object[0]);
            if (((Boolean) a.a()).booleanValue()) {
            }
            int i422 = ekgb.d;
            return eork.i(ekoe.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static fgzk f(final Optional optional, List list, Optional optional2, Optional optional3) {
        try {
            final fgxk fgxkVar = new fgxk((fgzk[]) ((List) Collection.EL.stream(list).map(new Function() { // from class: ebgl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ebgs.d(optional, (ebhx) obj);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList())).toArray(new fgzk[0]));
            optional3.ifPresent(new Consumer() { // from class: ebgm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fgxkVar.b = ((Integer) obj).intValue();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            optional2.ifPresent(new Consumer() { // from class: ebgn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    fgxkVar.b(((Integer) obj).intValue());
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return fgxkVar;
        } catch (UnknownHostException e) {
            throw new ebgr(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebid
    public final ListenableFuture a(String str) {
        final ListenableFuture listenableFutureE = e(str, fgwi.class);
        final ListenableFuture listenableFutureE2 = e(str, fgwe.class);
        return eork.b(listenableFutureE, listenableFutureE2).a(new Callable() { // from class: ebgi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = ebgs.c;
                ArrayList arrayList = new ArrayList();
                arrayList.addAll((java.util.Collection) Collection.EL.stream((List) eork.q(listenableFutureE)).map(new Function() { // from class: ebgj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((fgwi) obj).e();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toList()));
                arrayList.addAll((java.util.Collection) Collection.EL.stream((List) eork.q(listenableFutureE2)).map(new Function() { // from class: ebgk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((fgwe) obj).e();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toList()));
                return arrayList;
            }
        }, d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebid
    public final ListenableFuture b(String str) {
        return e(str, fgyk.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebid
    public final ListenableFuture c(String str) {
        return e(str, fgzq.class);
    }
}
