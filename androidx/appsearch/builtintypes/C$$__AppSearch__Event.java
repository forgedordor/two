package androidx.appsearch.builtintypes;

import defpackage.afb;
import defpackage.afe;
import defpackage.afj;
import defpackage.afm;
import defpackage.afo;
import defpackage.afq;
import defpackage.afs;
import defpackage.afu;
import defpackage.afv;
import defpackage.ahh;
import defpackage.akd;
import j$.time.Duration;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__Event, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__Event implements afq<Event> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:Event");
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
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        Event event = (Event) obj;
        afu afuVar = new afu(event.v, event.w, "builtin:Event");
        afuVar.c(event.x);
        afuVar.g(event.y);
        afuVar.d(event.z);
        String str = event.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List listA = event.a();
        if (listA != null) {
            afuVar.b("alternateNames", (String[]) listA.toArray(new String[0]));
        }
        String str2 = event.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = event.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = event.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list = event.F;
        if (list != null) {
            afv[] afvVarArr = new afv[list.size()];
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                afvVarArr[i] = afv.f((PotentialAction) it.next());
                i++;
            }
            afuVar.a("potentialActions", afvVarArr);
        }
        afuVar.k("startDate", event.a.toEpochMilli());
        Instant instant = event.b;
        if (instant != null) {
            afuVar.k("endDate", instant.toEpochMilli());
        }
        Duration duration = event.c;
        if (duration != null) {
            afuVar.k("duration", duration.toMillis());
        }
        String str5 = event.d;
        if (str5 != null) {
            afuVar.b("location", str5);
        }
        ImageObject imageObject = event.e;
        if (imageObject != null) {
            afuVar.a("logo", afv.f(imageObject));
        }
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d9  */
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
        String strL = afvVar.l();
        String strK = afvVar.k();
        int iB = afvVar.b();
        long jC = afvVar.c();
        long jE = afvVar.e();
        String[] strArrU2 = afvVar.u("name");
        String str3 = (strArrU2 == null || strArrU2.length == 0) ? null : strArrU2[0];
        String[] strArrU3 = afvVar.u("alternateNames");
        List listAsList = strArrU3 != null ? Arrays.asList(strArrU3) : null;
        String[] strArrU4 = afvVar.u("description");
        String str4 = (strArrU4 == null || strArrU4.length == 0) ? null : strArrU4[0];
        String[] strArrU5 = afvVar.u("image");
        String str5 = (strArrU5 == null || strArrU5.length == 0) ? null : strArrU5[0];
        String[] strArrU6 = afvVar.u("url");
        if (strArrU6 != null) {
            i = 0;
            String str6 = strArrU6.length != 0 ? strArrU6[0] : null;
            afvVarArrT = afvVar.t("potentialActions");
            if (afvVarArrT == null) {
                str = str6;
                arrayList = new ArrayList(afvVarArrT.length);
                str2 = str5;
                for (int i2 = i; i2 < afvVarArrT.length; i2++) {
                    arrayList.add((PotentialAction) afvVarArrT[i2].j(PotentialAction.class, afsVar));
                }
            } else {
                str = str6;
                str2 = str5;
                arrayList = null;
            }
            Instant instantA = akd.a(afvVar.d("startDate"));
            Instant instantA2 = akd.a(afvVar.d("endDate"));
            Duration durationOfMillis = Duration.ofMillis(afvVar.d("duration"));
            strArrU = afvVar.u("location");
            if (strArrU == null) {
                instant = instantA2;
                String str7 = strArrU.length != 0 ? strArrU[i] : null;
                afv afvVarG = afvVar.g("logo");
                ImageObject imageObject = afvVarG != null ? (ImageObject) afvVarG.j(ImageObject.class, afsVar) : null;
                ahh ahhVar = new ahh(strL, strK, instantA);
                ahhVar.d(iB);
                ahhVar.b(jC);
                ahhVar.e(jE);
                ahhVar.g(str3);
                ahhVar.a(listAsList);
                ahhVar.c(str4);
                ahhVar.f(str2);
                ahhVar.i(str);
                ahhVar.h(arrayList);
                ahhVar.b = instant;
                ahhVar.c = durationOfMillis;
                ahhVar.d = str7;
                ahhVar.e = imageObject;
                return new Event(ahhVar.s, ahhVar.t, ahhVar.u, ahhVar.v, ahhVar.w, ahhVar.x, ahhVar.y, ahhVar.z, ahhVar.A, ahhVar.B, ahhVar.C, ahhVar.a, ahhVar.b, ahhVar.c, ahhVar.d, ahhVar.e);
            }
            instant = instantA2;
            afv afvVarG2 = afvVar.g("logo");
            if (afvVarG2 != null) {
            }
            ahh ahhVar2 = new ahh(strL, strK, instantA);
            ahhVar2.d(iB);
            ahhVar2.b(jC);
            ahhVar2.e(jE);
            ahhVar2.g(str3);
            ahhVar2.a(listAsList);
            ahhVar2.c(str4);
            ahhVar2.f(str2);
            ahhVar2.i(str);
            ahhVar2.h(arrayList);
            ahhVar2.b = instant;
            ahhVar2.c = durationOfMillis;
            ahhVar2.d = str7;
            ahhVar2.e = imageObject;
            return new Event(ahhVar2.s, ahhVar2.t, ahhVar2.u, ahhVar2.v, ahhVar2.w, ahhVar2.x, ahhVar2.y, ahhVar2.z, ahhVar2.A, ahhVar2.B, ahhVar2.C, ahhVar2.a, ahhVar2.b, ahhVar2.c, ahhVar2.d, ahhVar2.e);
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
        afv afvVarG22 = afvVar.g("logo");
        if (afvVarG22 != null) {
        }
        ahh ahhVar22 = new ahh(strL, strK, instantA3);
        ahhVar22.d(iB);
        ahhVar22.b(jC);
        ahhVar22.e(jE);
        ahhVar22.g(str3);
        ahhVar22.a(listAsList);
        ahhVar22.c(str4);
        ahhVar22.f(str2);
        ahhVar22.i(str);
        ahhVar22.h(arrayList);
        ahhVar22.b = instant;
        ahhVar22.c = durationOfMillis2;
        ahhVar22.d = str7;
        ahhVar22.e = imageObject;
        return new Event(ahhVar22.s, ahhVar22.t, ahhVar22.u, ahhVar22.v, ahhVar22.w, ahhVar22.x, ahhVar22.y, ahhVar22.z, ahhVar22.A, ahhVar22.B, ahhVar22.C, ahhVar22.a, ahhVar22.b, ahhVar22.c, ahhVar22.d, ahhVar22.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:Event";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final List e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PotentialAction.class);
        arrayList.add(ImageObject.class);
        return arrayList;
    }
}
