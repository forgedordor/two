package defpackage;

import java.io.IOException;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mih extends mif {
    public final int c;
    public final Map d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public mih(int i, IOException iOException, Map map) {
        super(a.g(i, "Response code: "), iOException, 2004);
        this.c = i;
        this.d = map;
    }
}
