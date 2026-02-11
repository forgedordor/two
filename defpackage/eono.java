package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eono extends RuntimeException {
    private static final long serialVersionUID = 1;
    public final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eono(List list) {
        super("Cyclical graphs can not be topologically sorted.");
        this.a = list;
    }
}
