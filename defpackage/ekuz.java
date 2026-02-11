package defpackage;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ServiceLoader;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class ekuz extends ekty {
    private final ekux a;
    private final ekvf b;
    private final ekuy c;
    private final ektx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekuz() {
        ekux ekuxVar = (ekux) p(ekux.class, "flogger.backend_factory");
        this.a = ekuxVar == null ? ekva.a : ekuxVar;
        ekvf ekvfVar = (ekvf) p(ekvf.class, "flogger.logging_context");
        this.b = ekvfVar == null ? ekvp.a : ekvfVar;
        ekuy ekuyVar = (ekuy) p(ekuy.class, "flogger.clock");
        this.c = ekuyVar == null ? ekve.a : ekuyVar;
        this.d = ekvd.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Object p(Class cls, String str) throws ClassNotFoundException {
        String property;
        int i;
        Object objCast;
        try {
            property = System.getProperty(str, null);
        } catch (SecurityException e) {
            ekwv.a("cannot read property name %s: %s", str, e);
            property = null;
        }
        if (property != null) {
            int iIndexOf = property.indexOf(35);
            String strSubstring = iIndexOf == -1 ? property : property.substring(0, iIndexOf);
            String strSubstring2 = iIndexOf == -1 ? "getInstance" : property.substring(iIndexOf + 1);
            String str2 = strSubstring + "#" + strSubstring2 + "()";
            i = 0;
            try {
                Class<?> cls2 = Class.forName(strSubstring);
                try {
                    objCast = cls.cast(cls2.getMethod(strSubstring2, null).invoke(null, null));
                } catch (NoSuchMethodException e2) {
                    if (iIndexOf != -1 && strSubstring2.equals("getInstance")) {
                        a.a(strSubstring, "new ", "()");
                        objCast = cls.cast(cls2.getConstructor(null).newInstance(null));
                    }
                    ekwv.a("method '%s' does not exist: %s\n", property, e2);
                }
            } catch (ClassCastException e3) {
                ekwv.a("cannot cast result of calling '%s' to '%s': %s\n", str2, cls.getName(), e3);
            } catch (ClassNotFoundException unused) {
            } catch (Exception e4) {
                ekwv.a("cannot call expected no-argument constructor or static method '%s': %s\n", str2, e4);
            }
            if (objCast == null) {
                return objCast;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = ServiceLoader.load(cls).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            int size = arrayList.size();
            if (size == 0) {
                return null;
            }
            if (size == 1) {
                return arrayList.get(i);
            }
            PrintStream printStream = System.err;
            Object[] objArr = new Object[3];
            objArr[i] = cls.getName();
            objArr[1] = arrayList;
            objArr[2] = str;
            printStream.printf("Multiple implementations of service %s found on the classpath: %s%nEnsure only the service implementation you want to use is included on the classpath or else specify the service class at startup with the '%s' system property. The default implementation will be used instead.%n", objArr);
            return null;
        }
        i = 0;
        objCast = null;
        if (objCast == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekty
    protected final long c() {
        return this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekty
    protected final ekta e(String str) {
        return this.a.a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekty
    protected final ektx h() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekty
    protected final ekvf j() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekty
    protected final String m() {
        return "Platform: " + getClass().getName() + "\nBackendFactory: " + this.a.toString() + "\nClock: " + this.c.toString() + "\nContextDataProvider: " + String.valueOf(this.b) + "\nLogCallerFinder: Default stack-based caller finder\n";
    }
}
