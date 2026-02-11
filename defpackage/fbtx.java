package defpackage;

import io.grpc.Status;
import io.grpc.StatusException;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collection;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbtx extends fbmz {
    public static final Logger a = Logger.getLogger(fbtx.class.getName());
    private static final fbtv g;
    private static final Class h;
    private static final Class i;
    public final boolean b;
    public final ejaq c;
    public fbrg d;
    public Map e;
    public final boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(2:28|3)|(2:30|4)|11|26|12|13|16|24|17|21|22|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        defpackage.fbtx.a.logp(java.util.logging.Level.FINE, "io.grpc.auth.GoogleAuthLibraryCallCredentials", "loadGoogleCredentialsClass", "Failed to load GoogleCredentials", (java.lang.Throwable) r0);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        defpackage.fbtx.a.logp(java.util.logging.Level.FINE, "io.grpc.auth.GoogleAuthLibraryCallCredentials", "loadAppEngineCredentials", "AppEngineCredentials not available in classloader", (java.lang.Throwable) r0);
     */
    static {
        fbtv fbtvVar;
        ClassLoader classLoader = fbtx.class.getClassLoader();
        Class<?> cls = null;
        try {
            fbtvVar = new fbtv(Class.forName("ejbf", false, classLoader), classLoader);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            a.logp(Level.WARNING, "io.grpc.auth.GoogleAuthLibraryCallCredentials", "createJwtHelperOrNull", "Failed to create JWT helper. This is unexpected", e);
            fbtvVar = null;
            g = fbtvVar;
            Class clsAsSubclass = Class.forName("ejav").asSubclass(ejaq.class);
            h = clsAsSubclass;
            cls = Class.forName("com.google.auth.appengine.AppEngineCredentials");
            i = cls;
        }
        g = fbtvVar;
        Class clsAsSubclass2 = Class.forName("ejav").asSubclass(ejaq.class);
        h = clsAsSubclass2;
        cls = Class.forName("com.google.auth.appengine.AppEngineCredentials");
        i = cls;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fbtx(ejaq ejaqVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls;
        Throwable th;
        ejaq ejaqVar2;
        fbtv fbtvVar = g;
        Class cls2 = h;
        boolean zIsInstance = cls2 != null ? cls2.isInstance(ejaqVar) : false;
        if (fbtvVar != null && fbtvVar.a.isInstance(ejaqVar)) {
            try {
                ejaqVar2 = (ejaq) fbtvVar.a.cast(ejaqVar);
                try {
                    if (((Collection) fbtvVar.d.invoke(ejaqVar2, null)).size() == 0) {
                        Object objInvoke = fbtvVar.b.invoke(null, null);
                        for (fbtw fbtwVar : fbtvVar.e) {
                            fbtwVar.b.invoke(objInvoke, fbtwVar.a.invoke(ejaqVar2, null));
                        }
                        ejaqVar = (ejaq) fbtvVar.c.invoke(objInvoke, null);
                    } else {
                        ejaqVar = ejaqVar2;
                    }
                } catch (IllegalAccessException e) {
                    e = e;
                    th = e;
                    ejaqVar = ejaqVar2;
                    a.logp(Level.WARNING, "io.grpc.auth.GoogleAuthLibraryCallCredentials$JwtHelper", "tryServiceAccountToJwt", "Failed converting service account credential to JWT. This is unexpected", th);
                    this.b = zIsInstance;
                    this.c = ejaqVar;
                    cls = i;
                    if (cls != null) {
                    }
                } catch (InvocationTargetException e2) {
                    e = e2;
                    th = e;
                    ejaqVar = ejaqVar2;
                    a.logp(Level.WARNING, "io.grpc.auth.GoogleAuthLibraryCallCredentials$JwtHelper", "tryServiceAccountToJwt", "Failed converting service account credential to JWT. This is unexpected", th);
                    this.b = zIsInstance;
                    this.c = ejaqVar;
                    cls = i;
                    if (cls != null) {
                    }
                }
            } catch (IllegalAccessException e3) {
                e = e3;
                ejaqVar2 = ejaqVar;
            } catch (InvocationTargetException e4) {
                th = e4;
                a.logp(Level.WARNING, "io.grpc.auth.GoogleAuthLibraryCallCredentials$JwtHelper", "tryServiceAccountToJwt", "Failed converting service account credential to JWT. This is unexpected", th);
                this.b = zIsInstance;
                this.c = ejaqVar;
                cls = i;
                if (cls != null) {
                }
            }
        }
        this.b = zIsInstance;
        this.c = ejaqVar;
        cls = i;
        if (cls != null) {
            this.f = false;
        } else {
            this.f = cls.isInstance(ejaqVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(String str, fbrk fbrkVar) throws StatusException {
        try {
            URI uri = new URI("https", str, "/".concat(String.valueOf(fbrkVar.c)), null, null);
            if (uri.getPort() == 443) {
                b(uri);
            }
        } catch (URISyntaxException e) {
            throw Status.j.withDescription("Unable to construct service URI for auth").d(e).asException();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void b(URI uri) throws StatusException {
        try {
            new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), -1, uri.getPath(), uri.getQuery(), uri.getFragment());
        } catch (URISyntaxException e) {
            throw Status.j.withDescription("Unable to construct service URI after removing port").d(e).asException();
        }
    }
}
