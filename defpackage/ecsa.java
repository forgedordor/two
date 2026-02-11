package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import j$.util.DesugarTimeZone;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecsa {
    private static ecsa b;
    public ecqn a;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ecsa() {
        long jNextLong = new SecureRandom().nextLong();
        this.c = System.currentTimeMillis() + "_" + (jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ecsa a() {
        if (b == null) {
            b = new ecsa();
        }
        return b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x028b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e(exhy exhyVar, evvp evvpVar, evrj evrjVar, Context context, String str) throws PackageManager.NameNotFoundException {
        PackageManager.NameNotFoundException e;
        String string;
        String string2;
        evsx evsxVar;
        ecqn ecqnVar;
        ecsj ecsjVar = ecrz.c;
        if (ecrz.c(fbka.a.get().b(ecrz.b))) {
            if (str != null) {
                return;
            } else {
                str = null;
            }
        }
        String str2 = this.c;
        exhyVar.copyOnWrite();
        exhz exhzVar = (exhz) exhyVar.instance;
        exhz exhzVar2 = exhz.a;
        exhzVar.c = str2;
        exed exedVar = (exed) exee.a.createBuilder();
        exedVar.copyOnWrite();
        exee exeeVar = (exee) exedVar.instance;
        evvpVar.getClass();
        exeeVar.c = evvpVar;
        exeeVar.b |= 1;
        exedVar.copyOnWrite();
        exee exeeVar2 = (exee) exedVar.instance;
        evrjVar.getClass();
        exeeVar2.d = evrjVar;
        exeeVar2.b |= 2;
        String language = Locale.getDefault().getLanguage();
        ecsj ecsjVar2 = ecrz.c;
        if (ecrz.b(fblh.b(ecrz.b))) {
            language = Locale.getDefault().toLanguageTag();
        }
        exht exhtVar = (exht) exhu.a.createBuilder();
        exhtVar.copyOnWrite();
        exhu exhuVar = (exhu) exhtVar.instance;
        language.getClass();
        exhuVar.b = language;
        exhu exhuVar2 = (exhu) exhtVar.build();
        exedVar.copyOnWrite();
        exee exeeVar3 = (exee) exedVar.instance;
        exhuVar2.getClass();
        exeeVar3.e = exhuVar2;
        exeeVar3.b |= 4;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        string2 = !TextUtils.isEmpty(packageInfo.versionName) ? packageInfo.versionName : Integer.toString(packageInfo.versionCode);
                    } catch (PackageManager.NameNotFoundException e2) {
                        e = e2;
                        Log.e("SurveyMetricsLogger", "Exception while retrieving application information.", e);
                        string2 = "Unknown";
                        if (TextUtils.isEmpty(context.getPackageName())) {
                        }
                        exdx exdxVar = (exdx) exdy.a.createBuilder();
                        String str3 = Build.MODEL;
                        exdxVar.copyOnWrite();
                        exdy exdyVar = (exdy) exdxVar.instance;
                        str3.getClass();
                        exdyVar.b = str3;
                        exdxVar.copyOnWrite();
                        ((exdy) exdxVar.instance).c = 1;
                        String str4 = Build.VERSION.RELEASE;
                        exdxVar.copyOnWrite();
                        exdy exdyVar2 = (exdy) exdxVar.instance;
                        str4.getClass();
                        exdyVar2.d = str4;
                        exdxVar.copyOnWrite();
                        exdy exdyVar3 = (exdy) exdxVar.instance;
                        string.getClass();
                        exdyVar3.e = string;
                        exdxVar.copyOnWrite();
                        exdy exdyVar4 = (exdy) exdxVar.instance;
                        packageName.getClass();
                        exdyVar4.f = packageName;
                        exdxVar.copyOnWrite();
                        exdy exdyVar5 = (exdy) exdxVar.instance;
                        string2.getClass();
                        exdyVar5.g = string2;
                        exdy exdyVar6 = (exdy) exdxVar.build();
                        long seconds = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
                        evri evriVar = (evri) evrj.a.createBuilder();
                        evriVar.copyOnWrite();
                        ((evrj) evriVar.instance).b = seconds;
                        evrj evrjVar2 = (evrj) evriVar.build();
                        exdw exdwVar = (exdw) exdz.a.createBuilder();
                        exdwVar.copyOnWrite();
                        exdz exdzVar = (exdz) exdwVar.instance;
                        exdyVar6.getClass();
                        exdzVar.c = exdyVar6;
                        exdzVar.b |= 1;
                        exdwVar.copyOnWrite();
                        exdz exdzVar2 = (exdz) exdwVar.instance;
                        evrjVar2.getClass();
                        exdzVar2.d = evrjVar2;
                        exdzVar2.b |= 2;
                        exdz exdzVar3 = (exdz) exdwVar.build();
                        exea exeaVar = (exea) exeb.a.createBuilder();
                        exeaVar.copyOnWrite();
                        ((exeb) exeaVar.instance).b = 2;
                        String strG = ecse.g();
                        exeaVar.copyOnWrite();
                        ((exeb) exeaVar.instance).c = strG.concat("");
                        exeaVar.copyOnWrite();
                        exeb exebVar = (exeb) exeaVar.instance;
                        evsxVar = exebVar.d;
                        if (!evsxVar.c()) {
                        }
                        exebVar.d.h(1);
                        int iA = ecse.a();
                        exeaVar.copyOnWrite();
                        ((exeb) exeaVar.instance).e = iA;
                        exeb exebVar2 = (exeb) exeaVar.build();
                        exdv exdvVar = (exdv) exec.a.createBuilder();
                        exdvVar.copyOnWrite();
                        exec execVar = (exec) exdvVar.instance;
                        exdzVar3.getClass();
                        execVar.c = exdzVar3;
                        execVar.b |= 1;
                        exdvVar.copyOnWrite();
                        exec execVar2 = (exec) exdvVar.instance;
                        exebVar2.getClass();
                        execVar2.d = exebVar2;
                        execVar2.b = 2 | execVar2.b;
                        exec execVar3 = (exec) exdvVar.build();
                        exedVar.copyOnWrite();
                        exee exeeVar4 = (exee) exedVar.instance;
                        execVar3.getClass();
                        exeeVar4.f = execVar3;
                        exeeVar4.b |= 32;
                        exee exeeVar5 = (exee) exedVar.build();
                        exhyVar.copyOnWrite();
                        exhz exhzVar3 = (exhz) exhyVar.instance;
                        exeeVar5.getClass();
                        exhzVar3.d = exeeVar5;
                        exhzVar3.b |= 1;
                        ecqnVar = this.a;
                        if (ecqnVar != null) {
                        }
                    }
                } else {
                    string = "Unknown";
                    string2 = string;
                }
            } catch (PackageManager.NameNotFoundException e3) {
                e = e3;
                string = "Unknown";
            }
        }
        String packageName = TextUtils.isEmpty(context.getPackageName()) ? "Unknown" : context.getPackageName();
        exdx exdxVar2 = (exdx) exdy.a.createBuilder();
        String str32 = Build.MODEL;
        exdxVar2.copyOnWrite();
        exdy exdyVar7 = (exdy) exdxVar2.instance;
        str32.getClass();
        exdyVar7.b = str32;
        exdxVar2.copyOnWrite();
        ((exdy) exdxVar2.instance).c = 1;
        String str42 = Build.VERSION.RELEASE;
        exdxVar2.copyOnWrite();
        exdy exdyVar22 = (exdy) exdxVar2.instance;
        str42.getClass();
        exdyVar22.d = str42;
        exdxVar2.copyOnWrite();
        exdy exdyVar32 = (exdy) exdxVar2.instance;
        string.getClass();
        exdyVar32.e = string;
        exdxVar2.copyOnWrite();
        exdy exdyVar42 = (exdy) exdxVar2.instance;
        packageName.getClass();
        exdyVar42.f = packageName;
        exdxVar2.copyOnWrite();
        exdy exdyVar52 = (exdy) exdxVar2.instance;
        string2.getClass();
        exdyVar52.g = string2;
        exdy exdyVar62 = (exdy) exdxVar2.build();
        long seconds2 = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
        evri evriVar2 = (evri) evrj.a.createBuilder();
        evriVar2.copyOnWrite();
        ((evrj) evriVar2.instance).b = seconds2;
        evrj evrjVar22 = (evrj) evriVar2.build();
        exdw exdwVar2 = (exdw) exdz.a.createBuilder();
        exdwVar2.copyOnWrite();
        exdz exdzVar4 = (exdz) exdwVar2.instance;
        exdyVar62.getClass();
        exdzVar4.c = exdyVar62;
        exdzVar4.b |= 1;
        exdwVar2.copyOnWrite();
        exdz exdzVar22 = (exdz) exdwVar2.instance;
        evrjVar22.getClass();
        exdzVar22.d = evrjVar22;
        exdzVar22.b |= 2;
        exdz exdzVar32 = (exdz) exdwVar2.build();
        exea exeaVar2 = (exea) exeb.a.createBuilder();
        exeaVar2.copyOnWrite();
        ((exeb) exeaVar2.instance).b = 2;
        String strG2 = ecse.g();
        exeaVar2.copyOnWrite();
        ((exeb) exeaVar2.instance).c = strG2.concat("");
        exeaVar2.copyOnWrite();
        exeb exebVar3 = (exeb) exeaVar2.instance;
        evsxVar = exebVar3.d;
        if (!evsxVar.c()) {
            exebVar3.d = evsn.mutableCopy(evsxVar);
        }
        exebVar3.d.h(1);
        int iA2 = ecse.a();
        exeaVar2.copyOnWrite();
        ((exeb) exeaVar2.instance).e = iA2;
        exeb exebVar22 = (exeb) exeaVar2.build();
        exdv exdvVar2 = (exdv) exec.a.createBuilder();
        exdvVar2.copyOnWrite();
        exec execVar4 = (exec) exdvVar2.instance;
        exdzVar32.getClass();
        execVar4.c = exdzVar32;
        execVar4.b |= 1;
        exdvVar2.copyOnWrite();
        exec execVar22 = (exec) exdvVar2.instance;
        exebVar22.getClass();
        execVar22.d = exebVar22;
        execVar22.b = 2 | execVar22.b;
        exec execVar32 = (exec) exdvVar2.build();
        exedVar.copyOnWrite();
        exee exeeVar42 = (exee) exedVar.instance;
        execVar32.getClass();
        exeeVar42.f = execVar32;
        exeeVar42.b |= 32;
        exee exeeVar52 = (exee) exedVar.build();
        exhyVar.copyOnWrite();
        exhz exhzVar32 = (exhz) exhyVar.instance;
        exeeVar52.getClass();
        exhzVar32.d = exeeVar52;
        exhzVar32.b |= 1;
        ecqnVar = this.a;
        if (ecqnVar != null) {
            Log.w("SurveyMetricsLogger", "No logger provider exists, skipped");
            return;
        }
        if (ecqnVar.a == null) {
            Context applicationContext = context.getApplicationContext();
            ecsj ecsjVar3 = ecrz.c;
            String strA = fbka.a.get().a(ecrz.b);
            if (ecqnVar.a == null) {
                ecqnVar.a = new dbyl(applicationContext, strA, str);
            }
        }
        ecqn ecqnVar2 = this.a;
        evsn evsnVarBuild = exhyVar.build();
        dbyl dbylVar = ecqnVar2.a;
        if (dbylVar != null) {
            dbyk dbykVarJ = dbylVar.j(evsnVarBuild);
            dbykVarJ.l = eyek.DEFAULT;
            dbykVarJ.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(exfi exfiVar, evvp evvpVar, evrj evrjVar, Context context, String str) {
        exhy exhyVar = (exhy) exhz.a.createBuilder();
        exhyVar.copyOnWrite();
        exhz exhzVar = (exhz) exhyVar.instance;
        exfiVar.getClass();
        exhzVar.e = exfiVar;
        exhzVar.b |= 2;
        e(exhyVar, evvpVar, evrjVar, context, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(exfy exfyVar, evvp evvpVar, evrj evrjVar, Context context, String str) {
        exhy exhyVar = (exhy) exhz.a.createBuilder();
        exhyVar.copyOnWrite();
        exhz exhzVar = (exhz) exhyVar.instance;
        exfyVar.getClass();
        exhzVar.g = exfyVar;
        exhzVar.b |= 8;
        e(exhyVar, evvpVar, evrjVar, context, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(exhx exhxVar, evvp evvpVar, evrj evrjVar, Context context, String str) {
        exhy exhyVar = (exhy) exhz.a.createBuilder();
        exhyVar.copyOnWrite();
        exhz exhzVar = (exhz) exhyVar.instance;
        exhxVar.getClass();
        exhzVar.f = exhxVar;
        exhzVar.b |= 4;
        e(exhyVar, evvpVar, evrjVar, context, str);
    }
}
