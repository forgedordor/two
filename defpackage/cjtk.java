package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cjtk {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/rcsdata/PhoneNumberInputUIPresenter");
    public static final cqce b = cqce.g("Bugle", "PhoneNumberInputUIPresenter");
    public final egzg c;
    public final egzg d;
    public final egyt e;
    public final cogw f;
    public final cqbm g;
    public final eosc h;
    public final eosc i;
    public final crqv j;
    public final egzh k;
    public final cmlb l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    private final cjxi q;
    private final eosc r;
    private final AtomicReference s = new AtomicReference(Optional.empty());
    public final AtomicBoolean p = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cjtk(cjxi cjxiVar, egzg egzgVar, egzg egzgVar2, egyt egytVar, cogw cogwVar, cqbm cqbmVar, eosc eoscVar, eosc eoscVar2, eosc eoscVar3, crqv crqvVar, egzh egzhVar, cmlb cmlbVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.q = cjxiVar;
        this.c = egzgVar;
        this.d = egzgVar2;
        this.e = egytVar;
        this.f = cogwVar;
        this.g = cqbmVar;
        this.r = eoscVar;
        this.h = eoscVar2;
        this.i = eoscVar3;
        this.j = crqvVar;
        this.k = egzhVar;
        this.l = cmlbVar;
        this.m = fcsuVar;
        this.n = fcsuVar2;
        this.o = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(final ekgb ekgbVar, final cjsa cjsaVar) {
        int iA = eonc.a(c(ekgbVar, new Predicate() { // from class: cjsn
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
            public final boolean test(Object obj) {
                int iB;
                cjsb cjsbVar = (cjsb) obj;
                long jLongValue = ((Long) cjtk.j(ekgbVar).orElse(0L)).longValue();
                int iB2 = cjrz.b(cjsbVar.c);
                if (iB2 == 0 || iB2 != 3) {
                    return false;
                }
                cjsa cjsaVarB = cjsa.b(cjsbVar.h);
                if (cjsaVarB == null) {
                    cjsaVarB = cjsa.UNRECOGNIZED;
                }
                if (!cjsaVar.equals(cjsaVarB) || (iB = cjrx.b(cjsbVar.d)) == 0 || iB != 4) {
                    return false;
                }
                evvp evvpVar = cjsbVar.e;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                return evxc.a(evvpVar) > jLongValue;
            }
        }));
        b.m(String.format("countImpressions: Counted %s impressions of %s UiVariant.", String.valueOf(iA), cjsaVar));
        return iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(ekgb ekgbVar) {
        int iA = eonc.a(c(ekgbVar, new cjte()));
        b.m(String.format("countRepromptNumber: Counted %s already completed PhoneNumberInput reprompts.", String.valueOf(iA)));
        return iA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static long c(ekgb ekgbVar, Predicate predicate) {
        return Collection.EL.stream(ekgbVar).filter(predicate).count();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional g(ekgb ekgbVar, Predicate predicate) {
        return Collection.EL.stream(ekgbVar).filter(predicate).max(Comparator.CC.comparing(new Function() { // from class: cjsx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                evvp evvpVar = ((cjsb) obj).e;
                return evvpVar == null ? evvp.a : evvpVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, new java.util.Comparator() { // from class: cjsy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                evvp evvpVar = evxc.a;
                return evxb.a((evvp) obj, (evvp) obj2);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional i(ekgb ekgbVar, Predicate predicate) {
        return g(ekgbVar, predicate).map(new Function() { // from class: cjse
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                evvp evvpVar = ((cjsb) obj).e;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                return Long.valueOf(evxc.a(evvpVar));
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional j(ekgb ekgbVar) {
        return i(ekgbVar, new cjte());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju d(final String str) {
        return this.q.d().h(new ejvr() { // from class: cjwb
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: V */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                String str2 = str;
                cjui cjuiVar = cjui.a;
                str2.getClass();
                evub evubVar = ((cjuu) obj).g;
                if (evubVar.containsKey(str2)) {
                    cjuiVar = (cjui) evubVar.get(str2);
                }
                return ekgb.n(cjuiVar.b);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju e() {
        return this.l.c().i(new eooz() { // from class: cjsr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                Stream map = Collection.EL.stream((Set) obj).map(new Function() { // from class: cjta
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        return dggo.a((dggn) obj2).a;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                final cjtk cjtkVar = this.a;
                Stream map2 = map.map(new Function() { // from class: cjtb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        cjtk cjtkVar2 = cjtkVar;
                        final String str = (String) obj2;
                        return cjtkVar2.f(str).h(new ejvr() { // from class: cjso
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj3) {
                                final String str2 = str;
                                return ((Optional) obj3).map(new Function() { // from class: cjtf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo536andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj4) {
                                        return new cjql(str2, (cjsa) obj4);
                                    }

                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                });
                            }
                        }, cjtkVar2.i);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                int i = ekgb.d;
                return eijx.i((ekgb) map2.collect(ekcv.a)).h(new ejvr() { // from class: cjtc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        Stream streamFilter = Collection.EL.stream((List) obj2).filter(new Predicate() { // from class: cjss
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
                            public final boolean test(Object obj3) {
                                return Objects.nonNull((Optional) obj3);
                            }
                        });
                        int i2 = ekgb.d;
                        return Collection.EL.stream((ekgb) streamFilter.collect(ekcv.a)).filter(new Predicate() { // from class: cjst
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
                            public final boolean test(Object obj3) {
                                return ((Optional) obj3).isPresent();
                            }
                        }).map(new Function() { // from class: cjsu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj3) {
                                return (cjtj) ((Optional) obj3).get();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }).findFirst();
                    }
                }, cjtkVar.i);
            }
        }, this.h);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju f(final String str) {
        return !this.p.get() ? eijx.e(Optional.empty()) : eiju.g(this.h.submit(eiid.l(new Callable() { // from class: cjsg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cjtk cjtkVar = this.a;
                dgid dgidVar = new dgid(((chza) cjtkVar.g.a()).v(new dggp(str)));
                boolean z = true;
                if (!dgidVar.a.equals(enwr.CARRIER_SETUP_PENDING) && (!((arui) cjtkVar.o.b()).a() || !dgidVar.b())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }))).i(new eooz() { // from class: cjsk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    ((ekrd) ((ekrd) cjtk.a.e()).h("com/google/android/apps/messaging/shared/rcsdata/PhoneNumberInputUIPresenter", "shouldPromptPhoneNumberInputUIFuture", 432, "PhoneNumberInputUIPresenter.java")).q("Not prompting PhoneNumberInputUI: RcsAvailability is not CARRIER_SETUP_PENDING");
                    return eijx.e(false);
                }
                final String str2 = str;
                final cjtk cjtkVar = this.a;
                return cjtkVar.d(str2).h(new ejvr() { // from class: cjsf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        cjtk cjtkVar2 = cjtkVar;
                        ekgb ekgbVar = (ekgb) obj2;
                        boolean z = false;
                        if (cjtkVar2.j.q("is_manual_msisdn_shown_or_dismissed", false) && cjtk.b(ekgbVar) == 0) {
                            cjtk.b.m("Not prompting PhoneNumberInputUI: User has already seen the legacy UI.");
                        } else if (ekgbVar.isEmpty()) {
                            cjtk.b.m(String.format("shouldPromptPhoneNumberInputUI: Returning defaultValue of %b, because there are no PhoneNumberInputUIEvents", false));
                        } else {
                            Optional optionalJ = cjtk.j(ekgbVar);
                            Optional optionalI = cjtk.i(ekgbVar, new Predicate() { // from class: cjsv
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
                                public final boolean test(Object obj3) {
                                    int iB;
                                    cjsb cjsbVar = (cjsb) obj3;
                                    int iB2 = cjrz.b(cjsbVar.c);
                                    return iB2 != 0 && iB2 == 3 && (iB = cjrx.b(cjsbVar.d)) != 0 && iB == 3;
                                }
                            });
                            if (optionalI.isEmpty()) {
                                cjtk.b.m("Not prompting PhoneNumberInputUI: PE has never requested it.");
                            } else if (optionalJ.isPresent() && ((Long) optionalJ.get()).longValue() > ((Long) optionalI.get()).longValue()) {
                                cjtk.b.m("Not prompting PhoneNumberInputUI: Already prompted for most recent request from PE.");
                            } else if (optionalJ.isPresent() && cjtkVar2.f.f().toEpochMilli() - ((Long) optionalJ.get()).longValue() <= Duration.ofSeconds(((Long) dfpi.t().a.J.a()).longValue()).toMillis()) {
                                cjtk.b.m("Not prompting PhoneNumberInputUI: Not enough duration since last prompt.");
                            } else if (cjtk.c(ekgbVar, new cjte()) >= ((cebq) cjtkVar2.n.b()).c(str2).z) {
                                cjtk.b.m("Not prompting PhoneNumberInputUI: Max number of remprompts.");
                            } else if (!"phone_number_ui_variant_promo_banner".equals(dfpi.w()) || dfpi.c() <= 0 || cjtk.a(ekgbVar, cjsa.PROMO_BANNER) < dfpi.c()) {
                                cjtk.b.m("Prompting PhoneNumberInputUI");
                                z = true;
                            } else {
                                cjtk.b.m("Not prompting PhoneNumberInputUI: Max number of banner impressions.");
                            }
                        }
                        return Boolean.valueOf(z);
                    }
                }, eoqg.a);
            }
        }, this.r).i(new eooz() { // from class: cjth
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    return eijx.e(Optional.empty());
                }
                String str2 = str;
                cjtk cjtkVar = this.a;
                return cjtkVar.d(str2).h(new ejvr() { // from class: cjsq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Code restructure failed: missing block: B:37:0x009f, code lost:
                    
                        if (r6 == 10) goto L41;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
                    @Override // defpackage.ejvr
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object apply(Object obj2) {
                        char c;
                        ekgb ekgbVar = (ekgb) obj2;
                        String strW = dfpi.w();
                        int iHashCode = strW.hashCode();
                        if (iHashCode != -1957840740) {
                            if (iHashCode != -694512988) {
                                c = (iHashCode == 755425503 && strW.equals("phone_number_ui_variant_input_bottomsheet")) ? (char) 1 : (char) 65535;
                            } else if (strW.equals("phone_number_ui_variant_promo_bottomsheet")) {
                                c = 0;
                            }
                        } else if (strW.equals("phone_number_ui_variant_promo_banner")) {
                            c = 2;
                        }
                        if (c == 0) {
                            if (cjtk.b(ekgbVar) == 0) {
                                cjtk.b.m("Decided input popup because initial prompt.");
                                return Optional.of(cjsa.INPUT_BOTTOMSHEET);
                            }
                            cjtk.b.m("Decided promo popup from experiment configuration.");
                            return Optional.of(cjsa.PROMO_BOTTOMSHEET);
                        }
                        if (c == 1) {
                            cjtk.b.m("Decided input popup from experiment configuration.");
                            return Optional.of(cjsa.INPUT_BOTTOMSHEET);
                        }
                        if (c != 2) {
                            cjtk.b.m("Decided input fullscreen from experiment configuration or default.");
                            return Optional.of(cjsa.INPUT_FULLSCREEN);
                        }
                        if (cjtk.b(ekgbVar) >= ((Integer) dfpi.t().a.aj.a()).intValue()) {
                            cjsa cjsaVar = cjsa.PROMO_BANNER;
                            Optional optionalG = cjtk.g(ekgbVar, new Predicate() { // from class: cjsh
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
                                public final boolean test(Object obj3) {
                                    cjsb cjsbVar = (cjsb) obj3;
                                    int iB = cjrz.b(cjsbVar.c);
                                    if (iB == 0 || iB != 3) {
                                        return false;
                                    }
                                    int i = cjsbVar.d;
                                    int iB2 = cjrx.b(i);
                                    if (iB2 != 0 && iB2 == 4) {
                                        return true;
                                    }
                                    int iB3 = cjrx.b(i);
                                    if (iB3 != 0 && iB3 == 10) {
                                        return true;
                                    }
                                    int iB4 = cjrx.b(i);
                                    return iB4 != 0 && iB4 == 9;
                                }
                            });
                            if (!optionalG.isEmpty()) {
                                cjsa cjsaVarB = cjsa.b(((cjsb) optionalG.get()).h);
                                if (cjsaVarB == null) {
                                    cjsaVarB = cjsa.UNRECOGNIZED;
                                }
                                if (cjsaVar.equals(cjsaVarB)) {
                                    int iB = cjrx.b(((cjsb) optionalG.get()).d);
                                    if (iB != 0) {
                                    }
                                }
                            }
                            cjtk.b.m("Decided promo banner from experiment configuration.");
                            return Optional.of(cjsaVar);
                        }
                        cjtk.b.m("Decided input popup because has not reached max, or user accepted promo.");
                        return Optional.of(cjsa.INPUT_BOTTOMSHEET);
                    }
                }, cjtkVar.i);
            }
        }, this.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional h() {
        return (Optional) this.s.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k() {
        this.s.set(Optional.empty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(String str) {
        this.s.set(Optional.of(str));
    }
}
