package androidx.appsearch.builtintypes;

import defpackage.afb;
import defpackage.afe;
import defpackage.afm;
import defpackage.afo;
import defpackage.afq;
import defpackage.afs;
import defpackage.afu;
import defpackage.afv;
import defpackage.ahw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__WebPage, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__WebPage implements afq<WebPage> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:WebPage");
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
        afe afeVar2 = new afe("favicon", "builtin:ImageObject");
        afeVar2.b(2);
        afeVar2.a = false;
        afbVar.c(afeVar2.a());
        afm afmVar6 = new afm("source");
        afmVar6.b(2);
        afmVar6.e(1);
        afmVar6.c(1);
        afmVar6.d(0);
        afbVar.c(afmVar6.a());
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        WebPage webPage = (WebPage) obj;
        afu afuVar = new afu(webPage.v, webPage.w, "builtin:WebPage");
        afuVar.c(webPage.x);
        afuVar.g(webPage.y);
        afuVar.d(webPage.z);
        String str = webPage.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List list = webPage.B;
        if (list != null) {
            afuVar.b("alternateNames", (String[]) list.toArray(new String[0]));
        }
        String str2 = webPage.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = webPage.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = webPage.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list2 = webPage.F;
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
        ImageObject imageObject = webPage.a;
        if (imageObject != null) {
            afuVar.a("favicon", afv.f(imageObject));
        }
        String str5 = webPage.b;
        if (str5 != null) {
            afuVar.b("source", str5);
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
            afv afvVarG = afvVar.g("favicon");
            ImageObject imageObject = afvVarG == null ? (ImageObject) afvVarG.j(ImageObject.class, afsVar) : null;
            String[] strArrU6 = afvVar.u("source");
            String str7 = (strArrU6 != null || strArrU6.length == 0) ? null : strArrU6[i];
            ahw ahwVar = new ahw(strL, strK);
            ahwVar.d(iB);
            ahwVar.b(jC);
            ahwVar.e(jE);
            ahwVar.g(str3);
            ahwVar.a(listAsList);
            ahwVar.c(str4);
            ahwVar.f(str2);
            ahwVar.i(str);
            ahwVar.h(arrayList);
            ahwVar.a = imageObject;
            ahwVar.b = str7;
            return new WebPage(ahwVar.s, ahwVar.t, ahwVar.u, ahwVar.v, ahwVar.w, ahwVar.x, ahwVar.y, ahwVar.z, ahwVar.A, ahwVar.B, ahwVar.C, ahwVar.a, ahwVar.b);
        }
        i = 0;
        afvVarArrT = afvVar.t("potentialActions");
        if (afvVarArrT == null) {
        }
        afv afvVarG2 = afvVar.g("favicon");
        if (afvVarG2 == null) {
        }
        String[] strArrU62 = afvVar.u("source");
        if (strArrU62 != null) {
        }
        ahw ahwVar2 = new ahw(strL, strK);
        ahwVar2.d(iB);
        ahwVar2.b(jC);
        ahwVar2.e(jE);
        ahwVar2.g(str3);
        ahwVar2.a(listAsList);
        ahwVar2.c(str4);
        ahwVar2.f(str2);
        ahwVar2.i(str);
        ahwVar2.h(arrayList);
        ahwVar2.a = imageObject;
        ahwVar2.b = str7;
        return new WebPage(ahwVar2.s, ahwVar2.t, ahwVar2.u, ahwVar2.v, ahwVar2.w, ahwVar2.x, ahwVar2.y, ahwVar2.z, ahwVar2.A, ahwVar2.B, ahwVar2.C, ahwVar2.a, ahwVar2.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:WebPage";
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
