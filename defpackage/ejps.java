package defpackage;

import j$.time.DayOfWeek;
import j$.time.LocalDateTime;
import j$.time.temporal.TemporalAdjusters;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ejps {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Integer b(Integer num, Integer num2, fdat fdatVar) {
        return (num == null || num2 == null || fdbq.f(num, num2)) ? num2 : (Integer) fdatVar.a(num, num2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Integer c(ejps ejpsVar, Integer num, Integer num2) {
        return b(num, num2, new ejph(ejpsVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int d(int i) throws ejpc {
        if (i > 24 || i < 0) {
            throw new ejpc("Number can not be interpreted as an hour");
        }
        return i < 10 ? i + 12 : i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Integer e(ezcl ezclVar, LocalDateTime localDateTime, fdap fdapVar, fdap fdapVar2, fdap fdapVar3) throws ejpc {
        Integer num = ((Boolean) fdapVar.invoke(ezclVar)).booleanValue() ? (Integer) fdapVar2.invoke(ezclVar) : null;
        if ((ezclVar.b & 128) != 0) {
            ezbz ezbzVar = ezclVar.k;
            if (ezbzVar == null) {
                ezbzVar = ezbz.a;
            }
            Integer num2 = (Integer) fdapVar3.invoke(localDateTime.plusDays(ezbzVar.b));
            if (num != null && !fdbq.f(num, num2)) {
                throw new ejpc("Found multiple units");
            }
            num = num2;
        }
        if ((ezclVar.b & 64) == 0) {
            return num;
        }
        ezbz ezbzVar2 = ezclVar.j;
        if (ezbzVar2 == null) {
            ezbzVar2 = ezbz.a;
        }
        DayOfWeek dayOfWeekOf = DayOfWeek.of(ezbzVar2.b);
        dayOfWeekOf.getClass();
        LocalDateTime localDateTimeF = localDateTime.f(TemporalAdjusters.next(dayOfWeekOf));
        Integer num3 = (Integer) fdapVar3.invoke(localDateTimeF != null ? localDateTimeF.minusDays(1L) : null);
        if (num == null || fdbq.f(num, num3)) {
            return num3;
        }
        throw new ejpc("Found multiple units");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional a(ejqg ejqgVar, LocalDateTime localDateTime) {
        ejpu ejpuVar;
        Integer num;
        Integer num2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        localDateTime.getClass();
        ekqg ekqgVarListIterator = ((ejpg) ejqgVar).b.values().listIterator();
        ekqgVarListIterator.getClass();
        Integer numValueOf4 = null;
        Integer numValueOf5 = null;
        Integer numValueOf6 = null;
        Integer numValueOf7 = null;
        Integer numValueOf8 = null;
        Integer numValueOf9 = null;
        while (ekqgVarListIterator.hasNext()) {
            ekqh it = ((ejmm) ekqgVarListIterator.next()).a().iterator();
            it.getClass();
            while (it.hasNext()) {
                ezds ezdsVar = (ezds) it.next();
                try {
                    ezdsVar.getClass();
                    int i = ezdsVar.c;
                    if (i == 15) {
                        numValueOf = Integer.valueOf(d(((ezhc) ezdsVar.d).b));
                    } else if (i == 14) {
                        ezcl ezclVar = (ezcl) ezdsVar.d;
                        ezclVar.getClass();
                        if ((ezclVar.b & 8) != 0) {
                            ezcc ezccVar = ezclVar.g;
                            if (ezccVar == null) {
                                ezccVar = ezcc.a;
                            }
                            numValueOf = Integer.valueOf(ezccVar.b);
                        } else {
                            numValueOf = null;
                        }
                    }
                    Integer numB = b(numValueOf9, numValueOf, new ejpr(this));
                    if (numB != null) {
                        numValueOf9 = Integer.valueOf(numB.intValue());
                    }
                    int i2 = ezdsVar.c;
                    if (i2 == 15) {
                        numValueOf2 = Integer.valueOf(((ezhc) ezdsVar.d).c);
                    } else if (i2 == 14) {
                        ezcl ezclVar2 = (ezcl) ezdsVar.d;
                        if ((ezclVar2.b & 16) != 0) {
                            ezce ezceVar = ezclVar2.h;
                            if (ezceVar == null) {
                                ezceVar = ezce.a;
                            }
                            numValueOf2 = Integer.valueOf(ezceVar.b);
                        } else {
                            numValueOf2 = null;
                        }
                    }
                    Integer numC = c(this, numValueOf4, numValueOf2);
                    if (numC != null) {
                        numValueOf4 = Integer.valueOf(numC.intValue());
                    }
                    if (ezdsVar.c == 14) {
                        ezcl ezclVar3 = (ezcl) ezdsVar.d;
                        if ((ezclVar3.b & 32) != 0) {
                            ezci ezciVar = ezclVar3.i;
                            if (ezciVar == null) {
                                ezciVar = ezci.a;
                            }
                            numValueOf3 = Integer.valueOf(ezciVar.b);
                        } else {
                            numValueOf3 = null;
                        }
                    }
                    Integer numC2 = c(this, numValueOf5, numValueOf3);
                    if (numC2 != null) {
                        numValueOf5 = Integer.valueOf(numC2.intValue());
                    }
                    if (ezdsVar.c == 14) {
                        ezcl ezclVar4 = (ezcl) ezdsVar.d;
                        ezclVar4.getClass();
                        Integer numC3 = c(this, numValueOf8, e(ezclVar4, localDateTime, ejpi.a, ejpj.a, ejpk.a));
                        if (numC3 != null) {
                            numValueOf8 = Integer.valueOf(numC3.intValue());
                        }
                        Integer numC4 = c(this, numValueOf7, e(ezclVar4, localDateTime, ejpl.a, ejpm.a, ejpn.a));
                        if (numC4 != null) {
                            numValueOf7 = Integer.valueOf(numC4.intValue());
                        }
                        Integer numC5 = c(this, numValueOf6, e(ezclVar4, localDateTime, ejpo.a, ejpp.a, ejpq.a));
                        if (numC5 != null) {
                            numValueOf6 = Integer.valueOf(numC5.intValue());
                        }
                    }
                } catch (ejpc unused) {
                    ejpuVar = null;
                }
            }
        }
        if (numValueOf4 == null) {
            numValueOf4 = 0;
        }
        Integer num3 = numValueOf4;
        if (numValueOf5 == null) {
            numValueOf5 = 0;
        }
        ejpuVar = new ejpu(numValueOf6, numValueOf7, numValueOf8, num3, numValueOf5, numValueOf9);
        if (ejpuVar == null) {
            return Optional.empty();
        }
        Integer num4 = ejpuVar.f;
        if (num4 == null || (num = ejpuVar.c) == null || (num2 = ejpuVar.b) == null) {
            return Optional.empty();
        }
        if (ejpuVar.a == null) {
            int year = localDateTime.getYear();
            LocalDateTime localDateTimeOf = LocalDateTime.of(year, num2.intValue() + 1, num.intValue(), Math.max(num4.intValue(), 0), Math.max(ejpuVar.d.intValue(), 0));
            localDateTimeOf.getClass();
            if (localDateTimeOf.isBefore(localDateTime)) {
                year++;
            }
            ejpuVar.a = Integer.valueOf(year);
        }
        eyay eyayVar = (eyay) eyaz.a.createBuilder();
        Integer num5 = ejpuVar.a;
        num5.getClass();
        int iIntValue = num5.intValue();
        eyayVar.copyOnWrite();
        ((eyaz) eyayVar.instance).b = iIntValue;
        int iIntValue2 = num2.intValue();
        eyayVar.copyOnWrite();
        ((eyaz) eyayVar.instance).c = iIntValue2;
        int iIntValue3 = num.intValue();
        eyayVar.copyOnWrite();
        ((eyaz) eyayVar.instance).d = iIntValue3;
        eybl eyblVar = (eybl) eybm.a.createBuilder();
        int iIntValue4 = num4.intValue();
        eyblVar.copyOnWrite();
        ((eybm) eyblVar.instance).b = iIntValue4;
        int iIntValue5 = ejpuVar.d.intValue();
        eyblVar.copyOnWrite();
        ((eybm) eyblVar.instance).c = iIntValue5;
        int iIntValue6 = ejpuVar.e.intValue();
        eyblVar.copyOnWrite();
        ((eybm) eyblVar.instance).d = iIntValue6;
        ezpy ezpyVar = (ezpy) ezpz.a.createBuilder();
        ezpyVar.copyOnWrite();
        ezpz ezpzVar = (ezpz) ezpyVar.instance;
        eyaz eyazVar = (eyaz) eyayVar.build();
        eyazVar.getClass();
        ezpzVar.c = eyazVar;
        ezpzVar.b |= 1;
        ezpyVar.copyOnWrite();
        ezpz ezpzVar2 = (ezpz) ezpyVar.instance;
        eybm eybmVar = (eybm) eyblVar.build();
        eybmVar.getClass();
        ezpzVar2.d = eybmVar;
        ezpzVar2.b |= 2;
        evsn evsnVarBuild = ezpyVar.build();
        evsnVarBuild.getClass();
        return Optional.ofNullable((ezpz) evsnVarBuild);
    }
}
