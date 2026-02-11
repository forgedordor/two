package com.google.android.ims.metrics;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import com.google.android.ims.metrics.PeriodicMetricsJobService;
import defpackage.dfdr;
import defpackage.dfxt;
import defpackage.dhja;
import defpackage.eosc;
import defpackage.fcsu;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class PeriodicMetricsJobService extends JobService {
    public static final /* synthetic */ int d = 0;
    public fcsu a;
    public fcsu b;
    fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.Service
    public final void onCreate() {
        dfxt dfxtVar = new dfxt(dfdr.a(this));
        this.a = dfxtVar.b;
        this.b = dfxtVar.c;
        this.c = dfxtVar.d;
        super.onCreate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        dhja.o("Reporting periodic metrics.", new Object[0]);
        if (jobParameters.getJobId() != 30000) {
            dhja.q("Periodic metrics service started with unexpected job ID! Ignoring!", new Object[0]);
            jobFinished(jobParameters, false);
            return false;
        }
        ((eosc) this.c.b()).submit(new Runnable() { // from class: dfxu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:109:0x020a  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                ewrp ewrpVar;
                dgsy dgsyVar;
                PeriodicMetricsJobService periodicMetricsJobService = this.a;
                dfyd dfydVar = (dfyd) periodicMetricsJobService.a.b();
                if (dfydVar.n()) {
                    dhja.o("Reporting uptime", new Object[0]);
                    dfydVar.j(dfydVar.a());
                }
                dgto dgtoVar = (dgto) periodicMetricsJobService.b.b();
                if (dfpi.H() && dfpi.D() && (dgsyVar = dgtoVar.c) != null) {
                    eork.r(dgsyVar.a(), new dgtn(dgtoVar), eoqg.a);
                } else {
                    dhja.q("ProvisioningEngineMetricsStorage, the wrapper class for proto data store, is null", new Object[0]);
                }
                dgto dgtoVar2 = (dgto) periodicMetricsJobService.b.b();
                final ewfl ewflVar = (ewfl) ewfm.a.createBuilder();
                ewflVar.copyOnWrite();
                ewfm ewfmVar = (ewfm) ewflVar.instance;
                char c = 1;
                ewfmVar.f = 1;
                ewfmVar.b |= 128;
                dgrt dgrtVar = (dgrt) dgtoVar2.e.b();
                dhes dhesVar = dgtoVar2.b;
                String strL = dhesVar.l();
                strL.getClass();
                Optional.ofNullable((dgid) dgrtVar.a.get(strL)).ifPresent(new Consumer() { // from class: dgtl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj) {
                        enwr enwrVar = ((dgid) obj).a;
                        ewfl ewflVar2 = ewflVar;
                        ewflVar2.copyOnWrite();
                        ewfm ewfmVar2 = (ewfm) ewflVar2.instance;
                        ewfm ewfmVar3 = ewfm.a;
                        ewfmVar2.g = enwrVar.N;
                        ewfmVar2.b |= 256;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                String strL2 = ((dgsz) dgtoVar2.d.b()).l(dhesVar.l());
                if (strL2 != null) {
                    switch (strL2.hashCode()) {
                        case -1943879852:
                            if (!strL2.equals("SetGoogleToSConsentState")) {
                                c = 65535;
                                break;
                            } else {
                                c = 25;
                                break;
                            }
                        case -1825370931:
                            if (strL2.equals("WaitingForTermsAndConditionsState")) {
                                c = 20;
                                break;
                            }
                            break;
                        case -1797108561:
                            if (strL2.equals("RetryDisableRcsState")) {
                                c = 23;
                                break;
                            }
                            break;
                        case -1772933662:
                            if (strL2.equals("RequestWithImsiState")) {
                                c = '\b';
                                break;
                            }
                            break;
                        case -1744214834:
                            if (strL2.equals("ReadyState")) {
                                c = 4;
                                break;
                            }
                            break;
                        case -1528440945:
                            if (strL2.equals("SendDisableRcsState")) {
                                c = 22;
                                break;
                            }
                            break;
                        case -1522533906:
                            if (strL2.equals("WaitingForGoogleTosState")) {
                                c = 3;
                                break;
                            }
                            break;
                        case -1514527325:
                            if (strL2.equals("ReplayDisableRcsRequestState")) {
                                c = 24;
                                break;
                            }
                            break;
                        case -1468946384:
                            if (strL2.equals("RequestAttestationState")) {
                                c = 29;
                                break;
                            }
                            break;
                        case -1385293857:
                            if (strL2.equals("VerifyOtpState")) {
                                c = 18;
                                break;
                            }
                            break;
                        case -1139798816:
                            if (strL2.equals("GetGoogleToSConsentState")) {
                                c = 26;
                                break;
                            }
                            break;
                        case -1077860886:
                            if (strL2.equals("ProcessConfigurationState")) {
                                c = 19;
                                break;
                            }
                            break;
                        case -1066566160:
                            if (strL2.equals("EnabledState")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -723372930:
                            if (strL2.equals("VerifyMsisdnState")) {
                                c = 6;
                                break;
                            }
                            break;
                        case -455749520:
                            if (strL2.equals("RequestWithoutAuthState")) {
                                c = 15;
                                break;
                            }
                            break;
                        case -361001985:
                            if (strL2.equals("RequestWithHeState")) {
                                c = '\n';
                                break;
                            }
                            break;
                        case -271300397:
                            if (strL2.equals("ConfiguredState")) {
                                c = 21;
                                break;
                            }
                            break;
                        case -177527859:
                            if (strL2.equals("RequestWithTokenState")) {
                                c = 14;
                                break;
                            }
                            break;
                        case 166254825:
                            if (strL2.equals("ReplayRequestState")) {
                                c = '\r';
                                break;
                            }
                            break;
                        case 174294303:
                            if (strL2.equals("InProgressState")) {
                                c = 5;
                                break;
                            }
                            break;
                        case 236081947:
                            if (strL2.equals("WaitingForManualMsisdnEntryState")) {
                                c = 17;
                                break;
                            }
                            break;
                        case 401714114:
                            if (strL2.equals("RequestWithMsisdnState")) {
                                c = 16;
                                break;
                            }
                            break;
                        case 414054229:
                            if (!strL2.equals("DisabledState")) {
                            }
                            break;
                        case 844560105:
                            if (strL2.equals("RetryState")) {
                                c = '\f';
                                break;
                            }
                            break;
                        case 967682750:
                            if (strL2.equals("CheckPreconditionsState")) {
                                c = 2;
                                break;
                            }
                            break;
                        case 1027689666:
                            if (strL2.equals("WaitingForAppOpenState")) {
                                c = 28;
                                break;
                            }
                            break;
                        case 1182780322:
                            if (strL2.equals("WaitingForOtpState")) {
                                c = 11;
                                break;
                            }
                            break;
                        case 1263040887:
                            if (strL2.equals("WaitingForRcsDefaultOnState")) {
                                c = 27;
                                break;
                            }
                            break;
                        case 1619680199:
                            if (strL2.equals("WaitingForConsentForImsiRequestState")) {
                                c = '\t';
                                break;
                            }
                            break;
                        case 1725062535:
                            if (strL2.equals("RequestWithMsisdnTokenState")) {
                                c = 7;
                                break;
                            }
                            break;
                    }
                    switch (c) {
                        case 0:
                            ewrpVar = ewrp.RCS_PROVISIONING_ENABLED_STATE;
                            break;
                        case 1:
                            ewrpVar = ewrp.RCS_PROVISIONING_DISABLED_STATE;
                            break;
                        case 2:
                            ewrpVar = ewrp.RCS_PROVISIONING_CHECK_PRECONDITIONS_STATE;
                            break;
                        case 3:
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_GOOGLE_TOS_STATE;
                            break;
                        case 4:
                            ewrpVar = ewrp.RCS_PROVISIONING_READY_STATE;
                            break;
                        case 5:
                            ewrpVar = ewrp.RCS_PROVISIONING_IN_PROGRESS_STATE;
                            break;
                        case 6:
                            ewrpVar = ewrp.RCS_PROVISIONING_VERIFY_MSISDN_STATE;
                            break;
                        case 7:
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_TOKEN_STATE;
                            break;
                        case '\b':
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_IMSI_STATE;
                            break;
                        case '\t':
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_CONSENT_STATE;
                            break;
                        case '\n':
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_HE_STATE;
                            break;
                        case 11:
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_OTP_STATE;
                            break;
                        case '\f':
                            ewrpVar = ewrp.RCS_PROVISIONING_RETRY_STATE;
                            break;
                        case '\r':
                            ewrpVar = ewrp.RCS_PROVISIONING_REPLAY_REQUEST_STATE;
                            break;
                        case 14:
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_TOKEN_STATE;
                            break;
                        case 15:
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITHOUT_AUTH_STATE;
                            break;
                        case 16:
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE;
                            break;
                        case 17:
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_MANUAL_MSISDN_ENTRY_STATE;
                            break;
                        case 18:
                            ewrpVar = ewrp.RCS_PROVISIONING_VERIFY_OTP_STATE;
                            break;
                        case 19:
                            ewrpVar = ewrp.RCS_PROVISIONING_PROCESS_CONFIGURATION_STATE;
                            break;
                        case 20:
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_TERMS_AND_CONDITIONS_STATE;
                            break;
                        case 21:
                            ewrpVar = ewrp.RCS_PROVISIONING_CONFIGURED_STATE;
                            break;
                        case 22:
                            ewrpVar = ewrp.RCS_PROVISIONING_SEND_DISABLE_RCS_STATE;
                            break;
                        case 23:
                            ewrpVar = ewrp.RCS_PROVISIONING_DISABLE_RCS_RETRY_STATE;
                            break;
                        case 24:
                            ewrpVar = ewrp.RCS_PROVISIONING_REPLAY_DISABLE_RCS_REQUEST_STATE;
                            break;
                        case 25:
                            ewrpVar = ewrp.RCS_PROVISIONING_SET_GOOGLE_TOS_CONSENT_STATE;
                            break;
                        case 26:
                            ewrpVar = ewrp.RCS_PROVISIONING_GET_GOOGLE_TOS_CONSENT_STATE;
                            break;
                        case 27:
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_RCS_DEFAULT_ON_STATE;
                            break;
                        case 28:
                            ewrpVar = ewrp.RCS_PROVISIONING_WAITING_FOR_APP_OPEN_STATE;
                            break;
                        case 29:
                            ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_ATTESTATION_STATE;
                            break;
                        default:
                            ewrpVar = ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                            break;
                    }
                } else {
                    ewrpVar = ewrp.RCS_PROVISIONING_UNKNOWN_STATE;
                }
                ewflVar.copyOnWrite();
                ewfm ewfmVar2 = (ewfm) ewflVar.instance;
                ewfmVar2.d = ewrpVar.J;
                ewfmVar2.b |= 16;
                ewflVar.copyOnWrite();
                ewfm ewfmVar3 = (ewfm) ewflVar.instance;
                ewfmVar3.e = 3;
                ewfmVar3.b |= 32;
                deyv deyvVar = dgtoVar2.a;
                ewfm ewfmVar4 = (ewfm) ewflVar.build();
                Context context = deyvVar.b;
                emkm emkmVarK = deyvVar.K(context);
                if (emkmVarK == null) {
                    dhja.q("Unable to send provisioning event log", new Object[0]);
                    return;
                }
                emkmVarK.copyOnWrite();
                emkr emkrVar = (emkr) emkmVarK.instance;
                emkr emkrVar2 = emkr.a;
                ewfmVar4.getClass();
                emkrVar.f = ewfmVar4;
                emkrVar.e = 13;
                deyvVar.M(context, (emkr) emkmVarK.build(), ewqu.PROVISIONING_EVENT);
            }
        });
        jobFinished(jobParameters, false);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
