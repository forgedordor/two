package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eulo {
    public eukf a;
    public Bundle b;
    private final CharSequence c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eulo(CharSequence charSequence) {
        charSequence.getClass();
        this.c = charSequence;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eulp a() {
        eukf eukfVar = this.a;
        Bundle bundle = this.b;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new eulp(this.c, eukfVar, bundle);
    }
}
