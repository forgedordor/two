package defpackage;

import com.google.android.libraries.abuse.hades.tartarus.core.TartarusKt;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhzm {
    public static final /* synthetic */ int a = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Object objA;
        try {
            System.loadLibrary("tartarus_core");
        } catch (UnsatisfiedLinkError e) {
            try {
                objA = Class.forName("android.app.Application", false, null);
            } catch (Throwable th) {
                objA = fctl.a(th);
            }
            if (fctk.d(objA)) {
                throw e;
            }
            TartarusKt.l();
        }
    }
}
