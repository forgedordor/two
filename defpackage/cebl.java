package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.HashSet;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cebl implements cebq {
    private static final ekrg e = ekrg.c("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever");
    public final fcsu a;
    private final eosc f;
    private final ConcurrentHashMap g = new ConcurrentHashMap();
    private final HashSet h = new HashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cebl(fcsu fcsuVar, eosc eoscVar) {
        this.a = fcsuVar;
        this.f = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final synchronized boolean j(String str) {
        return this.h.add(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // defpackage.cebq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ekgp a(String str) {
        String str2;
        String str3;
        etsz etszVarC = c(str);
        int i = cebo.a;
        ekgi ekgiVar = new ekgi();
        int iA = etsv.a(etszVarC.g);
        String str4 = "UNRECOGNIZED";
        if (iA != 0) {
            str2 = iA != 2 ? iA != 3 ? iA != 4 ? "UNRECOGNIZED" : "RCS_ENABLED_STATE_DISABLED" : "RCS_ENABLED_STATE_ENABLED" : "RCS_ENABLED_STATE_UNSPECIFIED";
        }
        ekgiVar.i("rcs_enabled_state", str2);
        ekgiVar.i("acs_url", etszVarC.e == 2 ? (String) etszVarC.f : "");
        ekgiVar.i("mcc_acs_url_format", etszVarC.e == 3 ? (String) etszVarC.f : "");
        ekgiVar.i("otp_pattern", etszVarC.j);
        ekgiVar.i("sms_port", String.valueOf(etszVarC.k));
        evrj evrjVar = etszVarC.l;
        if (evrjVar == null) {
            evrjVar = evrj.a;
        }
        ekgiVar.i("otp_wait_timeout", String.valueOf(cebo.a(evrjVar)).concat(" ms"));
        ekgiVar.i("enable_sms_connectivity_check", String.valueOf(etszVarC.m));
        ekgiVar.i("show_google_tos", String.valueOf(etszVarC.n));
        ekgiVar.i("show_enabled_by_carrier_in_settings", String.valueOf(etszVarC.o));
        ekgiVar.i("allow_manual_phone_number_input", String.valueOf(etszVarC.w));
        ekgiVar.i("pev2_manual_msisdn_entry_state_timeout_enabled", String.valueOf(etszVarC.x));
        ekgiVar.i("enable_fallback_to_manual_msisdn_after_sim_number_attempt", String.valueOf(etszVarC.y));
        ekgiVar.i("enable_instance_id_in_provisioning", String.valueOf(etszVarC.A));
        ekgiVar.i("provisioning_rcs_profile", etszVarC.B);
        ekgiVar.i("provisioning_rcs_version", etszVarC.C);
        ekgiVar.i("allow_seamless_authorized_provisioning", String.valueOf(etszVarC.D));
        int iC = etsr.c(etszVarC.E);
        if (iC == 0) {
            iC = 1;
        }
        ekgiVar.i("provisioning_imei_format", etsr.a(iC));
        int iC2 = etsr.c(etszVarC.F);
        ekgiVar.i("provisioning_imsi_format", etsr.a(iC2 != 0 ? iC2 : 1));
        int iA2 = ettr.a(etszVarC.G);
        if (iA2 != 0) {
            str3 = iA2 != 2 ? iA2 != 3 ? iA2 != 4 ? iA2 != 5 ? iA2 != 6 ? "UNRECOGNIZED" : "UPI_ENABLED_STATE_ENABLED_SILOED_VERIFICATION_WITH_ACS_FALLBACK" : "UPI_ENABLED_STATE_ENABLED_WITHOUT_ACS_FALLBACK" : "UPI_ENABLED_STATE_ENABLED_WITH_ACS_FALLBACK" : "UPI_ENABLED_STATE_DISABLED" : "UPI_ENABLED_STATE_UNSPECIFIED";
        }
        ekgiVar.i("upi_enabled_state", str3);
        ekgiVar.i("suppress_welcome_message", String.valueOf(etszVarC.I));
        evrj evrjVar2 = etszVarC.J;
        if (evrjVar2 == null) {
            evrjVar2 = evrj.a;
        }
        ekgiVar.i("provisioning_retry_max_delay", String.valueOf(cebo.a(evrjVar2)).concat(" ms"));
        evrj evrjVar3 = etszVarC.K;
        if (evrjVar3 == null) {
            evrjVar3 = evrj.a;
        }
        ekgiVar.i("provisioning_retry_min_delay", String.valueOf(cebo.a(evrjVar3)).concat(" ms"));
        ekgiVar.i("notify_backend_rcs_is_unavailable", String.valueOf(etszVarC.L));
        ekgiVar.i("skip_header_enrichment", String.valueOf(etszVarC.M));
        int iA3 = etta.a(etszVarC.p);
        if (iA3 != 0) {
            if (iA3 == 2) {
                str4 = "RCS_TOS_TYPE_UNSPECIFIED";
            } else if (iA3 == 3) {
                str4 = "RCS_TOS_TYPE_CARRIER_TOS_WITH_LINK";
            }
        }
        ekgiVar.i("rcs_tos_type", str4);
        ekgiVar.i("tos_link_url", etszVarC.q);
        ekgiVar.i("tos_privacy_policy_url", etszVarC.r);
        ekgiVar.i("reprovision_campaign_id", etszVarC.Q);
        ekgiVar.i("notify_backend_in_reprovision_campaign", String.valueOf(etszVarC.R));
        ekgiVar.i("rcs_default_on_oob_flow_enabled", String.valueOf(etszVarC.s));
        ekgiVar.i("legal_fyi_flow_enabled", String.valueOf(etszVarC.t));
        ekgiVar.i("suppress_google_tos_popup", String.valueOf(etszVarC.u));
        ekgiVar.i("provision_on_app_open", String.valueOf(etszVarC.v));
        ekgiVar.i("allow_provisioning_on_wear", String.valueOf(etszVarC.P));
        ekgiVar.i("provisioning_rules", (String) Collection.EL.stream(new evsz(etszVarC.h, etsz.a)).map(new Function() { // from class: cebn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((etsu) obj).name();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.joining(", ")));
        ekgiVar.i("relaxed_provisioning_rules", (String) Collection.EL.stream(new evsz(etszVarC.i, etsz.b)).map(new Function() { // from class: cebn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((etsu) obj).name();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.joining(", ")));
        ekgiVar.i("phone_number_input_max_prompts", String.valueOf(etszVarC.z));
        ekgiVar.i("enable_droidguard_with_http_get", String.valueOf(etszVarC.N));
        ekgiVar.i("inhibit_reading_msisdn_from_sim", String.valueOf(etszVarC.O));
        ekgiVar.i("include_verification_status_for_upi_with_fallback", String.valueOf(etszVarC.H));
        return ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cebq
    public final ekgp b(String str) {
        ettc ettcVarD = d(str);
        int i = cebo.a;
        ekgi ekgiVar = new ekgi();
        ekgiVar.i("upi_policy_id", ettcVarD.b);
        return ekgiVar.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cebq
    public final etsz c(String str) {
        if (str.isEmpty()) {
            ekrw ekrwVarJ = e.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.Z(eksk.FULL);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getRcsOnboardingFlags", 88, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: simId is missing, return default rcs onboarding flags.");
            return b;
        }
        Optional map = f(cebg.c(str, etsf.CONFIGURATION_TYPE_RCS_ONBOARDING_FLAGS)).map(new Function() { // from class: cebi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                etsc etscVar = (etsc) obj;
                return etscVar.c == 3 ? (etsz) etscVar.d : etsz.c;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        etsz etszVar = b;
        etsz etszVar2 = (etsz) map.orElse(etszVar);
        if (etszVar2.equals(etszVar)) {
            ekrw ekrwVarH = e.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ekrd ekrdVar2 = (ekrd) ekrwVarH;
            ekrdVar2.Z(eksk.MEDIUM);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getRcsOnboardingFlags", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: Cannot retrieve rcs onboarding flags in configuration right now, return default flags instead.");
        }
        return etszVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cebq
    public final ettc d(String str) {
        return str.isEmpty() ? c : (ettc) f(cebg.c(str, etsf.CONFIGURATION_TYPE_RCS_UPI_POLICY_FLAGS)).map(new Function() { // from class: cebj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                etsc etscVar = (etsc) obj;
                return etscVar.c == 5 ? (ettc) etscVar.d : ettc.a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cebq
    public final ettk e() {
        etsf etsfVar = etsf.CONFIGURATION_TYPE_RENUMBERINGS_CONFIGURATION_WITH_VERSION;
        return (ettk) f(cebg.c(etsfVar.name(), etsfVar)).map(new Function() { // from class: cebk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                etsc etscVar = (etsc) obj;
                return etscVar.c == 6 ? (ettk) etscVar.d : ettk.a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cebq
    public final Optional f(cebg cebgVar) {
        final String strD = cebgVar.d();
        fcsu fcsuVar = this.a;
        if (((Optional) fcsuVar.b()).isEmpty()) {
            ekrw ekrwVarJ = e.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getConfiguration", 148, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: Could not access MobileConfigurationApi");
            return Optional.empty();
        }
        ConcurrentHashMap concurrentHashMap = this.g;
        if (!concurrentHashMap.containsKey(strD)) {
            if (ecem.g()) {
                if (j(strD)) {
                    eijx.f(new Runnable() { // from class: cebh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.lang.Runnable
                        public final void run() {
                            cebl ceblVar = this.a;
                            diff diffVar = (diff) ((Optional) ceblVar.a.b()).get();
                            String str = strD;
                            Optional optionalA = diffVar.a(str);
                            if (optionalA.isPresent()) {
                                ceblVar.i(str, (etsc) optionalA.get());
                            }
                            ceblVar.h(str);
                        }
                    }, this.f).k(auvh.b(), eoqg.a);
                }
            } else if (j(strD)) {
                Optional optionalA = ((diff) ((Optional) fcsuVar.b()).get()).a(strD);
                if (optionalA.isPresent()) {
                    i(strD, (etsc) optionalA.get());
                } else {
                    ekrw ekrwVarJ2 = e.j();
                    ekrwVarJ2.X(eksq.a, "Bugle");
                    ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getConfiguration", 187, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: Cannot find configuration from the current mobileConfigurationDataId");
                }
                h(strD);
            } else {
                ekrw ekrwVarJ3 = e.j();
                ekrwVarJ3.X(eksq.a, "Bugle");
                ekrd ekrdVar = (ekrd) ekrwVarJ3;
                ekrdVar.Z(eksk.FULL);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getConfiguration", 193, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: Cannot access SSOT for the same mobileConfigurationDataId that currrently being accessed by another thread");
            }
        }
        if (concurrentHashMap.containsKey(strD)) {
            return Optional.ofNullable((etsc) concurrentHashMap.get(strD));
        }
        if (ecem.g()) {
            ekrw ekrwVarJ4 = e.j();
            ekrwVarJ4.X(eksq.a, "Bugle");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ4;
            ekrdVar2.Z(eksk.FULL);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getConfiguration", 206, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: config is not cached when running on main thread.");
        } else {
            ekrw ekrwVarJ5 = e.j();
            ekrwVarJ5.X(eksq.a, "Bugle");
            ekrd ekrdVar3 = (ekrd) ekrwVarJ5;
            ekrdVar3.Z(eksk.FULL);
            ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "getConfiguration", 209, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: config is not cached when running on background thread.");
        }
        return Optional.empty();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cebq
    public final void g(ekgb ekgbVar) {
        int size = ekgbVar.size();
        for (int i = 0; i < size; i++) {
            String str = (String) ekgbVar.get(i);
            ConcurrentHashMap concurrentHashMap = this.g;
            if (concurrentHashMap.containsKey(str)) {
                concurrentHashMap.remove(str);
            } else {
                ekrw ekrwVarI = e.i();
                ekrwVarI.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "removeFromConfigurationCache", 69, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: The mobileConfigurationDataId cannot be removed as it is not present in the configurationCache");
            }
        }
        ekrw ekrwVarE = e.e();
        ekrwVarE.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "invalidateCache", 80, "MobileConfigurationRetriever.java")).t("MobileConfigurationRetriever: Invalidating the configurationCache for updated IDs : %s", ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void h(String str) {
        if (this.h.remove(str)) {
            return;
        }
        ekrw ekrwVarI = e.i();
        ekrwVarI.X(eksq.a, "Bugle");
        ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/mobileconfiguration/accessor/MobileConfigurationRetriever", "removeFromSynchronizationHashSet", 232, "MobileConfigurationRetriever.java")).q("MobileConfigurationRetriever: The mobileConfigurationDataId was not present in the object used for synchronization");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(String str, etsc etscVar) {
        this.g.put(str, etscVar);
    }
}
