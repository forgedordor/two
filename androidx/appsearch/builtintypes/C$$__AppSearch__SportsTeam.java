package androidx.appsearch.builtintypes;

import android.graphics.Color;
import defpackage.afb;
import defpackage.afe;
import defpackage.afj;
import defpackage.afm;
import defpackage.afo;
import defpackage.afq;
import defpackage.afs;
import defpackage.afu;
import defpackage.afv;
import defpackage.ahq;
import defpackage.akc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__SportsTeam, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__SportsTeam implements afq<SportsTeam> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:SportsTeam");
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
        afe afeVar2 = new afe("logo", "builtin:ImageObject");
        afeVar2.b(2);
        afeVar2.a = false;
        afbVar.c(afeVar2.a());
        afm afmVar6 = new afm("sport");
        afmVar6.b(2);
        afmVar6.e(0);
        afmVar6.c(0);
        afmVar6.d(0);
        afbVar.c(afmVar6.a());
        afj afjVar = new afj("accentColor");
        afjVar.b(2);
        afjVar.c(0);
        afbVar.c(afjVar.a());
        afj afjVar2 = new afj("wins");
        afjVar2.b(2);
        afjVar2.c(0);
        afbVar.c(afjVar2.a());
        afj afjVar3 = new afj("losses");
        afjVar3.b(2);
        afjVar3.c(0);
        afbVar.c(afjVar3.a());
        afj afjVar4 = new afj("ties");
        afjVar4.b(2);
        afjVar4.c(0);
        afbVar.c(afjVar4.a());
        afj afjVar5 = new afj("overtimeLosses");
        afjVar5.b(2);
        afjVar5.c(0);
        afbVar.c(afjVar5.a());
        afj afjVar6 = new afj("overtimeWins");
        afjVar6.b(2);
        afjVar6.c(0);
        afbVar.c(afjVar6.a());
        afm afmVar7 = new afm("formattedRecord");
        afmVar7.b(2);
        afmVar7.e(0);
        afmVar7.c(0);
        afmVar7.d(0);
        afbVar.c(afmVar7.a());
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        SportsTeam sportsTeam = (SportsTeam) obj;
        afu afuVar = new afu(sportsTeam.v, sportsTeam.w, "builtin:SportsTeam");
        afuVar.c(sportsTeam.x);
        afuVar.g(sportsTeam.y);
        afuVar.d(sportsTeam.z);
        String str = sportsTeam.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List list = sportsTeam.B;
        if (list != null) {
            afuVar.b("alternateNames", (String[]) list.toArray(new String[0]));
        }
        String str2 = sportsTeam.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = sportsTeam.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = sportsTeam.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list2 = sportsTeam.F;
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
        ImageObject imageObject = sportsTeam.a;
        if (imageObject != null) {
            afuVar.a("logo", afv.f(imageObject));
        }
        afuVar.b("sport", sportsTeam.b);
        Color color = sportsTeam.c;
        if (color != null) {
            afuVar.k("accentColor", akc.a(color));
        }
        afuVar.k("wins", sportsTeam.d);
        afuVar.k("losses", sportsTeam.e);
        afuVar.k("ties", sportsTeam.f);
        afuVar.k("overtimeLosses", sportsTeam.g);
        afuVar.k("overtimeWins", sportsTeam.h);
        String str5 = sportsTeam.i;
        if (str5 != null) {
            afuVar.b("formattedRecord", str5);
        }
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ec  */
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
        String strL = afvVar.l();
        String strK = afvVar.k();
        int iB = afvVar.b();
        long jC = afvVar.c();
        long jE = afvVar.e();
        String[] strArrU = afvVar.u("name");
        String str3 = (strArrU == null || strArrU.length == 0) ? null : strArrU[0];
        String[] strArrU2 = afvVar.u("alternateNames");
        List listAsList = strArrU2 != null ? Arrays.asList(strArrU2) : null;
        String[] strArrU3 = afvVar.u("description");
        String str4 = (strArrU3 == null || strArrU3.length == 0) ? null : strArrU3[0];
        String[] strArrU4 = afvVar.u("image");
        String str5 = (strArrU4 == null || strArrU4.length == 0) ? null : strArrU4[0];
        String[] strArrU5 = afvVar.u("url");
        if (strArrU5 != null) {
            i = 0;
            String str6 = strArrU5.length != 0 ? strArrU5[0] : null;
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
            afv afvVarG = afvVar.g("logo");
            ImageObject imageObject = afvVarG == null ? (ImageObject) afvVarG.j(ImageObject.class, afsVar) : null;
            String[] strArrU6 = afvVar.u("sport");
            String str7 = (strArrU6 != null || strArrU6.length == 0) ? null : strArrU6[i];
            Color colorValueOf = Color.valueOf(afvVar.d("accentColor"));
            long jD = afvVar.d("wins");
            long jD2 = afvVar.d("losses");
            long jD3 = afvVar.d("ties");
            long jD4 = afvVar.d("overtimeLosses");
            long jD5 = afvVar.d("overtimeWins");
            String[] strArrU7 = afvVar.u("formattedRecord");
            String str8 = (strArrU7 != null || strArrU7.length == 0) ? null : strArrU7[i];
            ahq ahqVar = new ahq(strL, strK, str7);
            ahqVar.d(iB);
            ahqVar.b(jC);
            ahqVar.e(jE);
            ahqVar.g(str3);
            ahqVar.a(listAsList);
            ahqVar.c(str4);
            ahqVar.f(str2);
            ahqVar.i(str);
            ahqVar.h(arrayList);
            ahqVar.a = imageObject;
            ahqVar.c = colorValueOf;
            ahqVar.d = str8;
            return new SportsTeam(ahqVar.s, ahqVar.t, ahqVar.u, ahqVar.v, ahqVar.w, ahqVar.x, ahqVar.y, ahqVar.z, ahqVar.A, ahqVar.B, ahqVar.C, ahqVar.a, ahqVar.b, ahqVar.c, jD, jD2, jD3, jD4, jD5, ahqVar.d);
        }
        i = 0;
        afvVarArrT = afvVar.t("potentialActions");
        if (afvVarArrT == null) {
        }
        afv afvVarG2 = afvVar.g("logo");
        if (afvVarG2 == null) {
        }
        String[] strArrU62 = afvVar.u("sport");
        if (strArrU62 != null) {
        }
        Color colorValueOf2 = Color.valueOf(afvVar.d("accentColor"));
        long jD6 = afvVar.d("wins");
        long jD22 = afvVar.d("losses");
        long jD32 = afvVar.d("ties");
        long jD42 = afvVar.d("overtimeLosses");
        long jD52 = afvVar.d("overtimeWins");
        String[] strArrU72 = afvVar.u("formattedRecord");
        if (strArrU72 != null) {
        }
        ahq ahqVar2 = new ahq(strL, strK, str7);
        ahqVar2.d(iB);
        ahqVar2.b(jC);
        ahqVar2.e(jE);
        ahqVar2.g(str3);
        ahqVar2.a(listAsList);
        ahqVar2.c(str4);
        ahqVar2.f(str2);
        ahqVar2.i(str);
        ahqVar2.h(arrayList);
        ahqVar2.a = imageObject;
        ahqVar2.c = colorValueOf2;
        ahqVar2.d = str8;
        return new SportsTeam(ahqVar2.s, ahqVar2.t, ahqVar2.u, ahqVar2.v, ahqVar2.w, ahqVar2.x, ahqVar2.y, ahqVar2.z, ahqVar2.A, ahqVar2.B, ahqVar2.C, ahqVar2.a, ahqVar2.b, ahqVar2.c, jD6, jD22, jD32, jD42, jD52, ahqVar2.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:SportsTeam";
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
