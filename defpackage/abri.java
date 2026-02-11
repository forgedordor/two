package defpackage;

import android.app.Notification;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class abri implements cgbf {
    final /* synthetic */ abrj a;
    private final Notification b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abri(abrj abrjVar, Notification notification) {
        this.a = abrjVar;
        this.b = notification;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgbf
    public final /* synthetic */ int a() {
        return cgbd.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgbf
    public final Notification b() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgbf
    public final cgbe c() {
        return cgbe.SATELLITE_INCOMING_MESSAGE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgbf
    public final String d() {
        return this.a.d.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format(Locale.US, "%s (id: %s, tag: %s)", String.format("Incoming Message Notification for Satellite Conversation %s", this.a.d), cgbe.SATELLITE_INCOMING_MESSAGE, d());
    }
}
