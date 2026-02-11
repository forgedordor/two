package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ergb {
    public final Map a;
    public final Map b;
    public final Map c;
    public final Map d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ergb() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public ergb(erge ergeVar) {
        this.a = new HashMap(ergeVar.a);
        this.b = new HashMap(ergeVar.b);
        this.c = new HashMap(ergeVar.c);
        this.d = new HashMap(ergeVar.d);
    }
}
