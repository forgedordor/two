package defpackage;

import android.os.Build;

/* compiled from: PG */
/* loaded from: classes.dex */
public class pqb extends pqc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pqb() {
        super("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pqc
    public final boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
