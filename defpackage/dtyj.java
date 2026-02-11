package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtyj implements dtyf {
    public static final ekrg a = ekrg.c("com/google/android/libraries/mdi/download/debug/common/filegroups/MddDebugMainFragmentActionProviderImpl");
    public final ea b;
    public ejtj c;
    public final ejtf d = new dtyi(this);
    private final dtws e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtyj(ea eaVar, dtws dtwsVar) {
        this.b = eaVar;
        this.e = dtwsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture a(dtyl dtylVar) {
        char c;
        dtxk dtxkVar = (dtxk) dtylVar;
        String str = dtxkVar.a;
        int iHashCode = str.hashCode();
        if (iHashCode != -1460314357) {
            if (iHashCode != -882694556) {
                c = (iHashCode == 1160160022 && str.equals("MDD.DEBUG.REFRESH_ACTION")) ? (char) 1 : (char) 65535;
            } else if (str.equals("MDD.DEBUG.CLEAR_ACTION")) {
                c = 0;
            }
        } else if (str.equals("MDD.DEBUG.TRIGGER_MDD_ACTION")) {
            c = 2;
        }
        if (c == 0) {
            return this.e.a();
        }
        if (c == 1) {
            return this.e.d();
        }
        if (c != 2) {
            return eorv.a;
        }
        dtws dtwsVar = this.e;
        String str2 = dtxkVar.b;
        str2.getClass();
        return dtwsVar.f(str2);
    }
}
