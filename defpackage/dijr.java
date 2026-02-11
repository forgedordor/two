package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dijr {
    public static final /* synthetic */ int a = 0;
    private static final Set b = fcwm.d(dijs.n, dijs.o, dijs.p, dijs.q);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ivy a(hox hoxVar) {
        return (ivy) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final jyi b(hox hoxVar) {
        return (jyi) hoxVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object c(isn isnVar, final jyi jyiVar, final ivy ivyVar, final List list, fcxy fcxyVar) {
        Object objA = dlqj.a(isnVar, new fdap() { // from class: diiz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                fdap fdapVarE;
                ihs ihsVar = (ihs) obj;
                int i = dijr.a;
                jyi jyiVar2 = jyiVar;
                boolean z = false;
                if (jyiVar2 != null) {
                    ivy ivyVar2 = ivyVar;
                    if (ivyVar2 == null) {
                        throw new IllegalStateException("layoutCoordinates should never be null!");
                    }
                    List list2 = list;
                    long j = ihsVar.a;
                    int iK = jyiVar2.k(j);
                    long jL = ivyVar2.l(j);
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        diip diipVar = (diip) it.next();
                        if (iK >= diipVar.b() && iK < diipVar.a() && (fdapVarE = diipVar.e()) != null && ((Boolean) fdapVarE.invoke(new ihs(jL))).booleanValue()) {
                            z = true;
                            break;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }, false, fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List d(Context context, List list, final ivy ivyVar) {
        fcww fcwwVar = new fcww((byte[]) null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final diip diipVar = (diip) it.next();
            if (diipVar.e() != null) {
                String strD = diipVar.d();
                if (strD == null) {
                    strD = context.getString(R.string.annotation_default_action);
                    strD.getClass();
                }
                fcwwVar.add(new jrr(strD, new fdae() { // from class: diiy
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i = dijr.a;
                        fdap fdapVarE = diipVar.e();
                        if (fdapVarE != null) {
                            ivy ivyVar2 = ivyVar;
                        }
                        return true;
                    }
                }));
            }
        }
        return fcva.a(fcwwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b9 A[PHI: r7 r13
      0x01b9: PHI (r7v9 long) = (r7v6 long), (r7v10 long) binds: [B:46:0x01b7, B:42:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r13v27 java.lang.Object) = (r13v7 java.lang.Object), (r13v28 java.lang.Object) binds: [B:46:0x01b7, B:42:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0320  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final fcti e(String str, List list, long j, hml hmlVar, int i, int i2) {
        Object obj;
        final long j2;
        boolean z;
        Object objS;
        Object objS2;
        boolean zC;
        Object objS3;
        boolean zC2;
        Object objS4;
        boolean zC3;
        Object objS5;
        boolean zC4;
        Object objS6;
        Iterator it;
        List listA;
        Iterator it2;
        fcti fctiVar;
        String str2;
        fcti fctiVar2;
        list.getClass();
        hmlVar.v(3651321);
        long j3 = (i2 & 4) != 0 ? glz.a(hmlVar).a : j;
        if (list.isEmpty()) {
            fcti fctiVar3 = new fcti(new juo(str), list);
            ((hmw) hmlVar).ab();
            return fctiVar3;
        }
        final long j4 = dljt.a(hmlVar).e;
        final long j5 = dljt.a(hmlVar).f;
        final long j6 = dljt.a(hmlVar).g;
        final long j7 = dljt.a(hmlVar).h;
        final long jB = djpy.b(dljt.a(hmlVar).C, hmlVar);
        final long jB2 = djpy.b(dljt.a(hmlVar).D, hmlVar);
        long j8 = glz.a(hmlVar).u;
        long j9 = j3;
        final long jF = ijg.f(ije.d(j8), ije.c(j8), ije.b(j8), 0.2f, ije.f(j8));
        final long j10 = glz.a(hmlVar).q;
        final long jG = glz.d(hmlVar).g.g();
        final long j11 = glz.a(hmlVar).h;
        final long j12 = glz.a(hmlVar).i;
        if (list.isEmpty()) {
            fctiVar2 = new fcti(new juo(str), list);
        } else {
            hmlVar.v(-1633490746);
            boolean zC5 = hmlVar.C(j5) | hmlVar.C(j4);
            hmw hmwVar = (hmw) hmlVar;
            Object objS7 = hmwVar.S();
            if (zC5 || objS7 == hmk.a) {
                objS7 = new fdae() { // from class: dija
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(j5, 0L, null, null, null, null, null, 0L, null, null, null, j4, null, null, 63486);
                    }
                };
                hmwVar.af(objS7);
            }
            hmwVar.ab();
            fctc fctcVarA = fctd.a((fdae) objS7);
            hmlVar.v(-1633490746);
            boolean zC6 = hmlVar.C(j7) | hmlVar.C(j6);
            Object objS8 = hmwVar.S();
            if (zC6 || objS8 == hmk.a) {
                objS8 = new fdae() { // from class: dijk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(j7, 0L, null, null, null, null, null, 0L, null, null, null, j6, null, null, 63486);
                    }
                };
                hmwVar.af(objS8);
            }
            hmwVar.ab();
            fctc fctcVarA2 = fctd.a((fdae) objS8);
            hmlVar.v(1849434622);
            Object objS9 = hmwVar.S();
            Object obj2 = hmk.a;
            if (objS9 == obj2) {
                objS9 = new fdae() { // from class: dijl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.b, null, 61439);
                    }
                };
                hmwVar.af(objS9);
            }
            hmwVar.ab();
            fctc fctcVarA3 = fctd.a((fdae) objS9);
            hmlVar.v(1849434622);
            Object objS10 = hmwVar.S();
            if (objS10 == obj2) {
                objS10 = new fdae() { // from class: dijm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(0L, 0L, kcc.h, null, null, null, null, 0L, null, null, null, 0L, null, null, 65531);
                    }
                };
                hmwVar.af(objS10);
            }
            hmwVar.ab();
            fctc fctcVarA4 = fctd.a((fdae) objS10);
            hmlVar.v(1849434622);
            Object objS11 = hmwVar.S();
            if (objS11 == obj2) {
                objS11 = new fdae() { // from class: dijn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(0L, 0L, null, new kbw(1), null, null, null, 0L, null, null, null, 0L, null, null, 65527);
                    }
                };
                hmwVar.af(objS11);
            }
            hmwVar.ab();
            fctc fctcVarA5 = fctd.a((fdae) objS11);
            hmlVar.v(1849434622);
            Object objS12 = hmwVar.S();
            if (objS12 == obj2) {
                objS12 = new fdae() { // from class: dijo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.c, null, 61439);
                    }
                };
                hmwVar.af(objS12);
            }
            hmwVar.ab();
            fctc fctcVarA6 = fctd.a((fdae) objS12);
            hmlVar.v(-1633490746);
            boolean zC7 = hmlVar.C(j10) | hmlVar.C(jF);
            Object objS13 = hmwVar.S();
            if (zC7 || objS13 == obj2) {
                objS13 = new fdae() { // from class: diiq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i3 = dijr.a;
                        return new jxx(j10, 0L, null, null, null, kbj.d, null, 0L, null, null, null, jF, null, null, 63454);
                    }
                };
                hmwVar.af(objS13);
            }
            hmwVar.ab();
            fctc fctcVarA7 = fctd.a((fdae) objS13);
            hmlVar.v(5004770);
            if (((i & 896) ^ 384) > 256) {
                obj = obj2;
                j2 = j9;
                if (hmlVar.C(j2)) {
                    z = true;
                    objS = hmwVar.S();
                    if (!z || objS == obj) {
                        objS = new fdae() { // from class: diir
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i3 = dijr.a;
                                return new jxx(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.b, null, 61438);
                            }
                        };
                        hmwVar.af(objS);
                    }
                    hmwVar.ab();
                    fctc fctcVarA8 = fctd.a((fdae) objS);
                    hmlVar.v(1849434622);
                    objS2 = hmwVar.S();
                    if (objS2 == obj) {
                        objS2 = new fdae() { // from class: diis
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i3 = dijr.a;
                                return new jvn(Integer.MIN_VALUE, Integer.MIN_VALUE, kjl.a, new khu(kjm.c(20), 1), null, null, 0, Integer.MIN_VALUE, null);
                            }
                        };
                        hmwVar.af(objS2);
                    }
                    hmwVar.ab();
                    fctc fctcVarA9 = fctd.a((fdae) objS2);
                    hmlVar.v(5004770);
                    zC = hmlVar.C(jG);
                    objS3 = hmwVar.S();
                    if (!zC || objS3 == obj) {
                        objS3 = new fdae() { // from class: diit
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i3 = dijr.a;
                                return new jxx(0L, jG, kcc.f, null, null, null, null, 0L, null, null, null, 0L, null, null, 65529);
                            }
                        };
                        hmwVar.af(objS3);
                    }
                    hmwVar.ab();
                    fctc fctcVarA10 = fctd.a((fdae) objS3);
                    hmlVar.v(5004770);
                    zC2 = hmlVar.C(jB2);
                    objS4 = hmwVar.S();
                    if (!zC2 || objS4 == obj) {
                        objS4 = new fdae() { // from class: dijh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i3 = dijr.a;
                                return new jxx(jB2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                            }
                        };
                        hmwVar.af(objS4);
                    }
                    hmwVar.ab();
                    fctc fctcVarA11 = fctd.a((fdae) objS4);
                    hmlVar.v(5004770);
                    zC3 = hmlVar.C(jB);
                    objS5 = hmwVar.S();
                    if (!zC3 || objS5 == obj) {
                        objS5 = new fdae() { // from class: diji
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i3 = dijr.a;
                                return new jxx(jB, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                            }
                        };
                        hmwVar.af(objS5);
                    }
                    hmwVar.ab();
                    fctc fctcVarA12 = fctd.a((fdae) objS5);
                    hmlVar.v(-1633490746);
                    zC4 = hmlVar.C(j12) | hmlVar.C(j11);
                    objS6 = hmwVar.S();
                    if (!zC4 || objS6 == obj) {
                        objS6 = new fdae() { // from class: dijj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i3 = dijr.a;
                                long j13 = j11;
                                return new jxx(j12, 0L, kcc.f, null, null, null, null, 0L, null, null, null, j13, null, null, 63482);
                            }
                        };
                        hmwVar.af(objS6);
                    }
                    hmwVar.ab();
                    fctc fctcVarA13 = fctd.a((fdae) objS6);
                    fcww fcwwVar = new fcww((byte[]) null);
                    fddq fddqVar = new fddq(0, str.length());
                    it = list.iterator();
                    while (it.hasNext()) {
                        diip diipVar = (diip) it.next();
                        if (fddqVar.g(diipVar.b()) && fddqVar.g(diipVar.a())) {
                            fcwwVar.add(diipVar);
                        } else {
                            Log.w("Annotation", "Skipped adding invalid annotation: textLength=" + str.length() + ", annotationStart=" + diipVar.b() + ", annotationEnd=" + diipVar.a());
                            fctcVarA13 = fctcVarA13;
                        }
                    }
                    fctc fctcVar = fctcVarA13;
                    listA = fcva.a(fcwwVar);
                    if ((listA instanceof Collection) || !listA.isEmpty()) {
                        it2 = listA.iterator();
                        try {
                            while (it2.hasNext()) {
                                if (p((diip) it2.next())) {
                                    ArrayList<diip> arrayList = new ArrayList();
                                    arrayList.addAll(listA);
                                    int i3 = 0;
                                    String strQ = str;
                                    for (diip diipVar2 : arrayList) {
                                        int i4 = i3 + 1;
                                        if (p(diipVar2)) {
                                            int iB = diipVar2.b();
                                            String strSubstring = strQ.substring(0, iB);
                                            strSubstring.getClass();
                                            String strSubstring2 = strQ.substring(iB);
                                            strSubstring2.getClass();
                                            strQ = a.q(strSubstring2, strSubstring, "  •\t");
                                            o(arrayList, i3, false);
                                            int size = arrayList.size();
                                            for (int i5 = i4; i5 < size; i5++) {
                                                o(arrayList, i5, true);
                                            }
                                        }
                                        i3 = i4;
                                    }
                                    fctiVar = new fcti(strQ, arrayList);
                                    str2 = str;
                                    String str3 = (String) fctiVar.a;
                                    List<diip> list2 = (List) fctiVar.b;
                                    jul julVar = new jul(str3);
                                    for (diip diipVar3 : list2) {
                                        if (diipVar3 instanceof diin) {
                                            diin diinVar = (diin) diipVar3;
                                            switch (diinVar.a.ordinal()) {
                                                case 0:
                                                    julVar.d((jxx) fctcVarA.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 1:
                                                    julVar.d((jxx) fctcVarA2.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 2:
                                                    julVar.d(k(fctcVarA3), diinVar.b, diinVar.c);
                                                    break;
                                                case 3:
                                                    julVar.d((jxx) fctcVarA4.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 4:
                                                    julVar.d((jxx) fctcVarA5.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 5:
                                                    julVar.d((jxx) fctcVarA6.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 6:
                                                    julVar.d((jxx) fctcVarA7.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 7:
                                                    julVar.d(l(fctcVarA8), diinVar.b, diinVar.c);
                                                    break;
                                                case 8:
                                                    julVar.c(j(fctcVarA9), diinVar.b, diinVar.c);
                                                    break;
                                                case 9:
                                                    julVar.c(j(fctcVarA9), diinVar.b, diinVar.c);
                                                    break;
                                                case 10:
                                                    julVar.d((jxx) fctcVarA10.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 11:
                                                    julVar.d((jxx) fctcVarA11.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 12:
                                                    julVar.d((jxx) fctcVarA12.a(), diinVar.b, diinVar.c);
                                                    break;
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                    break;
                                                case 17:
                                                    julVar.d((jxx) fctcVar.a(), diinVar.b, diinVar.c);
                                                    break;
                                                default:
                                                    throw new fctg();
                                            }
                                        } else if (diipVar3 instanceof diio) {
                                            diio diioVar = (diio) diipVar3;
                                            jxx jxxVarL = diioVar.d ? l(fctcVarA8) : k(fctcVarA3);
                                            int i6 = diioVar.b;
                                            int i7 = diioVar.c;
                                            julVar.d(jxxVarL, i6, i7);
                                            julVar.a.add(new juk(new jyt(diioVar.a), i6, i7, null, 8));
                                        } else if (!(diipVar3 instanceof diim) && !(diipVar3 instanceof diil)) {
                                            throw new fctg();
                                        }
                                    }
                                    fctiVar2 = new fcti(julVar.b(), list2);
                                }
                            }
                            fctiVar2 = new fcti(julVar.b(), list2);
                        } catch (IllegalArgumentException unused) {
                            fctiVar2 = new fcti(new juo(str2), fcvo.a);
                        }
                        str2 = str;
                        fctiVar = new fcti(str2, listA);
                        String str32 = (String) fctiVar.a;
                        List<diip> list22 = (List) fctiVar.b;
                        jul julVar2 = new jul(str32);
                        while (r1.hasNext()) {
                        }
                    } else {
                        str2 = str;
                        fctiVar = new fcti(str2, listA);
                        String str322 = (String) fctiVar.a;
                        List<diip> list222 = (List) fctiVar.b;
                        jul julVar22 = new jul(str322);
                        while (r1.hasNext()) {
                        }
                        fctiVar2 = new fcti(julVar22.b(), list222);
                    }
                }
            } else {
                obj = obj2;
                j2 = j9;
            }
            if ((i & 384) != 256) {
                z = false;
            }
            objS = hmwVar.S();
            if (!z) {
                objS = new fdae() { // from class: diir
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i32 = dijr.a;
                        return new jxx(j2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, khl.b, null, 61438);
                    }
                };
                hmwVar.af(objS);
                hmwVar.ab();
                fctc fctcVarA82 = fctd.a((fdae) objS);
                hmlVar.v(1849434622);
                objS2 = hmwVar.S();
                if (objS2 == obj) {
                }
                hmwVar.ab();
                fctc fctcVarA92 = fctd.a((fdae) objS2);
                hmlVar.v(5004770);
                zC = hmlVar.C(jG);
                objS3 = hmwVar.S();
                if (!zC) {
                    objS3 = new fdae() { // from class: diit
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            int i32 = dijr.a;
                            return new jxx(0L, jG, kcc.f, null, null, null, null, 0L, null, null, null, 0L, null, null, 65529);
                        }
                    };
                    hmwVar.af(objS3);
                    hmwVar.ab();
                    fctc fctcVarA102 = fctd.a((fdae) objS3);
                    hmlVar.v(5004770);
                    zC2 = hmlVar.C(jB2);
                    objS4 = hmwVar.S();
                    if (!zC2) {
                        objS4 = new fdae() { // from class: dijh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                int i32 = dijr.a;
                                return new jxx(jB2, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                            }
                        };
                        hmwVar.af(objS4);
                        hmwVar.ab();
                        fctc fctcVarA112 = fctd.a((fdae) objS4);
                        hmlVar.v(5004770);
                        zC3 = hmlVar.C(jB);
                        objS5 = hmwVar.S();
                        if (!zC3) {
                            objS5 = new fdae() { // from class: diji
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    int i32 = dijr.a;
                                    return new jxx(jB, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534);
                                }
                            };
                            hmwVar.af(objS5);
                            hmwVar.ab();
                            fctc fctcVarA122 = fctd.a((fdae) objS5);
                            hmlVar.v(-1633490746);
                            zC4 = hmlVar.C(j12) | hmlVar.C(j11);
                            objS6 = hmwVar.S();
                            if (!zC4) {
                                objS6 = new fdae() { // from class: dijj
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        int i32 = dijr.a;
                                        long j13 = j11;
                                        return new jxx(j12, 0L, kcc.f, null, null, null, null, 0L, null, null, null, j13, null, null, 63482);
                                    }
                                };
                                hmwVar.af(objS6);
                                hmwVar.ab();
                                fctc fctcVarA132 = fctd.a((fdae) objS6);
                                fcww fcwwVar2 = new fcww((byte[]) null);
                                fddq fddqVar2 = new fddq(0, str.length());
                                it = list.iterator();
                                while (it.hasNext()) {
                                }
                                fctc fctcVar2 = fctcVarA132;
                                listA = fcva.a(fcwwVar2);
                                if (listA instanceof Collection) {
                                    it2 = listA.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    str2 = str;
                                    fctiVar = new fcti(str2, listA);
                                    String str3222 = (String) fctiVar.a;
                                    List<diip> list2222 = (List) fctiVar.b;
                                    jul julVar222 = new jul(str3222);
                                    while (r1.hasNext()) {
                                    }
                                    fctiVar2 = new fcti(julVar222.b(), list2222);
                                }
                            }
                        }
                    }
                }
            }
        }
        ((hmw) hmlVar).ab();
        return fctiVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(final dijt dijtVar, ics icsVar, ics icsVar2, long j, jyq jyqVar, khk khkVar, long j2, fdap fdapVar, boolean z, Map map, String str, String str2, fdat fdatVar, hml hmlVar, final int i, final int i2, final int i3) {
        int i4;
        ics icsVar3;
        int i5;
        ics icsVar4;
        long j3;
        int i6;
        jyq jyqVar2;
        int i7;
        khk khkVar2;
        final long j4;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        long j5;
        jyq jyqVar3;
        boolean z2;
        String str3;
        Map map2;
        String str4;
        fdap fdapVar2;
        int i25;
        fdat fdatVar2;
        final jyq jyqVar4;
        ics icsVar5;
        khk khkVar3;
        long j6;
        ics icsVar6;
        List list;
        List list2;
        int i26;
        ics icsVarA;
        ics icsVar7;
        final ics icsVar8;
        hml hmlVar2;
        final ics icsVar9;
        final long j7;
        final jyq jyqVar5;
        final khk khkVar4;
        final fdap fdapVar3;
        final Map map3;
        final String str5;
        final String str6;
        final fdat fdatVar3;
        final boolean z3;
        jyq jyqVar6;
        int i27;
        int i28;
        hml hmlVar3;
        hmw hmwVar;
        long j8;
        List list3;
        boolean z4;
        hpx hpxVarL;
        dijtVar.getClass();
        int i29 = i3 & 1;
        hml hmlVarC = hmlVar.c(-1819670166);
        if (i29 != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (true != hmlVarC.D(dijtVar) ? 2 : 4) | i;
        } else {
            i4 = i;
        }
        int i30 = i3 & 2;
        if (i30 != 0) {
            i4 |= 48;
        } else {
            if ((i & 48) == 0) {
                icsVar3 = icsVar;
                i4 |= true != hmlVarC.D(icsVar3) ? 16 : 32;
            }
            i5 = i3 & 4;
            if (i5 == 0) {
                i4 |= 384;
            } else {
                if ((i & 384) == 0) {
                    icsVar4 = icsVar2;
                    i4 |= true != hmlVarC.D(icsVar4) ? 128 : 256;
                }
                if ((i & 3072) == 0) {
                    int i31 = 1024;
                    j3 = j;
                    i6 = 32;
                    if ((i3 & 8) == 0 && hmlVarC.C(j3)) {
                        i31 = 2048;
                    }
                    i4 |= i31;
                } else {
                    j3 = j;
                    i6 = 32;
                }
                if ((i & 24576) == 0) {
                    int i32 = 8192;
                    if ((i3 & 16) == 0) {
                        jyqVar2 = jyqVar;
                        if (hmlVarC.D(jyqVar2)) {
                            i32 = 16384;
                        }
                    } else {
                        jyqVar2 = jyqVar;
                    }
                    i4 |= i32;
                } else {
                    jyqVar2 = jyqVar;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= 196608;
                    khkVar2 = khkVar;
                } else {
                    khkVar2 = khkVar;
                    if ((i & 196608) == 0) {
                        i4 |= true != hmlVarC.D(khkVar2) ? 65536 : 131072;
                    }
                }
                if ((i & 1572864) == 0) {
                    int i33 = 524288;
                    int i34 = i4;
                    j4 = j2;
                    if ((i3 & 64) == 0 && hmlVarC.C(j4)) {
                        i33 = 1048576;
                    }
                    i8 = i34 | i33;
                } else {
                    j4 = j2;
                    i8 = i4;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i8 |= 12582912;
                } else {
                    if ((i & 12582912) == 0) {
                        i10 = i9;
                        i8 |= true != hmlVarC.F(fdapVar) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
                    }
                    i11 = i3 & 256;
                    boolean z5 = i11 != 0;
                    if (i11 == 0) {
                        i8 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        i8 |= true != hmlVarC.E(z) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
                    }
                    i12 = i3 & 512;
                    if (i12 == 0) {
                        i8 |= 805306368;
                    } else if ((i & 805306368) == 0) {
                        i8 |= true != hmlVarC.F(map) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
                    }
                    i13 = i8;
                    i14 = i3 & 1024;
                    if (i14 == 0) {
                        i17 = i2 | 6;
                        i15 = i14;
                        i16 = i12;
                    } else if ((i2 & 6) == 0) {
                        i15 = i14;
                        i16 = i12;
                        i17 = i2 | (true != hmlVarC.D(str) ? 2 : 4);
                    } else {
                        i15 = i14;
                        i16 = i12;
                        i17 = i2;
                    }
                    i18 = i3 & 2048;
                    if (i18 != 0) {
                        if ((i2 & 48) == 0) {
                            i19 = i18;
                            i17 |= true != hmlVarC.D(str2) ? 16 : i6;
                        }
                        int i35 = i17;
                        i20 = i3 & 4096;
                        if (i20 != 0) {
                            i35 |= 384;
                            i21 = i20;
                        } else {
                            i21 = i20;
                            if ((i2 & 384) == 0) {
                                i35 |= true != hmlVarC.F(fdatVar) ? 128 : 256;
                            }
                        }
                        if ((306783379 & i13) == 306783378 && (i35 & 147) == 146 && hmlVarC.I()) {
                            hmlVarC.s();
                            fdapVar3 = fdapVar;
                            str6 = str2;
                            hmlVar2 = hmlVarC;
                            icsVar9 = icsVar4;
                            jyqVar5 = jyqVar2;
                            j7 = j3;
                            icsVar8 = icsVar3;
                            khkVar4 = khkVar2;
                            z3 = z;
                            map3 = map;
                            str5 = str;
                            fdatVar3 = fdatVar;
                        } else {
                            i22 = i3 & 64;
                            i23 = i3 & 16;
                            i24 = i3 & 8;
                            hmlVarC.t();
                            if ((i & 1) != 0 || hmlVarC.G()) {
                                if (i30 != 0) {
                                    icsVar3 = ics.e;
                                }
                                if (i5 != 0) {
                                    icsVar4 = ics.e;
                                }
                                if (i24 == 0) {
                                    i13 &= -7169;
                                    j5 = glz.a(hmlVarC).q;
                                } else {
                                    j5 = j3;
                                }
                                if (i23 == 0) {
                                    jyqVar3 = glz.d(hmlVarC).j;
                                    i13 &= -57345;
                                } else {
                                    jyqVar3 = jyqVar2;
                                }
                                if (i7 != 0) {
                                    khkVar2 = null;
                                }
                                if (i22 != 0) {
                                    j4 = glz.a(hmlVarC).a;
                                    i13 &= -3670017;
                                }
                                fdap fdapVar4 = i10 == 0 ? null : fdapVar;
                                z2 = (!z5) | z;
                                Map map4 = i16 == 0 ? fcvp.a : map;
                                String str7 = i15 == 0 ? null : str;
                                str3 = i19 == 0 ? str2 : null;
                                if (i21 == 0) {
                                    str4 = str7;
                                    fdapVar2 = fdapVar4;
                                    i25 = i13;
                                    fdatVar2 = dijw.a;
                                    map2 = map4;
                                } else {
                                    map2 = map4;
                                    str4 = str7;
                                    fdapVar2 = fdapVar4;
                                    i25 = i13;
                                    fdatVar2 = fdatVar;
                                }
                                ics icsVar10 = icsVar4;
                                jyqVar4 = jyqVar3;
                                icsVar5 = icsVar3;
                                khkVar3 = khkVar2;
                                j6 = j4;
                                icsVar6 = icsVar10;
                            } else {
                                hmlVarC.s();
                                if (i24 != 0) {
                                    i13 &= -7169;
                                }
                                if (i23 != 0) {
                                    i13 &= -57345;
                                }
                                if (i22 != 0) {
                                    i13 &= -3670017;
                                }
                                fdapVar2 = fdapVar;
                                map2 = map;
                                str4 = str;
                                i25 = i13;
                                j5 = j3;
                                icsVar5 = icsVar3;
                                khkVar3 = khkVar2;
                                z2 = z;
                                fdatVar2 = fdatVar;
                                j6 = j4;
                                icsVar6 = icsVar4;
                                jyqVar4 = jyqVar2;
                                str3 = str2;
                            }
                            hmlVarC.l();
                            int i36 = i25;
                            fcti fctiVarN = n(dijtVar.e(), dijtVar.f());
                            list = (List) fctiVarN.a;
                            list2 = (List) fctiVarN.b;
                            final ics icsVar11 = icsVar5;
                            hmlVarC.v(-651316882);
                            if (list.size() == list2.size()) {
                                fdatVar2.a(hmlVarC, Integer.valueOf((i35 >> 6) & 14));
                                ((hmw) hmlVarC).ab();
                                hpx hpxVarL2 = hmlVarC.L();
                                if (hpxVarL2 != null) {
                                    final ics icsVar12 = icsVar6;
                                    final long j9 = j6;
                                    final fdat fdatVar4 = fdatVar2;
                                    final String str8 = str3;
                                    final long j10 = j5;
                                    final boolean z6 = z2;
                                    final khk khkVar5 = khkVar3;
                                    final fdap fdapVar5 = fdapVar2;
                                    final Map map5 = map2;
                                    final String str9 = str4;
                                    hpxVarL2.d = new fdat() { // from class: diiu
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdat
                                        public final Object a(Object obj, Object obj2) {
                                            ((Integer) obj2).intValue();
                                            dijt dijtVar2 = dijtVar;
                                            ics icsVar13 = icsVar11;
                                            ics icsVar14 = icsVar12;
                                            long j11 = j10;
                                            jyq jyqVar7 = jyqVar4;
                                            khk khkVar6 = khkVar5;
                                            long j12 = j9;
                                            fdap fdapVar6 = fdapVar5;
                                            boolean z7 = z6;
                                            Map map6 = map5;
                                            String str10 = str9;
                                            int i37 = i;
                                            String str11 = str8;
                                            int iA = hpy.a(i37 | 1);
                                            int iA2 = hpy.a(i2);
                                            dijr.f(dijtVar2, icsVar13, icsVar14, j11, jyqVar7, khkVar6, j12, fdapVar6, z7, map6, str10, str11, fdatVar4, (hml) obj, iA, iA2, i3);
                                            return fctx.a;
                                        }
                                    };
                                    return;
                                }
                                return;
                            }
                            int i37 = i6;
                            String str10 = str3;
                            fdat fdatVar5 = fdatVar2;
                            boolean z7 = z2;
                            hmw hmwVar2 = (hmw) hmlVarC;
                            hmwVar2.ab();
                            if (z7 && !list.isEmpty() && fcva.N(list) == null) {
                                i26 = i37;
                                icsVarA = efy.j(ics.e, 0.0f, 16.0f, 0.0f, 0.0f, 13);
                            } else {
                                i26 = i37;
                                icsVarA = icsVar11;
                            }
                            if (z7 && !list.isEmpty() && fcva.S(list) == null) {
                                icsVar7 = icsVar11;
                                icsVarA = icsVarA.a(efy.j(ics.e, 0.0f, 0.0f, 0.0f, 16.0f, 7));
                            } else {
                                icsVar7 = icsVar11;
                            }
                            int i38 = i35;
                            ixm ixmVarA = edl.a(ecr.c, ibw.j, hmlVarC, 0);
                            long jB = hmg.b(hmlVarC);
                            long j11 = jB ^ (jB >>> i26);
                            jyq jyqVar7 = jyqVar4;
                            hxi hxiVarAk = hmwVar2.ak();
                            ics icsVarB = icj.b(hmlVarC, icsVarA);
                            long j12 = j5;
                            fdae fdaeVar = jbb.a;
                            hmlVarC.x();
                            if (hmwVar2.z) {
                                hmlVarC.j(fdaeVar);
                            } else {
                                hmlVarC.z();
                            }
                            int i39 = (int) j11;
                            hsk.b(hmlVarC, ixmVarA, jbb.e);
                            hsk.b(hmlVarC, hxiVarAk, jbb.d);
                            fdat fdatVar6 = jbb.f;
                            if (hmwVar2.z || !fdbq.f(hmwVar2.S(), Integer.valueOf(i39))) {
                                Integer numValueOf = Integer.valueOf(i39);
                                hmwVar2.af(numValueOf);
                                hmlVarC.h(numValueOf, fdatVar6);
                            }
                            hsk.b(hmlVarC, icsVarB, jbb.c);
                            edp edpVar = edp.a;
                            hmlVarC.v(-722114334);
                            int size = list.size();
                            int i40 = 0;
                            while (i40 < size) {
                                int i41 = i40 + 1;
                                String str11 = (String) list.get(i40);
                                List list4 = (List) list2.get(i40);
                                if (str11 == null || fdgn.H(str11)) {
                                    hmw hmwVar3 = hmwVar2;
                                    jyqVar6 = jyqVar7;
                                    i27 = size;
                                    i28 = i41;
                                    hmlVar3 = hmlVarC;
                                    hmwVar = hmwVar3;
                                    j8 = j12;
                                    list3 = list;
                                    if (q(list4)) {
                                        hmlVar3.v(-909938297);
                                        Object objX = fcva.X(list4);
                                        objX.getClass();
                                        h(edpVar, (diim) objX, z7, hmlVar3, ((i36 >> 18) & 896) | 6);
                                        if (i28 < list2.size() && q((List) list2.get(i28))) {
                                            egt.a(egq.e(ics.e, 8.0f), hmlVar3);
                                        }
                                        hmwVar.ab();
                                    } else {
                                        hmlVar3.v(-909666334);
                                        hmwVar.ab();
                                    }
                                } else {
                                    hmlVarC.v(-910576773);
                                    if (list4.size() == 1 && (list4.get(0) instanceof diil)) {
                                        hmlVarC.v(-910515858);
                                        g(str11, icsVar6, hmlVarC, (i36 >> 3) & 112);
                                        hmwVar2.ab();
                                        hmw hmwVar4 = hmwVar2;
                                        jyqVar6 = jyqVar7;
                                        i27 = size;
                                        i28 = i41;
                                        hmlVar3 = hmlVarC;
                                        hmwVar = hmwVar4;
                                        j8 = j12;
                                        list3 = list;
                                    } else {
                                        if (list4.isEmpty()) {
                                            z4 = false;
                                        } else {
                                            z4 = false;
                                            if (r((diip) list4.get(0))) {
                                                hmlVarC.v(-910397004);
                                                dikb.a(str11, list4, hmlVarC, 0);
                                                hmwVar2.ab();
                                                hmw hmwVar5 = hmwVar2;
                                                jyqVar6 = jyqVar7;
                                                i27 = size;
                                                i28 = i41;
                                                hmlVar3 = hmlVarC;
                                                hmwVar = hmwVar5;
                                                list3 = list;
                                                j8 = j12;
                                            }
                                        }
                                        hmlVarC.v(-910335810);
                                        hml hmlVar4 = hmlVarC;
                                        hmwVar = hmwVar2;
                                        jyqVar6 = jyqVar7;
                                        i27 = size;
                                        i28 = i41;
                                        list3 = list;
                                        j8 = j12;
                                        i(str11, list4, dijtVar.a(), icsVar6, j8, jyqVar6, khkVar3, j6, fdapVar2, map2, str4, str10, hmlVar4, ((i36 << 3) & 268434432) | (i36 & 1879048192), i38 & 126);
                                        hmlVar3 = hmlVar4;
                                        hmwVar.ab();
                                    }
                                    hmwVar.ab();
                                }
                                list = list3;
                                j12 = j8;
                                i40 = i28;
                                size = i27;
                                jyqVar7 = jyqVar6;
                                hmwVar2 = hmwVar;
                                hmlVarC = hmlVar3;
                            }
                            hml hmlVar5 = hmlVarC;
                            hmwVar2.ab();
                            hmlVar5.n();
                            icsVar8 = icsVar7;
                            hmlVar2 = hmlVar5;
                            icsVar9 = icsVar6;
                            j7 = j12;
                            jyqVar5 = jyqVar7;
                            khkVar4 = khkVar3;
                            j4 = j6;
                            fdapVar3 = fdapVar2;
                            map3 = map2;
                            str5 = str4;
                            str6 = str10;
                            fdatVar3 = fdatVar5;
                            z3 = z7;
                        }
                        hpxVarL = hmlVar2.L();
                        if (hpxVarL != null) {
                            hpxVarL.d = new fdat() { // from class: diiv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdat
                                public final Object a(Object obj, Object obj2) {
                                    ((Integer) obj2).intValue();
                                    dijt dijtVar2 = dijtVar;
                                    ics icsVar13 = icsVar8;
                                    ics icsVar14 = icsVar9;
                                    long j13 = j7;
                                    jyq jyqVar8 = jyqVar5;
                                    khk khkVar6 = khkVar4;
                                    long j14 = j4;
                                    fdap fdapVar6 = fdapVar3;
                                    boolean z8 = z3;
                                    Map map6 = map3;
                                    String str12 = str5;
                                    int i42 = i;
                                    String str13 = str6;
                                    int iA = hpy.a(i42 | 1);
                                    int iA2 = hpy.a(i2);
                                    dijr.f(dijtVar2, icsVar13, icsVar14, j13, jyqVar8, khkVar6, j14, fdapVar6, z8, map6, str12, str13, fdatVar3, (hml) obj, iA, iA2, i3);
                                    return fctx.a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    i17 |= 48;
                    i19 = i18;
                    int i352 = i17;
                    i20 = i3 & 4096;
                    if (i20 != 0) {
                    }
                    if ((306783379 & i13) == 306783378) {
                        i22 = i3 & 64;
                        i23 = i3 & 16;
                        i24 = i3 & 8;
                        hmlVarC.t();
                        if ((i & 1) != 0) {
                            if (i30 != 0) {
                            }
                            if (i5 != 0) {
                            }
                            if (i24 == 0) {
                            }
                            if (i23 == 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i22 != 0) {
                            }
                            if (i10 == 0) {
                            }
                            z2 = (!z5) | z;
                            if (i16 == 0) {
                            }
                            if (i15 == 0) {
                            }
                            if (i19 == 0) {
                            }
                            if (i21 == 0) {
                            }
                            ics icsVar102 = icsVar4;
                            jyqVar4 = jyqVar3;
                            icsVar5 = icsVar3;
                            khkVar3 = khkVar2;
                            j6 = j4;
                            icsVar6 = icsVar102;
                            hmlVarC.l();
                            int i362 = i25;
                            fcti fctiVarN2 = n(dijtVar.e(), dijtVar.f());
                            list = (List) fctiVarN2.a;
                            list2 = (List) fctiVarN2.b;
                            final ics icsVar112 = icsVar5;
                            hmlVarC.v(-651316882);
                            if (list.size() == list2.size()) {
                            }
                        }
                    }
                    hpxVarL = hmlVar2.L();
                    if (hpxVarL != null) {
                    }
                }
                i10 = i9;
                i11 = i3 & 256;
                if (i11 != 0) {
                }
                if (i11 == 0) {
                }
                i12 = i3 & 512;
                if (i12 == 0) {
                }
                i13 = i8;
                i14 = i3 & 1024;
                if (i14 == 0) {
                }
                i18 = i3 & 2048;
                if (i18 != 0) {
                }
                i19 = i18;
                int i3522 = i17;
                i20 = i3 & 4096;
                if (i20 != 0) {
                }
                if ((306783379 & i13) == 306783378) {
                }
                hpxVarL = hmlVar2.L();
                if (hpxVarL != null) {
                }
            }
            icsVar4 = icsVar2;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            i7 = i3 & 32;
            if (i7 != 0) {
            }
            if ((i & 1572864) == 0) {
            }
            i9 = i3 & 128;
            if (i9 != 0) {
            }
            i10 = i9;
            i11 = i3 & 256;
            if (i11 != 0) {
            }
            if (i11 == 0) {
            }
            i12 = i3 & 512;
            if (i12 == 0) {
            }
            i13 = i8;
            i14 = i3 & 1024;
            if (i14 == 0) {
            }
            i18 = i3 & 2048;
            if (i18 != 0) {
            }
            i19 = i18;
            int i35222 = i17;
            i20 = i3 & 4096;
            if (i20 != 0) {
            }
            if ((306783379 & i13) == 306783378) {
            }
            hpxVarL = hmlVar2.L();
            if (hpxVarL != null) {
            }
        }
        icsVar3 = icsVar;
        i5 = i3 & 4;
        if (i5 == 0) {
        }
        icsVar4 = icsVar2;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        i7 = i3 & 32;
        if (i7 != 0) {
        }
        if ((i & 1572864) == 0) {
        }
        i9 = i3 & 128;
        if (i9 != 0) {
        }
        i10 = i9;
        i11 = i3 & 256;
        if (i11 != 0) {
        }
        if (i11 == 0) {
        }
        i12 = i3 & 512;
        if (i12 == 0) {
        }
        i13 = i8;
        i14 = i3 & 1024;
        if (i14 == 0) {
        }
        i18 = i3 & 2048;
        if (i18 != 0) {
        }
        i19 = i18;
        int i352222 = i17;
        i20 = i3 & 4096;
        if (i20 != 0) {
        }
        if ((306783379 & i13) == 306783378) {
        }
        hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void g(final String str, final ics icsVar, hml hmlVar, final int i) {
        int i2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(2071795734);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(icsVar) ? 16 : 32;
        }
        if ((i2 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
        } else {
            gvk.c(icsVar, glz.c(hmlVarC).a, glz.a(hmlVarC).p, 0L, 0.0f, 0.0f, null, hxe.d(-747277349, new dijp(str), hmlVarC), hmlVarC, 120);
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: dijg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int i4 = i;
                    String str2 = str;
                    int iA = hpy.a(i4 | 1);
                    dijr.g(str2, icsVar, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void h(final edp edpVar, final diim diimVar, final boolean z, hml hmlVar, final int i) {
        int i2;
        hml hmlVar2;
        int i3 = i & 6;
        hml hmlVarC = hmlVar.c(477427974);
        if (i3 == 0) {
            i2 = (true != hmlVarC.D(edpVar) ? 2 : 4) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= true != hmlVarC.D(diimVar) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i2 |= true != hmlVarC.E(z) ? 128 : 256;
        }
        if ((i2 & 147) == 146 && hmlVarC.I()) {
            hmlVarC.s();
            hmlVar2 = hmlVarC;
        } else {
            String str = diimVar.a;
            String str2 = diimVar.b;
            Uri uri = Uri.parse(str);
            iva ivaVar = iuz.d;
            ics icsVarA = iex.a(efy.i(egq.f(edp.a(ics.e, ibw.j), 48.0f, 400.0f), z ? 16.0f : 0.0f, 0.0f, 2), glz.c(hmlVarC).c);
            hmlVarC.v(5004770);
            int i4 = i2 & 112;
            hmw hmwVar = (hmw) hmlVarC;
            Object objS = hmwVar.S();
            if (i4 == 32 || objS == hmk.a) {
                objS = new fdae() { // from class: diiw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        int i5 = dijr.a;
                        fdap fdapVar = diimVar.c;
                        if (fdapVar != null) {
                            fdapVar.invoke(new ihs(9205357640488583168L));
                        }
                        return fctx.a;
                    }
                };
                hmwVar.af(objS);
            }
            hmwVar.ab();
            hmlVar2 = hmlVarC;
            djrv.a(uri, str2, dli.e(icsVarA, false, null, (fdae) objS, 15), null, null, null, ivaVar, null, 0.0f, 500, 500, null, null, null, null, null, hmlVar2, 12582912, 432, 518008);
        }
        hpx hpxVarL = hmlVar2.L();
        if (hpxVarL != null) {
            hpxVarL.d = new fdat() { // from class: diix
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    edp edpVar2 = edpVar;
                    int i5 = i;
                    diim diimVar2 = diimVar;
                    int iA = hpy.a(i5 | 1);
                    dijr.h(edpVar2, diimVar2, z, (hml) obj, iA);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0338  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(final String str, List list, String str2, final ics icsVar, final long j, final jyq jyqVar, final khk khkVar, final long j2, final fdap fdapVar, final Map map, final String str3, final String str4, hml hmlVar, final int i, final int i2) {
        int i3;
        Map map2;
        int i4;
        final List list2;
        juo juoVar;
        int i5;
        final hox hoxVar;
        boolean zD;
        Object objS;
        juo juoVar2;
        final hox hoxVar2;
        boolean zD2;
        Object objS2;
        boolean zD3;
        Object objS3;
        final String str5;
        int i6;
        boolean zD4;
        Object objS4;
        boolean z;
        int i7 = i & 6;
        hml hmlVarC = hmlVar.c(83880433);
        if (i7 == 0) {
            i3 = (true != hmlVarC.D(str) ? 2 : 4) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= true != hmlVarC.F(list) ? 16 : 32;
        }
        if ((i & 384) == 0) {
            i3 |= true != hmlVarC.D(str2) ? 128 : 256;
        }
        if ((i & 3072) == 0) {
            i3 |= true != hmlVarC.D(icsVar) ? 1024 : 2048;
        }
        if ((i & 24576) == 0) {
            i3 |= true != hmlVarC.C(j) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            i3 |= true != hmlVarC.D(jyqVar) ? 65536 : 131072;
        }
        if ((1572864 & i) == 0) {
            i3 |= true != hmlVarC.D(khkVar) ? 524288 : 1048576;
        }
        if ((12582912 & i) == 0) {
            i3 |= true != hmlVarC.C(j2) ? 4194304 : VCardConfig.FLAG_REFRAIN_IMAGE_EXPORT;
        }
        if ((100663296 & i) == 0) {
            i3 |= true != hmlVarC.F(fdapVar) ? VCardConfig.FLAG_REFRAIN_PHONE_NUMBER_FORMATTING : VCardConfig.FLAG_APPEND_TYPE_PARAM;
        }
        if ((805306368 & i) == 0) {
            map2 = map;
            i3 |= true != hmlVarC.F(map2) ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 536870912;
        } else {
            map2 = map;
        }
        int i8 = i3;
        if ((i2 & 6) == 0) {
            i4 = i2 | (true != hmlVarC.D(str3) ? 2 : 4);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= true != hmlVarC.D(str4) ? 16 : 32;
        }
        if ((306783379 & i8) == 306783378 && (i4 & 19) == 18 && hmlVarC.I()) {
            hmlVarC.s();
            list2 = list;
            str5 = str2;
        } else {
            hmlVarC.t();
            if ((i & 1) != 0 && !hmlVarC.G()) {
                hmlVarC.s();
            }
            hmlVarC.l();
            final Context context = (Context) hmlVarC.e(AndroidCompositionLocals_androidKt.b);
            int i9 = i8 >> 15;
            int i10 = (i8 & 126) | (i9 & 896);
            list2 = list;
            fcti fctiVarE = e(str, list2, j2, hmlVarC, i10, 0);
            juo juoVar3 = (juo) fctiVarE.a;
            List list3 = (List) fctiVarE.b;
            jul julVar = new jul((byte[]) null);
            julVar.e(juoVar3);
            if (str3 != null && str4 != null && !map2.isEmpty()) {
                ezs.a(julVar, str3, str4);
            }
            juo juoVarB = julVar.b();
            hmlVarC.v(-1633490746);
            boolean zD5 = hmlVarC.D(juoVar3) | hmlVarC.D(list3);
            hmw hmwVar = (hmw) hmlVarC;
            Object objS5 = hmwVar.S();
            if (zD5) {
                juoVar = juoVarB;
            } else {
                juoVar = juoVarB;
                if (objS5 != hmk.a) {
                    i5 = i9;
                }
                hoxVar = (hox) objS5;
                hmwVar.ab();
                hmlVarC.v(-1633490746);
                zD = hmlVarC.D(juoVar3) | hmlVarC.D(list3);
                objS = hmwVar.S();
                if (!zD || objS == hmk.a) {
                    juoVar2 = juoVar3;
                    objS = new hpl(null, hsi.a);
                    hmwVar.af(objS);
                } else {
                    juoVar2 = juoVar3;
                }
                hoxVar2 = (hox) objS;
                hmwVar.ab();
                hmlVarC.v(-995224539);
                hmlVarC.v(-995235461);
                hmlVarC.v(5004770);
                zD2 = hmlVarC.D(hoxVar2);
                objS2 = hmwVar.S();
                if (!zD2 || objS2 == hmk.a) {
                    objS2 = new fdap() { // from class: dijb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ivy ivyVar = (ivy) obj;
                            int i11 = dijr.a;
                            ivyVar.getClass();
                            hoxVar2.b(ivyVar);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                }
                hmwVar.ab();
                ics icsVarA = iyb.a(icsVar, (fdap) objS2);
                Object[] objArr = {juoVar2, list3, b(hoxVar)};
                hmlVarC.v(-1746271574);
                zD3 = hmlVarC.D(hoxVar) | hmlVarC.D(hoxVar2) | hmlVarC.F(list3);
                objS3 = hmwVar.S();
                if (!zD3 || objS3 == hmk.a) {
                    objS3 = new dijq(list3, hoxVar, hoxVar2);
                    hmwVar.af(objS3);
                }
                hmwVar.ab();
                ics icsVarB = itf.b(icsVarA, objArr, (PointerInputEventHandler) objS3);
                if (((Boolean) dljt.b(hmlVarC).b.invoke()).booleanValue()) {
                    str5 = str2;
                } else {
                    boolean z2 = (i8 & 896) == 256;
                    ico icoVar = ics.e;
                    hmlVarC.v(-1224400529);
                    boolean zF = z2 | hmlVarC.F(list2) | hmlVarC.F(context) | hmlVarC.D(hoxVar2);
                    Object objS6 = hmwVar.S();
                    if (zF || objS6 == hmk.a) {
                        str5 = str2;
                        objS6 = new fdap() { // from class: dijc
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                int i11 = dijr.a;
                                jtoVar.getClass();
                                String str6 = str5;
                                if (str6 != null) {
                                    jtk.k(jtoVar, str6);
                                }
                                List list4 = list2;
                                if (list4.size() > 0) {
                                    jtk.l(jtoVar, dijr.d(context, list4, dijr.a(hoxVar2)));
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS6);
                    } else {
                        str5 = str2;
                    }
                    hmwVar.ab();
                    icsVarB = icsVarB.a(jsh.c(icoVar, false, (fdap) objS6));
                }
                hmwVar.ab();
                if (((Boolean) dljt.b(hmlVarC).b.invoke()).booleanValue()) {
                    int i11 = i8 & 896;
                    ico icoVar2 = ics.e;
                    if (list2.size() > 0) {
                        i6 = i8;
                        z = true;
                    } else {
                        i6 = i8;
                        z = false;
                    }
                    hmlVarC.v(-1224400529);
                    boolean zF2 = (i11 == 256) | hmlVarC.F(list2) | hmlVarC.F(context) | hmlVarC.D(hoxVar2);
                    Object objS7 = hmwVar.S();
                    if (zF2 || objS7 == hmk.a) {
                        objS7 = new fdap() { // from class: dijd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj) {
                                jto jtoVar = (jto) obj;
                                int i12 = dijr.a;
                                jtoVar.getClass();
                                String str6 = str5;
                                if (str6 != null) {
                                    jtk.k(jtoVar, str6);
                                }
                                List list4 = list2;
                                if (list4.size() > 0) {
                                    jtk.l(jtoVar, dijr.d(context, list4, dijr.a(hoxVar2)));
                                }
                                return fctx.a;
                            }
                        };
                        hmwVar.af(objS7);
                    }
                    hmwVar.ab();
                    icsVarB = icsVarB.a(jsh.c(icoVar2, z, (fdap) objS7));
                } else {
                    i6 = i8;
                }
                hmwVar.ab();
                ics icsVarA2 = joj.a(icsVarB, "message_text");
                hmlVarC.v(-1633490746);
                zD4 = hmlVarC.D(hoxVar) | ((i6 & 234881024) != 67108864);
                objS4 = hmwVar.S();
                if (!zD4 || objS4 == hmk.a) {
                    objS4 = new fdap() { // from class: dije
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            jyi jyiVar = (jyi) obj;
                            int i12 = dijr.a;
                            jyiVar.getClass();
                            hoxVar.b(jyiVar);
                            fdap fdapVar2 = fdapVar;
                            if (fdapVar2 != null) {
                                fdapVar2.invoke(jyiVar);
                            }
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS4);
                }
                hmwVar.ab();
                dthx.a(juoVar, icsVarA2, j, 0L, 0L, khkVar, 0L, 0, false, 0, map, (fdap) objS4, jyqVar, hmlVarC, ((i6 >> 6) & 896) | ((i6 << 9) & 1879048192), (i5 & 57344) | (3670016 & (i6 << 3)), 15864);
            }
            i5 = i9;
            objS5 = new hpl(null, hsi.a);
            hmwVar.af(objS5);
            hoxVar = (hox) objS5;
            hmwVar.ab();
            hmlVarC.v(-1633490746);
            zD = hmlVarC.D(juoVar3) | hmlVarC.D(list3);
            objS = hmwVar.S();
            if (zD) {
                juoVar2 = juoVar3;
                objS = new hpl(null, hsi.a);
                hmwVar.af(objS);
                hoxVar2 = (hox) objS;
                hmwVar.ab();
                hmlVarC.v(-995224539);
                hmlVarC.v(-995235461);
                hmlVarC.v(5004770);
                zD2 = hmlVarC.D(hoxVar2);
                objS2 = hmwVar.S();
                if (!zD2) {
                    objS2 = new fdap() { // from class: dijb
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ivy ivyVar = (ivy) obj;
                            int i112 = dijr.a;
                            ivyVar.getClass();
                            hoxVar2.b(ivyVar);
                            return fctx.a;
                        }
                    };
                    hmwVar.af(objS2);
                    hmwVar.ab();
                    ics icsVarA3 = iyb.a(icsVar, (fdap) objS2);
                    Object[] objArr2 = {juoVar2, list3, b(hoxVar)};
                    hmlVarC.v(-1746271574);
                    zD3 = hmlVarC.D(hoxVar) | hmlVarC.D(hoxVar2) | hmlVarC.F(list3);
                    objS3 = hmwVar.S();
                    if (!zD3) {
                        objS3 = new dijq(list3, hoxVar, hoxVar2);
                        hmwVar.af(objS3);
                        hmwVar.ab();
                        ics icsVarB2 = itf.b(icsVarA3, objArr2, (PointerInputEventHandler) objS3);
                        if (((Boolean) dljt.b(hmlVarC).b.invoke()).booleanValue()) {
                        }
                        hmwVar.ab();
                        if (((Boolean) dljt.b(hmlVarC).b.invoke()).booleanValue()) {
                        }
                        hmwVar.ab();
                        ics icsVarA22 = joj.a(icsVarB2, "message_text");
                        hmlVarC.v(-1633490746);
                        zD4 = hmlVarC.D(hoxVar) | ((i6 & 234881024) != 67108864);
                        objS4 = hmwVar.S();
                        if (!zD4) {
                            objS4 = new fdap() { // from class: dije
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj) {
                                    jyi jyiVar = (jyi) obj;
                                    int i12 = dijr.a;
                                    jyiVar.getClass();
                                    hoxVar.b(jyiVar);
                                    fdap fdapVar2 = fdapVar;
                                    if (fdapVar2 != null) {
                                        fdapVar2.invoke(jyiVar);
                                    }
                                    return fctx.a;
                                }
                            };
                            hmwVar.af(objS4);
                            hmwVar.ab();
                            dthx.a(juoVar, icsVarA22, j, 0L, 0L, khkVar, 0L, 0, false, 0, map, (fdap) objS4, jyqVar, hmlVarC, ((i6 >> 6) & 896) | ((i6 << 9) & 1879048192), (i5 & 57344) | (3670016 & (i6 << 3)), 15864);
                        }
                    }
                }
            }
        }
        hpx hpxVarL = hmlVarC.L();
        if (hpxVarL != null) {
            final String str6 = str5;
            final List list4 = list2;
            hpxVarL.d = new fdat() { // from class: dijf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdat
                public final Object a(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    String str7 = str;
                    List list5 = list4;
                    String str8 = str6;
                    ics icsVar2 = icsVar;
                    long j3 = j;
                    jyq jyqVar2 = jyqVar;
                    khk khkVar2 = khkVar;
                    long j4 = j2;
                    fdap fdapVar2 = fdapVar;
                    Map map3 = map;
                    int i12 = i;
                    String str9 = str3;
                    int iA = hpy.a(i12 | 1);
                    int iA2 = hpy.a(i2);
                    dijr.i(str7, list5, str8, icsVar2, j3, jyqVar2, khkVar2, j4, fdapVar2, map3, str9, str4, (hml) obj, iA, iA2);
                    return fctx.a;
                }
            };
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final jvn j(fctc fctcVar) {
        return (jvn) fctcVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final jxx k(fctc fctcVar) {
        return (jxx) fctcVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final jxx l(fctc fctcVar) {
        return (jxx) fctcVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final List m(List list, int i, int i2) {
        fcww fcwwVar = new fcww((byte[]) null);
        int iA = ((diip) list.get(i)).a() + i2;
        for (diip diipVar : list.subList(i + 1, list.size())) {
            fcwwVar.add(diipVar.c(fddu.f(0, diipVar.b() - iA), diipVar.a() - iA));
        }
        return fcva.a(fcwwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final fcti n(String str, List list) {
        Object obj;
        Object obj2;
        int size = list.size();
        int i = 0;
        while (i < size) {
            diip diipVar = (diip) list.get(i);
            if ((diipVar instanceof diim) || (diipVar instanceof diil)) {
                String strSubstring = str.substring(diipVar.a());
                strSubstring.getClass();
                String string = fdgn.z(strSubstring).toString();
                fcti fctiVarN = n(string, m(list, i, strSubstring.length() - string.length()));
                Object obj3 = fctiVarN.a;
                Object obj4 = fctiVarN.b;
                String strSubstring2 = str.substring(0, diipVar.b());
                strSubstring2.getClass();
                String string2 = fdgn.y(strSubstring2).toString();
                fcww fcwwVar = new fcww((byte[]) null);
                boolean z = diipVar instanceof diil;
                if (z) {
                    int i2 = ((diil) diipVar).a;
                    String strSubstring3 = str.substring(0, i2);
                    strSubstring3.getClass();
                    fcwwVar.add(fdgn.y(strSubstring3).toString());
                    String strSubstring4 = str.substring(i2, r9.b - 1);
                    strSubstring4.getClass();
                    fcwwVar.add(strSubstring4);
                } else {
                    if (string2.length() > 0) {
                        fcwwVar.add(string2);
                    }
                    fcwwVar.add(null);
                }
                fcwwVar.addAll((Collection) obj3);
                List listA = fcva.a(fcwwVar);
                fcww fcwwVar2 = new fcww((byte[]) null);
                if (i != 0) {
                    fcwwVar2.add(list.subList(0, i));
                } else if (z || string2.length() > 0) {
                    fcwwVar2.add(fcvo.a);
                }
                fcwwVar2.add(fcva.b(diipVar));
                fcwwVar2.addAll((Collection) obj4);
                return new fcti(listA, fcva.a(fcwwVar2));
            }
            int i3 = i + 1;
            if (r(diipVar)) {
                diip diipVar2 = diipVar;
                do {
                    diip diipVar3 = (diip) fcva.Q(list, i3);
                    if (diipVar3 == null) {
                        break;
                    }
                    if (!r(diipVar3)) {
                        if (diipVar3.b() <= diipVar2.a()) {
                            break;
                            break;
                        }
                        break;
                    }
                    diipVar2 = diipVar3;
                    i3++;
                } while (i3 <= list.size());
                if (i3 == list.size()) {
                    obj2 = null;
                    obj = null;
                } else {
                    String strSubstring5 = str.substring(diipVar2.a());
                    strSubstring5.getClass();
                    String string3 = fdgn.z(strSubstring5).toString();
                    fcti fctiVarN2 = n(string3, m(list, i3 - 1, strSubstring5.length() - string3.length()));
                    obj = fctiVarN2.a;
                    obj2 = fctiVarN2.b;
                }
                fcww fcwwVar3 = new fcww((byte[]) null);
                if (diipVar.b() > 0) {
                    String strSubstring6 = str.substring(0, diipVar.b());
                    strSubstring6.getClass();
                    fcwwVar3.add(strSubstring6);
                }
                String strSubstring7 = str.substring(diipVar.b(), diipVar2.a());
                strSubstring7.getClass();
                fcwwVar3.add(strSubstring7);
                List list2 = (List) obj;
                if (list2 != null) {
                    fcwwVar3.addAll(list2);
                }
                List listA2 = fcva.a(fcwwVar3);
                fcww fcwwVar4 = new fcww((byte[]) null);
                if (diipVar.b() > 0) {
                    fcwwVar4.add(list.subList(0, i));
                }
                List<diip> listSubList = list.subList(i, i3);
                ArrayList arrayList = new ArrayList(fcva.p(listSubList, 10));
                for (diip diipVar4 : listSubList) {
                    arrayList.add(diipVar4.c(diipVar4.b() - diipVar.b(), diipVar4.a() - diipVar.b()));
                }
                fcwwVar4.add(arrayList);
                List list3 = (List) obj2;
                if (list3 != null) {
                    fcwwVar4.addAll(list3);
                }
                return new fcti(listA2, fcva.a(fcwwVar4));
            }
            i = i3;
        }
        if (str.length() == 0) {
            str = null;
        }
        return new fcti(fcva.b(str), fcva.b(list));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void o(List list, int i, boolean z) {
        diip diipVar = (diip) list.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean p(diip diipVar) {
        return (diipVar instanceof diin) && ((diin) diipVar).a == dijs.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean q(List list) {
        return list.size() == 1 && (list.get(0) instanceof diim);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean r(diip diipVar) {
        return (diipVar instanceof diin) && b.contains(((diin) diipVar).a);
    }
}
