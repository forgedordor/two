package androidx.appsearch.builtintypes;

import defpackage.aez;
import defpackage.afb;
import defpackage.afe;
import defpackage.afj;
import defpackage.afm;
import defpackage.afo;
import defpackage.afq;
import defpackage.afs;
import defpackage.afu;
import defpackage.afv;
import defpackage.ahb;
import defpackage.akg;
import defpackage.lcg;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__Alarm, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__Alarm implements afq<Alarm> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:Alarm");
        afm afmVar = new afm("name");
        afmVar.b(2);
        afmVar.e(1);
        afmVar.c(2);
        afmVar.d(0);
        afbVar.c(afmVar.a());
        afm afmVar2 = new afm("alternateNames");
        afmVar2.b(1);
        afmVar2.e(0);
        afmVar2.c(0);
        afmVar2.d(0);
        afbVar.c(afmVar2.a());
        afm afmVar3 = new afm("description");
        afmVar3.b(2);
        afmVar3.e(0);
        afmVar3.c(0);
        afmVar3.d(0);
        afbVar.c(afmVar3.a());
        afm afmVar4 = new afm("image");
        afmVar4.b(2);
        afmVar4.e(0);
        afmVar4.c(0);
        afmVar4.d(0);
        afbVar.c(afmVar4.a());
        afm afmVar5 = new afm("url");
        afmVar5.b(2);
        afmVar5.e(0);
        afmVar5.c(0);
        afmVar5.d(0);
        afbVar.c(afmVar5.a());
        afe afeVar = new afe("potentialActions", "builtin:PotentialAction");
        afeVar.b(1);
        afeVar.a = false;
        afbVar.c(afeVar.a());
        aez aezVar = new aez("enabled");
        aezVar.b(2);
        afbVar.c(aezVar.a());
        afj afjVar = new afj("daysOfWeek");
        afjVar.b(1);
        afjVar.c(0);
        afbVar.c(afjVar.a());
        afj afjVar2 = new afj("hour");
        afjVar2.b(2);
        afjVar2.c(0);
        afbVar.c(afjVar2.a());
        afj afjVar3 = new afj("minute");
        afjVar3.b(2);
        afjVar3.c(0);
        afbVar.c(afjVar3.a());
        afm afmVar6 = new afm("blackoutPeriodStartDate");
        afmVar6.b(2);
        afmVar6.e(0);
        afmVar6.c(0);
        afmVar6.d(0);
        afbVar.c(afmVar6.a());
        afm afmVar7 = new afm("blackoutPeriodEndDate");
        afmVar7.b(2);
        afmVar7.e(0);
        afmVar7.c(0);
        afmVar7.d(0);
        afbVar.c(afmVar7.a());
        afm afmVar8 = new afm("ringtone");
        afmVar8.b(2);
        afmVar8.e(0);
        afmVar8.c(0);
        afmVar8.d(0);
        afbVar.c(afmVar8.a());
        aez aezVar2 = new aez("shouldVibrate");
        aezVar2.b(2);
        afbVar.c(aezVar2.a());
        afe afeVar2 = new afe("previousInstance", "builtin:AlarmInstance");
        afeVar2.b(2);
        afeVar2.a = false;
        afbVar.c(afeVar2.a());
        afe afeVar3 = new afe("nextInstance", "builtin:AlarmInstance");
        afeVar3.b(2);
        afeVar3.a = false;
        afbVar.c(afeVar3.a());
        afj afjVar4 = new afj("computingDevice");
        afjVar4.b(2);
        afjVar4.c(0);
        afbVar.c(afjVar4.a());
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        Alarm alarm = (Alarm) obj;
        afu afuVar = new afu(alarm.v, alarm.w, "builtin:Alarm");
        afuVar.c(alarm.x);
        afuVar.g(alarm.y);
        afuVar.d(alarm.z);
        String str = alarm.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List list = alarm.B;
        if (list != null) {
            afuVar.b("alternateNames", (String[]) list.toArray(new String[0]));
        }
        String str2 = alarm.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = alarm.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = alarm.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list2 = alarm.F;
        if (list2 != null) {
            afv[] afvVarArr = new afv[list2.size()];
            Iterator it = list2.iterator();
            int i = 0;
            while (it.hasNext()) {
                afvVarArr[i] = afv.f((PotentialAction) it.next());
                i++;
            }
            afuVar.a("potentialActions", afvVarArr);
        }
        afuVar.h("enabled", alarm.a);
        int[] iArr = alarm.b;
        if (iArr != null) {
            long[] jArr = new long[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                jArr[i2] = iArr[i2];
            }
            afuVar.k("daysOfWeek", jArr);
        }
        afuVar.k("hour", alarm.c);
        afuVar.k("minute", alarm.d);
        String str5 = alarm.e;
        if (str5 != null) {
            afuVar.b("blackoutPeriodStartDate", str5);
        }
        String str6 = alarm.f;
        if (str6 != null) {
            afuVar.b("blackoutPeriodEndDate", str6);
        }
        String str7 = alarm.g;
        if (str7 != null) {
            afuVar.b("ringtone", str7);
        }
        afuVar.h("shouldVibrate", alarm.h);
        AlarmInstance alarmInstance = alarm.i;
        if (alarmInstance != null) {
            afuVar.a("previousInstance", afv.f(alarmInstance));
        }
        AlarmInstance alarmInstance2 = alarm.j;
        if (alarmInstance2 != null) {
            afuVar.a("nextInstance", afv.f(alarmInstance2));
        }
        afuVar.k("computingDevice", alarm.k);
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b4  */
    @Override // defpackage.afq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object c(afv afvVar, afs afsVar) {
        int i;
        String str;
        String str2;
        ArrayList arrayList;
        boolean z;
        String str3;
        int[] iArr;
        int i2;
        String[] strArrU;
        String str4;
        String[] strArrU2;
        String str5;
        afv afvVarG;
        String str6;
        AlarmInstance alarmInstance;
        afv afvVarG2;
        AlarmInstance alarmInstance2;
        AlarmInstance alarmInstance3;
        int[] iArr2;
        String strL = afvVar.l();
        String strK = afvVar.k();
        int iB = afvVar.b();
        long jC = afvVar.c();
        long jE = afvVar.e();
        String[] strArrU3 = afvVar.u("name");
        String str7 = (strArrU3 == null || strArrU3.length == 0) ? null : strArrU3[0];
        String[] strArrU4 = afvVar.u("alternateNames");
        List listAsList = strArrU4 != null ? Arrays.asList(strArrU4) : null;
        String[] strArrU5 = afvVar.u("description");
        String str8 = (strArrU5 == null || strArrU5.length == 0) ? null : strArrU5[0];
        String[] strArrU6 = afvVar.u("image");
        String str9 = (strArrU6 == null || strArrU6.length == 0) ? null : strArrU6[0];
        String[] strArrU7 = afvVar.u("url");
        String str10 = (strArrU7 == null || strArrU7.length == 0) ? null : strArrU7[0];
        afv[] afvVarArrT = afvVar.t("potentialActions");
        if (afvVarArrT != null) {
            i = 0;
            str = str10;
            arrayList = new ArrayList(afvVarArrT.length);
            str2 = str9;
            for (afv afvVar2 : afvVarArrT) {
                arrayList.add((PotentialAction) afvVar2.j(PotentialAction.class, afsVar));
            }
        } else {
            i = 0;
            str = str10;
            str2 = str9;
            arrayList = null;
        }
        boolean zR = afvVar.r("enabled");
        long[] jArrS = afvVar.s("daysOfWeek");
        if (jArrS != null) {
            str3 = "daysOfWeek";
            int[] iArr3 = new int[jArrS.length];
            z = zR;
            int i3 = i;
            while (i3 < jArrS.length) {
                int i4 = i3;
                long[] jArr = jArrS;
                iArr3[i4] = (int) jArr[i4];
                i3 = i4 + 1;
                jArrS = jArr;
            }
            iArr = iArr3;
        } else {
            z = zR;
            str3 = "daysOfWeek";
            iArr = null;
        }
        int[] iArr4 = iArr;
        int iD = (int) afvVar.d("hour");
        ArrayList arrayList2 = arrayList;
        int iD2 = (int) afvVar.d("minute");
        String[] strArrU8 = afvVar.u("blackoutPeriodStartDate");
        if (strArrU8 != null) {
            i2 = iD2;
            String str11 = strArrU8.length != 0 ? strArrU8[i] : null;
            strArrU = afvVar.u("blackoutPeriodEndDate");
            if (strArrU == null) {
                str4 = str11;
                String str12 = strArrU.length != 0 ? strArrU[i] : null;
                strArrU2 = afvVar.u("ringtone");
                if (strArrU2 != null) {
                    str5 = str12;
                    String str13 = strArrU2.length != 0 ? strArrU2[i] : null;
                    boolean zR2 = afvVar.r("shouldVibrate");
                    afvVarG = afvVar.g("previousInstance");
                    if (afvVarG == null) {
                        str6 = str13;
                        alarmInstance = (AlarmInstance) afvVarG.j(AlarmInstance.class, afsVar);
                    } else {
                        str6 = str13;
                        alarmInstance = null;
                    }
                    afvVarG2 = afvVar.g("nextInstance");
                    if (afvVarG2 == null) {
                        alarmInstance2 = alarmInstance;
                        alarmInstance3 = (AlarmInstance) afvVarG2.j(AlarmInstance.class, afsVar);
                    } else {
                        alarmInstance2 = alarmInstance;
                        alarmInstance3 = null;
                    }
                    int iD3 = (int) afvVar.d("computingDevice");
                    ahb ahbVar = new ahb(strL, strK);
                    ahbVar.d(iB);
                    ahbVar.b(jC);
                    ahbVar.e(jE);
                    ahbVar.g(str7);
                    ahbVar.a(listAsList);
                    ahbVar.c(str8);
                    ahbVar.f(str2);
                    ahbVar.i(str);
                    ahbVar.h(arrayList2);
                    ahbVar.a = z;
                    if (iArr4 == null) {
                        iArr2 = iArr4;
                        for (int i5 = i; i5 < iArr2.length; i5++) {
                            lcg.f(iArr2[i5], 1, 7, str3);
                        }
                    } else {
                        iArr2 = iArr4;
                    }
                    ahbVar.b = iArr2;
                    int i6 = i;
                    lcg.f(iD, i6, 23, "hour");
                    ahbVar.c = iD;
                    int i7 = i2;
                    lcg.f(i7, i6, 59, "minute");
                    ahbVar.d = i7;
                    if (str4 != null) {
                        lcg.b(akg.b(str4), "blackoutPeriodStartDate must be in the format: yyyy-MM-dd");
                    }
                    ahbVar.e = str4;
                    if (str5 != null) {
                        lcg.b(akg.b(str5), "blackoutPeriodEndDate must be in the format: yyyy-MM-dd");
                    }
                    ahbVar.f = str5;
                    ahbVar.g = str6;
                    ahbVar.h = alarmInstance2;
                    ahbVar.i = alarmInstance3;
                    return new Alarm(ahbVar.s, ahbVar.t, ahbVar.u, ahbVar.v, ahbVar.w, ahbVar.x, ahbVar.y, ahbVar.z, ahbVar.A, ahbVar.B, ahbVar.C, ahbVar.a, ahbVar.b, ahbVar.c, ahbVar.d, ahbVar.e, ahbVar.f, ahbVar.g, zR2, ahbVar.h, ahbVar.i, iD3);
                }
                str5 = str12;
                boolean zR22 = afvVar.r("shouldVibrate");
                afvVarG = afvVar.g("previousInstance");
                if (afvVarG == null) {
                }
                afvVarG2 = afvVar.g("nextInstance");
                if (afvVarG2 == null) {
                }
                int iD32 = (int) afvVar.d("computingDevice");
                ahb ahbVar2 = new ahb(strL, strK);
                ahbVar2.d(iB);
                ahbVar2.b(jC);
                ahbVar2.e(jE);
                ahbVar2.g(str7);
                ahbVar2.a(listAsList);
                ahbVar2.c(str8);
                ahbVar2.f(str2);
                ahbVar2.i(str);
                ahbVar2.h(arrayList2);
                ahbVar2.a = z;
                if (iArr4 == null) {
                }
                ahbVar2.b = iArr2;
                int i62 = i;
                lcg.f(iD, i62, 23, "hour");
                ahbVar2.c = iD;
                int i72 = i2;
                lcg.f(i72, i62, 59, "minute");
                ahbVar2.d = i72;
                if (str4 != null) {
                }
                ahbVar2.e = str4;
                if (str5 != null) {
                }
                ahbVar2.f = str5;
                ahbVar2.g = str6;
                ahbVar2.h = alarmInstance2;
                ahbVar2.i = alarmInstance3;
                return new Alarm(ahbVar2.s, ahbVar2.t, ahbVar2.u, ahbVar2.v, ahbVar2.w, ahbVar2.x, ahbVar2.y, ahbVar2.z, ahbVar2.A, ahbVar2.B, ahbVar2.C, ahbVar2.a, ahbVar2.b, ahbVar2.c, ahbVar2.d, ahbVar2.e, ahbVar2.f, ahbVar2.g, zR22, ahbVar2.h, ahbVar2.i, iD32);
            }
            str4 = str11;
            strArrU2 = afvVar.u("ringtone");
            if (strArrU2 != null) {
            }
            boolean zR222 = afvVar.r("shouldVibrate");
            afvVarG = afvVar.g("previousInstance");
            if (afvVarG == null) {
            }
            afvVarG2 = afvVar.g("nextInstance");
            if (afvVarG2 == null) {
            }
            int iD322 = (int) afvVar.d("computingDevice");
            ahb ahbVar22 = new ahb(strL, strK);
            ahbVar22.d(iB);
            ahbVar22.b(jC);
            ahbVar22.e(jE);
            ahbVar22.g(str7);
            ahbVar22.a(listAsList);
            ahbVar22.c(str8);
            ahbVar22.f(str2);
            ahbVar22.i(str);
            ahbVar22.h(arrayList2);
            ahbVar22.a = z;
            if (iArr4 == null) {
            }
            ahbVar22.b = iArr2;
            int i622 = i;
            lcg.f(iD, i622, 23, "hour");
            ahbVar22.c = iD;
            int i722 = i2;
            lcg.f(i722, i622, 59, "minute");
            ahbVar22.d = i722;
            if (str4 != null) {
            }
            ahbVar22.e = str4;
            if (str5 != null) {
            }
            ahbVar22.f = str5;
            ahbVar22.g = str6;
            ahbVar22.h = alarmInstance2;
            ahbVar22.i = alarmInstance3;
            return new Alarm(ahbVar22.s, ahbVar22.t, ahbVar22.u, ahbVar22.v, ahbVar22.w, ahbVar22.x, ahbVar22.y, ahbVar22.z, ahbVar22.A, ahbVar22.B, ahbVar22.C, ahbVar22.a, ahbVar22.b, ahbVar22.c, ahbVar22.d, ahbVar22.e, ahbVar22.f, ahbVar22.g, zR222, ahbVar22.h, ahbVar22.i, iD322);
        }
        i2 = iD2;
        strArrU = afvVar.u("blackoutPeriodEndDate");
        if (strArrU == null) {
        }
        strArrU2 = afvVar.u("ringtone");
        if (strArrU2 != null) {
        }
        boolean zR2222 = afvVar.r("shouldVibrate");
        afvVarG = afvVar.g("previousInstance");
        if (afvVarG == null) {
        }
        afvVarG2 = afvVar.g("nextInstance");
        if (afvVarG2 == null) {
        }
        int iD3222 = (int) afvVar.d("computingDevice");
        ahb ahbVar222 = new ahb(strL, strK);
        ahbVar222.d(iB);
        ahbVar222.b(jC);
        ahbVar222.e(jE);
        ahbVar222.g(str7);
        ahbVar222.a(listAsList);
        ahbVar222.c(str8);
        ahbVar222.f(str2);
        ahbVar222.i(str);
        ahbVar222.h(arrayList2);
        ahbVar222.a = z;
        if (iArr4 == null) {
        }
        ahbVar222.b = iArr2;
        int i6222 = i;
        lcg.f(iD, i6222, 23, "hour");
        ahbVar222.c = iD;
        int i7222 = i2;
        lcg.f(i7222, i6222, 59, "minute");
        ahbVar222.d = i7222;
        if (str4 != null) {
        }
        ahbVar222.e = str4;
        if (str5 != null) {
        }
        ahbVar222.f = str5;
        ahbVar222.g = str6;
        ahbVar222.h = alarmInstance2;
        ahbVar222.i = alarmInstance3;
        return new Alarm(ahbVar222.s, ahbVar222.t, ahbVar222.u, ahbVar222.v, ahbVar222.w, ahbVar222.x, ahbVar222.y, ahbVar222.z, ahbVar222.A, ahbVar222.B, ahbVar222.C, ahbVar222.a, ahbVar222.b, ahbVar222.c, ahbVar222.d, ahbVar222.e, ahbVar222.f, ahbVar222.g, zR2222, ahbVar222.h, ahbVar222.i, iD3222);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:Alarm";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final List e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PotentialAction.class);
        arrayList.add(AlarmInstance.class);
        return arrayList;
    }
}
