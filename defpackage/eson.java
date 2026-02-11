package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eson {
    public final String a;
    public final Instant b;
    public final Instant c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eson(String str, Instant instant, Instant instant2) {
        this.a = str;
        instant.getClass();
        this.b = instant;
        this.c = instant2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return Long.toString(this.b.toEpochMilli());
    }
}
