package defpackage;

import android.os.Build;
import java.util.Locale;
import java.util.Random;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drhu extends drhw {
    public static final String a = String.format(Locale.US, "Mozilla/5.0; Hats App/v%d (Android %s; SDK %d; %s; %s; %s)", 2, Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT), Build.ID, Build.MODEL, Build.TAGS);
    public volatile Random b = new Random();
    public volatile boolean c;
    public volatile drib d;
    private volatile drgw f;
    private volatile drid g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drhw
    public final drgw a() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    this.f = new drgx();
                }
            }
        }
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.drhw
    public final drid b() {
        if (this.g == null) {
            synchronized (this) {
                if (this.g == null) {
                    this.g = new drid();
                }
            }
        }
        return this.g;
    }
}
