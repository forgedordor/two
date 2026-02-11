package defpackage;

import java.io.BufferedReader;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fczu implements fdev {
    public final BufferedReader a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fczu(BufferedReader bufferedReader) {
        this.a = bufferedReader;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        return new fczt(this);
    }
}
