package defpackage;

import io.grpc.Status;
import j$.util.DesugarCollections;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcdy {
    public static final fbrb b;
    public static final fbrb c;
    public static final fbrb d;
    public static final fbrb e;
    public static final fbrb f;
    static final fbrb g;
    public static final fbrb h;
    public static final fbrb i;
    public static final fbrb j;
    public static final ejxk k;
    public static final long l;
    public static final fbsh m;
    public static final fbnb n;
    public static final fcmj o;
    public static final fcmj p;
    public static final ejxr q;
    private static final fbnm t;
    private static final Logger r = Logger.getLogger(fcdy.class.getName());
    private static final Set s = DesugarCollections.unmodifiableSet(EnumSet.of(Status.Code.OK, Status.Code.INVALID_ARGUMENT, Status.Code.NOT_FOUND, Status.Code.ALREADY_EXISTS, Status.Code.FAILED_PRECONDITION, Status.Code.ABORTED, Status.Code.OUT_OF_RANGE, Status.Code.DATA_LOSS));
    public static final Charset a = Charset.forName("US-ASCII");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fcdx fcdxVar = new fcdx();
        int i2 = fbrb.d;
        b = new fbqw("grpc-timeout", fcdxVar);
        c = new fbqw("grpc-encoding", fbrg.c);
        d = fbpp.a("grpc-accept-encoding", new fcdv());
        e = new fbqw("content-encoding", fbrg.c);
        f = fbpp.a("accept-encoding", new fcdv());
        g = new fbqw("content-length", fbrg.c);
        h = new fbqw("content-type", fbrg.c);
        i = new fbqw("te", fbrg.c);
        j = new fbqw("user-agent", fbrg.c);
        k = ejxk.b(',').f();
        l = TimeUnit.SECONDS.toNanos(20L);
        TimeUnit.HOURS.toNanos(2L);
        TimeUnit.SECONDS.toNanos(20L);
        m = new fciw();
        n = new fbnb("io.grpc.internal.CALL_OPTIONS_RPC_OWNED_BY_BALANCER", null);
        t = new fcdr();
        o = new fcds();
        p = new fcdt();
        q = new fcdu();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private fcdy() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Status a(int i2) {
        Status.Code code;
        if ((i2 < 100 || i2 >= 200) && i2 != 400) {
            if (i2 == 401) {
                code = Status.Code.UNAUTHENTICATED;
            } else if (i2 == 403) {
                code = Status.Code.PERMISSION_DENIED;
            } else if (i2 == 404) {
                code = Status.Code.UNIMPLEMENTED;
            } else if (i2 == 429) {
                code = Status.Code.UNAVAILABLE;
            } else if (i2 != 431) {
                switch (i2) {
                    case 502:
                    case 503:
                    case 504:
                        break;
                    default:
                        code = Status.Code.UNKNOWN;
                        break;
                }
            } else {
                code = Status.Code.INTERNAL;
            }
        }
        return code.a().withDescription(a.g(i2, "HTTP status code "));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Status b(Status status) {
        ejwl.a(status != null);
        if (!s.contains(status.getCode())) {
            return status;
        }
        return Status.o.withDescription("Inappropriate status code from control plane: " + status.getCode().toString() + " " + status.getDescription()).d(status.t);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static fcaq c(fbqc fbqcVar, boolean z) {
        fcaq fcaqVarA;
        fbqf fbqfVar = fbqcVar.b;
        if (fbqfVar != null) {
            fcgv fcgvVar = (fcgv) fbqfVar;
            ejwl.m(fcgvVar.g, "Subchannel is not started");
            fcaqVarA = fcgvVar.f.a();
        } else {
            fcaqVarA = null;
        }
        if (fcaqVarA != null) {
            return fcaqVarA;
        }
        Status status = fbqcVar.c;
        if (!status.f()) {
            if (fbqcVar.d) {
                return new fcdi(b(status), fcao.DROPPED);
            }
            if (!z) {
                return new fcdi(b(status), fcao.PROCESSED);
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(String str, int i2) {
        String str2;
        int i3;
        try {
            str2 = str;
            i3 = i2;
            try {
                return new URI(null, null, str2, i3, null, null, null).getAuthority();
            } catch (URISyntaxException e2) {
                e = e2;
                throw new IllegalArgumentException(a.B(i3, str2, "Invalid host or port: ", " "), e);
            }
        } catch (URISyntaxException e3) {
            e = e3;
            str2 = str;
            i3 = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            sb.append(str2);
            sb.append(' ');
        }
        sb.append("grpc-java-");
        sb.append(str);
        sb.append("/1.73.0-SNAPSHOT");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static URI f(String str) {
        String str2;
        str.getClass();
        try {
            str2 = str;
        } catch (URISyntaxException e2) {
            e = e2;
            str2 = str;
        }
        try {
            return new URI(null, str2, null, null, null);
        } catch (URISyntaxException e3) {
            e = e3;
            throw new IllegalArgumentException("Invalid authority: ".concat(str2), e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static void g(fcmo fcmoVar) throws IOException {
        while (true) {
            InputStream inputStreamG = fcmoVar.g();
            if (inputStreamG == null) {
                return;
            } else {
                h(inputStreamG);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(Closeable closeable) throws IOException {
        try {
            closeable.close();
        } catch (IOException e2) {
            r.logp(Level.WARNING, "io.grpc.internal.GrpcUtil", "closeQuietly", "exception caught in closeQuietly", (Throwable) e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(String str, boolean z) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        return z ? ejwk.c(strTrim) || Boolean.parseBoolean(strTrim) : !ejwk.c(strTrim) && Boolean.parseBoolean(strTrim);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j(fbnc fbncVar) {
        return !Boolean.TRUE.equals(fbncVar.h(n));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ThreadFactory k(String str) {
        eosw eoswVar = new eosw();
        eoswVar.c(true);
        eoswVar.d(str);
        return eosw.b(eoswVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static fbnm[] l(fbnc fbncVar) {
        List list = fbncVar.g;
        int size = list.size();
        fbnm[] fbnmVarArr = new fbnm[size + 1];
        fbncVar.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            fbnmVarArr[i2] = ((fbnl) list.get(i2)).a();
        }
        fbnmVarArr[size] = t;
        return fbnmVarArr;
    }
}
