package androidx.appsearch.builtintypes;

import defpackage.afb;
import defpackage.afe;
import defpackage.afm;
import defpackage.afo;
import defpackage.afq;
import defpackage.afs;
import defpackage.afu;
import defpackage.afv;
import defpackage.ahj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__Organization, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__Organization implements afq<Organization> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:Organization");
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
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        Organization organization = (Organization) obj;
        afu afuVar = new afu(organization.v, organization.w, "builtin:Organization");
        afuVar.c(organization.x);
        afuVar.g(organization.y);
        afuVar.d(organization.z);
        String str = organization.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List listA = organization.a();
        if (listA != null) {
            afuVar.b("alternateNames", (String[]) listA.toArray(new String[0]));
        }
        String str2 = organization.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = organization.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = organization.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list = organization.F;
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
        ImageObject imageObject = organization.a;
        if (imageObject != null) {
            afuVar.a("logo", afv.f(imageObject));
        }
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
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
            ahj ahjVar = new ahj(strL, strK);
            ahjVar.d(iB);
            ahjVar.b(jC);
            ahjVar.e(jE);
            ahjVar.g(str3);
            ahjVar.a(listAsList);
            ahjVar.c(str4);
            ahjVar.f(str2);
            ahjVar.i(str);
            ahjVar.h(arrayList);
            ahjVar.a = imageObject;
            return new Organization(ahjVar.s, ahjVar.t, ahjVar.u, ahjVar.v, ahjVar.w, ahjVar.x, ahjVar.y, ahjVar.z, ahjVar.A, ahjVar.B, ahjVar.C, ahjVar.a);
        }
        i = 0;
        afvVarArrT = afvVar.t("potentialActions");
        if (afvVarArrT == null) {
        }
        afv afvVarG2 = afvVar.g("logo");
        if (afvVarG2 == null) {
        }
        ahj ahjVar2 = new ahj(strL, strK);
        ahjVar2.d(iB);
        ahjVar2.b(jC);
        ahjVar2.e(jE);
        ahjVar2.g(str3);
        ahjVar2.a(listAsList);
        ahjVar2.c(str4);
        ahjVar2.f(str2);
        ahjVar2.i(str);
        ahjVar2.h(arrayList);
        ahjVar2.a = imageObject;
        return new Organization(ahjVar2.s, ahjVar2.t, ahjVar2.u, ahjVar2.v, ahjVar2.w, ahjVar2.x, ahjVar2.y, ahjVar2.z, ahjVar2.A, ahjVar2.B, ahjVar2.C, ahjVar2.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:Organization";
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
