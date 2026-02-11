package defpackage;

import android.app.PendingIntent;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dfhs {
    public Thread a;
    public String b;
    public PendingIntent c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Thread: \"" + this.a.getName() + "\", intent: " + String.valueOf(this.c);
    }
}
