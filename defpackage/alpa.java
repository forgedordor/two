package defpackage;

import android.content.Context;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.concurrent.ThreadLocalRandom;
import j$.util.function.Function$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class alpa implements alfq {
    public static final eksp a = eksp.c("Bugle");
    public final Context b;
    public final eygg c;
    public final eygg d;
    public final eygg e;
    public final eygg f;
    public final eygg g;
    private final eygg h;
    private final eygg i;
    private final eygg j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public alpa(Context context, eygg eyggVar, eygg eyggVar2, eygg eyggVar3, eygg eyggVar4, eygg eyggVar5, eygg eyggVar6, eygg eyggVar7, eygg eyggVar8) {
        this.b = context;
        this.h = eyggVar;
        this.c = eyggVar2;
        this.d = eyggVar3;
        this.e = eyggVar4;
        this.i = eyggVar5;
        this.f = eyggVar6;
        this.g = eyggVar7;
        this.j = eyggVar8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static esvh o(awch awchVar, crnc crncVar) {
        return new esvh(esvg.CONFIRMED_UPLOAD_SAFE_USER_DATA, s(awchVar, crncVar != null ? crncVar.toString() : null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static esvh p(final awch awchVar, ekgb ekgbVar) {
        Stream map = Collection.EL.stream(ekgbVar).map(new Function() { // from class: aloc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = alpa.a;
                return alpa.s(awchVar, ((crnc) obj).toString());
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        int i = ekgb.d;
        return new esvh(esvg.CONFIRMED_UPLOAD_SAFE_USER_DATA, ((ekgb) map.collect(ekcv.a)).toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static esvh q(awch awchVar, String str) {
        return new esvh(esvg.CONFIRMED_UPLOAD_SAFE_USER_DATA, ((avog) awchVar.a(String.valueOf(str))).b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static esvh r(awch awchVar, String str) {
        return new esvh(esvg.CONFIRMED_UPLOAD_SAFE_USER_DATA, s(awchVar, str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String s(awch awchVar, String str) {
        return str == null ? "null" : crpq.a(str) ? "AUTO" : awchVar.c(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm a(final String str) {
        return l(this.h.b().a(str), new ejxr() { // from class: alot
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().a(str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm b(final aubq aubqVar) {
        return l(this.h.b().b(aubqVar), new ejxr() { // from class: aloe
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().b(aubqVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm c(final String str, final ejxr ejxrVar) {
        return l(this.h.b().c(str, ejxrVar), new ejxr() { // from class: alow
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().c(str, ejxrVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm d(final dggk dggkVar) {
        return l(this.h.b().d(dggkVar), new ejxr() { // from class: alol
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().d(dggkVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r1v0, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm e(final String str, final String str2, final String str3, final boolean z, final String str4, final ejxr ejxrVar) {
        return l(this.h.b().e(str, str2, str3, z, str4, ejxrVar), new ejxr() { // from class: aloy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r1v0, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().e(str, str2, str3, z, str4, ejxrVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm f() {
        return l(this.h.b().f(), new ejxr() { // from class: alox
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().f();
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm g(final alqm alqmVar, final ejxr ejxrVar) {
        return l(this.h.b().g(alqmVar, ejxrVar), new ejxr() { // from class: alor
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().g(alqmVar, ejxrVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm h(final alqm alqmVar, final String str) {
        return l(this.h.b().h(alqmVar, str), new ejxr() { // from class: alos
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().h(alqmVar, str);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm i(final alqm alqmVar, final boolean z) {
        return l(this.h.b().i(alqmVar, z), new ejxr() { // from class: alof
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().i(alqmVar, z);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm j(final alqm alqmVar, final int i) {
        return l(this.h.b().j(alqmVar, i), new ejxr() { // from class: alob
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().j(alqmVar, i);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r0v1, types: [alfq, java.lang.Object] */
    @Override // defpackage.alfq
    public final alqm k(final alqm alqmVar) {
        return l(this.h.b().k(alqmVar), new ejxr() { // from class: alod
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Type inference failed for: r0v2, types: [alfq, java.lang.Object] */
            @Override // defpackage.ejxr
            public final Object get() {
                return this.a.c.b().k(alqmVar);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final alqm l(alqm alqmVar, ejxr ejxrVar) {
        ejxr ejxrVarA = ejxx.a(ejxrVar);
        aloz alozVar = new aloz();
        return ((alql) this.j.b()).c(n("local", new Function() { // from class: alog
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).j();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("raw", new Function() { // from class: aloh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).n();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("international", new Function() { // from class: aloi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = alpa.a;
                return ((alqm) obj).c();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("legacy_normalized", new Function() { // from class: aloj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = alpa.a;
                String strL = ((alqm) obj).l();
                strL.getClass();
                return strL;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("comparable", new Function() { // from class: alok
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = alpa.a;
                return ((alqm) obj).o();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("rcsIdentifier", new Function() { // from class: alom
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).e();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("display", new Function() { // from class: alon
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                eksp ekspVar = alpa.a;
                return ((alqm) obj).F();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, new Function() { // from class: aloo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).a();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("callCode", new Function() { // from class: alop
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).f();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar), n("regionCode", new Function() { // from class: aloq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((alqm) obj).g();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }, alqmVar, ejxrVarA, alozVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final crnc m(String str) {
        return (str == null || str.length() != 2) ? new crnc(0) : new crnc(((ephj) this.i.b()).a(str.toUpperCase(Locale.US)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ejxr n(final String str, final Function function, final alqm alqmVar, final ejxr ejxrVar, final Throwable th) {
        return ejxx.a(new ejxr() { // from class: aloa
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                Function function2 = function;
                alqm alqmVar2 = alqmVar;
                Object objApply = function2.apply(alqmVar2);
                Double d = (Double) dfog.o().a.ad.a();
                double dDoubleValue = d.doubleValue();
                if (dDoubleValue < 1.0d) {
                    if (dDoubleValue <= 0.0d) {
                        ((eksl) alpa.a.o().h("com/google/android/apps/messaging/shared/api/messaging/identity/CsMessagingIdentityFactoryV2ShadowImpl", "shouldDoShadowAnalysis", 269, "CsMessagingIdentityFactoryV2ShadowImpl.java")).q("CsMessagingIdentityFactoryV2ShadowImpl not logging because ratio=0%");
                        return objApply;
                    }
                    if (ThreadLocalRandom.current().nextDouble() >= dDoubleValue) {
                        ((eksl) alpa.a.o().h("com/google/android/apps/messaging/shared/api/messaging/identity/CsMessagingIdentityFactoryV2ShadowImpl", "shouldDoShadowAnalysis", 276, "CsMessagingIdentityFactoryV2ShadowImpl.java")).t("CsMessagingIdentityFactoryV2ShadowImpl not logging (ratio=%s%%)", d);
                        return objApply;
                    }
                }
                alqm alqmVar3 = (alqm) ejxrVar.get();
                Object objApply2 = function2.apply(alqmVar3);
                if (Objects.equals(objApply, objApply2)) {
                    ((eksl) alpa.a.o().h("com/google/android/apps/messaging/shared/api/messaging/identity/CsMessagingIdentityFactoryV2ShadowImpl", "shadowGet", 253, "CsMessagingIdentityFactoryV2ShadowImpl.java")).t("CsMessagingIdentityFactoryV2ShadowImpl not logging because both returned %s", objApply);
                    return objApply;
                }
                final alpa alpaVar = this.a;
                String strValueOf = String.valueOf(objApply);
                String strValueOf2 = String.valueOf(objApply2);
                awch awchVarA = ((awci) alpaVar.d.b()).a();
                List listM = ((crny) alpaVar.e.b()).m();
                Stream map = Collection.EL.stream(listM).map(new Function() { // from class: alou
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function3) {
                        return Function$CC.$default$andThen(this, function3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return alpaVar.m(((crof) obj).p());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function3) {
                        return Function$CC.$default$compose(this, function3);
                    }
                });
                int i = ekgb.d;
                Collector collector = ekcv.a;
                ekgb ekgbVar = (ekgb) map.collect(collector);
                ekgb ekgbVar2 = (ekgb) Collection.EL.stream(listM).map(new Function() { // from class: alov
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function3) {
                        return Function$CC.$default$andThen(this, function3);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return alpaVar.m(((crof) obj).s());
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function3) {
                        return Function$CC.$default$compose(this, function3);
                    }
                }).collect(collector);
                Locale localeC = craf.c(alpaVar.b);
                String upperCase = localeC != null ? localeC.getCountry().toUpperCase(localeC) : "";
                Throwable th2 = th;
                String str2 = str;
                String strB = ((crnb) alpaVar.f.b()).b();
                crnc crncVarM = alpaVar.m(((crmx) alpaVar.g.b()).r());
                eksl ekslVar = (eksl) alpa.a.j();
                ekslVar.V(2, TimeUnit.SECONDS);
                eksl ekslVar2 = (eksl) ekslVar.g(th2);
                ekslVar2.Z(eksk.SMALL);
                eksl ekslVar3 = (eksl) ekslVar2.h("com/google/android/apps/messaging/shared/api/messaging/identity/CsMessagingIdentityFactoryV2ShadowImpl", "logMiDifference", 313, "CsMessagingIdentityFactoryV2ShadowImpl.java");
                esvg esvgVar = esvg.CONFIRMED_UPLOAD_SAFE_USER_DATA;
                ekslVar3.O("MessagingIdentityV2#%s has different result than MessagingIdentityV1: v2{getter=[%s], raw=[%s], local=[%s], country=[%s], type=[%s]}.  v1{getter=[%s], raw=[%s], local=[%s], country=[%s], type=[%s]}.  localeCountryCode=[%s], networkCountryCodeDeprecated=[%s], simCountryCodes=[%s], networkCountryCodes=[%s], settingsCountryCode=[%s]", new esvh(esvgVar, str2), alpa.q(awchVarA, strValueOf2), alpa.q(awchVarA, alqmVar3.n()), alpa.q(awchVarA, alqmVar3.j()), alpa.o(awchVarA, (crnc) alqmVar3.f().orElse(null)), new esvh(esvgVar, alqmVar3.a().name()), alpa.q(awchVarA, strValueOf), alpa.q(awchVarA, alqmVar2.n()), alpa.q(awchVarA, alqmVar2.j()), alpa.o(awchVarA, (crnc) alqmVar2.f().orElse(null)), new esvh(esvgVar, alqmVar2.a().name()), alpa.r(awchVarA, upperCase), alpa.r(awchVarA, strB), alpa.p(awchVarA, ekgbVar2), alpa.p(awchVarA, ekgbVar), alpa.o(awchVarA, crncVarM));
                return objApply;
            }
        });
    }
}
