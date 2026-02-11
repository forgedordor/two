package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class swy {
    public final Duration a;
    public int c;
    public final StringBuilder b = new StringBuilder();
    public Duration d = Duration.ZERO;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public swy(Duration duration) {
        this.a = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return this.b.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (this.c > 0) {
            StringBuilder sb = this.b;
            sb.setLength(sb.length() - this.c);
            this.c = 0;
        }
    }
}
