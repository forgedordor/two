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
import defpackage.aho;
import defpackage.akc;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__SportsOrganization, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__SportsOrganization implements afq<SportsOrganization> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:SportsOrganization");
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
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        SportsOrganization sportsOrganization = (SportsOrganization) obj;
        afu afuVar = new afu(sportsOrganization.v, sportsOrganization.w, "builtin:SportsOrganization");
        afuVar.c(sportsOrganization.x);
        afuVar.g(sportsOrganization.y);
        afuVar.d(sportsOrganization.z);
        String str = sportsOrganization.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List listA = sportsOrganization.a();
        if (listA != null) {
            afuVar.b("alternateNames", (String[]) listA.toArray(new String[0]));
        }
        String str2 = sportsOrganization.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = sportsOrganization.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = sportsOrganization.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list = sportsOrganization.F;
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
        ImageObject imageObject = sportsOrganization.a;
        if (imageObject != null) {
            afuVar.a("logo", afv.f(imageObject));
        }
        afuVar.b("sport", sportsOrganization.b);
        Color color = sportsOrganization.c;
        if (color != null) {
            afuVar.k("accentColor", akc.a(color));
        }
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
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
            aho ahoVar = new aho(strL, strK, str7);
            ahoVar.d(iB);
            ahoVar.b(jC);
            ahoVar.e(jE);
            ahoVar.g(str3);
            ahoVar.a(listAsList);
            ahoVar.c(str4);
            ahoVar.f(str2);
            ahoVar.i(str);
            ahoVar.h(arrayList);
            ahoVar.a = imageObject;
            ahoVar.c = colorValueOf;
            return new SportsOrganization(ahoVar.s, ahoVar.t, ahoVar.u, ahoVar.v, ahoVar.w, ahoVar.x, ahoVar.y, ahoVar.z, ahoVar.A, ahoVar.B, ahoVar.C, ahoVar.a, ahoVar.b, ahoVar.c);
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
        aho ahoVar2 = new aho(strL, strK, str7);
        ahoVar2.d(iB);
        ahoVar2.b(jC);
        ahoVar2.e(jE);
        ahoVar2.g(str3);
        ahoVar2.a(listAsList);
        ahoVar2.c(str4);
        ahoVar2.f(str2);
        ahoVar2.i(str);
        ahoVar2.h(arrayList);
        ahoVar2.a = imageObject;
        ahoVar2.c = colorValueOf2;
        return new SportsOrganization(ahoVar2.s, ahoVar2.t, ahoVar2.u, ahoVar2.v, ahoVar2.w, ahoVar2.x, ahoVar2.y, ahoVar2.z, ahoVar2.A, ahoVar2.B, ahoVar2.C, ahoVar2.a, ahoVar2.b, ahoVar2.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:SportsOrganization";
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
