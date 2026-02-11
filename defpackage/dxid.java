package defpackage;

import android.content.Intent;
import android.text.TextUtils;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dxid {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dxid j(Intent intent) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("rawData");
        String stringExtra = intent.getStringExtra("casp");
        String stringExtra2 = intent.getStringExtra("chm");
        int iN = n(intent.getStringExtra("google.original_priority"));
        int iN2 = n(intent.getStringExtra("google.delivered_priority"));
        int iM = m(intent.getStringExtra("message_type"));
        String stringExtra3 = intent.getStringExtra("ki");
        Integer numValueOf = !intent.hasExtra("google.ttl") ? null : Integer.valueOf(intent.getIntExtra("google.ttl", 0));
        Integer num = numValueOf == null ? null : numValueOf;
        String stringExtra4 = intent.getStringExtra("google.message_id");
        return new dxib(true != TextUtils.isEmpty(stringExtra4) ? stringExtra4 : null, iM, iN, iN2, num, stringExtra, byteArrayExtra, stringExtra2, stringExtra3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m(String str) {
        char c;
        if (str == null) {
            return 1;
        }
        switch (str.hashCode()) {
            case -2062414158:
                if (!str.equals("deleted_messages")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case 102161:
                if (str.equals("gcm")) {
                    c = 0;
                    break;
                }
                break;
            case 814694033:
                if (str.equals("send_error")) {
                    c = 3;
                    break;
                }
                break;
            case 814800675:
                if (str.equals("send_event")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            return 2;
        }
        if (c == 1) {
            return 3;
        }
        if (c != 2) {
            return c != 3 ? 1 : 5;
        }
        return 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int n(String str) {
        char c;
        if (str == null) {
            return 1;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1039745817) {
            c = (iHashCode == 3202466 && str.equals("high")) ? (char) 1 : (char) 65535;
        } else if (str.equals("normal")) {
            c = 0;
        }
        if (c != 0) {
            return c != 1 ? 1 : 3;
        }
        return 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int o(int i) {
        int i2 = i - 1;
        if (i2 != 1) {
            return i2 != 2 ? 1 : 3;
        }
        return 2;
    }

    public abstract Integer a();

    protected abstract String b();

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract byte[] f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final evdg k() {
        evdd evddVar = (evdd) evdg.a.createBuilder();
        int iO = o(i());
        evddVar.copyOnWrite();
        evdg evdgVar = (evdg) evddVar.instance;
        evdgVar.e = iO - 1;
        int i = 4;
        evdgVar.b |= 4;
        int iO2 = o(h());
        evddVar.copyOnWrite();
        evdg evdgVar2 = (evdg) evddVar.instance;
        evdgVar2.f = iO2 - 1;
        evdgVar2.b |= 8;
        int iG = g() - 1;
        if (iG == 1) {
            i = 2;
        } else if (iG == 2) {
            i = 3;
        } else if (iG != 3) {
            i = iG != 4 ? 1 : 5;
        }
        evddVar.copyOnWrite();
        evdg evdgVar3 = (evdg) evddVar.instance;
        evdgVar3.d = i - 1;
        evdgVar3.b = 2 | evdgVar3.b;
        if (!TextUtils.isEmpty(e())) {
            String strE = e();
            evddVar.copyOnWrite();
            evdg evdgVar4 = (evdg) evddVar.instance;
            strE.getClass();
            evdgVar4.b |= 1;
            evdgVar4.c = strE;
        }
        return (evdg) evddVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        return dxmy.a(c(), f(), b());
    }
}
