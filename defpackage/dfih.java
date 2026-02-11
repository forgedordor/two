package defpackage;

import j$.time.Duration;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfih extends IOException {
    public final int a;
    public final Duration b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfih(int i, Duration duration) {
        super("HTTP response code=" + i + " retryAfter=" + String.valueOf(duration));
        this.a = i;
        this.b = duration;
    }
}
