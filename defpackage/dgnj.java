package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import j$.util.Objects;
import j$.util.Optional;
import java.io.IOException;
import java.security.KeyPair;
import java.util.Locale;
import java.util.concurrent.ExecutionException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgnj {
    public final dgtk a;
    public final dgrs b;
    private final dheq c;
    private final cebq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgnj(dgtk dgtkVar, dheq dheqVar, dgrs dgrsVar, cebq cebqVar) {
        this.a = dgtkVar;
        this.b = dgrsVar;
        this.c = dheqVar;
        this.d = cebqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static final int f(int i) {
        int iB = etsr.b(i);
        if (iB == 2) {
            return 1;
        }
        if (iB != 3) {
            return iB != 4 ? 0 : 3;
        }
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dgti a(Context context, String str, String str2) {
        String strC = c(str, str2);
        String str3 = dfpi.z() ? this.d.c(str2).B : (String) dfaq.E().u().a();
        String str4 = dfpi.z() ? this.d.c(str2).C : (String) dfaq.E().w().a();
        String strE = dhla.e(context, dhla.a(context), 1);
        String strB = b(context, str2);
        dgti dgtiVar = new dgti(str3, str4, strE);
        dgtiVar.f = strC;
        dgtiVar.g = strB;
        dgtiVar.h = dhla.b(context);
        return dgtiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String b(Context context, String str) throws dhkf {
        String strB;
        int iIntValue;
        dheq dheqVar;
        dhkv dhkvVarF;
        try {
            dhkv dhkvVarG = dhkv.g(context);
            dheqVar = this.c;
            dhkvVarF = dhkvVarG.f(dheqVar.b());
        } catch (dhkf unused) {
            dhja.g("No permissions to get device id", new Object[0]);
        }
        if (dhkvVarF != null) {
            try {
                strB = ejwk.b(dhkvVarF.a.getImei(dheqVar.a.f()));
            } catch (SecurityException e) {
                throw new dhkf("READ_PRIVILEGED_PHONE_STATE permission is missing.", e);
            }
        } else {
            strB = "";
        }
        if (dfpi.z()) {
            int iC = etsr.c(this.d.c(str).E);
            if (iC == 0) {
                iC = 1;
            }
            iIntValue = f(iC);
        } else {
            iIntValue = ((Integer) dfaq.E().r().a()).intValue();
        }
        return (iIntValue == 2 || iIntValue == 3) ? strB : "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final String c(String str, String str2) {
        int iIntValue;
        if (dfpi.z()) {
            int iC = etsr.c(this.d.c(str2).F);
            if (iC == 0) {
                iC = 1;
            }
            iIntValue = f(iC);
        } else {
            iIntValue = ((Integer) dfaq.E().s().a()).intValue();
        }
        if (iIntValue != 1) {
            if (iIntValue != 2 && iIntValue != 3) {
                return "";
            }
        } else if (!TextUtils.isEmpty(str)) {
            return String.format(Locale.US, "%-15s", str.substring(0, Math.min(str.length(), 6))).replace(' ', '0');
        }
        return str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[Catch: IOException -> 0x025f, TryCatch #2 {IOException -> 0x025f, blocks: (B:13:0x005b, B:15:0x0069, B:17:0x0074, B:20:0x007d, B:23:0x008a, B:26:0x0096, B:29:0x00a5, B:33:0x00c4, B:35:0x00cc, B:36:0x00e0, B:38:0x00f3, B:40:0x00f9, B:41:0x00ff, B:42:0x0125, B:46:0x0144, B:48:0x015e, B:49:0x0170, B:67:0x01b1, B:69:0x01b9, B:71:0x01c1, B:73:0x01c9, B:74:0x01ce, B:75:0x01cf, B:76:0x01e6, B:77:0x01e7, B:79:0x01ef, B:81:0x01f7, B:86:0x0214, B:84:0x01fe, B:87:0x0222, B:88:0x0234, B:89:0x0235, B:90:0x0247, B:91:0x0248, B:92:0x024d, B:55:0x017c, B:57:0x0182, B:58:0x018f, B:60:0x0197, B:62:0x01a2, B:64:0x01a9, B:45:0x0136, B:32:0x00c2, B:93:0x024e, B:97:0x0257, B:98:0x025e), top: B:109:0x005b, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void d(Context context, String str, String str2, String str3, ckiz ckizVar) {
        String strF;
        String str4;
        Bundle bundleA;
        dgiq dgiqVarF = this.b.f(str);
        cebq cebqVar = this.d;
        int i = cebqVar.c(str).k;
        dgti dgtiVarA = a(context, str3, str);
        String str5 = "";
        if (!dfpi.z() ? ((Boolean) dfom.a().a.a.a()).booleanValue() || ((Boolean) dfaq.E().g().a()).booleanValue() : cebqVar.c(str).A) {
            try {
                ddea ddeaVarD = ddea.d(context);
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    throw new IOException("MAIN_THREAD");
                }
                ddet ddetVar = ddea.b;
                dclh.m(ddetVar);
                String strE = ddetVar.e();
                if (strE == null || !strE.equals(ddea.d)) {
                    strF = null;
                    if (strF == null) {
                        Bundle bundle = new Bundle();
                        bundle.putString("scope", "GCM");
                        bundle.putString("sender", "496232013492");
                        String str6 = Objects.equals(ddeaVarD.f, "") ? "496232013492" : ddeaVarD.f;
                        if (!bundle.containsKey("legacy.register")) {
                            bundle.putString("subscription", "496232013492");
                            bundle.putString("subtype", str6);
                            bundle.putString("X-subscription", "496232013492");
                            bundle.putString("X-subtype", str6);
                        }
                        ddes ddesVar = ddea.c;
                        dclh.m(ddesVar);
                        KeyPair keyPairC = ddeaVarD.c();
                        Context context2 = ddesVar.e;
                        dclh.m(context2);
                        PackageManager packageManager = context2.getPackageManager();
                        int i2 = -1;
                        try {
                            String strB = ddes.b(context2);
                            if (strB != null) {
                                i2 = packageManager.getPackageInfo(strB, 0).versionCode;
                            }
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        Context context3 = ddesVar.e;
                        dclh.m(context3);
                        bundle.putString("gmsv", Integer.toString(i2));
                        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
                        bundle.putString("app_ver", Integer.toString(ddea.a(context3)));
                        try {
                            str4 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.w("InstanceID", "Never happens: can't find own package ".concat(e.toString()));
                            str4 = null;
                        }
                        bundle.putString("app_ver_name", str4);
                        bundle.putString("cliv", "iid-252020000");
                        bundle.putString("appid", ddea.b(keyPairC));
                        if (i2 >= 12000000) {
                            ddep ddepVar = new ddep(context2);
                            try {
                                bundleA = (Bundle) degc.f(ddepVar.b(new ddeo(ddepVar.a(), bundle)));
                            } catch (InterruptedException | ExecutionException e2) {
                                if (Log.isLoggable("InstanceID", 3)) {
                                    Log.d("InstanceID", "Error making request: ".concat(e2.toString()));
                                }
                                bundleA = ((e2.getCause() instanceof dden) && ((dden) e2.getCause()).a == 4) ? ddesVar.a(bundle) : null;
                            }
                        } else {
                            bundleA = ddesVar.a(bundle);
                        }
                        if (bundleA == null) {
                            throw new IOException("SERVICE_NOT_AVAILABLE");
                        }
                        String string = bundleA.getString("registration_id");
                        if (string == null) {
                            string = bundleA.getString("unregistered");
                        }
                        if (string == null) {
                            String string2 = bundleA.getString("error");
                            if (string2 != null) {
                                throw new IOException(string2);
                            }
                            Log.w("InstanceID", "Unexpected response from GCM ".concat(bundleA.toString()), new Throwable());
                            throw new IOException("SERVICE_NOT_AVAILABLE");
                        }
                        if (Objects.equals(string, "RST") || string.startsWith("RST|")) {
                            Context context4 = ddeaVarD.e;
                            dclh.m(context4);
                            ddet ddetVar2 = ddea.b;
                            dclh.m(ddetVar2);
                            ddeb.a(context4, ddetVar2);
                            throw new IOException("SERVICE_NOT_AVAILABLE");
                        }
                        if (string.contains(":") && !string.startsWith(String.valueOf(ddea.b(ddeaVarD.c())).concat(":"))) {
                            Context context5 = ddeaVarD.e;
                            dclh.m(context5);
                            ddet ddetVar3 = ddea.b;
                            dclh.m(ddetVar3);
                            ddeb.a(context5, ddetVar3);
                            throw new IOException("SERVICE_NOT_AVAILABLE");
                        }
                        ddet ddetVar4 = ddea.b;
                        dclh.m(ddetVar4);
                        ddetVar4.h(ddeaVarD.f, string, ddea.d);
                        strF = string;
                    }
                    if (!TextUtils.isEmpty(strF)) {
                        str5 = strF;
                    }
                } else {
                    long jG = ddetVar.g(ddeaVarD.f);
                    if (jG >= 0 && System.currentTimeMillis() - jG < ddea.a) {
                        ddet ddetVar5 = ddea.b;
                        dclh.m(ddetVar5);
                        strF = ddetVar5.f(ddeaVarD.f);
                        if (strF == null) {
                        }
                        if (!TextUtils.isEmpty(strF)) {
                        }
                    } else {
                        strF = null;
                        if (strF == null) {
                        }
                        if (!TextUtils.isEmpty(strF)) {
                        }
                    }
                }
            } catch (IOException e3) {
                dhja.q("Unable to get instanceId Token: %s", e3.getMessage());
            }
        }
        if (!TextUtils.isEmpty(str5)) {
            dgtiVarA.e = str5;
        }
        this.a.e(str2, dgiqVarF, null, "", i, dgtiVarA, Optional.of(ckizVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Context context, String str, dgiq dgiqVar, String str2, String str3, int i, String str4, String str5, ckiz ckizVar) {
        this.a.e(str, dgiqVar, str2, str3, i, str4 == null ? a(context, c(this.c.e(), str5), str5) : a(context, str4, str5), Optional.of(ckizVar));
    }
}
