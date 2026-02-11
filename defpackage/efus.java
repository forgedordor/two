package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efus {
    public int a;
    private boolean b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public efus() {
        this.a = R.style.SudThemeGlif_DayNight;
        this.b = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final efut a() {
        return new efut(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.b = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public efus(efut efutVar) {
        this.a = R.style.SudThemeGlif_DayNight;
        this.b = true;
        this.a = efutVar.b;
        String str = efutVar.c;
        this.b = efutVar.d;
    }
}
