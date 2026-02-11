package defpackage;

import android.content.Context;
import android.net.Network;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebrc implements ebqx {
    private static final ekgb a = ekgb.u("8.8.8.8", "8.8.4.4", "2001:4860:4860:0:0:0:0:8888", "2001:4860:4860:0:0:0:0:8844");
    private final ebfl b;
    private final deym c;
    private final Context d;
    private final dhip e;
    private final boolean f;
    private final boolean g;
    private final ebhe h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebrc(Context context, deym deymVar, ebfl ebflVar, dhip dhipVar, ebhe ebheVar, boolean z, boolean z2) {
        this.d = context;
        this.c = deymVar;
        this.b = ebflVar;
        this.e = dhipVar;
        this.f = z;
        this.g = z2;
        this.h = ebheVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List c(ebid ebidVar, String str, ebmr ebmrVar, boolean z, String str2, int i) throws ebqz {
        ebnc ebnhVar;
        if (i > 0) {
            return ekgb.r(new ebmt(str2, str2, i, ebmrVar));
        }
        dhip dhipVar = this.e;
        dhja.l(dhipVar, "Discovering sip proxies for pcscf:[%s] over protocol:[%s]", str2, ebmrVar);
        if (this.f) {
            ebnhVar = new ebna(ebidVar, new ebms(((Boolean) dfog.o().a.e.a()).booleanValue() || z, this.g, ebmrVar, ejud.a));
        } else {
            ebnhVar = new ebnh(ebidVar, new ebms(false, this.g, ebmrVar, ejwi.j(dhipVar)));
        }
        List listB = ebnhVar.b(str2);
        listB.getClass();
        if (listB.isEmpty()) {
            dhja.h(dhipVar, "DNS lookup of %s failed! No results from discovery over %s network[%s]", str2, true != z ? "IPv6" : "IPv4", str);
            throw new ebqz(dhipVar.a);
        }
        dhja.k("SIP discovery results: %s", listB);
        return listB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean d(String str) {
        return eomh.a(str) instanceof Inet4Address;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x016a A[Catch: all -> 0x01fa, TRY_LEAVE, TryCatch #2 {all -> 0x01fa, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001d, B:11:0x0024, B:13:0x0042, B:15:0x0048, B:17:0x0081, B:19:0x00c2, B:21:0x00cb, B:23:0x00ea, B:25:0x0133, B:28:0x0154, B:32:0x0166, B:34:0x016a, B:40:0x0194, B:43:0x01aa, B:44:0x01ba, B:45:0x01c5, B:54:0x01fb, B:48:0x01ca, B:30:0x015e, B:24:0x0111, B:20:0x00c7, B:16:0x0065, B:12:0x0029, B:51:0x01f4, B:52:0x01f9), top: B:60:0x0003, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ca A[Catch: all -> 0x01fa, TRY_LEAVE, TryCatch #2 {all -> 0x01fa, blocks: (B:4:0x0003, B:6:0x0009, B:8:0x001d, B:11:0x0024, B:13:0x0042, B:15:0x0048, B:17:0x0081, B:19:0x00c2, B:21:0x00cb, B:23:0x00ea, B:25:0x0133, B:28:0x0154, B:32:0x0166, B:34:0x016a, B:40:0x0194, B:43:0x01aa, B:44:0x01ba, B:45:0x01c5, B:54:0x01fb, B:48:0x01ca, B:30:0x015e, B:24:0x0111, B:20:0x00c7, B:16:0x0065, B:12:0x0029, B:51:0x01f4, B:52:0x01f9), top: B:60:0x0003, inners: #1 }] */
    @Override // defpackage.ebqx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized ebqv a(ebmr ebmrVar, Network network, String str, String str2, List list, String str3, int i) throws Throwable {
        Object obj;
        ebid ebikVar;
        ebqv ebqvVarB;
        try {
            if (ebmrVar == ebmr.UDP) {
                throw new ebra();
            }
            if (((Boolean) dfpo.p().a.k.a()).booleanValue() || dfpo.x()) {
                obj = (List) Collection.EL.stream(a).map(new Function() { // from class: ebqy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return eomh.a((String) obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toList());
            } else {
                int i2 = ekgb.d;
                obj = ekoe.a;
            }
            ejwj ejwjVar = dfpo.x() ? new ejwj(obj, (List) Collection.EL.stream(list).map(new Function() { // from class: ebqy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return eomh.a((String) obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList())) : new ejwj((List) Collection.EL.stream(list).map(new Function() { // from class: ebqy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return eomh.a((String) obj2);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList()), obj);
            ebhe ebheVar = this.h;
            final InetAddress inetAddressA = eomh.a(str2);
            List list2 = (List) ejwjVar.a;
            List list3 = (List) ejwjVar.b;
            final ebhw ebhwVar = new ebhw(ebheVar.a);
            Collection.EL.stream(list3).forEach(new Consumer() { // from class: ebhm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    ebhwVar.e.add(new ebgt((InetAddress) obj2, ebhw.a(), ebhw.b()));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            List list4 = ebhwVar.e;
            list4.retainAll((java.util.Collection) Collection.EL.stream(list4).filter(new Predicate() { // from class: ebhp
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                /* renamed from: negate */
                public final /* synthetic */ Predicate mo538negate() {
                    return Predicate$CC.$default$negate(this);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    dhip dhipVar = ebhw.a;
                    return (inetAddressA instanceof Inet4Address) == (((ebhx) obj2).c() instanceof Inet4Address);
                }
            }).collect(Collectors.toList()));
            ebhwVar.i = ebheVar.b ? Optional.empty() : Optional.of(inetAddressA);
            Collection.EL.stream(list2).forEach(new Consumer() { // from class: ebhb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj2) {
                    ebhwVar.d.add(new ebgt((InetAddress) obj2, ebhw.a(), ebhw.b()));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            dhip dhipVar = ebhw.a;
            dhja.l(dhipVar, "DnsClient: building new DnsClient: %s", ebhwVar);
            ebid ebgsVar = ebhwVar.h ? new ebgs(ebhwVar.i, ebhwVar.d, ebhwVar.f, ebhwVar.g, ebhw.b, (ebgz) ebhwVar.l.orElse(new ebgz()), ebhwVar.j, ebhwVar.k) : new ebim((List) Collection.EL.stream(ebhwVar.d).map(new Function() { // from class: ebhn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    return ((ebhx) obj2).c();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList()), ebhwVar.f, ebhwVar.g);
            List list5 = (List) Collection.EL.stream(list4).map(new Function() { // from class: ebhk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    final ebhw ebhwVar2 = ebhwVar;
                    return new ebgs(ebhwVar2.i, ekgb.r((ebhx) obj2), new ebia() { // from class: ebha
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ebia
                        public final void a(ebhy ebhyVar) {
                            ebhwVar2.f.a(ebhy.f(ebhyVar));
                        }
                    }, new ebib() { // from class: ebhl
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ebib
                        public final void a(ebhz ebhzVar) {
                            ebgv ebgvVar = (ebgv) ebhzVar;
                            long j = ebgvVar.f;
                            Optional optional = ebgvVar.e;
                            Optional optional2 = ebgvVar.d;
                            List list6 = ebgvVar.c;
                            ebhwVar2.g.a(new ebgv(ebhy.f(ebgvVar.a), ebgvVar.b, list6, optional2, optional, j));
                        }
                    }, ebhw.b, (ebgz) ebhwVar2.l.orElse(new ebgz()), ebhwVar2.j, ebhwVar2.k);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(Collectors.toList());
            boolean zIsEmpty = list5.isEmpty();
            if (ebhwVar.h) {
                if (!zIsEmpty) {
                    ebikVar = new ebik(ebgsVar, list5);
                }
                if (!this.f) {
                    List listC = c(ebikVar, str, ebmrVar, d(str2), str3, i);
                    for (int i3 = 0; i3 < listC.size(); i3++) {
                        try {
                            ebnj ebnjVar = (ebnj) listC.get(i3);
                            ebnjVar.getClass();
                            try {
                                ebqvVarB = b(str3, ebnjVar, network, str2, ebmrVar);
                                ebqvVarB.h();
                                dhja.l(this.e, "SIP transport connected to discovery result[%s] from [%s]", ebnjVar, str2);
                            } catch (ebqu e) {
                                dhja.r(this.e, "Connection to discovery result[%s] failed with exception: %s", ebnjVar, e);
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                    throw new ebrb(this.e.a, listC);
                }
                ebnj ebnjVar2 = (ebnj) c(ebikVar, str, ebmrVar, d(str2), str3, i).get(0);
                ebnjVar2.getClass();
                ebqvVarB = b(str3, ebnjVar2, network, str2, ebmrVar);
                return ebqvVarB;
            }
            if (!zIsEmpty) {
                dhja.r(dhipVar, "DNS legacy client not supported with DNS fallback, ignoring fallback clients", new Object[0]);
            }
            ebikVar = ebgsVar;
            if (!this.f) {
            }
            return ebqvVarB;
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ebqv b(String str, ebnj ebnjVar, Network network, String str2, ebmr ebmrVar) {
        int iA = ebfo.a();
        Object[] objArr = {dhiz.IP_ADDRESS.c(str2), Integer.valueOf(iA)};
        dhip dhipVar = this.e;
        dhja.d(dhipVar, "Local IP address is %s:%d", objArr);
        str2.getClass();
        String strD = ebnjVar.d();
        strD.getClass();
        return new ebrf(this.d, network, str2, iA, strD, ebnjVar.a(), str, this.c, dhipVar, this.b, ebmrVar);
    }
}
