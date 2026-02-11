package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class eanu {
    public volatile boolean a;
    private volatile String b;
    private volatile Locale c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized String a() {
        ejwl.m(c(), "ApiConfig must be initialized.");
        this.b.getClass();
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Locale b() {
        ejwl.m(c(), "ApiConfig must be initialized.");
        return Locale.getDefault();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean c() {
        return this.b != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d() {
        ejwl.b(true, "API Key must not be empty.");
        this.b = "AIzaSyCVl7z2EZZ1S1mbhW_beZ1cELoLreBMECM";
        this.c = null;
        this.a = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e() {
        d();
        this.a = true;
    }
}
