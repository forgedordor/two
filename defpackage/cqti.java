package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.OptionalInt;
import java.util.List;
import java.util.function.IntFunction;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqti {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/intent/IntentExtractor");
    public static final cqce b = cqce.g("Bugle", "IntentExtractor");
    private static final cczi f = cdag.j(cdag.b, "launch_conversation_recipient_string_max_length", 100);
    public final Context c;
    public final fcsu d;
    public final fcsu e;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqti(fcsu fcsuVar, Context context, fcsu fcsuVar2, fcsu fcsuVar3) {
        this.g = fcsuVar;
        this.c = context;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Optional a(Intent intent) {
        if (intent == null) {
            return Optional.empty();
        }
        String stringExtra = intent.getStringExtra("sms_body");
        Uri data = intent.getData();
        if (TextUtils.isEmpty(stringExtra) && data != null) {
            stringExtra = data.isHierarchical() ? data.getQueryParameter("body") : Uri.parse(data.toString().replaceFirst(":", "://")).getQueryParameter("body");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        }
        return TextUtils.isEmpty(stringExtra) ? Optional.empty() : Optional.ofNullable(stringExtra);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional b(Intent intent) {
        String[] strArrSplit;
        if (intent == null) {
            return Optional.empty();
        }
        Uri data = intent.getData();
        ekrg ekrgVar = cqmz.a;
        String[] strArr = null;
        if (data != null && cqmz.b.contains(data.getScheme())) {
            List listI = ejxk.b('?').i(data.getSchemeSpecificPart());
            strArrSplit = TextUtils.isEmpty((CharSequence) listI.get(0)) ? null : cssr.b((String) listI.get(0)).replace(';', ',').split(",");
        }
        if (strArrSplit == null) {
            String stringExtra = intent.getStringExtra("address");
            if (TextUtils.isEmpty(stringExtra)) {
                String stringExtra2 = intent.getStringExtra("android.intent.extra.EMAIL");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    strArrSplit = stringExtra2.split("[,;]");
                }
            } else {
                strArrSplit = stringExtra.split("[,;]");
            }
        }
        if (strArrSplit != null) {
            int i = ekgb.d;
            ekfw ekfwVar = new ekfw();
            for (String str : strArrSplit) {
                if (str.length() < ((Integer) f.e()).intValue()) {
                    ekfwVar.h(str);
                }
            }
            ekgb ekgbVarG = ekfwVar.g();
            if (((ekoe) ekgbVarG).c != 0) {
                strArr = (String[]) Collection.EL.stream(ekgbVarG).toArray(new IntFunction() { // from class: cqth
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i2) {
                        ekrg ekrgVar2 = cqti.a;
                        return new String[i2];
                    }
                });
            }
        }
        if (strArr != null) {
            int length = strArr.length;
            while (true) {
                length--;
                if (length < 0) {
                    break;
                }
                strArr[length] = ((cmvy) this.g.b()).e(strArr[length]);
            }
        }
        return Optional.ofNullable(strArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final OptionalInt c(Intent intent) {
        if (intent == null) {
            return OptionalInt.empty();
        }
        int intExtra = intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
        if (intExtra != -1) {
            return OptionalInt.of(intExtra);
        }
        int intExtra2 = intent.getIntExtra("subscription", -1);
        return intExtra2 != -1 ? OptionalInt.of(intExtra2) : OptionalInt.empty();
    }
}
