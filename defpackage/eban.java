package defpackage;

import j$.util.Collection;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eban implements eayv {
    private static final ekrg a = ekrg.c("com/google/android/libraries/privatetelemetry/mobalt/observations/AtLeastOnceObservationGenerator");
    private final ebbg b;
    private final ebbe c;
    private final ebat d;
    private final SecureRandom e;
    private final int f;
    private final int g;
    private final ejrp h;
    private final ejsi i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eban(ebbg ebbgVar, ebbe ebbeVar, ebat ebatVar, SecureRandom secureRandom, int i, int i2, ejrp ejrpVar, ejsi ejsiVar) {
        this.b = ebbgVar;
        this.c = ebbeVar;
        this.d = ebatVar;
        this.e = secureRandom;
        this.f = i;
        this.g = i2;
        this.h = ejrpVar;
        this.i = ejsiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ejrv b(int i, ejsu ejsuVar) {
        ejru ejruVar = (ejru) ejrv.a.createBuilder();
        ejruVar.copyOnWrite();
        ((ejrv) ejruVar.instance).c = this.f;
        ejruVar.copyOnWrite();
        ((ejrv) ejruVar.instance).d = this.g;
        int i2 = this.h.b;
        ejruVar.copyOnWrite();
        ((ejrv) ejruVar.instance).e = i2;
        int i3 = this.i.f;
        ejruVar.copyOnWrite();
        ((ejrv) ejruVar.instance).f = i3;
        ejruVar.copyOnWrite();
        ((ejrv) ejruVar.instance).g = i;
        ejruVar.copyOnWrite();
        ejrv ejrvVar = (ejrv) ejruVar.instance;
        ejsuVar.getClass();
        ejrvVar.h = ejsuVar;
        ejrvVar.b |= 1;
        return (ejrv) ejruVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v7, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    private final ekgb c(ekgb ekgbVar) {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        ekfw ekfwVar2 = new ekfw();
        for (int i2 = 0; i2 < ((ekoe) ekgbVar).c; i2++) {
            int iIntValue = ((Integer) ekgbVar.get(i2)).intValue();
            ejrq ejrqVar = (ejrq) ejrr.a.createBuilder();
            ejrw ejrwVar = (ejrw) ejrx.a.createBuilder();
            ejrwVar.copyOnWrite();
            ((ejrx) ejrwVar.instance).b = iIntValue;
            ejrx ejrxVar = (ejrx) ejrwVar.build();
            ejrqVar.copyOnWrite();
            ejrr ejrrVar = (ejrr) ejrqVar.instance;
            ejrxVar.getClass();
            ejrrVar.c = ejrxVar;
            ejrrVar.b = 13;
            evqs evqsVarA = eayu.a(this.e);
            ejrqVar.copyOnWrite();
            ((ejrr) ejrqVar.instance).d = evqsVarA;
            ekfwVar2.h((ejrr) ejrqVar.build());
        }
        ejrq ejrqVar2 = (ejrq) ejrr.a.createBuilder();
        ejsk ejskVar = ejsk.a;
        ejrqVar2.copyOnWrite();
        ejrr ejrrVar2 = (ejrr) ejrqVar2.instance;
        ejskVar.getClass();
        ejrrVar2.c = ejskVar;
        ejrrVar2.b = 10000;
        SecureRandom secureRandom = this.e;
        evqs evqsVarA2 = eayu.a(secureRandom);
        ejrqVar2.copyOnWrite();
        ((ejrr) ejrqVar2.instance).d = evqsVarA2;
        ekfwVar2.h((ejrr) ejrqVar2.build());
        ekgb ekgbVarG = ekfwVar2.g();
        int i3 = ((ekoe) ekgbVarG).c;
        int i4 = 0;
        boolean z = true;
        while (i4 < i3) {
            ejrr ejrrVar3 = (ejrr) ekgbVarG.get(i4);
            ebax ebaxVar = (ebax) ebay.a.createBuilder();
            ebaxVar.copyOnWrite();
            ebay ebayVar = (ebay) ebaxVar.instance;
            ejrrVar3.getClass();
            ebayVar.d = ejrrVar3;
            ebayVar.b |= 1;
            if (z) {
                evqs evqsVarA3 = eayu.a(secureRandom);
                ebaxVar.copyOnWrite();
                ((ebay) ebaxVar.instance).c = evqsVarA3;
            }
            ekfwVar.h((ebay) ebaxVar.build());
            i4++;
            z = false;
        }
        return ekfwVar.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r18v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x023d  */
    @Override // defpackage.eayv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ List a(int i, List list) {
        int size;
        int iA;
        ekrg ekrgVar = a;
        ekrd ekrdVar = (ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/libraries/privatetelemetry/mobalt/observations/AtLeastOnceObservationGenerator", "generateObservations", 73, "AtLeastOnceObservationGenerator.java");
        ejrp ejrpVar = this.h;
        int i2 = this.g;
        int i3 = this.f;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i3);
        Integer numValueOf3 = Integer.valueOf(i2);
        Integer numValueOf4 = Integer.valueOf(ejrpVar.b);
        ejsi ejsiVar = this.i;
        ekrdVar.K("Mobalt: generating observations for day index %s for report: %s-%s-%s-%s", numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(ejsiVar.f));
        ekik ekikVarB = this.c.b();
        int iB = ebau.b(ejrpVar.d) - 1;
        int i4 = ekgb.d;
        ekfw ekfwVar = new ekfw();
        Iterator it = list.iterator();
        int size2 = 0;
        while (it.hasNext()) {
            eayn eaynVar = (eayn) it.next();
            if (ejsiVar.o.size() <= 0 || eaynVar.a().j.size() != 0) {
                ebaz ebazVar = (ebaz) ebba.a.createBuilder();
                int i5 = i2;
                ejrv ejrvVarB = b(i, eaynVar.a());
                ebazVar.copyOnWrite();
                Iterator it2 = it;
                ebba ebbaVar = (ebba) ebazVar.instance;
                ejrvVarB.getClass();
                ebbaVar.c = ejrvVarB;
                ebbaVar.b |= 1;
                ekgb ekgbVarSubList = (ekgb) Collection.EL.stream(eaynVar.b()).map(new Function() { // from class: ebam
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return ((eayo) obj).a();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(ekcv.a);
                int i6 = size2;
                if (ejsiVar.m > 0) {
                    long size3 = ekgbVarSubList.size();
                    long j = ejsiVar.m;
                    if (size3 > j) {
                        ekgbVarSubList = ekgbVarSubList.subList(0, (int) j);
                    }
                    int iA2 = ejse.a(ejsiVar.r);
                    if (iA2 == 0) {
                        iA2 = 1;
                    }
                    if (iA2 - 2 != 1) {
                        ekfw ekfwVar2 = new ekfw();
                        int size4 = ekgbVarSubList.size();
                        int i7 = 0;
                        while (i7 < size4) {
                            ekfwVar2.h(Integer.valueOf(ebau.a((eayr) ekgbVarSubList.get(i7), ejrpVar)));
                            i7++;
                            ekgbVarSubList = ekgbVarSubList;
                        }
                        ebazVar.a(c(this.d.a(ekfwVar2.g(), iB, ejsiVar)));
                        size2 = i6 + ((ebba) ebazVar.instance).d.size();
                    } else {
                        ekgb ekgbVar = ekgbVarSubList;
                        final ejrd ejrdVar = (ejrd) ejrg.a.createBuilder();
                        Stream map = Collection.EL.stream(ekgbVar).map(new Function() { // from class: ebak
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                ejre ejreVar = (ejre) ejrf.a.createBuilder();
                                ejreVar.a(((eayr) obj).a());
                                ejreVar.copyOnWrite();
                                ((ejrf) ejreVar.instance).c = 1L;
                                return (ejrf) ejreVar.build();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        ejrdVar.getClass();
                        map.forEach(new Consumer() { // from class: ebal
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj) {
                                ejrdVar.a((ejrf) obj);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        ejrq ejrqVar = (ejrq) ejrr.a.createBuilder();
                        ejrqVar.copyOnWrite();
                        ejrr ejrrVar = (ejrr) ejrqVar.instance;
                        ejrg ejrgVar = (ejrg) ejrdVar.build();
                        ejrgVar.getClass();
                        ejrrVar.c = ejrgVar;
                        ejrrVar.b = 10;
                        SecureRandom secureRandom = this.e;
                        evqs evqsVarA = eayu.a(secureRandom);
                        ejrqVar.copyOnWrite();
                        ((ejrr) ejrqVar.instance).d = evqsVarA;
                        ejrr ejrrVar2 = (ejrr) ejrqVar.build();
                        ebax ebaxVar = (ebax) ebay.a.createBuilder();
                        ebaxVar.copyOnWrite();
                        ebay ebayVar = (ebay) ebaxVar.instance;
                        ejrrVar2.getClass();
                        ebayVar.d = ejrrVar2;
                        ebayVar.b |= 1;
                        evqs evqsVarA2 = eayu.a(secureRandom);
                        ebaxVar.copyOnWrite();
                        ((ebay) ebaxVar.instance).c = evqsVarA2;
                        ebazVar.b((ebay) ebaxVar.build());
                        size2 = i6 + 1;
                    }
                    ekfwVar.h((ebba) ebazVar.build());
                    i2 = i5;
                    it = it2;
                }
            }
        }
        int i8 = i2;
        int i9 = size2;
        if (!list.isEmpty() || ((iA = ejse.a(ejsiVar.r)) != 0 && iA == 3)) {
            size = i9;
        } else {
            ejsu ejsuVarA = this.b.a(ejsiVar, ekikVarB);
            if (ejsiVar.o.size() == 0 || ejsuVarA.j.size() > 0) {
                ekgb ekgbVarA = this.d.a(ekoe.a, iB, ejsiVar);
                ebaz ebazVar2 = (ebaz) ebba.a.createBuilder();
                ejrv ejrvVarB2 = b(i, ejsuVarA);
                ebazVar2.copyOnWrite();
                ebba ebbaVar2 = (ebba) ebazVar2.instance;
                ejrvVarB2.getClass();
                ebbaVar2.c = ejrvVarB2;
                ebbaVar2.b |= 1;
                ebazVar2.a(c(ekgbVarA));
                ebba ebbaVar3 = (ebba) ebazVar2.build();
                size = i9 + ebbaVar3.d.size();
                ekfwVar.h(ebbaVar3);
            }
        }
        ((ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/libraries/privatetelemetry/mobalt/observations/AtLeastOnceObservationGenerator", "generateObservations", 141, "AtLeastOnceObservationGenerator.java")).M("Mobalt: generated %s observations in %s observation batches for day index %s for report: %s-%s-%s-%s", Integer.valueOf(size), Integer.valueOf(((ekoe) ekfwVar.g()).c), Integer.valueOf(i), Integer.valueOf(i3), Integer.valueOf(i8), Integer.valueOf(ejrpVar.b), Integer.valueOf(ejsiVar.f));
        return ekfwVar.g();
    }
}
