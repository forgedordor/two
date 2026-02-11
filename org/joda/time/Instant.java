package org.joda.time;

import defpackage.fgmq;
import defpackage.fgmw;
import defpackage.fgni;
import defpackage.fgnl;
import defpackage.fgoi;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class Instant extends fgnl implements Serializable, fgni {
    private static final long serialVersionUID = 3299096530934209741L;
    private final long a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Instant(long j) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgni
    public final fgmq a() {
        return fgoi.o;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fgni
    public long getMillis() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Instant() {
        this.a = fgmw.a();
    }
}
