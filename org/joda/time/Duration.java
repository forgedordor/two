package org.joda.time;

import defpackage.fgnh;
import defpackage.fgnn;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class Duration extends fgnn implements Serializable, fgnh {
    public static final Duration a = new Duration(0);
    private static final long serialVersionUID = 2471658376918L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Duration(long j) {
        super(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Duration millis(long j) {
        return j == 0 ? a : new Duration(j);
    }
}
