package defpackage;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.EditText;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.ui.rcs.setup.manual.PhoneNumberInputV2Activity;
import j$.time.Duration;
import j$.util.Optional;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class czte implements czts {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/ui/rcs/setup/manual/PhoneNumberInputBottomSheetFragmentPeer");
    public static final cqce b = cqce.g("Bugle", "PhoneNumberInputBottomSheetFragmentPeer");
    private final String A;
    private final fcsu B;
    private final fcsu C;
    private final fcsu D;
    private final fcsu E;
    private final fcsu F;
    private final fcsu G;
    private final fcsu H;
    private final fcsu I;
    public final czsw d;
    public final String e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fcsu m;
    public final fcsu n;
    public final fcsu o;
    public final fcsu p;
    public final fcsu q;
    public ecww r;
    public cztn s;
    public final ejxr t;
    public adj u;
    public egps v;
    public egps w;
    public cztr z;
    public final AtomicReference c = new AtomicReference(Optional.empty());
    public final egps x = new egps<Void, Void>() { // from class: czte.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egps
        public final /* bridge */ /* synthetic */ void c(Object obj, Object obj2) {
            czte.b.m("Successfully stored manually entered phone number to disk");
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egps
        public final /* bridge */ /* synthetic */ void f(Object obj, Throwable th) {
            czte.b.o("Error while trying to save manually entered phone number to disk", th);
        }

        @Override // defpackage.egps
        public final /* synthetic */ void b(Object obj) {
        }
    };
    public final egps y = new egps<String, Void>() { // from class: czte.2
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egps
        public final /* bridge */ /* synthetic */ void c(Object obj, Object obj2) {
            ((ekrd) ((ekrd) czte.a.h()).h("com/google/android/apps/messaging/ui/rcs/setup/manual/PhoneNumberInputBottomSheetFragmentPeer$2", "onSuccess", 250, "PhoneNumberInputBottomSheetFragmentPeer.java")).t("Successfully incremented daily retry counter for simId: %s", dhiz.SIM_ID.c((String) obj));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egps
        public final /* bridge */ /* synthetic */ void f(Object obj, Throwable th) {
            ((ekrd) ((ekrd) ((ekrd) czte.a.j()).g(th)).h("com/google/android/apps/messaging/ui/rcs/setup/manual/PhoneNumberInputBottomSheetFragmentPeer$2", "onFailure", 257, "PhoneNumberInputBottomSheetFragmentPeer.java")).t("Failed to increment daily retry counter for simId: %s", dhiz.SIM_ID.c((String) obj));
        }

        @Override // defpackage.egps
        public final /* synthetic */ void b(Object obj) {
        }
    };

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czte(czsw czswVar, cztp cztpVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, final fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fcsu fcsuVar21) {
        this.d = czswVar;
        this.A = cztpVar.d;
        this.B = fcsuVar;
        this.f = fcsuVar2;
        this.C = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.D = fcsuVar7;
        this.E = fcsuVar8;
        this.j = fcsuVar9;
        this.F = fcsuVar10;
        this.k = fcsuVar11;
        this.t = ejxx.a(new ejxr() { // from class: czsy
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return ((czqs) fcsuVar12.b()).a(emfe.PROVISIONING_UI_TYPE_STREAMLINED_PHONE_NUMBER_INPUT, 4);
            }
        });
        this.G = fcsuVar13;
        this.l = fcsuVar14;
        this.n = fcsuVar15;
        this.m = fcsuVar16;
        this.H = fcsuVar17;
        this.o = fcsuVar18;
        this.p = fcsuVar19;
        this.q = fcsuVar20;
        this.I = fcsuVar21;
        if ((cztpVar.b & 1) == 0) {
            throw new IllegalArgumentException("PhoneNumberInputBottomSheetFragment does not have simId");
        }
        this.e = cztpVar.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final Button a() {
        return (Button) this.d.N().findViewById(R.id.continue_button);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final EditText b() {
        return (EditText) this.d.N().findViewById(R.id.country_code_text);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final EditText c() {
        return (EditText) this.d.N().findViewById(R.id.phone_number_text);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final alqm d() {
        Editable text = c().getText();
        final ecww ecwwVar = this.r;
        return (text == null || ecwwVar == null) ? ((alrj) this.H.b()).f() : ((alrj) this.H.b()).c(text.toString(), new ejxr() { // from class: czta
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return Optional.of(ecwwVar.c);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cztn e() {
        if (this.r != null) {
            this.s = new cztn(this, this.r.c);
        } else {
            this.s = new cztn(this);
        }
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ecww f() {
        ecww ecwwVar;
        ecww ecwwVar2 = this.r;
        if (ecwwVar2 != null) {
            return ecwwVar2;
        }
        byte[] bArrR = ((crqv) this.f.b()).r("manual_msisdn_entered_country_code");
        String upperCase = null;
        if (bArrR != null) {
            try {
                ecwwVar = (ecww) evsn.parseFrom(ecww.a, bArrR);
            } catch (evtj e) {
                b.s("Not able to parse country code from SharedPrefs", e);
            }
        } else {
            ecwwVar = null;
        }
        if (ecwwVar != null) {
            return ecwwVar;
        }
        czsw czswVar = this.d;
        TelephonyManager telephonyManager = (TelephonyManager) czswVar.fg().getSystemService("phone");
        if (telephonyManager != null) {
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (TextUtils.isEmpty(simCountryIso)) {
                Locale localeC = craf.c(czswVar.A());
                if (localeC != null) {
                    String country = localeC.getCountry();
                    if (!TextUtils.isEmpty(country)) {
                        upperCase = country.toUpperCase(Locale.ENGLISH);
                    }
                }
            } else {
                upperCase = simCountryIso;
            }
        }
        if (TextUtils.isEmpty(upperCase)) {
            return ecww.a;
        }
        String strD = ejuf.d(upperCase);
        crnc crncVarC = ((crmx) this.B.b()).c(strD);
        if (crncVarC.b()) {
            return ecww.a;
        }
        ecwv ecwvVar = (ecwv) ecww.a.createBuilder();
        int i = crncVarC.a;
        ecwvVar.copyOnWrite();
        ((ecww) ecwvVar.instance).d = i;
        ecwvVar.copyOnWrite();
        ecww ecwwVar3 = (ecww) ecwvVar.instance;
        strD.getClass();
        ecwwVar3.c = strD;
        return (ecww) ecwvVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String g() {
        Editable text = c().getText();
        ecww ecwwVar = this.r;
        return (text == null || ecwwVar == null) ? "" : ((crmx) this.B.b()).v(text.toString(), ecwwVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String h() {
        cczv cczvVar = alvx.a;
        return ((Boolean) new alvk().get()).booleanValue() ? ejwk.b(d().p(true)) : g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i) {
        if (o()) {
            czsw czswVar = this.d;
            czswVar.fg().setResult(i);
            czswVar.fg().finish();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        ecww ecwwVar = this.r;
        if (ecwwVar == null || ecww.a.equals(ecwwVar)) {
            return;
        }
        b().setText(this.d.fg().getString(R.string.registration_country_code_format, new Object[]{ecwwVar.c, String.valueOf(ecwwVar.d)}));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(emfc emfcVar) {
        cjya cjyaVar = (cjya) this.I.b();
        emfe emfeVar = emfe.PROVISIONING_UI_TYPE_STREAMLINED_PHONE_NUMBER_INPUT;
        int iR = r();
        emet emetVar = (emet) emeu.a.createBuilder();
        boolean zQ = q();
        emetVar.copyOnWrite();
        emeu emeuVar = (emeu) emetVar.instance;
        emeuVar.b |= 1;
        emeuVar.c = zQ;
        boolean zP = p();
        emetVar.copyOnWrite();
        emeu emeuVar2 = (emeu) emetVar.instance;
        emeuVar2.b |= 4;
        emeuVar2.d = zP;
        cjyaVar.i(emfeVar, emfcVar, iR, (emeu) emetVar.build(), ((Integer) ((Optional) this.c.get()).orElse(-1)).intValue(), this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        czsw czswVar = this.d;
        if (!((AccessibilityManager) czswVar.fg().getSystemService("accessibility")).isTouchExplorationEnabled()) {
            Context contextZ = czswVar.z();
            if (dakm.a(contextZ) > contextZ.getResources().getDimensionPixelSize(R.dimen.extra_small_screen_width_dp)) {
                EditText editTextC = c();
                ((daoe) this.D.b()).f(editTextC.getContext(), editTextC);
                return;
            }
        }
        m(b());
        m(c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(EditText editText) {
        ((daoe) this.D.b()).e(editText.getContext(), editText);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.czts
    public final boolean n() {
        return this.d.aF();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        try {
            return this.d.fg() instanceof PhoneNumberInputV2Activity;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean p() {
        if (!o() && dfpi.w().equals("phone_number_ui_variant_promo_bottomsheet")) {
            return false;
        }
        fcsu fcsuVar = this.E;
        ((cpdm) fcsuVar.b()).f();
        Optional optionalB = ((cpdm) fcsuVar.b()).b();
        return ((cpdm) fcsuVar.b()).f() && optionalB.isPresent() && ((cogw) this.F.b()).f().toEpochMilli() - ((Date) optionalB.get()).getTime() > Duration.ofDays((long) ((Integer) dfpi.t().a.u.a()).intValue()).toMillis();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean q() {
        return ((Boolean) dfpi.t().a.O.a()).booleanValue() || ((crny) this.C.b()).a() >= 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int r() {
        return cjrz.b(Integer.parseInt(this.A));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void s(int i) {
        fcsu fcsuVar = this.G;
        cjrw cjrwVarB = ((cjsd) fcsuVar.b()).b(r(), i);
        cjsa cjsaVar = o() ? cjsa.INPUT_FULLSCREEN : cjsa.INPUT_BOTTOMSHEET;
        cjrwVarB.copyOnWrite();
        cjsb cjsbVar = (cjsb) cjrwVarB.instance;
        cjsb cjsbVar2 = cjsb.a;
        cjsbVar.h = cjsaVar.a();
        cjsbVar.b |= 64;
        boolean zQ = q();
        cjrwVarB.copyOnWrite();
        cjsb cjsbVar3 = (cjsb) cjrwVarB.instance;
        cjsbVar3.b |= 8;
        cjsbVar3.f = zQ;
        boolean zP = p();
        cjrwVarB.copyOnWrite();
        cjsb cjsbVar4 = (cjsb) cjrwVarB.instance;
        cjsbVar4.b |= 32;
        cjsbVar4.g = zP;
        cjsb cjsbVarBuild = cjrwVarB.build();
        ((egpr) this.k.b()).h(egpq.b(((cjsd) fcsuVar.b()).a(this.e, cjsbVarBuild)), egpo.a(cjsbVarBuild), this.v);
    }

    /* compiled from: PG */
    final class a implements egzv<Integer> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final void a(Throwable th) {
            czte.b.s("GetRepromptCountCallback exception", th);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.egzv
        public final /* bridge */ /* synthetic */ void b(Object obj) {
            Integer num = (Integer) obj;
            czte czteVar = czte.this;
            if (((Optional) czteVar.c.getAndSet(Optional.of(Integer.valueOf(czteVar.r() == 3 ? num.intValue() + 1 : num.intValue())))).isEmpty() && czteVar.d.aI()) {
                czteVar.k(emfc.RCS_PROVISIONING_MANUAL_MSISDN_ENTRY_SEEN);
            }
        }

        @Override // defpackage.egzv
        public final /* synthetic */ void hn() {
        }
    }
}
