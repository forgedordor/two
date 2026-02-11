package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dhhe {
    protected final Context a;
    private final ContentResolver b;
    private final Uri c;
    private final dexy d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhhe(Context context, ContentResolver contentResolver, Uri uri, dexy dexyVar) {
        this.a = context;
        this.b = contentResolver;
        this.c = uri;
        this.d = dexyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a(int i, Bundle bundle, String str, Throwable th) {
        String strB = ejwk.b(bundle.getString("storage_file_name"));
        String strB2 = ejwk.b(bundle.getString("preference_key"));
        if (i == 0) {
            return;
        }
        ewcp ewcpVar = (ewcp) ewct.a.createBuilder();
        ewcpVar.copyOnWrite();
        ewct ewctVar = (ewct) ewcpVar.instance;
        ewctVar.b |= 16;
        ewctVar.g = strB;
        ewcpVar.copyOnWrite();
        ewct ewctVar2 = (ewct) ewcpVar.instance;
        ewctVar2.b |= 32;
        ewctVar2.h = strB2;
        ewcpVar.copyOnWrite();
        ewct ewctVar3 = (ewct) ewcpVar.instance;
        ewctVar3.b |= 64;
        ewctVar3.i = str;
        String packageName = this.a.getPackageName();
        ewcpVar.copyOnWrite();
        ewct ewctVar4 = (ewct) ewcpVar.instance;
        packageName.getClass();
        ewctVar4.b |= 8;
        ewctVar4.f = packageName;
        ewcpVar.copyOnWrite();
        ewct ewctVar5 = (ewct) ewcpVar.instance;
        ewctVar5.b |= 4;
        ewctVar5.e = "com.google.android.apps.messaging";
        ewcpVar.copyOnWrite();
        ewct ewctVar6 = (ewct) ewcpVar.instance;
        ewctVar6.c = 2;
        ewctVar6.b |= 1;
        ewcpVar.copyOnWrite();
        ewct ewctVar7 = (ewct) ewcpVar.instance;
        ewctVar7.d = i - 1;
        ewctVar7.b |= 2;
        if (dext.a() == 2) {
            String strC = dhiz.GENERIC.c(th);
            ewcpVar.copyOnWrite();
            ewct ewctVar8 = (ewct) ewcpVar.instance;
            strC.getClass();
            ewctVar8.b |= 128;
            ewctVar8.j = strC;
        }
        dexy dexyVar = this.d;
        ewct ewctVar9 = (ewct) ewcpVar.build();
        Context context = dexyVar.b;
        emkm emkmVarK = dexyVar.K(context);
        if (emkmVarK == null) {
            dhja.q("Unable to send ContentProvider request event log", new Object[0]);
            return;
        }
        emkmVarK.copyOnWrite();
        emkr emkrVar = (emkr) emkmVarK.instance;
        emkr emkrVar2 = emkr.a;
        ewctVar9.getClass();
        emkrVar.f = ewctVar9;
        emkrVar.e = 32;
        dexyVar.M(context, (emkr) emkmVarK.build(), ewqu.DIAGNOSTIC_EVENT);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String g(String str, String str2) {
        return str.concat(String.valueOf(str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Bundle l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("preference_key", str);
        bundle.putString("storage_file_name", str2);
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bundle f(String str, String str2, Bundle bundle) throws dhhd {
        boolean z;
        String str3;
        if (!dhka.f(this.a) && ecem.g()) {
            String name = Thread.currentThread().getName();
            z = name.contains("com.google.android.mobly.snippet.SnippetRunner") || name.contains("com.google.android.apps.common.testing.testrunner.Google3InstrumentationTestRunner");
        }
        ejwl.s(z, "Incompatible thread for calling ContentResolver; method: %s, key: %s, fileName: %s", str, bundle.getString("preference_key"), bundle.getString("storage_file_name"));
        try {
            Bundle bundleCall = this.b.call(this.c, str, str2, bundle);
            if (bundleCall == null) {
                a(1, bundle, str, null);
                throw new dhhd("ContentResolver::call returned empty Bundle.");
            }
            if (!bundleCall.containsKey("result_error_key")) {
                a(0, bundle, str, null);
                return bundleCall;
            }
            int iA = ewcr.a(bundleCall.getInt("result_error_key", 0));
            a(iA, bundle, str, null);
            switch (iA) {
                case 1:
                    str3 = "FAILURE_REASON_UNKNOWN";
                    break;
                case 2:
                    str3 = "UID_NOT_VERIFIED_ERROR";
                    break;
                case 3:
                    str3 = "PREFERENCE_KEY_MISSING_ERROR";
                    break;
                case 4:
                    str3 = "PREFERENCE_METHOD_NOT_SUPPORTED_ERROR";
                    break;
                case 5:
                    str3 = "PREFERENCE_VALUE_TYPE_NOT_SUPPORTED_ERROR";
                    break;
                case 6:
                    str3 = "PREFERENCE_FILE_NOT_SUPPORTED_ERROR";
                    break;
                case 7:
                    str3 = "URI_IS_NOT_SUPPORTED_ERROR";
                    break;
                case 8:
                    str3 = "INTERNAL_ERROR";
                    break;
                case 9:
                    str3 = "PREFERENCE_KEY_NOT_SUPPORTED_ERROR";
                    break;
                default:
                    str3 = "null";
                    break;
            }
            if (iA != 0) {
                throw new dhhd(a.v(str3, "ContentProvider request failed, failureReason: "));
            }
            throw null;
        } catch (IllegalArgumentException e) {
            a(7, bundle, str, e);
            throw new dhhd("ContentResolver can not resolve URI: ".concat(String.valueOf(String.valueOf(this.c))), e);
        } catch (IllegalStateException e2) {
            e = e2;
            a(8, bundle, str, e);
            throw new dhhd("Exception thrown when trying to parse the response parcel", e);
        } catch (NullPointerException e3) {
            e = e3;
            a(8, bundle, str, e);
            throw new dhhd("Exception thrown when trying to parse the response parcel", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String h(String str, String str2, String str3) {
        Bundle bundleL = l(str, str3);
        bundleL.putString("preference_value", str2);
        return f("GET", "STRING", bundleL).getString("preference_key", str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(String str, int i, String str2) throws dhhd {
        Bundle bundleL = l(str, str2);
        bundleL.putInt("preference_value", i);
        f("PUT", "INTEGER", bundleL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(String str, String str2, String str3) throws dhhd {
        Bundle bundleL = l(str, str3);
        bundleL.putString("preference_value", str2);
        f("PUT", "STRING", bundleL);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(String str, boolean z, String str2) {
        Bundle bundleL = l(str, str2);
        bundleL.putBoolean("preference_value", z);
        return f("GET", "BOOLEAN", bundleL).getBoolean("preference_key", z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int m(String str, String str2) {
        Bundle bundleL = l(str, str2);
        bundleL.putInt("preference_value", 0);
        return f("GET", "INTEGER", bundleL).getInt("preference_key", 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evuh n(String str, evuh evuhVar) throws dhhd {
        try {
            return bxme.a(h(str, bxme.b(evuhVar), "RcsApplicationData"), evuhVar);
        } catch (evtj e) {
            throw new dhhd("ContentProvider InvalidProtocolBufferException", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(String str, evuh evuhVar) throws dhhd {
        j(str, bxme.b(evuhVar), "RcsApplicationData");
    }
}
