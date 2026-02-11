package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public class ojx {
    public static final /* synthetic */ int h = 0;
    public final String c;
    public final onf d;
    public oka e;
    public CharSequence f;
    public final cvx g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        new LinkedHashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ojx(oky okyVar) {
        Map map = ola.a;
        this.c = okz.b(okyVar.getClass());
        this.d = new onf(this);
        this.g = new cvx(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final List j() {
        return this.d.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, oli.e);
        typedArrayObtainAttributes.getClass();
        String string = typedArrayObtainAttributes.getString(2);
        onf onfVar = this.d;
        if (string == null) {
            onfVar.a(0);
        } else {
            if (fdgn.H(string)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String strConcat = "android-app://androidx.navigation/".concat(string);
            final ojs ojsVar = new ojs(strConcat, null, null);
            List listA = oim.a(onfVar.d, new fdap() { // from class: onc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    ((String) obj).getClass();
                    return Boolean.valueOf(!ojsVar.a().contains(r2));
                }
            });
            if (!listA.isEmpty()) {
                throw new IllegalArgumentException("Cannot set route \"" + string + "\" for destination " + onfVar.a + ". Following required arguments are missing: " + listA);
            }
            onfVar.g = fctd.a(new fdae() { // from class: ond
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return new ojs(strConcat, null, null);
                }
            });
            onfVar.a(strConcat.hashCode());
        }
        onfVar.f = string;
        if (typedArrayObtainAttributes.hasValue(1)) {
            onfVar.a(typedArrayObtainAttributes.getResourceId(1, 0));
            onfVar.b = ojv.a(new omn(context), c());
        }
        this.f = typedArrayObtainAttributes.getText(0);
        typedArrayObtainAttributes.recycle();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean b() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return this.d.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Bundle d(Bundle bundle) {
        onf onfVar = this.d;
        if (bundle == null && onfVar.d.isEmpty()) {
            return null;
        }
        Bundle bundleA = lab.a((fcti[]) Arrays.copyOf(new fcti[0], 0));
        Map map = onfVar.d;
        for (Map.Entry entry : map.entrySet()) {
            ((oil) entry.getValue()).a((String) entry.getKey(), bundleA);
        }
        if (bundle != null) {
            bundleA.putAll(bundle);
            for (Map.Entry entry2 : map.entrySet()) {
                String str = (String) entry2.getKey();
                oil oilVar = (oil) entry2.getValue();
                str.getClass();
                if (oilVar.b || !pis.g(bundleA, str) || !pis.h(bundleA, str)) {
                    try {
                        oilVar.a.b(bundleA, str);
                    } catch (IllegalStateException unused) {
                    }
                }
                throw new IllegalArgumentException("Wrong argument type for '" + str + "' in argument savedState. " + oilVar.a.e() + " expected.");
            }
        }
        return bundleA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final oik e(int i) {
        cvx cvxVar = this.g;
        oik oikVar = cvxVar.c() == 0 ? null : (oik) cvy.a(cvxVar, i);
        if (oikVar != null) {
            return oikVar;
        }
        oka okaVar = this.e;
        if (okaVar == null) {
            return null;
        }
        return okaVar.e(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[EDGE_INSN: B:31:0x00ae->B:32:0x00af BREAK  A[LOOP:1: B:23:0x007b->B:47:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ojx)) {
            ojx ojxVar = (ojx) obj;
            boolean zF = fdbq.f(j(), ojxVar.j());
            cvx cvxVar = this.g;
            if (cvxVar.c() == ojxVar.g.c()) {
                cvxVar.getClass();
                Iterator itA = fdey.b(new cvz(cvxVar)).a();
                while (itA.hasNext()) {
                    int iIntValue = ((Number) itA.next()).intValue();
                    if (!fdbq.f(cvy.a(cvxVar, iIntValue), cvy.a(ojxVar.g, iIntValue))) {
                        z = false;
                        break;
                    }
                }
                z = true;
                if (i().size() != ojxVar.i().size()) {
                    Iterator itA2 = fcwa.q(i()).a();
                    while (itA2.hasNext()) {
                        Map.Entry entry = (Map.Entry) itA2.next();
                        if (!ojxVar.i().containsKey(entry.getKey()) || !fdbq.f(ojxVar.i().get(entry.getKey()), entry.getValue())) {
                            z2 = false;
                            break;
                        }
                    }
                    z2 = true;
                    if (c() != ojxVar.c() && fdbq.f(h(), ojxVar.h()) && zF && z && z2) {
                        return true;
                    }
                } else {
                    z2 = false;
                    if (c() != ojxVar.c()) {
                    }
                }
            } else {
                z = false;
                if (i().size() != ojxVar.i().size()) {
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ojw f(ojt ojtVar) {
        boolean zE;
        boolean zE2;
        Bundle bundle;
        String str;
        fdgl fdglVarE;
        fdgd fdgdVarC;
        String str2;
        fdgl fdglVarD;
        String str3;
        fdgd fdgdVarC2;
        onf onfVar = this.d;
        List<ojs> list = onfVar.c;
        Bundle bundle2 = null;
        if (list.isEmpty()) {
            return null;
        }
        ojw ojwVar = null;
        for (ojs ojsVar : list) {
            Uri uri = ojtVar.a;
            if (ojsVar.e() == null) {
                zE = true;
            } else if (uri == null) {
                zE = false;
            } else {
                fdgl fdglVarE2 = ojsVar.e();
                fdglVarE2.getClass();
                zE = fdglVarE2.e(uri.toString());
            }
            if (zE) {
                String str4 = ojtVar.b;
                String str5 = ojsVar.d;
                if (str5 == null ? true : str4 == null ? false : fdbq.f(str5, str4)) {
                    String str6 = ojtVar.c;
                    if (ojsVar.e == null) {
                        zE2 = true;
                    } else if (str6 == null) {
                        zE2 = false;
                    } else {
                        fdgl fdglVarD2 = ojsVar.d();
                        fdglVarD2.getClass();
                        zE2 = fdglVarD2.e(str6);
                    }
                    if (zE2) {
                        if (uri != null) {
                            Map map = onfVar.d;
                            fdgl fdglVarE3 = ojsVar.e();
                            if (fdglVarE3 == null) {
                                bundle = null;
                                int size = (uri == null || (str3 = ojsVar.c) == null) ? 0 : fcva.as(uri.getPathSegments(), okr.b(str3).getPathSegments()).size();
                                String str7 = ojtVar.b;
                                boolean z = str7 == null && fdbq.f(str7, ojsVar.d);
                                str = ojtVar.c;
                                int iA = -1;
                                if (str != null && (str2 = ojsVar.e) != null) {
                                    fdglVarD = ojsVar.d();
                                    fdglVarD.getClass();
                                    if (fdglVarD.e(str)) {
                                        iA = new ojq(str2).compareTo(new ojq(str));
                                    }
                                }
                                int i = iA;
                                if (bundle != null) {
                                    ojw ojwVar2 = new ojw(onfVar.a, bundle, ojsVar.k, size, z, i);
                                    if (ojwVar == null || ojwVar2.compareTo(ojwVar) > 0) {
                                        ojwVar = ojwVar2;
                                    }
                                } else if (z || i >= 0) {
                                    Map map2 = onfVar.d;
                                    final Bundle bundleA = lab.a((fcti[]) Arrays.copyOf(new fcti[0], 0));
                                    if (uri != null && (fdglVarE = ojsVar.e()) != null && (fdgdVarC = fdglVarE.c(uri.toString())) != null) {
                                        ojsVar.f(fdgdVarC, bundleA, map2);
                                        if (ojsVar.h()) {
                                            ojsVar.g(uri, bundleA, map2);
                                        }
                                    }
                                    if (oim.a(map2, new fdap() { // from class: one
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdap
                                        public final Object invoke(Object obj) {
                                            ((String) obj).getClass();
                                            return Boolean.valueOf(!pis.g(bundleA, r2));
                                        }
                                    }).isEmpty()) {
                                    }
                                }
                            } else {
                                fdgd fdgdVarC3 = fdglVarE3.c(uri.toString());
                                if (fdgdVarC3 == null) {
                                    bundle = bundle2;
                                    if (uri == null) {
                                        String str72 = ojtVar.b;
                                        if (str72 == null) {
                                            str = ojtVar.c;
                                            int iA2 = -1;
                                            if (str != null) {
                                                fdglVarD = ojsVar.d();
                                                fdglVarD.getClass();
                                                if (fdglVarD.e(str)) {
                                                }
                                            }
                                            int i2 = iA2;
                                            if (bundle != null) {
                                            }
                                        }
                                    }
                                } else {
                                    final Bundle bundleA2 = lab.a((fcti[]) Arrays.copyOf(new fcti[0], 0));
                                    if (ojsVar.f(fdgdVarC3, bundleA2, map) && (!ojsVar.h() || ojsVar.g(uri, bundleA2, map))) {
                                        String fragment = uri.getFragment();
                                        fdgl fdglVar = (fdgl) ojsVar.i.a();
                                        if (fdglVar != null && (fdgdVarC2 = fdglVar.c(String.valueOf(fragment))) != null) {
                                            List listB = ojsVar.b();
                                            ArrayList arrayList = new ArrayList(fcva.p(listB, 10));
                                            int i3 = 0;
                                            for (Object obj : listB) {
                                                int i4 = i3 + 1;
                                                if (i3 < 0) {
                                                    fcva.m();
                                                }
                                                String str8 = (String) obj;
                                                fdgc fdgcVarB = ((fdgg) fdgdVarC2).b.b(i4);
                                                String strA = fdgcVarB != null ? okr.a(fdgcVarB.a) : null;
                                                oil oilVar = (oil) map.get(str8);
                                                if (strA == null) {
                                                    strA = "";
                                                }
                                                try {
                                                    ojs.i(bundleA2, str8, strA, oilVar);
                                                    arrayList.add(fctx.a);
                                                    i3 = i4;
                                                } catch (IllegalArgumentException unused) {
                                                }
                                            }
                                        }
                                        if (oim.a(map, new fdap() { // from class: ojp
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj2) {
                                                fdgl fdglVar2 = ojs.a;
                                                ((String) obj2).getClass();
                                                return Boolean.valueOf(!pis.g(bundleA2, r2));
                                            }
                                        }).isEmpty()) {
                                            bundle = bundleA2;
                                        }
                                    }
                                    if (uri == null) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            bundle2 = null;
        }
        return ojwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String g() {
        return this.d.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String h() {
        return this.d.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int hashCode() {
        int iC = c() * 31;
        String strH = h();
        int iHashCode = iC + (strH != null ? strH.hashCode() : 0);
        for (ojs ojsVar : j()) {
            int i = iHashCode * 31;
            String str = ojsVar.c;
            int iHashCode2 = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = ojsVar.d;
            int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = ojsVar.e;
            iHashCode = iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }
        Iterator itA = cwb.a(this.g);
        while (itA.hasNext()) {
            oik oikVar = (oik) itA.next();
            int i2 = ((iHashCode * 31) + oikVar.a) * 31;
            okg okgVar = oikVar.b;
            iHashCode = i2 + (okgVar != null ? okgVar.hashCode() : 0);
            Bundle bundle = oikVar.c;
            if (bundle != null) {
                iHashCode = (iHashCode * 31) + piu.a(bundle);
            }
        }
        for (String str4 : i().keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str4.hashCode()) * 31;
            Object obj = i().get(str4);
            iHashCode = iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Map i() {
        return fcwa.l(this.d.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        if (g() == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(c()));
        } else {
            sb.append(g());
        }
        sb.append(")");
        String strH = h();
        if (strH != null && !fdgn.H(strH)) {
            sb.append(" route=");
            sb.append(h());
        }
        if (this.f != null) {
            sb.append(" label=");
            sb.append(this.f);
        }
        return sb.toString();
    }
}
