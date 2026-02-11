package defpackage;

import android.util.Log;
import j$.time.DateTimeException;
import j$.time.DayOfWeek;
import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.OffsetDateTime;
import j$.time.ZoneOffset;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class easr {
    public static final /* synthetic */ int a = 0;
    private static final ekgp b;
    private static final easj c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i(DayOfWeek.SUNDAY, eary.SUNDAY);
        ekgiVar.i(DayOfWeek.MONDAY, eary.MONDAY);
        ekgiVar.i(DayOfWeek.TUESDAY, eary.TUESDAY);
        ekgiVar.i(DayOfWeek.WEDNESDAY, eary.WEDNESDAY);
        ekgiVar.i(DayOfWeek.THURSDAY, eary.THURSDAY);
        ekgiVar.i(DayOfWeek.FRIDAY, eary.FRIDAY);
        ekgiVar.i(DayOfWeek.SATURDAY, eary.SATURDAY);
        b = ekgiVar.c();
        c = easj.c(23, 59);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static long a(ZoneOffset zoneOffset, easi easiVar, int i, int i2) {
        return OffsetDateTime.of(LocalDate.of(easiVar.c(), easiVar.b(), easiVar.a()), LocalTime.of(i, i2), zoneOffset).toInstant().toEpochMilli();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Boolean b(eatj eatjVar, long j) {
        ZoneOffset zoneOffsetC;
        easi easiVarB;
        easi easiVarB2;
        eate eateVarM = eatjVar.M();
        Integer numU = eatjVar.U();
        if (eateVarM != null && eateVarM != eate.OPERATIONAL) {
            return false;
        }
        if (numU != null && (zoneOffsetC = c(numU.intValue())) != null) {
            easp easpVarJ = eatjVar.j();
            if (easpVarJ == null) {
                easpVarJ = eatjVar.k();
                if (easpVarJ != null) {
                    List<easx> listE = easpVarJ.e();
                    if (!listE.isEmpty()) {
                        if (listE.size() == 1) {
                            easx easxVar = (easx) listE.get(0);
                            eatv eatvVarB = easxVar.b();
                            if (easxVar.a() == null && eatvVarB != null && eatvVarB.a() == eary.SUNDAY && eatvVarB.c().a() == 0 && eatvVarB.c().b() == 0) {
                                return true;
                            }
                        }
                        for (easx easxVar2 : listE) {
                            if (easxVar2.b() == null || easxVar2.a() == null) {
                            }
                        }
                        OffsetDateTime offsetDateTimeAtOffset = Instant.ofEpochMilli(j).atOffset(zoneOffsetC);
                        eary earyVar = (eary) b.get(offsetDateTimeAtOffset.getDayOfWeek());
                        easj easjVarC = easj.c(offsetDateTimeAtOffset.getHour(), offsetDateTimeAtOffset.getMinute());
                        EnumMap enumMap = new EnumMap(eary.class);
                        if (!listE.isEmpty()) {
                            easx easxVarA = (easx) listE.get(0);
                            int i = 0;
                            while (easxVarA != null) {
                                eatv eatvVarB2 = easxVarA.b();
                                eatv eatvVarA = easxVarA.a();
                                if (eatvVarB2 == null || eatvVarA == null) {
                                    i++;
                                    easxVarA = i >= listE.size() ? null : (easx) listE.get(i);
                                } else {
                                    eary earyVarA = eatvVarB2.a();
                                    easj easjVarC2 = eatvVarB2.c();
                                    if (eatvVarB2.a() != eatvVarA.a()) {
                                        easj easjVar = c;
                                        List list = (List) Map.EL.getOrDefault(enumMap, earyVarA, new ArrayList());
                                        list.add(eknz.c(easjVarC2, easjVar));
                                        enumMap.put((EnumMap) earyVarA, (eary) list);
                                        eatv eatvVarA2 = eatv.e(eary.values()[(earyVarA.ordinal() + 1) % 7], easj.c(0, 0)).a();
                                        eatv eatvVarA3 = easxVarA.a();
                                        eaot eaotVar = new eaot();
                                        eaotVar.a = eatvVarA2;
                                        eaotVar.b = eatvVarA3;
                                        easxVarA = eaotVar.a();
                                    } else {
                                        i++;
                                        easj easjVarC3 = eatvVarA.c();
                                        List list2 = (List) Map.EL.getOrDefault(enumMap, earyVarA, new ArrayList());
                                        list2.add(eknz.d(easjVarC2, easjVarC3));
                                        enumMap.put((EnumMap) earyVarA, (eary) list2);
                                        if (i < listE.size()) {
                                            easxVarA = (easx) listE.get(i);
                                        }
                                    }
                                }
                            }
                        }
                        List list3 = (List) enumMap.get(earyVar);
                        if (list3 == null) {
                            return false;
                        }
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            if (((eknz) it.next()).a(easjVarC)) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            } else {
                ArrayList arrayList = new ArrayList(easpVarJ.e());
                if (!arrayList.isEmpty()) {
                    try {
                        Collections.sort(arrayList, new Comparator() { // from class: easq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.Comparator
                            public final int compare(Object obj, Object obj2) {
                                int i2 = easr.a;
                                eatv eatvVarB3 = ((easx) obj).b();
                                eatvVarB3.getClass();
                                eatv eatvVarB4 = ((easx) obj2).b();
                                eatvVarB4.getClass();
                                easi easiVarB3 = eatvVarB3.b();
                                easiVarB3.getClass();
                                easi easiVarB4 = eatvVarB4.b();
                                easiVarB4.getClass();
                                return easiVarB3.compareTo(easiVarB4);
                            }
                        });
                        eatv eatvVarB3 = ((easx) arrayList.get(0)).b();
                        eatvVarB3.getClass();
                        easiVarB = eatvVarB3.b();
                        eatv eatvVarA4 = ((easx) ekis.j(arrayList)).a();
                        eatvVarA4.getClass();
                        easiVarB2 = eatvVarA4.b();
                    } catch (NullPointerException unused) {
                    }
                    if (easiVarB != null && easiVarB2 != null) {
                        if (!eknz.c(Long.valueOf(a(zoneOffsetC, easiVarB, 0, 0)), Long.valueOf(a(zoneOffsetC, easiVarB2, 23, 59))).a(Long.valueOf(j))) {
                        }
                        if (easpVarJ != null) {
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ZoneOffset c(int i) {
        try {
            return ZoneOffset.ofTotalSeconds(i * 60);
        } catch (DateTimeException unused) {
            Log.w("Places OpeningHoursUtil", String.format("Cannot find timezone that associates with utcOffsetMinutes %d from Place object.", Integer.valueOf(i)));
            return null;
        }
    }
}
