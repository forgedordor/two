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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* renamed from: androidx.appsearch.builtintypes.$$__AppSearch__Person, reason: invalid class name */
/* loaded from: classes.dex */
public final class C$$__AppSearch__Person implements afq<Person> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final afo a() {
        afb afbVar = new afb("builtin:Person");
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
        afm afmVar6 = new afm("givenName");
        afmVar6.b(2);
        afmVar6.e(0);
        afmVar6.c(0);
        afmVar6.d(0);
        afbVar.c(afmVar6.a());
        afm afmVar7 = new afm("middleName");
        afmVar7.b(2);
        afmVar7.e(0);
        afmVar7.c(0);
        afmVar7.d(0);
        afbVar.c(afmVar7.a());
        afm afmVar8 = new afm("familyName");
        afmVar8.b(2);
        afmVar8.e(0);
        afmVar8.c(0);
        afmVar8.d(0);
        afbVar.c(afmVar8.a());
        afm afmVar9 = new afm("externalUri");
        afmVar9.b(2);
        afmVar9.e(0);
        afmVar9.c(0);
        afmVar9.d(0);
        afbVar.c(afmVar9.a());
        afm afmVar10 = new afm("imageUri");
        afmVar10.b(2);
        afmVar10.e(0);
        afmVar10.c(0);
        afmVar10.d(0);
        afbVar.c(afmVar10.a());
        aez aezVar = new aez("isImportant");
        aezVar.b(2);
        afbVar.c(aezVar.a());
        aez aezVar2 = new aez("isBot");
        aezVar2.b(2);
        afbVar.c(aezVar2.a());
        afm afmVar11 = new afm("notes");
        afmVar11.b(1);
        afmVar11.e(1);
        afmVar11.c(2);
        afmVar11.d(0);
        afbVar.c(afmVar11.a());
        afj afjVar = new afj("additionalNameTypes");
        afjVar.b(1);
        afjVar.c(0);
        afbVar.c(afjVar.a());
        afm afmVar12 = new afm("additionalNames");
        afmVar12.b(1);
        afmVar12.e(1);
        afmVar12.c(2);
        afmVar12.d(0);
        afbVar.c(afmVar12.a());
        afm afmVar13 = new afm("affiliations");
        afmVar13.b(1);
        afmVar13.e(1);
        afmVar13.c(2);
        afmVar13.d(0);
        afbVar.c(afmVar13.a());
        afm afmVar14 = new afm("relations");
        afmVar14.b(1);
        afmVar14.e(0);
        afmVar14.c(0);
        afmVar14.d(0);
        afbVar.c(afmVar14.a());
        afe afeVar2 = new afe("contactPoints", "builtin:ContactPoint");
        afeVar2.b(1);
        afeVar2.a = true;
        afbVar.c(afeVar2.a());
        return afbVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final /* bridge */ /* synthetic */ afv b(Object obj) {
        Person person = (Person) obj;
        afu afuVar = new afu(person.v, person.w, "builtin:Person");
        afuVar.c(person.x);
        afuVar.g(person.y);
        afuVar.d(person.z);
        String str = person.A;
        if (str != null) {
            afuVar.b("name", str);
        }
        List list = person.B;
        int i = 0;
        if (list != null) {
            afuVar.b("alternateNames", (String[]) list.toArray(new String[0]));
        }
        String str2 = person.C;
        if (str2 != null) {
            afuVar.b("description", str2);
        }
        String str3 = person.D;
        if (str3 != null) {
            afuVar.b("image", str3);
        }
        String str4 = person.E;
        if (str4 != null) {
            afuVar.b("url", str4);
        }
        List list2 = person.F;
        if (list2 != null) {
            afv[] afvVarArr = new afv[list2.size()];
            Iterator it = list2.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                afvVarArr[i2] = afv.f((PotentialAction) it.next());
                i2++;
            }
            afuVar.a("potentialActions", afvVarArr);
        }
        String str5 = person.a;
        if (str5 != null) {
            afuVar.b("givenName", str5);
        }
        String str6 = person.b;
        if (str6 != null) {
            afuVar.b("middleName", str6);
        }
        String str7 = person.c;
        if (str7 != null) {
            afuVar.b("familyName", str7);
        }
        String str8 = person.d;
        if (str8 != null) {
            afuVar.b("externalUri", str8);
        }
        String str9 = person.e;
        if (str9 != null) {
            afuVar.b("imageUri", str9);
        }
        afuVar.h("isImportant", person.f);
        afuVar.h("isBot", person.g);
        List list3 = person.h;
        if (list3 != null) {
            afuVar.b("notes", (String[]) list3.toArray(new String[0]));
        }
        List list4 = person.i;
        if (list4 != null) {
            long[] jArr = new long[list4.size()];
            Iterator it2 = list4.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                jArr[i3] = ((Long) it2.next()).longValue();
                i3++;
            }
            afuVar.k("additionalNameTypes", jArr);
        }
        List list5 = person.j;
        if (list5 != null) {
            afuVar.b("additionalNames", (String[]) list5.toArray(new String[0]));
        }
        List list6 = person.k;
        if (list6 != null) {
            afuVar.b("affiliations", (String[]) list6.toArray(new String[0]));
        }
        List list7 = person.l;
        if (list7 != null) {
            afuVar.b("relations", (String[]) list7.toArray(new String[0]));
        }
        List list8 = person.m;
        if (list8 != null) {
            afv[] afvVarArr2 = new afv[list8.size()];
            Iterator it3 = list8.iterator();
            while (it3.hasNext()) {
                afvVarArr2[i] = afv.f((ContactPoint) it3.next());
                i++;
            }
            afuVar.a("contactPoints", afvVarArr2);
        }
        return afuVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016e  */
    @Override // defpackage.afq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object c(afv afvVar, afs afsVar) {
        int i;
        afv[] afvVarArrT;
        String str;
        int i2;
        ArrayList arrayList;
        String[] strArrU;
        String str2;
        String[] strArrU2;
        String str3;
        String[] strArrU3;
        String str4;
        long[] jArrS;
        boolean z;
        long j;
        ArrayList arrayList2;
        afv[] afvVarArrT2;
        ArrayList arrayList3;
        List list;
        ArrayList arrayList4;
        String strL = afvVar.l();
        String strK = afvVar.k();
        int iB = afvVar.b();
        long jC = afvVar.c();
        long jE = afvVar.e();
        String[] strArrU4 = afvVar.u("name");
        String str5 = (strArrU4 == null || strArrU4.length == 0) ? null : strArrU4[0];
        String[] strArrU5 = afvVar.u("alternateNames");
        List listAsList = strArrU5 != null ? Arrays.asList(strArrU5) : null;
        String[] strArrU6 = afvVar.u("description");
        String str6 = (strArrU6 == null || strArrU6.length == 0) ? null : strArrU6[0];
        String[] strArrU7 = afvVar.u("image");
        String str7 = (strArrU7 == null || strArrU7.length == 0) ? null : strArrU7[0];
        String[] strArrU8 = afvVar.u("url");
        if (strArrU8 != null) {
            i = 0;
            String str8 = strArrU8.length != 0 ? strArrU8[0] : null;
            afvVarArrT = afvVar.t("potentialActions");
            if (afvVarArrT == null) {
                str = strK;
                arrayList = new ArrayList(afvVarArrT.length);
                i2 = iB;
                for (int i3 = i; i3 < afvVarArrT.length; i3++) {
                    arrayList.add((PotentialAction) afvVarArrT[i3].j(PotentialAction.class, afsVar));
                }
            } else {
                str = strK;
                i2 = iB;
                arrayList = null;
            }
            String[] strArrU9 = afvVar.u("givenName");
            String str9 = (strArrU9 != null || strArrU9.length == 0) ? null : strArrU9[i];
            String[] strArrU10 = afvVar.u("middleName");
            String str10 = (strArrU10 != null || strArrU10.length == 0) ? null : strArrU10[i];
            strArrU = afvVar.u("familyName");
            if (strArrU == null) {
                str2 = str9;
                String str11 = strArrU.length != 0 ? strArrU[i] : null;
                strArrU2 = afvVar.u("externalUri");
                if (strArrU2 != null) {
                    str3 = str11;
                    String str12 = strArrU2.length != 0 ? strArrU2[i] : null;
                    strArrU3 = afvVar.u("imageUri");
                    if (strArrU3 == null) {
                        str4 = str12;
                        String str13 = strArrU3.length != 0 ? strArrU3[i] : null;
                        boolean zR = afvVar.r("isImportant");
                        String str14 = str13;
                        boolean zR2 = afvVar.r("isBot");
                        String[] strArrU11 = afvVar.u("notes");
                        List listAsList2 = strArrU11 != null ? Arrays.asList(strArrU11) : null;
                        jArrS = afvVar.s("additionalNameTypes");
                        if (jArrS != null) {
                            z = zR;
                            j = jC;
                            arrayList2 = new ArrayList(jArrS.length);
                            for (int i4 = i; i4 < jArrS.length; i4++) {
                                arrayList2.add(Long.valueOf(jArrS[i4]));
                            }
                        } else {
                            z = zR;
                            j = jC;
                            arrayList2 = null;
                        }
                        String[] strArrU12 = afvVar.u("additionalNames");
                        List listAsList3 = strArrU12 != null ? Arrays.asList(strArrU12) : null;
                        String[] strArrU13 = afvVar.u("affiliations");
                        List listAsList4 = strArrU13 != null ? Arrays.asList(strArrU13) : null;
                        String[] strArrU14 = afvVar.u("relations");
                        List listAsList5 = strArrU14 != null ? Arrays.asList(strArrU14) : null;
                        List list2 = listAsList3;
                        afvVarArrT2 = afvVar.t("contactPoints");
                        if (afvVarArrT2 != null) {
                            arrayList3 = arrayList2;
                            ArrayList arrayList5 = new ArrayList(afvVarArrT2.length);
                            int i5 = i;
                            list = listAsList4;
                            while (i5 < afvVarArrT2.length) {
                                arrayList5.add((ContactPoint) afvVarArrT2[i5].j(ContactPoint.class, afsVar));
                                i5++;
                                afvVarArrT2 = afvVarArrT2;
                            }
                            arrayList4 = arrayList5;
                        } else {
                            arrayList3 = arrayList2;
                            list = listAsList4;
                            arrayList4 = null;
                        }
                        return new Person(strL, str, i2, j, jE, str5, listAsList, str6, str7, str8, arrayList, str2, str10, str3, str4, str14, z, zR2, listAsList2, arrayList3, list2, list, listAsList5, arrayList4);
                    }
                    str4 = str12;
                    boolean zR3 = afvVar.r("isImportant");
                    String str142 = str13;
                    boolean zR22 = afvVar.r("isBot");
                    String[] strArrU112 = afvVar.u("notes");
                    if (strArrU112 != null) {
                    }
                    jArrS = afvVar.s("additionalNameTypes");
                    if (jArrS != null) {
                    }
                    String[] strArrU122 = afvVar.u("additionalNames");
                    if (strArrU122 != null) {
                    }
                    String[] strArrU132 = afvVar.u("affiliations");
                    if (strArrU132 != null) {
                    }
                    String[] strArrU142 = afvVar.u("relations");
                    if (strArrU142 != null) {
                    }
                    List list22 = listAsList3;
                    afvVarArrT2 = afvVar.t("contactPoints");
                    if (afvVarArrT2 != null) {
                    }
                    return new Person(strL, str, i2, j, jE, str5, listAsList, str6, str7, str8, arrayList, str2, str10, str3, str4, str142, z, zR22, listAsList2, arrayList3, list22, list, listAsList5, arrayList4);
                }
                str3 = str11;
                strArrU3 = afvVar.u("imageUri");
                if (strArrU3 == null) {
                }
                boolean zR32 = afvVar.r("isImportant");
                String str1422 = str13;
                boolean zR222 = afvVar.r("isBot");
                String[] strArrU1122 = afvVar.u("notes");
                if (strArrU1122 != null) {
                }
                jArrS = afvVar.s("additionalNameTypes");
                if (jArrS != null) {
                }
                String[] strArrU1222 = afvVar.u("additionalNames");
                if (strArrU1222 != null) {
                }
                String[] strArrU1322 = afvVar.u("affiliations");
                if (strArrU1322 != null) {
                }
                String[] strArrU1422 = afvVar.u("relations");
                if (strArrU1422 != null) {
                }
                List list222 = listAsList3;
                afvVarArrT2 = afvVar.t("contactPoints");
                if (afvVarArrT2 != null) {
                }
                return new Person(strL, str, i2, j, jE, str5, listAsList, str6, str7, str8, arrayList, str2, str10, str3, str4, str1422, z, zR222, listAsList2, arrayList3, list222, list, listAsList5, arrayList4);
            }
            str2 = str9;
            strArrU2 = afvVar.u("externalUri");
            if (strArrU2 != null) {
            }
            strArrU3 = afvVar.u("imageUri");
            if (strArrU3 == null) {
            }
            boolean zR322 = afvVar.r("isImportant");
            String str14222 = str13;
            boolean zR2222 = afvVar.r("isBot");
            String[] strArrU11222 = afvVar.u("notes");
            if (strArrU11222 != null) {
            }
            jArrS = afvVar.s("additionalNameTypes");
            if (jArrS != null) {
            }
            String[] strArrU12222 = afvVar.u("additionalNames");
            if (strArrU12222 != null) {
            }
            String[] strArrU13222 = afvVar.u("affiliations");
            if (strArrU13222 != null) {
            }
            String[] strArrU14222 = afvVar.u("relations");
            if (strArrU14222 != null) {
            }
            List list2222 = listAsList3;
            afvVarArrT2 = afvVar.t("contactPoints");
            if (afvVarArrT2 != null) {
            }
            return new Person(strL, str, i2, j, jE, str5, listAsList, str6, str7, str8, arrayList, str2, str10, str3, str4, str14222, z, zR2222, listAsList2, arrayList3, list2222, list, listAsList5, arrayList4);
        }
        i = 0;
        afvVarArrT = afvVar.t("potentialActions");
        if (afvVarArrT == null) {
        }
        String[] strArrU92 = afvVar.u("givenName");
        if (strArrU92 != null) {
        }
        String[] strArrU102 = afvVar.u("middleName");
        if (strArrU102 != null) {
        }
        strArrU = afvVar.u("familyName");
        if (strArrU == null) {
        }
        strArrU2 = afvVar.u("externalUri");
        if (strArrU2 != null) {
        }
        strArrU3 = afvVar.u("imageUri");
        if (strArrU3 == null) {
        }
        boolean zR3222 = afvVar.r("isImportant");
        String str142222 = str13;
        boolean zR22222 = afvVar.r("isBot");
        String[] strArrU112222 = afvVar.u("notes");
        if (strArrU112222 != null) {
        }
        jArrS = afvVar.s("additionalNameTypes");
        if (jArrS != null) {
        }
        String[] strArrU122222 = afvVar.u("additionalNames");
        if (strArrU122222 != null) {
        }
        String[] strArrU132222 = afvVar.u("affiliations");
        if (strArrU132222 != null) {
        }
        String[] strArrU142222 = afvVar.u("relations");
        if (strArrU142222 != null) {
        }
        List list22222 = listAsList3;
        afvVarArrT2 = afvVar.t("contactPoints");
        if (afvVarArrT2 != null) {
        }
        return new Person(strL, str, i2, j, jE, str5, listAsList, str6, str7, str8, arrayList, str2, str10, str3, str4, str142222, z, zR22222, listAsList2, arrayList3, list22222, list, listAsList5, arrayList4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final String d() {
        return "builtin:Person";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.afq
    public final List e() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PotentialAction.class);
        arrayList.add(ContactPoint.class);
        return arrayList;
    }
}
