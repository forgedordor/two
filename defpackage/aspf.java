package defpackage;

import android.content.ActivityNotFoundException;
import android.text.TextUtils;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aspf extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ asph c;
    final /* synthetic */ String d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aspf(fcxy fcxyVar, String str, asph asphVar, String str2) {
        super(2, fcxyVar);
        this.b = str;
        this.c = asphVar;
        this.d = str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aspf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d A[Catch: ActivityNotFoundException -> 0x0056, TRY_LEAVE, TryCatch #0 {ActivityNotFoundException -> 0x0056, blocks: (B:4:0x0007, B:7:0x0012, B:11:0x001e, B:13:0x0029, B:15:0x002f, B:19:0x003d), top: B:24:0x0005 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String upperCase;
        fcyl fcylVar = fcyl.a;
        boolean z = true;
        try {
            if (this.a != 0) {
                fctl.b(obj);
            } else {
                fctl.b(obj);
                String str = this.b;
                if (TextUtils.isEmpty(str)) {
                    asph asphVar = this.c;
                    String str2 = this.d;
                    ((afzc) asphVar.b.b()).h(new agew(asphVar.b("FULL"), str2));
                } else {
                    if (str != null) {
                        upperCase = str.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    } else {
                        upperCase = null;
                    }
                    if (!fdgn.j(upperCase, "FULL", false)) {
                        asph asphVar2 = this.c;
                        String str3 = this.d;
                        this.a = 1;
                        if (asphVar2.c(str3, str, this) == fcylVar) {
                            return fcylVar;
                        }
                    }
                }
            }
        } catch (ActivityNotFoundException unused) {
            ((ekrd) asph.a.j().h("com/google/android/apps/messaging/shared/business/RbmWebviewHelperImpl$launchCustomTabsIntent$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 58, "RbmWebviewHelperImpl.kt")).q("Could not launch custom tabs for webview suggestion.");
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aspf aspfVar = new aspf(fcxyVar, this.b, this.c, this.d);
        aspfVar.e = obj;
        return aspfVar;
    }
}
