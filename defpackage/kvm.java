package defpackage;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kvm {
    public PendingIntent a;
    private PendingIntent b;
    private IconCompat c;
    private int d;
    private int e;
    private int f;
    private String g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public kvm() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(int i, boolean z) {
        int i2;
        if (z) {
            i2 = i | this.f;
        } else {
            i2 = (~i) & this.f;
        }
        this.f = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kvn a() {
        String str = this.g;
        if (str == null && this.b == null) {
            throw new NullPointerException("Must supply pending intent or shortcut to bubble");
        }
        if (str == null && this.c == null) {
            throw new NullPointerException("Must supply an icon or shortcut for the bubble");
        }
        PendingIntent pendingIntent = this.b;
        PendingIntent pendingIntent2 = this.a;
        IconCompat iconCompat = this.c;
        int i = this.d;
        int i2 = this.e;
        int i3 = this.f;
        kvn kvnVar = new kvn(pendingIntent, pendingIntent2, iconCompat, i, i2, i3, str);
        kvnVar.f = i3;
        return kvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        f(1, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        this.d = Math.max(i, 0);
        this.e = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(int i) {
        this.e = i;
        this.d = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(boolean z) {
        f(2, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public kvm(PendingIntent pendingIntent, IconCompat iconCompat) {
        if (pendingIntent == null) {
            throw new NullPointerException("Bubble requires non-null pending intent");
        }
        this.b = pendingIntent;
        this.c = iconCompat;
    }

    public kvm(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.g = str;
            return;
        }
        throw new NullPointerException("Bubble requires a non-null shortcut id");
    }
}
