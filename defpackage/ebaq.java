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
public final class ebaq implements eayv {
    private static final ekrg a = ekrg.c("com/google/android/libraries/privatetelemetry/mobalt/observations/CountObservationGenerator");
    private final ebbg b;
    private final ebbe c;
    private final ebat d;
    private final SecureRandom e;
    private final int f;
    private final int g;
    private final ejrp h;
    private final ejsi i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebaq(ebbg ebbgVar, ebbe ebbeVar, ebat ebatVar, SecureRandom secureRandom, int i, int i2, ejrp ejrpVar, ejsi ejsiVar) {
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
    /* JADX DEBUG: Multi-variable search result rejected for r25v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ce  */
    @Override // defpackage.eayv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ List a(int i, List list) {
        int i2;
        int iA;
        String str;
        ekik ekikVar;
        String str2;
        ekfw ekfwVar;
        Iterator it;
        ekik ekikVar2;
        long j;
        String str3;
        ekfw ekfwVar2;
        ekrg ekrgVar = a;
        String str4 = "com/google/android/libraries/privatetelemetry/mobalt/observations/CountObservationGenerator";
        String str5 = "generateObservations";
        String str6 = "CountObservationGenerator.java";
        ekrd ekrdVar = (ekrd) ((ekrd) ekrgVar.h()).h("com/google/android/libraries/privatetelemetry/mobalt/observations/CountObservationGenerator", "generateObservations", 65, "CountObservationGenerator.java");
        ejrp ejrpVar = this.h;
        int i3 = this.g;
        int i4 = this.f;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i4);
        Integer numValueOf3 = Integer.valueOf(i3);
        Integer numValueOf4 = Integer.valueOf(ejrpVar.b);
        ejsi ejsiVar = this.i;
        ekrdVar.K("Mobalt: generating observations for day index %s for report: %s-%s-%s-%s", numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(ejsiVar.f));
        ekik ekikVarB = this.c.b();
        int iB = ebau.b(ejrpVar.d) * ejsiVar.h;
        int i5 = ekgb.d;
        ekfw ekfwVar3 = new ekfw();
        Iterator it2 = list.iterator();
        int size = 0;
        while (true) {
            i2 = iB - 1;
            if (!it2.hasNext()) {
                break;
            }
            eayn eaynVar = (eayn) it2.next();
            if (ejsiVar.o.size() <= 0 || eaynVar.a().j.size() != 0) {
                ebaz ebazVar = (ebaz) ebba.a.createBuilder();
                int i6 = i3;
                ejrv ejrvVarB = b(i, eaynVar.a());
                ebazVar.copyOnWrite();
                int i7 = iB;
                ebba ebbaVar = (ebba) ebazVar.instance;
                ejrvVarB.getClass();
                ebbaVar.c = ejrvVarB;
                ebbaVar.b |= 1;
                ekgb ekgbVarB = eaynVar.b();
                String str7 = str4;
                String str8 = str5;
                if (ejsiVar.m > 0) {
                    long size2 = ekgbVarB.size();
                    long j2 = ejsiVar.m;
                    if (size2 > j2) {
                        ekgbVarB = ekgbVarB.subList(0, (int) j2);
                    }
                    int iA2 = ejse.a(ejsiVar.r);
                    if (iA2 == 0) {
                        iA2 = 1;
                    }
                    if (iA2 - 2 != 1) {
                        int iB2 = ebau.b(ejrpVar.d);
                        ekfw ekfwVar4 = new ekfw();
                        int size3 = ekgbVarB.size();
                        str2 = str7;
                        int i8 = 0;
                        while (i8 < size3) {
                            eayo eayoVar = (eayo) ekgbVarB.get(i8);
                            ekgb ekgbVar = ekgbVarB;
                            int iA3 = ebau.a(eayoVar.a(), ejrpVar);
                            ebaw ebawVar = (ebaw) eayoVar.b().orElseThrow();
                            int i9 = size3;
                            int i10 = i8;
                            long jLongValue = ebawVar.b == 1 ? ((Long) ebawVar.c).longValue() : 0L;
                            long j3 = ejsiVar.j;
                            if (jLongValue > j3) {
                                str3 = str6;
                                ekikVar2 = ekikVarB;
                                ekfwVar2 = ekfwVar3;
                                j = j3;
                            } else {
                                String str9 = str6;
                                ekikVar2 = ekikVarB;
                                j = ejsiVar.i;
                                if (jLongValue >= j) {
                                    j = jLongValue;
                                }
                                str3 = str9;
                                ekfwVar2 = ekfwVar3;
                            }
                            long j4 = ejsiVar.i;
                            Iterator it3 = it2;
                            int i11 = ejsiVar.h;
                            SecureRandom secureRandom = this.e;
                            double d = j4;
                            double d2 = (j - d) / ((j3 - d) / (i11 - 1));
                            double dFloor = Math.floor(d2);
                            ekfwVar4.h(Integer.valueOf(((((int) dFloor) + (secureRandom.nextDouble() > d2 - dFloor ? 0 : 1)) * iB2) + iA3));
                            i8 = i10 + 1;
                            size3 = i9;
                            ekgbVarB = ekgbVar;
                            ekfwVar3 = ekfwVar2;
                            str6 = str3;
                            ekikVarB = ekikVar2;
                            it2 = it3;
                        }
                        str = str6;
                        ekikVar = ekikVarB;
                        ekfwVar = ekfwVar3;
                        it = it2;
                        ebazVar.a(c(this.d.a(ekfwVar4.g(), i2, ejsiVar)));
                        size += ((ebba) ebazVar.instance).d.size();
                    } else {
                        ekgb ekgbVar2 = ekgbVarB;
                        str = str6;
                        ekikVar = ekikVarB;
                        str2 = str7;
                        ekfwVar = ekfwVar3;
                        it = it2;
                        final ejrd ejrdVar = (ejrd) ejrg.a.createBuilder();
                        Stream map = Collection.EL.stream(ekgbVar2).map(new Function() { // from class: ebao
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                eayo eayoVar2 = (eayo) obj;
                                ejre ejreVar = (ejre) ejrf.a.createBuilder();
                                ejreVar.a(((eaxl) eayoVar2.a()).a);
                                ebaw ebawVar2 = (ebaw) eayoVar2.b().orElseThrow();
                                long jLongValue2 = ebawVar2.b == 1 ? ((Long) ebawVar2.c).longValue() : 0L;
                                ejreVar.copyOnWrite();
                                ((ejrf) ejreVar.instance).c = jLongValue2;
                                return (ejrf) ejreVar.build();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        });
                        ejrdVar.getClass();
                        map.forEach(new Consumer() { // from class: ebap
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
                        SecureRandom secureRandom2 = this.e;
                        evqs evqsVarA = eayu.a(secureRandom2);
                        ejrqVar.copyOnWrite();
                        ((ejrr) ejrqVar.instance).d = evqsVarA;
                        ejrr ejrrVar2 = (ejrr) ejrqVar.build();
                        ebax ebaxVar = (ebax) ebay.a.createBuilder();
                        ebaxVar.copyOnWrite();
                        ebay ebayVar = (ebay) ebaxVar.instance;
                        ejrrVar2.getClass();
                        ebayVar.d = ejrrVar2;
                        ebayVar.b |= 1;
                        evqs evqsVarA2 = eayu.a(secureRandom2);
                        ebaxVar.copyOnWrite();
                        ((ebay) ebaxVar.instance).c = evqsVarA2;
                        ebazVar.b((ebay) ebaxVar.build());
                        size++;
                    }
                    ekfw ekfwVar5 = ekfwVar;
                    ekfwVar5.h((ebba) ebazVar.build());
                    ekfwVar3 = ekfwVar5;
                    str5 = str8;
                    i3 = i6;
                    iB = i7;
                    str4 = str2;
                    str6 = str;
                    ekikVarB = ekikVar;
                    it2 = it;
                }
            }
        }
        int i12 = i3;
        String str10 = str4;
        String str11 = str5;
        String str12 = str6;
        ekik ekikVar3 = ekikVarB;
        ekfw ekfwVar6 = ekfwVar3;
        if (list.isEmpty() && ((iA = ejse.a(ejsiVar.r)) == 0 || iA != 3)) {
            ejsu ejsuVarA = this.b.a(ejsiVar, ekikVar3);
            if (ejsiVar.o.size() == 0 || ejsuVarA.j.size() > 0) {
                ekgb ekgbVarA = this.d.a(ekoe.a, i2, ejsiVar);
                ebaz ebazVar2 = (ebaz) ebba.a.createBuilder();
                ejrv ejrvVarB2 = b(i, ejsuVarA);
                ebazVar2.copyOnWrite();
                ebba ebbaVar2 = (ebba) ebazVar2.instance;
                ejrvVarB2.getClass();
                ebbaVar2.c = ejrvVarB2;
                ebbaVar2.b |= 1;
                ebazVar2.a(c(ekgbVarA));
                ebba ebbaVar3 = (ebba) ebazVar2.build();
                size += ebbaVar3.d.size();
                ekfwVar6.h(ebbaVar3);
            }
        }
        ((ekrd) ((ekrd) ekrgVar.h()).h(str10, str11, 158, str12)).M("Mobalt: generated %s observations in %s observation batches for day index %s for report: %s-%s-%s-%s", Integer.valueOf(size), Integer.valueOf(((ekoe) ekfwVar6.g()).c), Integer.valueOf(i), Integer.valueOf(i4), Integer.valueOf(i12), Integer.valueOf(ejrpVar.b), Integer.valueOf(ejsiVar.f));
        return ekfwVar6.g();
    }
}
