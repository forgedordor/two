package defpackage;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class devr {
    public String a;
    public final List b = new CopyOnWriteArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final InetAddress h() {
        ejwl.m(this.a != null, "ipAddress in ImsNetworkAccess should not be null");
        String str = this.a;
        str.getClass();
        return eomh.a(str);
    }

    public abstract String a();

    public abstract String b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(InetAddress inetAddress) {
        this.b.add(inetAddress);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void d() {
        dhja.c("Resetting local IP and DNS server IP addresses", new Object[0]);
        this.a = null;
        this.b.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e(String str) {
        dhja.c("Setting ip address as %s, isIPv6:%b", dhiz.IP_ADDRESS.c(str), Boolean.valueOf(g()));
        this.a = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean f() {
        if (this.a == null) {
            return false;
        }
        return h() instanceof Inet4Address;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized boolean g() {
        if (this.a == null) {
            return false;
        }
        return h() instanceof Inet6Address;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Type: " + b() + ", IP: " + dhiz.IP_ADDRESS.c(this.a) + ", DNS: " + this.b.toString() + ", isIPv6:" + g();
    }
}
