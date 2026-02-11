package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ztp extends fcyz implements fdap {
    final /* synthetic */ ztv a;
    final /* synthetic */ alff b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ztp(ztv ztvVar, alff alffVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.a = ztvVar;
        this.b = alffVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00de  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Intent intentB;
        fctl.b(obj);
        bbdt bbdtVar = (bbdt) this.b;
        StringBuilder sb = new StringBuilder();
        String str = bbdtVar.a;
        ztv ztvVar = this.a;
        try {
        } catch (UnsupportedEncodingException unused) {
            ((ekrd) ztv.a.j().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl", "getMapIntent", 1167, "SuggestionUiAdapterImpl.kt")).J("Unsupported encoding exception for suggested map action. query: %s, lat: %s, long: %s, label: %s", bbdtVar.a, bbdtVar.b, bbdtVar.c, bbdtVar.d);
        }
        if (TextUtils.isEmpty(str)) {
            String str2 = bbdtVar.b;
            String str3 = bbdtVar.c;
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                String strH = cssr.h(str2);
                String strH2 = cssr.h(str3);
                String str4 = bbdtVar.d;
                if (TextUtils.isEmpty(str4)) {
                    String str5 = String.format("geo:%s,%s", Arrays.copyOf(new Object[]{strH, strH2}, 2));
                    str5.getClass();
                    sb.append(str5);
                } else {
                    String str6 = String.format("geo:0,0?q=%s,%s(%s)", Arrays.copyOf(new Object[]{strH, strH2, cssr.h(str4)}, 3));
                    str6.getClass();
                    sb.append(str6);
                }
            }
            ((ekrd) ztv.a.h().h("com/google/android/apps/messaging/conversation2/messagelist/suggestion/SuggestionUiAdapterImpl", "getMapIntent", 1138, "SuggestionUiAdapterImpl.kt")).D("suggestion type map missing lat/lng, cannot create intent, lat: %s, long: %s", str2, str3);
            intentB = null;
            return Boolean.valueOf(intentB == null && ((cpbz) this.a.v.b()).e(intentB));
        }
        sb.append("geo:0,0?q=");
        sb.append(cssr.h(str));
        intentB = ((cpbz) ztvVar.v.b()).b(Uri.parse(sb.toString()));
        return Boolean.valueOf(intentB == null && ((cpbz) this.a.v.b()).e(intentB));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new ztp(this.a, this.b, (fcxy) obj).b(fctx.a);
    }
}
