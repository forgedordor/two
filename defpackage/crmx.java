package defpackage;

import android.content.Context;
import android.provider.Settings;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crmx implements cqci {
    public static final cqce a = cqce.g("Bugle", "BuglePhoneNumberUtils");
    private static final cqbr f = new cqbr(TimeUnit.SECONDS.toMillis(10));
    private static final cqbr g = new cqbr(TimeUnit.SECONDS.toMillis(10));
    private static final ejxr h = ejxx.a(new ejxr() { // from class: crms
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            cqce cqceVar = crmx.a;
            return Pattern.compile("\\s");
        }
    });
    public final fcsu b;
    public final eygg c;
    public final fcsu d;
    public final fcsu e;
    private final Context j;
    private final crnf k;
    private final csq i = new csq();
    private final ejxr l = ejxx.a(new ejxr() { // from class: crmt
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            cqce cqceVar = crmx.a;
            return ekhx.o(((ewto) dfog.o().a.an.a()).b);
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crmx(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, crnf crnfVar, eygg eyggVar) {
        this.j = context;
        this.b = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.k = crnfVar;
        this.c = eyggVar;
        cqaz.l(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final csq O(String str) {
        if (str == null) {
            str = "";
        }
        csq csqVar = this.i;
        csq csqVar2 = (csq) csqVar.get(str);
        if (csqVar2 != null) {
            return csqVar2;
        }
        csq csqVar3 = new csq();
        csqVar.put(str, csqVar3);
        return csqVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Optional P(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str) || str.length() < 5) {
            return Optional.empty();
        }
        if (str.length() == 6) {
            return Optional.of(str);
        }
        return Optional.of(String.format(Locale.US, "%03d%03d", Integer.valueOf(Integer.parseInt(str.substring(0, 3))), Integer.valueOf(Integer.parseInt(str.substring(3)))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String A() {
        return this.k.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String B(String str, ephg ephgVar) {
        cqbd cqbdVarD = a.d();
        cqbdVarD.K(f, str);
        cqbdVarD.I("format if normalized.");
        cqbdVarD.k(str);
        cqbdVarD.A("format", ephgVar);
        cqbdVarD.r();
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            return ((ephj) this.c.b()).b(e(str, null), ephgVar);
        } catch (ephe unused) {
            return str;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r3v8, types: [alqm, java.lang.Object] */
    public final HashSet C() {
        HashSet hashSet = new HashSet();
        fcsu fcsuVar = this.e;
        Iterator it = ((crny) fcsuVar.b()).m().iterator();
        while (it.hasNext()) {
            Optional optionalI = ((crny) fcsuVar.b()).h(((crof) it.next()).a()).i(true);
            hashSet.add(optionalI.isPresent() ? ejwk.b(optionalI.get().h()) : "");
        }
        return hashSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void D(String str, String str2, crmw crmwVar) {
        synchronized (this.i) {
            O(str2).put(str, crmwVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean E() {
        return Settings.Global.getInt(((crnp) this.d.b()).b.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean F() {
        TelephonyManager telephonyManager = (TelephonyManager) ((crnp) this.d.b()).d.get();
        return telephonyManager != null && telephonyManager.getPhoneType() == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean G() {
        return ((crnp) this.d.b()).d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean H(String str) {
        try {
            return PhoneNumberUtils.isEmergencyNumber(str);
        } catch (Exception e) {
            a.o("isEmergencyNumber: unexpected exception", e);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean I(String str) {
        if (dhim.d(str)) {
            return false;
        }
        return str.equals(w(str, "", etdn.ZZ.eW, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean J(ephf ephfVar) {
        return ((ephj) this.c.b()).i(ephfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean K() {
        return ((crnp) this.d.b()).f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final boolean L(String str) {
        try {
            return ((ephj) this.c.b()).j(e(str, ""));
        } catch (ephe unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean M(String str) {
        if (dhim.d(str) || str.charAt(0) != '+') {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int N(ephf ephfVar) {
        return ((ephj) this.c.b()).m(ephfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final crmw a(String str, String str2) {
        boolean z;
        ephj ephjVar = (ephj) this.c.b();
        try {
            ephf ephfVarE = e(str, ejwk.a(str2));
            ejxr ejxrVar = this.l;
            boolean z2 = true;
            if (((ekhx) ejxrVar.get()).isEmpty() || !ephfVarE.e()) {
                z = false;
            } else {
                if (((ekhx) ejxrVar.get()).contains(z(new crnc(ephfVarE.a()))) && J(ephfVarE)) {
                    z = true;
                }
            }
            boolean z3 = N(ephfVarE) == 1;
            crmm crmmVar = new crmm();
            crmmVar.b(ephjVar.b(ephfVarE, ephg.E164));
            if (!z && !z3) {
                z2 = false;
            }
            crmmVar.d(z2);
            crmmVar.c(z3);
            return crmmVar.a();
        } catch (ephe e) {
            cqbd cqbdVarA = a.a();
            cqbdVarA.I("Not able to parse phone number");
            cqbdVarA.k(str);
            cqbdVarA.I("for country");
            cqbdVarA.I(str2);
            cqbdVarA.s(e);
            crmm crmmVar2 = new crmm();
            crmmVar2.b(str);
            crmmVar2.d(false);
            crmmVar2.c(false);
            return crmmVar2.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final crmw b(String str, String str2) {
        crmw crmwVar;
        synchronized (this.i) {
            crmwVar = (crmw) O(str2).get(str);
        }
        return crmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final crnc c(String str) {
        return new crnc(((ephj) this.c.b()).a(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekhx d() {
        return (ekhx) Collection.EL.stream(((crny) this.e.b()).m()).map(new Function() { // from class: crmq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((crny) this.a.e.b()).h(((crof) obj).a()).i(true);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).flatMap(new Function() { // from class: crmr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Optional) obj).stream();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(ekcv.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ephf e(String str, String str2) {
        return ((ephj) this.c.b()).n(((Pattern) h.get()).matcher(str).replaceAll(""), str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional f(String str) {
        try {
            return Optional.of(new crnc(e(str, "").a()));
        } catch (ephe unused) {
            return Optional.empty();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional g(String str, String str2) {
        try {
            return Optional.of(new crnc(e(str, str2).a()));
        } catch (ephe unused) {
            return Optional.empty();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional h() {
        TelephonyManager telephonyManager = (TelephonyManager) ((crnp) this.d.b()).d.get();
        return P(telephonyManager == null ? null : telephonyManager.getSimOperator());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cqci
    public final void i(int i) {
        csq csqVar = this.i;
        synchronized (csqVar) {
            csqVar.clear();
            ((ephj) this.c.b()).p();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional j() {
        TelephonyManager telephonyManager = (TelephonyManager) ((crnp) this.d.b()).d.get();
        return P(telephonyManager == null ? null : telephonyManager.getNetworkOperator());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional k() {
        if (dfog.O()) {
            return Optional.ofNullable(ejwk.a(r()));
        }
        fcsu fcsuVar = this.b;
        fcsuVar.getClass();
        String strB = ((crmu) fcsuVar.b()).b();
        if (crpq.a(strB)) {
            strB = s();
        }
        return Optional.ofNullable(ejwk.a(strB));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String l(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return String.format(lad.a(this.j.getResources().getConfiguration()).f(0), "%03d%03d", Integer.valueOf(Integer.parseInt(str)), Integer.valueOf(Integer.parseInt(str2)));
            } catch (NumberFormatException unused) {
            }
        }
        cqbd cqbdVarE = a.e();
        cqbdVarE.I("canonicalizeMccMnc: invalid mccmnc.");
        cqbdVarE.A("mcc", str);
        cqbdVarE.A("mnc", str2);
        cqbdVarE.r();
        return String.valueOf(str).concat(String.valueOf(str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m(ephf ephfVar, ephg ephgVar) {
        return ((ephj) this.c.b()).b(ephfVar, ephgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final String n(String str) {
        return B(str, ephg.INTERNATIONAL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String o(String str) {
        return str.toUpperCase(lad.a(this.j.getResources().getConfiguration()).f(0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final String p(String str) {
        fcsu fcsuVar = this.b;
        cqaz.l(fcsuVar);
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iA = ((crmu) fcsuVar.b()).a();
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isDigit(str.charAt(i2))) {
                i++;
            }
        }
        if (i < iA) {
            return str;
        }
        String strR = r();
        crnc crncVar = (dfog.O() && strR.isEmpty()) ? new crnc(0) : c(strR);
        try {
            ephf ephfVarE = e(str, strR);
            crnc crncVar2 = new crnc(ephfVarE.a());
            ephg ephgVar = (crncVar.b() || !crncVar2.equals(crncVar)) ? ephg.INTERNATIONAL : ephg.NATIONAL;
            String strB = ((ephj) this.c.b()).b(ephfVarE, ephgVar);
            cqbd cqbdVarD = a.d();
            cqbdVarD.K(g, str);
            cqbdVarD.I("format for display.");
            cqbdVarD.k(str);
            cqbdVarD.I("-->");
            cqbdVarD.k(strB);
            cqbdVarD.A("systemCountry", strR);
            cqbdVarD.A("systemCountryCode", crncVar);
            cqbdVarD.A("callCode", crncVar2);
            cqbdVarD.A("phoneNumberFormat", ephgVar);
            cqbdVarD.r();
            return strB;
        } catch (ephe e) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("formatForDisplay: invalid phone number");
            cqbdVarE.k(str);
            cqbdVarE.I("with country");
            cqbdVarE.I(strR);
            cqbdVarE.s(e);
            return str;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final String q() {
        return ((crnp) this.d.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String r() {
        fcsu fcsuVar = this.b;
        cqaz.l(fcsuVar);
        String strB = ((crmu) fcsuVar.b()).b();
        return crpq.a(strB) ? dfog.O() ? this.k.b() : this.k.c() : strB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String s() {
        Locale localeF = lad.a(this.j.getResources().getConfiguration()).f(0);
        String country = localeF.getCountry();
        if (TextUtils.isEmpty(country)) {
            return null;
        }
        return country.toUpperCase(localeF);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String t(int[] iArr) {
        return String.format(lad.a(this.j.getResources().getConfiguration()).f(0), "%03d%03d", Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String u(ephf ephfVar) {
        return ((ephj) this.c.b()).d(ephfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String v(String str, String str2) {
        return w(str, str, str2, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String w(String str, String str2, String str3, boolean z) {
        crmw crmwVarB = b(str, str3);
        if (crmwVarB == null) {
            crmwVarB = a(str, str3);
            D(str, str3, crmwVarB);
        }
        if (crmwVarB.c() || !z) {
            return crmwVarB.c() ? crmwVarB.a() : str2;
        }
        throw new IllegalArgumentException("Phone number could not be normalized");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String x(String str) {
        return v(str, r());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String y(String str, boolean z) {
        return w(str, str, (String) k().orElse(etdn.ZZ.eW), z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String z(crnc crncVar) {
        return ((ephj) this.c.b()).e(crncVar.a);
    }
}
