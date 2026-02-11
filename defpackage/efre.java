package defpackage;

import android.app.IntentService;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.google.android.apps.messaging.R;
import com.google.android.search.verification.api.ISearchActionVerificationService;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class efre extends IntentService {
    public static final ekrg a = ekrg.c("com/google/android/search/verification/client/SearchActionVerificationClientService");
    public final boolean b;
    private final long c;
    private final Intent d;
    private final Intent e;
    private efrd f;
    private efrd g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efre() {
        super("SearchActionVerificationClientService");
        this.d = new Intent("com.google.android.googlequicksearchbox.SEARCH_ACTION_VERIFICATION_SERVICE").setPackage("com.google.android.googlequicksearchbox");
        this.e = new Intent("com.google.android.apps.assistant.go.verification.VERIFICATION_SERVICE").setPackage("com.google.android.apps.assistant");
        this.b = e();
        this.c = 1000L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean b(String str) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null && packageInfo.applicationInfo != null) {
                if (packageInfo.applicationInfo.enabled) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "SAVerificationClientS");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "isPackageInstalled", 197, "SearchActionVerificationClientService.java")).t("Couldn't find package name %s", str);
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean c(String str) {
        if (b(str)) {
            return e() || efrf.a(this, str);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean d(String str, Intent intent, efrd efrdVar) {
        String message;
        boolean z;
        if (!str.equals("com.google.android.googlequicksearchbox") && !str.equals("com.google.android.apps.assistant")) {
            if (this.b) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 209, "SearchActionVerificationClientService.java")).t("Unsupported package %s for verification.", str);
            }
            return false;
        }
        if (!e() && !efrf.a(this, str)) {
            if (this.b) {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 219, "SearchActionVerificationClientService.java")).t("Cannot verify the intent with package %s in unsafe mode.", str);
            }
            return false;
        }
        if (!intent.hasExtra("SearchActionVerificationClientExtraIntent")) {
            if (this.b) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 227, "SearchActionVerificationClientService.java")).t("No extra, nothing to check: %s", intent);
            }
            return false;
        }
        Intent intent2 = (Intent) intent.getParcelableExtra("SearchActionVerificationClientExtraIntent");
        if (this.b) {
            ekrg ekrgVar = efrf.a;
            ekrw ekrwVarE4 = ekrgVar.e();
            ekrz ekrzVar = eksq.a;
            ekrwVarE4.X(ekrzVar, "SAVerificationClientU");
            String str2 = "logIntentWithExtras";
            ((ekrd) ((ekrd) ekrwVarE4).h("com/google/android/search/verification/client/SearchActionVerificationClientUtil", "logIntentWithExtras", 143, "SearchActionVerificationClientUtil.java")).q("Intent:");
            ekrw ekrwVarE5 = ekrgVar.e();
            ekrwVarE5.X(ekrzVar, "SAVerificationClientU");
            ((ekrd) ((ekrd) ekrwVarE5).h("com/google/android/search/verification/client/SearchActionVerificationClientUtil", "logIntentWithExtras", 144, "SearchActionVerificationClientUtil.java")).t("\t%s", intent2);
            Bundle extras = intent2.getExtras();
            if (extras != null) {
                ekrw ekrwVarE6 = ekrgVar.e();
                ekrwVarE6.X(ekrzVar, "SAVerificationClientU");
                ((ekrd) ((ekrd) ekrwVarE6).h("com/google/android/search/verification/client/SearchActionVerificationClientUtil", "logIntentWithExtras", 147, "SearchActionVerificationClientUtil.java")).q("Extras:");
                Iterator<String> it = extras.keySet().iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    Iterator<String> it2 = it;
                    ekrw ekrwVarE7 = ekrgVar.e();
                    ekrwVarE7.X(ekrzVar, "SAVerificationClientU");
                    ((ekrd) ((ekrd) ekrwVarE7).h("com/google/android/search/verification/client/SearchActionVerificationClientUtil", str2, 150, "SearchActionVerificationClientUtil.java")).D("\t%s: %s", next, extras.get(next));
                    it = it2;
                    ekrzVar = ekrzVar;
                    str2 = str2;
                }
            }
        }
        if (efrdVar.a()) {
            try {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 241, "SearchActionVerificationClientService.java")).B("%s Service API version: %d", str, efrdVar.a.getVersion());
                Bundle bundle = new Bundle();
                ISearchActionVerificationService iSearchActionVerificationService = efrdVar.a;
                z = iSearchActionVerificationService != null && iSearchActionVerificationService.isSearchAction(intent2, bundle);
                a(intent2, z);
                message = "";
            } catch (RemoteException e) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 251, "SearchActionVerificationClientService.java")).t("Remote exception: %s", e.getMessage());
                message = e.getMessage();
            } catch (Exception e2) {
                ekrw ekrwVarI2 = a.i();
                ekrwVarI2.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarI2).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 254, "SearchActionVerificationClientService.java")).t("Exception: %s", e2.getMessage());
                message = e2.getMessage();
            }
            if (intent2.hasExtra("com.google.android.voicesearch.extra.SEND_MESSAGE_RESULT_RECEIVER")) {
                ResultReceiver resultReceiver = (ResultReceiver) intent2.getExtras().getParcelable("com.google.android.voicesearch.extra.SEND_MESSAGE_RESULT_RECEIVER");
                Bundle bundle2 = new Bundle();
                bundle2.putString("com.google.android.voicesearch.extra.ERROR_MESSAGE", message);
                resultReceiver.send(true != z ? -1 : 0, bundle2);
            }
            return z;
        }
        ekrw ekrwVarI3 = a.i();
        ekrwVarI3.X(eksq.a, "SAVerificationClientS");
        ((ekrd) ((ekrd) ekrwVarI3).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "maybePerformActionIfVerified", 258, "SearchActionVerificationClientService.java")).D("VerificationService is not connected to %s, unable to check intent: %s", str, intent);
        message = "VerificationService is not connected to %s, unable to check intent: %s";
        z = false;
        if (intent2.hasExtra("com.google.android.voicesearch.extra.SEND_MESSAGE_RESULT_RECEIVER")) {
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e() {
        return !"user".equals(Build.TYPE);
    }

    public abstract void a(Intent intent, boolean z);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        if (this.b) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "SAVerificationClientS");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onCreate", 323, "SearchActionVerificationClientService.java")).q("onCreate");
        }
        super.onCreate();
        this.f = new efrd(this);
        if (c("com.google.android.googlequicksearchbox")) {
            bindService(this.d, this.f, 1);
        }
        this.g = new efrd(this);
        if (c("com.google.android.apps.assistant")) {
            bindService(this.e, this.g, 1);
        }
        NotificationChannel notificationChannel = new NotificationChannel("Assistant_verifier", getApplicationContext().getResources().getString(R.string.google_assistant_verification_channel_name), 2);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        notificationChannel.setShowBadge(false);
        ((NotificationManager) getApplicationContext().getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        kvq kvqVar = new kvq(getApplicationContext(), "Assistant_verifier");
        kvqVar.u = "Assistant_verifier";
        kvqVar.i(getApplicationContext().getResources().getString(R.string.google_assistant_verification_notification_title));
        kvqVar.r(android.R.drawable.ic_dialog_email);
        kvqVar.l = -2;
        kvqVar.D = 1;
        startForeground(10000, kvqVar.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        if (this.b) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "SAVerificationClientS");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onDestroy", 350, "SearchActionVerificationClientService.java")).q("onDestroy");
        }
        super.onDestroy();
        if (this.f.a()) {
            unbindService(this.f);
        }
        if (this.g.a()) {
            unbindService(this.g);
        }
        stopForeground(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.IntentService
    protected final void onHandleIntent(Intent intent) throws InterruptedException, PackageManager.NameNotFoundException {
        boolean z;
        if (intent == null) {
            if (this.b) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onHandleIntent", 282, "SearchActionVerificationClientService.java")).q("Unable to verify null intent");
                return;
            }
            return;
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            boolean zB = b("com.google.android.googlequicksearchbox");
            boolean z2 = !zB || this.f.a();
            boolean z3 = this.b;
            if (z3) {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "SAVerificationClientS");
                z = z2;
                ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "installedServicesConnected", 171, "SearchActionVerificationClientService.java")).I("GSA app %s installed: %b connected %b", "com.google.android.googlequicksearchbox", Boolean.valueOf(zB), Boolean.valueOf(this.f.a()));
            } else {
                z = z2;
            }
            boolean zB2 = b("com.google.android.apps.assistant");
            boolean z4 = !zB2 || this.g.a();
            if (z3) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "SAVerificationClientS");
                ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "installedServicesConnected", 182, "SearchActionVerificationClientService.java")).I("AssistantGo app %s installed: %b connected %b", "com.google.android.apps.assistant", Boolean.valueOf(zB2), Boolean.valueOf(this.g.a()));
            }
            if ((z && z4) || System.nanoTime() - jNanoTime >= this.c * 1000000) {
                break;
            }
            try {
                Thread.sleep(50L);
            } catch (InterruptedException e) {
                if (this.b) {
                    ekrw ekrwVarE4 = a.e();
                    ekrwVarE4.X(eksq.a, "SAVerificationClientS");
                    ((ekrd) ((ekrd) ((ekrd) ekrwVarE4).g(e)).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onHandleIntent", (char) 294, "SearchActionVerificationClientService.java")).q("Unexpected InterruptedException");
                }
            }
        }
        if (d("com.google.android.googlequicksearchbox", intent, this.f)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "SAVerificationClientS");
            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onHandleIntent", 305, "SearchActionVerificationClientService.java")).q("Verified the intent with GSA.");
            return;
        }
        ekrg ekrgVar = a;
        ekrw ekrwVarH2 = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH2.X(ekrzVar, "SAVerificationClientS");
        ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onHandleIntent", 308, "SearchActionVerificationClientService.java")).q("Unable to verify the intent with GSA.");
        if (d("com.google.android.apps.assistant", intent, this.g)) {
            ekrw ekrwVarH3 = ekrgVar.h();
            ekrwVarH3.X(ekrzVar, "SAVerificationClientS");
            ((ekrd) ((ekrd) ekrwVarH3).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onHandleIntent", 313, "SearchActionVerificationClientService.java")).q("Verified the intent with Assistant Go.");
        } else {
            ekrw ekrwVarH4 = ekrgVar.h();
            ekrwVarH4.X(ekrzVar, "SAVerificationClientS");
            ((ekrd) ((ekrd) ekrwVarH4).h("com/google/android/search/verification/client/SearchActionVerificationClientService", "onHandleIntent", 315, "SearchActionVerificationClientService.java")).q("Unable to verify the intent with Assistant Go.");
        }
    }
}
