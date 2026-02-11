package androidx.appsearch.builtintypes;

import defpackage.aez;
import defpackage.afb;
import defpackage.afe;
import defpackage.afg;
import defpackage.afj;
import defpackage.afm;
import defpackage.afo;
import defpackage.afq;
import defpackage.afs;
import defpackage.afu;
import defpackage.afv;
import defpackage.ahm;
import defpackage.akd;
import defpackage.lcg;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__SportsEvent, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__SportsEvent implements afq<SportsEvent> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:SportsEvent");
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
        afj afjVar = new afj("startDate");
        afjVar.b(2);
        afjVar.c(0);
        afbVar.c(afjVar.a());
        afj afjVar2 = new afj("endDate");
        afjVar2.b(2);
        afjVar2.c(0);
        afbVar.c(afjVar2.a());
        afj afjVar3 = new afj("duration");
        afjVar3.b(2);
        afjVar3.c(0);
        afbVar.c(afjVar3.a());
        afm afmVar6 = new afm("location");
        afmVar6.b(2);
        afmVar6.e(0);
        afmVar6.c(0);
        afmVar6.d(0);
        afbVar.c(afmVar6.a());
        afe afeVar2 = new afe("logo", "builtin:ImageObject");
        afeVar2.b(2);
        afeVar2.a = false;
        afbVar.c(afeVar2.a());
        afm afmVar7 = new afm("sport");
        afmVar7.b(2);
        afmVar7.e(0);
        afmVar7.c(0);
        afmVar7.d(0);
        afbVar.c(afmVar7.a());
        afe afeVar3 = new afe("organizer", "builtin:Organization");
        afeVar3.b(2);
        afeVar3.a = false;
        afbVar.c(afeVar3.a());
        afj afjVar4 = new afj("sportsEventStatus");
        afjVar4.b(2);
        afjVar4.c(0);
        afbVar.c(afjVar4.a());
        afm afmVar8 = new afm("sportsEventStatusLabel");
        afmVar8.b(2);
        afmVar8.e(0);
        afmVar8.c(0);
        afmVar8.d(0);
        afbVar.c(afmVar8.a());
        afm afmVar9 = new afm("gameTemporalState");
        afmVar9.b(2);
        afmVar9.e(0);
        afmVar9.c(0);
        afmVar9.d(0);
        afbVar.c(afmVar9.a());
        afm afmVar10 = new afm("notableDetail");
        afmVar10.b(2);
        afmVar10.e(0);
        afmVar10.c(0);
        afmVar10.d(0);
        afbVar.c(afmVar10.a());
        afe afeVar4 = new afe("homeTeam", "builtin:SportsTeam");
        afeVar4.b(2);
        afeVar4.a = false;
        afbVar.c(afeVar4.a());
        afm afmVar11 = new afm("homeTeamScore");
        afmVar11.b(2);
        afmVar11.e(0);
        afmVar11.c(0);
        afmVar11.d(0);
        afbVar.c(afmVar11.a());
        afm afmVar12 = new afm("homeTeamAccessoryScore");
        afmVar12.b(2);
        afmVar12.e(0);
        afmVar12.c(0);
        afmVar12.d(0);
        afbVar.c(afmVar12.a());
        afg afgVar = new afg("homeTeamWinProbability");
        afgVar.b(2);
        afbVar.c(afgVar.a());
        afe afeVar5 = new afe("awayTeam", "builtin:SportsTeam");
        afeVar5.b(2);
        afeVar5.a = false;
        afbVar.c(afeVar5.a());
        afm afmVar13 = new afm("awayTeamScore");
        afmVar13.b(2);
        afmVar13.e(0);
        afmVar13.c(0);
        afmVar13.d(0);
        afbVar.c(afmVar13.a());
        afm afmVar14 = new afm("awayTeamAccessoryScore");
        afmVar14.b(2);
        afmVar14.e(0);
        afmVar14.c(0);
        afmVar14.d(0);
        afbVar.c(afmVar14.a());
        afg afgVar2 = new afg("awayTeamWinProbability");
        afgVar2.b(2);
        afbVar.c(afgVar2.a());
        aez aezVar = new aez("placeHomeTeamAtStart");
        aezVar.b(2);
        afbVar.c(aezVar.a());
        afj afjVar5 = new afj("result");
        afjVar5.b(2);
        afjVar5.c(0);
        afbVar.c(afjVar5.a());
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        SportsEvent sportsEvent = (SportsEvent) obj;
        afu afuVar = new afu(sportsEvent.v, sportsEvent.w, "builtin:SportsEvent");
        afuVar.c(sportsEvent.x);
        afuVar.g(sportsEvent.y);
        afuVar.d(sportsEvent.z);
        String str = sportsEvent.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List list = sportsEvent.B;
        if (list != null) {
            afuVar.b("alternateNames", (String[]) list.toArray(new String[0]));
        }
        String str2 = sportsEvent.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = sportsEvent.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = sportsEvent.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list2 = sportsEvent.F;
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
        afuVar.k("startDate", sportsEvent.a.toEpochMilli());
        Instant instant = sportsEvent.b;
        if (instant != null) {
            afuVar.k("endDate", instant.toEpochMilli());
        }
        Duration duration = sportsEvent.c;
        if (duration != null) {
            afuVar.k("duration", duration.toMillis());
        }
        String str5 = sportsEvent.d;
        if (str5 != null) {
            afuVar.b("location", str5);
        }
        ImageObject imageObject = sportsEvent.e;
        if (imageObject != null) {
            afuVar.a("logo", afv.f(imageObject));
        }
        afuVar.b("sport", sportsEvent.f);
        Organization organization = sportsEvent.g;
        if (organization != null) {
            afuVar.a("organizer", afv.f(organization));
        }
        afuVar.k("sportsEventStatus", sportsEvent.h);
        String str6 = sportsEvent.i;
        if (str6 != null) {
            afuVar.b("sportsEventStatusLabel", str6);
        }
        String str7 = sportsEvent.j;
        if (str7 != null) {
            afuVar.b("gameTemporalState", str7);
        }
        String str8 = sportsEvent.k;
        if (str8 != null) {
            afuVar.b("notableDetail", str8);
        }
        afuVar.a("homeTeam", afv.f(sportsEvent.l));
        String str9 = sportsEvent.m;
        if (str9 != null) {
            afuVar.b("homeTeamScore", str9);
        }
        String str10 = sportsEvent.n;
        if (str10 != null) {
            afuVar.b("homeTeamAccessoryScore", str10);
        }
        afuVar.j("homeTeamWinProbability", sportsEvent.o);
        afuVar.a("awayTeam", afv.f(sportsEvent.p));
        String str11 = sportsEvent.q;
        if (str11 != null) {
            afuVar.b("awayTeamScore", str11);
        }
        String str12 = sportsEvent.r;
        if (str12 != null) {
            afuVar.b("awayTeamAccessoryScore", str12);
        }
        afuVar.j("awayTeamWinProbability", sportsEvent.s);
        afuVar.h("placeHomeTeamAtStart", sportsEvent.t);
        afuVar.k("result", sportsEvent.u);
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0188  */
    @Override // defpackage.afq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object c(afv afvVar, afs afsVar) {
        int i;
        afv[] afvVarArrT;
        String str;
        String str2;
        ArrayList arrayList;
        String[] strArrU;
        Instant instant;
        afv afvVarG;
        String str3;
        ImageObject imageObject;
        String[] strArrU2;
        ImageObject imageObject2;
        afv afvVarG2;
        String str4;
        Organization organization;
        String[] strArrU3;
        Organization organization2;
        String[] strArrU4;
        String str5;
        String[] strArrU5;
        String str6;
        afv afvVarG3;
        String str7;
        SportsTeam sportsTeam;
        String[] strArrU6;
        SportsTeam sportsTeam2;
        String[] strArrU7;
        String str8;
        afv afvVarG4;
        String str9;
        SportsTeam sportsTeam3;
        String[] strArrU8;
        SportsTeam sportsTeam4;
        String strL = afvVar.l();
        String strK = afvVar.k();
        int iB = afvVar.b();
        long jC = afvVar.c();
        long jE = afvVar.e();
        String[] strArrU9 = afvVar.u("name");
        String str10 = (strArrU9 == null || strArrU9.length == 0) ? null : strArrU9[0];
        String[] strArrU10 = afvVar.u("alternateNames");
        List listAsList = strArrU10 != null ? Arrays.asList(strArrU10) : null;
        String[] strArrU11 = afvVar.u("description");
        String str11 = (strArrU11 == null || strArrU11.length == 0) ? null : strArrU11[0];
        String[] strArrU12 = afvVar.u("image");
        String str12 = (strArrU12 == null || strArrU12.length == 0) ? null : strArrU12[0];
        String[] strArrU13 = afvVar.u("url");
        if (strArrU13 != null) {
            i = 0;
            String str13 = strArrU13.length != 0 ? strArrU13[0] : null;
            afvVarArrT = afvVar.t("potentialActions");
            if (afvVarArrT == null) {
                str = strK;
                arrayList = new ArrayList(afvVarArrT.length);
                str2 = strL;
                for (int i2 = i; i2 < afvVarArrT.length; i2++) {
                    arrayList.add((PotentialAction) afvVarArrT[i2].j(PotentialAction.class, afsVar));
                }
            } else {
                str = strK;
                str2 = strL;
                arrayList = null;
            }
            Instant instantA = akd.a(afvVar.d("startDate"));
            Instant instantA2 = akd.a(afvVar.d("endDate"));
            Duration durationOfMillis = Duration.ofMillis(afvVar.d("duration"));
            strArrU = afvVar.u("location");
            if (strArrU == null) {
                instant = instantA;
                String str14 = strArrU.length != 0 ? strArrU[i] : null;
                afvVarG = afvVar.g("logo");
                if (afvVarG != null) {
                    str3 = str14;
                    imageObject = (ImageObject) afvVarG.j(ImageObject.class, afsVar);
                } else {
                    str3 = str14;
                    imageObject = null;
                }
                strArrU2 = afvVar.u("sport");
                if (strArrU2 != null) {
                    imageObject2 = imageObject;
                    String str15 = strArrU2.length != 0 ? strArrU2[i] : null;
                    afvVarG2 = afvVar.g("organizer");
                    if (afvVarG2 == null) {
                        str4 = str15;
                        organization = (Organization) afvVarG2.j(Organization.class, afsVar);
                    } else {
                        str4 = str15;
                        organization = null;
                    }
                    String str16 = str11;
                    String str17 = str12;
                    long jD = afvVar.d("sportsEventStatus");
                    strArrU3 = afvVar.u("sportsEventStatusLabel");
                    if (strArrU3 == null) {
                        organization2 = organization;
                        String str18 = strArrU3.length != 0 ? strArrU3[i] : null;
                        strArrU4 = afvVar.u("gameTemporalState");
                        if (strArrU4 != null) {
                            str5 = str18;
                            String str19 = strArrU4.length != 0 ? strArrU4[i] : null;
                            strArrU5 = afvVar.u("notableDetail");
                            if (strArrU5 == null) {
                                str6 = str19;
                                String str20 = strArrU5.length != 0 ? strArrU5[i] : null;
                                afvVarG3 = afvVar.g("homeTeam");
                                if (afvVarG3 != null) {
                                    str7 = str20;
                                    sportsTeam = (SportsTeam) afvVarG3.j(SportsTeam.class, afsVar);
                                } else {
                                    str7 = str20;
                                    sportsTeam = null;
                                }
                                strArrU6 = afvVar.u("homeTeamScore");
                                if (strArrU6 != null) {
                                    sportsTeam2 = sportsTeam;
                                    String str21 = strArrU6.length != 0 ? strArrU6[i] : null;
                                    strArrU7 = afvVar.u("homeTeamAccessoryScore");
                                    if (strArrU7 == null) {
                                        str8 = str21;
                                        String str22 = strArrU7.length != 0 ? strArrU7[i] : null;
                                        double dA = afvVar.a("homeTeamWinProbability");
                                        String str23 = str22;
                                        afvVarG4 = afvVar.g("awayTeam");
                                        if (afvVarG4 != null) {
                                            str9 = "homeTeamWinProbability";
                                            sportsTeam3 = (SportsTeam) afvVarG4.j(SportsTeam.class, afsVar);
                                        } else {
                                            str9 = "homeTeamWinProbability";
                                            sportsTeam3 = null;
                                        }
                                        String[] strArrU14 = afvVar.u("awayTeamScore");
                                        String str24 = (strArrU14 == null || strArrU14.length == 0) ? null : strArrU14[i];
                                        strArrU8 = afvVar.u("awayTeamAccessoryScore");
                                        if (strArrU8 != null) {
                                            sportsTeam4 = sportsTeam3;
                                            String str25 = strArrU8.length != 0 ? strArrU8[i] : null;
                                            double dA2 = afvVar.a("awayTeamWinProbability");
                                            boolean zR = afvVar.r("placeHomeTeamAtStart");
                                            long jD2 = afvVar.d("result");
                                            ahm ahmVar = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                                            ahmVar.d(iB);
                                            ahmVar.b(jC);
                                            ahmVar.e(jE);
                                            ahmVar.g(str10);
                                            ahmVar.a(listAsList);
                                            ahmVar.c(str16);
                                            ahmVar.f(str17);
                                            ahmVar.i(str13);
                                            ahmVar.h(arrayList);
                                            ahmVar.b = instantA2;
                                            ahmVar.c = durationOfMillis;
                                            ahmVar.d = str3;
                                            ahmVar.e = imageObject2;
                                            ahmVar.g = organization2;
                                            ahmVar.h = jD;
                                            ahmVar.i = str5;
                                            ahmVar.j = str6;
                                            ahmVar.k = str7;
                                            ahmVar.m = str8;
                                            ahmVar.n = str23;
                                            lcg.e(dA, str9);
                                            ahmVar.o = dA;
                                            ahmVar.q = str24;
                                            ahmVar.r = str25;
                                            lcg.e(dA2, "awayTeamWinProbability");
                                            return new SportsEvent(ahmVar.s, ahmVar.t, ahmVar.u, ahmVar.v, ahmVar.w, ahmVar.x, ahmVar.y, ahmVar.z, ahmVar.A, ahmVar.B, ahmVar.C, ahmVar.a, ahmVar.b, ahmVar.c, ahmVar.d, ahmVar.e, ahmVar.f, ahmVar.g, ahmVar.h, ahmVar.i, ahmVar.j, ahmVar.k, ahmVar.l, ahmVar.m, ahmVar.n, ahmVar.o, ahmVar.p, ahmVar.q, ahmVar.r, dA2, zR, jD2);
                                        }
                                        sportsTeam4 = sportsTeam3;
                                        double dA22 = afvVar.a("awayTeamWinProbability");
                                        boolean zR2 = afvVar.r("placeHomeTeamAtStart");
                                        long jD22 = afvVar.d("result");
                                        ahm ahmVar2 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                                        ahmVar2.d(iB);
                                        ahmVar2.b(jC);
                                        ahmVar2.e(jE);
                                        ahmVar2.g(str10);
                                        ahmVar2.a(listAsList);
                                        ahmVar2.c(str16);
                                        ahmVar2.f(str17);
                                        ahmVar2.i(str13);
                                        ahmVar2.h(arrayList);
                                        ahmVar2.b = instantA2;
                                        ahmVar2.c = durationOfMillis;
                                        ahmVar2.d = str3;
                                        ahmVar2.e = imageObject2;
                                        ahmVar2.g = organization2;
                                        ahmVar2.h = jD;
                                        ahmVar2.i = str5;
                                        ahmVar2.j = str6;
                                        ahmVar2.k = str7;
                                        ahmVar2.m = str8;
                                        ahmVar2.n = str23;
                                        lcg.e(dA, str9);
                                        ahmVar2.o = dA;
                                        ahmVar2.q = str24;
                                        ahmVar2.r = str25;
                                        lcg.e(dA22, "awayTeamWinProbability");
                                        return new SportsEvent(ahmVar2.s, ahmVar2.t, ahmVar2.u, ahmVar2.v, ahmVar2.w, ahmVar2.x, ahmVar2.y, ahmVar2.z, ahmVar2.A, ahmVar2.B, ahmVar2.C, ahmVar2.a, ahmVar2.b, ahmVar2.c, ahmVar2.d, ahmVar2.e, ahmVar2.f, ahmVar2.g, ahmVar2.h, ahmVar2.i, ahmVar2.j, ahmVar2.k, ahmVar2.l, ahmVar2.m, ahmVar2.n, ahmVar2.o, ahmVar2.p, ahmVar2.q, ahmVar2.r, dA22, zR2, jD22);
                                    }
                                    str8 = str21;
                                    double dA3 = afvVar.a("homeTeamWinProbability");
                                    String str232 = str22;
                                    afvVarG4 = afvVar.g("awayTeam");
                                    if (afvVarG4 != null) {
                                    }
                                    String[] strArrU142 = afvVar.u("awayTeamScore");
                                    if (strArrU142 == null) {
                                    }
                                    strArrU8 = afvVar.u("awayTeamAccessoryScore");
                                    if (strArrU8 != null) {
                                    }
                                    double dA222 = afvVar.a("awayTeamWinProbability");
                                    boolean zR22 = afvVar.r("placeHomeTeamAtStart");
                                    long jD222 = afvVar.d("result");
                                    ahm ahmVar22 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                                    ahmVar22.d(iB);
                                    ahmVar22.b(jC);
                                    ahmVar22.e(jE);
                                    ahmVar22.g(str10);
                                    ahmVar22.a(listAsList);
                                    ahmVar22.c(str16);
                                    ahmVar22.f(str17);
                                    ahmVar22.i(str13);
                                    ahmVar22.h(arrayList);
                                    ahmVar22.b = instantA2;
                                    ahmVar22.c = durationOfMillis;
                                    ahmVar22.d = str3;
                                    ahmVar22.e = imageObject2;
                                    ahmVar22.g = organization2;
                                    ahmVar22.h = jD;
                                    ahmVar22.i = str5;
                                    ahmVar22.j = str6;
                                    ahmVar22.k = str7;
                                    ahmVar22.m = str8;
                                    ahmVar22.n = str232;
                                    lcg.e(dA3, str9);
                                    ahmVar22.o = dA3;
                                    ahmVar22.q = str24;
                                    ahmVar22.r = str25;
                                    lcg.e(dA222, "awayTeamWinProbability");
                                    return new SportsEvent(ahmVar22.s, ahmVar22.t, ahmVar22.u, ahmVar22.v, ahmVar22.w, ahmVar22.x, ahmVar22.y, ahmVar22.z, ahmVar22.A, ahmVar22.B, ahmVar22.C, ahmVar22.a, ahmVar22.b, ahmVar22.c, ahmVar22.d, ahmVar22.e, ahmVar22.f, ahmVar22.g, ahmVar22.h, ahmVar22.i, ahmVar22.j, ahmVar22.k, ahmVar22.l, ahmVar22.m, ahmVar22.n, ahmVar22.o, ahmVar22.p, ahmVar22.q, ahmVar22.r, dA222, zR22, jD222);
                                }
                                sportsTeam2 = sportsTeam;
                                strArrU7 = afvVar.u("homeTeamAccessoryScore");
                                if (strArrU7 == null) {
                                }
                                double dA32 = afvVar.a("homeTeamWinProbability");
                                String str2322 = str22;
                                afvVarG4 = afvVar.g("awayTeam");
                                if (afvVarG4 != null) {
                                }
                                String[] strArrU1422 = afvVar.u("awayTeamScore");
                                if (strArrU1422 == null) {
                                }
                                strArrU8 = afvVar.u("awayTeamAccessoryScore");
                                if (strArrU8 != null) {
                                }
                                double dA2222 = afvVar.a("awayTeamWinProbability");
                                boolean zR222 = afvVar.r("placeHomeTeamAtStart");
                                long jD2222 = afvVar.d("result");
                                ahm ahmVar222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                                ahmVar222.d(iB);
                                ahmVar222.b(jC);
                                ahmVar222.e(jE);
                                ahmVar222.g(str10);
                                ahmVar222.a(listAsList);
                                ahmVar222.c(str16);
                                ahmVar222.f(str17);
                                ahmVar222.i(str13);
                                ahmVar222.h(arrayList);
                                ahmVar222.b = instantA2;
                                ahmVar222.c = durationOfMillis;
                                ahmVar222.d = str3;
                                ahmVar222.e = imageObject2;
                                ahmVar222.g = organization2;
                                ahmVar222.h = jD;
                                ahmVar222.i = str5;
                                ahmVar222.j = str6;
                                ahmVar222.k = str7;
                                ahmVar222.m = str8;
                                ahmVar222.n = str2322;
                                lcg.e(dA32, str9);
                                ahmVar222.o = dA32;
                                ahmVar222.q = str24;
                                ahmVar222.r = str25;
                                lcg.e(dA2222, "awayTeamWinProbability");
                                return new SportsEvent(ahmVar222.s, ahmVar222.t, ahmVar222.u, ahmVar222.v, ahmVar222.w, ahmVar222.x, ahmVar222.y, ahmVar222.z, ahmVar222.A, ahmVar222.B, ahmVar222.C, ahmVar222.a, ahmVar222.b, ahmVar222.c, ahmVar222.d, ahmVar222.e, ahmVar222.f, ahmVar222.g, ahmVar222.h, ahmVar222.i, ahmVar222.j, ahmVar222.k, ahmVar222.l, ahmVar222.m, ahmVar222.n, ahmVar222.o, ahmVar222.p, ahmVar222.q, ahmVar222.r, dA2222, zR222, jD2222);
                            }
                            str6 = str19;
                            afvVarG3 = afvVar.g("homeTeam");
                            if (afvVarG3 != null) {
                            }
                            strArrU6 = afvVar.u("homeTeamScore");
                            if (strArrU6 != null) {
                            }
                            strArrU7 = afvVar.u("homeTeamAccessoryScore");
                            if (strArrU7 == null) {
                            }
                            double dA322 = afvVar.a("homeTeamWinProbability");
                            String str23222 = str22;
                            afvVarG4 = afvVar.g("awayTeam");
                            if (afvVarG4 != null) {
                            }
                            String[] strArrU14222 = afvVar.u("awayTeamScore");
                            if (strArrU14222 == null) {
                            }
                            strArrU8 = afvVar.u("awayTeamAccessoryScore");
                            if (strArrU8 != null) {
                            }
                            double dA22222 = afvVar.a("awayTeamWinProbability");
                            boolean zR2222 = afvVar.r("placeHomeTeamAtStart");
                            long jD22222 = afvVar.d("result");
                            ahm ahmVar2222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                            ahmVar2222.d(iB);
                            ahmVar2222.b(jC);
                            ahmVar2222.e(jE);
                            ahmVar2222.g(str10);
                            ahmVar2222.a(listAsList);
                            ahmVar2222.c(str16);
                            ahmVar2222.f(str17);
                            ahmVar2222.i(str13);
                            ahmVar2222.h(arrayList);
                            ahmVar2222.b = instantA2;
                            ahmVar2222.c = durationOfMillis;
                            ahmVar2222.d = str3;
                            ahmVar2222.e = imageObject2;
                            ahmVar2222.g = organization2;
                            ahmVar2222.h = jD;
                            ahmVar2222.i = str5;
                            ahmVar2222.j = str6;
                            ahmVar2222.k = str7;
                            ahmVar2222.m = str8;
                            ahmVar2222.n = str23222;
                            lcg.e(dA322, str9);
                            ahmVar2222.o = dA322;
                            ahmVar2222.q = str24;
                            ahmVar2222.r = str25;
                            lcg.e(dA22222, "awayTeamWinProbability");
                            return new SportsEvent(ahmVar2222.s, ahmVar2222.t, ahmVar2222.u, ahmVar2222.v, ahmVar2222.w, ahmVar2222.x, ahmVar2222.y, ahmVar2222.z, ahmVar2222.A, ahmVar2222.B, ahmVar2222.C, ahmVar2222.a, ahmVar2222.b, ahmVar2222.c, ahmVar2222.d, ahmVar2222.e, ahmVar2222.f, ahmVar2222.g, ahmVar2222.h, ahmVar2222.i, ahmVar2222.j, ahmVar2222.k, ahmVar2222.l, ahmVar2222.m, ahmVar2222.n, ahmVar2222.o, ahmVar2222.p, ahmVar2222.q, ahmVar2222.r, dA22222, zR2222, jD22222);
                        }
                        str5 = str18;
                        strArrU5 = afvVar.u("notableDetail");
                        if (strArrU5 == null) {
                        }
                        afvVarG3 = afvVar.g("homeTeam");
                        if (afvVarG3 != null) {
                        }
                        strArrU6 = afvVar.u("homeTeamScore");
                        if (strArrU6 != null) {
                        }
                        strArrU7 = afvVar.u("homeTeamAccessoryScore");
                        if (strArrU7 == null) {
                        }
                        double dA3222 = afvVar.a("homeTeamWinProbability");
                        String str232222 = str22;
                        afvVarG4 = afvVar.g("awayTeam");
                        if (afvVarG4 != null) {
                        }
                        String[] strArrU142222 = afvVar.u("awayTeamScore");
                        if (strArrU142222 == null) {
                        }
                        strArrU8 = afvVar.u("awayTeamAccessoryScore");
                        if (strArrU8 != null) {
                        }
                        double dA222222 = afvVar.a("awayTeamWinProbability");
                        boolean zR22222 = afvVar.r("placeHomeTeamAtStart");
                        long jD222222 = afvVar.d("result");
                        ahm ahmVar22222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                        ahmVar22222.d(iB);
                        ahmVar22222.b(jC);
                        ahmVar22222.e(jE);
                        ahmVar22222.g(str10);
                        ahmVar22222.a(listAsList);
                        ahmVar22222.c(str16);
                        ahmVar22222.f(str17);
                        ahmVar22222.i(str13);
                        ahmVar22222.h(arrayList);
                        ahmVar22222.b = instantA2;
                        ahmVar22222.c = durationOfMillis;
                        ahmVar22222.d = str3;
                        ahmVar22222.e = imageObject2;
                        ahmVar22222.g = organization2;
                        ahmVar22222.h = jD;
                        ahmVar22222.i = str5;
                        ahmVar22222.j = str6;
                        ahmVar22222.k = str7;
                        ahmVar22222.m = str8;
                        ahmVar22222.n = str232222;
                        lcg.e(dA3222, str9);
                        ahmVar22222.o = dA3222;
                        ahmVar22222.q = str24;
                        ahmVar22222.r = str25;
                        lcg.e(dA222222, "awayTeamWinProbability");
                        return new SportsEvent(ahmVar22222.s, ahmVar22222.t, ahmVar22222.u, ahmVar22222.v, ahmVar22222.w, ahmVar22222.x, ahmVar22222.y, ahmVar22222.z, ahmVar22222.A, ahmVar22222.B, ahmVar22222.C, ahmVar22222.a, ahmVar22222.b, ahmVar22222.c, ahmVar22222.d, ahmVar22222.e, ahmVar22222.f, ahmVar22222.g, ahmVar22222.h, ahmVar22222.i, ahmVar22222.j, ahmVar22222.k, ahmVar22222.l, ahmVar22222.m, ahmVar22222.n, ahmVar22222.o, ahmVar22222.p, ahmVar22222.q, ahmVar22222.r, dA222222, zR22222, jD222222);
                    }
                    organization2 = organization;
                    strArrU4 = afvVar.u("gameTemporalState");
                    if (strArrU4 != null) {
                    }
                    strArrU5 = afvVar.u("notableDetail");
                    if (strArrU5 == null) {
                    }
                    afvVarG3 = afvVar.g("homeTeam");
                    if (afvVarG3 != null) {
                    }
                    strArrU6 = afvVar.u("homeTeamScore");
                    if (strArrU6 != null) {
                    }
                    strArrU7 = afvVar.u("homeTeamAccessoryScore");
                    if (strArrU7 == null) {
                    }
                    double dA32222 = afvVar.a("homeTeamWinProbability");
                    String str2322222 = str22;
                    afvVarG4 = afvVar.g("awayTeam");
                    if (afvVarG4 != null) {
                    }
                    String[] strArrU1422222 = afvVar.u("awayTeamScore");
                    if (strArrU1422222 == null) {
                    }
                    strArrU8 = afvVar.u("awayTeamAccessoryScore");
                    if (strArrU8 != null) {
                    }
                    double dA2222222 = afvVar.a("awayTeamWinProbability");
                    boolean zR222222 = afvVar.r("placeHomeTeamAtStart");
                    long jD2222222 = afvVar.d("result");
                    ahm ahmVar222222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                    ahmVar222222.d(iB);
                    ahmVar222222.b(jC);
                    ahmVar222222.e(jE);
                    ahmVar222222.g(str10);
                    ahmVar222222.a(listAsList);
                    ahmVar222222.c(str16);
                    ahmVar222222.f(str17);
                    ahmVar222222.i(str13);
                    ahmVar222222.h(arrayList);
                    ahmVar222222.b = instantA2;
                    ahmVar222222.c = durationOfMillis;
                    ahmVar222222.d = str3;
                    ahmVar222222.e = imageObject2;
                    ahmVar222222.g = organization2;
                    ahmVar222222.h = jD;
                    ahmVar222222.i = str5;
                    ahmVar222222.j = str6;
                    ahmVar222222.k = str7;
                    ahmVar222222.m = str8;
                    ahmVar222222.n = str2322222;
                    lcg.e(dA32222, str9);
                    ahmVar222222.o = dA32222;
                    ahmVar222222.q = str24;
                    ahmVar222222.r = str25;
                    lcg.e(dA2222222, "awayTeamWinProbability");
                    return new SportsEvent(ahmVar222222.s, ahmVar222222.t, ahmVar222222.u, ahmVar222222.v, ahmVar222222.w, ahmVar222222.x, ahmVar222222.y, ahmVar222222.z, ahmVar222222.A, ahmVar222222.B, ahmVar222222.C, ahmVar222222.a, ahmVar222222.b, ahmVar222222.c, ahmVar222222.d, ahmVar222222.e, ahmVar222222.f, ahmVar222222.g, ahmVar222222.h, ahmVar222222.i, ahmVar222222.j, ahmVar222222.k, ahmVar222222.l, ahmVar222222.m, ahmVar222222.n, ahmVar222222.o, ahmVar222222.p, ahmVar222222.q, ahmVar222222.r, dA2222222, zR222222, jD2222222);
                }
                imageObject2 = imageObject;
                afvVarG2 = afvVar.g("organizer");
                if (afvVarG2 == null) {
                }
                String str162 = str11;
                String str172 = str12;
                long jD3 = afvVar.d("sportsEventStatus");
                strArrU3 = afvVar.u("sportsEventStatusLabel");
                if (strArrU3 == null) {
                }
                strArrU4 = afvVar.u("gameTemporalState");
                if (strArrU4 != null) {
                }
                strArrU5 = afvVar.u("notableDetail");
                if (strArrU5 == null) {
                }
                afvVarG3 = afvVar.g("homeTeam");
                if (afvVarG3 != null) {
                }
                strArrU6 = afvVar.u("homeTeamScore");
                if (strArrU6 != null) {
                }
                strArrU7 = afvVar.u("homeTeamAccessoryScore");
                if (strArrU7 == null) {
                }
                double dA322222 = afvVar.a("homeTeamWinProbability");
                String str23222222 = str22;
                afvVarG4 = afvVar.g("awayTeam");
                if (afvVarG4 != null) {
                }
                String[] strArrU14222222 = afvVar.u("awayTeamScore");
                if (strArrU14222222 == null) {
                }
                strArrU8 = afvVar.u("awayTeamAccessoryScore");
                if (strArrU8 != null) {
                }
                double dA22222222 = afvVar.a("awayTeamWinProbability");
                boolean zR2222222 = afvVar.r("placeHomeTeamAtStart");
                long jD22222222 = afvVar.d("result");
                ahm ahmVar2222222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
                ahmVar2222222.d(iB);
                ahmVar2222222.b(jC);
                ahmVar2222222.e(jE);
                ahmVar2222222.g(str10);
                ahmVar2222222.a(listAsList);
                ahmVar2222222.c(str162);
                ahmVar2222222.f(str172);
                ahmVar2222222.i(str13);
                ahmVar2222222.h(arrayList);
                ahmVar2222222.b = instantA2;
                ahmVar2222222.c = durationOfMillis;
                ahmVar2222222.d = str3;
                ahmVar2222222.e = imageObject2;
                ahmVar2222222.g = organization2;
                ahmVar2222222.h = jD3;
                ahmVar2222222.i = str5;
                ahmVar2222222.j = str6;
                ahmVar2222222.k = str7;
                ahmVar2222222.m = str8;
                ahmVar2222222.n = str23222222;
                lcg.e(dA322222, str9);
                ahmVar2222222.o = dA322222;
                ahmVar2222222.q = str24;
                ahmVar2222222.r = str25;
                lcg.e(dA22222222, "awayTeamWinProbability");
                return new SportsEvent(ahmVar2222222.s, ahmVar2222222.t, ahmVar2222222.u, ahmVar2222222.v, ahmVar2222222.w, ahmVar2222222.x, ahmVar2222222.y, ahmVar2222222.z, ahmVar2222222.A, ahmVar2222222.B, ahmVar2222222.C, ahmVar2222222.a, ahmVar2222222.b, ahmVar2222222.c, ahmVar2222222.d, ahmVar2222222.e, ahmVar2222222.f, ahmVar2222222.g, ahmVar2222222.h, ahmVar2222222.i, ahmVar2222222.j, ahmVar2222222.k, ahmVar2222222.l, ahmVar2222222.m, ahmVar2222222.n, ahmVar2222222.o, ahmVar2222222.p, ahmVar2222222.q, ahmVar2222222.r, dA22222222, zR2222222, jD22222222);
            }
            instant = instantA;
            afvVarG = afvVar.g("logo");
            if (afvVarG != null) {
            }
            strArrU2 = afvVar.u("sport");
            if (strArrU2 != null) {
            }
            afvVarG2 = afvVar.g("organizer");
            if (afvVarG2 == null) {
            }
            String str1622 = str11;
            String str1722 = str12;
            long jD32 = afvVar.d("sportsEventStatus");
            strArrU3 = afvVar.u("sportsEventStatusLabel");
            if (strArrU3 == null) {
            }
            strArrU4 = afvVar.u("gameTemporalState");
            if (strArrU4 != null) {
            }
            strArrU5 = afvVar.u("notableDetail");
            if (strArrU5 == null) {
            }
            afvVarG3 = afvVar.g("homeTeam");
            if (afvVarG3 != null) {
            }
            strArrU6 = afvVar.u("homeTeamScore");
            if (strArrU6 != null) {
            }
            strArrU7 = afvVar.u("homeTeamAccessoryScore");
            if (strArrU7 == null) {
            }
            double dA3222222 = afvVar.a("homeTeamWinProbability");
            String str232222222 = str22;
            afvVarG4 = afvVar.g("awayTeam");
            if (afvVarG4 != null) {
            }
            String[] strArrU142222222 = afvVar.u("awayTeamScore");
            if (strArrU142222222 == null) {
            }
            strArrU8 = afvVar.u("awayTeamAccessoryScore");
            if (strArrU8 != null) {
            }
            double dA222222222 = afvVar.a("awayTeamWinProbability");
            boolean zR22222222 = afvVar.r("placeHomeTeamAtStart");
            long jD222222222 = afvVar.d("result");
            ahm ahmVar22222222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
            ahmVar22222222.d(iB);
            ahmVar22222222.b(jC);
            ahmVar22222222.e(jE);
            ahmVar22222222.g(str10);
            ahmVar22222222.a(listAsList);
            ahmVar22222222.c(str1622);
            ahmVar22222222.f(str1722);
            ahmVar22222222.i(str13);
            ahmVar22222222.h(arrayList);
            ahmVar22222222.b = instantA2;
            ahmVar22222222.c = durationOfMillis;
            ahmVar22222222.d = str3;
            ahmVar22222222.e = imageObject2;
            ahmVar22222222.g = organization2;
            ahmVar22222222.h = jD32;
            ahmVar22222222.i = str5;
            ahmVar22222222.j = str6;
            ahmVar22222222.k = str7;
            ahmVar22222222.m = str8;
            ahmVar22222222.n = str232222222;
            lcg.e(dA3222222, str9);
            ahmVar22222222.o = dA3222222;
            ahmVar22222222.q = str24;
            ahmVar22222222.r = str25;
            lcg.e(dA222222222, "awayTeamWinProbability");
            return new SportsEvent(ahmVar22222222.s, ahmVar22222222.t, ahmVar22222222.u, ahmVar22222222.v, ahmVar22222222.w, ahmVar22222222.x, ahmVar22222222.y, ahmVar22222222.z, ahmVar22222222.A, ahmVar22222222.B, ahmVar22222222.C, ahmVar22222222.a, ahmVar22222222.b, ahmVar22222222.c, ahmVar22222222.d, ahmVar22222222.e, ahmVar22222222.f, ahmVar22222222.g, ahmVar22222222.h, ahmVar22222222.i, ahmVar22222222.j, ahmVar22222222.k, ahmVar22222222.l, ahmVar22222222.m, ahmVar22222222.n, ahmVar22222222.o, ahmVar22222222.p, ahmVar22222222.q, ahmVar22222222.r, dA222222222, zR22222222, jD222222222);
        }
        i = 0;
        afvVarArrT = afvVar.t("potentialActions");
        if (afvVarArrT == null) {
        }
        Instant instantA3 = akd.a(afvVar.d("startDate"));
        Instant instantA22 = akd.a(afvVar.d("endDate"));
        Duration durationOfMillis2 = Duration.ofMillis(afvVar.d("duration"));
        strArrU = afvVar.u("location");
        if (strArrU == null) {
        }
        afvVarG = afvVar.g("logo");
        if (afvVarG != null) {
        }
        strArrU2 = afvVar.u("sport");
        if (strArrU2 != null) {
        }
        afvVarG2 = afvVar.g("organizer");
        if (afvVarG2 == null) {
        }
        String str16222 = str11;
        String str17222 = str12;
        long jD322 = afvVar.d("sportsEventStatus");
        strArrU3 = afvVar.u("sportsEventStatusLabel");
        if (strArrU3 == null) {
        }
        strArrU4 = afvVar.u("gameTemporalState");
        if (strArrU4 != null) {
        }
        strArrU5 = afvVar.u("notableDetail");
        if (strArrU5 == null) {
        }
        afvVarG3 = afvVar.g("homeTeam");
        if (afvVarG3 != null) {
        }
        strArrU6 = afvVar.u("homeTeamScore");
        if (strArrU6 != null) {
        }
        strArrU7 = afvVar.u("homeTeamAccessoryScore");
        if (strArrU7 == null) {
        }
        double dA32222222 = afvVar.a("homeTeamWinProbability");
        String str2322222222 = str22;
        afvVarG4 = afvVar.g("awayTeam");
        if (afvVarG4 != null) {
        }
        String[] strArrU1422222222 = afvVar.u("awayTeamScore");
        if (strArrU1422222222 == null) {
        }
        strArrU8 = afvVar.u("awayTeamAccessoryScore");
        if (strArrU8 != null) {
        }
        double dA2222222222 = afvVar.a("awayTeamWinProbability");
        boolean zR222222222 = afvVar.r("placeHomeTeamAtStart");
        long jD2222222222 = afvVar.d("result");
        ahm ahmVar222222222 = new ahm(str2, str, instant, str4, sportsTeam2, sportsTeam4);
        ahmVar222222222.d(iB);
        ahmVar222222222.b(jC);
        ahmVar222222222.e(jE);
        ahmVar222222222.g(str10);
        ahmVar222222222.a(listAsList);
        ahmVar222222222.c(str16222);
        ahmVar222222222.f(str17222);
        ahmVar222222222.i(str13);
        ahmVar222222222.h(arrayList);
        ahmVar222222222.b = instantA22;
        ahmVar222222222.c = durationOfMillis2;
        ahmVar222222222.d = str3;
        ahmVar222222222.e = imageObject2;
        ahmVar222222222.g = organization2;
        ahmVar222222222.h = jD322;
        ahmVar222222222.i = str5;
        ahmVar222222222.j = str6;
        ahmVar222222222.k = str7;
        ahmVar222222222.m = str8;
        ahmVar222222222.n = str2322222222;
        lcg.e(dA32222222, str9);
        ahmVar222222222.o = dA32222222;
        ahmVar222222222.q = str24;
        ahmVar222222222.r = str25;
        lcg.e(dA2222222222, "awayTeamWinProbability");
        return new SportsEvent(ahmVar222222222.s, ahmVar222222222.t, ahmVar222222222.u, ahmVar222222222.v, ahmVar222222222.w, ahmVar222222222.x, ahmVar222222222.y, ahmVar222222222.z, ahmVar222222222.A, ahmVar222222222.B, ahmVar222222222.C, ahmVar222222222.a, ahmVar222222222.b, ahmVar222222222.c, ahmVar222222222.d, ahmVar222222222.e, ahmVar222222222.f, ahmVar222222222.g, ahmVar222222222.h, ahmVar222222222.i, ahmVar222222222.j, ahmVar222222222.k, ahmVar222222222.l, ahmVar222222222.m, ahmVar222222222.n, ahmVar222222222.o, ahmVar222222222.p, ahmVar222222222.q, ahmVar222222222.r, dA2222222222, zR222222222, jD2222222222);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:SportsEvent";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final List e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PotentialAction.class);
        arrayList.add(ImageObject.class);
        arrayList.add(Organization.class);
        arrayList.add(SportsTeam.class);
        return arrayList;
    }
}
