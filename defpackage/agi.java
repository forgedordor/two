package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class agi {
    private final String a;
    private css b = new css();
    private boolean c = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agi(String str) {
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final agj a() {
        this.c = true;
        return new agj(this.a, new ArrayList(this.b));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(Collection collection) {
        lcg.i(collection);
        if (this.c) {
            this.b = new css(this.b);
            this.c = false;
        }
        this.b.addAll(collection);
    }
}
