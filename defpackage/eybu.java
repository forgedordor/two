package defpackage;

import j$.time.Duration;
import j$.time.LocalDateTime;
import j$.time.ZoneId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class eybu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocalDateTime a(eybc eybcVar) {
        int i;
        int i2;
        int i3;
        boolean zC;
        eybm eybmVar;
        boolean z;
        int iOrdinal;
        int i4;
        int i5;
        int i6;
        ejwl.b(eybb.a(eybcVar.b).equals(eybb.TIMEOFFSET_NOT_SET), "Time zone and offset must not be set in a LocalDateTime.");
        Duration duration = eybp.a;
        eyay eyayVar = (eyay) eyaz.a.createBuilder();
        int i7 = eybcVar.d;
        eyayVar.copyOnWrite();
        ((eyaz) eyayVar.instance).b = i7;
        int i8 = eybcVar.e;
        eyayVar.copyOnWrite();
        ((eyaz) eyayVar.instance).c = i8;
        int i9 = eybcVar.f;
        eyayVar.copyOnWrite();
        ((eyaz) eyayVar.instance).d = i9;
        eyaz eyazVar = (eyaz) eyayVar.build();
        ejwl.j(eybcVar.e > 0 && eybcVar.f > 0, "Date must include month and day (year = %s, month = %s, day = %s)", Integer.valueOf(eybcVar.d), Integer.valueOf(eybcVar.e), Integer.valueOf(eybcVar.f));
        int i10 = eybt.a;
        int i11 = eyazVar.b;
        int i12 = eyazVar.c;
        int i13 = eyazVar.d;
        if (i11 == 0 || i12 != 0) {
            i = i12;
        } else {
            if (i13 == 0) {
                i2 = 5;
                i3 = i2 - 1;
                if (i3 == 0) {
                    zC = false;
                } else if (i3 == 1) {
                    boolean z2 = i11 % 4 == 0 && (i11 % 100 != 0 || i11 % 400 == 0);
                    if (!eybt.c(i11) || !eybt.b(i12) || !eybt.a(i13, i12, z2)) {
                    }
                } else if (i3 != 2) {
                    if (i3 != 3) {
                        zC = eybt.c(i11);
                    } else if (eybt.c(i11) && eybt.b(i12)) {
                        zC = true;
                    }
                } else if (!eybt.b(i12) || !eybt.a(i13, i12, true)) {
                }
                ejwl.j(zC, "Date is invalid. See type/date.proto definition for valid values. Year (%s) must be [1-9999], or 0 if specifying a month and day without a year. Month (%s) must be [1-12], or 0 if specifying a year without a month and day. Day (%s) must be [1-31] and valid for the year and month specified, or 0 if specifying a year or year and month without a day.", Integer.valueOf(eyazVar.b), Integer.valueOf(eyazVar.c), Integer.valueOf(eyazVar.d));
                eybl eyblVar = (eybl) eybm.a.createBuilder();
                int i14 = eybcVar.g;
                eyblVar.copyOnWrite();
                ((eybm) eyblVar.instance).b = i14;
                int i15 = eybcVar.h;
                eyblVar.copyOnWrite();
                ((eybm) eyblVar.instance).c = i15;
                int i16 = eybcVar.i;
                eyblVar.copyOnWrite();
                ((eybm) eyblVar.instance).d = i16;
                int i17 = eybcVar.j;
                eyblVar.copyOnWrite();
                ((eybm) eyblVar.instance).e = i17;
                eybmVar = (eybm) eyblVar.build();
                if (!eybmVar.equals(eybp.b) || eybmVar.d == 60) {
                    z = false;
                } else {
                    int i18 = eybz.a;
                    int i19 = eybmVar.b;
                    boolean z3 = i19 >= 0 && i19 <= 23 && (i4 = eybmVar.c) >= 0 && i4 <= 59 && (i5 = eybmVar.d) >= 0 && i5 <= 59 && (i6 = eybmVar.e) >= 0 && i6 <= 999999999;
                    z = false;
                    Object[] objArr = {23, 59, 59, 999999999, Integer.valueOf(eybmVar.b), Integer.valueOf(eybmVar.c), Integer.valueOf(eybmVar.d), Integer.valueOf(eybmVar.e)};
                    if (!z3) {
                        throw new IllegalArgumentException(ejxq.a("Proto TimeOfDay argument is invalid. The class required: 0 <= hours <= %s, 0 <= minutes <= %s, 0 <= seconds <= %s, 0 <= nanos <= %s. Received: hours = %s, minutes = %s, seconds = %s, nanos = %s.", objArr));
                    }
                }
                iOrdinal = eybb.a(eybcVar.b).ordinal();
                if (iOrdinal != 0) {
                    evrj evrjVar = eybcVar.b == 8 ? (evrj) eybcVar.c : evrj.a;
                    evwy.h(evrjVar);
                    Duration durationC = evwz.c(evrjVar);
                    ejwl.f(((long) durationC.getNano()) == 0 ? true : z, "UTC offset must be integral seconds (is %s).", durationC);
                    Duration duration2 = eybp.a;
                    ejwl.f((durationC.compareTo(duration2) > 0 || durationC.compareTo(Duration.ZERO.minus(duration2)) < 0) ? z : true, "UTC offset must be between -18:00 and +18:00 (is %s).", durationC);
                } else if (iOrdinal == 1) {
                    ejwl.b(ZoneId.getAvailableZoneIds().contains((eybcVar.b == 9 ? (eybo) eybcVar.c : eybo.a).b), "Invalid time zone");
                } else if (iOrdinal != 2) {
                    throw new AssertionError(eybb.a(eybcVar.b));
                }
                return LocalDateTime.of(eybcVar.d, eybcVar.e, eybcVar.f, eybcVar.g, eybcVar.h, eybcVar.i, eybcVar.j);
            }
            i = 0;
        }
        i2 = (i11 != 0 || i == 0 || i13 == 0) ? (i11 == 0 || i == 0 || i13 != 0) ? (i11 == 0 || i == 0 || i13 == 0) ? 1 : 2 : 4 : 3;
        i3 = i2 - 1;
        if (i3 == 0) {
        }
        ejwl.j(zC, "Date is invalid. See type/date.proto definition for valid values. Year (%s) must be [1-9999], or 0 if specifying a month and day without a year. Month (%s) must be [1-12], or 0 if specifying a year without a month and day. Day (%s) must be [1-31] and valid for the year and month specified, or 0 if specifying a year or year and month without a day.", Integer.valueOf(eyazVar.b), Integer.valueOf(eyazVar.c), Integer.valueOf(eyazVar.d));
        eybl eyblVar2 = (eybl) eybm.a.createBuilder();
        int i142 = eybcVar.g;
        eyblVar2.copyOnWrite();
        ((eybm) eyblVar2.instance).b = i142;
        int i152 = eybcVar.h;
        eyblVar2.copyOnWrite();
        ((eybm) eyblVar2.instance).c = i152;
        int i162 = eybcVar.i;
        eyblVar2.copyOnWrite();
        ((eybm) eyblVar2.instance).d = i162;
        int i172 = eybcVar.j;
        eyblVar2.copyOnWrite();
        ((eybm) eyblVar2.instance).e = i172;
        eybmVar = (eybm) eyblVar2.build();
        if (eybmVar.equals(eybp.b)) {
            z = false;
        }
        iOrdinal = eybb.a(eybcVar.b).ordinal();
        if (iOrdinal != 0) {
        }
        return LocalDateTime.of(eybcVar.d, eybcVar.e, eybcVar.f, eybcVar.g, eybcVar.h, eybcVar.i, eybcVar.j);
    }
}
