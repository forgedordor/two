package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpdt {
    private static final eksp c = eksp.c("Bugle");
    public boolean a;
    public boolean b;
    private final String d;
    private final fdae e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpdt(String str, fdae fdaeVar) {
        this.d = str;
        this.e = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Bundle bundle) {
        if (this.b) {
            bundle.putBoolean(this.d, this.a);
            return;
        }
        eksl ekslVar = (eksl) c.j();
        String str = this.d;
        ekslVar.t("Didn't read using savedInstanceState first for %s, use default value instead", str);
        bundle.putBoolean(str, ((Boolean) this.e.invoke()).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        if (this.b) {
            return this.a;
        }
        throw new IllegalStateException("Must read using savedInstanceState first");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Bundle bundle) {
        boolean zBooleanValue;
        if (this.b) {
            return this.a;
        }
        if (bundle != null) {
            String str = this.d;
            if (bundle.containsKey(str)) {
                zBooleanValue = bundle.getBoolean(str);
                this.a = zBooleanValue;
            } else {
                zBooleanValue = ((Boolean) this.e.invoke()).booleanValue();
                this.a = zBooleanValue;
            }
        }
        this.b = true;
        return zBooleanValue;
    }
}
