package defpackage;

import android.graphics.Outline;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jnu {
    public static final jnu a = new jnu();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private jnu() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Outline outline, ikd ikdVar) {
        if (!(ikdVar instanceof iik)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((iik) ikdVar).a);
    }
}
