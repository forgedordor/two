package defpackage;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.TreeMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class ferq extends femz {
    private static final DateFormat c;
    private static final long serialVersionUID = 2523330383042085994L;
    private long[] d;
    private fenh[] e;
    private fend f;
    private fend g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss");
        c = simpleDateFormat;
        simpleDateFormat.setTimeZone(fexc.a);
        simpleDateFormat.setLenient(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ferq(String str) {
        super(str);
        new TreeMap();
        this.f = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fenh d(fenh fenhVar) {
        fenh fenhVar2 = new fenh((byte[]) null);
        fenhVar2.setTime(fenhVar.getTime() - ((fewi) a("TZOFFSETFROM")).c.a);
        return fenhVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final fenh e(fend fendVar) {
        long time;
        String string = fendVar.toString();
        DateFormat dateFormat = c;
        synchronized (dateFormat) {
            time = dateFormat.parse(string).getTime();
        }
        fenh fenhVar = new fenh((byte[]) null);
        fenhVar.setTime(time);
        return fenhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v2, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r11v4, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r13v15, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r13v9, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r17v11, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r27v0, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r28v2, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r6v45, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v46, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v86, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v87, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v88, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v89, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v90, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v91, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r6v92, resolved type: ferl */
    /* JADX DEBUG: Multi-variable search result rejected for r9v12, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v19, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v24, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v29, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02f7, code lost:
    
        r2 = new java.lang.Object[1];
        r2[r17] = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0307, code lost:
    
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format("Invalid week number [{0}]", r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03d6, code lost:
    
        r2 = new java.lang.Object[1];
        r2[r17] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x03e6, code lost:
    
        throw new java.lang.IllegalArgumentException(java.text.MessageFormat.format("Invalid year day [{0}]", r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014e, code lost:
    
        r39 = r4;
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0152, code lost:
    
        r26 = r7;
        r31 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0623  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fend c(fend fendVar) {
        int i;
        fend fendVar2;
        ferc fercVar;
        boolean z;
        int i2;
        int i3;
        fene feneVar;
        fene feneVar2;
        fene feneVar3;
        fene feneVar4;
        ferm fermVar;
        int i4;
        int i5;
        Calendar calendar;
        ferl ferlVar;
        int i6;
        Iterator it;
        fene feneVar5;
        int i7;
        int i8;
        int i9;
        int i10;
        fety fetyVar;
        int i11;
        fenn fennVar;
        int i12;
        fend fendVar3;
        fend fendVar4 = null;
        if (this.f == null) {
            try {
                this.f = d(e(((feuu) a("DTSTART")).c));
            } catch (ParseException e) {
                LogFactory.getLog(ferq.class).warn("Unexpected error calculating initial onset", e);
                return null;
            }
        }
        if (fendVar.before(this.f)) {
            return null;
        }
        if (this.d != null && ((fendVar3 = this.g) == null || fendVar.before(fendVar3))) {
            int iBinarySearch = Arrays.binarySearch(this.d, fendVar.getTime());
            return iBinarySearch >= 0 ? this.e[iBinarySearch] : this.e[(-iBinarySearch) - 2];
        }
        fend fendVar5 = this.f;
        try {
            fenh fenhVarE = e(((feuu) a("DTSTART")).c);
            fene feneVar6 = new fene();
            feneVar6.c();
            feneVar6.b(this.f);
            ferc fercVarB = b("RDATE");
            int size = fercVarB.size();
            int i13 = 0;
            while (i13 < size) {
                Iterator it2 = ((fevp) fercVarB.get(i13)).c.iterator();
                fend fendVar6 = fendVar5;
                while (true) {
                    i12 = i13 + 1;
                    if (it2.hasNext()) {
                        try {
                            fenh fenhVarD = d(e((fend) it2.next()));
                            if (!fenhVarD.after(fendVar) && fenhVarD.after(fendVar6)) {
                                fendVar6 = fenhVarD;
                            }
                            feneVar6.b(fenhVarD);
                        } catch (ParseException e2) {
                            LogFactory.getLog(ferq.class).error("Unexpected error calculating onset", e2);
                        }
                    }
                }
                fendVar5 = fendVar6;
                i13 = i12;
            }
            ferc fercVarB2 = b("RRULE");
            int size2 = fercVarB2.size();
            int i14 = 0;
            while (i14 < size2) {
                fevq fevqVar = (fevq) fercVarB2.get(i14);
                Calendar calendarC = fewu.c(fendVar);
                calendarC.setTime(fendVar);
                calendarC.add(1, 10);
                Date time = calendarC.getTime();
                fety fetyVar2 = fety.f;
                this.g = fewu.d(time, fetyVar2);
                ferd ferdVar = fevqVar.c;
                fend fendVar7 = this.g;
                fene feneVar7 = new fene(fetyVar2);
                if (fenhVarE.c()) {
                    feneVar7.c();
                } else {
                    feneVar7.a(fenhVarE.a);
                }
                Calendar calendarA = ferdVar.a(fenhVarE, true);
                fend fendVar8 = fendVar4;
                if (ferdVar.e <= 0) {
                    Calendar calendar2 = (Calendar) calendarA.clone();
                    i = 0;
                    while (calendar2.getTime().before(fenhVarE)) {
                        calendarA.setTime(calendar2.getTime());
                        ferdVar.l(calendar2);
                    }
                } else {
                    i = 0;
                }
                fend fendVar9 = fendVar8;
                int i15 = i;
                int i16 = i15;
                while (true) {
                    fend fendVarD = fewu.d(calendarA.getTime(), fetyVar2);
                    fendVar2 = fendVar5;
                    fend fendVar10 = ferdVar.d;
                    if ((fendVar10 == null || fendVar9 == null || !fendVar9.after(fendVar10)) && (fendVar7 == null || fendVar9 == null || !fendVar9.after(fendVar7))) {
                        if (ferdVar.e > 0) {
                            fercVar = fercVarB2;
                            if (feneVar7.size() + i15 >= ferdVar.e) {
                                feneVar = feneVar6;
                            }
                        } else {
                            fercVar = fercVarB2;
                        }
                        boolean z2 = fendVarD instanceof fenh;
                        if (!z2) {
                            z = z2;
                        } else if (feneVar7.c) {
                            z = z2;
                            ((fenh) fendVarD).b(true);
                        } else {
                            z = z2;
                            ((fenh) fendVarD).a(feneVar7.b);
                        }
                        fene feneVar8 = new fene(fetyVar2);
                        if (z) {
                            fenh fenhVar = (fenh) fendVarD;
                            if (fenhVar.c()) {
                                feneVar8.c();
                            } else {
                                feneVar8.a(fenhVar.a);
                            }
                        }
                        feneVar8.b(fendVarD);
                        int i17 = -1;
                        if (!ferdVar.f().isEmpty()) {
                            fene feneVarB = ferd.b(feneVar8);
                            Iterator it3 = feneVar8.iterator();
                            while (it3.hasNext()) {
                                Iterator it4 = it3;
                                Calendar calendarA2 = ferdVar.a((fend) it3.next(), true);
                                fenn fennVarF = ferdVar.f();
                                fend fendVar11 = fendVar9;
                                int i18 = size2;
                                int i19 = i;
                                for (int size3 = fennVarF.size(); i19 < size3; size3 = size3) {
                                    calendarA2.roll(2, (((Integer) fennVarF.get(i19)).intValue() - 1) - calendarA2.get(2));
                                    feneVarB.b(fewu.d(calendarA2.getTime(), feneVarB.a));
                                    i19++;
                                    fennVarF = fennVarF;
                                }
                                it3 = it4;
                                fendVar9 = fendVar11;
                                size2 = i18;
                            }
                            feneVar8 = feneVarB;
                        }
                        fend fendVar12 = fendVar9;
                        i2 = size2;
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYMONTH processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.i().isEmpty()) {
                            fene feneVarB2 = ferd.b(feneVar8);
                            Iterator it5 = feneVar8.iterator();
                            while (it5.hasNext()) {
                                Calendar calendarA3 = ferdVar.a((fend) it5.next(), true);
                                fenn fennVarI = ferdVar.i();
                                int size4 = fennVarI.size();
                                Iterator it6 = it5;
                                int i20 = i;
                                while (i20 < size4) {
                                    Integer num = (Integer) fennVarI.get(i20);
                                    int i21 = i20;
                                    Date time2 = calendarA3.getTime();
                                    int i22 = size4;
                                    int iIntValue = num.intValue();
                                    if (iIntValue != 0) {
                                        int i23 = i14;
                                        if (iIntValue >= -53 && iIntValue <= 53) {
                                            if (iIntValue > 0) {
                                                i10 = i15;
                                                fetyVar = fetyVar2;
                                                fennVar = fennVarI;
                                                i11 = 3;
                                            } else {
                                                Calendar calendar3 = Calendar.getInstance();
                                                calendar3.setTime(time2);
                                                int i24 = calendar3.get(1);
                                                i10 = i15;
                                                ArrayList arrayList = new ArrayList();
                                                fetyVar = fetyVar2;
                                                i11 = 3;
                                                calendar3.set(3, 1);
                                                fennVar = fennVarI;
                                                while (calendar3.get(1) == i24) {
                                                    arrayList.add(Integer.valueOf(calendar3.get(3)));
                                                    calendar3.add(3, 1);
                                                }
                                                iIntValue = ((Integer) arrayList.get(arrayList.size() + iIntValue)).intValue();
                                            }
                                            calendarA3.set(i11, iIntValue);
                                            feneVarB2.b(fewu.d(calendarA3.getTime(), feneVarB2.a));
                                            i20 = i21 + 1;
                                            size4 = i22;
                                            i14 = i23;
                                            i15 = i10;
                                            fetyVar2 = fetyVar;
                                            fennVarI = fennVar;
                                        }
                                    }
                                }
                                it5 = it6;
                            }
                            feneVar8 = feneVarB2;
                        }
                        i3 = i14;
                        int i25 = i15;
                        fety fetyVar3 = fetyVar2;
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYWEEKNO processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.j().isEmpty()) {
                            fene feneVarB3 = ferd.b(feneVar8);
                            Iterator it7 = feneVar8.iterator();
                            while (it7.hasNext()) {
                                Calendar calendarA4 = ferdVar.a((fend) it7.next(), true);
                                fenn fennVarJ = ferdVar.j();
                                int size5 = fennVarJ.size();
                                int i26 = i;
                                while (i26 < size5) {
                                    Integer num2 = (Integer) fennVarJ.get(i26);
                                    Date time3 = calendarA4.getTime();
                                    Iterator it8 = it7;
                                    int iIntValue2 = num2.intValue();
                                    if (iIntValue2 != 0) {
                                        fenn fennVar2 = fennVarJ;
                                        if (iIntValue2 >= -366 && iIntValue2 <= 366) {
                                            if (iIntValue2 > 0) {
                                                i7 = size5;
                                                i9 = i26;
                                                i8 = 6;
                                            } else {
                                                Calendar calendar4 = Calendar.getInstance();
                                                calendar4.setTime(time3);
                                                int i27 = calendar4.get(1);
                                                ArrayList arrayList2 = new ArrayList();
                                                i7 = size5;
                                                i8 = 6;
                                                calendar4.set(6, 1);
                                                i9 = i26;
                                                while (calendar4.get(1) == i27) {
                                                    arrayList2.add(Integer.valueOf(calendar4.get(6)));
                                                    calendar4.add(6, 1);
                                                }
                                                iIntValue2 = ((Integer) arrayList2.get(arrayList2.size() + iIntValue2)).intValue();
                                            }
                                            calendarA4.set(i8, iIntValue2);
                                            feneVarB3.b(fewu.d(calendarA4.getTime(), feneVarB3.a));
                                            i26 = i9 + 1;
                                            it7 = it8;
                                            fennVarJ = fennVar2;
                                            size5 = i7;
                                        }
                                    }
                                }
                            }
                            feneVar8 = feneVarB3;
                        }
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYYEARDAY processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.e().isEmpty()) {
                            fene feneVarB4 = ferd.b(feneVar8);
                            Iterator it9 = feneVar8.iterator();
                            while (it9.hasNext()) {
                                boolean z3 = i;
                                Calendar calendarA5 = ferdVar.a((fend) it9.next(), z3);
                                fenn fennVarE = ferdVar.e();
                                int size6 = fennVarE.size();
                                int i28 = z3;
                                while (i28 < size6) {
                                    Integer num3 = (Integer) fennVarE.get(i28);
                                    try {
                                        calendarA5.set(5, fewu.a(calendarA5.getTime(), num3.intValue()));
                                        feneVarB4.b(fewu.d(calendarA5.getTime(), feneVarB4.a));
                                    } catch (IllegalArgumentException unused) {
                                        if (ferdVar.b.isTraceEnabled()) {
                                            Log log = ferdVar.b;
                                            it = it9;
                                            int iA = fewu.a(calendarA5.getTime(), num3.intValue());
                                            feneVar5 = feneVarB4;
                                            log.trace("Invalid day of month: " + iA);
                                        }
                                    }
                                    it = it9;
                                    feneVar5 = feneVarB4;
                                    i28++;
                                    feneVarB4 = feneVar5;
                                    it9 = it;
                                    z3 = false;
                                }
                                i = z3;
                            }
                            feneVar8 = feneVarB4;
                        }
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYMONTHDAY processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.k().isEmpty()) {
                            fene feneVarB5 = ferd.b(feneVar8);
                            Iterator it10 = feneVar8.iterator();
                            while (it10.hasNext()) {
                                fend fendVar13 = (fend) it10.next();
                                ferm fermVarK = ferdVar.k();
                                int size7 = fermVarK.size();
                                int i29 = 0;
                                while (i29 < size7) {
                                    ferl ferlVar2 = (ferl) fermVarK.get(i29);
                                    Iterator it11 = it10;
                                    if (ferdVar.j().isEmpty() && ferdVar.e().isEmpty()) {
                                        fety fetyVar4 = feneVar8.a;
                                        feneVar3 = feneVar8;
                                        fermVar = fermVarK;
                                        Calendar calendarA6 = ferdVar.a(fendVar13, true);
                                        fene feneVar9 = new fene(fetyVar4);
                                        i4 = size7;
                                        if (fendVar13 instanceof fenh) {
                                            fenh fenhVar2 = (fenh) fendVar13;
                                            if (fenhVar2.c()) {
                                                feneVar9.c();
                                            } else {
                                                feneVar9.a(fenhVar2.a);
                                            }
                                        }
                                        int iA2 = ferl.a(ferlVar2);
                                        i5 = i29;
                                        if (iA2 == i17) {
                                            feneVar4 = feneVar6;
                                            calendar = calendarA;
                                        } else {
                                            calendar = calendarA;
                                            if ("DAILY".equals(ferdVar.c)) {
                                                if (calendarA6.get(7) == iA2) {
                                                    feneVar9.b(fewu.d(calendarA6.getTime(), fetyVar4));
                                                }
                                            } else if ("WEEKLY".equals(ferdVar.c) || !ferdVar.i().isEmpty()) {
                                                feneVar4 = feneVar6;
                                                int i30 = 3;
                                                int i31 = calendarA6.get(i30);
                                                calendarA6.set(7, calendarA6.getFirstDayOfWeek());
                                                while (calendarA6.get(7) != iA2) {
                                                    calendarA6.add(7, 1);
                                                }
                                                if (calendarA6.get(3) == i31) {
                                                    feneVar9.b(fewu.d(calendarA6.getTime(), fetyVar4));
                                                }
                                                i6 = ferlVar2.h;
                                                if (i6 != 0) {
                                                    fene feneVarB6 = ferd.b(feneVar9);
                                                    int size8 = feneVar9.size();
                                                    if (i6 < 0 && i6 >= (-size8)) {
                                                        feneVarB6.add(feneVar9.get(size8 + i6));
                                                    } else if (i6 > 0 && i6 <= size8) {
                                                        feneVarB6.add(feneVar9.get(i6 - 1));
                                                    }
                                                    feneVar9 = feneVarB6;
                                                }
                                            } else {
                                                if ("MONTHLY".equals(ferdVar.c) || !ferdVar.f().isEmpty()) {
                                                    feneVar4 = feneVar6;
                                                    int i32 = calendarA6.get(2);
                                                    calendarA6.set(5, 1);
                                                    while (calendarA6.get(7) != iA2) {
                                                        calendarA6.add(5, 1);
                                                    }
                                                    while (calendarA6.get(2) == i32) {
                                                        feneVar9.b(fewu.d(calendarA6.getTime(), fetyVar4));
                                                        calendarA6.add(5, 7);
                                                    }
                                                } else if ("YEARLY".equals(ferdVar.c)) {
                                                    int i33 = calendarA6.get(1);
                                                    feneVar4 = feneVar6;
                                                    calendarA6.set(6, 1);
                                                    while (calendarA6.get(7) != iA2) {
                                                        calendarA6.add(6, 1);
                                                    }
                                                    while (calendarA6.get(1) == i33) {
                                                        feneVar9.b(fewu.d(calendarA6.getTime(), fetyVar4));
                                                        calendarA6.add(6, 7);
                                                    }
                                                }
                                                i6 = ferlVar2.h;
                                                if (i6 != 0) {
                                                }
                                            }
                                            feneVar4 = feneVar6;
                                            i6 = ferlVar2.h;
                                            if (i6 != 0) {
                                            }
                                        }
                                        feneVarB5.addAll(feneVar9);
                                        i29 = i5 + 1;
                                        it10 = it11;
                                        feneVar8 = feneVar3;
                                        fermVarK = fermVar;
                                        size7 = i4;
                                        calendarA = calendar;
                                        feneVar6 = feneVar4;
                                        i17 = -1;
                                    } else {
                                        feneVar3 = feneVar8;
                                        feneVar4 = feneVar6;
                                        fermVar = fermVarK;
                                        i4 = size7;
                                        i5 = i29;
                                        calendar = calendarA;
                                        boolean z4 = true;
                                        switch (ferdVar.a(fendVar13, z4).get(7)) {
                                            case 1:
                                                ferlVar = ferl.a;
                                                break;
                                            case 2:
                                                ferlVar = ferl.b;
                                                break;
                                            case 3:
                                                ferlVar = ferl.c;
                                                break;
                                            case 4:
                                                ferlVar = ferl.d;
                                                break;
                                            case 5:
                                                ferlVar = ferl.e;
                                                break;
                                            case 6:
                                                ferlVar = ferl.f;
                                                break;
                                            case 7:
                                                ferlVar = ferl.g;
                                                break;
                                            default:
                                                ferlVar = fendVar8;
                                                break;
                                        }
                                        if (ferlVar2.equals(new ferl(ferlVar))) {
                                            feneVarB5.b(fendVar13);
                                        }
                                        i29 = i5 + 1;
                                        it10 = it11;
                                        feneVar8 = feneVar3;
                                        fermVarK = fermVar;
                                        size7 = i4;
                                        calendarA = calendar;
                                        feneVar6 = feneVar4;
                                        i17 = -1;
                                    }
                                }
                                i17 = -1;
                            }
                            feneVar8 = feneVarB5;
                        }
                        feneVar = feneVar6;
                        Calendar calendar5 = calendarA;
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYDAY processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.c().isEmpty()) {
                            fene feneVarB7 = ferd.b(feneVar8);
                            Iterator it12 = feneVar8.iterator();
                            while (it12.hasNext()) {
                                Calendar calendarA7 = ferdVar.a((fend) it12.next(), true);
                                fenn fennVarC = ferdVar.c();
                                int size9 = fennVarC.size();
                                for (int i34 = 0; i34 < size9; i34++) {
                                    calendarA7.set(11, ((Integer) fennVarC.get(i34)).intValue());
                                    feneVarB7.b(fewu.d(calendarA7.getTime(), feneVarB7.a));
                                }
                            }
                            feneVar8 = feneVarB7;
                        }
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYHOUR processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.d().isEmpty()) {
                            fene feneVarB8 = ferd.b(feneVar8);
                            Iterator it13 = feneVar8.iterator();
                            while (it13.hasNext()) {
                                Calendar calendarA8 = ferdVar.a((fend) it13.next(), true);
                                fenn fennVarD = ferdVar.d();
                                int size10 = fennVarD.size();
                                for (int i35 = 0; i35 < size10; i35++) {
                                    calendarA8.set(12, ((Integer) fennVarD.get(i35)).intValue());
                                    feneVarB8.b(fewu.d(calendarA8.getTime(), feneVarB8.a));
                                }
                            }
                            feneVar8 = feneVarB8;
                        }
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYMINUTE processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.g().isEmpty()) {
                            fene feneVarB9 = ferd.b(feneVar8);
                            Iterator it14 = feneVar8.iterator();
                            while (it14.hasNext()) {
                                Calendar calendarA9 = ferdVar.a((fend) it14.next(), true);
                                fenn fennVarG = ferdVar.g();
                                int size11 = fennVarG.size();
                                for (int i36 = 0; i36 < size11; i36++) {
                                    calendarA9.set(13, ((Integer) fennVarG.get(i36)).intValue());
                                    feneVarB9.b(fewu.d(calendarA9.getTime(), feneVarB9.a));
                                }
                            }
                            feneVar8 = feneVarB9;
                        }
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after BYSECOND processing: ".concat(feneVar8.toString()));
                        }
                        if (!ferdVar.h().isEmpty()) {
                            Collections.sort(feneVar8);
                            fene feneVarB10 = ferd.b(feneVar8);
                            int size12 = feneVar8.size();
                            fenn fennVarH = ferdVar.h();
                            int size13 = fennVarH.size();
                            for (int i37 = 0; i37 < size13; i37++) {
                                int iIntValue3 = ((Integer) fennVarH.get(i37)).intValue();
                                if (iIntValue3 > 0 && iIntValue3 <= size12) {
                                    feneVarB10.add(feneVar8.get(iIntValue3 - 1));
                                } else if (iIntValue3 < 0 && iIntValue3 >= (-size12)) {
                                    feneVarB10.add(feneVar8.get(iIntValue3 + size12));
                                }
                            }
                            feneVar8 = feneVarB10;
                        }
                        if (ferdVar.b.isDebugEnabled()) {
                            ferdVar.b.debug("Dates after SETPOS processing: ".concat(feneVar8.toString()));
                        }
                        if (feneVar8.isEmpty()) {
                            int i38 = i16 + 1;
                            int i39 = ferd.a;
                            if (i39 <= 0 || i38 <= i39) {
                                feneVar2 = feneVar;
                                i16 = i38;
                                i15 = i25;
                            }
                        } else {
                            Collections.sort(feneVar8);
                            Iterator it15 = feneVar8.iterator();
                            fend fendVar14 = fendVar12;
                            i15 = i25;
                            while (it15.hasNext()) {
                                fendVar14 = (fend) it15.next();
                                if (!fendVar14.before(fenhVarE)) {
                                    if (fendVar14.before(fenhVarE) || !fendVar14.before(fendVar7)) {
                                        i15++;
                                    } else if (ferdVar.e <= 0 || feneVar7.size() + i15 < ferdVar.e) {
                                        fend fendVar15 = ferdVar.d;
                                        if (fendVar15 == null || !fendVar14.after(fendVar15)) {
                                            feneVar7.b(fendVar14);
                                        }
                                    } else {
                                        fendVar12 = fendVar14;
                                        feneVar2 = feneVar;
                                        i16 = 0;
                                    }
                                }
                            }
                            fendVar12 = fendVar14;
                            feneVar2 = feneVar;
                            i16 = 0;
                        }
                        ferdVar.l(calendar5);
                        calendarA = calendar5;
                        feneVar6 = feneVar2;
                        fendVar5 = fendVar2;
                        fercVarB2 = fercVar;
                        fendVar9 = fendVar12;
                        size2 = i2;
                        i14 = i3;
                        fetyVar2 = fetyVar3;
                        i = 0;
                    }
                }
                Collections.sort(feneVar7);
                Iterator it16 = feneVar7.iterator();
                fend fendVar16 = fendVar2;
                while (true) {
                    i14 = i3 + 1;
                    if (it16.hasNext()) {
                        fenh fenhVarD2 = d((fenh) it16.next());
                        if (!fenhVarD2.after(fendVar) && fenhVarD2.after(fendVar16)) {
                            fendVar16 = fenhVarD2;
                        }
                        fene feneVar10 = feneVar;
                        feneVar10.b(fenhVarD2);
                        feneVar = feneVar10;
                    }
                }
                fendVar5 = fendVar16;
                fendVar4 = fendVar8;
                fercVarB2 = fercVar;
                size2 = i2;
                feneVar6 = feneVar;
            }
            fend fendVar17 = fendVar5;
            fene feneVar11 = feneVar6;
            Collections.sort(feneVar11);
            long[] jArr = new long[feneVar11.size()];
            this.d = jArr;
            this.e = new fenh[jArr.length];
            for (int i40 = 0; i40 < this.d.length; i40++) {
                fenh fenhVar3 = (fenh) feneVar11.get(i40);
                this.d[i40] = fenhVar3.getTime();
                this.e[i40] = fenhVar3;
            }
            return fendVar17;
        } catch (ParseException e3) {
            LogFactory.getLog(ferq.class).error("Unexpected error calculating initial onset", e3);
            return null;
        }
    }

    protected ferq(String str, ferc fercVar) {
        super(str, fercVar);
        new TreeMap();
        this.f = null;
    }
}
